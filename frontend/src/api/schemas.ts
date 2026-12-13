import { z } from 'zod';

/*
 * Runtime validation of every server response (docs/api.md). Unknown object keys are stripped, so
 * additive server changes never break the client. Fields added after Phase 2 (finalStance,
 * yourSynergies, the Phase 3 step types) are optional, so prototype-1 and prototype-2 views both
 * parse. A step with an unknown type is kept as an UnknownStep and only narrated, never animated.
 *
 * Contract v3 (E4): a duel result with `contract: 'V3'` carries steps in the format-3 vocabulary
 * (shared names, different fields), parsed by the V3 schemas and presented only by
 * duel/stepTimelineV3. A result without `contract` is contract v2. Never pass v3 steps to the v2
 * timeline: they are structurally assignable to UnknownStep, so only `isV3Result` tells them apart.
 */

export const PlayerSideSchema = z.enum(['PLAYER_ONE', 'PLAYER_TWO']);
export const StanceSchema = z.enum(['ATTACK', 'DEFENSE', 'SPEED']);
export const StatSchema = z.enum(['ATTACK', 'DEFENSE', 'SPEED']);
export const SourceTypeSchema = z.enum([
  'ROSTER_SYNERGY',
  'BATTLE_ORDER_SYNERGY',
  'BATTLEFIELD_EVENT',
  'CHARACTER_ABILITY',
  'MAGIC',
]);
export const TieBreakSchema = z.enum(['NONE', 'FINAL_SPEED', 'PRIORITY_MARKER']);
export const MatchModeSchema = z.enum(['QUICK_DUEL', 'CHAMPIONSHIP']);
export const MatchStatusSchema = z.enum([
  'LEGACY',
  'DRAFTING',
  'MAGIC_SELECTION',
  'EVENT_SELECTION',
  'AWAITING_DUEL_SUBMISSION',
  'MATCH_COMPLETE',
]);
export const AwaitingSchema = z.enum([
  'YOUR_DRAFT_PICK',
  'YOUR_MAGIC_SELECTION',
  'YOUR_EVENT_CHOICE',
  'YOUR_DUEL_SUBMISSION',
  'NOTHING',
]);

export const StatsSchema = z.object({
  attack: z.number().int(),
  defense: z.number().int(),
  speed: z.number().int(),
});

export const AbilitySchema = z.object({ name: z.string(), rulesText: z.string() });

export const CardSchema = z.object({
  id: z.string(),
  name: z.string(),
  factions: z.array(z.string()),
  attack: z.number().int(),
  defense: z.number().int(),
  speed: z.number().int(),
  /** Contract v3: the character's ability with its generated rules text. */
  ability: AbilitySchema.nullish(),
});

export const MagicCardSchema = z.object({
  id: z.string(),
  name: z.string(),
  description: z.string(),
  /** Contract v3: faction magic only fighters of this faction may use. */
  faction: z.string().nullish(),
  /** Contract v3: the card cannot be suppressed. */
  unsuppressible: z.boolean().optional(),
});

export const EventSchema = z.object({
  id: z.string(),
  name: z.string(),
  description: z.string(),
});

// --- effects (content and yourSynergies) ---------------------------------------------------------

export const EffectSchema = z.object({
  kind: z.enum([
    'STAT_CHANGE',
    'POWER_CHANGE',
    'SWAP',
    'SHIELD',
    'FORCE_STANCE',
    'RANDOMIZE_STANCE',
    'CANCEL_COUNTER_BONUS',
  ]),
  target: z.enum(['SELF', 'OPPONENT', 'ALL_FIGHTERS', 'FACTION_FIGHTERS']),
  faction: z.string().optional(),
  stat: StatSchema.optional(),
  amount: z.number().int().optional(),
  first: StatSchema.optional(),
  second: StatSchema.optional(),
  stance: StanceSchema.optional(),
});

