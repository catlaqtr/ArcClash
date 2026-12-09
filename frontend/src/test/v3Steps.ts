import type { DuelResultV3, KnownStepV3, SourceV3 } from '../api/schemas';

/*
 * One format-3 step of every type (docs/api.md, ContractV3Codec), for presentation tests. The
 * Record type makes the compiler insist on every v3 step type.
 */

const ability: SourceV3 = {
  id: 'lab-ninja-gamma',
  name: 'Gamma Hush',
  kind: 'CHARACTER_ABILITY',
  controller: 'PLAYER_ONE',
};
const magic: SourceV3 = {
  id: 'lab-flame-edge',
  name: 'Lab Flame Edge',
  kind: 'MAGIC',
  controller: 'PLAYER_TWO',
};
const event: SourceV3 = {
  id: 'lab-mirror-day',
  name: 'Lab Mirror Day',
  kind: 'EVENT',
  controller: null,
};
const synergy: SourceV3 = {
  id: 'lab-ninja-ii',
  name: 'Ninja II',
  kind: 'ROSTER_SYNERGY',
  controller: 'PLAYER_ONE',
};
const pair: SourceV3 = {
  id: 'lab-pair-np',
  name: 'Ninja → Pirate',
  kind: 'BATTLE_ORDER_SYNERGY',
  controller: 'PLAYER_ONE',
};

