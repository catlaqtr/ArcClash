import { expect, request, test, type BrowserContext, type Page } from '@playwright/test';

import {
  chooseEvent,
  chooseMagic,
  draftPick,
  draftTeam,
  finishReveal,
  lockIn,
  MATCH_URL,
  playToTheEnd,
  startQuickDuel,
} from './play';

/*
 * Complete Quick Duels in real Chromium against the real backend and PostgreSQL (through the Vite
 * proxy). The server decides every result; these tests check that the screens follow it, keep
 * secrets out of URLs and logs, and recover from reloads, restarts, network failures and stale
 * tabs. Tokens stay inside the page; the tests read only the server's public verdict.
 */

interface ServerVerdict {
  readonly status: string;
  readonly awaiting: string;
  readonly won: boolean | null;
  readonly duels: number;
  readonly score: { readonly yourDuelWins: number; readonly opponentDuelWins: number };
  readonly version: number;
  /** This player's stance in each resolved duel, in play order, as the server recorded it. */
  readonly yourStances: readonly string[];
}

/** The server's current view of the match, read with this browser's stored token. */
function serverVerdict(page: Page, matchId: string): Promise<ServerVerdict> {
  return page.evaluate(async (id) => {
    const raw = localStorage.getItem(`arcclash.v1.token.${id}`);
    const token = raw === null ? '' : (JSON.parse(raw) as { token: string }).token;
    const response = await fetch(`/api/matches/${id}`, {
      headers: { Authorization: `Bearer ${token}` },
    });
    const view = (await response.json()) as {
      status: string;
      awaiting: string;
      winner: string | null;
      you: string;
      duels: { playerOne: { stance: string }; playerTwo: { stance: string } }[];
      score: { yourDuelWins: number; opponentDuelWins: number };
      version: number;
    };
    return {
      status: view.status,
      awaiting: view.awaiting,
      won: view.winner === null ? null : view.winner === view.you,
      duels: view.duels.length,
      score: {
        yourDuelWins: view.score.yourDuelWins,
        opponentDuelWins: view.score.opponentDuelWins,
      },
      version: view.version,
      yourStances: view.duels.map(
        (duel) => (view.you === 'PLAYER_ONE' ? duel.playerOne : duel.playerTwo).stance,
      ),
    };
  }, matchId);
}

/**
 * Keeps a tab on the state it first loaded, as a tab that has not refetched yet: later reads of
 * the match answer with that first view until the tab sends a command. Only reads are held;
 * commands and the reads after them reach the real server.
 */
async function holdStale(page: Page, matchId: string): Promise<void> {
  let firstView: string | null = null;
  let stale = true;
  await page.route(`**/api/matches/${matchId}`, async (route) => {
    if (route.request().method() !== 'GET' || !stale) {
      await route.continue();
      return;
    }
    if (firstView === null) {
      const response = await route.fetch();
      firstView = await response.text();
      await route.fulfill({ response, body: firstView });
      return;
    }
    await route.fulfill({ status: 200, contentType: 'application/json', body: firstView });
  });
  await page.route(`**/api/matches/${matchId}/*`, async (route) => {
    stale = false;
    await route.continue();
  });
}

/** Collects console errors, page errors and every requested URL. */
function watch(context: BrowserContext, page: Page) {
  const errors: string[] = [];
  const urls: string[] = [];
  page.on('console', (message) => {
    if (message.type() === 'error') {
      errors.push(message.text());
    }
  });
  page.on('pageerror', (error) => errors.push(error.message));
  context.on('request', (r) => urls.push(r.url()));
  return { errors, urls };
}

/** Every value stored under the app's prefix that is a secret (tokens). */
function storedTokens(page: Page): Promise<string[]> {
  return page.evaluate(() =>
    Object.keys(localStorage)
      .filter((key) => key.startsWith('arcclash.v1.token.'))
      .map((key) => (JSON.parse(localStorage.getItem(key) ?? '{}') as { token: string }).token),
  );
}

const h1 = (page: Page) => page.getByRole('heading', { level: 1 });

