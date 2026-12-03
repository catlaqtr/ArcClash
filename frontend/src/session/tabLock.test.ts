import { describe, expect, it, vi } from 'vitest';

import { memoryStore } from './storage';
import { defaultLocks, leaseLocks, LockTimeoutError, webLocks } from './tabLock';

/** A minimal LockManager with Web Locks semantics: one exclusive holder, FIFO, abortable waits. */
function fakeLockManager(): LockManager {
  let tail: Promise<unknown> = Promise.resolve();
  return {
    request(_name: string, options: LockOptions, callback: () => unknown) {
      const signal = options.signal;
      const previous = tail;
      const result = new Promise((resolve, reject) => {
        let aborted = false;
        signal?.addEventListener('abort', () => {
          aborted = true;
          reject(new DOMException('aborted', 'AbortError'));
        });
        void previous.then(async () => {
          if (aborted) {
            return;
          }
          try {
            resolve(await callback());
          } catch (error) {
            reject(error instanceof Error ? error : new Error(String(error)));
          }
        });
      });
      tail = result.catch(() => undefined);
      return result;
    },
    query: () => Promise.resolve({ held: [], pending: [] }),
  } as unknown as LockManager;
}

describe('webLocks', () => {
  it('runs tasks one at a time', async () => {
    const lock = webLocks(fakeLockManager());
    const order: string[] = [];
    let release!: () => void;
    const first = lock('x', async () => {
      order.push('first:start');
      await new Promise<void>((resolve) => (release = resolve));
      order.push('first:end');
    });
    const second = lock('x', () => {
      order.push('second');
      return Promise.resolve();
    });
    await Promise.resolve();
    release();
    await Promise.all([first, second]);
    expect(order).toEqual(['first:start', 'first:end', 'second']);
  });

  it('gives up waiting after the timeout with a readable error', async () => {
    const lock = webLocks(fakeLockManager());
    const held = lock('x', () => new Promise<void>(() => undefined));
    await expect(lock('x', () => Promise.resolve(), { timeoutMs: 10 })).rejects.toBeInstanceOf(
      LockTimeoutError,
    );
    void held;
  });

  it('passes the task result and errors through', async () => {
    const lock = webLocks(fakeLockManager());
    expect(await lock('x', () => Promise.resolve(42))).toBe(42);
    await expect(lock('x', () => Promise.reject(new Error('boom')))).rejects.toThrow('boom');
  });
});

describe('leaseLocks (fallback)', () => {
  function clock() {
    let now = 0;
    return {
      now: () => now,
      sleep: async (ms: number) => {
        now += ms;
        await Promise.resolve();
      },
      advance: (ms: number) => (now += ms),
    };
  }

  it('excludes a second tab while the first holds the lease and releases it afterwards', async () => {
    const store = memoryStore();
    const time = clock();
    const a = leaseLocks(store, { ownerId: 'a', ...time });
    const b = leaseLocks(store, { ownerId: 'b', ...time });
    const order: string[] = [];

    await Promise.all([
      a('x', async () => {
        order.push('a:start');
        await time.sleep(400);
        order.push('a:end');
      }),
      b('x', () => {
        order.push('b');
        return Promise.resolve();
      }),
    ]);

    expect(order[0]).toBe('a:start');
    expect(order.indexOf('b')).toBeGreaterThan(order.indexOf('a:end'));
    expect(store.keys()).toEqual([]);
  });

  it('takes over the lease of a crashed tab once it expires', async () => {
    const store = memoryStore();
    const time = clock();
    // A tab wrote a lease and died without releasing or renewing it.
    store.setItem(
      'arcclash.v1.lease.x',
      JSON.stringify({ owner: 'dead', nonce: 'n', expiresAt: 5_000 }),
    );
    const b = leaseLocks(store, { ownerId: 'b', ...time, ttlMs: 5_000 });

    const ran = await b('x', () => Promise.resolve(time.now()));

    expect(ran).toBeGreaterThanOrEqual(5_000);
  });

  it('does not take over a live lease and times out', async () => {
    const store = memoryStore();
    const time = clock();
    store.setItem(
      'arcclash.v1.lease.x',
      JSON.stringify({ owner: 'a', nonce: 'n', expiresAt: 1e12 }),
    );
    const b = leaseLocks(store, { ownerId: 'b', ...time });

    await expect(b('x', () => Promise.resolve(), { timeoutMs: 1_000 })).rejects.toBeInstanceOf(
      LockTimeoutError,
    );
  });

  it('backs off when another tab overwrote its lease during the settle wait (lost race)', async () => {
    const store = memoryStore();
    let now = 0;
    const waits: (() => void)[] = [];
    const sleep = (ms: number) => {
      now += ms;
      return new Promise<void>((resolve) => waits.push(resolve));
    };
    const a = leaseLocks(store, { ownerId: 'a', now: () => now, sleep });
    const status = { ran: false };
    const pending = a('x', () => {
      status.ran = true;
      return Promise.resolve();
    });

    // a saw the lease free and wrote it; before a verifies, another tab that also saw it free
    // writes its own lease (localStorage has no compare-and-swap).
    await vi.waitFor(() => {
      expect(waits).toHaveLength(1);
    });
    const other = JSON.stringify({ owner: 'b', nonce: 'n', expiresAt: 1e12 });
    store.setItem('arcclash.v1.lease.x', other);
    waits.shift()?.();

    // a notices it lost, does not run, and leaves the winner's lease alone.
    await vi.waitFor(() => {
      expect(waits).toHaveLength(1);
    });
    expect(status.ran).toBe(false);
    expect(store.getItem('arcclash.v1.lease.x')).toBe(other);

    // The winner releases; a acquires on a later attempt.
    store.removeItem('arcclash.v1.lease.x');
    while (!status.ran) {
      waits.shift()?.();
      await Promise.resolve();
    }
    await pending;
    expect(store.keys()).toEqual([]);
  });
});

describe('defaultLocks', () => {
  it('prefers Web Locks and falls back to the lease without them', async () => {
    const manager = fakeLockManager();
    const request = vi.spyOn(manager, 'request');
    vi.stubGlobal('navigator', { locks: manager });
    await defaultLocks(memoryStore())('x', () => Promise.resolve());
    expect(request).toHaveBeenCalledTimes(1);

    vi.stubGlobal('navigator', {});
    const store = memoryStore();
    await defaultLocks(store)('x', () => {
      expect(store.keys()).toEqual(['arcclash.v1.lease.x']);
      return Promise.resolve();
    });
  });
});