export const TierSchema = z.object({
  minimumCount: z.number().int(),
  name: z.string(),
  effects: z.array(EffectSchema),
});

export const BattleOrderSynergySchema = z.object({
  id: z.string(),
  name: z.string(),
  fromFaction: z.string(),
  toFaction: z.string(),
  effects: z.array(EffectSchema),
});

// --- duel steps ----------------------------------------------------------------------------------

export const SourceSchema = z.object({
  type: SourceTypeSchema,
  id: z.string(),
  name: z.string(),
  controller: PlayerSideSchema.nullable(),
});

const side = PlayerSideSchema;

export const FighterRevealedStep = z.object({
  type: z.literal('FIGHTER_REVEALED'),
  side,
  characterId: z.string(),
  baseStats: StatsSchema,
  stance: StanceSchema,
});
export const ProtectionGrantedStep = z.object({
  type: z.literal('PROTECTION_GRANTED'),
  side,
  source: SourceSchema,
});
export const StatModifiedStep = z.object({
  type: z.literal('STAT_MODIFIED'),
  side,
  source: SourceSchema,
  stat: StatSchema,
  amount: z.number().int(),
  before: z.number().int(),
  after: z.number().int(),
});
export const NegatedEffectSchema = z.object({
  kind: z.string(),
  target: PlayerSideSchema,
  source: SourceSchema,
  stat: StatSchema.optional(),
  amount: z.number().int().optional(),
  first: StatSchema.optional(),
  second: StatSchema.optional(),
  stance: StanceSchema.optional(),
});
export const EffectNegatedStep = z.object({
  type: z.literal('EFFECT_NEGATED'),
  side,
  protection: SourceSchema,
  negated: NegatedEffectSchema,
  reason: z.string(),
});
export const StatFlooredStep = z.object({
  type: z.literal('STAT_FLOORED'),
  side,
  stat: StatSchema,
  summedValue: z.number().int(),
  after: z.number().int(),
});
export const StatsSwappedStep = z.object({
  type: z.literal('STATS_SWAPPED'),
  side,
  source: SourceSchema,
  first: StatSchema,
  second: StatSchema,
  before: StatsSchema,
  after: StatsSchema,
});
export const StanceChangedStep = z.object({
  type: z.literal('STANCE_CHANGED'),
  side,
  source: SourceSchema,
  from: StanceSchema,
  to: StanceSchema,
  random: z.boolean(),
});
export const CounterBonusCancelledStep = z.object({
  type: z.literal('COUNTER_BONUS_CANCELLED'),
  side,
  source: SourceSchema,
});
export const BasePowerCalculatedStep = z.object({
  type: z.literal('BASE_POWER_CALCULATED'),
  side,
  finalStats: StatsSchema,
  finalStance: StanceSchema,
  baseTotal: z.number().int(),
  stanceStatValue: z.number().int(),
  power: z.number().int(),
});
export const CounterBonusAppliedStep = z.object({
  type: z.literal('COUNTER_BONUS_APPLIED'),
  side,
  stance: StanceSchema,
  opponentStance: StanceSchema,
  bonus: z.number().int(),
  before: z.number().int(),
  after: z.number().int(),
});
export const CounterBonusWithheldStep = z.object({
  type: z.literal('COUNTER_BONUS_WITHHELD'),
  side,
  stance: StanceSchema,
  opponentStance: StanceSchema,
  bonus: z.number().int(),
});
export const PowerModifiedStep = z.object({
  type: z.literal('POWER_MODIFIED'),
  side,
  source: SourceSchema,
  amount: z.number().int(),
  before: z.number().int(),
  after: z.number().int(),
});
export const FinalPowerStep = z.object({
  type: z.literal('FINAL_POWER'),
  side,
  power: z.number().int(),
});
export const TieBrokenStep = z.object({
  type: z.literal('TIE_BROKEN'),
  rule: TieBreakSchema,
  winner: PlayerSideSchema,
  playerOneFinalSpeed: z.number().int(),
  playerTwoFinalSpeed: z.number().int(),
  priorityHolder: PlayerSideSchema.nullable(),
});
export const WinnerDeclaredStep = z.object({
  type: z.literal('WINNER_DECLARED'),
  winner: PlayerSideSchema,
  winnerPower: z.number().int(),
  loserPower: z.number().int(),
});

