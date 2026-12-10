import { expect, request, test, type Page } from '@playwright/test';

import {
  chooseEvent,
  chooseMagic,
  draftPick,
  draftTeam,
  finishReveal,
  lockIn,
  MATCH_URL,
  playToTheEnd,
} from './play';

/*
 * E4 against the real backend with local development content switched on
 * (ARCCLASH_DEVELOPMENT_CONTENT_ENABLED=true): a complete contract-v3 development match through
 * the real screens, and the stateless Duel Lab. The server decides every result.
 */

const h1 = (page: Page) => page.getByRole('heading', { level: 1 });

test.beforeAll(async () => {
  const api = await request.newContext();
  const status = await api
    .get('http://localhost:8081/api/development/content')
    .then((response) => response.status())
    .catch(() => 0);
  await api.dispose();
  expect(
    status,
    'start the backend on :8081 with ARCCLASH_DEVELOPMENT_CONTENT_ENABLED=true (see frontend/README.md)',
  ).toBe(200);
});

interface V3Verdict {
  readonly contract: string;
  readonly development: boolean;
  readonly status: string;
  readonly duels: number;
  readonly contracts: readonly (string | undefined)[];
  readonly keys: readonly string[];
  readonly opponentKeys: readonly string[];
}

function verdict(page: Page, matchId: string): Promise<V3Verdict> {
  return page.evaluate(async (id) => {
    const raw = localStorage.getItem(`arcclash.v1.token.${id}`);
    const token = raw === null ? '' : (JSON.parse(raw) as { token: string }).token;
    const response = await fetch(`/api/matches/${id}`, {
      headers: { Authorization: `Bearer ${token}` },
    });
    const view = (await response.json()) as Record<string, unknown> & {
      contract: string;
      development: boolean;
      status: string;
      duels: { contract?: string }[];
      opponent: Record<string, unknown>;
    };
    return {
      contract: view.contract,
      development: view.development,
      status: view.status,
      duels: view.duels.length,
      contracts: view.duels.map((d) => d.contract),
      keys: Object.keys(view),
      opponentKeys: Object.keys(view.opponent),
    };
  }, matchId);
}

test('a complete development match on contract v3', async ({ page }) => {
  test.setTimeout(180_000);
  const errors: string[] = [];
  page.on('pageerror', (error) => errors.push(error.message));

  await page.goto('/');
  const development = page.getByRole('region', { name: 'Development content' });
  await expect(development).toContainText('not final game content');
  await development.getByRole('button', { name: 'New development match' }).click();
  await page.waitForURL(MATCH_URL);
  const matchId = new URL(page.url()).pathname.split('/').pop()!;

  await expect(page.getByTestId('development-badge')).toContainText('Development match');
  await expect(h1(page)).toHaveText(/Pick 1\s*of 5/);
  await draftTeam(page);
  await chooseMagic(page);
  await expect(page.getByRole('region', { name: 'Your synergies' }).first()).toBeVisible();

  const labels = await playToTheEnd(page, { watch: true, magic: true });
  expect(labels.at(-1)).toBe('See the match result');

  const final = await verdict(page, matchId);
  expect(final.contract).toBe('V3');
  expect(final.development).toBe(true);
  expect(final.status).toBe('MATCH_COMPLETE');
  expect(final.contracts.every((c) => c === 'V3')).toBe(true);
  // The opponent section never carries a roster, offers or a pending submission.
  expect([...final.opponentKeys].sort()).toEqual(
    ['fightersRemaining', 'kind', 'ready', 'revealedFighters', 'revealedMagic', 'seat'].sort(),
  );
  await expect(page.getByTestId('development-badge')).toBeVisible();
  expect(errors).toEqual([]);
});

