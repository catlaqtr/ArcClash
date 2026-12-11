import { readFile } from 'node:fs/promises';

import { expect, request, test, type Page } from '@playwright/test';

import { chooseMagic, draftTeam, MATCH_URL, playToTheEnd } from './play';

/*
 * E6 against the real backend with development content on (ARCCLASH_DEVELOPMENT_CONTENT_ENABLED
 * =true): build a custom deck from the Wave 1 collection, keep it across reloads, export and
 * import it, play a complete development match with it, and edit it afterwards without touching
 * the match. The server validates the deck and decides every result.
 */

const PACK = 'dev-e5-wave1';
const API = 'http://localhost:8081';

interface CollectionCard {
  id: string;
  name: string;
  faction?: string | null;
  ability?: { name: string } | null;
}
interface Collection {
  characters: CollectionCard[];
  magic: CollectionCard[];
  readyMadeDeck: { characterIds: string[]; magicIds: string[] };
}

let collection: Collection;

test.beforeAll(async () => {
  const api = await request.newContext();
  const response = await api.get(`${API}/api/decks/collection/${PACK}`).catch(() => null);
  expect(
    response?.status(),
    'start the backend on :8081 with ARCCLASH_DEVELOPMENT_CONTENT_ENABLED=true (see frontend/README.md)',
  ).toBe(200);
  collection = (await response!.json()) as Collection;
  await api.dispose();
});

/** A valid deck that shares no card with the ready-made deck the CPU plays. */
function disjointDeck() {
  const ready = new Set([
    ...collection.readyMadeDeck.characterIds,
    ...collection.readyMadeDeck.magicIds,
  ]);
  return {
    characters: collection.characters.filter((c) => !ready.has(c.id)).slice(0, 21),
    magic: collection.magic.filter((m) => !ready.has(m.id)).slice(0, 8),
  };
}

async function storedDecks(page: Page) {
  return page.evaluate(() => {
    const raw = localStorage.getItem('arcclash.v1.decks');
    return raw === null
      ? []
      : (
          JSON.parse(raw) as {
            decks: { id: string; name: string; characterIds: string[]; magicIds: string[] }[];
          }
        ).decks;
  });
}

async function matchView(page: Page, matchId: string) {
  return page.evaluate(async (id) => {
    const raw = localStorage.getItem(`arcclash.v1.token.${id}`);
    const token = raw === null ? '' : (JSON.parse(raw) as { token: string }).token;
    const response = await fetch(`/api/matches/${id}`, {
      headers: { Authorization: `Bearer ${token}` },
    });
    return (await response.json()) as {
      status: string;
      development: boolean;
      roster: { character: { id: string } }[];
      magic: { deck: { id: string }[] };
      opponent: Record<string, unknown>;
      duels: { opponent?: { fighter?: { id: string } } }[];
      version: number;
    };
  }, matchId);
}

async function newEmptyDeck(page: Page) {
  await page.goto('/decks');
  await page.getByRole('button', { name: 'New empty deck' }).click();
  await page.waitForURL(/\/decks\/.+/);
  await expect(page.getByRole('textbox', { name: 'Deck name' })).toHaveValue('New deck');
}

