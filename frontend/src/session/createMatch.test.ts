import { beforeEach, describe, expect, it } from 'vitest';

import { createApiClient } from '../api/client';
import { FakeBackend } from '../test/fakeBackend';
import { server } from '../test/server';
import { CredentialStore } from './credentialStore';
import {
  createMatch,
  CreationError,
  resumePendingCreation,
  type CreationDeps,
} from './createMatch';
import { newIdempotencyKey } from './idempotency';
import { MatchIndex } from './matchIndex';
import { PendingCreationStore } from './pendingCreation';
import { memoryStore, type KeyValueStore } from './storage';
import { leaseLocks, type LockRunner } from './tabLock';

/** A fair in-memory stand-in for Web Locks shared by several simulated tabs. */
function sharedLock(): LockRunner {
  let tail: Promise<unknown> = Promise.resolve();
  return <T>(_name: string, task: () => Promise<T>) => {
    const run = tail.then(task, task);
    tail = run.catch(() => undefined);
    return run;
  };
}

const noLock: LockRunner = (_name, task) => task();

/** One browser tab: its own services over the shared storage. */
function tab(
  store: KeyValueStore,
  lock: LockRunner,
  extra: Partial<CreationDeps> = {},
): CreationDeps {
  return {
    api: createApiClient({ baseUrl: 'http://localhost' }),
    credentials: new CredentialStore(store),
    index: new MatchIndex(store),
    pending: new PendingCreationStore(store),
    lock,
    sleep: () => Promise.resolve(),
    ...extra,
  };
}

let backend: FakeBackend;
let store: KeyValueStore;

beforeEach(() => {
  backend = new FakeBackend();
  server.use(...backend.handlers());
  store = memoryStore();
});

