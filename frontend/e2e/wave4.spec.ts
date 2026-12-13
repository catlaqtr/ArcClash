import { expect, request, test, type Page } from '@playwright/test';

import { chooseMagic, draftTeam, MATCH_URL, playToTheEnd } from './play';

/*
 * E5 Wave 4 (approved development content) against the real backend: the complete 240-card collection with
 * its universal and faction magic filters, the 36 events with the chances of their random outcomes
 * stated before commitment, a server-drawn random outcome in the Duel Lab log, an approved Wave 3
 * deck copied into Wave 4 (every magic card works the same; the original is unchanged), and the
 * pack's ready deck played in a complete development Quick Duel.
 */

const WAVE_3 = 'dev-e5-wave3';
const WAVE_4 = 'dev-e5-wave4';
const API = 'http://localhost:8081';

interface Collection {
  contentHash: string;
  characters: { id: string }[];
  magic: { id: string; faction?: string | null; category?: string | null }[];
  readyMadeDeck: { characterIds: string[]; magicIds: string[] };
}

interface Pack {
  id: string;
  events: { id: string; name: string; description: string }[];
}

let wave4: Collection;
let pack: Pack;

test.beforeAll(async () => {
  const api = await request.newContext();
  const response = await api.get(`${API}/api/decks/collection/${WAVE_4}`).catch(() => null);
  expect(
    response?.status(),
    'start the backend on :8081 with ARCCLASH_DEVELOPMENT_CONTENT_ENABLED=true (see frontend/README.md)',
  ).toBe(200);
  wave4 = (await response!.json()) as Collection;
  const content = (await (await api.get(`${API}/api/development/content`)).json()) as {
    packs: Pack[];
  };
  pack = content.packs.find((p) => p.id === WAVE_4)!;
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

test('the Wave 4 collection has all 240 cards and filters universal and faction magic', async ({
  page,
}) => {
  expect(wave4.characters).toHaveLength(180);
  expect(wave4.magic).toHaveLength(60);
  expect(wave4.magic.filter((m) => m.faction == null)).toHaveLength(24);

  await page.goto('/collection');
  await page.getByRole('combobox', { name: 'Cards from' }).selectOption(WAVE_4);
  await expect(page.getByText('Showing 180 of 180 characters')).toBeVisible();
  await page.getByRole('radio', { name: 'Magic (60)' }).check();
  await expect(page.getByText('Showing 60 of 60 magic cards')).toBeVisible();
  const factions = page.getByRole('group', { name: 'Faction' });
  await factions.getByRole('button', { name: 'Universal', exact: true }).click();
  await expect(page.getByText('Showing 24 of 60 magic cards')).toBeVisible();
  await expect(page.getByRole('button', { name: 'Details of Battle Hymn' })).toBeVisible();
  await factions.getByRole('button', { name: 'Universal', exact: true }).click();
  await factions.getByRole('button', { name: 'Dragon', exact: true }).click();
  await expect(page.getByText('Showing 3 of 60 magic cards')).toBeVisible();
});

test('every event states its rules and the chance of each random outcome before commitment', async ({
  page,
}) => {
  expect(pack.events).toHaveLength(36);
  const wildSurge = pack.events.find((e) => e.id === 'wild-surge')!;
  expect(wildSurge.description).toContain('(each 1 in 3)');
  expect(pack.events.find((e) => e.id === 'gamblers-moon')!.description).toContain('(each 1 in 2)');

  await page.goto('/practice/duel-lab');
  await page.getByRole('combobox', { name: 'Development pack' }).selectOption(WAVE_4);
  await page.getByRole('combobox', { name: 'Battlefield event' }).selectOption('wild-surge');
  await expect(page.getByText(wildSurge.description)).toBeVisible();
  await page.getByRole('textbox', { name: 'Random seed' }).fill('7');
  await page.getByRole('button', { name: 'Resolve duel' }).click();
  await expect(page.getByTestId('lab-summary')).toContainText(/wins \d+ to \d+/);
  await page.getByRole('button', { name: 'Skip to the result' }).click();
  // The draw is the server's, recorded in the duel log with its outcome number.
  await expect(
    page.getByText(/Wild Surge \(battlefield event\): the server drew [1-3] of 3/).first(),
  ).toBeVisible();
});

test('simultaneous suppression is explained in the duel log and a certain suppression is refused', async ({
  page,
}) => {
  await page.goto('/practice/duel-lab');
  await page.getByRole('combobox', { name: 'Development pack' }).selectOption(WAVE_4);
  const one = page.getByRole('group', { name: 'Player one', exact: true });
  await one.getByRole('checkbox', { checked: true }).first().uncheck();
  await one.getByRole('checkbox', { name: /^Sky Tyrant/ }).check();
  await one
    .getByRole('combobox', { name: 'Fighter', exact: true })
    .selectOption({ label: 'Sky Tyrant' });

  // Null Field and Sky Tyrant suppress each other (specification 7.4, rule 3).
  await page.getByRole('combobox', { name: 'Battlefield event' }).selectOption('null-field');
  await page.getByRole('button', { name: 'Resolve duel' }).click();
  await expect(page.getByTestId('lab-summary')).toContainText(/wins \d+ to \d+/);
  await page.getByRole('button', { name: 'Skip to the result' }).click();
  await expect(
    page
      .getByText(
        /Null Field \(battlefield event\) is suppressed by .+: it has no effect this duel\./,
      )
      .first(),
  ).toBeVisible();
  await expect(
    page
      .getByText(/Sky Tyrant.* is suppressed by Null Field: it has no effect this duel\./)
      .first(),
  ).toBeVisible();

  // Silent Sanctum certainly suppresses any magic: the server refuses it and says nothing was used.
  await page.getByRole('combobox', { name: 'Battlefield event' }).selectOption('silent-sanctum');
  await one
    .getByRole('combobox', { name: 'Magic', exact: true })
    .selectOption({ label: 'Flame Blade' });
  await page.getByRole('button', { name: 'Resolve duel' }).click();
  await expect(
    page.getByText(
      'The active battlefield event would suppress this magic card with your chosen fighter and stance. Nothing was used.',
    ),
  ).toBeVisible();
});

test('a Wave 3 deck copied into Wave 4 keeps every card, says its magic works the same and leaves the original', async ({
  page,
}) => {
  await page.goto('/decks');
  await page.getByRole('combobox', { name: 'Cards from' }).selectOption(WAVE_3);
  await page.getByRole('button', { name: 'Copy the ready-made deck' }).click();
  await page.waitForURL(/\/decks\/.+/);
  await expect(page.getByText('Ready to play', { exact: true })).toBeVisible();
  const [original] = await storedDecks(page);

  await page.goto('/decks');
  await page.getByRole('button', { name: `Copy ${original!.name} to another ruleset` }).click();
  const group = page.getByRole('group', { name: `Copy ${original!.name} to another ruleset` });
  await group.getByRole('combobox', { name: 'Target ruleset' }).selectOption(WAVE_4);
  await expect(group.getByRole('note', { name: 'Changed magic' })).toHaveText(
    'Every magic card of this deck works the same in E5 Wave 4.',
  );
  await group.getByRole('button', { name: 'Copy as a new deck' }).click();
  await expect(
    page.getByText(/was created for E5 Wave 4\. The original deck is unchanged\.$/),
  ).toBeVisible();

  const decks = await storedDecks(page);
  const copy = decks.find((d) => d.id !== original!.id)!;
  expect(copy.rulesetVersion).toBe(WAVE_4);
  expect(copy.characterIds).toEqual(original!.characterIds);
  expect(copy.magicIds).toEqual(original!.magicIds);
  expect(decks.find((d) => d.id === original!.id)).toEqual(original);
});

test('the Wave 4 ready deck is analysed and played in a complete Quick Duel with events', async ({
  page,
}) => {
  test.setTimeout(300_000);
  const errors: string[] = [];
  page.on('pageerror', (error) => errors.push(error.message));

  await page.goto('/decks');
  await page.getByRole('combobox', { name: 'Cards from' }).selectOption(WAVE_4);
  await page.getByRole('button', { name: 'Copy the ready-made deck' }).click();
  await page.waitForURL(/\/decks\/.+/);
  await expect(page.getByText('Ready to play', { exact: true })).toBeVisible();
  await expect(page.getByText('Holy Crusade').first()).toBeVisible();
  const [saved] = await storedDecks(page);
  expect(saved!.magicIds).toEqual(wave4.readyMadeDeck.magicIds);

  await page.goto('/');
  const development = page.getByRole('region', { name: 'Development content' });
  await development.getByRole('combobox', { name: 'Development pack' }).selectOption(WAVE_4);
  await development.getByRole('combobox', { name: 'Your deck' }).selectOption(saved!.id);
  await development.getByRole('button', { name: 'New development match' }).click();
  await page.waitForURL(MATCH_URL);

  await draftTeam(page);
  await chooseMagic(page);
  const labels = await playToTheEnd(page, { magic: true });
  expect(labels.at(-1)).toBe('See the match result');
  expect(errors).toEqual([]);
});
