import { readFile } from 'node:fs/promises';

import { expect, request, test, type Page } from '@playwright/test';

import { chooseMagic, draftTeam, MATCH_URL, playToTheEnd } from './play';

/*
 * E5 Wave 2 (approved development content) in the E6 deck builder, against the real backend: the 120-card
 * collection of eight factions, a Wave 1 deck copied into Wave 2 without changing the original, a
 * Wave 2 partnership deck imported, analysed and played in a complete development Quick Duel against
 * the CPU's ready-made Wave 2 deck.
 */

const WAVE_1 = 'dev-e5-wave1';
const WAVE_2 = 'dev-e5-wave2';
const API = 'http://localhost:8081';
const NEW_FACTIONS = ['Samurai', 'Demon', 'Undead', 'Beast'];

interface Collection {
  contentHash: string;
  factions: string[];
  characters: { id: string; name: string; faction: string }[];
  magic: { id: string; name: string }[];
  readyMadeDeck: { characterIds: string[]; magicIds: string[] };
}

let wave2: Collection;

test.beforeAll(async () => {
  const api = await request.newContext();
  const response = await api.get(`${API}/api/decks/collection/${WAVE_2}`).catch(() => null);
  expect(
    response?.status(),
    'start the backend on :8081 with ARCCLASH_DEVELOPMENT_CONTENT_ENABLED=true (see frontend/README.md)',
  ).toBe(200);
  wave2 = (await response!.json()) as Collection;
  await api.dispose();
});