export const KNOWN_STEP_TYPES = [
  'FIGHTER_REVEALED',
  'PROTECTION_GRANTED',
  'STAT_MODIFIED',
  'EFFECT_NEGATED',
  'STAT_FLOORED',
  'STATS_SWAPPED',
  'STANCE_CHANGED',
  'COUNTER_BONUS_CANCELLED',
  'BASE_POWER_CALCULATED',
  'COUNTER_BONUS_APPLIED',
  'COUNTER_BONUS_WITHHELD',
  'POWER_MODIFIED',
  'FINAL_POWER',
  'TIE_BROKEN',
  'WINNER_DECLARED',
] as const;

/** A step type this client does not know (a newer server): narrated generically, never animated. */
export const UnknownStep = z.object({
  type: z.string().refine((type) => !(KNOWN_STEP_TYPES as readonly string[]).includes(type), {
    message: 'a known step type with invalid fields',
  }),
});

export const KnownStepSchema = z.discriminatedUnion('type', [
  FighterRevealedStep,
  ProtectionGrantedStep,
  StatModifiedStep,
  EffectNegatedStep,
  StatFlooredStep,
  StatsSwappedStep,
  StanceChangedStep,
  CounterBonusCancelledStep,
  BasePowerCalculatedStep,
  CounterBonusAppliedStep,
  CounterBonusWithheldStep,
  PowerModifiedStep,
  FinalPowerStep,
  TieBrokenStep,
  WinnerDeclaredStep,
]);

export const StepSchema = z.union([KnownStepSchema, UnknownStep]);

// --- contract v3 duel steps (format 3) -----------------------------------------------------------

export const SourceKindV3Schema = z.enum([
  'ROSTER_SYNERGY',
  'BATTLE_ORDER_SYNERGY',
  'EVENT',
  'CHARACTER_ABILITY',
  'MAGIC',
]);

export const SourceV3Schema = z.object({
  id: z.string(),
  name: z.string(),
  kind: SourceKindV3Schema,
  controller: PlayerSideSchema.nullish(),
});

const n = z.number().int();
const effectId = n;
const v3 = <T extends string, S extends z.ZodRawShape>(type: T, shape: S) =>
  z.object({ type: z.literal(type), ...shape });

