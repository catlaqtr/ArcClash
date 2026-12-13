import { expect, request, test, type Page } from '@playwright/test';

import {
  chooseEvent,
  chooseMagic,
  draftPick,
  finishReveal,
  lockIn,
  MATCH_URL,
  playChampionship,
} from './play';

/*
 * E8 against the real backend: complete best-of-three Championships through the real screens, a
 * Standard one and a development one against a configured CPU, with the set result between sets,
 * reloads while drafting, between sets and after the end, and the final Championship result.
 */

const WAVE_4 = 'dev-e5-wave4';
const API = 'http://localhost:8081';

test.beforeAll(async () => {
  const api = await request.newContext();
  const response = await api.get(`${API}/api/development/content`).catch(() => null);
  expect(
    response?.status(),
    'start the backend on :8081 with ARCCLASH_DEVELOPMENT_CONTENT_ENABLED=true (see frontend/README.md)',
  ).toBe(200);
  await api.dispose();
});

const h1 = (page: Page) => page.getByRole('heading', { level: 1 });

/** The final result: the winner, one card per set and one duel list per set. */
async function expectChampionshipResult(page: Page, sets: number): Promise<void> {
  await expect(h1(page)).toHaveText(/^(Victory|Defeat)$/);
  await expect(page.getByText('Championship · complete')).toBeVisible();
  await expect(page.getByText(/won the Championship 2–[01] in sets/)).toBeVisible();
  await expect(page.getByRole('region', { name: 'Sets' }).getByRole('listitem')).toHaveCount(sets);
  for (let set = 1; set <= sets; set++) {
    await expect(page.getByRole('region', { name: `Set ${String(set)} duels` })).toBeVisible();
  }
  await expect(page.getByRole('button', { name: 'New Championship' })).toBeEnabled();
}

test('a complete Standard Championship, best of three', async ({ page }) => {
  test.setTimeout(240_000);
  const errors: string[] = [];
  page.on('pageerror', (e) => errors.push(e.message));
  await page.goto('/');
  await page.getByRole('radio', { name: 'Championship' }).check();
  await expect(page.getByTestId('mode-explanation')).toContainText('Best of three sets');
  await page.getByRole('button', { name: 'New Championship' }).click();
  await page.waitForURL(MATCH_URL);

  const sets = await playChampionship(page, { magic: true }, async (set) => {
    await expect(page.getByText(`Championship · set ${String(set)} complete`)).toBeVisible();
    await expect(
      page.getByRole('img', { name: /^Championship sets: you \d, CPU \d/ }),
    ).toBeVisible();
    await expect(page.getByRole('region', { name: `Set ${String(set)} duels` })).toBeVisible();
  });
  expect(sets).toBeGreaterThanOrEqual(2);
  await expectChampionshipResult(page, sets);

  // Reloading the finished Championship shows the same result; the history counts one match.
  await page.reload();
  await expectChampionshipResult(page, sets);
  await page.goto('/history');
  const row = page.getByRole('listitem').filter({ hasText: 'Championship' }).first();
  await expect(row).toContainText(/Sets [0-2]–[0-2]/);
  expect(errors).toEqual([]);
});

test('a development Championship against a configured CPU survives reloads at every stage', async ({
  page,
}) => {
  test.setTimeout(300_000);
  const errors: string[] = [];
  page.on('pageerror', (e) => errors.push(e.message));
  await page.goto('/');
  await page.getByRole('radio', { name: 'Championship' }).check();
  const development = page.getByRole('region', { name: 'Development content' });
  await development.getByRole('combobox', { name: 'Development pack' }).selectOption(WAVE_4);
  const opponent = development.getByRole('group', { name: 'CPU opponent' });
  await opponent.getByRole('combobox', { name: 'Difficulty' }).selectOption('normal');
  // Random personality and deck: drawn once, kept for every set, revealed only at the end.
  await expect(opponent.getByRole('combobox', { name: 'Personality' })).toHaveValue('random');
  await expect(opponent.getByRole('combobox', { name: 'CPU deck' })).toHaveValue('random');
  await development.getByRole('button', { name: 'New development match' }).click();
  await page.waitForURL(MATCH_URL);

  const badge = page.getByTestId('cpu-opponent');
  await expect(badge).toContainText('random deck (revealed after the match)');
  // A reload while drafting resumes the same pick.
  await draftPick(page, 1);
  await page.reload();
  await expect(h1(page)).toHaveText(/Pick 2\s*of 5/);
  await page.reload();
  await expect(h1(page)).toHaveText(/Pick 2\s*of 5/);

  for (let pick = 2; pick <= 5; pick++) {
    await draftPick(page, pick);
  }
  const sets = await playFromMagic(page);
  expect(sets).toBeGreaterThanOrEqual(2);
  await expectChampionshipResult(page, sets);
  await expect(badge).not.toContainText('revealed after the match');
  await page.reload();
  await expectChampionshipResult(page, sets);
  expect(errors).toEqual([]);
});

/**
 * Set 1 continues from its magic selection; every set result is reloaded once (it shows again,
 * as it has not been continued), and set 2's draft is reloaded after its first pick.
 */
async function playFromMagic(page: Page): Promise<number> {
  await chooseMagic(page);
  let set = 1;
  let outcome = await finishSet(page, set);
  while (outcome === 'set') {
    await expect(h1(page)).toHaveText(/^Set (won|lost)$/);
    await page.reload();
    await expect(h1(page)).toHaveText(/^Set (won|lost)$/);
    await expect(page.getByRole('img', { name: /^Championship sets:/ })).toBeVisible();
    await page.getByRole('button', { name: `Draft set ${String(set + 1)}` }).click();
    set++;
    await draftPick(page, 1);
    await page.reload();
    // The set result was continued, so the reload resumes the draft of the new set.
    await expect(h1(page)).toHaveText(/Pick 2\s*of 5/);
    await expect(page.getByText(`Set ${String(set)} · Draft`)).toBeVisible();
    for (let pick = 2; pick <= 5; pick++) {
      await draftPick(page, pick);
    }
    await chooseMagic(page);
    outcome = await finishSet(page, set);
  }
  return set;
}

/** Plays the duels of a set whose draft and magic are done. */
async function finishSet(page: Page, set: number): Promise<'set' | 'match'> {
  for (let duel = 0; duel < 5; duel++) {
    await expect(h1(page)).toHaveText(new RegExp(`^Battlefield: set ${String(set)}, duel \\d+$`));
    await lockIn(page, (['Attack', 'Speed', 'Defense'] as const)[(duel + set) % 3]!);
    const label = await finishReveal(page);
    if (label === 'See the match result') {
      return 'match';
    }
    if (label === 'See the set result') {
      return 'set';
    }
    if (label === 'Choose the next event') {
      await chooseEvent(page);
    }
  }
  throw new Error(`set ${String(set)} did not end`);
}
