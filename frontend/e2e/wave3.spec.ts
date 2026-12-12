import { readFile } from 'node:fs/promises';

import { expect, request, test, type Page } from '@playwright/test';

import { chooseMagic, draftTeam, MATCH_URL, playToTheEnd } from './play';

/*
 * E5 Wave 3 (provisional development content) in the E6 deck builder, against the real backend: the
 * 180-card collection of all twelve factions, a Wave 2 deck copied into Wave 3 without changing the
 * original, a Wave 3 partnership deck imported, analysed and played in a complete development Quick
 * Duel against the CPU's ready-made Wave 3 deck.
 */

const WAVE_2 = 'dev-e5-wave2';
const WAVE_3 = 'dev-e5-wave3';
const API = 'http://localhost:8081';
const NEW_FACTIONS = ['Celestial', 'Mech', 'Dragon', 'Spirit'];

interface Collection {
  contentHash: string;
  factions: string[];
  characters: { id: string; name: string; faction: string }[];
  magic: { id: string; name: string }[];
  readyMadeDeck: { characterIds: string[]; magicIds: string[] };
}

let wave3: Collection;

test.beforeAll(async () => {
  const api = await request.newContext();
  const response = await api.get(`${API}/api/decks/collection/${WAVE_3}`).catch(() => null);
  expect(
    response?.status(),
    'start the backend on :8081 with ARCCLASH_DEVELOPMENT_CONTENT_ENABLED=true (see frontend/README.md)',
  ).toBe(200);
  wave3 = (await response!.json()) as Collection;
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

test('the Wave 3 collection lists 180 characters of twelve factions and filters by the new ones', async ({
  page,
}) => {
  expect(wave3.characters).toHaveLength(180);
  expect([...wave3.factions].sort()).toEqual(
    [
      'Beast',
      'Celestial',
      'Demon',
      'Dragon',
      'Knight',
      'Mage',
      'Mech',
      'Ninja',
      'Pirate',
      'Samurai',
      'Spirit',
      'Undead',
    ].sort(),
  );
  await page.goto('/collection');
  await page.getByRole('combobox', { name: 'Cards from' }).selectOption(WAVE_3);
  await expect(page.getByText('Showing 180 of 180 characters')).toBeVisible();
  const factions = page.getByRole('group', { name: 'Faction' });
  for (const faction of NEW_FACTIONS) {
    const chip = factions.getByRole('button', { name: faction, exact: true });
    await chip.click();
    await expect(page.getByText('Showing 15 of 180 characters')).toBeVisible();
    await chip.click();
  }
  await page.getByRole('combobox', { name: 'Ability category' }).selectOption('anti-counter');
  await expect(page.getByText(/^Showing \d+ of 180 characters/)).toBeVisible();
  await expect(page.getByRole('button', { name: 'Details of Sanctum Guardian' })).toBeVisible();
  await expect(page.getByRole('button', { name: 'Details of Spirit Medium' })).toBeVisible();
});

test('a Wave 2 deck is copied into Wave 3 as a new deck and the original stays as it was', async ({
  page,
}) => {
  await page.goto('/decks');
  await page.getByRole('combobox', { name: 'Cards from' }).selectOption(WAVE_2);
  await page.getByRole('button', { name: 'Copy the ready-made deck' }).click();
  await page.waitForURL(/\/decks\/.+/);
  await expect(page.getByText('Ready to play', { exact: true })).toBeVisible();
  const [original] = await storedDecks(page);
  expect(original!.rulesetVersion).toBe(WAVE_2);

  await page.goto('/decks');
  await page.getByRole('button', { name: `Copy ${original!.name} to another ruleset` }).click();
  const group = page.getByRole('group', { name: `Copy ${original!.name} to another ruleset` });
  await group.getByRole('combobox', { name: 'Target ruleset' }).selectOption(WAVE_3);
  await group.getByRole('button', { name: 'Copy as a new deck' }).click();
  await expect(
    page.getByText(/was created for E5 Wave 3.*\. The original deck is unchanged\./),
  ).toBeVisible();

  const decks = await storedDecks(page);
  expect(decks).toHaveLength(2);
  const copy = decks.find((d) => d.id !== original!.id)!;
  expect(copy.rulesetVersion).toBe(WAVE_3);
  expect(copy.characterIds).toEqual(original!.characterIds);
  expect(copy.magicIds).toEqual(original!.magicIds);
  expect(decks.find((d) => d.id === original!.id)).toEqual(original);

  await page.goto(`/decks/${copy.id}`);
  await expect(page.getByText('Ready to play', { exact: true })).toBeVisible();
});

test('a Wave 3 partnership deck is imported, analysed and played in a complete Quick Duel', async ({
  page,
}) => {
  test.setTimeout(300_000);
  const errors: string[] = [];
  page.on('pageerror', (error) => errors.push(error.message));
  const notes = JSON.parse(
    await readFile('../docs/expansion/content/wave-3/design-notes.json', 'utf8'),
  ) as { decks: Record<string, { characterIds: string[]; magicIds: string[] }> };
  const concept = notes.decks['Sacred Oath']!;

  await page.goto('/decks');
  await page.getByRole('button', { name: 'Import a deck' }).click();
  await page.getByLabel('Or paste a deck code').fill(
    JSON.stringify({
      format: 'arcclash-deck',
      version: 1,
      name: 'Sacred Oath',
      ruleset: { version: WAVE_3, contentHash: wave3.contentHash },
      characterIds: concept.characterIds,
      magicIds: concept.magicIds,
    }),
  );
  await page.getByRole('button', { name: 'Import pasted code' }).click();
  await expect(page.getByText('“Sacred Oath” was imported.')).toBeVisible();
  const [saved] = await storedDecks(page);

  // The analysis shows the new partnership, both directed pairs and a chain.
  await page.goto(`/decks/${saved!.id}`);
  await expect(page.getByText('Ready to play', { exact: true })).toBeVisible();
  await expect(page.getByText('Sacred Oath (Celestial)').first()).toBeVisible();
  await expect(page.getByText('Holy Vanguard').first()).toBeVisible();
  await expect(page.getByText('Blessed Shield').first()).toBeVisible();
  await expect(page.getByText('Heavenly Chorus').first()).toBeVisible();

  await page.goto('/');
  const development = page.getByRole('region', { name: 'Development content' });
  await development.getByRole('combobox', { name: 'Development pack' }).selectOption(WAVE_3);
  await development.getByRole('combobox', { name: 'Your deck' }).selectOption(saved!.id);
  await expect(development.getByText(/Sacred Oath is ready/)).toBeVisible();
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
  const cpuDeck = new Set(wave3.readyMadeDeck.characterIds);
  expect(done.opponent.revealedFighters.length).toBeGreaterThan(0);
  expect(done.opponent.revealedFighters.every((f) => cpuDeck.has(f.id))).toBe(true);
  expect(errors).toEqual([]);
});
