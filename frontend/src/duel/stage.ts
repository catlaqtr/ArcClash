import {
  isKnownStep,
  type PlayerSide,
  type Source,
  type Stance,
  type Stat,
  type Stats,
} from '../api/schemas';
import { STAT_NAME, STANCE_NAME, type Beat, type ChipToneName } from './stepTimeline';

/*
 * The presentation state after the first n beats: what each side shows at that moment. A pure
 * fold over the server's steps; every value is copied from a step, never derived from game rules.
 */

export type ChipTone = ChipToneName;

export interface Chip {
  readonly key: string;
  readonly side: PlayerSide;
  readonly tone: ChipTone;
  readonly text: string;
  readonly source: string | null;
  readonly sourceType: Source['type'] | null;
}

export interface StanceChange {
  readonly from: Stance;
  readonly to: Stance;
  readonly random: boolean;
  readonly source: string;
}

export interface BasePower {
  readonly stats: Stats;
  readonly stance: Stance;
  readonly baseTotal: number;
  readonly stanceStatValue: number;
  readonly power: number;
}

export interface SideStage {
  readonly revealed: boolean;
  readonly characterId: string | null;
  readonly stats: Stats | null;
  /** Stats changed by the most recent beat (for the pulse). */
  readonly changes: Partial<Record<Stat, 'up' | 'down'>>;
  readonly submittedStance: Stance | null;
  readonly stance: Stance | null;
  readonly stanceChange: StanceChange | null;
  readonly shield: 'none' | 'active' | 'spent';
  readonly counterCancelled: boolean;
  readonly base: BasePower | null;
  readonly counterBonus: number | null;
  readonly counterWithheld: boolean;
  /** Direct Duel Power modifiers shown so far (display only). */
  readonly direct: number;
  /** The latest Duel Power the server reported for this side. */
  readonly power: number | null;
  readonly finalPower: number | null;
  /** Every effect shown so far for this side, oldest first. */
  readonly ledger: readonly Chip[];
}

export interface Stage {
  readonly sides: Readonly<Record<PlayerSide, SideStage>>;
  readonly winner: PlayerSide | null;
  readonly tie: { readonly rule: string; readonly winner: PlayerSide } | null;
  /** Chips introduced by the most recent beat. */
  readonly fresh: readonly Chip[];
  readonly beat: Beat | null;
}

const EMPTY_SIDE: SideStage = {
  revealed: false,
  characterId: null,
  stats: null,
  changes: {},
  submittedStance: null,
  stance: null,
  stanceChange: null,
  shield: 'none',
  counterCancelled: false,
  base: null,
  counterBonus: null,
  counterWithheld: false,
  direct: 0,
  power: null,
  finalPower: null,
  ledger: [],
};

const KEY: Record<Stat, keyof Stats> = { ATTACK: 'attack', DEFENSE: 'defense', SPEED: 'speed' };

export function emptyStage(): Stage {
  return {
    sides: { PLAYER_ONE: EMPTY_SIDE, PLAYER_TWO: EMPTY_SIDE },
    winner: null,
    tie: null,
    fresh: [],
    beat: null,
  };
}

export function stageAt(beats: readonly Beat[], count: number): Stage {
  let stage = emptyStage();
  beats.slice(0, Math.max(0, count)).forEach((beat, index) => {
    stage = applyBeat(stage, beat, index);
  });
  return stage;
}

