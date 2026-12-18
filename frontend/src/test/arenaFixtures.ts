import { http, HttpResponse } from 'msw';

import type { ArenaView } from '../api/arenaSchemas';
import { TEST_RULESET, testCollection, testPack } from './deckFixtures';
import { problem } from './scripted';
import { view as matchView } from './views';

/*
 * A small stand-in for the Draft Arena endpoints (E9) over the synthetic deck-builder collection:
 * it keeps one run's view, hands out offers in collection order and records every request. Test
 * content and behaviour only; the server's real rules are tested in the backend.
 */

export const RUN_ID = '3b7e9c1a-5d2f-4e8b-9a6c-1f2e3d4c5b6a';
export const RUN_TOKEN = 'arena-run-token-0000000000000000000000000';
export const ENCOUNTER_MATCH_ID = '9a8b7c6d-5e4f-4a3b-8c2d-1e0f9a8b7c6d';
export const ENCOUNTER_TOKEN = 'arena-match-token-00000000000000000000000';

const characterIds = testCollection.characters.map((c) => c.id);
const magicIds = testCollection.magic.map((m) => m.id);

export interface RecordedRequest {
  readonly method: string;
  readonly path: string;
  readonly authorization: string | null;
  readonly idempotencyKey: string | null;
  readonly body: unknown;
}

export function emptyRun(overrides: Partial<ArenaView> = {}): ArenaView {
  return {
    runId: RUN_ID,
    status: 'CHARACTER_DRAFT',
    rulesetVersion: TEST_RULESET,
    development: true,
    version: 1,
    wins: 0,
    losses: 0,
    winsToComplete: 7,
    lossesToEliminate: 3,
    maxEncounters: 9,
    draft: { kind: 'CHARACTER', pickNumber: 1, picks: 21, offer: characterIds.slice(0, 3) },
    deck: { characterIds: [], magicIds: [], complete: false },
    nextEncounter: null,
    openEncounter: null,
    encounters: [],
    endReason: null,
    createdAt: '2026-12-13T10:00:00Z',
    completedAt: null,
    ...overrides,
  };
}

/** A run whose deck is complete and that waits for encounter 1 (or a later one). */
export function deckReadyRun(overrides: Partial<ArenaView> = {}): ArenaView {
  return emptyRun({
    status: 'ENCOUNTERS',
    draft: null,
    deck: {
      characterIds: characterIds.slice(0, 21),
      magicIds: magicIds.slice(0, 8),
      complete: true,
    },
    nextEncounter: { encounterNumber: 1, difficulty: 'easy' },
    ...overrides,
  });
}

export class FakeArena {
  run: ArenaView | null = null;
  readonly requests: RecordedRequest[] = [];

  /** The test pack with CPU options, as GET /api/development/content lists it. */
  static pack() {
    return {
      ...testPack,
      cpu: {
        difficulties: [{ id: 'easy', name: 'Easy', description: 'Easy.' }],
        personalities: [{ id: 'combo', name: 'Combo', description: 'Combo.' }],
        decks: [],
      },
    };
  }

  private bump(changes: Partial<ArenaView>): ArenaView {
    if (this.run === null) {
      throw new Error('no run');
    }
    this.run = { ...this.run, ...changes, version: this.run.version + 1 };
    return this.run;
  }

  private authorized(request: Request): boolean {
    return request.headers.get('Authorization') === `Bearer ${RUN_TOKEN}` && this.run !== null;
  }

  private async record(request: Request, path: string): Promise<unknown> {
    const body: unknown = request.method === 'POST' ? await request.json() : undefined;
    this.requests.push({
      method: request.method,
      path,
      authorization: request.headers.get('Authorization'),
      idempotencyKey: request.headers.get('Idempotency-Key'),
      body,
    });
    return body;
  }

