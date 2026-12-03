import { randomBytes, randomId } from './idempotency';
import { PREFIX, readJson, type KeyValueStore } from './storage';

/** Runs `task` while holding the named cross-tab lock. */
export type LockRunner = <T>(
  name: string,
  task: () => Promise<T>,
  options?: { readonly timeoutMs?: number },
) => Promise<T>;

export class LockTimeoutError extends Error {
  constructor() {
    super('Another tab is still working on this. Try again in a moment.');
    this.name = 'LockTimeoutError';
  }
}

const DEFAULT_TIMEOUT_MS = 20_000;

/**
 * Primary mechanism: the Web Locks API. The browser grants an exclusive lock to one tab of the
 * origin at a time and releases it automatically when the holding tab closes or crashes, so a
 * dead tab can never block creation. Available in current browsers in secure contexts (which
 * include http://localhost).
 */
export function webLocks(locks: LockManager): LockRunner {
  return async <T>(
    name: string,
    task: () => Promise<T>,
    options?: { readonly timeoutMs?: number },
  ): Promise<T> => {
    const controller = new AbortController();
    const timer = setTimeout(() => {
      controller.abort();
    }, options?.timeoutMs ?? DEFAULT_TIMEOUT_MS);
    const status = { granted: false };
    try {
      return await locks.request(name, { mode: 'exclusive', signal: controller.signal }, () => {
        status.granted = true;
        clearTimeout(timer);
        return task();
      });
    } catch (error) {
      if (!status.granted && controller.signal.aborted) {
        throw new LockTimeoutError();
      }
      throw error;
    } finally {
      clearTimeout(timer);
    }
  };
}

const Lease = {
  parse(value: unknown): { owner: string; nonce: string; expiresAt: number } | null {
    if (typeof value !== 'object' || value === null) {
      return null;
    }
    const { owner, nonce, expiresAt } = value as Record<string, unknown>;
    return typeof owner === 'string' && typeof nonce === 'string' && typeof expiresAt === 'number'
      ? { owner, nonce, expiresAt }
      : null;
  },
};

export interface LeaseOptions {
  readonly ownerId?: string;
  readonly now?: () => number;
  readonly sleep?: (ms: number) => Promise<void>;
  /** How long a lease lives without renewal; a crashed tab's lease expires after this. */
  readonly ttlMs?: number;
  /** Wait after writing before checking that the write survived. */
  readonly settleMs?: number;
  readonly retryMs?: number;
}

const realSleep = (ms: number) => new Promise<void>((resolve) => setTimeout(resolve, ms));

/**
 * Fallback for browsers or insecure origins without Web Locks: a lease in localStorage.
 *
 * <strong>Best effort, not atomic.</strong> localStorage has no compare-and-swap, so two tabs can
 * both see the lease free and both write it. The write-wait-verify step narrows that window to
 * near-simultaneous attempts; it cannot close it. Nothing relies on this lock for correctness:
 * creation retries reuse one idempotency key, every issued token is kept as its own candidate,
 * and the server decides which token is valid. The worst outcome of a lost race is a second
 * match, never a lost or leaked credential. A crashed holder's lease expires after `ttlMs`; a live
 * holder renews it.
 */
export function leaseLocks(store: KeyValueStore, options: LeaseOptions = {}): LockRunner {
  const ownerId = options.ownerId ?? randomId();
  const now = options.now ?? Date.now;
  const sleep = options.sleep ?? realSleep;
  const ttlMs = options.ttlMs ?? 8_000;
  const settleMs = options.settleMs ?? 50;
  const retryMs = options.retryMs ?? 150;

  const jitter = () => (randomBytes(1)[0] ?? 0) % Math.max(1, Math.floor(retryMs / 2));

  return async <T>(
    name: string,
    task: () => Promise<T>,
    lockOptions?: { readonly timeoutMs?: number },
  ): Promise<T> => {
    const key = `${PREFIX}lease.${name}`;
    const deadline = now() + (lockOptions?.timeoutMs ?? DEFAULT_TIMEOUT_MS);
    const nonce = randomId();
    const ours = () => {
      const lease = Lease.parse(readJson(store, key));
      return lease !== null && lease.owner === ownerId && lease.nonce === nonce;
    };
    const write = () => {
      store.setItem(key, JSON.stringify({ owner: ownerId, nonce, expiresAt: now() + ttlMs }));
    };

    for (;;) {
      const lease = Lease.parse(readJson(store, key));
      if (lease === null || lease.expiresAt <= now()) {
        write();
        await sleep(settleMs);
        if (ours()) {
          break;
        }
      }
      if (now() >= deadline) {
        throw new LockTimeoutError();
      }
      await sleep(retryMs + jitter());
    }

    const heartbeat = setInterval(
      () => {
        if (ours()) {
          write();
        }
      },
      Math.max(1, Math.floor(ttlMs / 3)),
    );
    try {
      return await task();
    } finally {
      clearInterval(heartbeat);
      if (ours()) {
        store.removeItem(key);
      }
    }
  };
}

/** Web Locks where available, otherwise the localStorage lease. */
export function defaultLocks(store: KeyValueStore): LockRunner {
  const locks = (globalThis.navigator as Navigator | undefined)?.locks;
  return locks !== undefined && typeof locks.request === 'function'
    ? webLocks(locks)
    : leaseLocks(store);
}
