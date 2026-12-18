import { describe, expect, it, vi } from 'vitest';

import type { ApiClient } from '../api/client';
import { ApiError } from '../api/errors';
import { deckReadyRun, ENCOUNTER_MATCH_ID, emptyRun, RUN_ID } from '../test/arenaFixtures';
import { view as matchView } from '../test/views';
import type { ArenaView } from '../api/arenaSchemas';
import {
  ArenaError,
  ArenaRunIndex,
  openEncounter,
  startArenaRun,
  type ArenaDeps,
} from './arenaSession';
import { CredentialStore } from './credentialStore';
import { memoryStore } from './storage';
import type { LockRunner } from './tabLock';

const TOKEN_A = 'a'.repeat(43);
const TOKEN_B = 'b'.repeat(43);

function problem(status: number, code: string, detail = code) {
  return new ApiError({ kind: 'problem', status, code, detail });
}

function deps(api: Partial<ApiClient>): ArenaDeps {
  const store = memoryStore();
  let key = 0;
  return {
    api: api as ApiClient,
    store,
    credentials: new CredentialStore(store),
    runs: new ArenaRunIndex(store),
    lock: (_name, task) => task(),
    newKey: () => `key-${(++key).toString()}`,
  };
}

describe('arena run index', () => {
  it('keeps the newest view of each run, newest run first', () => {
    let now = 1000;
    const runs = new ArenaRunIndex(memoryStore(), () => now);
    runs.record(emptyRun({ version: 3, wins: 0 }));
    runs.record(emptyRun({ version: 2, wins: 5 }));
    expect(runs.get(RUN_ID)?.version).toBe(3);
    now = 2000;
    runs.record(deckReadyRun({ runId: 'a2b3c4d5-e6f7-4a8b-9c0d-1e2f3a4b5c6d', version: 1 }));
    expect(runs.list().map((r) => r.createdAt)).toEqual([2000, 1000]);
  });
});

describe('starting a run', () => {
  it('confirms the token with the server and forgets the creation key', async () => {
    const createArenaRun = vi.fn().mockResolvedValue({
      status: 201,
      response: { runId: RUN_ID, participantToken: TOKEN_A, tokenType: 'Bearer', run: emptyRun() },
    });
    const getArenaRun = vi.fn().mockResolvedValue(emptyRun());
    const d = deps({ createArenaRun, getArenaRun, openArenaEncounter: vi.fn() });

    const view = await startArenaRun(d, 'dev-pack');

    expect(view.runId).toBe(RUN_ID);
    expect(createArenaRun).toHaveBeenCalledWith('dev-pack', 'key-1');
    expect(d.credentials.token(RUN_ID)).toBe(TOKEN_A);
    expect(d.store.keys().filter((k) => k.includes('arena.pending'))).toEqual([]);
    expect(d.runs.list()).toHaveLength(1);
  });

  it('repeats a creation whose response was lost with the same key', async () => {
    const createArenaRun = vi
      .fn()
      .mockRejectedValueOnce(new ApiError({ kind: 'network' }))
      .mockResolvedValueOnce({
        status: 200,
        response: {
          runId: RUN_ID,
          participantToken: TOKEN_B,
          tokenType: 'Bearer',
          run: emptyRun(),
        },
      });
    const d = deps({
      createArenaRun,
      getArenaRun: vi.fn().mockResolvedValue(emptyRun()),
      openArenaEncounter: vi.fn(),
    });

    await expect(startArenaRun(d, 'dev-pack')).rejects.toThrow(ArenaError);
    await startArenaRun(d, 'dev-pack');

    expect(createArenaRun.mock.calls.map((c): unknown => c[1])).toEqual(['key-1', 'key-1']);
    expect(d.credentials.token(RUN_ID)).toBe(TOKEN_B);
  });

  it('passes the server’s fixed text on and keeps no creation', async () => {
    const d = deps({
      createArenaRun: vi
        .fn()
        .mockRejectedValue(problem(422, 'arena-unsupported', 'The Draft Arena needs CPU decks.')),
      getArenaRun: vi.fn(),
      openArenaEncounter: vi.fn(),
    });
    await expect(startArenaRun(d, 'dev-pack')).rejects.toThrow('The Draft Arena needs CPU decks.');
    expect(d.store.keys().filter((k) => k.includes('arena.pending'))).toEqual([]);
  });

  it('refuses a server without the arena', async () => {
    await expect(startArenaRun(deps({}), 'dev-pack')).rejects.toThrow(
      'This server does not offer the Draft Arena.',
    );
  });
});

