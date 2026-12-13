import { z } from 'zod';

import type { ApiClient } from '../api/client';
import { ArenaStatusSchema, type ArenaView } from '../api/arenaSchemas';
import { ApiError, problemCode } from '../api/errors';
import { failureAction } from '../api/problems';
import type { MatchView } from '../api/schemas';
import type { CredentialStore } from './credentialStore';
import { newIdempotencyKey, randomId } from './idempotency';
import { PREFIX, readJson, type KeyValueStore } from './storage';
import type { LockRunner } from './tabLock';

/*
 * E9: the Draft Arena in this browser. Run tokens live in the CredentialStore under the run id
 * (UUIDs never collide with match ids), exactly like match tokens; the server stays authoritative
 * for everything else.
 */

const RUN = `${PREFIX}arena.run.`;
const PENDING = `${PREFIX}arena.pending`;
export const ARENA_CREATION_LOCK = 'arcclash-arena-creation';

const RunEntrySchema = z.object({
  runId: z.string(),
  rulesetVersion: z.string(),
  createdAt: z.number(),
  lastSeenAt: z.number(),
  version: z.number(),
  status: ArenaStatusSchema,
  wins: z.number(),
  losses: z.number(),
});

export type ArenaRunEntry = z.infer<typeof RunEntrySchema>;

/** This browser's list of arena runs: ids, dates and the last server-reported record only. */
export class ArenaRunIndex {
  private readonly store: KeyValueStore;
  private readonly now: () => number;

  constructor(store: KeyValueStore, now: () => number = Date.now) {
    this.store = store;
    this.now = now;
  }

  record(view: ArenaView): void {
    const existing = this.get(view.runId);
    if (existing !== null && existing.version > view.version) {
      return;
    }
    const entry: ArenaRunEntry = {
      runId: view.runId,
      rulesetVersion: view.rulesetVersion,
      createdAt: existing?.createdAt ?? this.now(),
      lastSeenAt: this.now(),
      version: view.version,
      status: view.status,
      wins: view.wins,
      losses: view.losses,
    };
    this.store.setItem(RUN + view.runId, JSON.stringify(entry));
  }

  get(runId: string): ArenaRunEntry | null {
    const parsed = RunEntrySchema.safeParse(readJson(this.store, RUN + runId));
    return parsed.success ? parsed.data : null;
  }

  /** Newest first. */
  list(): ArenaRunEntry[] {
    const entries: ArenaRunEntry[] = [];
    for (const key of this.store.keys()) {
      if (key.startsWith(RUN)) {
        const entry = this.get(key.slice(RUN.length));
        if (entry !== null) {
          entries.push(entry);
        }
      }
    }
    return entries.sort((a, b) => b.createdAt - a.createdAt);
  }

  remove(runId: string): void {
    this.store.removeItem(RUN + runId);
  }
}

const PendingSchema = z.object({
  key: z.string(),
  developmentPack: z.string(),
  startedAt: z.number(),
  runId: z.string().optional(),
});

type PendingRun = z.infer<typeof PendingSchema>;

export interface ArenaDeps {
  readonly api: ApiClient;
  readonly store: KeyValueStore;
  readonly credentials: CredentialStore;
  readonly runs: ArenaRunIndex;
  readonly lock: LockRunner;
  readonly newKey?: () => string;
  readonly newAttemptId?: () => string;
}

export class ArenaError extends Error {
  constructor(message: string) {
    super(message);
    this.name = 'ArenaError';
  }
}

function readPending(store: KeyValueStore): PendingRun | null {
  const parsed = PendingSchema.safeParse(readJson(store, PENDING));
  return parsed.success ? parsed.data : null;
}

/** Tries every stored token of a run; the first that works is confirmed. */
async function confirmRun(deps: ArenaDeps, runId: string): Promise<ArenaView | null> {
  const api = arenaApi(deps.api);
  for (const token of deps.credentials.tokensToTry(runId)) {
    try {
      const view = await api.getArenaRun(runId, token);
      deps.credentials.confirm(runId, token);
      deps.runs.record(view);
      return view;
    } catch (error) {
      if (failureAction(error) !== 'lost-access') {
        throw error;
      }
    }
  }
  return null;
}