async function storedDecks(page: Page) {
  return page.evaluate(() => {
    const raw = localStorage.getItem('arcclash.v1.decks');
    return raw === null
      ? []
      : (
          JSON.parse(raw) as {
            decks: {
              id: string;
              name: string;
              rulesetVersion: string;
              characterIds: string[];
              magicIds: string[];
            }[];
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
      rulesetVersion?: string;
      roster: { character: { id: string } }[];
      opponent: { revealedFighters: { id: string }[] };
    };
  }, matchId);
}

test('the Wave 2 collection lists 120 characters of eight factions and filters by the new ones', async ({
  page,
}) => {
  expect(wave2.characters).toHaveLength(120);
  expect([...wave2.factions].sort()).toEqual(
    ['Beast', 'Demon', 'Knight', 'Mage', 'Ninja', 'Pirate', 'Samurai', 'Undead'].sort(),
  );
  await page.goto('/collection');
  await page.getByRole('combobox', { name: 'Cards from' }).selectOption(WAVE_2);
  await expect(page.getByText('Showing 120 of 120 characters')).toBeVisible();
  const factions = page.getByRole('group', { name: 'Faction' });
  for (const faction of NEW_FACTIONS) {
    const chip = factions.getByRole('button', { name: faction, exact: true });
    await chip.click();
    await expect(page.getByText('Showing 15 of 120 characters')).toBeVisible();
    await chip.click();
  }
  await page.getByRole('combobox', { name: 'Ability category' }).selectOption('anti-counter');
  await expect(page.getByText(/^Showing \d+ of 120 characters/)).toBeVisible();
  await expect(page.getByRole('button', { name: 'Details of Kensei' })).toBeVisible();
});

test('a Wave 1 deck is copied into Wave 2 as a new deck and the original stays as it was', async ({
  page,
}) => {
  await page.goto('/decks');
  await page.getByRole('combobox', { name: 'Cards from' }).selectOption(WAVE_1);
  await page.getByRole('button', { name: 'Copy the ready-made deck' }).click();
  await page.waitForURL(/\/decks\/.+/);
  await expect(page.getByText('Ready to play', { exact: true })).toBeVisible();
  const [original] = await storedDecks(page);
  expect(original!.rulesetVersion).toBe(WAVE_1);

  await page.goto('/decks');
  await page.getByRole('button', { name: `Copy ${original!.name} to another ruleset` }).click();
  const group = page.getByRole('group', { name: `Copy ${original!.name} to another ruleset` });
  await group.getByRole('combobox', { name: 'Target ruleset' }).selectOption(WAVE_2);
  await group.getByRole('button', { name: 'Copy as a new deck' }).click();
  await expect(
    page.getByText(/was created for E5 Wave 2\. The original deck is unchanged\./),
  ).toBeVisible();

  const decks = await storedDecks(page);
  expect(decks).toHaveLength(2);
  const copy = decks.find((d) => d.id !== original!.id)!;
  expect(copy.rulesetVersion).toBe(WAVE_2);
  expect(copy.characterIds).toEqual(original!.characterIds);
  expect(copy.magicIds).toEqual(original!.magicIds);
  expect(decks.find((d) => d.id === original!.id)).toEqual(original);

  await page.goto(`/decks/${copy.id}`);
  await expect(page.getByText('Ready to play', { exact: true })).toBeVisible();
});

test('a Wave 2 partnership deck is imported, analysed and played in a complete Quick Duel', async ({
  page,
}) => {
  test.setTimeout(300_000);
  const errors: string[] = [];
  page.on('pageerror', (error) => errors.push(error.message));
  const notes = JSON.parse(
    await readFile('../docs/expansion/content/wave-2/design-notes.json', 'utf8'),
  ) as { decks: Record<string, { characterIds: string[]; magicIds: string[] }> };
  const concept = notes.decks['Unholy Covenant']!;

  await page.goto('/decks');
  await page.getByRole('button', { name: 'Import a deck' }).click();
  await page.getByLabel('Or paste a deck code').fill(
    JSON.stringify({
      format: 'arcclash-deck',
      version: 1,
      name: 'Unholy Covenant',
      ruleset: { version: WAVE_2, contentHash: wave2.contentHash },
      characterIds: concept.characterIds,
      magicIds: concept.magicIds,
    }),
  );
  await page.getByRole('button', { name: 'Import pasted code' }).click();
  await expect(page.getByText('“Unholy Covenant” was imported.')).toBeVisible();
  const [saved] = await storedDecks(page);

  // The analysis shows the new partnership, both directed pairs and a chain.
  await page.goto(`/decks/${saved!.id}`);
  await expect(page.getByText('Ready to play', { exact: true })).toBeVisible();
  await expect(page.getByText('Unholy Covenant (Demon)').first()).toBeVisible();
  await expect(page.getByText('Raised by Fire').first()).toBeVisible();
  await expect(page.getByText('Grave Offering').first()).toBeVisible();
  await expect(page.getByText('Cycle of Damnation').first()).toBeVisible();

  await page.goto('/');
  const development = page.getByRole('region', { name: 'Development content' });
  await development.getByRole('combobox', { name: 'Development pack' }).selectOption(WAVE_2);
  await development.getByRole('combobox', { name: 'Your deck' }).selectOption(saved!.id);
  await expect(development.getByText(/Unholy Covenant is ready/)).toBeVisible();
  await development.getByRole('button', { name: 'New development match' }).click();
  await page.waitForURL(MATCH_URL);
  const matchId = new URL(page.url()).pathname.split('/').pop()!;

  await draftTeam(page);
  const drafted = await matchView(page, matchId);
  const own = new Set(saved!.characterIds);
  expect(drafted.roster.every((r) => own.has(r.character.id))).toBe(true);
  await chooseMagic(page);
  const labels = await playToTheEnd(page, { magic: true });
  expect(labels.at(-1)).toBe('See the match result');

  const done = await matchView(page, matchId);
  expect(done.status).toBe('MATCH_COMPLETE');
  expect(done.development).toBe(true);
  // The CPU plays the pack's ready-made deck of the four new factions until E7.
  const cpuDeck = new Set(wave2.readyMadeDeck.characterIds);
  expect(done.opponent.revealedFighters.length).toBeGreaterThan(0);
  expect(done.opponent.revealedFighters.every((f) => cpuDeck.has(f.id))).toBe(true);
  expect(errors).toEqual([]);
});
