import { z } from 'zod';

import { SynergyInfoSchema } from './schemas';

/*
 * E6: the deck builder's server side (docs/api.md, "Decks"). The collection of a ruleset that
 * accepts custom decks, and stateless validation and analysis: the browser computes no game rule.
 */

const AbilitySchema = z.object({ name: z.string(), rulesText: z.string() });

export const CollectionCharacterSchema = z.object({
  id: z.string(),
  name: z.string(),
  faction: z.string(),
  attack: z.number().int(),
  defense: z.number().int(),
  speed: z.number().int(),
  total: z.number().int(),
  strength: z.string(),
  ability: AbilitySchema.nullish(),
  abilityCategories: z.array(z.string()),
  effectKinds: z.array(z.string()),
});

export const CollectionMagicSchema = z.object({
  id: z.string(),
  name: z.string(),
  description: z.string(),
  /** Faction magic: only fighters of this faction may use it. Absent for universal magic. */
  faction: z.string().nullish(),
  category: z.string().nullish(),
  unsuppressible: z.boolean(),
  effectKinds: z.array(z.string()),
});

export const DeckIdsSchema = z.object({
  characterIds: z.array(z.string()),
  magicIds: z.array(z.string()),
});

export const CollectionSchema = z.object({
  ruleset: z.string(),
  label: z.string(),
  description: z.string(),
  contentHash: z.string(),
  development: z.boolean(),
  counterBonus: z.number().int(),
  deckRules: z.object({
    characters: z.number().int().positive(),
    magic: z.number().int().positive(),
    rosterSize: z.number().int().positive(),
  }),
  factions: z.array(z.string()),
  characters: z.array(CollectionCharacterSchema),
  magic: z.array(CollectionMagicSchema),
  synergies: z.array(SynergyInfoSchema),
  readyMadeDeck: DeckIdsSchema,
});

const FindingSchema = z.object({ code: z.string(), path: z.string(), message: z.string() });

export const DeckValidationSchema = z.object({
  ruleset: z.string(),
  contentHash: z.string(),
  valid: z.boolean(),
  errors: z.array(FindingSchema),
  warnings: z.array(FindingSchema),
});

const ValueCountSchema = z.object({ value: z.number().int(), count: z.number().int() });

export const DeckAnalysisSchema = z.object({
  ruleset: z.string(),
  contentHash: z.string(),
  validation: DeckValidationSchema,
  analysis: z.object({
    characterCount: z.number().int(),
    magicCount: z.number().int(),
    factions: z.array(
      z.object({ faction: z.string(), characters: z.number().int(), magic: z.number().int() }),
    ),
    stats: z.object({
      averageAttack: z.number(),
      averageDefense: z.number(),
      averageSpeed: z.number(),
      averageTotal: z.number(),
      distribution: z.array(z.object({ stat: z.string(), values: z.array(ValueCountSchema) })),
    }),
    abilityCategories: z.array(z.object({ category: z.string(), count: z.number().int() })),
    tiers: z.array(
      z.object({
        synergyId: z.string(),
        faction: z.string(),
        tier: z.string(),
        minimumCount: z.number().int(),
        maximumCount: z.number().int(),
        deckCount: z.number().int(),
      }),
    ),
    partnerships: z.array(
      z.object({
        synergyId: z.string(),
        first: z.string(),
        second: z.string(),
        beneficiary: z.string(),
      }),
    ),
    pairs: z.array(
      z.object({
        synergyId: z.string(),
        from: z.string(),
        to: z.string(),
        sameFaction: z.boolean(),
      }),
    ),
    chains: z.array(
      z.object({
        synergyId: z.string(),
        first: z.string(),
        second: z.string(),
        third: z.string(),
      }),
    ),
    magic: z.array(
      z.object({
        magicId: z.string(),
        faction: z.string().nullish(),
        eligibleCharacters: z.number().int(),
        offeredChance: z.number().nullish(),
        status: z.enum(['UNIVERSAL', 'USABLE', 'RARE', 'UNUSABLE']),
      }),
    ),
  }),
});

export type Collection = z.infer<typeof CollectionSchema>;
export type CollectionCharacter = z.infer<typeof CollectionCharacterSchema>;
export type CollectionMagic = z.infer<typeof CollectionMagicSchema>;
export type DeckIds = z.infer<typeof DeckIdsSchema>;
export type DeckValidation = z.infer<typeof DeckValidationSchema>;
export type DeckAnalysisResponse = z.infer<typeof DeckAnalysisSchema>;
export type DeckAnalysis = DeckAnalysisResponse['analysis'];

/** The body of POST /api/decks/validation and /analysis. */
export interface DeckRequest {
  readonly ruleset: string;
  readonly characterIds: readonly string[];
  readonly magicIds: readonly string[];
}