export function applyBeat(stage: Stage, beat: Beat, index: number): Stage {
  const sides: Record<PlayerSide, SideStage> = {
    PLAYER_ONE: { ...stage.sides.PLAYER_ONE, changes: {} },
    PLAYER_TWO: { ...stage.sides.PLAYER_TWO, changes: {} },
  };
  let winner = stage.winner;
  let tie = stage.tie;
  const fresh: Chip[] = [];
  const chip = (
    side: PlayerSide,
    tone: ChipTone,
    text: string,
    source: Pick<Source, 'name' | 'type'> | null,
  ) => {
    const c: Chip = {
      key: `${index}-${fresh.length}`,
      side,
      tone,
      text,
      source: source?.name ?? null,
      sourceType: source?.type ?? null,
    };
    fresh.push(c);
    sides[side] = { ...sides[side], ledger: [...sides[side].ledger, c] };
  };
  const update = (side: PlayerSide, patch: Partial<SideStage>) => {
    sides[side] = { ...sides[side], ...patch };
  };

  beat.steps.forEach((step) => {
    if (!isKnownStep(step)) {
      return;
    }
    switch (step.type) {
      case 'FIGHTER_REVEALED':
        update(step.side, {
          revealed: true,
          characterId: step.characterId,
          stats: step.baseStats,
          submittedStance: step.stance,
          stance: step.stance,
        });
        break;
      case 'PROTECTION_GRANTED':
        update(step.side, { shield: 'active' });
        chip(step.side, 'shield', 'Protected', step.source);
        break;
      case 'STAT_MODIFIED': {
        const stats = sides[step.side].stats;
        update(step.side, {
          stats: stats === null ? null : { ...stats, [KEY[step.stat]]: step.after },
          changes: { [step.stat]: step.amount >= 0 ? 'up' : 'down' },
        });
        chip(
          step.side,
          step.amount >= 0 ? 'up' : 'down',
          `${step.amount >= 0 ? '+' : ''}${step.amount} ${STAT_NAME[step.stat]}`,
          step.source,
        );
        break;
      }
      case 'EFFECT_NEGATED':
        update(step.side, { shield: 'spent' });
        chip(step.side, 'blocked', `Blocked: ${step.negated.source.name}`, step.protection);
        break;
      case 'STAT_FLOORED': {
        const stats = sides[step.side].stats;
        update(step.side, {
          stats: stats === null ? null : { ...stats, [KEY[step.stat]]: step.after },
          changes: { [step.stat]: 'up' },
        });
        chip(step.side, 'floor', `${STAT_NAME[step.stat]} floored at ${step.after}`, null);
        break;
      }
      case 'STATS_SWAPPED':
        update(step.side, {
          stats: step.after,
          changes: { [step.first]: 'up', [step.second]: 'up' },
        });
        chip(
          step.side,
          'swap',
          `${STAT_NAME[step.first]} ⇄ ${STAT_NAME[step.second]}`,
          step.source,
        );
        break;
      case 'STANCE_CHANGED':
        update(step.side, {
          stance: step.to,
          stanceChange: {
            from: step.from,
            to: step.to,
            random: step.random,
            source: step.source.name,
          },
        });
        chip(
          step.side,
          'stance',
          `${STANCE_NAME[step.from]} → ${STANCE_NAME[step.to]}`,
          step.source,
        );
        break;
      case 'COUNTER_BONUS_CANCELLED':
        update(step.side, { counterCancelled: true });
        chip(step.side, 'cancel', 'Counter bonus cancelled', step.source);
        break;
      case 'BASE_POWER_CALCULATED':
        update(step.side, {
          stats: step.finalStats,
          stance: step.finalStance,
          base: {
            stats: step.finalStats,
            stance: step.finalStance,
            baseTotal: step.baseTotal,
            stanceStatValue: step.stanceStatValue,
            power: step.power,
          },
          power: step.power,
        });
        break;
      case 'COUNTER_BONUS_APPLIED':
        update(step.side, { counterBonus: step.bonus, power: step.after });
        chip(step.side, 'counter', `+${step.bonus} Counter`, null);
        break;
      case 'COUNTER_BONUS_WITHHELD':
        update(step.side, { counterWithheld: true });
        chip(step.side, 'cancel', `+${step.bonus} counter withheld`, null);
        break;
      case 'POWER_MODIFIED':
        update(step.side, { direct: sides[step.side].direct + step.amount, power: step.after });
        chip(
          step.side,
          'power',
          `${step.amount >= 0 ? '+' : ''}${step.amount} Duel Power`,
          step.source,
        );
        break;
      case 'FINAL_POWER':
        update(step.side, { power: step.power, finalPower: step.power });
        break;
      case 'TIE_BROKEN':
        tie = { rule: step.rule, winner: step.winner };
        break;
      case 'WINNER_DECLARED':
        winner = step.winner;
        break;
    }
  });

  (beat.effects ?? []).forEach((effect) => {
    switch (effect.kind) {
      case 'chip':
        chip(effect.side, effect.tone, effect.text, effect.source);
        break;
      case 'stat-set': {
        const stats = sides[effect.side].stats;
        const before = stats === null ? null : stats[KEY[effect.stat]];
        update(effect.side, {
          stats: stats === null ? null : { ...stats, [KEY[effect.stat]]: effect.value },
          changes: {
            ...sides[effect.side].changes,
            [effect.stat]: before !== null && effect.value < before ? 'down' : 'up',
          },
        });
        break;
      }
      case 'stat-delta': {
        const stats = sides[effect.side].stats;
        update(effect.side, {
          stats:
            stats === null
              ? null
              : { ...stats, [KEY[effect.stat]]: stats[KEY[effect.stat]] + effect.delta },
          changes: {
            ...sides[effect.side].changes,
            [effect.stat]: effect.delta < 0 ? 'down' : 'up',
          },
        });
        break;
      }
      case 'counter-withheld':
        update(effect.side, { counterWithheld: true });
        break;
    }
  });

  return { sides, winner, tie, fresh, beat };
}