export const V3Steps = {
  FIGHTER_REVEALED: v3('FIGHTER_REVEALED', {
    side,
    characterId: z.string(),
    faction: z.string(),
    baseStats: StatsSchema,
    stance: StanceSchema,
  }),
  SUPPRESSION_ACTIVATED: v3('SUPPRESSION_ACTIVATED', {
    suppressor: SourceV3Schema,
    clauseIndex: n,
    /** The side whose sources the scope is read from (absent when it names both). */
    subject: PlayerSideSchema.nullish(),
    scope: z.string(),
    reach: z.string().nullish(),
  }),
  SOURCE_SUPPRESSED: v3('SOURCE_SUPPRESSED', {
    target: SourceV3Schema,
    by: z.array(SourceV3Schema),
  }),
  SUPPRESSION_IGNORED: v3('SUPPRESSION_IGNORED', { target: SourceV3Schema, by: SourceV3Schema }),
  EVENT_EFFECTS_REMOVED: v3('EVENT_EFFECTS_REMOVED', {
    side,
    event: SourceV3Schema,
    by: SourceV3Schema,
  }),
  SOURCE_AMPLIFIED: v3('SOURCE_AMPLIFIED', {
    target: SourceV3Schema,
    by: SourceV3Schema,
    amount: n,
  }),
  CLAUSE_TRIGGERED: v3('CLAUSE_TRIGGERED', {
    source: SourceV3Schema,
    clauseIndex: n,
    checkpoint: z.string(),
    subject: PlayerSideSchema.nullish(),
  }),
  RANDOM_OUTCOME: v3('RANDOM_OUTCOME', {
    source: SourceV3Schema,
    stage: z.string(),
    side: PlayerSideSchema.nullish(),
    bound: n,
    value: n,
    outcome: z.string(),
  }),
  PROTECTION_GRANTED: v3('PROTECTION_GRANTED', {
    side,
    source: SourceV3Schema,
    charges: n,
    kinds: z.array(z.string()),
  }),
  REDIRECT_GRANTED: v3('REDIRECT_GRANTED', {
    side,
    source: SourceV3Schema,
    charges: n,
    kinds: z.array(z.string()),
  }),
  STANCE_LOCK_GRANTED: v3('STANCE_LOCK_GRANTED', { side, source: SourceV3Schema }),
  COUNTER_CYCLE_REVERSED: v3('COUNTER_CYCLE_REVERSED', { source: SourceV3Schema }),
  EFFECT_NEGATED: v3('EFFECT_NEGATED', {
    effectId,
    side,
    source: SourceV3Schema,
    kind: z.string(),
    protection: SourceV3Schema,
  }),
  STANCE_CHANGE_BLOCKED: v3('STANCE_CHANGE_BLOCKED', {
    effectId,
    side,
    source: SourceV3Schema,
    lock: SourceV3Schema,
  }),
  EFFECT_REDIRECTED: v3('EFFECT_REDIRECTED', {
    effectId,
    newEffectId: n,
    source: SourceV3Schema,
    kind: z.string(),
    from: PlayerSideSchema,
    to: PlayerSideSchema,
    redirect: SourceV3Schema,
  }),
  EFFECT_WITHOUT_EFFECT: v3('EFFECT_WITHOUT_EFFECT', {
    effectId,
    side,
    source: SourceV3Schema,
    kind: z.string(),
    reason: z.string(),
  }),
  STAT_MODIFIED: v3('STAT_MODIFIED', {
    effectId,
    side,
    source: SourceV3Schema,
    stat: StatSchema,
    amount: n,
    before: n,
    after: n,
  }),
  STAT_FLOORED: v3('STAT_FLOORED', { side, stat: StatSchema, summedValue: n }),
  STATS_SWAPPED: v3('STATS_SWAPPED', {
    effectId,
    side,
    source: SourceV3Schema,
    first: StatSchema,
    second: StatSchema,
    before: StatsSchema,
    after: StatsSchema,
  }),
  STAT_CONVERTED: v3('STAT_CONVERTED', {
    effectId,
    side,
    source: SourceV3Schema,
    from: StatSchema,
    to: StatSchema,
    moved: n,
    before: StatsSchema,
    after: StatsSchema,
  }),
  STAT_MULTIPLIED: v3('STAT_MULTIPLIED', {
    effectId,
    side,
    source: SourceV3Schema,
    stat: StatSchema,
    factor: z.string(),
    before: n,
    after: n,
  }),
  STAT_STOLEN: v3('STAT_STOLEN', {
    effectId,
    from: PlayerSideSchema,
    to: PlayerSideSchema,
    source: SourceV3Schema,
    stat: StatSchema,
    requested: n,
    moved: n,
  }),
  STATS_EQUALIZED: v3('STATS_EQUALIZED', {
    effectId,
    source: SourceV3Schema,
    stat: StatSchema,
    mode: z.string(),
    playerOneDelta: n,
    playerTwoDelta: n,
  }),
  CROSS_TRANSFORMATION_APPLIED: v3('CROSS_TRANSFORMATION_APPLIED', {
    side,
    stat: StatSchema,
    before: n,
    after: n,
    capped: z.boolean(),
  }),
  STANCE_CHANGED: v3('STANCE_CHANGED', {
    effectId,
    side,
    source: SourceV3Schema,
    from: StanceSchema,
    to: StanceSchema,
    random: z.boolean(),
  }),
  COUNTER_BONUS_CANCELLED: v3('COUNTER_BONUS_CANCELLED', {
    effectId,
    side,
    source: SourceV3Schema,
  }),
  COUNTER_BONUS_CHANGED: v3('COUNTER_BONUS_CHANGED', {
    effectId,
    side,
    source: SourceV3Schema,
    amount: n,
  }),
  BASE_POWER_CALCULATED: v3('BASE_POWER_CALCULATED', {
    side,
    finalStats: StatsSchema,
    finalStance: StanceSchema,
    baseTotal: n,
    stanceStatValue: n,
    power: n,
  }),
  COUNTER_BONUS_APPLIED: v3('COUNTER_BONUS_APPLIED', {
    side,
    stance: StanceSchema,
    opponentStance: StanceSchema,
    reversedCycle: z.boolean(),
    bonus: n,
    before: n,
    after: n,
  }),
  COUNTER_BONUS_WITHHELD: v3('COUNTER_BONUS_WITHHELD', {
    side,
    stance: StanceSchema,
    opponentStance: StanceSchema,
    reversedCycle: z.boolean(),
  }),
  POWER_MODIFIED: v3('POWER_MODIFIED', {
    effectId,
    side,
    source: SourceV3Schema,
    amount: n,
    before: n,
    after: n,
  }),
  FINAL_POWER: v3('FINAL_POWER', { side, power: n }),
  TIE_BROKEN: v3('TIE_BROKEN', {
    rule: TieBreakSchema,
    winner: PlayerSideSchema,
    playerOneFinalSpeed: n,
    playerTwoFinalSpeed: n,
    priorityHolder: PlayerSideSchema.nullish(),
  }),
  WINNER_DECLARED: v3('WINNER_DECLARED', {
    winner: PlayerSideSchema,
    winnerPower: n,
    loserPower: n,
  }),
  SUPPRESSED_MAGIC_CONSUMED: v3('SUPPRESSED_MAGIC_CONSUMED', { side, magic: SourceV3Schema }),
} as const;