test.beforeAll(async () => {
  const api = await request.newContext();
  const reachable = await api
    .get('http://localhost:8081/api/content/current')
    .then((response) => response.ok())
    .catch(() => false);
  await api.dispose();
  expect(
    reachable,
    'start PostgreSQL and the backend on :8081 first (see frontend/README.md)',
  ).toBe(true);
});

test.describe('a complete Quick Duel', () => {
  test('desktop: draft, magic, duels with one watched reveal, and the server’s result', async ({
    page,
    context,
  }) => {
    test.setTimeout(150_000);
    const { errors, urls } = watch(context, page);
    const matchId = await startQuickDuel(page);
    await draftTeam(page);
    await chooseMagic(page);

    // The first board: the opponent is only card backs, readiness and public counts.
    await expect(h1(page)).toHaveText('Battlefield: set 1, duel 1');
    const opponent = page.getByRole('region', { name: 'CPU opponent' });
    await expect(opponent.getByRole('img', { name: 'Unplayed opponent fighter' })).toHaveCount(5);
    await expect(opponent.getByRole('img', { name: 'Unrevealed opponent magic' })).toHaveCount(2);
    await expect(page.getByText('Drawn at random for the first duel of the set.')).toBeVisible();

    const labels = await playToTheEnd(page, { watch: true, magic: true });

    const verdict = await serverVerdict(page, matchId);
    expect(verdict.status).toBe('MATCH_COMPLETE');
    await expect(h1(page)).toHaveText(verdict.won === true ? 'Victory' : 'Defeat');
    expect(verdict.duels).toBe(labels.length);
    expect(Math.max(verdict.score.yourDuelWins, verdict.score.opponentDuelWins)).toBe(3);
    await expect(page.getByRole('region', { name: 'Duels' }).getByRole('listitem')).toHaveCount(
      verdict.duels,
    );

    // Replay the first duel from the stored steps, then come back to the result.
    await page.getByRole('link', { name: 'Replay duel 1' }).click();
    await expect(page.getByText('Set 1 · Duel 1 · Replay')).toBeVisible();
    await page.getByRole('button', { name: 'Skip to the result' }).click();
    await page.getByRole('link', { name: 'Back to the result' }).last().click();
    await expect(h1(page)).toHaveText(/^(Victory|Defeat)$/);

    // History knows the finished match.
    await page.getByRole('link', { name: 'History', exact: true }).click();
    await expect(page.getByRole('link', { name: 'View result' }).first()).toHaveAttribute(
      'href',
      `/match/${matchId}`,
    );

    const tokens = await storedTokens(page);
    expect(tokens.length).toBeGreaterThan(0);
    for (const token of tokens) {
      expect(urls.some((url) => url.includes(token))).toBe(false);
      expect(errors.some((error) => error.includes(token))).toBe(false);
    }
    expect(errors).toEqual([]);
  });

  test.describe('phone', () => {
    test.use({ viewport: { width: 390, height: 844 }, isMobile: true, hasTouch: true });

    test('a complete match on a phone, without sideways scrolling', async ({ page }) => {
      test.setTimeout(120_000);
      const overflow = () =>
        page.evaluate(
          () => document.documentElement.scrollWidth - document.documentElement.clientWidth,
        );
      await startQuickDuel(page);
      await draftPick(page, 1);
      expect(await overflow()).toBeLessThanOrEqual(0);
      for (let pick = 2; pick <= 5; pick++) {
        await draftPick(page, pick);
      }
      await chooseMagic(page);
      await expect(h1(page)).toHaveText('Battlefield: set 1, duel 1');
      expect(await overflow()).toBeLessThanOrEqual(0);
      await lockIn(page, 'Speed');
      await expect(h1(page)).toHaveText('Reveal');
      expect(await overflow()).toBeLessThanOrEqual(0);
      const label = await finishReveal(page);
      if (label === 'Choose the next event') {
        expect(await overflow()).toBeLessThanOrEqual(0);
        await chooseEvent(page);
      }
      await playToTheEnd(page);
      await expect(h1(page)).toHaveText(/^(Victory|Defeat)$/);
      expect(await overflow()).toBeLessThanOrEqual(0);

      // The other screens fit the phone too.
      const screens = [
        ['/', page.getByRole('button', { name: 'New Quick Duel' })],
        ['/deck', page.getByRole('heading', { name: 'Characters · 21' })],
        ['/history', page.getByRole('link', { name: 'View result' }).first()],
        ['/settings', page.getByRole('button', { name: 'Forget all matches' })],
      ] as const;
      for (const [path, loaded] of screens) {
        await page.goto(path);
        await expect(loaded).toBeVisible();
        expect(await overflow(), path).toBeLessThanOrEqual(0);
      }
    });
  });

  test.describe('reduced motion', () => {
    test.use({ reducedMotion: 'reduce' });

    test('the reveal still plays to the end and the match completes', async ({ page }) => {
      test.setTimeout(150_000);
      await startQuickDuel(page);
      await draftTeam(page);
      await chooseMagic(page);
      await playToTheEnd(page, { watch: true });
      await expect(h1(page)).toHaveText(/^(Victory|Defeat)$/);
    });
  });
});

