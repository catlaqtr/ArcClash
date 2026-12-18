import { expect, request, test, type Page } from '@playwright/test';

import { chooseMagic, draftTeam, MATCH_URL, playToTheEnd } from './play';

/*
 * E9 against the real backend (dev-e5-wave4): a whole Draft Arena run through the real screens,
 * drafting 21 characters and 8 magic (with reloads that must show the same stored offers), playing
 * every encounter as a Quick Duel with the one-click hand-off to the next one until 7 wins or 3
 * losses, then copying the drafted deck into the deck builder; and abandoning a run while drafting.
 */

const API = 'http://localhost:8081';
const RUN_URL = /\/arena\/[0-9a-f-]{36}$/;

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

async function offerNames(page: Page): Promise<string[]> {
  const offer = page.getByRole('list', { name: 'Offered cards' });
  return offer
    .getByRole('button')
    .evaluateAll((buttons) => buttons.map((b) => b.getAttribute('aria-label') ?? ''));
}

async function startRun(page: Page): Promise<void> {
  await page.goto('/');
  await page.getByRole('link', { name: 'Draft Arena' }).click();
  await expect(h1(page)).toHaveText('Draft Arena');
  await expect(page.getByText('Seven wins or three losses')).toBeVisible();
  await page.getByRole('button', { name: 'Start a new run' }).click();
  await page.waitForURL(RUN_URL);
}

/** One pick: the first offered card; with `reload`, the page is reloaded first and must show the same offer. */
async function pick(
  page: Page,
  kind: 'Character' | 'Magic',
  n: number,
  total: number,
  reload = false,
) {
  await expect(h1(page)).toHaveText(`${kind} pick ${String(n)} of ${String(total)}`);
  if (reload) {
    const before = await offerNames(page);
    await page.reload();
    await expect(h1(page)).toHaveText(`${kind} pick ${String(n)} of ${String(total)}`);
    expect(await offerNames(page)).toEqual(before);
  }
  const offer = page.getByRole('list', { name: 'Offered cards' });
  await expect(offer.getByRole('button')).toHaveCount(3);
  await offer.getByRole('button').first().click();
  await page.getByRole('button', { name: /^Take / }).click();
}

async function draftDeck(page: Page): Promise<void> {
  for (let n = 1; n <= 21; n++) {
    await pick(page, 'Character', n, 21, n === 4 || n === 21);
  }
  for (let n = 1; n <= 8; n++) {
    await pick(page, 'Magic', n, 8, n === 3);
  }
  await expect(h1(page)).toHaveText('Record 0–0');
  await expect(page.getByText('21/21 characters · 8/8 magic').first()).toBeVisible();
}

test('a whole Draft Arena run: draft, every encounter, the result and the deck copy', async ({
  page,
}) => {
  test.setTimeout(1_500_000);
  const errors: string[] = [];
  page.on('pageerror', (e) => errors.push(e.message));
  await startRun(page);
  const runPath = new URL(page.url()).pathname;
  await draftDeck(page);

  await expect(page.getByText(/Encounter 1 of at most 9/)).toContainText('Easy');
  await page.getByRole('button', { name: 'Start encounter 1' }).click();
  let encounter = 1;
  for (;;) {
    await page.waitForURL(MATCH_URL);
    await expect(page.getByTestId('arena-encounter')).toContainText(
      `encounter ${String(encounter)}`,
    );
    // The drawn opponent stays hidden until the encounter ends.
    await expect(page.getByTestId('cpu-opponent')).toContainText('revealed after the match');
    await draftTeam(page);
    if (encounter === 1) {
      // Leaving mid-encounter and coming back through the run resumes the same match.
      const matchPath = new URL(page.url()).pathname;
      await page.goto(runPath);
      await page.getByRole('button', { name: 'Continue the encounter' }).click();
      await page.waitForURL(MATCH_URL);
      expect(new URL(page.url()).pathname).toBe(matchPath);
    }
    await chooseMagic(page);
    await playToTheEnd(page);
    await expect(
      page.getByText(`Draft Arena · encounter ${String(encounter)} complete`),
    ).toBeVisible();
    await expect(page.getByTestId('cpu-opponent')).not.toContainText('revealed after the match');
    await expect(page.getByRole('button', { name: /New Quick Duel/ })).toHaveCount(0);
    const next = page.getByRole('button', { name: /^Next encounter \(/ });
    const result = page.getByRole('link', { name: 'Arena result' });
    await expect(next.or(result)).toBeVisible();
    if (await result.isVisible()) {
      break;
    }
    expect(encounter).toBeLessThan(9);
    await next.click();
    encounter++;
  }

  await page.getByRole('link', { name: 'Arena result' }).click();
  await expect(h1(page)).toHaveText(/^Final record (7–[0-2]|[0-6]–3)$/);
  await expect(page.getByText(/^(Seven wins|Three losses)/)).toBeVisible();
  await expect(
    page
      .getByRole('region', { name: 'Your drafted deck' })
      .getByText('21/21 characters · 8/8 magic'),
  ).toBeVisible();
  const encounters = page.getByRole('region', { name: 'Encounters' }).getByRole('listitem');
  await expect(encounters).toHaveCount(encounter);
  await expect(encounters.filter({ hasText: /(Won|Lost) \d–\d/ })).toHaveCount(encounter);

  // Reloading the finished run shows the same result; no further encounter is offered.
  await page.reload();
  await expect(h1(page)).toHaveText(/^Final record/);
  await expect(page.getByRole('button', { name: /Start encounter/ })).toHaveCount(0);

  await page.getByRole('button', { name: 'Copy the deck to the deck builder' }).click();
  await expect(page).toHaveURL(/\/decks\/.+/);
  await expect(page.getByRole('textbox', { name: 'Deck name' })).toHaveValue(/^Arena deck \d–\d/);
  await expect(page.getByText('Ready to play').first()).toBeVisible();
  await page.getByRole('textbox', { name: 'Deck name' }).fill('My arena deck');
  await page.goto('/decks');
  await expect(page.getByText('My arena deck')).toBeVisible();
  // The run itself is unchanged by the copy and its renaming.
  await page.goto(runPath);
  await expect(h1(page)).toHaveText(/^Final record/);

  await page.goto('/history');
  await expect(page.getByText('Arena encounter 1')).toBeVisible();
  expect(errors).toEqual([]);
});

test('a run abandoned while drafting keeps its history and offers no deck', async ({ page }) => {
  test.setTimeout(120_000);
  await startRun(page);
  await pick(page, 'Character', 1, 21);
  await pick(page, 'Character', 2, 21);
  await expect(h1(page)).toHaveText('Character pick 3 of 21');

  await page.getByRole('button', { name: 'Abandon run…' }).click();
  const dialog = page.getByRole('alertdialog');
  await expect(dialog).toBeFocused();
  await dialog.getByRole('button', { name: 'Keep playing' }).click();
  await expect(h1(page)).toHaveText('Character pick 3 of 21');

  await page.getByRole('button', { name: 'Abandon run…' }).click();
  await page.getByRole('button', { name: 'Yes, abandon the run' }).click();
  await expect(h1(page)).toHaveText('Final record 0–0');
  await expect(page.getByText('You abandoned the run at 0–0.')).toBeVisible();
  await expect(page.getByText(/no complete deck to copy/)).toBeVisible();
  await expect(page.getByRole('button', { name: 'Copy the deck to the deck builder' })).toHaveCount(
    0,
  );
  await expect(page.getByText('2/21 characters · 0/8 magic')).toBeVisible();
  await page.reload();
  await expect(h1(page)).toHaveText('Final record 0–0');
});