export const V3_STEP_SAMPLES: {
  readonly [K in KnownStepV3['type']]: Extract<KnownStepV3, { type: K }>;
} = {
  FIGHTER_REVEALED: {
    type: 'FIGHTER_REVEALED',
    side: 'PLAYER_ONE',
    characterId: 'lab-ninja-alpha',
    faction: 'Ninja',
    baseStats: { attack: 7, defense: 5, speed: 8 },
    stance: 'ATTACK',
  },
  SUPPRESSION_ACTIVATED: {
    type: 'SUPPRESSION_ACTIVATED',
    suppressor: ability,
    clauseIndex: 0,
    subject: 'PLAYER_ONE',
    scope: 'OPPONENT_MAGIC',
    reach: null,
  },
  SOURCE_SUPPRESSED: { type: 'SOURCE_SUPPRESSED', target: magic, by: [ability] },
  SUPPRESSION_IGNORED: {
    type: 'SUPPRESSION_IGNORED',
    target: { ...magic, name: 'Lab Sealed Scroll' },
    by: event,
  },
  EVENT_EFFECTS_REMOVED: { type: 'EVENT_EFFECTS_REMOVED', side: 'PLAYER_ONE', event, by: ability },
  SOURCE_AMPLIFIED: { type: 'SOURCE_AMPLIFIED', target: synergy, by: ability, amount: 1 },
  CLAUSE_TRIGGERED: {
    type: 'CLAUSE_TRIGGERED',
    source: ability,
    clauseIndex: 0,
    checkpoint: 'AFTER_STANCES',
  },
  RANDOM_OUTCOME: {
    type: 'RANDOM_OUTCOME',
    source: event,
    stage: 'STANCE',
    side: 'PLAYER_TWO',
    bound: 3,
    value: 1,
    outcome: 'DEFENSE',
  },
  PROTECTION_GRANTED: {
    type: 'PROTECTION_GRANTED',
    side: 'PLAYER_TWO',
    source: magic,
    charges: 1,
    kinds: ['STAT_CHANGE'],
  },
  REDIRECT_GRANTED: {
    type: 'REDIRECT_GRANTED',
    side: 'PLAYER_ONE',
    source: ability,
    charges: 1,
    kinds: [],
  },
  STANCE_LOCK_GRANTED: { type: 'STANCE_LOCK_GRANTED', side: 'PLAYER_ONE', source: ability },
  COUNTER_CYCLE_REVERSED: { type: 'COUNTER_CYCLE_REVERSED', source: event },
  EFFECT_NEGATED: {
    type: 'EFFECT_NEGATED',
    effectId: 3,
    side: 'PLAYER_TWO',
    source: ability,
    kind: 'STAT_CHANGE',
    protection: magic,
  },
  STANCE_CHANGE_BLOCKED: {
    type: 'STANCE_CHANGE_BLOCKED',
    effectId: 4,
    side: 'PLAYER_ONE',
    source: event,
    lock: ability,
  },
  EFFECT_REDIRECTED: {
    type: 'EFFECT_REDIRECTED',
    effectId: 5,
    newEffectId: 9,
    source: magic,
    kind: 'STAT_CHANGE',
    from: 'PLAYER_ONE',
    to: 'PLAYER_TWO',
    redirect: ability,
  },
  EFFECT_WITHOUT_EFFECT: {
    type: 'EFFECT_WITHOUT_EFFECT',
    effectId: 6,
    side: 'PLAYER_TWO',
    source: magic,
    kind: 'STEAL',
    reason: 'NOTHING_TO_TAKE',
  },
  STAT_MODIFIED: {
    type: 'STAT_MODIFIED',
    effectId: 7,
    side: 'PLAYER_ONE',
    source: synergy,
    stat: 'SPEED',
    amount: 2,
    before: 8,
    after: 10,
  },
  STAT_FLOORED: { type: 'STAT_FLOORED', side: 'PLAYER_TWO', stat: 'DEFENSE', summedValue: -2 },
  STATS_SWAPPED: {
    type: 'STATS_SWAPPED',
    effectId: 8,
    side: 'PLAYER_TWO',
    source: magic,
    first: 'ATTACK',
    second: 'SPEED',
    before: { attack: 6, defense: 0, speed: 9 },
    after: { attack: 9, defense: 0, speed: 6 },
  },
  STAT_CONVERTED: {
    type: 'STAT_CONVERTED',
    effectId: 10,
    side: 'PLAYER_ONE',
    source: ability,
    from: 'DEFENSE',
    to: 'ATTACK',
    moved: 3,
    before: { attack: 7, defense: 5, speed: 10 },
    after: { attack: 10, defense: 2, speed: 10 },
  },
  STAT_MULTIPLIED: {
    type: 'STAT_MULTIPLIED',
    effectId: 11,
    side: 'PLAYER_TWO',
    source: magic,
    stat: 'ATTACK',
    factor: 'DOUBLE',
    before: 9,
    after: 18,
  },
  STAT_STOLEN: {
    type: 'STAT_STOLEN',
    effectId: 12,
    from: 'PLAYER_TWO',
    to: 'PLAYER_ONE',
    source: ability,
    stat: 'SPEED',
    requested: 3,
    moved: 2,
  },
  STATS_EQUALIZED: {
    type: 'STATS_EQUALIZED',
    effectId: 13,
    source: event,
    stat: 'ATTACK',
    mode: 'BOTH_TO_AVERAGE',
    playerOneDelta: 4,
    playerTwoDelta: -4,
  },
  CROSS_TRANSFORMATION_APPLIED: {
    type: 'CROSS_TRANSFORMATION_APPLIED',
    side: 'PLAYER_ONE',
    stat: 'ATTACK',
    before: 14,
    after: 12,
    capped: true,
  },
  STANCE_CHANGED: {
    type: 'STANCE_CHANGED',
    effectId: 14,
    side: 'PLAYER_TWO',
    source: event,
    from: 'DEFENSE',
    to: 'SPEED',
    random: true,
  },
  COUNTER_BONUS_CANCELLED: {
    type: 'COUNTER_BONUS_CANCELLED',
    effectId: 15,
    side: 'PLAYER_TWO',
    source: ability,
  },
  COUNTER_BONUS_CHANGED: {
    type: 'COUNTER_BONUS_CHANGED',
    effectId: 16,
    side: 'PLAYER_ONE',
    source: pair,
    amount: 2,
  },
  BASE_POWER_CALCULATED: {
    type: 'BASE_POWER_CALCULATED',
    side: 'PLAYER_ONE',
    finalStats: { attack: 12, defense: 2, speed: 12 },
    finalStance: 'ATTACK',
    baseTotal: 26,
    stanceStatValue: 12,
    power: 38,
  },
  COUNTER_BONUS_APPLIED: {
    type: 'COUNTER_BONUS_APPLIED',
    side: 'PLAYER_ONE',
    stance: 'ATTACK',
    opponentStance: 'DEFENSE',
    reversedCycle: true,
    bonus: 6,
    before: 38,
    after: 44,
  },
  COUNTER_BONUS_WITHHELD: {
    type: 'COUNTER_BONUS_WITHHELD',
    side: 'PLAYER_TWO',
    stance: 'SPEED',
    opponentStance: 'ATTACK',
    reversedCycle: true,
  },
  POWER_MODIFIED: {
    type: 'POWER_MODIFIED',
    effectId: 17,
    side: 'PLAYER_ONE',
    source: synergy,
    amount: 1,
    before: 44,
    after: 45,
  },
  FINAL_POWER: { type: 'FINAL_POWER', side: 'PLAYER_ONE', power: 45 },
  TIE_BROKEN: {
    type: 'TIE_BROKEN',
    rule: 'FINAL_SPEED',
    winner: 'PLAYER_ONE',
    playerOneFinalSpeed: 12,
    playerTwoFinalSpeed: 6,
  },
  WINNER_DECLARED: {
    type: 'WINNER_DECLARED',
    winner: 'PLAYER_ONE',
    winnerPower: 45,
    loserPower: 33,
  },
  SUPPRESSED_MAGIC_CONSUMED: { type: 'SUPPRESSED_MAGIC_CONSUMED', side: 'PLAYER_TWO', magic },
};

