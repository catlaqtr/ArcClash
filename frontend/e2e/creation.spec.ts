import { createHash } from 'node:crypto';

import { expect, request, test, type BrowserContext, type Page } from '@playwright/test';

import './harness/types';

/*
 * Cross-tab match creation in real Chromium against the real backend (PostgreSQL + Spring Boot on
 * :8081, reached through the Vite proxy). Pages of one browser context share localStorage and Web
 * Locks, exactly like tabs of one browser profile. The route below forwards every creation request
 * to the real server and can then drop the response or never answer, to simulate lost responses
 * and crashed tabs. Tokens and keys are kept only in memory here and are never printed.
 */

interface Creation {
  readonly status: number;
  readonly matchId: string;
  /** A digest, so a failing assertion never prints the key itself. */
  readonly keyDigest: string;
  readonly startedAt: number;
  readonly endedAt: number;
}

type Behaviour = 'deliver' | 'lose-response' | 'hang';

class ObservedServer {
  readonly creations: Creation[] = [];
  readonly secrets = new Set<string>();
  readonly plan: Behaviour[] = [];
  holdMs = 0;
  private hungResolve: (() => void) | null = null;
  readonly hung = new Promise<void>((resolve) => (this.hungResolve = resolve));

  async attach(context: BrowserContext): Promise<void> {
    await context.route('**/api/matches', async (route) => {
      const behaviour = this.plan.shift() ?? 'deliver';
      const startedAt = Date.now();
      const key = route.request().headers()['idempotency-key'] ?? '';
      this.secrets.add(key);
      const response = await route.fetch();
      const body = (await response.json()) as { matchId?: string; participantToken?: string };
      if (body.participantToken !== undefined) {
        this.secrets.add(body.participantToken);
      }
      if (this.holdMs > 0) {
        await new Promise((resolve) => setTimeout(resolve, this.holdMs));
      }
      this.creations.push({
        status: response.status(),
        matchId: body.matchId ?? '',
        keyDigest: createHash('sha256').update(key).digest('hex').slice(0, 12),
        startedAt,
        endedAt: Date.now(),
      });
      if (behaviour === 'lose-response') {
        await route.abort('connectionreset');
      } else if (behaviour === 'hang') {
        // Processed by the server, never answered: the test closes the tab meanwhile.
        this.hungResolve?.();
      } else {
        await route.fulfill({ response });
      }
    });
  }

  newMatches(): string[] {
    return this.creations.filter((c) => c.status === 201).map((c) => c.matchId);
  }
}

async function openTab(context: BrowserContext): Promise<Page> {
  const page = await context.newPage();
  await page.goto('/e2e/harness/index.html');
  await page.waitForFunction(() => window.arcclash !== undefined);
  return page;
}

const create = (page: Page) => page.evaluate(() => window.arcclash!.create());
const resume = (page: Page) => page.evaluate(() => window.arcclash!.resume());
const state = (page: Page) => page.evaluate(() => window.arcclash!.state());
const verify = (page: Page, matchId: string) =>
  page.evaluate((id) => window.arcclash!.verify(id), matchId);

const withoutWebLocks = () => {
  Object.defineProperty(Navigator.prototype, 'locks', { configurable: true, get: () => undefined });
};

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

