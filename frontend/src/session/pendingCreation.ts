import { z } from 'zod';

import { MatchModeSchema } from '../api/schemas';
import { PREFIX, readJson, type KeyValueStore } from './storage';

const KEY = `${PREFIX}pending-creation`;

const PendingSchema = z.object({
  key: z.string(),
  body: z.object({
    mode: MatchModeSchema,
    developmentPack: z.string().optional(),
    /** E6: the custom deck's card ids, part of the exact body a retry must repeat. */
    deck: z.object({ characterIds: z.array(z.string()), magicIds: z.array(z.string()) }).optional(),
    /** E7: the CPU opponent, also part of the exact body a retry must repeat. */
    cpu: z.object({ difficulty: z.string(), personality: z.string(), deck: z.string() }).optional(),
  }),
  startedAt: z.number(),
  /** Known once a creation response arrived; its tokens are then stored as candidates. */
  matchId: z.string().optional(),
});

export type PendingCreation = z.infer<typeof PendingSchema>;

/**
 * The one creation in progress: its idempotency key and exact request body, kept until a request
 * with a returned token has succeeded. The key is a credential while it is stored here, so it is
 * deleted as soon as creation is confirmed and never copied anywhere else.
 */
export class PendingCreationStore {
  private readonly store: KeyValueStore;

  constructor(store: KeyValueStore) {
    this.store = store;
  }

  read(): PendingCreation | null {
    const parsed = PendingSchema.safeParse(readJson(this.store, KEY));
    if (!parsed.success) {
      this.store.removeItem(KEY);
      return null;
    }
    return parsed.data;
  }

  write(pending: PendingCreation): void {
    this.store.setItem(KEY, JSON.stringify(pending));
  }

  /** Clears the record only if it is still the given creation (never another, newer one). */
  clear(key: string): void {
    if (this.read()?.key === key) {
      this.store.removeItem(KEY);
    }
  }
}
