import {
  isKnownStepV3,
  isV3Result,
  type DuelResult,
  type KnownStep,
  type KnownStepV3,
  type PlayerSide,
  type Source,
  type SourceV3,
  type StepV3,
} from '../api/schemas';
import {
  BEAT_DURATION,
  STANCE_NAME,
  STAT_NAME,
  stepTimeline,
  type Beat,
  type BeatKind,
  type NarrationContext,
  type StageEffect,
} from './stepTimeline';

/*
 * Contract-v3 presentation (E4): turns the server's format-3 resolution log into the same beats the
 * duel stage plays for contract v2. Every number comes from a step; nothing here computes a stat,
 * a Duel Power, a counter, a random outcome or a winner. Steps that change what the stage shows
 * become v2-shaped presentation steps (reveal, stats, stance, power) or stage effects; the rest
 * (suppression, amplification, triggered clauses, random outcomes, redirection) are labelled and
 * narrated. Every v3 step type has a narration; an unknown type is narrated generically.
 */

const KIND_NAME: Record<SourceV3['kind'], string> = {
  ROSTER_SYNERGY: 'roster synergy',
  BATTLE_ORDER_SYNERGY: 'battle-order synergy',
  EVENT: 'battlefield event',
  CHARACTER_ABILITY: 'ability',
  MAGIC: 'magic',
};

/** The v2 source shape the stage and its chips use. */
export function asSource(source: SourceV3): Source {
  return {
    type: source.kind === 'EVENT' ? 'BATTLEFIELD_EVENT' : source.kind,
    id: source.id,
    name: source.name,
    controller: source.controller ?? null,
  };
}

const label = (source: SourceV3) => `${source.name} (${KIND_NAME[source.kind]})`;
const signed = (n: number) => (n > 0 ? `+${n.toString()}` : n.toString());
const words = (value: string) => value.toLowerCase().replaceAll('_', ' ');

interface Presented {
  readonly kind: BeatKind;
  readonly side: PlayerSide | null;
  readonly narration: string;
  readonly steps?: readonly KnownStep[];
  readonly effects?: readonly StageEffect[];
}

function chip(
  side: PlayerSide,
  tone: Extract<StageEffect, { kind: 'chip' }>['tone'],
  text: string,
  source: SourceV3 | null,
): StageEffect {
  const s = source === null ? null : asSource(source);
  return {
    kind: 'chip',
    side,
    tone,
    text,
    source: s === null ? null : { name: s.name, type: s.type },
  };
}

