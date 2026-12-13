import { screen, waitFor, within } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import { http, HttpResponse } from 'msw';
import { beforeEach, describe, expect, it } from 'vitest';

import type { Services } from '../../app/services';
import {
  deckReadyRun,
  ENCOUNTER_MATCH_ID,
  ENCOUNTER_TOKEN,
  emptyRun,
  FakeArena,
  RUN_ID,
  RUN_TOKEN,
} from '../../test/arenaFixtures';
import { TEST_RULESET, deckHandlers, testCollection } from '../../test/deckFixtures';
import { contentHandler, renderApp, testServices } from '../../test/renderApp';
import { server } from '../../test/server';
import { view as matchView } from '../../test/views';

let services: Services;
let arena: FakeArena;

beforeEach(() => {
  arena = new FakeArena();
  server.use(contentHandler, ...arena.handlers(), ...deckHandlers());
  services = testServices();
});

function holdRun() {
  services.credentials.confirm(RUN_ID, RUN_TOKEN);
}

const characterName = (id: string) => testCollection.characters.find((c) => c.id === id)!.name;

describe('Draft Arena introduction', () => {
  it('explains the run and starts one with an idempotency key, then opens its draft', async () => {
    const { router } = renderApp('/arena', services);

    expect(await screen.findByRole('heading', { name: 'Draft Arena' })).toBeInTheDocument();
    expect(screen.getByText(/Draft 21 characters\./)).toBeInTheDocument();
    expect(screen.getByText(/Draft 8 magic cards\./)).toBeInTheDocument();
    expect(screen.getByText(/Seven wins or three losses/)).toBeInTheDocument();
    expect(screen.getByText('Expert')).toBeInTheDocument();
    expect(screen.getByText(/copy the deck you drafted into the deck builder/)).toBeInTheDocument();

    await userEvent.click(await screen.findByRole('button', { name: 'Start a new run' }));

    await waitFor(() => {
      expect(router.state.location.pathname).toBe(`/arena/${RUN_ID}`);
    });
    expect(
      await screen.findByRole('heading', { name: 'Character pick 1 of 21' }, { timeout: 5000 }),
    ).toBeInTheDocument();
    const creation = arena.requests.find((r) => r.path === '/api/arena/runs')!;
    expect(creation.body).toEqual({ developmentPack: TEST_RULESET });
    expect(creation.idempotencyKey).toMatch(/.{16,}/);
    expect(services.credentials.token(RUN_ID)).toBe(RUN_TOKEN);
    expect(router.state.location.pathname).not.toContain(RUN_TOKEN);
    expect(services.runs.list().map((r) => r.runId)).toEqual([RUN_ID]);
  });

  it('says when development content with CPU decks is not available', async () => {
    server.use(...deckHandlers({ development: false }));
    renderApp('/arena', services);
    expect(
      await screen.findByText(/needs local development content with CPU decks/),
    ).toBeInTheDocument();
    expect(screen.queryByRole('button', { name: 'Start a new run' })).toBeNull();
  });
});

describe('arena deck draft', () => {
  it('picks one of the three offered characters and shows the picks by faction', async () => {
    arena.run = emptyRun();
    holdRun();
    renderApp(`/arena/${RUN_ID}`, services);

    const offer = await screen.findByRole('list', { name: 'Offered cards' }, { timeout: 5000 });
    const buttons = within(offer).getAllByRole('button');
    expect(buttons).toHaveLength(3);
    const take = screen.getByRole('button', { name: 'Choose a card' });
    expect(take).toBeDisabled();

    await userEvent.click(buttons[1]!);
    const chosen = arena.run.draft!.offer[1]!;
    await userEvent.click(screen.getByRole('button', { name: `Take ${characterName(chosen)}` }));

    expect(
      await screen.findByRole('heading', { name: 'Character pick 2 of 21' }),
    ).toBeInTheDocument();
    expect(arena.requests.at(-1)!.body).toEqual({ pickNumber: 1, characterId: chosen });
    const deck = screen.getByRole('region', { name: 'Your picks' });
    expect(within(deck).getByText(/1\/21 characters/)).toBeInTheDocument();
    expect(within(deck).getByText(characterName(chosen), { exact: false })).toBeInTheDocument();
  });

  it('shows the server’s refusal and keeps the stored offer', async () => {
    arena.run = emptyRun();
    holdRun();
    renderApp(`/arena/${RUN_ID}`, services);
    const offer = await screen.findByRole('list', { name: 'Offered cards' }, { timeout: 5000 });
    // The offer changed on the server (another tab picked): the request is refused.
    arena.run = emptyRun({
      draft: { kind: 'CHARACTER', pickNumber: 1, picks: 21, offer: ['x', 'y', 'z'] },
    });
    await userEvent.click(within(offer).getAllByRole('button')[0]!);
    await userEvent.click(screen.getByRole('button', { name: /^Take / }));
    expect(await screen.findByRole('alert')).toHaveTextContent('not one of the three cards');
  });

  it('offers magic with how many drafted fighters can use it', async () => {
    const characters = testCollection.characters.filter((c) => c.faction === 'Ninja');
    arena.run = emptyRun({
      status: 'MAGIC_DRAFT',
      draft: {
        kind: 'MAGIC',
        pickNumber: 1,
        picks: 8,
        offer: ['test_boost', 'test_ninja_art', 'test_guard'],
      },
      deck: {
        characterIds: [
          ...characters.map((c) => c.id),
          ...testCollection.characters.slice(8, 21).map((c) => c.id),
        ],
        magicIds: [],
        complete: false,
      },
    });
    holdRun();
    renderApp(`/arena/${RUN_ID}`, services);

    expect(
      await screen.findByRole('heading', { name: 'Magic pick 1 of 8' }, { timeout: 5000 }),
    ).toBeInTheDocument();
    expect(
      screen.getByRole('button', {
        name: /Test Ninja Art: Ninja fighters only; 8 of your fighters/,
      }),
    ).toBeInTheDocument();
    expect(screen.getAllByText('21 of your 21 fighters can use it')).toHaveLength(2);
    await userEvent.click(screen.getByRole('button', { name: /Test Ninja Art/ }));
    await userEvent.click(screen.getByRole('button', { name: 'Take Test Ninja Art' }));
    await waitFor(() => {
      expect(arena.requests.at(-1)!.body).toEqual({ pickNumber: 1, magicId: 'test_ninja_art' });
    });
  });
});