/**
 * The server side of encounters as the backend behaves (ArenaService.open, MatchAccessService):
 * opening an existing encounter whose token was never used issues a new token and the old one stops
 * working; once a token has been used, opening it again is `encounter-in-progress`. Each response
 * can be held back to deliver responses in any order; the server's effect happens on arrival.
 */
class EncounterServer {
  readonly matchId = ENCOUNTER_MATCH_ID;
  current: string | null = null;
  used = false;
  issued = 0;
  opens = 0;
  views = 0;
  hold = false;
  dropNextResponse = false;
  private readonly held: (() => void)[] = [];

  runView(): ArenaView {
    return this.current === null
      ? deckReadyRun()
      : deckReadyRun({
          nextEncounter: null,
          openEncounter: 1,
          version: 2,
          encounters: [
            {
              encounterNumber: 1,
              matchId: this.matchId,
              difficulty: 'easy',
              personality: null,
              strategy: null,
              cpuDeck: null,
              outcome: null,
              yourDuelWins: 0,
              opponentDuelWins: 0,
            },
          ],
        });
  }

  /** Releases held responses, in the given order (indexes of arrival). */
  release(...order: number[]): void {
    for (const i of order) {
      this.held[i]?.();
    }
  }

  get heldCount(): number {
    return this.held.length;
  }

  api(): Partial<ApiClient> {
    return {
      createArenaRun: vi.fn(),
      getArenaRun: vi.fn((runId: string, token: string) =>
        runId === RUN_ID && token === TOKEN_A
          ? Promise.resolve(this.runView())
          : Promise.reject(problem(404, 'arena-run-not-found')),
      ),
      openArenaEncounter: vi.fn((_runId: string, _token: string, encounterNumber: number) => {
        this.opens++;
        if (this.current !== null && this.used) {
          return Promise.reject(problem(409, 'encounter-in-progress'));
        }
        this.issued++;
        const token = String(this.issued).padStart(43, 't');
        this.current = token;
        const response = {
          runId: RUN_ID,
          encounterNumber,
          matchId: this.matchId,
          participantToken: token,
          tokenType: 'Bearer' as const,
          run: this.runView(),
          match: matchView({ matchId: this.matchId }),
        };
        if (this.dropNextResponse) {
          this.dropNextResponse = false;
          return Promise.reject(new ApiError({ kind: 'network' }));
        }
        if (!this.hold) {
          return Promise.resolve(response);
        }
        return new Promise<typeof response>((resolve) => {
          this.held.push(() => {
            resolve(response);
          });
        });
      }),
      getView: vi.fn((matchId: string, token: string) => {
        this.views++;
        if (matchId !== this.matchId || token !== this.current) {
          return Promise.reject(problem(404, 'match-not-found'));
        }
        this.used = true;
        return Promise.resolve(matchView({ matchId }));
      }),
    };
  }
}

/** A cross-tab lock for tests: tasks with the same name run one after another. */
function serialLock(): LockRunner {
  const tails = new Map<string, Promise<unknown>>();
  return <T>(name: string, task: () => Promise<T>): Promise<T> => {
    const previous = tails.get(name) ?? Promise.resolve();
    const next = previous.then(task, task);
    tails.set(
      name,
      next.catch(() => undefined),
    );
    return next;
  };
}

