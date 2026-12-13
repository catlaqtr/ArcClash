import { describe, expect, it, vi } from 'vitest';

import type { ApiClient } from '../api/client';
import { ApiError } from '../api/errors';
import { deckReadyRun, ENCOUNTER_MATCH_ID, emptyRun, RUN_ID } from '../test/arenaFixtures';
import { view as matchView } from '../test/views';
import {
  ArenaError,
  ArenaRunIndex,
  openEncounter,
  startArenaRun,
  type ArenaDeps,
} from './arenaSession';
import { CredentialStore } from './credentialStore';
import { memoryStore } from './storage';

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

describe('opening an encounter', () => {
  const api = (openArenaEncounter: ApiClient['openArenaEncounter']) =>
    deps({ createArenaRun: vi.fn(), getArenaRun: vi.fn(), openArenaEncounter });

  it('keeps the encounter’s own match token', async () => {
    const run = deckReadyRun();
    const open = vi.fn().mockResolvedValue({
      runId: RUN_ID,
      encounterNumber: 1,
      matchId: ENCOUNTER_MATCH_ID,
      participantToken: TOKEN_B,
      tokenType: 'Bearer',
      run: deckReadyRun({ openEncounter: 1, nextEncounter: null, version: 2 }),
      match: matchView({ matchId: ENCOUNTER_MATCH_ID }),
    });
    const d = api(open);
    d.credentials.confirm(RUN_ID, TOKEN_A);

    const opened = await openEncounter(d, run, 1);

    expect(open).toHaveBeenCalledWith(RUN_ID, TOKEN_A, 1);
    expect(opened.matchId).toBe(ENCOUNTER_MATCH_ID);
    expect(d.credentials.token(ENCOUNTER_MATCH_ID)).toBe(TOKEN_B);
    expect(d.credentials.token(RUN_ID)).toBe(TOKEN_A);
  });

  it('explains an encounter held by another browser', async () => {
    const d = api(vi.fn().mockRejectedValue(problem(409, 'encounter-in-progress')));
    d.credentials.confirm(RUN_ID, TOKEN_A);
    await expect(openEncounter(d, deckReadyRun(), 1)).rejects.toThrow(/another browser/);
  });

  it('needs the run’s token', async () => {
    const open = vi.fn();
    await expect(openEncounter(api(open), deckReadyRun(), 1)).rejects.toThrow(
      'This browser does not hold the key for this run.',
    );
    expect(open).not.toHaveBeenCalled();
  });
});