export const KNOWN_V3_STEP_TYPES = Object.keys(V3Steps) as (keyof typeof V3Steps)[];

export const UnknownStepV3 = z.object({
  type: z.string().refine((type) => !(KNOWN_V3_STEP_TYPES as string[]).includes(type), {
    message: 'a known v3 step type with invalid fields',
  }),
});

export const KnownStepV3Schema = z.discriminatedUnion('type', [
  V3Steps.FIGHTER_REVEALED,
  V3Steps.SUPPRESSION_ACTIVATED,
  V3Steps.SOURCE_SUPPRESSED,
  V3Steps.SUPPRESSION_IGNORED,
  V3Steps.EVENT_EFFECTS_REMOVED,
  V3Steps.SOURCE_AMPLIFIED,
  V3Steps.CLAUSE_TRIGGERED,
  V3Steps.RANDOM_OUTCOME,
  V3Steps.PROTECTION_GRANTED,
  V3Steps.REDIRECT_GRANTED,
  V3Steps.STANCE_LOCK_GRANTED,
  V3Steps.COUNTER_CYCLE_REVERSED,
  V3Steps.EFFECT_NEGATED,
  V3Steps.STANCE_CHANGE_BLOCKED,
  V3Steps.EFFECT_REDIRECTED,
  V3Steps.EFFECT_WITHOUT_EFFECT,
  V3Steps.STAT_MODIFIED,
  V3Steps.STAT_FLOORED,
  V3Steps.STATS_SWAPPED,
  V3Steps.STAT_CONVERTED,
  V3Steps.STAT_MULTIPLIED,
  V3Steps.STAT_STOLEN,
  V3Steps.STATS_EQUALIZED,
  V3Steps.CROSS_TRANSFORMATION_APPLIED,
  V3Steps.STANCE_CHANGED,
  V3Steps.COUNTER_BONUS_CANCELLED,
  V3Steps.COUNTER_BONUS_CHANGED,
  V3Steps.BASE_POWER_CALCULATED,
  V3Steps.COUNTER_BONUS_APPLIED,
  V3Steps.COUNTER_BONUS_WITHHELD,
  V3Steps.POWER_MODIFIED,
  V3Steps.FINAL_POWER,
  V3Steps.TIE_BROKEN,
  V3Steps.WINNER_DECLARED,
  V3Steps.SUPPRESSED_MAGIC_CONSUMED,
]);