test('the Duel Lab resolves the same duel again with the same seed', async ({ page }) => {
  await page.goto('/practice/duel-lab');
  await expect(h1(page)).toHaveText('Duel Lab');
  await expect(page.getByRole('note')).toContainText('not final game content');

  const seed = page.getByRole('textbox', { name: 'Random seed' });
  await seed.fill('4242');
  await page.getByRole('button', { name: 'Resolve duel' }).click();
  const summary = page.getByTestId('lab-summary');
  await expect(summary).toContainText(/wins \d+ to \d+/);
  const first = await summary.textContent();
  await expect(page.getByRole('table', { name: /Final calculation/ })).toContainText('Duel Power');

  // The reveal controls work on the lab duel too.
  await page.getByRole('button', { name: 'Skip to the result' }).click();
  await expect(page.getByRole('button', { name: 'Play again' })).toBeVisible();

  await page.getByRole('button', { name: 'Resolve duel' }).click();
  await expect(seed).toHaveValue('4242');
  await expect(summary).toHaveText(first ?? '');

  // An invalid setup is refused with the server's reason, and nothing is resolved.
  const fighter = page.getByLabel(/^Fighter/).first();
  await page.getByRole('button', { name: 'Add an earlier duel' }).click();
  await page.getByLabel(/^Player one fighter/).selectOption(await fighter.inputValue());
  await page.getByRole('button', { name: 'Resolve duel' }).click();
  await expect(page.getByText('The character has already fought in this set.')).toBeVisible();
  await expect(summary).toHaveCount(0);
});

test.describe('on a phone', () => {
  test.use({ viewport: { width: 390, height: 844 }, isMobile: true, hasTouch: true });

  const overflow = (page: Page) =>
    page.evaluate(
      () => document.documentElement.scrollWidth - document.documentElement.clientWidth,
    );

  test('a development match and the Duel Lab fit without sideways scrolling', async ({ page }) => {
    test.setTimeout(150_000);
    await page.goto('/');
    await page.getByRole('button', { name: 'New development match' }).click();
    await page.waitForURL(MATCH_URL);
    await draftPick(page, 1);
    await draftPick(page, 2);
    await expect(page.getByRole('region', { name: 'Your synergies' })).toBeVisible();
    expect(await overflow(page)).toBeLessThanOrEqual(0);
    await draftPick(page, 3);
    await draftPick(page, 4);
    await draftPick(page, 5);
    await chooseMagic(page);
    await expect(h1(page)).toHaveText('Battlefield: set 1, duel 1');
    expect(await overflow(page)).toBeLessThanOrEqual(0);
    await lockIn(page, 'Attack', true);
    await expect(h1(page)).toHaveText('Reveal');
    expect(await overflow(page)).toBeLessThanOrEqual(0);
    if ((await finishReveal(page)) === 'Choose the next event') {
      await chooseEvent(page);
    }

    await page.goto('/practice/duel-lab');
    await page.getByRole('button', { name: 'Resolve duel' }).click();
    await expect(page.getByTestId('lab-summary')).toBeVisible();
    expect(await overflow(page)).toBeLessThanOrEqual(0);
  });
});

test.describe('reduced motion and keyboard', () => {
  test.use({ reducedMotion: 'reduce' });

  test('the Duel Lab is usable by keyboard alone and its reveal completes', async ({ page }) => {
    await page.goto('/practice/duel-lab');
    await expect(h1(page)).toHaveText('Duel Lab');
    const seed = page.getByRole('textbox', { name: 'Random seed' });
    await seed.focus();
    await page.keyboard.press('Control+A');
    await page.keyboard.type('99');
    // Tab to the submit button and press Enter; no pointer is used.
    const resolve = page.getByRole('button', { name: 'Resolve duel' });
    for (
      let i = 0;
      i < 80 && !(await resolve.evaluate((el) => el === document.activeElement));
      i++
    ) {
      await page.keyboard.press('Tab');
    }
    await expect(resolve).toBeFocused();
    await page.keyboard.press('Enter');
    await expect(page.getByTestId('lab-summary')).toContainText(/wins \d+ to \d+/);
    // With reduced motion the reveal reaches the end; the stage controls are buttons.
    await expect(page.getByRole('button', { name: 'Play again' })).toBeVisible({ timeout: 30_000 });
    await page.getByRole('button', { name: 'Replay from the start' }).focus();
    await page.keyboard.press('Enter');
    await expect(page.getByRole('toolbar', { name: 'Replay controls' })).toBeVisible();
  });
});
