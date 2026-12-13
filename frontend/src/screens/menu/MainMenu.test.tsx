import { screen, waitFor } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import { http, HttpResponse } from 'msw';
import { beforeEach, describe, expect, it } from 'vitest';

import type { Services } from '../../app/services';
import { createMatch } from '../../session/createMatch';
import { FakeBackend } from '../../test/fakeBackend';
import { contentHandler, renderApp, testServices } from '../../test/renderApp';
import { TEST_HASH, TEST_RULESET, deckHandlers, testCollection } from '../../test/deckFixtures';
import { problem } from '../../test/scripted';
import { server } from '../../test/server';
import { view } from '../../test/views';

let backend: FakeBackend;
let services: Services;

beforeEach(() => {
  backend = new FakeBackend();
  server.use(contentHandler, ...backend.handlers());
  services = testServices();
});

describe('main menu', () => {
  it('shows the server status and the showcase from the public content', async () => {
    renderApp('/', services);

    expect(await screen.findByText('Server online · ruleset prototype-2')).toBeInTheDocument();
    expect(screen.getByRole('heading', { level: 1, name: 'ArcClash' })).toBeInTheDocument();
    expect(screen.queryByRole('link', { name: /Continue/ })).not.toBeInTheDocument();
  });

  it('says when the server cannot be reached and offers to try again', async () => {
    server.use(http.get('*/api/content/current', () => HttpResponse.error()));
    renderApp('/', services);

    expect(await screen.findByText('The server cannot be reached.')).toBeInTheDocument();
    expect(screen.getByRole('button', { name: 'Try again' })).toBeInTheDocument();
  });

  it('creates a Quick Duel and opens it by id, never by token', async () => {
    const { router } = renderApp('/', services);

    await userEvent.click(screen.getByRole('button', { name: 'New Quick Duel' }));

    await waitFor(() => {
      expect(router.state.location.pathname).toMatch(/^\/match\/[0-9a-f-]{36}$/);
    });
    const [matchId] = [...backend.matches.keys()];
    expect(router.state.location.pathname).toBe(`/match/${matchId}`);
    expect(router.state.location.pathname).not.toContain(backend.match(matchId!).token);
    expect(services.credentials.token(matchId!)).toBe(backend.match(matchId!).token);
  });

  it('E8: explains both formats and creates a Championship when it is chosen', async () => {
    const { router } = renderApp('/', services);

    expect(screen.getByTestId('mode-explanation')).toHaveTextContent(/first to win three duels/);
    await userEvent.click(screen.getByRole('radio', { name: 'Championship' }));
    expect(screen.getByTestId('mode-explanation')).toHaveTextContent(
      /Best of three sets with the same deck/,
    );
    await userEvent.click(screen.getByRole('button', { name: 'New Championship' }));

    await waitFor(() => {
      expect(router.state.location.pathname).toMatch(/^\/match\/[0-9a-f-]{36}$/);
    });
    expect(JSON.parse(backend.creationRequests[0]!.body)).toEqual({ mode: 'CHAMPIONSHIP' });
  });

  it('offers to continue the latest unfinished match this browser can open', async () => {
    const { matchId } = await createMatch(services.creation);
    renderApp('/', services);

    const link = await screen.findByRole('link', { name: /Continue/ });
    expect(link).toHaveAttribute('href', `/match/${matchId}`);
    expect(link).toHaveTextContent('Drafting your team');
  });

  it('does not offer to continue a finished match', async () => {
    const { matchId } = await createMatch(services.creation);
    services.index.record(
      view({
        matchId,
        status: 'MATCH_COMPLETE',
        awaiting: 'NOTHING',
        winner: 'PLAYER_ONE',
        version: 50,
      }),
    );
    renderApp('/', services);

    await screen.findByText('Server online · ruleset prototype-2');
    expect(screen.queryByRole('link', { name: /Continue/ })).not.toBeInTheDocument();
  });

  it('finishes a creation that a closed tab left behind', async () => {
    backend.faults.create.push('lose-response', 'unavailable', 'unavailable', 'unavailable');
    await expect(createMatch(services.creation)).rejects.toThrow();
    expect(services.pending.read()).not.toBeNull();

    renderApp('/', services);

    const link = await screen.findByRole('link', { name: /Continue/ });
    const [matchId] = [...backend.matches.keys()];
    expect(link).toHaveAttribute('href', `/match/${matchId}`);
    expect(services.pending.read()).toBeNull();
    expect(backend.matches.size).toBe(1);
  });
});