describe('createMatch', () => {
  it('creates, confirms the token with a first request and then discards the key', async () => {
    const deps = tab(store, noLock);

    const created = await createMatch(deps);

    expect(backend.matches.size).toBe(1);
    const match = backend.match(created.matchId);
    expect(match.used).toBe(true);
    expect(deps.credentials.token(created.matchId)).toBe(match.token);
    expect(deps.credentials.candidates(created.matchId)).toEqual([]);
    expect(deps.pending.read()).toBeNull();
    expect(deps.index.get(created.matchId)?.status).toBe('DRAFTING');
    expect(store.keys().some((k) => store.getItem(k)?.includes(match.key ?? '#'))).toBe(false);
  });

  it('sends the key only in its header and the token only in the Authorization header', async () => {
    const created = await createMatch(tab(store, noLock));
    const match = backend.match(created.matchId);

    expect(backend.creationRequests[0]?.key).toBe(match.key);
    expect(backend.creationRequests[0]?.body).toBe('{"mode":"QUICK_DUEL"}');
    expect(backend.authorizations).toEqual([`Bearer ${match.token}`]);
    for (const url of backend.urls) {
      expect(url).not.toContain(match.token);
      expect(url).not.toContain(match.key ?? '#');
    }
  });

  it('replays with the same key when the server processed the request but the response was lost', async () => {
    backend.faults.create.push('lose-response');

    const created = await createMatch(tab(store, noLock));

    expect(backend.matches.size).toBe(1);
    expect(backend.creationRequests).toHaveLength(2);
    expect(backend.creationRequests[0]?.key).toBe(backend.creationRequests[1]?.key);
    expect(backend.match(created.matchId).used).toBe(true);
  });

  it('retries through server errors, then keeps the pending creation when the server stays down', async () => {
    backend.faults.create.push('unavailable', 'unavailable', 'unavailable');
    const deps = tab(store, noLock, { backoffMs: [1, 1] });

    await expect(createMatch(deps)).rejects.toMatchObject({ reason: 'unavailable' });
    const pending = deps.pending.read();
    expect(pending).not.toBeNull();

    const resumed = await resumePendingCreation(deps);
    expect(resumed).not.toBeNull();
    expect(backend.creationRequests.every((r) => r.key === pending?.key)).toBe(true);
    expect(deps.pending.read()).toBeNull();
  });

  it('resumes after a crash before the response arrived, reusing the stored key and body', async () => {
    // The first tab wrote its pending record and sent the request, then crashed.
    const key = newIdempotencyKey();
    new PendingCreationStore(store).write({ key, body: { mode: 'QUICK_DUEL' }, startedAt: 0 });
    backend.faults.create.push('lose-response');
    await expect(
      createApiClient({ baseUrl: 'http://localhost' }).createMatch({ mode: 'QUICK_DUEL' }, key),
    ).rejects.toThrow();

    const resumed = await resumePendingCreation(tab(store, noLock));

    expect(backend.matches.size).toBe(1);
    expect(resumed?.matchId).toBe([...backend.matches.keys()][0]);
    expect(backend.creationRequests.map((r) => r.key)).toEqual([key, key]);
  });

  it('resumes after a crash between storing the token and confirming it, without a new request', async () => {
    const deps = tab(store, noLock);
    const key = newIdempotencyKey();
    const created = await deps.api.createMatch({ mode: 'QUICK_DUEL' }, key);
    deps.credentials.saveCandidate(
      created.response.matchId,
      'a',
      created.response.participantToken,
    );
    deps.pending.write({
      key,
      body: { mode: 'QUICK_DUEL' },
      startedAt: 0,
      matchId: created.response.matchId,
    });

    const resumed = await resumePendingCreation(deps);

    expect(resumed?.matchId).toBe(created.response.matchId);
    expect(backend.creationRequests).toHaveLength(1);
    expect(deps.credentials.token(created.response.matchId)).toBe(
      created.response.participantToken,
    );
    expect(deps.pending.read()).toBeNull();
  });

  it('keeps everything needed to recover when the confirming request keeps failing', async () => {
    const deps = tab(store, noLock, { backoffMs: [1] });
    backend.faults.view.push('lose-response', 'lose-response');

    await expect(createMatch(deps)).rejects.toBeInstanceOf(CreationError);

    const pending = deps.pending.read();
    expect(pending?.matchId).toBeDefined();
    expect(deps.credentials.candidates(pending?.matchId ?? '')).toHaveLength(1);
    const resumed = await resumePendingCreation(deps);
    expect(resumed?.matchId).toBe(pending?.matchId);
    expect(backend.creationRequests).toHaveLength(1);
  });

  it('finds the valid token when a later attempt superseded an earlier one', async () => {
    const deps = tab(store, noLock);
    const key = newIdempotencyKey();
    const api = deps.api;
    // Two attempts with one key (e.g. two tabs resuming without a lock): the second token replaces the first.
    const first = await api.createMatch({ mode: 'QUICK_DUEL' }, key);
    deps.credentials.saveCandidate(first.response.matchId, 'a', first.response.participantToken);
    const second = await api.createMatch({ mode: 'QUICK_DUEL' }, key);
    deps.credentials.saveCandidate(second.response.matchId, 'b', second.response.participantToken);
    deps.pending.write({
      key,
      body: { mode: 'QUICK_DUEL' },
      startedAt: 0,
      matchId: first.response.matchId,
    });

    const resumed = await resumePendingCreation(deps);

    expect(second.status).toBe(200);
    expect(resumed?.matchId).toBe(first.response.matchId);
    expect(deps.credentials.token(first.response.matchId)).toBe(second.response.participantToken);
    expect(backend.creationRequests).toHaveLength(2);
  });

  it('adopts the token another tab confirmed when the server no longer replays the creation', async () => {
    const deps = tab(store, noLock);
    const key = newIdempotencyKey();
    const created = await deps.api.createMatch({ mode: 'QUICK_DUEL' }, key);
    const matchId = created.response.matchId;
    // Another tab confirmed this token (first use) and stored it; our record still names the match.
    await deps.api.getView(matchId, created.response.participantToken);
    deps.credentials.confirm(matchId, created.response.participantToken);
    deps.pending.write({ key, body: { mode: 'QUICK_DUEL' }, startedAt: 0, matchId });

    const resumed = await resumePendingCreation(deps);

    expect(resumed?.matchId).toBe(matchId);
    expect(deps.pending.read()).toBeNull();
  });

  it('gives up cleanly when the replay expired and no stored token works', async () => {
    const deps = tab(store, noLock);
    const key = newIdempotencyKey();
    const created = await deps.api.createMatch({ mode: 'QUICK_DUEL' }, key);
    backend.now = 11 * 60 * 1000;
    deps.pending.write({ key, body: { mode: 'QUICK_DUEL' }, startedAt: 0 });

    await expect(resumePendingCreation(deps)).rejects.toMatchObject({ reason: 'unrecoverable' });
    expect(deps.pending.read()).toBeNull();
    expect(deps.credentials.token(created.response.matchId)).toBeNull();
  });

  it('discards a pending creation the server rejects', async () => {
    const deps = tab(store, noLock);
    const key = newIdempotencyKey();
    await deps.api.createMatch({ mode: 'QUICK_DUEL' }, key);
    // Same key, different body: a client bug that a retry cannot fix.
    deps.pending.write({ key, body: { mode: 'CHAMPIONSHIP' }, startedAt: 0 });

    await expect(resumePendingCreation(deps)).rejects.toMatchObject({ reason: 'rejected' });
    expect(deps.pending.read()).toBeNull();
  });

  it('returns null when there is nothing to resume', async () => {
    expect(await resumePendingCreation(tab(store, noLock))).toBeNull();
    expect(backend.creationRequests).toHaveLength(0);
  });
});