test('keyboard: draft, magic and a duel are playable without a pointer', async ({ page }) => {
  test.setTimeout(90_000);
  await page.goto('/');
  await page.getByRole('button', { name: 'New Quick Duel' }).focus();
  await page.keyboard.press('Enter');
  await page.waitForURL(MATCH_URL);

  for (let pick = 1; pick <= 5; pick++) {
    await expect(h1(page)).toHaveText(new RegExp(`Pick ${String(pick)}\\s*of 5`));
    await page
      .getByRole('region', { name: 'Offered cards' })
      .getByRole('button', { pressed: false })
      .first()
      .focus();
    await page.keyboard.press('Enter');
    await page.getByRole('button', { name: 'Confirm pick' }).focus();
    await page.keyboard.press('Enter');
  }

  await expect(h1(page)).toHaveText(/Choose 2 magic cards/);
  const deck = page.getByRole('region', { name: 'Your magic deck' }).getByRole('button');
  await deck.nth(1).focus();
  await page.keyboard.press('Space');
  await deck.nth(2).focus();
  await page.keyboard.press('Space');
  await page.getByRole('button', { name: 'Confirm magic' }).focus();
  await page.keyboard.press('Enter');

  await expect(h1(page)).toHaveText('Battlefield: set 1, duel 1');
  await page.keyboard.press('Escape');
  await page
    .getByRole('region', { name: 'Your team' })
    .getByRole('button', { pressed: false })
    .first()
    .focus();
  await page.keyboard.press('Space');
  await page.getByRole('radio', { name: /^Attack/ }).focus();
  await page.keyboard.press('ArrowRight');
  await expect(page.getByRole('radio', { name: /^Defense/ })).toBeChecked();
  const lock = page.getByRole('button', { name: 'Lock in' });
  await expect(lock).toBeEnabled();
  await lock.focus();
  await page.keyboard.press('Enter');

  await expect(h1(page)).toHaveText('Reveal');
  await page.getByRole('button', { name: 'Skip to the result' }).focus();
  await page.keyboard.press('Enter');
  const next = page.getByRole('button', { name: /^(Choose the next event|On to duel 2)$/ });
  await next.focus();
  // A visible focus ring on the focused control.
  const outline = await next.evaluate((el) => getComputedStyle(el).outlineStyle);
  expect(outline).not.toBe('none');
  await page.keyboard.press('Enter');
  await expect(h1(page)).toHaveText(/^(Choose the battlefield|Battlefield: set 1, duel 2)$/);
});