test('build a custom deck, keep it, export and import it, play with it, edit it', async ({
  page,
}) => {
  test.setTimeout(300_000);
  const errors: string[] = [];
  page.on('pageerror', (error) => errors.push(error.message));
  const deck = disjointDeck();

  // Build: 21 characters and 8 magic cards, none twice.
  await newEmptyDeck(page);
  const name = page.getByRole('textbox', { name: 'Deck name' });
  await name.fill('Playwright Banners');
  await name.press('Enter');
  for (const c of deck.characters) {
    await page.getByRole('button', { name: `Add ${c.name} to the deck` }).click();
  }
  await expect(
    page.getByRole('button', { name: `Add ${deck.characters[0]!.name} to the deck` }),
  ).toHaveCount(0);
  await expect(page.getByLabel('Characters: 21 of 21')).toBeVisible();
  await expect(page.getByText('Draft', { exact: true })).toBeVisible();
  await page.getByRole('radio', { name: /^Magic/ }).check();
  for (const m of deck.magic) {
    await page.getByRole('button', { name: `Add ${m.name} to the deck` }).click();
  }
  await expect(page.getByText('Ready to play', { exact: true })).toBeVisible();
  await expect(page.getByText('Potential synergies, not active ones.')).toBeVisible();
  await expect(page.getByRole('heading', { name: /^Roster tiers/ })).toBeVisible();

  // Kept across a reload of the page.
  await page.reload();
  await expect(page.getByRole('textbox', { name: 'Deck name' })).toHaveValue('Playwright Banners');
  await expect(page.getByLabel('Characters: 21 of 21')).toBeVisible();
  await expect(page.getByLabel('Magic: 8 of 8')).toBeVisible();
  const [saved] = await storedDecks(page);
  expect(saved!.characterIds).toEqual(deck.characters.map((c) => c.id));
  expect(saved!.magicIds).toEqual(deck.magic.map((m) => m.id));

  // Export as a file and import it again: the same deck, under a new local id.
  const [download] = await Promise.all([
    page.waitForEvent('download'),
    page.getByRole('button', { name: 'Export file' }).click(),
  ]);
  expect(download.suggestedFilename()).toBe('playwright-banners.arcclash-deck.json');
  const exported = await readFile(await download.path(), 'utf8');
  expect(Object.keys(JSON.parse(exported) as object).sort()).toEqual(
    ['characterIds', 'format', 'magicIds', 'name', 'ruleset', 'version'].sort(),
  );
  await page.goto('/decks');
  await page.getByRole('button', { name: 'Import a deck' }).click();
  await page.getByLabel('Deck file (.json)').setInputFiles({
    name: 'deck.json',
    mimeType: 'application/json',
    buffer: Buffer.from(exported),
  });
  await expect(page.getByText('“Playwright Banners” was imported.')).toBeVisible();
  const decks = await storedDecks(page);
  expect(decks).toHaveLength(2);
  expect(decks[1]!.id).not.toBe(decks[0]!.id);
  expect(decks[1]!.characterIds).toEqual(decks[0]!.characterIds);
  expect(decks[1]!.magicIds).toEqual(decks[0]!.magicIds);

  // Play a complete development match with it.
  await page.goto('/');
  const development = page.getByRole('region', { name: 'Development content' });
  await development.getByRole('combobox', { name: 'Development pack' }).selectOption(PACK);
  await development.getByRole('combobox', { name: 'Your deck' }).selectOption(saved!.id);
  await expect(development.getByText(/Playwright Banners is ready/)).toBeVisible();
  await development.getByRole('button', { name: 'New development match' }).click();
  await page.waitForURL(MATCH_URL);
  const matchId = new URL(page.url()).pathname.split('/').pop()!;

  await draftTeam(page);
  // The drafted team and the magic deck come from the custom deck.
  const drafted = await matchView(page, matchId);
  const ownIds = new Set([...saved!.characterIds, ...saved!.magicIds]);
  expect(drafted.roster).toHaveLength(5);
  expect(drafted.roster.every((r) => ownIds.has(r.character.id))).toBe(true);
  expect(drafted.magic.deck.map((m) => m.id).sort()).toEqual([...saved!.magicIds].sort());
  await chooseMagic(page);
  const labels = await playToTheEnd(page, { magic: true });
  expect(labels.at(-1)).toBe('See the match result');

  const before = await matchView(page, matchId);
  expect(before.status).toBe('MATCH_COMPLETE');
  expect(before.development).toBe(true);
  // The CPU played its ready-made deck: none of its revealed fighters is from the custom deck.
  const revealed = before.opponent['revealedFighters'] as { id: string }[];
  expect(revealed.length).toBeGreaterThan(0);
  const cpuDeck = new Set(collection.readyMadeDeck.characterIds);
  expect(revealed.every((f) => cpuDeck.has(f.id) && !ownIds.has(f.id))).toBe(true);
  // The opponent section carries only public data, never a deck, roster or offers.
  expect(Object.keys(before.opponent).sort()).toEqual(
    ['fightersRemaining', 'kind', 'ready', 'revealedFighters', 'revealedMagic', 'seat'].sort(),
  );

  // Edit the deck afterwards: the finished match is exactly as it was.
  await page.goto(`/decks/${saved!.id}`);
  await page
    .getByRole('button', { name: `Remove ${deck.characters[0]!.name} from the deck` })
    .first()
    .click();
  await expect(page.getByLabel('Characters: 20 of 21')).toBeVisible();
  const after = await matchView(page, matchId);
  expect(after).toEqual(before);
  expect(errors).toEqual([]);
});

