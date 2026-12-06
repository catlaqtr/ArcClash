import { expect, test, type Page } from '@playwright/test';

/*
 * The F2 visual checkpoint at /preview in real Chromium. It needs no backend: every scene renders
 * demonstration data, so these tests also prove the preview makes no API call and stores nothing
 * but the presentation setting.
 */

const SCENES = [
  { path: '/preview', heading: 'ArcClash' },
  { path: '/preview/cards', heading: 'Factions, fighters and magic' },
  { path: '/preview/draft', heading: /Pick 3/ },
  { path: '/preview/battlefield', heading: 'Battlefield: set 1, duel 3' },
  { path: '/preview/duel', heading: 'Spell Shield, synergies and a swap' },
] as const;

/** Records console problems and any request to the backend API. */
function watch(page: Page) {
  const problems: string[] = [];
  const apiCalls: string[] = [];
  page.on('console', (message) => {
    if (message.type() === 'error' || message.type() === 'warning') {
      problems.push(message.text());
    }
  });
  page.on('pageerror', (error) => problems.push(String(error)));
  page.on('request', (req) => {
    if (new URL(req.url()).pathname.startsWith('/api/')) {
      apiCalls.push(req.url());
    }
  });
  return { problems, apiCalls };
}

test('every scene renders demonstration data without errors, API calls or stored secrets', async ({
  page,
}) => {
  const { problems, apiCalls } = watch(page);
  for (const scene of SCENES) {
    await page.goto(scene.path);
    await expect(page.getByRole('heading', { level: 1, name: scene.heading })).toBeAttached();
    await expect(page.getByText('Demonstration data')).toBeVisible();
  }
  expect(problems).toEqual([]);
  expect(apiCalls).toEqual([]);
  const keys = await page.evaluate(() => Object.keys(window.localStorage));
  expect(keys.every((key) => key === 'arcclash.v1.settings')).toBe(true);
});

test('the scenes are reachable by keyboard, starting with a skip link', async ({ page }) => {
  await page.goto('/preview');
  await expect(page.getByRole('heading', { level: 1, name: 'ArcClash' })).toBeVisible();
  await page.keyboard.press('Tab');
  const skip = page.getByRole('link', { name: 'Skip to content' });
  await expect(skip).toBeFocused();
  await page.keyboard.press('Enter');
  await expect(page.locator('#preview-main')).toBeFocused();

  const nav = page.getByRole('navigation', { name: 'Preview scenes' });
  await nav.getByRole('link', { name: 'Draft' }).focus();
  await page.keyboard.press('Enter');
  await expect(page).toHaveURL(/\/preview\/draft$/);
  await expect(nav.getByRole('link', { name: 'Draft' })).toHaveAttribute('aria-current', 'page');
});

test('draft: choose an offered card with the keyboard and confirm it', async ({ page }) => {
  await page.goto('/preview/draft');
  const confirm = page.getByRole('button', { name: 'Confirm pick' });
  await expect(confirm).toBeDisabled();

  const card = page.getByRole('button', { name: /Mist Runner/ });
  await card.focus();
  await page.keyboard.press('Enter');
  await expect(card).toHaveAttribute('aria-pressed', 'true');
  await expect(confirm).toBeEnabled();

  await confirm.click();
  await expect(page.getByText('Pick confirmed')).toBeVisible();
  await expect(page.getByText('Mist Runner joins your team.')).toBeVisible();
});

test('battlefield: the event announcement can be dismissed at once and replayed', async ({
  page,
}) => {
  await page.goto('/preview/battlefield');
  const dismiss = page.getByRole('button', { name: 'Dismiss the event announcement' });
  await expect(dismiss).toBeVisible();

  // Escape closes it well before the provisional 3.2 s default.
  await page.keyboard.press('Escape');
  await expect(dismiss).toHaveCount(0, { timeout: 1_500 });

  // The active event and its effect stay on the board while the announcement is closed.
  const board = page.getByRole('region', { name: 'Battlefield' });
  await expect(board.getByText('Wind Festival')).toBeVisible();
  await expect(board.getByText('Ninja fighters gain +1 SPD.')).toBeVisible();

  // Replay it, then close it with the button.
  await page.getByRole('button', { name: 'Announce the event again' }).click();
  await expect(dismiss).toBeVisible();
  await dismiss.click();
  await expect(dismiss).toHaveCount(0, { timeout: 1_500 });
});

test('battlefield: stance by arrow keys, lock in, then the opponent locks in', async ({ page }) => {
  await page.goto('/preview/battlefield');
  await page.getByRole('button', { name: 'Dismiss the event announcement' }).click();
  const speed = page.getByRole('radio', { name: /^Speed/ });
  await expect(speed).toHaveAttribute('aria-checked', 'true');
  await speed.focus();
  await page.keyboard.press('ArrowRight');
  await expect(page.getByRole('radio', { name: /^Attack/ })).toHaveAttribute(
    'aria-checked',
    'true',
  );

  // Fought cards cannot be chosen; the magic already used this set cannot be committed.
  await expect(page.getByRole('button', { name: /Moon Veil/ })).toHaveCount(0);
  await expect(page.getByRole('article', { name: /Moon Veil/ })).toContainText('Already fought');
  await expect(page.getByText('Mist Runner · Attack · no magic')).toBeVisible();

  await page.getByRole('button', { name: 'Lock in' }).click();
  await expect(page.getByRole('radio', { name: /^Defense/ })).toBeDisabled();
  await expect(page.getByRole('link', { name: 'Reveal' })).toBeVisible({ timeout: 5_000 });
  await expect(page.getByText('Locked in', { exact: true }).first()).toBeVisible();
});