test.describe('match creation across tabs (Web Locks)', () => {
  test('a lost response is replayed with the same key: one match, one working token, no secrets in URLs or logs', async ({
    context,
  }) => {
    const server = new ObservedServer();
    await server.attach(context);
    const urls: string[] = [];
    const console: string[] = [];
    context.on('request', (r) => urls.push(r.url()));
    const tab = await openTab(context);
    tab.on('console', (m) => console.push(m.text()));
    server.plan.push('lose-response');

    const result = await create(tab);

    expect(result.ok).toBe(true);
    expect(server.creations.map((c) => c.status)).toEqual([201, 200]);
    expect(new Set(server.creations.map((c) => c.matchId)).size).toBe(1);
    expect(new Set(server.creations.map((c) => c.keyDigest)).size).toBe(1);
    const matchId = server.creations[0]!.matchId;
    expect(await state(tab)).toEqual({
      pending: false,
      pendingHasMatch: false,
      confirmedMatches: [matchId],
      candidateCount: 0,
    });
    expect(await verify(tab, matchId)).toBe(true);
    const leaks = [...urls, ...console].filter((text) =>
      [...server.secrets].some((secret) => secret.length > 0 && text.includes(secret)),
    );
    expect(leaks.length).toBe(0);
  });

  test('a tab that crashes mid-request releases the lock; a waiting tab finishes the same match', async ({
    context,
  }) => {
    const server = new ObservedServer();
    await server.attach(context);
    const crashing = await openTab(context);
    const survivor = await openTab(context);
    server.plan.push('hang');

    void create(crashing).catch(() => undefined);
    await server.hung;
    // The survivor's click waits for the crashing tab's lock.
    const waiting = create(survivor);
    const early = await Promise.race([
      waiting.then(() => 'finished'),
      new Promise((resolve) => {
        setTimeout(() => {
          resolve('waiting');
        }, 750);
      }),
    ]);
    expect(early).toBe('waiting');

    await crashing.close();
    const result = await waiting;

    expect(result).toEqual({ ok: true, matchId: server.creations[0]!.matchId });
    expect(server.creations.map((c) => c.status)).toEqual([201, 200]);
    expect(new Set(server.creations.map((c) => c.keyDigest)).size).toBe(1);
    expect((await state(survivor)).confirmedMatches).toEqual([server.creations[0]!.matchId]);
    expect(await verify(survivor, server.creations[0]!.matchId)).toBe(true);
  });

  test('two tabs resuming one interrupted creation finish it once', async ({ context }) => {
    const server = new ObservedServer();
    await server.attach(context);
    const crashing = await openTab(context);
    server.plan.push('hang');
    void create(crashing).catch(() => undefined);
    await server.hung;
    await crashing.close();

    const [a, b] = await Promise.all([openTab(context), openTab(context)]);
    const results = await Promise.all([resume(a), resume(b)]);

    const matchId = server.creations[0]!.matchId;
    expect(results.filter((r) => r !== null)).toEqual([{ ok: true, matchId }]);
    expect(server.creations.map((c) => c.status)).toEqual([201, 200]);
    expect(await state(a)).toMatchObject({
      pending: false,
      confirmedMatches: [matchId],
      candidateCount: 0,
    });
    expect(await verify(b, matchId)).toBe(true);
  });

  test('two tabs creating at once are serialized: two matches, each with its own working token', async ({
    context,
  }) => {
    const server = new ObservedServer();
    server.holdMs = 300;
    await server.attach(context);
    const [a, b] = await Promise.all([openTab(context), openTab(context)]);

    const results = await Promise.all([create(a), create(b)]);

    expect(results.every((r) => r.ok)).toBe(true);
    const matches = server.newMatches();
    expect(matches).toHaveLength(2);
    expect(server.creations).toHaveLength(2);
    const [first, second] = [...server.creations].sort((x, y) => x.startedAt - y.startedAt);
    expect(second!.startedAt).toBeGreaterThanOrEqual(first!.endedAt);
    expect(await state(a)).toEqual({
      pending: false,
      pendingHasMatch: false,
      confirmedMatches: [...matches].sort(),
      candidateCount: 0,
    });
    for (const id of matches) {
      expect(await verify(b, id)).toBe(true);
    }
  });
});

test.describe('match creation across tabs (localStorage lease fallback, no Web Locks)', () => {
  test('tabs creating at once never lose a credential', async ({ context }) => {
    await context.addInitScript(withoutWebLocks);
    const server = new ObservedServer();
    server.holdMs = 200;
    await server.attach(context);
    const [a, b] = await Promise.all([openTab(context), openTab(context)]);
    expect(await a.evaluate(() => window.arcclash!.lockKind)).toBe('lease');

    const results = await Promise.all([create(a), create(b)]);

    expect(results.every((r) => r.ok)).toBe(true);
    const matches = server.newMatches();
    expect(matches).toHaveLength(2);
    expect(await state(a)).toEqual({
      pending: false,
      pendingHasMatch: false,
      confirmedMatches: [...matches].sort(),
      candidateCount: 0,
    });
    for (const id of matches) {
      expect(await verify(a, id)).toBe(true);
    }
  });

  test('a crashed tab’s lease expires and another tab finishes its creation', async ({
    context,
  }) => {
    await context.addInitScript(withoutWebLocks);
    const server = new ObservedServer();
    await server.attach(context);
    const crashing = await openTab(context);
    const survivor = await openTab(context);
    server.plan.push('hang');
    void create(crashing).catch(() => undefined);
    await server.hung;
    await crashing.close();

    const started = Date.now();
    const result = await create(survivor);

    const matchId = server.creations[0]!.matchId;
    expect(result).toEqual({ ok: true, matchId });
    // The survivor had to wait for the dead tab's lease to expire (8 s without renewal).
    expect(Date.now() - started).toBeGreaterThan(4_000);
    expect(server.creations.map((c) => c.status)).toEqual([201, 200]);
    expect(await verify(survivor, matchId)).toBe(true);
  });
});