const labCard = (id: string, name: string, faction: string) => ({
  id,
  name,
  factions: [faction],
  attack: 7,
  defense: 5,
  speed: 8,
  ability: { name: `${name} ability`, rulesText: 'Your fighter gets +1 Speed.' },
});

/** A complete contract-v3 duel result whose log holds every step type, in a plausible order. */
export function v3DuelResult(): DuelResultV3 {
  const steps = Object.values(V3_STEP_SAMPLES);
  const reveal2: KnownStepV3 = {
    type: 'FIGHTER_REVEALED',
    side: 'PLAYER_TWO',
    characterId: 'lab-knight-alpha',
    faction: 'Knight',
    baseStats: { attack: 6, defense: 7, speed: 6 },
    stance: 'DEFENSE',
  };
  const final2: KnownStepV3 = { type: 'FINAL_POWER', side: 'PLAYER_TWO', power: 33 };
  const finalIndex = steps.findIndex((s) => s.type === 'FINAL_POWER');
  const ordered = [
    steps[0]!,
    reveal2,
    ...steps.slice(1, finalIndex + 1),
    final2,
    ...steps.slice(finalIndex + 1),
  ];
  return {
    contract: 'V3',
    setNumber: 1,
    duelNumber: 1,
    event: {
      id: 'lab-mirror-day',
      name: 'Lab Mirror Day',
      description: 'Reverses the counter cycle.',
    },
    winner: 'PLAYER_ONE',
    tieBreak: 'NONE',
    playerOne: {
      fighter: labCard('lab-ninja-alpha', 'Lab Ninja Alpha', 'Ninja'),
      stance: 'ATTACK',
      finalStance: 'ATTACK',
      magic: null,
      finalStats: { attack: 12, defense: 2, speed: 12 },
      finalPower: 45,
      counterBonus: 6,
      directPowerModifier: 1,
    },
    playerTwo: {
      fighter: labCard('lab-knight-alpha', 'Lab Knight Alpha', 'Knight'),
      stance: 'DEFENSE',
      finalStance: 'SPEED',
      magic: {
        id: 'lab-flame-edge',
        name: 'Lab Flame Edge',
        description: 'Your fighter gets +2 Attack.',
      },
      finalStats: { attack: 18, defense: 0, speed: 6 },
      finalPower: 33,
      counterBonus: 0,
      directPowerModifier: 0,
    },
    steps: ordered,
  };
}