export const StepV3Schema = z.union([KnownStepV3Schema, UnknownStepV3]);

// --- match view ----------------------------------------------------------------------------------

export const DuelSideSchema = z.object({
  fighter: CardSchema,
  stance: StanceSchema,
  /** Absent from views of servers before Phase 3; equal to `stance` when nothing changed it. */
  finalStance: StanceSchema.optional(),
  magic: MagicCardSchema.nullable(),
  finalStats: StatsSchema,
  finalPower: z.number().int(),
  counterBonus: z.number().int(),
  directPowerModifier: z.number().int(),
});

const duelResultFields = {
  setNumber: z.number().int(),
  duelNumber: z.number().int(),
  event: EventSchema,
  winner: PlayerSideSchema,
  tieBreak: TieBreakSchema,
  playerOne: DuelSideSchema,
  playerTwo: DuelSideSchema,
};

/** A contract-v2 result (prototype-1, prototype-2); servers before E4 send no `contract`. */
export const DuelResultV2Schema = z.object({
  ...duelResultFields,
  contract: z.literal('V2').optional(),
  steps: z.array(StepSchema),
});

/** A contract-v3 result: steps in the format-3 vocabulary. */
export const DuelResultV3Schema = z.object({
  ...duelResultFields,
  contract: z.literal('V3'),
  steps: z.array(StepV3Schema),
});

export const DuelResultSchema = z.union([DuelResultV3Schema, DuelResultV2Schema]);

// --- contract v3 view additions (E4) -------------------------------------------------------------

export const SynergyInfoSchema = z.object({
  id: z.string(),
  name: z.string(),
  kind: z.string(),
  structure: z.enum(['FACTION_TIER', 'PARTNERSHIP', 'PAIR', 'CHAIN']),
  factions: z.array(z.string()),
  tier: z.string().nullish(),
  beneficiary: z.string().nullish(),
  rulesText: z.string(),
});

export const SynergyPreviewSchema = z.object({
  factions: z.array(
    z.object({
      faction: z.string(),
      count: z.number().int(),
      activeTier: z.string().nullish(),
      nextTierAt: z.number().int().nullish(),
      activeSynergy: SynergyInfoSchema.nullish(),
    }),
  ),
  rosterSynergies: z.array(SynergyInfoSchema),
  partnerships: z.array(
    z.object({
      synergy: SynergyInfoSchema,
      counts: z.array(z.number().int()),
      active: z.boolean(),
    }),
  ),
  previousFactions: z.array(z.string()),
  nextDuel: z.array(
    z.object({
      characterId: z.string(),
      tier: SynergyInfoSchema.nullish(),
      partnership: SynergyInfoSchema.nullish(),
      battleOrder: SynergyInfoSchema.nullish(),
      replacedPair: SynergyInfoSchema.nullish(),
    }),
  ),
  battleOrder: z.array(
    z.object({
      synergy: SynergyInfoSchema,
      matched: z.number().int(),
      replacesPair: SynergyInfoSchema.nullish(),
    }),
  ),
});

export const MagicCheckSchema = z.object({
  magicId: z.string(),
  characterId: z.string(),
  stance: StanceSchema,
  refusal: z.string().nullable(),
});

