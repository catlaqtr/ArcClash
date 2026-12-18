import { describe, expect, it } from 'vitest';

import { deckReadyRun, emptyRun } from '../test/arenaFixtures';
import { view } from '../test/views';
import { ArenaViewSchema, arenaStatusLabel } from './arenaSchemas';
import { createApiClient } from './client';
import { MatchViewSchema } from './schemas';

describe('Draft Arena schemas', () => {
  it('reads a run view and labels its status', () => {
    expect(ArenaViewSchema.parse(emptyRun())).toEqual(emptyRun());
    expect(arenaStatusLabel(emptyRun())).toBe('Drafting characters');
    expect(arenaStatusLabel(deckReadyRun({ wins: 3, losses: 1 }))).toBe('Record 3–1');
    expect(arenaStatusLabel({ status: 'COMPLETE', wins: 7, losses: 2 })).toBe('Finished 7–2');
    expect(arenaStatusLabel({ status: 'ABANDONED', wins: 1, losses: 0 })).toBe('Abandoned at 1–0');
  });

  it('reads match views from servers before the arena as ordinary matches', () => {
    const { arena: _arena, ...older } = view();
    expect(MatchViewSchema.parse(older).arena).toBeNull();
    const encounter = view({ arena: { runId: emptyRun().runId, encounterNumber: 4 } });
    expect(MatchViewSchema.parse(encounter).arena).toEqual({
      runId: emptyRun().runId,
      encounterNumber: 4,
    });
  });

  it('never puts anything but a run id in an arena path', async () => {
    const calls: string[] = [];
    const api = createApiClient({
      baseUrl: 'http://localhost',
      fetch: (input) => {
        calls.push(input instanceof Request ? input.url : input.toString());
        return Promise.resolve(new Response('{}', { status: 500 }));
      },
    });
    await expect(api.getArenaRun!('../matches', 'token')).rejects.toMatchObject({
      failure: { code: 'arena-run-not-found' },
    });
    expect(calls).toEqual([]);
  });
});