describe('several tabs', () => {
  it('with the cross-tab lock, two tabs resuming one pending creation finish the same match', async () => {
    const lock = sharedLock();
    const key = newIdempotencyKey();
    new PendingCreationStore(store).write({ key, body: { mode: 'QUICK_DUEL' }, startedAt: 0 });

    const [a, b] = await Promise.all([
      resumePendingCreation(tab(store, lock)),
      resumePendingCreation(tab(store, lock)),
    ]);

    expect(backend.matches.size).toBe(1);
    expect(a?.matchId).toBe([...backend.matches.keys()][0]);
    expect(b).toBeNull();
  });

  it('without any lock, racing tabs on one key still end with a working, confirmed token', async () => {
    const key = newIdempotencyKey();
    new PendingCreationStore(store).write({ key, body: { mode: 'QUICK_DUEL' }, startedAt: 0 });

    const results = await Promise.allSettled([
      resumePendingCreation(tab(store, noLock)),
      resumePendingCreation(tab(store, noLock)),
      resumePendingCreation(tab(store, noLock)),
    ]);

    expect(backend.matches.size).toBe(1);
    const match = [...backend.matches.values()][0]!;
    const credentials = new CredentialStore(store);
    expect(credentials.token(match.id)).toBe(match.token);
    expect(results.some((r) => r.status === 'fulfilled' && r.value?.matchId === match.id)).toBe(
      true,
    );
  });

  it('with the localStorage lease fallback, two tabs creating at once never lose a credential', async () => {
    let clock = 0;
    const lease = (owner: string) =>
      leaseLocks(store, {
        ownerId: owner,
        now: () => clock,
        sleep: async (ms) => {
          clock += ms;
          await Promise.resolve();
        },
      });

    await Promise.all([createMatch(tab(store, lease('a'))), createMatch(tab(store, lease('b')))]);

    // The lease is best effort (not atomic): one or two matches may exist, but every match the
    // server created has its valid token stored and confirmed, and no creation key is left behind.
    const credentials = new CredentialStore(store);
    for (const match of backend.matches.values()) {
      expect(credentials.token(match.id)).toBe(match.token);
    }
    expect(new PendingCreationStore(store).read()).toBeNull();
  });
});