export const AppliedSynergySchema = z.object({
  type: SourceTypeSchema,
  id: z.string(),
  name: z.string(),
  effects: z.array(EffectSchema),
});

export const YourSynergiesSchema = z.object({
  roster: z.array(
    z.object({
      id: z.string(),
      faction: z.string(),
      count: z.number().int(),
      activeTier: TierSchema.nullable(),
      nextTier: TierSchema.nullable(),
    }),
  ),
  previousFighterId: z.string().nullable(),
  battleOrder: z.array(BattleOrderSynergySchema),
  fighters: z.array(
    z.object({ characterId: z.string(), synergies: z.array(AppliedSynergySchema) }),
  ),
});

/** E8: one set of the match from the viewer's side; `winner` is null while it is played. */
export const SetResultSchema = z.object({
  setNumber: z.number().int(),
  yourDuelWins: z.number().int(),
  opponentDuelWins: z.number().int(),
  winner: PlayerSideSchema.nullable(),
});

export const MatchViewSchema = z.object({
  matchId: z.uuid(),
  mode: MatchModeSchema,
  status: MatchStatusSchema,
  you: PlayerSideSchema,
  rulesetVersion: z.string(),
  setNumber: z.number().int(),
  duelNumber: z.number().int().nullable(),
  awaiting: AwaitingSchema,
  score: z.object({
    yourDuelWins: z.number().int(),
    opponentDuelWins: z.number().int(),
    yourSetWins: z.number().int(),
    opponentSetWins: z.number().int(),
  }),
  priorityHolder: PlayerSideSchema.nullable(),
  activeEvent: EventSchema.nullable(),
  draft: z.object({ pickNumber: z.number().int(), currentOffer: z.array(CardSchema) }).nullable(),
  roster: z.array(z.object({ character: CardSchema, played: z.boolean() })),
  magic: z.object({
    deck: z.array(MagicCardSchema),
    selected: z.array(z.object({ card: MagicCardSchema, used: z.boolean() })),
  }),
  /** Added after Phase 3 (B4); absent from older servers; null for contract v3. */
  yourSynergies: YourSynergiesSchema.nullish(),
  eventChoice: z.array(EventSchema),
  opponent: z.object({
    seat: PlayerSideSchema,
    kind: z.string(),
    ready: z.boolean(),
    fightersRemaining: z.number().int(),
    revealedFighters: z.array(CardSchema),
    revealedMagic: z.array(MagicCardSchema),
    /**
     * E7: the CPU opponent's configuration (ladder CPUs only). A personality or deck the player
     * asked to randomize is null until the match is complete.
     */
    cpu: z
      .object({
        strategy: z.string().nullable(),
        difficulty: z.string(),
        personality: z.string().nullable(),
        personalityRandomized: z.boolean(),
        deck: z
          .object({
            id: z.string(),
            name: z.string(),
            archetype: z.string().nullable(),
            primaryFactions: z.array(z.string()),
          })
          .nullable(),
        deckRandomized: z.boolean(),
      })
      .optional(),
  }),
  duels: z.array(DuelResultSchema),
  /** E8: every set started so far, in order; absent from older servers. */
  sets: z.array(SetResultSchema).default([]),
  /** E9: the Draft Arena run this match is an encounter of; absent from older servers. */
  arena: z
    .object({ runId: z.uuid(), encounterNumber: z.number().int().positive() })
    .nullish()
    .transform((value) => value ?? null),
  winner: PlayerSideSchema.nullable(),
  version: z.number().int().nonnegative(),
  /** E4: the resolution contract of the pinned ruleset; absent from older servers (contract v2). */
  contract: z.enum(['V2', 'V3']).optional(),
  /** E4: played with local development content (never counted in statistics). */
  development: z.boolean().optional(),
  rulesetHash: z.string().nullish(),
  /** E4, contract v3: the viewer's own synergy preview. */
  synergyPreview: SynergyPreviewSchema.nullish(),
  /** E4, contract v3: which own magic the server would refuse for each fighter and stance. */
  magicChecks: z.array(MagicCheckSchema).optional(),
});