test('malformed and unknown-card imports are refused and change nothing', async ({ page }) => {
  await page.goto('/decks');
  await page.getByRole('button', { name: 'Import a deck' }).click();
  const code = page.getByLabel('Or paste a deck code');
  const importButton = page.getByRole('button', { name: 'Import pasted code' });

  await code.fill('{"format":"arcclash-deck",');
  await importButton.click();
  await expect(page.getByRole('alert')).toContainText('not valid JSON');

  await code.fill(
    JSON.stringify({
      format: 'arcclash-deck',
      version: 1,
      name: 'Ghosts',
      ruleset: { version: PACK, contentHash: null },
      characterIds: [collection.characters[0]!.id, 'no_such_card'],
      magicIds: [],
    }),
  );
  await importButton.click();
  await expect(page.getByRole('alert')).toContainText('no_such_card');

  await code.fill(
    JSON.stringify({
      format: 'arcclash-deck',
      version: 1,
      name: 'Elsewhere',
      ruleset: { version: 'prototype-2', contentHash: null },
      characterIds: [],
      magicIds: [],
    }),
  );
  await importButton.click();
  await expect(page.getByRole('alert')).toContainText('does not offer for custom decks');
  expect(await storedDecks(page)).toEqual([]);
});

test('the builder works by keyboard alone and fits a phone screen', async ({ page }) => {
  await page.setViewportSize({ width: 390, height: 844 });
  await newEmptyDeck(page);
  const card = collection.characters[0]!;

  // Search, then Tab to the card's Add button and press Enter.
  await page.getByRole('searchbox', { name: 'Search by name' }).fill(card.name);
  let reached = false;
  for (let i = 0; i < 40 && !reached; i++) {
    await page.keyboard.press('Tab');
    reached = await page.evaluate(
      (label) => document.activeElement?.getAttribute('aria-label') === label,
      `Add ${card.name} to the deck`,
    );
  }
  expect(reached).toBe(true);
  await page.keyboard.press('Enter');
  await expect(page.getByLabel('Characters: 1 of 21')).toBeAttached();

  // Details open from the keyboard, focus moves in, Escape closes and returns focus.
  const details = page.getByRole('button', { name: `Details of ${card.name}` });
  await details.focus();
  await page.keyboard.press('Enter');
  const dialog = page.getByRole('dialog', { name: card.name });
  await expect(dialog).toBeVisible();
  await expect(dialog.getByRole('button', { name: 'Close' })).toBeFocused();
  await page.keyboard.press('Escape');
  await expect(dialog).toHaveCount(0);
  await expect(details).toBeFocused();

  // Phone layout: tabs between collection, deck and analysis, and no sideways scrolling.
  await page.getByRole('radio', { name: /^Deck 1\/29/ }).check();
  await expect(page.getByRole('heading', { name: 'Deck', exact: true })).toBeVisible();
  await page.getByRole('radio', { name: 'Analysis' }).check();
  await expect(page.getByRole('heading', { name: 'Analysis', exact: true })).toBeVisible();
  const overflow = await page.evaluate(
    () => document.documentElement.scrollWidth - window.innerWidth,
  );
  expect(overflow).toBeLessThanOrEqual(0);
});

test('a collection of 180 characters renders and filters quickly on a phone', async ({ page }) => {
  await page.setViewportSize({ width: 390, height: 844 });
  // Three copies of the real collection under new ids, served to this page only.
  await page.route(`**/api/decks/collection/${PACK}`, async (route) => {
    const response = await route.fetch();
    const body = (await response.json()) as Collection;
    body.characters = [0, 1, 2].flatMap((copy) =>
      body.characters.map((c) => ({
        ...c,
        id: `${c.id}_${String(copy)}`,
        name: `${c.name} ${String(copy)}`,
      })),
    );
    await route.fulfill({ response, json: body });
  });
  await newEmptyDeck(page);
  await expect(page.getByText('Showing 180 of 180 characters')).toBeVisible();

  const query = collection.characters[0]!.name.toLowerCase();
  const matching = collection.characters.filter(
    (c) =>
      c.name.toLowerCase().includes(query) ||
      (c.ability?.name.toLowerCase().includes(query) ?? false),
  ).length;
  const started = Date.now();
  await page.getByRole('searchbox', { name: 'Search by name' }).fill(query);
  await expect(
    page.getByText(new RegExp(`^Showing ${String(matching * 3)} of 180 characters`)),
  ).toBeVisible();
  await page.getByRole('searchbox', { name: 'Search by name' }).fill('');
  await page.getByRole('combobox', { name: 'Sort by' }).selectOption('total');
  await expect(page.getByText('Showing 180 of 180 characters')).toBeVisible();
  const elapsed = Date.now() - started;
  test.info().annotations.push({
    type: 'timing',
    description: `180-card search, clear and sort on a phone viewport: ${String(elapsed)} ms`,
  });
  expect(elapsed).toBeLessThan(3000);
});