function present(
  step: KnownStepV3,
  ctx: NarrationContext,
  fighters: Partial<Record<PlayerSide, string>>,
): Presented {
  const who = (side: PlayerSide) => `${fighters[side] ?? 'The fighter'} (${ctx.sideLabel(side)})`;
  switch (step.type) {
    case 'FIGHTER_REVEALED':
      return {
        kind: 'reveal',
        side: step.side,
        narration: `${who(step.side)}, ${step.faction}, is revealed in ${STANCE_NAME[step.stance]} stance.`,
        steps: [
          {
            type: 'FIGHTER_REVEALED',
            side: step.side,
            characterId: step.characterId,
            baseStats: step.baseStats,
            stance: step.stance,
          },
        ],
      };
    case 'SUPPRESSION_ACTIVATED':
      return {
        kind: 'note',
        side: null,
        narration: `${label(step.suppressor)} suppresses ${words(step.scope)}${step.reach == null ? '' : ` (${words(step.reach)})`}${step.subject == null ? '' : ` (for ${ctx.sideLabel(step.subject)})`}.`,
      };
    case 'SOURCE_SUPPRESSED': {
      const side = step.target.controller ?? null;
      return {
        kind: 'suppressed',
        side,
        narration: `${label(step.target)} is suppressed by ${step.by.map((b) => b.name).join(' and ')}: it has no effect this duel.`,
        effects:
          side === null
            ? []
            : [chip(side, 'suppressed', `Suppressed: ${step.target.name}`, step.by[0] ?? null)],
      };
    }
    case 'SUPPRESSION_IGNORED': {
      const side = step.target.controller ?? null;
      return {
        kind: 'suppressed',
        side,
        narration: `${label(step.target)} cannot be suppressed: ${step.by.name} has no effect on it.`,
        effects:
          side === null ? [] : [chip(side, 'shield', `Unsuppressible: ${step.target.name}`, null)],
      };
    }
    case 'EVENT_EFFECTS_REMOVED':
      return {
        kind: 'suppressed',
        side: step.side,
        narration: `${step.by.name} removes the effects of ${step.event.name} for ${who(step.side)}.`,
        effects: [chip(step.side, 'suppressed', `Event removed: ${step.event.name}`, step.by)],
      };
    case 'SOURCE_AMPLIFIED': {
      const side = step.target.controller ?? null;
      return {
        kind: 'amplified',
        side,
        narration: `${label(step.by)} amplifies ${label(step.target)} by ${signed(step.amount)}.`,
        effects:
          side === null
            ? []
            : [
                chip(
                  side,
                  'amplified',
                  `Amplified ${signed(step.amount)}: ${step.target.name}`,
                  step.by,
                ),
              ],
      };
    }
    case 'CLAUSE_TRIGGERED':
      return {
        kind: 'note',
        side: step.source.controller ?? null,
        narration: `${label(step.source)} triggers (${words(step.checkpoint)}).`,
      };
    case 'RANDOM_OUTCOME': {
      const side = step.side ?? step.source.controller ?? null;
      return {
        kind: 'random',
        side,
        narration: `${label(step.source)}: the server drew ${(step.value + 1).toString()} of ${step.bound.toString()} — ${words(step.outcome)}.`,
        effects:
          side === null
            ? []
            : [chip(side, 'random', `Random: ${words(step.outcome)}`, step.source)],
      };
    }
    case 'PROTECTION_GRANTED':
      return {
        kind: 'shield',
        side: step.side,
        narration: `${label(step.source)} protects ${who(step.side)} (${step.charges.toString()} charge${step.charges === 1 ? '' : 's'}${step.kinds.length === 0 ? '' : `: ${step.kinds.map(words).join(', ')}`}).`,
        steps: [{ type: 'PROTECTION_GRANTED', side: step.side, source: asSource(step.source) }],
      };
    case 'REDIRECT_GRANTED':
      return {
        kind: 'redirect',
        side: step.side,
        narration: `${label(step.source)} will turn ${step.charges.toString()} effect${step.charges === 1 ? '' : 's'} aimed at ${who(step.side)} back at the opponent.`,
        effects: [chip(step.side, 'redirect', 'Redirect ready', step.source)],
      };
    case 'STANCE_LOCK_GRANTED':
      return {
        kind: 'shield',
        side: step.side,
        narration: `${label(step.source)} locks the stance of ${who(step.side)}.`,
        effects: [chip(step.side, 'shield', 'Stance locked', step.source)],
      };
    case 'COUNTER_CYCLE_REVERSED':
      return {
        kind: 'note',
        side: null,
        narration: `${label(step.source)} reverses the counter cycle for this duel: Speed beats Attack, Defense beats Speed, Attack beats Defense.`,
      };
    case 'EFFECT_NEGATED':
      return {
        kind: 'negated',
        side: step.side,
        narration: `${step.protection.name} blocks ${step.source.name} (${words(step.kind)}) aimed at ${who(step.side)}.`,
        steps: [
          {
            type: 'EFFECT_NEGATED',
            side: step.side,
            protection: asSource(step.protection),
            negated: { kind: step.kind, target: step.side, source: asSource(step.source) },
            reason: 'PROTECTED',
          },
        ],
      };
    case 'STANCE_CHANGE_BLOCKED':
      return {
        kind: 'negated',
        side: step.side,
        narration: `${step.lock.name} keeps the stance of ${who(step.side)}: ${step.source.name} cannot change it.`,
        effects: [chip(step.side, 'blocked', `Stance kept: ${step.source.name}`, step.lock)],
      };
    case 'EFFECT_REDIRECTED':
      return {
        kind: 'redirect',
        side: step.to,
        narration: `${step.redirect.name} turns ${step.source.name} (${words(step.kind)}) from ${who(step.from)} to ${who(step.to)}.`,
        effects: [chip(step.to, 'redirect', `Redirected: ${step.source.name}`, step.redirect)],
      };
    case 'EFFECT_WITHOUT_EFFECT':
      return {
        kind: 'note',
        side: step.side,
        narration: `${label(step.source)} (${words(step.kind)}) has no effect on ${who(step.side)}: ${words(step.reason)}.`,
        effects: [chip(step.side, 'cancel', `No effect: ${step.source.name}`, step.source)],
      };
    case 'STAT_MODIFIED':
      return {
        kind: 'stat',
        side: step.side,
        narration: `${label(step.source)}: ${who(step.side)} ${STAT_NAME[step.stat]} ${signed(step.amount)} (${step.before.toString()} → ${step.after.toString()}).`,
        steps: [
          {
            type: 'STAT_MODIFIED',
            side: step.side,
            source: asSource(step.source),
            stat: step.stat,
            amount: step.amount,
            before: step.before,
            after: step.after,
          },
        ],
      };
    case 'STAT_FLOORED':
      return {
        kind: 'floor',
        side: step.side,
        narration: `${who(step.side)} ${STAT_NAME[step.stat]} cannot fall below zero (${step.summedValue.toString()} → 0).`,
        steps: [
          {
            type: 'STAT_FLOORED',
            side: step.side,
            stat: step.stat,
            summedValue: step.summedValue,
            // The LOCKED stat floor: a summed value below zero is shown as zero (docs/api.md).
            after: 0,
          },
        ],
      };
    case 'STATS_SWAPPED':
      return {
        kind: 'swap',
        side: step.side,
        narration: `${label(step.source)} swaps ${STAT_NAME[step.first]} and ${STAT_NAME[step.second]} of ${who(step.side)}.`,
        steps: [
          {
            type: 'STATS_SWAPPED',
            side: step.side,
            source: asSource(step.source),
            first: step.first,
            second: step.second,
            before: step.before,
            after: step.after,
          },
        ],
      };
    case 'STAT_CONVERTED':
      return {
        kind: 'transform',
        side: step.side,
        narration: `${label(step.source)} moves ${step.moved.toString()} ${STAT_NAME[step.from]} of ${who(step.side)} into ${STAT_NAME[step.to]}.`,
        effects: [
          {
            kind: 'stat-set',
            side: step.side,
            stat: step.from,
            value: valueOf(step.after, step.from),
          },
          { kind: 'stat-set', side: step.side, stat: step.to, value: valueOf(step.after, step.to) },
          chip(
            step.side,
            'swap',
            `${STAT_NAME[step.from]} → ${STAT_NAME[step.to]} ${step.moved.toString()}`,
            step.source,
          ),
        ],
      };
    case 'STAT_MULTIPLIED':
      return {
        kind: 'transform',
        side: step.side,
        narration: `${label(step.source)}: ${who(step.side)} ${STAT_NAME[step.stat]} ${words(step.factor)} (${step.before.toString()} → ${step.after.toString()}).`,
        effects: [
          { kind: 'stat-set', side: step.side, stat: step.stat, value: step.after },
          chip(
            step.side,
            step.after >= step.before ? 'up' : 'down',
            `${STAT_NAME[step.stat]} ${words(step.factor)}`,
            step.source,
          ),
        ],
      };
    case 'STAT_STOLEN':
      return {
        kind: 'transform',
        side: step.to,
        narration: `${label(step.source)}: ${who(step.to)} takes ${step.moved.toString()} ${STAT_NAME[step.stat]} from ${who(step.from)}${step.moved < step.requested ? ` (of ${step.requested.toString()} requested)` : ''}.`,
        effects: [
          { kind: 'stat-delta', side: step.from, stat: step.stat, delta: -step.moved },
          { kind: 'stat-delta', side: step.to, stat: step.stat, delta: step.moved },
          chip(step.from, 'down', `−${step.moved.toString()} ${STAT_NAME[step.stat]}`, step.source),
          chip(step.to, 'up', `+${step.moved.toString()} ${STAT_NAME[step.stat]}`, step.source),
        ],
      };
    case 'STATS_EQUALIZED':
      return {
        kind: 'transform',
        side: null,
        narration: `${label(step.source)} equalizes ${STAT_NAME[step.stat]} (${words(step.mode)}): ${ctx.sideLabel('PLAYER_ONE')} ${signed(step.playerOneDelta)}, ${ctx.sideLabel('PLAYER_TWO')} ${signed(step.playerTwoDelta)}.`,
        effects: [
          { kind: 'stat-delta', side: 'PLAYER_ONE', stat: step.stat, delta: step.playerOneDelta },
          { kind: 'stat-delta', side: 'PLAYER_TWO', stat: step.stat, delta: step.playerTwoDelta },
          chip(
            'PLAYER_ONE',
            step.playerOneDelta < 0 ? 'down' : 'up',
            `${signed(step.playerOneDelta)} ${STAT_NAME[step.stat]}`,
            step.source,
          ),
          chip(
            'PLAYER_TWO',
            step.playerTwoDelta < 0 ? 'down' : 'up',
            `${signed(step.playerTwoDelta)} ${STAT_NAME[step.stat]}`,
            step.source,
          ),
        ],
      };
    case 'CROSS_TRANSFORMATION_APPLIED':
      return {
        kind: 'transform',
        side: step.side,
        narration: `Stat transformations settle ${who(step.side)} ${STAT_NAME[step.stat]} at ${step.after.toString()} (was ${step.before.toString()})${step.capped ? ', capped' : ''}.`,
        effects: [{ kind: 'stat-set', side: step.side, stat: step.stat, value: step.after }],
      };
    case 'STANCE_CHANGED':
      return {
        kind: 'stance',
        side: step.side,
        narration: `${label(step.source)} changes the stance of ${who(step.side)} from ${STANCE_NAME[step.from]} to ${STANCE_NAME[step.to]}${step.random ? ' at random' : ''}.`,
        steps: [
          {
            type: 'STANCE_CHANGED',
            side: step.side,
            source: asSource(step.source),
            from: step.from,
            to: step.to,
            random: step.random,
          },
        ],
      };
    case 'COUNTER_BONUS_CANCELLED':
      return {
        kind: 'counter-cancelled',
        side: step.side,
        narration: `${label(step.source)} cancels any counter bonus for ${who(step.side)}.`,
        steps: [
          { type: 'COUNTER_BONUS_CANCELLED', side: step.side, source: asSource(step.source) },
        ],
      };
    case 'COUNTER_BONUS_CHANGED':
      return {
        kind: 'note',
        side: step.side,
        narration: `${label(step.source)} changes the counter bonus of ${who(step.side)} by ${signed(step.amount)}.`,
        effects: [chip(step.side, 'counter', `Counter bonus ${signed(step.amount)}`, step.source)],
      };
    case 'BASE_POWER_CALCULATED':
      return {
        kind: 'base-power',
        side: step.side,
        narration: `${who(step.side)}: ATK ${step.finalStats.attack.toString()} + DEF ${step.finalStats.defense.toString()} + SPD ${step.finalStats.speed.toString()} = ${step.baseTotal.toString()}, plus ${STANCE_NAME[step.finalStance]} stance stat again (${step.stanceStatValue.toString()}) = ${step.power.toString()} Duel Power.`,
        steps: [
          {
            type: 'BASE_POWER_CALCULATED',
            side: step.side,
            finalStats: step.finalStats,
            finalStance: step.finalStance,
            baseTotal: step.baseTotal,
            stanceStatValue: step.stanceStatValue,
            power: step.power,
          },
        ],
      };
    case 'COUNTER_BONUS_APPLIED':
      return {
        kind: 'counter-applied',
        side: step.side,
        narration: `${STANCE_NAME[step.stance]} beats ${STANCE_NAME[step.opponentStance]}${step.reversedCycle ? ' in the reversed cycle' : ''}: ${who(step.side)} gains ${signed(step.bonus)} counter bonus (${step.before.toString()} → ${step.after.toString()}).`,
        steps: [
          {
            type: 'COUNTER_BONUS_APPLIED',
            side: step.side,
            stance: step.stance,
            opponentStance: step.opponentStance,
            bonus: step.bonus,
            before: step.before,
            after: step.after,
          },
        ],
      };
    case 'COUNTER_BONUS_WITHHELD':
      return {
        kind: 'counter-withheld',
        side: step.side,
        narration: `${STANCE_NAME[step.stance]} beats ${STANCE_NAME[step.opponentStance]}${step.reversedCycle ? ' in the reversed cycle' : ''}, but the counter bonus of ${who(step.side)} was cancelled.`,
        effects: [
          { kind: 'counter-withheld', side: step.side },
          chip(step.side, 'cancel', 'Counter bonus withheld', null),
        ],
      };
    case 'POWER_MODIFIED':
      return {
        kind: 'power-modified',
        side: step.side,
        narration: `${label(step.source)}: ${who(step.side)} Duel Power ${signed(step.amount)} (${step.before.toString()} → ${step.after.toString()}).`,
        steps: [
          {
            type: 'POWER_MODIFIED',
            side: step.side,
            source: asSource(step.source),
            amount: step.amount,
            before: step.before,
            after: step.after,
          },
        ],
      };
    case 'FINAL_POWER':
      return {
        kind: 'final-power',
        side: step.side,
        narration: `Final Duel Power of ${who(step.side)}: ${step.power.toString()}.`,
        steps: [{ type: 'FINAL_POWER', side: step.side, power: step.power }],
      };
    case 'TIE_BROKEN': {
      const rule =
        step.rule === 'FINAL_SPEED'
          ? `higher final Speed (${step.playerOneFinalSpeed.toString()} against ${step.playerTwoFinalSpeed.toString()})`
          : 'the priority marker';
      return {
        kind: 'tie-broken',
        side: step.winner,
        narration: `Duel Power is tied. ${who(step.winner)} wins on ${rule}.`,
        steps: [
          {
            type: 'TIE_BROKEN',
            rule: step.rule,
            winner: step.winner,
            playerOneFinalSpeed: step.playerOneFinalSpeed,
            playerTwoFinalSpeed: step.playerTwoFinalSpeed,
            priorityHolder: null,
          },
        ],
      };
    }
    case 'WINNER_DECLARED':
      return {
        kind: 'winner',
        side: step.winner,
        narration: `${who(step.winner)} wins the duel, ${step.winnerPower.toString()} to ${step.loserPower.toString()}.`,
        steps: [
          {
            type: 'WINNER_DECLARED',
            winner: step.winner,
            winnerPower: step.winnerPower,
            loserPower: step.loserPower,
          },
        ],
      };
    case 'SUPPRESSED_MAGIC_CONSUMED':
      return {
        kind: 'note',
        side: step.side,
        narration: `${step.magic.name} was suppressed in combat and is still used up for ${ctx.sideLabel(step.side)}.`,
        effects: [chip(step.side, 'cancel', `Used up: ${step.magic.name}`, step.magic)],
      };
  }
}

