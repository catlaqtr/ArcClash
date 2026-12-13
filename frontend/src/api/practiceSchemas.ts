import { z } from 'zod';

import {
  CardSchema,
  DuelResultV3Schema,
  EventSchema,
  MagicCardSchema,
  PlayerSideSchema,
  StanceSchema,
  StatsSchema,
  SynergyInfoSchema,
} from './schemas';

/*
 * E4: local development content (GET /api/development/content, 404 when switched off) and the
 * stateless Duel Lab (POST /api/practice/duel-lab). docs/api.md describes both.
 */

const CpuOptionSchema = z.object({ id: z.string(), name: z.string(), description: z.string() });

export const DevelopmentPackSchema = z.object({
  id: z.string(),
  label: z.string(),
  description: z.string(),
  rulesetVersion: z.string(),
  contentHash: z.string(),
  counterBonus: z.number().int(),
  factions: z.array(z.string()),
  characters: z.array(CardSchema),
  magic: z.array(MagicCardSchema),
  events: z.array(EventSchema),
  synergies: z.array(SynergyInfoSchema),
  deck: z.object({ characterIds: z.array(z.string()), magicIds: z.array(z.string()) }),
  warnings: z.number().int(),
  /** E7: the CPU opponent options; only for a pack with CPU decks. Never a CPU deck's card list. */
  cpu: z
    .object({
      difficulties: z.array(CpuOptionSchema),
      personalities: z.array(CpuOptionSchema),
      decks: z.array(
        z.object({
          id: z.string(),
          name: z.string(),
          archetype: z.string(),
          primaryFactions: z.array(z.string()),
          splashFaction: z.string().nullable(),
          suggestedPersonality: z.string(),
          theme: z.string(),
          strengths: z.string(),
          weaknesses: z.string(),
          combinations: z.string(),
          intendedChain: z.string().nullable(),
        }),
      ),
    })
    .optional(),
});

export const DevelopmentContentSchema = z.object({ packs: z.array(DevelopmentPackSchema) });

const NextDuelSynergiesSchema = z.object({
  characterId: z.string(),
  tier: SynergyInfoSchema.nullish(),
  partnership: SynergyInfoSchema.nullish(),
  battleOrder: SynergyInfoSchema.nullish(),
  replacedPair: SynergyInfoSchema.nullish(),
});

const CalculationSchema = z.object({
  baseStats: StatsSchema,
  finalStats: StatsSchema,
  submittedStance: StanceSchema,
  finalStance: StanceSchema,
  baseTotal: z.number().int(),
  stanceStatValue: z.number().int(),
  countered: z.boolean(),
  counterBonus: z.number().int(),
  counterBonusCancelled: z.boolean(),
  directPowerModifier: z.number().int(),
  power: z.number().int(),
});

export const DuelLabResultSchema = z.object({
  ruleset: z.string(),
  contentHash: z.string(),
  seed: z.number().int().nonnegative(),
  duelNumber: z.number().int(),
  playerOneWins: z.number().int(),
  playerTwoWins: z.number().int(),
  priorityHolder: PlayerSideSchema,
  duel: DuelResultV3Schema,
  playerOneSynergies: NextDuelSynergiesSchema,
  playerTwoSynergies: NextDuelSynergiesSchema,
  playerOne: CalculationSchema,
  playerTwo: CalculationSchema,
});

export type DevelopmentPack = z.infer<typeof DevelopmentPackSchema>;
export type CpuOptions = NonNullable<DevelopmentPack['cpu']>;
export type DevelopmentContent = z.infer<typeof DevelopmentContentSchema>;
export type DuelLabResult = z.infer<typeof DuelLabResultSchema>;
export type Stance = z.infer<typeof StanceSchema>;
export type PlayerSide = z.infer<typeof PlayerSideSchema>;

export interface DuelLabSide {
  readonly roster: readonly string[];
  readonly fighterId: string;
  readonly stance: Stance;
  readonly magicId?: string;
}

export interface DuelLabHistoryDuel {
  readonly winner: PlayerSide;
  readonly playerOne: { readonly fighterId: string; readonly finalStance: Stance };
  readonly playerTwo: { readonly fighterId: string; readonly finalStance: Stance };
}

export interface DuelLabRequest {
  readonly ruleset: string;
  readonly seed?: number;
  readonly eventId: string;
  readonly priorityHolder: PlayerSide;
  readonly playerOne: DuelLabSide;
  readonly playerTwo: DuelLabSide;
  readonly history: readonly DuelLabHistoryDuel[];
}