describe('arena dashboard', () => {
  it('starts the next encounter in one click and opens its match with its own token', async () => {
    arena.run = deckReadyRun();
    holdRun();
    const { router } = renderApp(`/arena/${RUN_ID}`, services);

    expect(
      await screen.findByRole('heading', { name: 'Record 0–0' }, { timeout: 5000 }),
    ).toBeInTheDocument();
    expect(screen.getByText(/Encounter 1 of at most 9/)).toHaveTextContent('Easy');
    await userEvent.click(screen.getByRole('button', { name: 'Start encounter 1' }));

    await waitFor(() => {
      expect(router.state.location.pathname).toBe(`/match/${ENCOUNTER_MATCH_ID}`);
    });
    expect(arena.requests.find((r) => r.path === 'encounters')!.body).toEqual({
      encounterNumber: 1,
    });
    expect(services.credentials.token(ENCOUNTER_MATCH_ID)).toBe(ENCOUNTER_TOKEN);
    expect(services.index.get(ENCOUNTER_MATCH_ID)?.arena).toEqual({
      runId: RUN_ID,
      encounterNumber: 1,
    });
  });

  it('continues an open encounter this browser holds without asking the server', async () => {
    arena.run = deckReadyRun({
      nextEncounter: null,
      openEncounter: 1,
      encounters: [
        {
          encounterNumber: 1,
          matchId: ENCOUNTER_MATCH_ID,
          difficulty: 'easy',
          personality: null,
          strategy: null,
          cpuDeck: null,
          outcome: null,
          yourDuelWins: 1,
          opponentDuelWins: 0,
        },
      ],
    });
    holdRun();
    services.credentials.confirm(ENCOUNTER_MATCH_ID, ENCOUNTER_TOKEN);
    const { router } = renderApp(`/arena/${RUN_ID}`, services);

    await userEvent.click(
      await screen.findByRole('button', { name: 'Continue the encounter' }, { timeout: 5000 }),
    );
    await waitFor(() => {
      expect(router.state.location.pathname).toBe(`/match/${ENCOUNTER_MATCH_ID}`);
    });
    expect(arena.requests.filter((r) => r.path === 'encounters')).toHaveLength(0);
    expect(screen.queryByText('Hidden until the encounter ends')).toBeNull();
  });

  it('asks before abandoning and then shows the ended run', async () => {
    arena.run = deckReadyRun({
      wins: 2,
      losses: 1,
      nextEncounter: { encounterNumber: 4, difficulty: 'normal' },
    });
    holdRun();
    renderApp(`/arena/${RUN_ID}`, services);

    await userEvent.click(
      await screen.findByRole('button', { name: 'Abandon run…' }, { timeout: 5000 }),
    );
    const dialog = screen.getByRole('alertdialog');
    expect(dialog).toHaveTextContent('It ends at 2–1');
    await userEvent.click(within(dialog).getByRole('button', { name: 'Keep playing' }));
    expect(arena.requests.filter((r) => r.path === 'abandon')).toHaveLength(0);

    await userEvent.click(screen.getByRole('button', { name: 'Abandon run…' }));
    await userEvent.click(screen.getByRole('button', { name: 'Yes, abandon the run' }));
    expect(await screen.findByRole('heading', { name: 'Final record 2–1' })).toBeInTheDocument();
    expect(arena.requests.find((r) => r.path === 'abandon')!.body).toEqual({ confirm: true });
    expect(screen.getByText(/You abandoned the run at 2–1/)).toBeInTheDocument();
  });
});