describe('main menu development entries', () => {
  it('hides them when the server has development content off', async () => {
    renderApp('/', services);
    await screen.findByText('Server online · ruleset prototype-2');
    expect(screen.queryByRole('button', { name: 'New development match' })).toBeNull();
    expect(screen.queryByRole('link', { name: 'Duel Lab' })).toBeNull();
  });

  it('creates a development match with the pack when it is on', async () => {
    server.use(
      http.get('*/api/development/content', () =>
        HttpResponse.json({
          packs: [
            {
              id: 'dev-e4-lab',
              label: 'E4 lab fixtures',
              description: 'Synthetic.',
              rulesetVersion: 'dev-e4-lab',
              contentHash: 'c'.repeat(64),
              counterBonus: 4,
              factions: [],
              characters: [],
              magic: [],
              events: [],
              synergies: [],
              deck: { characterIds: [], magicIds: [] },
              warnings: 0,
            },
          ],
        }),
      ),
    );
    const { router } = renderApp('/', services);

    expect(await screen.findByRole('link', { name: 'Duel Lab' })).toHaveAttribute(
      'href',
      '/practice/duel-lab',
    );
    await userEvent.click(screen.getByRole('button', { name: 'New development match' }));
    await waitFor(() => {
      expect(router.state.location.pathname).toMatch(/^\/match\//);
    });
    expect(JSON.parse(backend.creationRequests[0]!.body)).toEqual({
      mode: 'QUICK_DUEL',
      developmentPack: 'dev-e4-lab',
    });
  });

  it('E7: lets the player choose the CPU opponent and sends the choice', async () => {
    const option = (id: string, name: string) => ({ id, name, description: `${name} description` });
    const deck = (id: string, name: string, factions: string[]) => ({
      id,
      name,
      archetype: 'vanguard',
      primaryFactions: factions,
      splashFaction: null,
      suggestedPersonality: 'aggressive',
      theme: `${name} theme`,
      strengths: 'Strong attacks.',
      weaknesses: 'Few answers.',
      combinations: 'Lead strong.',
      intendedChain: null,
    });
    server.use(
      http.get('*/api/development/content', () =>
        HttpResponse.json({
          packs: [
            {
              id: 'dev-e5-wave4',
              label: 'Wave 4',
              description: 'Development.',
              rulesetVersion: 'dev-e5-wave4',
              contentHash: 'd'.repeat(64),
              counterBonus: 4,
              factions: [],
              characters: [],
              magic: [],
              events: [],
              synergies: [],
              deck: { characterIds: [], magicIds: [] },
              warnings: 0,
              cpu: {
                difficulties: [
                  option('beginner', 'Beginner'),
                  option('normal', 'Normal'),
                  option('expert', 'Expert'),
                ],
                personalities: [option('aggressive', 'Aggressive'), option('tactical', 'Tactical')],
                decks: [
                  deck('cpu-ninja-pirate', 'Shadow Corsair Cascade', ['Ninja', 'Pirate']),
                  deck('cpu-knight-mage', 'Oathbound Arcane Vanguard', ['Knight', 'Mage']),
                ],
              },
            },
          ],
        }),
      ),
    );
    const { router } = renderApp('/', services);

    const difficulty = await screen.findByLabelText('Difficulty');
    expect(difficulty).toHaveValue('normal');
    expect(screen.getByLabelText('Personality')).toHaveValue('random');
    expect(screen.getByLabelText('CPU deck')).toHaveValue('random');
    expect(screen.getByText('Normal description')).toBeInTheDocument();
    await userEvent.selectOptions(difficulty, 'expert');
    await userEvent.selectOptions(screen.getByLabelText('Personality'), 'tactical');
    await userEvent.selectOptions(screen.getByLabelText('CPU deck'), 'cpu-knight-mage');
    expect(screen.getByText('Expert description')).toBeInTheDocument();
    expect(screen.getByText('Tactical description')).toBeInTheDocument();
    expect(screen.getByText('Oathbound Arcane Vanguard theme')).toBeInTheDocument();

    await userEvent.click(screen.getByRole('button', { name: 'New development match' }));
    await waitFor(() => {
      expect(router.state.location.pathname).toMatch(/^\/match\//);
    });
    expect(JSON.parse(backend.creationRequests[0]!.body)).toEqual({
      mode: 'QUICK_DUEL',
      developmentPack: 'dev-e5-wave4',
      cpu: { difficulty: 'expert', personality: 'tactical', deck: 'cpu-knight-mage' },
    });
  });

  it('offers a choice of pack when the server has several and creates the chosen one', async () => {
    const pack = (id: string, label: string) => ({
      id,
      label,
      description: 'Provisional.',
      rulesetVersion: id,
      contentHash: 'c'.repeat(64),
      counterBonus: 4,
      factions: [],
      characters: [],
      magic: [],
      events: [],
      synergies: [],
      deck: { characterIds: [], magicIds: [] },
      warnings: 0,
    });
    server.use(
      http.get('*/api/development/content', () =>
        HttpResponse.json({
          packs: [pack('dev-e4-lab', 'E4 lab fixtures'), pack('dev-e5-wave1', 'E5 Wave 1')],
        }),
      ),
    );
    const { router } = renderApp('/', services);

    const select = await screen.findByRole('combobox', { name: 'Development pack' });
    expect(select).toHaveValue('dev-e4-lab');
    await userEvent.selectOptions(select, 'dev-e5-wave1');
    expect(screen.getByText(/E5 Wave 1: provisional test cards/)).toBeInTheDocument();
    await userEvent.click(screen.getByRole('button', { name: 'New development match' }));
    await waitFor(() => {
      expect(router.state.location.pathname).toMatch(/^\/match\//);
    });
    expect(JSON.parse(backend.creationRequests[0]!.body)).toEqual({
      mode: 'QUICK_DUEL',
      developmentPack: 'dev-e5-wave1',
    });
  });

  describe('custom decks (E6)', () => {
    const saveDeck = (name: string, characterIds: readonly string[], magicIds: readonly string[]) =>
      services.decks.create({
        name,
        rulesetVersion: TEST_RULESET,
        contentHash: TEST_HASH,
        characterIds,
        magicIds,
      })!;

    it('sends the chosen valid deck with the development match and keeps drafts unselectable', async () => {
      server.use(...deckHandlers());
      const ready = saveDeck(
        'Shadow Fleet',
        testCollection.characters.slice(11, 32).map((c) => c.id),
        testCollection.readyMadeDeck.magicIds,
      );
      saveDeck('Half done', ['ninja_test_1'], []);
      const { router } = renderApp('/', services);

      const select = await screen.findByRole('combobox', { name: 'Your deck' });
      expect(select).toHaveValue('ready-made');
      expect(screen.getByRole('option', { name: 'Half done (draft)' })).toBeDisabled();
      await userEvent.selectOptions(select, ready.id);
      expect(
        await screen.findByText(/Shadow Fleet is ready\. The CPU plays the ready-made deck/),
      ).toBeInTheDocument();

      await userEvent.click(screen.getByRole('button', { name: 'New development match' }));
      await waitFor(() => {
        expect(router.state.location.pathname).toMatch(/^\/match\//);
      });
      expect(JSON.parse(backend.creationRequests[0]!.body)).toEqual({
        mode: 'QUICK_DUEL',
        developmentPack: TEST_RULESET,
        deck: { characterIds: ready.characterIds, magicIds: ready.magicIds },
      });
    });

    it('keeps the ready-made deck as the default and sends no deck for it', async () => {
      server.use(...deckHandlers());
      renderApp('/', services);
      expect(await screen.findByRole('link', { name: 'Deck builder' })).toHaveAttribute(
        'href',
        '/decks',
      );
      await userEvent.click(screen.getByRole('button', { name: 'New development match' }));
      await waitFor(() => {
        expect(backend.creationRequests).toHaveLength(1);
      });
      expect(JSON.parse(backend.creationRequests[0]!.body)).toEqual({
        mode: 'QUICK_DUEL',
        developmentPack: TEST_RULESET,
      });
    });

    it('blocks a deck the server refuses and says why', async () => {
      server.use(...deckHandlers());
      const broken = saveDeck(
        'Ghost deck',
        [...testCollection.readyMadeDeck.characterIds.slice(0, 20), 'retired_hero'],
        testCollection.readyMadeDeck.magicIds,
      );
      renderApp('/', services);
      await userEvent.selectOptions(
        await screen.findByRole('combobox', { name: 'Your deck' }),
        broken.id,
      );
      expect(
        await screen.findByText(
          /Ghost deck cannot be used: it lists a card this ruleset does not have/,
        ),
      ).toBeInTheDocument();
      expect(screen.getByRole('button', { name: 'New development match' })).toBeDisabled();
    });

    it("shows the server's reason when it refuses a deck at creation", async () => {
      server.use(
        ...deckHandlers(),
        http.post('*/api/matches', () =>
          problem(
            422,
            'unknown-card',
            'The deck lists a card that this ruleset does not have. No match was created.',
          ),
        ),
      );
      const deck = saveDeck(
        'Valid here',
        testCollection.readyMadeDeck.characterIds,
        testCollection.readyMadeDeck.magicIds,
      );
      renderApp('/', services);
      await userEvent.selectOptions(
        await screen.findByRole('combobox', { name: 'Your deck' }),
        deck.id,
      );
      await screen.findByText(/Valid here is ready/);
      await userEvent.click(screen.getByRole('button', { name: 'New development match' }));
      expect(
        await screen.findByText(
          'The deck lists a card that this ruleset does not have. No match was created.',
        ),
      ).toBeInTheDocument();
    });

    it('keeps saved decks when the browser forgets its matches', () => {
      saveDeck('Keeper', ['ninja_test_1'], []);
      services.forgetAll();
      expect(services.decks.list().map((d) => d.name)).toEqual(['Keeper']);
    });
  });
});
