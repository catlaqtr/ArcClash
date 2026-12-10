import {
  isKnownStep,
  type KnownStep,
  type PlayerSide,
  type Source,
  type Stance,
  type Stat,
  type Step,
} from '../api/schemas';

/*
 * Turns the server's ordered resolution log into presentation beats. Pure and exhaustive over
 * every step type in docs/api.md. Every number a beat shows comes from its steps; nothing here
 * computes a Duel Power, a counter or a winner.
 */

export type BeatKind =
  | 'reveal'
  | 'suppressed'
  | 'amplified'
  | 'random'
  | 'redirect'
  | 'transform'
  | 'note'
  | 'shield'
  | 'stat'
  | 'negated'
  | 'floor'
  | 'swap'
  | 'stance'
  | 'counter-cancelled'
  | 'base-power'
  | 'counter-applied'
  | 'counter-withheld'
  | 'power-modified'
  | 'final-power'
  | 'tie-broken'
  | 'winner'
  | 'unknown';

/**
 * A presentation change that has no contract-v2 step (contract v3, E4). Every value is copied from
 * a server step: `stat-set` shows a value the server reported, `stat-delta` moves a shown stat by
 * an amount the server reported (the stat is replaced by the server's final stats at the base
 * power), and `chip` only labels the effect.
 */
export type StageEffect =
  | {
      readonly kind: 'chip';
      readonly side: PlayerSide;
      readonly tone: ChipToneName;
      readonly text: string;
      readonly source: { readonly name: string; readonly type: Source['type'] } | null;
    }
  | {
      readonly kind: 'stat-set';
      readonly side: PlayerSide;
      readonly stat: Stat;
      readonly value: number;
    }
  | {
      readonly kind: 'stat-delta';
      readonly side: PlayerSide;
      readonly stat: Stat;
      readonly delta: number;
    }
  | { readonly kind: 'counter-withheld'; readonly side: PlayerSide };

export type ChipToneName =
  | 'up'
  | 'down'
  | 'swap'
  | 'blocked'
  | 'stance'
  | 'cancel'
  | 'shield'
  | 'counter'
  | 'power'
  | 'floor'
  | 'suppressed'
  | 'amplified'
  | 'random'
  | 'redirect';

export interface Beat {
  readonly kind: BeatKind;
  /**
   * One step, or both sides' steps for the simultaneous reveal and the final powers. For contract
   * v3, the v2-shaped presentation steps copied from the server's format-3 steps.
   */
  readonly steps: readonly Step[];
  /** Contract v3: presentation changes that no v2 step expresses. */
  readonly effects?: readonly StageEffect[];
  readonly side: PlayerSide | null;
  /** Duration at 1× speed. */
  readonly durationMs: number;
  /** Plain-text narration for the log and screen readers. */
  readonly narration: string;
}

export interface NarrationContext {
  /** Display name of the fighter a character id belongs to. */
  readonly fighterName: (characterId: string) => string;
  /** "You" / "Opponent", or seat names. */
  readonly sideLabel: (side: PlayerSide) => string;
}

export const BEAT_DURATION: Record<BeatKind, number> = {
  reveal: 1500,
  suppressed: 1300,
  amplified: 1100,
  random: 1400,
  redirect: 1300,
  transform: 1200,
  note: 800,
  shield: 1100,
  stat: 1050,
  negated: 1600,
  floor: 900,
  swap: 1300,
  stance: 1400,
  'counter-cancelled': 1100,
  'base-power': 1500,
  'counter-applied': 1400,
  'counter-withheld': 1100,
  'power-modified': 1100,
  'final-power': 1100,
  'tie-broken': 1600,
  winner: 2000,
  unknown: 900,
};

export const STAT_NAME: Record<Stat, string> = { ATTACK: 'ATK', DEFENSE: 'DEF', SPEED: 'SPD' };
export const STANCE_NAME: Record<Stance, string> = {
  ATTACK: 'Attack',
  DEFENSE: 'Defense',
  SPEED: 'Speed',
};

