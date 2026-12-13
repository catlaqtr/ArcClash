import { describe, expect, it, vi } from 'vitest';

import { view } from '../test/views';
import { CredentialStore } from './credentialStore';
import { base64Url, isAcceptableKey, KEY_BYTES, newIdempotencyKey } from './idempotency';
import { MatchIndex } from './matchIndex';
import { PendingCreationStore } from './pendingCreation';
import { defaultStore, forgetEverything, memoryStore, webStore } from './storage';

describe('idempotency keys', () => {
  it('are 24 bytes from crypto.getRandomValues as 32 base64url characters (192 bits)', () => {
    const spy = vi.spyOn(globalThis.crypto, 'getRandomValues');
    const key = newIdempotencyKey();

    expect(spy).toHaveBeenCalledTimes(1);
    expect((spy.mock.calls[0]?.[0] as Uint8Array).length).toBe(KEY_BYTES);
    expect(key).toMatch(/^[A-Za-z0-9_-]{32}$/);
    expect(isAcceptableKey(key)).toBe(true);
  });

  it('never repeat in practice', () => {
    const keys = new Set(Array.from({ length: 2000 }, () => newIdempotencyKey()));
    expect(keys.size).toBe(2000);
  });

  it('draw again when a key would fail the server sanity check', () => {
    const draws = [new Uint8Array(KEY_BYTES), new Uint8Array(KEY_BYTES).map((_, i) => i * 11)];
    const key = newIdempotencyKey(() => draws.shift()!);
    expect(key).toBe(base64Url(new Uint8Array(KEY_BYTES).map((_, i) => i * 11)));
    expect(draws).toHaveLength(0);
  });

  it('encode base64url without padding', () => {
    expect(base64Url(new Uint8Array([251, 255, 191]))).toBe('-_-_');
    expect(base64Url(new Uint8Array([1]))).toBe('AQ');
  });
});

describe('CredentialStore', () => {
  it('keeps one candidate per attempt and confirms one token', () => {
    const credentials = new CredentialStore(
      memoryStore(),
      (() => {
        let t = 0;
        return () => ++t;
      })(),
    );
    credentials.saveCandidate('m', 'a', 'old');
    credentials.saveCandidate('m', 'b', 'new');

    expect(credentials.token('m')).toBeNull();
    expect(credentials.tokensToTry('m')).toEqual(['new', 'old']);

    credentials.confirm('m', 'new');
    expect(credentials.token('m')).toBe('new');
    expect(credentials.candidates('m')).toEqual([]);
    expect(credentials.tokensToTry('m')).toEqual(['new']);
  });

  it('forgets a match without touching others', () => {
    const store = memoryStore();
    const credentials = new CredentialStore(store);
    credentials.confirm('m1', 't1');
    credentials.confirm('m2', 't2');
    credentials.saveCandidate('m1', 'x', 'c');

    credentials.forget('m1');

    expect(credentials.token('m1')).toBeNull();
    expect(credentials.candidates('m1')).toEqual([]);
    expect(credentials.token('m2')).toBe('t2');
  });

  it('ignores corrupt records', () => {
    const store = memoryStore();
    store.setItem('arcclash.v1.token.m', '{not json');
    store.setItem('arcclash.v1.candidate.m.a', '{"token":5}');
    const credentials = new CredentialStore(store);
    expect(credentials.token('m')).toBeNull();
    expect(credentials.candidates('m')).toEqual([]);
  });
});

describe('MatchIndex', () => {
  it('records the server-reported status and never goes back to an older version', () => {
    let now = 100;
    const index = new MatchIndex(memoryStore(), () => now);
    index.record(view({ version: 5, status: 'MAGIC_SELECTION', awaiting: 'YOUR_MAGIC_SELECTION' }));
    now = 200;
    index.record(view({ version: 4, status: 'DRAFTING' }));

    const entry = index.get(view().matchId);
    expect(entry).toMatchObject({
      version: 5,
      status: 'MAGIC_SELECTION',
      createdAt: 100,
      result: null,
    });

    index.record(
      view({ version: 9, status: 'MATCH_COMPLETE', awaiting: 'NOTHING', winner: 'PLAYER_ONE' }),
    );
    expect(index.get(view().matchId)).toMatchObject({
      result: 'WON',
      createdAt: 100,
      lastSeenAt: 200,
    });
  });

  it('lists the most recently seen match first and removes entries', () => {
    let now = 1;
    const index = new MatchIndex(memoryStore(), () => now++);
    index.record(view({ matchId: '11111111-1111-4111-8111-111111111111' }));
    index.record(view({ matchId: '22222222-2222-4222-8222-222222222222' }));

    expect(index.list().map((e) => e.matchId[0])).toEqual(['2', '1']);
    index.remove('22222222-2222-4222-8222-222222222222');
    expect(index.list()).toHaveLength(1);
  });

  it('stores ids, dates, statuses and the duel and set score only, never a token or a view', () => {
    const store = memoryStore();
    new MatchIndex(store).record(view());
    const stored = store.getItem(`arcclash.v1.match.${view().matchId}`) ?? '';
    expect(Object.keys(JSON.parse(stored) as object).sort()).toEqual([
      'awaiting',
      'createdAt',
      'lastSeenAt',
      'matchId',
      'mode',
      'result',
      'rulesetVersion',
      'score',
      'sets',
      'status',
      'version',
    ]);
  });
});

describe('PendingCreationStore', () => {
  it('clears only the creation it was asked to clear', () => {
    const pending = new PendingCreationStore(memoryStore());
    pending.write({ key: 'k1', body: { mode: 'QUICK_DUEL' }, startedAt: 1 });

    pending.clear('other');
    expect(pending.read()?.key).toBe('k1');
    pending.clear('k1');
    expect(pending.read()).toBeNull();
  });

  it('discards a corrupt record', () => {
    const store = memoryStore();
    store.setItem('arcclash.v1.pending-creation', '{"key":1}');
    expect(new PendingCreationStore(store).read()).toBeNull();
    expect(store.keys()).toEqual([]);
  });
});

describe('storage', () => {
  it('forgets every ArcClash key and nothing else', () => {
    const store = webStore(localStorage);
    localStorage.setItem('other-app', 'keep');
    new CredentialStore(store).confirm('m', 't');
    new PendingCreationStore(store).write({ key: 'k', body: { mode: 'QUICK_DUEL' }, startedAt: 1 });
    new MatchIndex(store).record(view());

    forgetEverything(store);

    expect(Object.keys(localStorage)).toEqual(['other-app']);
  });

  it('falls back to memory when localStorage is unavailable', () => {
    vi.stubGlobal('localStorage', {
      setItem: () => {
        throw new DOMException('denied', 'SecurityError');
      },
    });
    const store = defaultStore();
    store.setItem('arcclash.v1.x', '1');
    expect(store.getItem('arcclash.v1.x')).toBe('1');
  });

  it('survives a full or throwing storage', () => {
    const throwing = {
      getItem: () => {
        throw new Error('x');
      },
      setItem: () => {
        throw new Error('quota');
      },
      removeItem: () => {
        throw new Error('x');
      },
      key: () => null,
      get length(): number {
        throw new Error('x');
      },
      clear: () => undefined,
    } as unknown as Storage;
    const store = webStore(throwing);
    expect(() => {
      store.setItem('a', 'b');
      store.removeItem('a');
    }).not.toThrow();
    expect(store.getItem('a')).toBeNull();
    expect(store.keys()).toEqual([]);
  });
});
