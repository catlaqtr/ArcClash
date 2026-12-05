import { z } from 'zod';

/*
 * Runtime validation of every server response (docs/api.md). Unknown object keys are stripped, so
 * additive server changes never break the client. Fields added after Phase 2 (finalStance,
 * yourSynergies, the Phase 3 step types) are optional, so prototype-1 and prototype-2 views both
 * parse. A step with an unknown type is kept as an UnknownStep and only narrated, never animated.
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

export const CardSchema = z.object({
  id: z.string(),
  name: z.string(),
  factions: z.array(z.string()),
  attack: z.number().int(),
  defense: z.number().int(),
  speed: z.number().int(),
});

export const MagicCardSchema = z.object({
  id: z.string(),
  name: z.string(),
  description: z.string(),
});

export const EventSchema = MagicCardSchema;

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

export const DuelResultSchema = z.object({
  setNumber: z.number().int(),
  duelNumber: z.number().int(),
  event: EventSchema,
  winner: PlayerSideSchema,
  tieBreak: TieBreakSchema,
  playerOne: DuelSideSchema,
  playerTwo: DuelSideSchema,
  steps: z.array(StepSchema),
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
  /** Added after Phase 3 (B4); absent from older servers. */
  yourSynergies: YourSynergiesSchema.optional(),
  eventChoice: z.array(EventSchema),
  opponent: z.object({
    seat: PlayerSideSchema,
    kind: z.string(),
    ready: z.boolean(),
    fightersRemaining: z.number().int(),
    revealedFighters: z.array(CardSchema),
    revealedMagic: z.array(MagicCardSchema),
  }),
  duels: z.array(DuelResultSchema),
  winner: PlayerSideSchema.nullable(),
  version: z.number().int().nonnegative(),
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
export type Step = z.infer<typeof StepSchema>;
export type DuelSide = z.infer<typeof DuelSideSchema>;
export type DuelResult = z.infer<typeof DuelResultSchema>;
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