test('duel: the replay ends on the stored result and can step back', async ({ page }) => {
  await page.goto('/preview/duel');
  const stage = page.getByRole('region', { name: 'Duel 1 resolution' });
  await page.getByRole('button', { name: 'Skip to the result' }).click();
  await expect(stage.getByText('Victory')).toBeVisible();
  await expect(stage.getByText('Moon Veil (You) wins the duel, 40 to 25.').first()).toBeVisible();

  const steps = page.getByRole('list', { name: 'Resolution steps' }).getByRole('button');
  await expect(steps).toHaveCount(15);
  await steps.filter({ hasText: 'Spell Shield blocks Mirror Curse' }).click();
  await expect(stage.getByText('Blocked', { exact: true })).toBeVisible();

  // The same stored duel from the other seat, and the prototype-1 fixture.
  await page.getByRole('radio', { name: 'Player one' }).check();
  await page.getByRole('button', { name: 'Skip to the result' }).click();
  await expect(stage.getByText('Defeat')).toBeVisible();
  await page.getByRole('radio', { name: 'prototype-1' }).check();
  await page.getByRole('button', { name: 'Skip to the result' }).click();
  await expect(
    page.getByRole('heading', { level: 1, name: 'Event, magic and counter' }),
  ).toBeVisible();
  await expect(stage.getByText('Victory')).toBeVisible();
});

test('reduced motion: the setting applies to the page and the replay still completes', async ({
  page,
}) => {
  await page.goto('/preview/duel');
  await page.getByRole('radio', { name: 'Reduced' }).check();
  await expect(page.locator('html')).toHaveAttribute('data-motion', 'reduced');
  await page.getByRole('button', { name: 'Instant' }).click();
  await expect(
    page.getByRole('region', { name: 'Duel 1 resolution' }).getByText('Victory'),
  ).toBeVisible();

  await page.reload();
  await expect(page.getByRole('radio', { name: 'Reduced' })).toBeChecked();
});

test('the system reduced-motion preference stops decorative animation', async ({ page }) => {
  await page.emulateMedia({ reducedMotion: 'reduce' });
  await page.goto('/preview/draft');
  const duration = await page
    .locator('[aria-label="Pick 3 of 5"] li')
    .nth(2)
    .evaluate((el) => getComputedStyle(el).animationDuration);
  expect(duration).toBe('0.001s');

  // "Full" overrides the system preference.
  await page.getByRole('radio', { name: 'Full' }).check();
  const full = await page
    .locator('[aria-label="Pick 3 of 5"] li')
    .nth(2)
    .evaluate((el) => getComputedStyle(el).animationDuration);
  expect(full).not.toBe('0.001s');
});

test.describe('phone width', () => {
  test.use({ viewport: { width: 390, height: 844 }, isMobile: true, hasTouch: true });

  test('no scene scrolls sideways', async ({ page }) => {
    for (const scene of SCENES) {
      await page.goto(scene.path);
      await page.waitForTimeout(300);
      const overflow = await page.evaluate(
        () => document.documentElement.scrollWidth - document.documentElement.clientWidth,
      );
      expect(overflow, scene.path).toBeLessThanOrEqual(0);
    }
  });

  test('the event announcement appears on screen, not further down the board', async ({ page }) => {
    await page.goto('/preview/battlefield');
    const banner = page.locator('[aria-hidden="true"]', { hasText: 'Ninja fighters gain +1 SPD.' });
    await expect(banner.first()).toBeInViewport();
    await page.getByRole('button', { name: 'Dismiss the event announcement' }).tap();
    await expect(banner).toHaveCount(0, { timeout: 1_500 });
  });

  test('draft: indicators move through the offer and a comparison lists all three', async ({
    page,
  }) => {
    await page.goto('/preview/draft');
    const nav = page.getByRole('navigation', { name: 'Offered cards' });
    const previous = nav.getByRole('button', { name: 'Previous offered card' });
    const next = nav.getByRole('button', { name: 'Next offered card' });
    const dot = (n: number) => nav.getByRole('button', { name: new RegExp(`card ${n} of 3$`) });

    await expect(dot(1)).toHaveAttribute('aria-current', 'true');
    await expect(previous).toBeDisabled();
    await next.tap();
    await expect(dot(2)).toHaveAttribute('aria-current', 'true');
    await dot(3).tap();
    await expect(dot(3)).toHaveAttribute('aria-current', 'true');
    await expect(next).toBeDisabled();

    const compare = page.getByRole('table', { name: 'Compare all three' });
    await expect(compare.getByRole('row')).toHaveCount(4);
    await expect(compare.getByRole('row', { name: /Mist Runner/ })).toContainText('6510');

    const confirm = page.getByRole('button', { name: 'Confirm pick' });
    await expect(confirm).toBeDisabled();
    await compare.getByRole('button', { name: 'Sun Lancer' }).tap();
    await expect(compare.getByRole('button', { name: 'Sun Lancer' })).toHaveAttribute(
      'aria-pressed',
      'true',
    );
    await expect(dot(1)).toHaveAttribute('aria-current', 'true');
    await expect(confirm).toBeEnabled();
  });
});

test('draft: on a wide screen all three cards show without phone navigation', async ({ page }) => {
  await page.goto('/preview/draft');
  await expect(page.getByRole('navigation', { name: 'Offered cards' })).toBeHidden();
  await expect(page.getByRole('table', { name: 'Compare all three' })).toBeHidden();
  for (const name of ['Sun Lancer', 'Mist Runner', 'Star Sage']) {
    await expect(page.getByRole('button', { name: new RegExp(name) }).first()).toBeInViewport();
  }
});