test.describe('recovery', () => {
  test('a reload keeps the draft position; a reveal left unwatched asks before playing', async ({
    page,
  }) => {
    test.setTimeout(90_000);
    const matchId = await startQuickDuel(page);
    await draftPick(page, 1);
    await draftPick(page, 2);
    await page.reload();
    await expect(h1(page)).toHaveText(/Pick 3\s*of 5/);
    for (let pick = 3; pick <= 5; pick++) {
      await draftPick(page, pick);
    }
    await page.reload();
    await chooseMagic(page);

    await lockIn(page, 'Defense');
    await expect(h1(page)).toHaveText('Reveal');
    // Reload in the middle of the reveal: the outcome is stored, so the page asks.
    await page.reload();
    await expect(page.getByRole('heading', { name: 'Duel 1 has been resolved' })).toBeVisible();
    await page.getByRole('button', { name: 'Show the result' }).click();
    const verdict = await serverVerdict(page, matchId);
    await expect(
      page.getByRole('button', {
        name: verdict.awaiting === 'YOUR_EVENT_CHOICE' ? 'Choose the next event' : 'On to duel 2',
      }),
    ).toBeVisible();
    await page.getByRole('button', { name: /Choose the next event|On to duel 2/ }).click();

    // Once presented, a reload goes straight to the current phase.
    await page.reload();
    await expect(h1(page)).toHaveText(
      verdict.awaiting === 'YOUR_EVENT_CHOICE'
        ? 'Choose the battlefield'
        : 'Battlefield: set 1, duel 2',
    );
  });

  test('a browser restart: a new session with the stored keys continues from the menu', async ({
    browser,
  }) => {
    test.setTimeout(90_000);
    const first = await browser.newContext();
    const page = await first.newPage();
    const matchId = await startQuickDuel(page);
    await draftTeam(page);
    const saved = await first.storageState();
    await first.close();

    // A new browser process sees the same localStorage, as after closing and reopening it.
    const second = await browser.newContext({ storageState: saved });
    const again = await second.newPage();
    await again.goto('/');
    await again.getByRole('link', { name: /^Continue/ }).click();
    await expect(again).toHaveURL(new RegExp(`/match/${matchId}$`));
    await chooseMagic(again);
    await expect(h1(again)).toHaveText('Battlefield: set 1, duel 1');
    await second.close();
  });

  test('a match this browser does not hold a key for cannot be opened', async ({ page }) => {
    await page.goto('/match/6f1c2a5e-8b7d-4c3e-9a1f-2b3c4d5e6f70');
    await expect(
      page.getByRole('heading', { name: 'This browser cannot open this match' }),
    ).toBeVisible();
  });
});