  handlers() {
    return [
      http.get('*/api/development/content', () => HttpResponse.json({ packs: [FakeArena.pack()] })),
      http.post('*/api/arena/runs', async ({ request }) => {
        await this.record(request, '/api/arena/runs');
        this.run ??= emptyRun();
        return HttpResponse.json(
          { runId: RUN_ID, participantToken: RUN_TOKEN, tokenType: 'Bearer', run: this.run },
          { status: 201 },
        );
      }),
      http.get('*/api/arena/runs/:runId', async ({ request }) => {
        await this.record(request, new URL(request.url).pathname);
        return this.authorized(request)
          ? HttpResponse.json(this.run)
          : problem(404, 'arena-run-not-found', 'Arena run not found.');
      }),
      http.post('*/api/arena/runs/:runId/character-picks', async ({ request }) => {
        const body = (await this.record(request, 'character-picks')) as {
          pickNumber: number;
          characterId: string;
        };
        const run = this.run;
        if (!this.authorized(request) || run?.draft == null) {
          return problem(404, 'arena-run-not-found');
        }
        if (!run.draft.offer.includes(body.characterId)) {
          return problem(
            422,
            'card-not-offered',
            'That card is not one of the three cards offered.',
          );
        }
        const picked = [...run.deck.characterIds, body.characterId];
        const next = body.pickNumber + 1;
        return HttpResponse.json(
          this.bump({
            draft: {
              kind: 'CHARACTER',
              pickNumber: next,
              picks: 21,
              offer: characterIds.slice(((next - 1) * 3) % 30, (((next - 1) * 3) % 30) + 3),
            },
            deck: { ...run.deck, characterIds: picked },
          }),
        );
      }),
      http.post('*/api/arena/runs/:runId/magic-picks', async ({ request }) => {
        const body = (await this.record(request, 'magic-picks')) as { magicId: string };
        const run = this.run;
        if (!this.authorized(request) || run === null) {
          return problem(404, 'arena-run-not-found');
        }
        return HttpResponse.json(
          this.bump({
            draft: { kind: 'MAGIC', pickNumber: 2, picks: 8, offer: magicIds.slice(3, 6) },
            deck: { ...run.deck, magicIds: [...run.deck.magicIds, body.magicId] },
          }),
        );
      }),
      http.post('*/api/arena/runs/:runId/encounters', async ({ request }) => {
        const body = (await this.record(request, 'encounters')) as { encounterNumber: number };
        const run = this.run;
        if (!this.authorized(request) || run === null) {
          return problem(404, 'arena-run-not-found');
        }
        const updated = this.bump({
          nextEncounter: null,
          openEncounter: body.encounterNumber,
          encounters: [
            ...run.encounters,
            {
              encounterNumber: body.encounterNumber,
              matchId: ENCOUNTER_MATCH_ID,
              difficulty: run.nextEncounter?.difficulty ?? 'easy',
              personality: null,
              strategy: null,
              cpuDeck: null,
              outcome: null,
              yourDuelWins: 0,
              opponentDuelWins: 0,
            },
          ],
        });
        return HttpResponse.json({
          runId: RUN_ID,
          encounterNumber: body.encounterNumber,
          matchId: ENCOUNTER_MATCH_ID,
          participantToken: ENCOUNTER_TOKEN,
          tokenType: 'Bearer',
          run: updated,
          match: matchView({
            matchId: ENCOUNTER_MATCH_ID,
            rulesetVersion: TEST_RULESET,
            arena: { runId: RUN_ID, encounterNumber: body.encounterNumber },
          }),
        });
      }),
      http.post('*/api/arena/runs/:runId/abandon', async ({ request }) => {
        await this.record(request, 'abandon');
        if (!this.authorized(request) || this.run === null) {
          return problem(404, 'arena-run-not-found');
        }
        return HttpResponse.json(
          this.bump({
            status: 'ABANDONED',
            endReason: 'ABANDONED',
            draft: null,
            nextEncounter: null,
            openEncounter: null,
            completedAt: '2026-12-13T11:00:00Z',
          }),
        );
      }),
      http.get(`*/api/matches/${ENCOUNTER_MATCH_ID}`, () =>
        HttpResponse.json(
          matchView({
            matchId: ENCOUNTER_MATCH_ID,
            rulesetVersion: TEST_RULESET,
            arena: { runId: RUN_ID, encounterNumber: 1 },
          }),
        ),
      ),
    ];
  }
}