export const CreateMatchResponseSchema = z.object({
  matchId: z.uuid(),
  participantToken: z.string().min(1),
  tokenType: z.literal('Bearer'),
  match: MatchViewSchema,
});

// --- content -------------------------------------------------------------------------------------

export const ContentSchema = z.object({
  rulesetVersion: z.string(),
  factions: z.array(z.string()),
  characters: z.array(CardSchema),
  magic: z.array(MagicCardSchema.extend({ effects: z.array(EffectSchema) })),
  events: z.array(EventSchema.extend({ effects: z.array(EffectSchema) })),
  rosterSynergies: z.array(
    z.object({ id: z.string(), faction: z.string(), tiers: z.array(TierSchema) }),
  ),
  battleOrderSynergies: z.array(BattleOrderSynergySchema),
  counterCycle: z.array(z.object({ stance: StanceSchema, beats: StanceSchema })),
  counterBonus: z.number().int(),
});

// --- problems (RFC 9457) -------------------------------------------------------------------------

export const ProblemSchema = z.object({
  type: z.string().optional(),
  title: z.string().optional(),
  status: z.number().int(),
  detail: z.string().optional(),
  code: z.string(),
});

export type PlayerSide = z.infer<typeof PlayerSideSchema>;
export type Stance = z.infer<typeof StanceSchema>;
export type Stat = z.infer<typeof StatSchema>;
export type Stats = z.infer<typeof StatsSchema>;
export type Card = z.infer<typeof CardSchema>;
export type MagicCard = z.infer<typeof MagicCardSchema>;
export type GameEvent = z.infer<typeof EventSchema>;
export type Effect = z.infer<typeof EffectSchema>;
export type Source = z.infer<typeof SourceSchema>;
export type KnownStep = z.infer<typeof KnownStepSchema>;
export type SourceV3 = z.infer<typeof SourceV3Schema>;
export type KnownStepV3 = z.infer<typeof KnownStepV3Schema>;
export type StepV3 = z.infer<typeof StepV3Schema>;
export type SynergyInfo = z.infer<typeof SynergyInfoSchema>;
export type SynergyPreview = z.infer<typeof SynergyPreviewSchema>;
export type MagicCheck = z.infer<typeof MagicCheckSchema>;
export type Step = z.infer<typeof StepSchema>;
export type DuelSide = z.infer<typeof DuelSideSchema>;
export type DuelResult = z.infer<typeof DuelResultSchema>;
export type DuelResultV2 = z.infer<typeof DuelResultV2Schema>;
export type DuelResultV3 = z.infer<typeof DuelResultV3Schema>;
export type YourSynergies = z.infer<typeof YourSynergiesSchema>;
export type MatchView = z.infer<typeof MatchViewSchema>;
export type CreateMatchResponse = z.infer<typeof CreateMatchResponseSchema>;
export type Content = z.infer<typeof ContentSchema>;
export type Problem = z.infer<typeof ProblemSchema>;
export type Awaiting = z.infer<typeof AwaitingSchema>;
export type MatchMode = z.infer<typeof MatchModeSchema>;
export type MatchStatus = z.infer<typeof MatchStatusSchema>;

/** True for the step types this client knows how to present. */
export function isKnownStep(step: Step): step is KnownStep {
  return (KNOWN_STEP_TYPES as readonly string[]).includes(step.type);
}

/** True for the contract-v3 step types this client knows how to present. */
export function isKnownStepV3(step: StepV3): step is KnownStepV3 {
  return (KNOWN_V3_STEP_TYPES as string[]).includes(step.type);
}

/** True when the result uses the contract-v3 step vocabulary. */
export function isV3Result(duel: DuelResult): duel is DuelResultV3 {
  return duel.contract === 'V3';
}
