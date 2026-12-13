import { screen, waitFor, within } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import { http, HttpResponse } from 'msw';
import { beforeEach, describe, expect, it, vi } from 'vitest';

import type { Services } from '../../app/services';
import { exportDeck } from '../../decks/deckFile';
import {
  TEST_HASH,
  TEST_RULESET,
  deckHandlers,
  testCollection,
  testPack,
} from '../../test/deckFixtures';
import { contentHandler, renderApp, testServices } from '../../test/renderApp';
import { server } from '../../test/server';

let services: Services;

beforeEach(() => {
  server.use(contentHandler, ...deckHandlers());
  services = testServices();
});

const readyMade = testCollection.readyMadeDeck;

function saveDeck(
  changes: Partial<{ name: string; characterIds: string[]; magicIds: string[] }> = {},
) {
  return services.decks.create({
    name: 'Test deck',
    rulesetVersion: TEST_RULESET,
    contentHash: TEST_HASH,
    characterIds: [],
    magicIds: [],
    ...changes,
  })!;
}

describe('deck list', () => {
  it('shows an empty state and creates a deck that opens in the builder', async () => {
    const { router } = renderApp('/decks', services);

    expect(
      await screen.findByText('No deck is saved in this browser yet.', {}, { timeout: 5000 }),
    ).toBeInTheDocument();
    await userEvent.click(await screen.findByRole('button', { name: 'New empty deck' }));

    await waitFor(() => {
      expect(router.state.location.pathname).toMatch(/^\/decks\/.+/);
    });
    expect(services.decks.list()).toHaveLength(1);
    expect(
      await screen.findByRole('textbox', { name: 'Deck name' }, { timeout: 5000 }),
    ).toHaveValue('New deck');
  });

  it('explains when no ruleset accepts custom decks', async () => {
    server.use(...deckHandlers({ development: false }));
    renderApp('/decks', services);
    expect(await screen.findByText('No ruleset accepts custom decks here')).toBeInTheDocument();
  });

  it('duplicates and deletes decks after confirmation', async () => {
    saveDeck({ name: 'Alpha' });
    renderApp('/decks', services);

    await userEvent.click(await screen.findByRole('button', { name: 'Duplicate Alpha' }));
    expect(await screen.findByRole('link', { name: 'Alpha (copy)' })).toBeInTheDocument();

    await userEvent.click(screen.getByRole('button', { name: 'Delete Alpha' }));
    const confirm = screen.getByRole('group', { name: 'Delete Alpha?' });
    await userEvent.click(within(confirm).getByRole('button', { name: 'Delete' }));
    await waitFor(() => {
      expect(services.decks.list().map((d) => d.name)).toEqual(['Alpha (copy)']);
    });
  });

  it('copies a deck to another ruleset only when that ruleset has every card', async () => {
    const wider = {
      ...testPack,
      id: 'dev-test-wider',
      label: 'Wider test (synthetic)',
      rulesetVersion: 'dev-test-wider',
      contentHash: 'b'.repeat(64),
    };
    const narrower = {
      ...testPack,
      id: 'dev-test-narrower',
      label: 'Narrower test (synthetic)',
      rulesetVersion: 'dev-test-narrower',
      contentHash: 'c'.repeat(64),
      characters: testPack.characters.slice(1),
    };
    server.use(
      http.get('*/api/development/content', () =>
        HttpResponse.json({ packs: [testPack, wider, narrower] }),
      ),
    );
    const original = saveDeck({ name: 'Banners', characterIds: [...readyMade.characterIds] });
    renderApp('/decks', services);

    await userEvent.click(
      await screen.findByRole('button', { name: 'Copy Banners to another ruleset' }),
    );
    const group = screen.getByRole('group', { name: 'Copy Banners to another ruleset' });
    await userEvent.selectOptions(
      within(group).getByRole('combobox', { name: 'Target ruleset' }),
      'dev-test-narrower',
    );
    await userEvent.click(within(group).getByRole('button', { name: 'Copy as a new deck' }));
    expect(
      await screen.findByText(/“Banners” was not copied: Narrower test does not have/),
    ).toBeInTheDocument();
    expect(services.decks.list()).toHaveLength(1);

    await userEvent.selectOptions(
      within(group).getByRole('combobox', { name: 'Target ruleset' }),
      'dev-test-wider',
    );
    await userEvent.click(within(group).getByRole('button', { name: 'Copy as a new deck' }));
    expect(
      await screen.findByText(
        '“Banners (Wider test)” was created for Wider test. The original deck is unchanged.',
      ),
    ).toBeInTheDocument();
    const copy = services.decks.list().find((d) => d.id !== original.id)!;
    expect(copy).toMatchObject({
      name: 'Banners (Wider test)',
      rulesetVersion: 'dev-test-wider',
      contentHash: 'b'.repeat(64),
      characterIds: readyMade.characterIds,
    });
    expect(services.decks.get(original.id)).toEqual(original);
  });

  it('shows magic that works differently in the target before and after copying', async () => {
    const magic = testCollection.magic.map((m) => ({
      id: m.id,
      name: m.name,
      description: m.description,
      faction: m.faction ?? null,
    }));
    const adjusted = {
      ...testPack,
      id: 'dev-test-adjusted',
      label: 'Adjusted test (synthetic)',
      rulesetVersion: 'dev-test-adjusted',
      contentHash: 'd'.repeat(64),
      magic: magic.map((m) =>
        m.id === 'test_guard' ? { ...m, description: 'Protects twice.' } : m,
      ),
    };
    server.use(
      http.get('*/api/development/content', () =>
        HttpResponse.json({ packs: [{ ...testPack, magic }, adjusted] }),
      ),
    );
    const original = saveDeck({
      name: 'Guarded',
      characterIds: [...readyMade.characterIds],
      magicIds: [...readyMade.magicIds],
    });
    renderApp('/decks', services);

    await userEvent.click(
      await screen.findByRole('button', { name: 'Copy Guarded to another ruleset' }),
    );
    const group = screen.getByRole('group', { name: 'Copy Guarded to another ruleset' });
    const guard = testCollection.magic.find((m) => m.id === 'test_guard')!;
    const expected = `Test Guard (was: “${guard.description}”; now: “Protects twice.”)`;
    expect(within(group).getByRole('note', { name: 'Changed magic' })).toHaveTextContent(
      `Changed in Adjusted test: ${expected}.`,
    );
    await userEvent.click(within(group).getByRole('button', { name: 'Copy as a new deck' }));
    expect(
      await screen.findByText(
        `“Guarded (Adjusted test)” was created for Adjusted test. The original deck is unchanged. Magic that works differently in Adjusted test: ${expected}.`,
      ),
    ).toBeInTheDocument();
    expect(services.decks.get(original.id)).toEqual(original);
  });

  it('imports a pasted export and refuses a malformed one', async () => {
    renderApp('/decks', services);
    await userEvent.click(await screen.findByRole('button', { name: 'Import a deck' }));
    const code = screen.getByLabelText('Or paste a deck code');

    await userEvent.click(code);
    await userEvent.paste('{"format":"arcclash-deck","version":1,"name":"x"');
    await userEvent.click(screen.getByRole('button', { name: 'Import pasted code' }));
    expect(await screen.findByRole('alert')).toHaveTextContent('not valid JSON');
    expect(services.decks.list()).toHaveLength(0);

    await userEvent.clear(code);
    await userEvent.paste(
      exportDeck({
        id: 'elsewhere',
        name: 'Imported',
        rulesetVersion: TEST_RULESET,
        contentHash: TEST_HASH,
        characterIds: [...readyMade.characterIds],
        magicIds: [...readyMade.magicIds],
        createdAt: 0,
        updatedAt: 0,
      }),
    );
    await userEvent.click(screen.getByRole('button', { name: 'Import pasted code' }));
    expect(await screen.findByText(/“Imported” was imported\./)).toBeInTheDocument();
    expect(services.decks.list()[0]).toMatchObject({
      name: 'Imported',
      characterIds: readyMade.characterIds,
      magicIds: readyMade.magicIds,
    });
  });

  it('refuses an import with cards this ruleset does not have', async () => {
    renderApp('/decks', services);
    await userEvent.click(await screen.findByRole('button', { name: 'Import a deck' }));
    await userEvent.click(screen.getByLabelText('Or paste a deck code'));
    await userEvent.paste(
      JSON.stringify({
        format: 'arcclash-deck',
        version: 1,
        name: 'Ghosts',
        ruleset: { version: TEST_RULESET, contentHash: TEST_HASH },
        characterIds: ['ninja_test_1', 'retired_hero'],
        magicIds: [],
      }),
    );
    await userEvent.click(screen.getByRole('button', { name: 'Import pasted code' }));
    expect(await screen.findByRole('alert')).toHaveTextContent('retired_hero');
    expect(services.decks.list()).toHaveLength(0);
  });
});