const SOURCE_KIND: Record<Source['type'], string> = {
  ROSTER_SYNERGY: 'roster synergy',
  BATTLE_ORDER_SYNERGY: 'battle-order synergy',
  BATTLEFIELD_EVENT: 'battlefield event',
  CHARACTER_ABILITY: 'character ability',
  MAGIC: 'magic',
};

export function sourceLabel(source: Source): string {
  return `${source.name} (${SOURCE_KIND[source.type]})`;
}

const signed = (n: number) => (n > 0 ? `+${n}` : `${n}`);

function describeNegated(negated: {
  kind: string;
  stat?: Stat | undefined;
  amount?: number | undefined;
  first?: Stat | undefined;
  second?: Stat | undefined;
  stance?: Stance | undefined;
}): string {
  if (negated.first !== undefined && negated.second !== undefined) {
    return `swap ${STAT_NAME[negated.first]} and ${STAT_NAME[negated.second]}`;
  }
  if (negated.stat !== undefined && negated.amount !== undefined) {
    return `${STAT_NAME[negated.stat]} ${signed(negated.amount)}`;
  }
  if (negated.amount !== undefined) {
    return `Duel Power ${signed(negated.amount)}`;
  }
  if (negated.stance !== undefined) {
    return `force ${STANCE_NAME[negated.stance]} stance`;
  }
  return negated.kind.toLowerCase().replaceAll('_', ' ');
}

function narrate(
  step: KnownStep,
  ctx: NarrationContext,
  fighters: Partial<Record<PlayerSide, string>>,
): string {
  const who = (side: PlayerSide) => `${fighters[side] ?? 'The fighter'} (${ctx.sideLabel(side)})`;
  switch (step.type) {
    case 'FIGHTER_REVEALED':
      return `${who(step.side)} is revealed in ${STANCE_NAME[step.stance]} stance.`;
    case 'PROTECTION_GRANTED':
      return `${sourceLabel(step.source)} protects ${who(step.side)}.`;
    case 'STAT_MODIFIED':
      return `${sourceLabel(step.source)}: ${who(step.side)} ${STAT_NAME[step.stat]} ${signed(step.amount)} (${step.before} → ${step.after}).`;
    case 'EFFECT_NEGATED':
      return `${step.protection.name} blocks ${step.negated.source.name} (${describeNegated(step.negated)}) aimed at ${who(step.side)}.`;
    case 'STAT_FLOORED':
      return `${who(step.side)} ${STAT_NAME[step.stat]} cannot fall below zero (${step.summedValue} → ${step.after}).`;
    case 'STATS_SWAPPED':
      return `${sourceLabel(step.source)} swaps ${STAT_NAME[step.first]} and ${STAT_NAME[step.second]} of ${who(step.side)}.`;
    case 'STANCE_CHANGED':
      return `${sourceLabel(step.source)} changes the stance of ${who(step.side)} from ${STANCE_NAME[step.from]} to ${STANCE_NAME[step.to]}${step.random ? ' at random' : ''}.`;
    case 'COUNTER_BONUS_CANCELLED':
      return `${sourceLabel(step.source)} cancels any counter bonus for ${who(step.side)}.`;
    case 'BASE_POWER_CALCULATED':
      return `${who(step.side)}: ATK ${step.finalStats.attack} + DEF ${step.finalStats.defense} + SPD ${step.finalStats.speed} = ${step.baseTotal}, plus ${STANCE_NAME[step.finalStance]} stance stat again (${step.stanceStatValue}) = ${step.power} Duel Power.`;
    case 'COUNTER_BONUS_APPLIED':
      return `${STANCE_NAME[step.stance]} beats ${STANCE_NAME[step.opponentStance]}: ${who(step.side)} gains ${signed(step.bonus)} counter bonus (${step.before} → ${step.after}).`;
    case 'COUNTER_BONUS_WITHHELD':
      return `${STANCE_NAME[step.stance]} beats ${STANCE_NAME[step.opponentStance]}, but the ${signed(step.bonus)} counter bonus of ${who(step.side)} was cancelled.`;
    case 'POWER_MODIFIED':
      return `${sourceLabel(step.source)}: ${who(step.side)} Duel Power ${signed(step.amount)} (${step.before} → ${step.after}).`;
    case 'FINAL_POWER':
      return `Final Duel Power of ${who(step.side)}: ${step.power}.`;
    case 'TIE_BROKEN': {
      const rule =
        step.rule === 'FINAL_SPEED'
          ? `higher final Speed (${step.playerOneFinalSpeed} against ${step.playerTwoFinalSpeed})`
          : 'the priority marker';
      return `Duel Power is tied. ${who(step.winner)} wins on ${rule}.`;
    }
    case 'WINNER_DECLARED':
      return `${who(step.winner)} wins the duel, ${step.winnerPower} to ${step.loserPower}.`;
  }
}