describe('arena result', () => {
  it('copies the complete deck into the deck builder as an independent deck', async () => {
    arena.run = deckReadyRun({
      status: 'COMPLETE',
      wins: 7,
      losses: 2,
      nextEncounter: null,
      endReason: 'SEVEN_WINS',
      completedAt: '2026-12-13T12:00:00Z',
    });
    holdRun();
    const { router } = renderApp(`/arena/${RUN_ID}`, services);

    expect(
      await screen.findByRole('heading', { name: 'Final record 7–2' }, { timeout: 5000 }),
    ).toBeInTheDocument();
    expect(screen.getByText(/Seven wins: the run is complete/)).toBeInTheDocument();
    await userEvent.click(
      screen.getByRole('button', { name: 'Copy the deck to the deck builder' }),
    );

    const [saved] = services.decks.list();
    expect(saved).toBeDefined();
    expect(saved!.rulesetVersion).toBe(TEST_RULESET);
    expect(saved!.characterIds).toEqual(arena.run.deck.characterIds);
    expect(saved!.magicIds).toEqual(arena.run.deck.magicIds);
    expect(saved!.name).toBe('Arena deck 7–2 (2026-12-13)');
    await waitFor(() => {
      expect(router.state.location.pathname).toBe(`/decks/${saved!.id}`);
    });
    // The copy is independent: editing it never touches the run.
    services.decks.update(saved!.id, { characterIds: [] });
    expect(arena.run.deck.characterIds).toHaveLength(21);
    expect(arena.requests.filter((r) => r.method === 'POST')).toHaveLength(0);
  });

  it('never offers an unfinished draft as a deck', async () => {
    arena.run = emptyRun({
      status: 'ABANDONED',
      draft: null,
      endReason: 'ABANDONED',
      completedAt: '2026-12-13T12:00:00Z',
      deck: {
        characterIds: testCollection.characters.slice(0, 5).map((c) => c.id),
        magicIds: [],
        complete: false,
      },
    });
    holdRun();
    renderApp(`/arena/${RUN_ID}`, services);

    expect(
      await screen.findByText(/no complete deck to copy/, {}, { timeout: 5000 }),
    ).toBeInTheDocument();
    expect(screen.queryByRole('button', { name: 'Copy the deck to the deck builder' })).toBeNull();
    expect(screen.getByText(/Your picks \(incomplete draft\)/)).toBeInTheDocument();
  });

  it('explains when this browser does not hold the run', async () => {
    arena.run = emptyRun();
    renderApp(`/arena/${RUN_ID}`, services);
    expect(
      await screen.findByText(
        'This browser does not hold the key for this run.',
        {},
        { timeout: 5000 },
      ),
    ).toBeInTheDocument();
  });
});

describe('arena encounter result', () => {
  it('offers the next encounter in one click after an arena match', async () => {
    arena.run = deckReadyRun({
      wins: 2,
      nextEncounter: { encounterNumber: 3, difficulty: 'normal' },
    });
    holdRun();
    const finished = matchView({
      matchId: ENCOUNTER_MATCH_ID,
      rulesetVersion: TEST_RULESET,
      status: 'MATCH_COMPLETE',
      awaiting: 'NOTHING',
      draft: null,
      winner: 'PLAYER_ONE',
      score: { yourDuelWins: 3, opponentDuelWins: 1, yourSetWins: 1, opponentSetWins: 0 },
      sets: [{ setNumber: 1, yourDuelWins: 3, opponentDuelWins: 1, winner: 'PLAYER_ONE' }],
      arena: { runId: RUN_ID, encounterNumber: 2 },
      version: 40,
    });
    services.credentials.confirm(ENCOUNTER_MATCH_ID, ENCOUNTER_TOKEN);
    services.acceptView(finished);
    server.use(http.get(`*/api/matches/${ENCOUNTER_MATCH_ID}`, () => HttpResponse.json(finished)));
    renderApp(`/match/${ENCOUNTER_MATCH_ID}`, services);

    expect(
      await screen.findByText('Draft Arena · encounter 2 complete', {}, { timeout: 5000 }),
    ).toBeInTheDocument();
    const next = await screen.findByRole('button', { name: 'Next encounter (Normal)' });
    expect(screen.queryByRole('button', { name: /New Quick Duel/ })).toBeNull();
    // The match banner names the encounter and links back to its run.
    const banner = screen.getByTestId('arena-encounter');
    expect(banner).toHaveTextContent('Draft Arena · encounter 2 with your arena deck');
    expect(within(banner).getByRole('link', { name: 'run overview' })).toHaveAttribute(
      'href',
      `/arena/${RUN_ID}`,
    );
    await userEvent.click(next);
    await waitFor(() => {
      expect(arena.requests.find((r) => r.path === 'encounters')?.body).toEqual({
        encounterNumber: 3,
      });
    });
  });
});