/** Two tabs of one browser: separate deps over one store. */
function browser(server: EncounterServer, lock: LockRunner = (_name, task) => task()) {
  const store = memoryStore();
  let attempt = 0;
  const tab = (): ArenaDeps => ({
    api: server.api() as ApiClient,
    store,
    credentials: new CredentialStore(store),
    runs: new ArenaRunIndex(store),
    lock,
    newAttemptId: () => `attempt-${(++attempt).toString()}`,
  });
  const first = tab();
  first.credentials.confirm(RUN_ID, TOKEN_A);
  return { store, tab, first };
}

const settle = () => new Promise((resolve) => setTimeout(resolve, 0));

describe('opening an encounter', () => {
  it('keeps the encounter’s own match token once the server accepts it', async () => {
    const server = new EncounterServer();
    const { first } = browser(server);

    const opened = await openEncounter(first, deckReadyRun(), 1);

    expect(opened.matchId).toBe(ENCOUNTER_MATCH_ID);
    expect(first.credentials.token(ENCOUNTER_MATCH_ID)).toBe(server.current);
    expect(first.credentials.candidates(ENCOUNTER_MATCH_ID)).toEqual([]);
    expect(first.credentials.token(RUN_ID)).toBe(TOKEN_A);
    expect(server.used).toBe(true);
  });

  it('never lets a late superseded token replace the valid one (responses in reverse order)', async () => {
    const server = new EncounterServer();
    const { tab } = browser(server);
    server.hold = true;
    // Two tabs open the same encounter at once, without a lock between them.
    const a = openEncounter(tab(), deckReadyRun(), 1);
    const b = openEncounter(tab(), deckReadyRun(), 1);
    while (server.heldCount < 2) {
      await settle();
    }
    expect(server.issued).toBe(2); // the second request superseded the first token
    // The newer response arrives first, the older one (with the dead token) last.
    server.release(1);
    const second = await b;
    server.release(0);
    const firstResult = await a;

    const credentials = tab().credentials;
    expect(credentials.token(ENCOUNTER_MATCH_ID)).toBe(server.current);
    expect(credentials.candidates(ENCOUNTER_MATCH_ID)).toEqual([]);
    expect(second.matchId).toBe(ENCOUNTER_MATCH_ID);
    expect(firstResult.matchId).toBe(ENCOUNTER_MATCH_ID);
  });

  it('keeps the valid token when the responses arrive in order, and the other tab can resume', async () => {
    const server = new EncounterServer();
    const { tab } = browser(server);
    server.hold = true;
    const a = openEncounter(tab(), deckReadyRun(), 1);
    const b = openEncounter(tab(), deckReadyRun(), 1);
    while (server.heldCount < 2) {
      await settle();
    }
    server.release(0);
    // The first token was superseded before it was used: that tab cannot confirm it.
    await expect(a).rejects.toThrow('The encounter could not be opened. Try again to continue it.');
    server.release(1);
    await b;
    expect(tab().credentials.token(ENCOUNTER_MATCH_ID)).toBe(server.current);

    // Trying again in the first tab resumes with the kept token; nothing is opened again.
    server.hold = false;
    const opens = server.opens;
    const resumed = await openEncounter(tab(), deckReadyRun(), 1);
    expect(resumed.matchId).toBe(ENCOUNTER_MATCH_ID);
    expect(server.opens).toBe(opens);
    expect(tab().credentials.token(ENCOUNTER_MATCH_ID)).toBe(server.current);
  });

  it('opens an encounter once when two tabs ask at the same time under the lock', async () => {
    const server = new EncounterServer();
    const { tab } = browser(server, serialLock());

    const [a, b] = await Promise.all([
      openEncounter(tab(), deckReadyRun(), 1),
      openEncounter(tab(), deckReadyRun(), 1),
    ]);

    expect(server.opens).toBe(1);
    expect(server.issued).toBe(1);
    expect(a.matchId).toBe(b.matchId);
    expect(tab().credentials.token(ENCOUNTER_MATCH_ID)).toBe(server.current);
  });

  it('recovers a lost response by asking again, which reissues the never-used token', async () => {
    const server = new EncounterServer();
    const { tab } = browser(server);
    server.dropNextResponse = true;
    await expect(openEncounter(tab(), deckReadyRun(), 1)).rejects.toThrow(
      'The server could not be reached. Try again.',
    );
    expect(server.current).not.toBeNull(); // the server did open it
    expect(tab().credentials.token(ENCOUNTER_MATCH_ID)).toBeNull();

    await openEncounter(tab(), deckReadyRun(), 1);

    expect(server.issued).toBe(2);
    expect(tab().credentials.token(ENCOUNTER_MATCH_ID)).toBe(server.current);
  });

  it('resumes after a reload with the confirmed token, without opening anything', async () => {
    const server = new EncounterServer();
    const { tab } = browser(server);
    await openEncounter(tab(), deckReadyRun(), 1);
    const opens = server.opens;

    // A reload: new objects over the same storage, and the run view the page had before.
    const reloaded = tab();
    const resumed = await openEncounter(reloaded, deckReadyRun(), 1);

    expect(resumed.matchId).toBe(ENCOUNTER_MATCH_ID);
    expect(server.opens).toBe(opens);
    expect(reloaded.credentials.token(ENCOUNTER_MATCH_ID)).toBe(server.current);
  });

  it('resumes after a reload that happened before the token was confirmed', async () => {
    const server = new EncounterServer();
    const { tab } = browser(server);
    // The response arrived and its token was stored as a candidate, then the tab was closed.
    await server.api().openArenaEncounter?.(RUN_ID, TOKEN_A, 1);
    tab().credentials.saveCandidate(ENCOUNTER_MATCH_ID, 'crashed', server.current ?? '');
    const opens = server.opens;

    const resumed = await openEncounter(tab(), deckReadyRun(), 1);

    expect(resumed.matchId).toBe(ENCOUNTER_MATCH_ID);
    expect(server.opens).toBe(opens);
    expect(tab().credentials.token(ENCOUNTER_MATCH_ID)).toBe(server.current);
    expect(tab().credentials.candidates(ENCOUNTER_MATCH_ID)).toEqual([]);
  });

  it('replaces a stored token the server no longer accepts', async () => {
    const server = new EncounterServer();
    const { tab } = browser(server);
    // A token kept by an earlier version of this page that a later request superseded.
    tab().credentials.confirm(ENCOUNTER_MATCH_ID, 'stale'.padEnd(43, 'x'));
    await server.api().openArenaEncounter?.(RUN_ID, TOKEN_A, 1);

    // The page's run view already lists the encounter, so the stale token looks usable.
    const opened = await openEncounter(tab(), server.runView(), 1);

    expect(opened.matchId).toBe(ENCOUNTER_MATCH_ID);
    expect(tab().credentials.token(ENCOUNTER_MATCH_ID)).toBe(server.current);
  });

  it('explains an encounter held by another browser', async () => {
    const server = new EncounterServer();
    const { tab } = browser(server);
    // Another browser opened and used it; this one holds no token for it.
    await server.api().openArenaEncounter?.(RUN_ID, TOKEN_A, 1);
    server.used = true;
    await expect(openEncounter(tab(), deckReadyRun(), 1)).rejects.toThrow(/another browser/);
    expect(tab().credentials.token(ENCOUNTER_MATCH_ID)).toBeNull();
  });

  it('needs the run’s token', async () => {
    const server = new EncounterServer();
    const d = deps(server.api());
    await expect(openEncounter(d, deckReadyRun(), 1)).rejects.toThrow(
      'This browser does not hold the key for this run.',
    );
    expect(server.opens).toBe(0);
  });
});