function kindOf(step: KnownStep): BeatKind {
  switch (step.type) {
    case 'FIGHTER_REVEALED':
      return 'reveal';
    case 'PROTECTION_GRANTED':
      return 'shield';
    case 'STAT_MODIFIED':
      return 'stat';
    case 'EFFECT_NEGATED':
      return 'negated';
    case 'STAT_FLOORED':
      return 'floor';
    case 'STATS_SWAPPED':
      return 'swap';
    case 'STANCE_CHANGED':
      return 'stance';
    case 'COUNTER_BONUS_CANCELLED':
      return 'counter-cancelled';
    case 'BASE_POWER_CALCULATED':
      return 'base-power';
    case 'COUNTER_BONUS_APPLIED':
      return 'counter-applied';
    case 'COUNTER_BONUS_WITHHELD':
      return 'counter-withheld';
    case 'POWER_MODIFIED':
      return 'power-modified';
    case 'FINAL_POWER':
      return 'final-power';
    case 'TIE_BROKEN':
      return 'tie-broken';
    case 'WINNER_DECLARED':
      return 'winner';
  }
}

function sideOf(step: KnownStep): PlayerSide | null {
  return 'side' in step ? step.side : 'winner' in step ? step.winner : null;
}

/** Kinds whose consecutive steps for both sides play as one simultaneous beat. */
const SIMULTANEOUS: ReadonlySet<BeatKind> = new Set(['reveal', 'final-power']);

export function stepTimeline(steps: readonly Step[], ctx: NarrationContext): Beat[] {
  const fighters: Partial<Record<PlayerSide, string>> = {};
  for (const step of steps) {
    if (isKnownStep(step) && step.type === 'FIGHTER_REVEALED') {
      fighters[step.side] = ctx.fighterName(step.characterId);
    }
  }

  const beats: Beat[] = [];
  for (const step of steps) {
    if (!isKnownStep(step)) {
      beats.push({
        kind: 'unknown',
        steps: [step],
        side: null,
        durationMs: BEAT_DURATION.unknown,
        narration: `An effect this version cannot show yet (${step.type.toLowerCase().replaceAll('_', ' ')}).`,
      });
      continue;
    }
    const kind = kindOf(step);
    const narration = narrate(step, ctx, fighters);
    const previous = beats.at(-1);
    if (previous !== undefined && previous.kind === kind && SIMULTANEOUS.has(kind)) {
      beats[beats.length - 1] = {
        ...previous,
        steps: [...previous.steps, step],
        side: null,
        narration: `${previous.narration} ${narration}`,
      };
      continue;
    }
    beats.push({
      kind,
      steps: [step],
      side: sideOf(step),
      durationMs: BEAT_DURATION[kind],
      narration,
    });
  }
  return beats;
}