describe('deck builder', () => {
  it('adds cards without duplicates, saves as you go and keeps a draft after a reload', async () => {
    const deck = saveDeck();
    const first = renderApp(`/decks/${deck.id}`, services);

    await userEvent.click(
      await screen.findByRole('button', { name: 'Add Ninja Tester 1 to the deck' }),
    );
    expect(screen.queryByRole('button', { name: 'Add Ninja Tester 1 to the deck' })).toBeNull();
    expect(
      screen.getAllByRole('button', { name: 'Remove Ninja Tester 1 from the deck' }),
    ).toHaveLength(2);
    expect(services.decks.get(deck.id)?.characterIds).toEqual(['ninja_test_1']);
    expect(await screen.findByText('Draft', {}, { timeout: 3000 })).toBeInTheDocument();

    const name = screen.getByRole('textbox', { name: 'Deck name' });
    await userEvent.clear(name);
    await userEvent.type(name, 'Shadow Fleet{Enter}');
    expect(services.decks.get(deck.id)?.name).toBe('Shadow Fleet');

    first.unmount();
    renderApp(`/decks/${deck.id}`, services);
    expect(await screen.findByRole('textbox', { name: 'Deck name' })).toHaveValue('Shadow Fleet');
    expect(screen.getByLabelText('Characters: 1 of 21')).toBeInTheDocument();
  });

  it('says so when this browser cannot keep a change, and keeps the deck as it was', async () => {
    const deck = saveDeck();
    renderApp(`/decks/${deck.id}`, services);
    const update = vi.spyOn(services.decks, 'update').mockImplementation(() => {
      services.decks.lastFailure = 'storage';
      return null;
    });

    await userEvent.click(
      await screen.findByRole('button', { name: 'Add Ninja Tester 1 to the deck' }),
    );
    expect(await screen.findByRole('alert')).toHaveTextContent('could not save the change');
    expect(services.decks.get(deck.id)?.characterIds).toEqual([]);

    update.mockRestore();
    await userEvent.click(screen.getByRole('button', { name: 'Add Ninja Tester 1 to the deck' }));
    await waitFor(() => {
      expect(screen.queryByText(/could not save the change/)).toBeNull();
    });
    expect(services.decks.get(deck.id)?.characterIds).toEqual(['ninja_test_1']);
  });

  it('says when the server cannot check the deck instead of checking forever', async () => {
    const deck = saveDeck({ ...readyMade });
    renderApp(`/decks/${deck.id}`, services);
    expect(await screen.findByText('Ready to play', {}, { timeout: 3000 })).toBeInTheDocument();

    server.use(http.post('*/api/decks/analysis', () => HttpResponse.error()));
    const first = testCollection.characters.find((c) => c.id === readyMade.characterIds[0]);
    await userEvent.click(
      screen.getAllByRole('button', { name: `Remove ${first?.name ?? ''} from the deck` })[0]!,
    );

    expect(await screen.findByText('Not checked', {}, { timeout: 5000 })).toBeInTheDocument();
    expect(screen.queryByText('Ready to play')).toBeNull();
    expect(screen.getByText(/could not check this deck/)).toBeInTheDocument();
    expect(screen.queryByLabelText('Warnings (they never block a match)')).toBeNull();
    // The change itself is saved.
    expect(services.decks.get(deck.id)?.characterIds).toHaveLength(20);
  });

  it('starts from the ready-made deck and shows potential, not active, synergies', async () => {
    const deck = saveDeck();
    renderApp(`/decks/${deck.id}`, services);

    await userEvent.click(
      await screen.findByRole('button', { name: 'Start from the ready-made deck' }),
    );

    expect(await screen.findByText('Ready to play', {}, { timeout: 3000 })).toBeInTheDocument();
    expect(screen.getByText('Potential synergies, not active ones.')).toBeInTheDocument();
    expect(screen.getByText('Ninja tier I')).toBeInTheDocument();
    expect(screen.getByText('Ninja → Pirate')).toBeInTheDocument();
    expect(screen.getByText('Test Ambush')).toBeInTheDocument();
    // Every add button is disabled once both lists are full.
    await userEvent.click(screen.getByRole('radio', { name: /^Magic/ }));
    expect(screen.getByRole('button', { name: 'Add Test Spare to the deck' })).toBeDisabled();
  });

  it('warns when faction magic has no eligible fighter, without blocking the deck', async () => {
    const characterIds = testCollection.characters
      .filter((c) => c.faction !== 'Mage')
      .slice(0, 21)
      .map((c) => c.id);
    const magicIds = [
      ...readyMade.magicIds.filter((id) => id !== 'test_knight_art'),
      'test_mage_art',
    ];
    const deck = saveDeck({ characterIds, magicIds });
    renderApp(`/decks/${deck.id}`, services);

    const warnings = await screen.findByRole('list', {
      name: 'Warnings (they never block a match)',
    });
    expect(warnings).toHaveTextContent(
      'Test Mage Art can be used only by Mage fighters, and this deck has none.',
    );
    expect(await screen.findByText('Ready to play', {}, { timeout: 3000 })).toBeInTheDocument();
    expect(screen.getByText('Unusable')).toBeInTheDocument();
  });

  it('shows full card details in a dialog that Escape closes, returning focus', async () => {
    const deck = saveDeck();
    renderApp(`/decks/${deck.id}`, services);

    const opener = await screen.findByRole('button', { name: 'Details of Ninja Tester 2' });
    await userEvent.click(opener);
    const dialog = screen.getByRole('dialog', { name: 'Ninja Tester 2' });
    expect(dialog).toHaveTextContent('Ninja Trick 2');
    expect(dialog).toHaveTextContent('Gain +2 ATK.');
    expect(dialog).toHaveTextContent('Stat manipulation');
    expect(within(dialog).getByRole('button', { name: 'Close' })).toHaveFocus();

    await userEvent.click(within(dialog).getByRole('button', { name: 'Add to deck' }));
    expect(services.decks.get(deck.id)?.characterIds).toEqual(['ninja_test_2']);

    await userEvent.keyboard('{Escape}');
    expect(screen.queryByRole('dialog')).toBeNull();
    expect(opener).toHaveFocus();
  });

  it('shows faction eligibility of magic in the collection', async () => {
    const deck = saveDeck();
    renderApp(`/decks/${deck.id}`, services);
    await userEvent.click(await screen.findByRole('radio', { name: /^Magic/ }));
    expect(screen.getByText('Pirate fighters only')).toBeInTheDocument();
    expect(screen.getAllByText('Universal: any fighter').length).toBeGreaterThan(0);
  });

  it('marks cards the ruleset no longer has instead of dropping them', async () => {
    const deck = saveDeck({ characterIds: ['ninja_test_1', 'retired_hero'] });
    renderApp(`/decks/${deck.id}`, services);

    const unknown = await screen.findByRole('list', { name: 'Cards this ruleset does not have' });
    expect(unknown).toHaveTextContent('retired_hero');
    expect(services.decks.get(deck.id)?.characterIds).toEqual(['ninja_test_1', 'retired_hero']);
    await userEvent.click(
      screen.getByRole('button', { name: 'Remove the unknown card retired_hero from the deck' }),
    );
    expect(services.decks.get(deck.id)?.characterIds).toEqual(['ninja_test_1']);
  });

  it('says when a deck address does not exist', async () => {
    renderApp('/decks/missing', services);
    expect(await screen.findByText('Deck not found')).toBeInTheDocument();
  });
});
