import { z } from 'zod';

import { MatchViewSchema } from './schemas';

/*
 * E9: the Draft Arena (docs/api.md, "Draft Arena"). Cards are named by id; the client reads them from
 * the pack's collection. Every random outcome (offers, opponents) is the server's, stored and shown.
 */

export const ArenaStatusSchema = z.enum([
  'CHARACTER_DRAFT',
  'MAGIC_DRAFT',
  'ENCOUNTERS',
  'COMPLETE',
  'ABANDONED',
]);

const ArenaCpuDeckSchema = z.object({
  id: z.string(),
  name: z.string(),
  archetype: z.string().nullable(),
  primaryFactions: z.array(z.string()),
});

export const ArenaEncounterSchema = z.object({
  encounterNumber: z.number().int().positive(),
  matchId: z.uuid(),
  difficulty: z.string(),
  /** The drawn personality, strategy and CPU deck stay null until the encounter's match is over. */
  personality: z.string().nullable(),
  strategy: z.string().nullable(),
  cpuDeck: ArenaCpuDeckSchema.nullable(),
  outcome: z.enum(['WIN', 'LOSS', 'ABANDONED']).nullable(),
  yourDuelWins: z.number().int(),
  opponentDuelWins: z.number().int(),
});

export const ArenaViewSchema = z.object({
  runId: z.uuid(),
  status: ArenaStatusSchema,
  rulesetVersion: z.string(),
  development: z.boolean(),
  version: z.number().int().nonnegative(),
  wins: z.number().int(),
  losses: z.number().int(),
  winsToComplete: z.number().int(),
  lossesToEliminate: z.number().int(),
  maxEncounters: z.number().int(),
  draft: z
    .object({
      kind: z.enum(['CHARACTER', 'MAGIC']),
      pickNumber: z.number().int().positive(),
      picks: z.number().int().positive(),
      offer: z.array(z.string()),
    })
    .nullable(),
  deck: z.object({
    characterIds: z.array(z.string()),
    magicIds: z.array(z.string()),
    complete: z.boolean(),
  }),
  nextEncounter: z
    .object({ encounterNumber: z.number().int().positive(), difficulty: z.string() })
    .nullable(),
  openEncounter: z.number().int().positive().nullable(),
  encounters: z.array(ArenaEncounterSchema),
  endReason: z.enum(['SEVEN_WINS', 'THREE_LOSSES', 'ABANDONED']).nullable(),
  createdAt: z.string(),
  completedAt: z.string().nullable(),
});

export const CreateArenaRunResponseSchema = z.object({
  runId: z.uuid(),
  participantToken: z.string().min(1),
  tokenType: z.literal('Bearer'),
  run: ArenaViewSchema,
});

export const ArenaEncounterResponseSchema = z.object({
  runId: z.uuid(),
  encounterNumber: z.number().int().positive(),
  matchId: z.uuid(),
  participantToken: z.string().min(1),
  tokenType: z.literal('Bearer'),
  run: ArenaViewSchema,
  match: MatchViewSchema,
});

export type ArenaStatus = z.infer<typeof ArenaStatusSchema>;
export type ArenaView = z.infer<typeof ArenaViewSchema>;
export type ArenaEncounter = z.infer<typeof ArenaEncounterSchema>;
export type CreateArenaRunResponse = z.infer<typeof CreateArenaRunResponseSchema>;
export type ArenaEncounterResponse = z.infer<typeof ArenaEncounterResponseSchema>;

/** Plain-language status of a run. */
export function arenaStatusLabel(run: Pick<ArenaView, 'status' | 'wins' | 'losses'>): string {
  switch (run.status) {
    case 'CHARACTER_DRAFT':
      return 'Drafting characters';
    case 'MAGIC_DRAFT':
      return 'Drafting magic';
    case 'ENCOUNTERS':
      return `Record ${run.wins.toString()}–${run.losses.toString()}`;
    case 'COMPLETE':
      return `Finished ${run.wins.toString()}–${run.losses.toString()}`;
    case 'ABANDONED':
      return `Abandoned at ${run.wins.toString()}–${run.losses.toString()}`;
  }
}