function valueOf(
  stats: { attack: number; defense: number; speed: number },
  stat: 'ATTACK' | 'DEFENSE' | 'SPEED',
) {
  return stat === 'ATTACK' ? stats.attack : stat === 'DEFENSE' ? stats.defense : stats.speed;
}

/** Kinds whose consecutive steps for both sides play as one simultaneous beat (as in v2). */
const SIMULTANEOUS: ReadonlySet<BeatKind> = new Set(['reveal', 'final-power']);

export function stepTimelineV3(steps: readonly StepV3[], ctx: NarrationContext): Beat[] {
  const fighters: Partial<Record<PlayerSide, string>> = {};
  for (const step of steps) {
    if (isKnownStepV3(step) && step.type === 'FIGHTER_REVEALED') {
      fighters[step.side] = ctx.fighterName(step.characterId);
    }
  }
  const beats: Beat[] = [];
  for (const step of steps) {
    if (!isKnownStepV3(step)) {
      beats.push({
        kind: 'unknown',
        steps: [],
        side: null,
        durationMs: BEAT_DURATION.unknown,
        narration: `An effect this version cannot show yet (${words(step.type)}).`,
      });
      continue;
    }
    const presented = present(step, ctx, fighters);
    const previous = beats.at(-1);
    if (
      previous !== undefined &&
      previous.kind === presented.kind &&
      SIMULTANEOUS.has(presented.kind)
    ) {
      beats[beats.length - 1] = {
        ...previous,
        steps: [...previous.steps, ...(presented.steps ?? [])],
        side: null,
        narration: `${previous.narration} ${presented.narration}`,
      };
      continue;
    }
    beats.push({
      kind: presented.kind,
      steps: presented.steps ?? [],
      ...(presented.effects === undefined ? {} : { effects: presented.effects }),
      side: presented.side,
      durationMs: BEAT_DURATION[presented.kind],
      narration: presented.narration,
    });
  }
  return beats;
}

/** The beats of a stored duel result, in the step vocabulary of its contract. */
export function timelineFor(duel: DuelResult, ctx: NarrationContext): Beat[] {
  return isV3Result(duel) ? stepTimelineV3(duel.steps, ctx) : stepTimeline(duel.steps, ctx);
}
