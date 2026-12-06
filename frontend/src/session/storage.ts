/**
 * Browser storage for ArcClash's local-development credentials and history (owner decision B2,
 * ADR-0002). Every key starts with {@link PREFIX}, so "forget all" can remove exactly ours.
 *
 * Risk accepted for local development only: any script running on this origin can read
 * localStorage. The app therefore renders no HTML from data, loads no third-party scripts and
 * ships a strict Content Security Policy. Revisit with accounts (Milestone 7).
 */
export const PREFIX = 'arcclash.v1.';

export interface KeyValueStore {
  getItem(key: string): string | null;
  setItem(key: string, value: string): void;
  removeItem(key: string): void;
  keys(): string[];
}

/** Wraps a Web Storage object; storage that is unavailable or full never crashes the app. */
export function webStore(storage: Storage): KeyValueStore {
  return {
    getItem(key) {
      try {
        return storage.getItem(key);
      } catch {
        return null;
      }
    },
    setItem(key, value) {
      try {
        storage.setItem(key, value);
      } catch {
        // Quota exceeded or storage disabled: the session still works until reload.
      }
    },
    removeItem(key) {
      try {
        storage.removeItem(key);
      } catch {
        // Nothing to clean up if storage is unavailable.
      }
    },
    keys() {
      try {
        const result: string[] = [];
        for (let i = 0; i < storage.length; i++) {
          const key = storage.key(i);
          if (key !== null) {
            result.push(key);
          }
        }
        return result;
      } catch {
        return [];
      }
    },
  };
}

export function memoryStore(): KeyValueStore {
  const values = new Map<string, string>();
  return {
    getItem: (key) => values.get(key) ?? null,
    setItem: (key, value) => {
      values.set(key, value);
    },
    removeItem: (key) => {
      values.delete(key);
    },
    keys: () => [...values.keys()],
  };
}

/** localStorage when the browser allows it, otherwise memory (credentials then last one page load). */
export function defaultStore(): KeyValueStore {
  try {
    const storage = globalThis.localStorage;
    const probe = `${PREFIX}probe`;
    storage.setItem(probe, '1');
    storage.removeItem(probe);
    return webStore(storage);
  } catch {
    return memoryStore();
  }
}

export function readJson(store: KeyValueStore, key: string): unknown {
  const raw = store.getItem(key);
  if (raw === null) {
    return undefined;
  }
  try {
    return JSON.parse(raw) as unknown;
  } catch {
    return undefined;
  }
}

/**
 * Removes every ArcClash key (tokens, pending creations, history, replay markers and locks)
 * except the ones in `keep`, such as presentation preferences.
 */
export function forgetEverything(store: KeyValueStore, keep: readonly string[] = []): void {
  for (const key of store.keys()) {
    if (key.startsWith(PREFIX) && !keep.includes(key)) {
      store.removeItem(key);
    }
  }
}