type ArenaApi = Required<Pick<ApiClient, 'createArenaRun' | 'getArenaRun' | 'openArenaEncounter'>>;

function arenaApi(api: ApiClient): ArenaApi {
  if (
    api.createArenaRun === undefined ||
    api.getArenaRun === undefined ||
    api.openArenaEncounter === undefined
  ) {
    throw new ArenaError('This server does not offer the Draft Arena.');
  }
  return api as ArenaApi;
}

/**
 * Starts a run, or finishes the start already in progress (a lost response, a crash, another tab):
 * the idempotency key is written before the first request, so a repeated request replays the same
 * run instead of creating a second one.
 */
export function startArenaRun(deps: ArenaDeps, developmentPack: string): Promise<ArenaView> {
  return deps.lock(ARENA_CREATION_LOCK, async () => {
    const api = arenaApi(deps.api);
    let pending = readPending(deps.store);
    if (pending === null || pending.developmentPack !== developmentPack) {
      pending = {
        key: (deps.newKey ?? newIdempotencyKey)(),
        developmentPack,
        startedAt: Date.now(),
      };
      deps.store.setItem(PENDING, JSON.stringify(pending));
    }
    if (pending.runId !== undefined) {
      const confirmed = await confirmRun(deps, pending.runId);
      if (confirmed !== null) {
        deps.store.removeItem(PENDING);
        return confirmed;
      }
    }
    try {
      const created = await api.createArenaRun(developmentPack, pending.key);
      const { runId, participantToken } = created.response;
      deps.credentials.saveCandidate(runId, (deps.newAttemptId ?? randomId)(), participantToken);
      deps.store.setItem(PENDING, JSON.stringify({ ...pending, runId }));
      const confirmed = await confirmRun(deps, runId);
      if (confirmed === null) {
        throw new ArenaError('The new run could not be opened. Please try again.');
      }
      deps.store.removeItem(PENDING);
      return confirmed;
    } catch (error) {
      if (failureAction(error) === 'retry') {
        throw new ArenaError('The server could not be reached. Try again to resume the start.');
      }
      deps.store.removeItem(PENDING);
      if (error instanceof ArenaError) {
        throw error;
      }
      if (error instanceof ApiError && error.failure.kind === 'problem') {
        throw new ArenaError(error.failure.detail);
      }
      throw new ArenaError('The run could not be started.');
    }
  });
}

/** The run's token in this browser, or null. */
export function runToken(deps: Pick<ArenaDeps, 'credentials'>, runId: string): string | null {
  return deps.credentials.token(runId);
}

export interface OpenedEncounter {
  readonly matchId: string;
  readonly match: MatchView | null;
  readonly run: ArenaView | null;
}

/**
 * Opens encounter `encounterNumber` and keeps its match token: a new encounter is created; an open
 * one whose token this browser already holds is simply continued; an open one whose token was
 * never used gets a newly issued token (a lost response). `encounter-in-progress` means another
 * browser holds the encounter.
 */
export async function openEncounter(
  deps: ArenaDeps,
  run: ArenaView,
  encounterNumber: number,
): Promise<OpenedEncounter> {
  const existing = run.encounters.find((e) => e.encounterNumber === encounterNumber);
  if (existing !== undefined && deps.credentials.token(existing.matchId) !== null) {
    return { matchId: existing.matchId, match: null, run: null };
  }
  const token = runToken(deps, run.runId);
  if (token === null) {
    throw new ArenaError('This browser does not hold the key for this run.');
  }
  const api = arenaApi(deps.api);
  try {
    const response = await api.openArenaEncounter(run.runId, token, encounterNumber);
    deps.credentials.confirm(response.matchId, response.participantToken);
    deps.runs.record(response.run);
    return { matchId: response.matchId, match: response.match, run: response.run };
  } catch (error) {
    if (problemCode(error) === 'encounter-in-progress') {
      throw new ArenaError(
        'This encounter is already being played in another browser. Continue it there.',
      );
    }
    if (error instanceof ApiError && error.failure.kind === 'problem') {
      throw new ArenaError(error.failure.detail);
    }
    if (failureAction(error) === 'retry') {
      throw new ArenaError('The server could not be reached. Try again.');
    }
    throw error;
  }
}
