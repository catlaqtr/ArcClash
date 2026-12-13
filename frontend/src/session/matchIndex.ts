import { z } from 'zod';

import { AwaitingSchema, MatchModeSchema, MatchStatusSchema, type MatchView } from '../api/schemas';
import { PREFIX, readJson, type KeyValueStore } from './storage';

const ENTRY = `${PREFIX}match.`;

const EntrySchema = z.object({
  matchId: z.string(),
  mode: MatchModeSchema,
  rulesetVersion: z.string(),
  createdAt: z.number(),
  lastSeenAt: z.number(),
  version: z.number(),
  status: MatchStatusSchema,
  awaiting: AwaitingSchema,
  result: z.enum(['WON', 'LOST']).nullable(),
  /** Duel wins in the current set; absent from entries written before it was recorded. */
  score: z.object({ you: z.number(), opponent: z.number() }).optional(),
  /** E8: set wins and the current set; absent from entries written before Championship. */
  sets: z.object({ you: z.number(), opponent: z.number(), current: z.number() }).optional(),
  /** E9: the Draft Arena run and encounter; absent for ordinary matches and older entries. */
  arena: z.object({ runId: z.string(), encounterNumber: z.number() }).optional(),
});

export type MatchIndexEntry = z.infer<typeof EntrySchema>;

/**
 * The browser's local list of matches (B3) until accounts exist. It stores ids, dates and the
 * last <em>server-reported</em> status only; PostgreSQL stays authoritative, and opening an entry
 * always loads the server's view. One storage key per match, so tabs never lose each other's
 * updates. Newer views win by version.
 */
export class MatchIndex {
  private readonly store: KeyValueStore;
  private readonly now: () => number;

  constructor(store: KeyValueStore, now: () => number = Date.now) {
    this.store = store;
    this.now = now;
  }

  record(view: MatchView): void {
    const existing = this.get(view.matchId);
    if (existing !== null && existing.version > view.version) {
      return;
    }
    const result = view.winner === null ? null : view.winner === view.you ? 'WON' : 'LOST';
    const entry: MatchIndexEntry = {
      matchId: view.matchId,
      mode: view.mode,
      rulesetVersion: view.rulesetVersion,
      createdAt: existing?.createdAt ?? this.now(),
      lastSeenAt: this.now(),
      version: view.version,
      status: view.status,
      awaiting: view.awaiting,
      result,
      score: { you: view.score.yourDuelWins, opponent: view.score.opponentDuelWins },
      sets: {
        you: view.score.yourSetWins,
        opponent: view.score.opponentSetWins,
        current: view.setNumber,
      },
      ...(view.arena === null
        ? {}
        : { arena: { runId: view.arena.runId, encounterNumber: view.arena.encounterNumber } }),
    };
    this.store.setItem(ENTRY + view.matchId, JSON.stringify(entry));
  }

  get(matchId: string): MatchIndexEntry | null {
    const parsed = EntrySchema.safeParse(readJson(this.store, ENTRY + matchId));
    return parsed.success ? parsed.data : null;
  }

  list(): MatchIndexEntry[] {
    const entries: MatchIndexEntry[] = [];
    for (const key of this.store.keys()) {
      if (key.startsWith(ENTRY)) {
        const entry = this.get(key.slice(ENTRY.length));
        if (entry !== null) {
          entries.push(entry);
        }
      }
    }
    return entries.sort((a, b) => b.lastSeenAt - a.lastSeenAt);
  }

  remove(matchId: string): void {
    this.store.removeItem(ENTRY + matchId);
  }
}
