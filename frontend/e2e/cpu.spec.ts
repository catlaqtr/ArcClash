import { expect, request, test } from '@playwright/test';

import { chooseMagic, draftTeam, MATCH_URL, playToTheEnd } from './play';

/*
 * E7 against the real backend: the CPU opponent options of the complete development collection
 * (five difficulties, six personalities, 24 CPU decks described but never listed card by card),
 * a complete development Quick Duel against every difficulty, and a random personality and deck
 * that stay hidden until the match is over.
 */

const WAVE_4 = 'dev-e5-wave4';
const API = 'http://localhost:8081';

interface CpuPack {
  id: string;
  cpu?: {
    difficulties: { id: string; name: string }[];
    personalities: { id: string; name: string }[];
    decks: { id: string; name: string; primaryFactions: string[] }[];
  };
}

let pack: CpuPack;

test.beforeAll(async () => {
  const api = await request.newContext();
  const response = await api.get(`${API}/api/development/content`).catch(() => null);
  expect(
    response?.status(),
    'start the backend on :8081 with ARCCLASH_DEVELOPMENT_CONTENT_ENABLED=true (see frontend/README.md)',
  ).toBe(200);
  const content = (await response!.json()) as { packs: CpuPack[] };
  pack = content.packs.find((p) => p.id === WAVE_4)!;
  await api.dispose();
});

test('the opponent options describe five difficulties, six personalities and 24 CPU decks', async ({
  page,
}) => {
  expect(pack.cpu?.difficulties.map((d) => d.id)).toEqual([
    'beginner',
    'easy',
    'normal',
    'hard',
    'expert',
  ]);
  expect(pack.cpu?.personalities).toHaveLength(6);
  expect(pack.cpu?.decks).toHaveLength(24);
  expect(JSON.stringify(pack.cpu)).not.toContain('characterIds');

  await page.goto('/');
  const development = page.getByRole('region', { name: 'Development content' });
  await development.getByRole('combobox', { name: 'Development pack' }).selectOption(WAVE_4);
  const opponent = development.getByRole('group', { name: 'CPU opponent' });
  await expect(opponent.getByRole('combobox', { name: 'Difficulty' })).toHaveValue('normal');
  await opponent.getByRole('combobox', { name: 'CPU deck' }).selectOption('cpu-ninja-pirate');
  await expect(opponent.getByText('Arcane Ambush', { exact: true })).toBeVisible();
});

for (const [difficulty, personality, deck] of [
  ['beginner', 'aggressive', 'cpu-beast-pirate'],
  ['easy', 'defensive', 'cpu-knight-mage'],
  ['normal', 'tactical', 'cpu-demon-undead'],
  ['hard', 'combo', 'cpu-dragon-knight'],
  ['expert', 'gambler', 'cpu-celestial-spirit'],
] as const) {
  test(`a complete development match against a ${difficulty} CPU`, async ({ page }) => {
    const errors: string[] = [];
    page.on('pageerror', (e) => errors.push(e.message));
    await page.goto('/');
    const development = page.getByRole('region', { name: 'Development content' });
    await development.getByRole('combobox', { name: 'Development pack' }).selectOption(WAVE_4);
    const opponent = development.getByRole('group', { name: 'CPU opponent' });
    await opponent.getByRole('combobox', { name: 'Difficulty' }).selectOption(difficulty);
    await opponent.getByRole('combobox', { name: 'Personality' }).selectOption(personality);
    await opponent.getByRole('combobox', { name: 'CPU deck' }).selectOption(deck);
    await development.getByRole('button', { name: 'New development match' }).click();
    await page.waitForURL(MATCH_URL);

    const name = pack.cpu!.decks.find((d) => d.id === deck)!.name;
    await expect(page.getByTestId('cpu-opponent')).toContainText(
      `${difficulty.charAt(0).toUpperCase()}${difficulty.slice(1)} · `,
    );
    await expect(page.getByTestId('cpu-opponent')).toContainText(name);
    await draftTeam(page);
    await chooseMagic(page);
    const labels = await playToTheEnd(page, { magic: true });
    expect(labels.at(-1)).toBe('See the match result');
    expect(errors).toEqual([]);
  });
}

test('a random personality and deck are revealed only when the match is over', async ({ page }) => {
  await page.goto('/');
  const development = page.getByRole('region', { name: 'Development content' });
  await development.getByRole('combobox', { name: 'Development pack' }).selectOption(WAVE_4);
  const opponent = development.getByRole('group', { name: 'CPU opponent' });
  await opponent.getByRole('combobox', { name: 'Difficulty' }).selectOption('easy');
  await expect(opponent.getByRole('combobox', { name: 'Personality' })).toHaveValue('random');
  await expect(opponent.getByRole('combobox', { name: 'CPU deck' })).toHaveValue('random');
  await development.getByRole('button', { name: 'New development match' }).click();
  await page.waitForURL(MATCH_URL);

  const badge = page.getByTestId('cpu-opponent');
  await expect(badge).toContainText('random personality (revealed after the match)');
  await expect(badge).toContainText('random deck (revealed after the match)');
  await draftTeam(page);
  await chooseMagic(page);
  const labels = await playToTheEnd(page);
  expect(labels.at(-1)).toBe('See the match result');
  await expect(badge).toContainText('personality (random)');
  await expect(badge).not.toContainText('revealed after the match');
});
