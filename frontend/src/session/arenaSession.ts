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
  readonly match: MatchView;
  readonly run: ArenaView;
}

/** One cross-tab lock per run: this browser opens or resumes a run's encounters one at a time. */
export const ARENA_ENCOUNTER_LOCK = 'arcclash-arena-encounter';

/**
 * Tries every token this browser has for an encounter's match, the confirmed one first, then the
 * candidates newest first; the first the server accepts is confirmed and the others are dropped.
 * A token superseded by a later re-issue gets `match-not-found` and is skipped. The accepting
 * request is the token's first use, after which the server never re-issues the encounter's token.
 */
async function confirmEncounter(
  deps: ArenaDeps,
  matchId: string,
): Promise<{ readonly token: string; readonly view: MatchView } | null> {
  for (const token of deps.credentials.tokensToTry(matchId)) {
    try {
      const view = await deps.api.getView(matchId, token);
      deps.credentials.confirm(matchId, token);
      return { token, view };
    } catch (error) {
      if (failureAction(error) !== 'lost-access') {
        throw error;
      }
    }
  }
  return null;
}

/**
 * Opens encounter `encounterNumber` or resumes it, and keeps its match token, exactly as match
 * creation keeps a new match's token:
 *
 * - The run's encounters are opened under one cross-tab lock per run, and the run is read again
 *   inside it, so a tab never asks for an encounter another tab of this browser has just opened.
 * - An encounter that exists is resumed with a token this browser already has, once the server has
 *   accepted that token; nothing is opened again.
 * - Otherwise the server opens it (a new encounter, or a newly issued token for an open one whose
 *   token was never used: a lost response). Every issued token is stored as a candidate of its own
 *   attempt and only a token the server accepts is confirmed, so a late response with a token a
 *   later request superseded can never replace the valid one, whatever the order of the responses.
 * - `encounter-in-progress` means the encounter's token was used and this browser does not hold it.
 */
export function openEncounter(
  deps: ArenaDeps,
  run: ArenaView,
  encounterNumber: number,
): Promise<OpenedEncounter> {
  const token = runToken(deps, run.runId);
  if (token === null) {
    return Promise.reject(new ArenaError('This browser does not hold the key for this run.'));
  }
  return deps.lock(`${ARENA_ENCOUNTER_LOCK}.${run.runId}`, async () => {
    const api = arenaApi(deps.api);
    try {
      const current = await api.getArenaRun(run.runId, token);
      deps.runs.record(current);
      const known = current.encounters.find((e) => e.encounterNumber === encounterNumber);
      if (known !== undefined) {
        const held = await confirmEncounter(deps, known.matchId);
        if (held !== null) {
          return { matchId: known.matchId, match: held.view, run: current };
        }
      }
      const response = await api.openArenaEncounter(run.runId, token, encounterNumber);
      deps.credentials.saveCandidate(
        response.matchId,
        (deps.newAttemptId ?? randomId)(),
        response.participantToken,
      );
      deps.runs.record(response.run);
      const confirmed = await confirmEncounter(deps, response.matchId);
      if (confirmed === null) {
        // Another request superseded this token before it was used; its own token is kept.
        throw new ArenaError('The encounter could not be opened. Try again to continue it.');
      }
      return { matchId: response.matchId, match: confirmed.view, run: response.run };
    } catch (error) {
      if (error instanceof ArenaError) {
        throw error;
      }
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
  });
}