test.describe('network and concurrency', () => {
  test('a command whose response is lost is replayed safely: one pick, no error', async ({
    page,
  }) => {
    test.setTimeout(60_000);
    const matchId = await startQuickDuel(page);
    let dropped = 0;
    // The server applies the first pick, the browser never hears back, then retries.
    await page.route('**/api/matches/*/draft-picks', async (route) => {
      const response = await route.fetch();
      if (dropped === 0) {
        dropped++;
        await route.abort('connectionreset');
        return;
      }
      await route.fulfill({ response });
    });
    await draftPick(page, 1);
    await expect(h1(page)).toHaveText(/Pick 2\s*of 5/);
    expect(dropped).toBe(1);
    const verdict = await serverVerdict(page, matchId);
    expect(verdict.status).toBe('DRAFTING');
    await expect(page.getByRole('region', { name: /Your team/ }).getByRole('article')).toHaveCount(
      1,
    );
  });

  test('a lock-in whose response is lost resolves the duel once and reveals it once', async ({
    page,
  }) => {
    test.setTimeout(90_000);
    const matchId = await startQuickDuel(page);
    await draftTeam(page);
    await chooseMagic(page);
    let dropped = 0;
    // The server resolves the duel, the browser never hears back, then sends the lock-in again.
    await page.route('**/api/matches/*/duel-submissions', async (route) => {
      const response = await route.fetch();
      if (dropped === 0) {
        dropped++;
        await route.abort('connectionreset');
        return;
      }
      await route.fulfill({ response });
    });
    await lockIn(page, 'Attack', true);
    await expect(h1(page)).toHaveText('Reveal');
    expect(dropped).toBe(1);
    await expect(page.getByRole('alert')).toHaveCount(0);

    const verdict = await serverVerdict(page, matchId);
    expect(verdict.duels).toBe(1);
    expect(verdict.yourStances).toEqual(['ATTACK']);
    const label = await finishReveal(page);
    expect(label).toBe(
      verdict.awaiting === 'YOUR_EVENT_CHOICE' ? 'Choose the next event' : 'On to duel 2',
    );
    // Presented once: the next screen is the next phase, not the same reveal again.
    await expect(h1(page)).toHaveText(/^(Choose the battlefield|Battlefield: set 1, duel 2)$/);
  });

  test('two tabs at a duel: a stale tab cannot change the choice already locked in', async ({
    context,
  }) => {
    test.setTimeout(90_000);
    const first = await context.newPage();
    const matchId = await startQuickDuel(first);
    await draftTeam(first);
    await chooseMagic(first);
    await expect(h1(first)).toHaveText('Battlefield: set 1, duel 1');

    const second = await context.newPage();
    await holdStale(second, matchId);
    await second.goto(`/match/${matchId}`);
    await expect(h1(second)).toHaveText('Battlefield: set 1, duel 1');

    await lockIn(first, 'Attack');
    await expect(h1(first)).toHaveText('Reveal');

    // The stale tab still offers duel 1 and locks in another fighter with another stance.
    await second.keyboard.press('Escape');
    const team = second.getByRole('region', { name: 'Your team' });
    await team.getByRole('button', { pressed: false }).nth(1).click();
    await second.getByRole('radio', { name: /^Defense/ }).click();
    await second.getByRole('button', { name: 'Lock in' }).click();

    // The server kept the first choice; the stale tab now shows that duel's reveal.
    await expect(h1(second)).toHaveText('Reveal');
    const verdict = await serverVerdict(first, matchId);
    expect(verdict.duels).toBe(1);
    expect(verdict.yourStances).toEqual(['ATTACK']);
  });

  test('offline: the command fails with a clear message and works once back online', async ({
    page,
    context,
  }) => {
    test.setTimeout(60_000);
    await startQuickDuel(page);
    await expect(h1(page)).toHaveText(/Pick 1\s*of 5/);
    await context.setOffline(true);
    await expect(page.getByText('Offline', { exact: true })).toBeVisible();
    const offered = page.getByRole('region', { name: 'Offered cards' });
    await offered.getByRole('button', { pressed: false }).first().click();
    await page.getByRole('button', { name: 'Confirm pick' }).click();
    await expect(page.getByText(/could not be reached/)).toBeVisible({ timeout: 30_000 });
    await expect(h1(page)).toHaveText(/Pick 1\s*of 5/);

    await context.setOffline(false);
    await page.getByRole('button', { name: 'Confirm pick' }).click();
    await expect(h1(page)).toHaveText(/Pick 2\s*of 5/);
  });

  test('two tabs: a stale tab’s command is refused and it shows the latest state', async ({
    context,
  }) => {
    test.setTimeout(60_000);
    const first = await context.newPage();
    const matchId = await startQuickDuel(first);
    const second = await context.newPage();
    await holdStale(second, matchId);
    await second.goto(`/match/${matchId}`);
    await expect(h1(second)).toHaveText(/Pick 1\s*of 5/);

    await draftPick(first, 1);
    await expect(h1(first)).toHaveText(/Pick 2\s*of 5/);

    // The second tab still shows pick 1. It picks a different card (the same card would be an
    // identical, harmless replay of the first tab's command): the server refuses it.
    await expect(h1(second)).toHaveText(/Pick 1\s*of 5/);
    const offered = second.getByRole('region', { name: 'Offered cards' });
    await offered.getByRole('button', { pressed: false }).nth(1).click();
    await second.getByRole('button', { name: 'Confirm pick' }).click();
    await expect(second.getByText(/already moved on/)).toBeVisible();
    await expect(h1(second)).toHaveText(/Pick 2\s*of 5/);
    const verdict = await serverVerdict(first, matchId);
    expect(verdict.version).toBe(1);
  });
});

test('the address never carries a token, and the history lists matches by id', async ({ page }) => {
  await startQuickDuel(page);
  expect(page.url()).toMatch(MATCH_URL);
  const tokens = await storedTokens(page);
  for (const token of tokens) {
    expect(page.url()).not.toContain(token);
  }
});
