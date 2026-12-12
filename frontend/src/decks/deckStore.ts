import { z } from 'zod';

import { randomId } from '../session/idempotency';
import { PREFIX, type KeyValueStore } from '../session/storage';

/** Every saved deck of this browser (spec 4.4, Q-18): decks live here until accounts exist. */
export const DECKS_KEY = `${PREFIX}decks`;
/** Stored deck data that could not be read is moved here, never deleted. */
export const UNREADABLE_DECKS_KEY = `${PREFIX}decks-unreadable`;
export const DECK_NAME_MAX = 40;
export const MAX_DECKS = 100;
/** The server's bound per id list (64) and id length (80); stored decks never exceed them. */
export const MAX_IDS = 64;
const MAX_ID_LENGTH = 80;

const IdSchema = z.string().min(1).max(MAX_ID_LENGTH);

const SavedDeckSchema = z.object({
  id: z.string().min(1).max(64),
  name: z.string().max(DECK_NAME_MAX),
  rulesetVersion: z.string().min(1).max(40),
  /** The ruleset's content hash when the deck was last edited; a change is worth a notice. */
  contentHash: z.string().max(64).nullable(),
  characterIds: z.array(IdSchema).max(MAX_IDS),
  magicIds: z.array(IdSchema).max(MAX_IDS),
  createdAt: z.number(),
  updatedAt: z.number(),
});

const StoredDecksSchema = z.object({ version: z.literal(1), decks: z.array(z.unknown()) });

export type SavedDeck = z.infer<typeof SavedDeckSchema>;

export interface NewDeck {
  readonly name: string;
  readonly rulesetVersion: string;
  readonly contentHash: string | null;
  readonly characterIds: readonly string[];
  readonly magicIds: readonly string[];
}

export type DeckChanges = Partial<
  Pick<SavedDeck, 'name' | 'contentHash' | 'characterIds' | 'magicIds'>
>;

/**
 * Why the last change could not be kept: the deck limit, a deck no longer stored (deleted in
 * another tab, say), or storage that is full or switched off.
 */
export type DeckStoreFailure = 'limit' | 'missing' | 'storage';

/** The player's words for a {@link DeckStoreFailure}. */
export function storeFailureText(failure: DeckStoreFailure | null): string {
  switch (failure) {
    case 'limit':
      return `This browser already holds the most decks it can keep (${String(MAX_DECKS)}). Delete one first.`;
    case 'missing':
      return 'This deck is no longer saved in this browser; it may have been deleted in another tab.';
    default:
      return 'This browser could not save the change: its storage is full or switched off. Export your decks to keep a copy.';
  }
}

/** Trims a name to the stored length; an empty name becomes "Untitled deck". */
export function cleanName(name: string): string {
  const trimmed = name.replace(/\s+/g, ' ').trim().slice(0, DECK_NAME_MAX);
  return trimmed === '' ? 'Untitled deck' : trimmed;
}

/**
 * The browser's deck storage. It holds card ids and names only, never a token or key. A deck is
 * stored exactly as the player left it: a later ruleset change never alters it (spec 16.2); the
 * builder re-validates it with the server instead.
 */
export class DeckStore {
  private readonly store: KeyValueStore;
  private readonly now: () => number;
  private readonly newId: () => string;
  private readonly listeners = new Set<() => void>();
  /** Why the last create, update or remove returned nothing; null after a success. */
  lastFailure: DeckStoreFailure | null = null;

  constructor(store: KeyValueStore, now: () => number = Date.now, newId: () => string = randomId) {
    this.store = store;
    this.now = now;
    this.newId = newId;
    this.repair();
  }

  /** The raw stored value: a cheap, stable snapshot for React's external-store hook. */
  snapshot(): string | null {
    return this.store.getItem(DECKS_KEY);
  }

  subscribe(listener: () => void): () => void {
    this.listeners.add(listener);
    return () => {
      this.listeners.delete(listener);
    };
  }

  /** Every readable deck, most recently edited first. Unreadable data is moved aside first. */
  list(): SavedDeck[] {
    return [...this.read()].sort((a, b) => b.updatedAt - a.updatedAt || a.id.localeCompare(b.id));
  }

  get(id: string): SavedDeck | null {
    return this.read().find((d) => d.id === id) ?? null;
  }

  /** Whether some stored deck data could not be read and was kept aside. */
  hasUnreadable(): boolean {
    return this.store.keys().some((key) => key.startsWith(UNREADABLE_DECKS_KEY));
  }

  create(deck: NewDeck): SavedDeck | null {
    const decks = this.read();
    if (decks.length >= MAX_DECKS) {
      this.lastFailure = 'limit';
      return null;
    }
    const time = this.now();
    const saved: SavedDeck = {
      id: this.newId(),
      name: cleanName(deck.name),
      rulesetVersion: deck.rulesetVersion,
      contentHash: deck.contentHash,
      characterIds: [...deck.characterIds].slice(0, MAX_IDS),
      magicIds: [...deck.magicIds].slice(0, MAX_IDS),
      createdAt: time,
      updatedAt: time,
    };
    return this.write([...decks, saved]) ? saved : null;
  }

  update(id: string, changes: DeckChanges): SavedDeck | null {
    const decks = this.read();
    const index = decks.findIndex((d) => d.id === id);
    const current = decks[index];
    if (current === undefined) {
      this.lastFailure = 'missing';
      return null;
    }
    const updated: SavedDeck = {
      ...current,
      ...changes,
      name: changes.name === undefined ? current.name : cleanName(changes.name),
      characterIds: (changes.characterIds ?? current.characterIds).slice(0, MAX_IDS),
      magicIds: (changes.magicIds ?? current.magicIds).slice(0, MAX_IDS),
      updatedAt: this.now(),
    };
    const next = [...decks];
    next[index] = updated;
    return this.write(next) ? updated : null;
  }

  duplicate(id: string): SavedDeck | null {
    const source = this.get(id);
    if (source === null) {
      this.lastFailure = 'missing';
      return null;
    }
    const suffix = ' (copy)';
    return this.create({
      ...source,
      name: source.name.slice(0, DECK_NAME_MAX - suffix.length) + suffix,
    });
  }

  /**
   * A new deck with the same cards for another ruleset, named after it. The original deck is never
   * changed (spec 16.2); the caller first checks that the target has every card
   * ({@link unknownIds}), and the builder re-validates the copy with the server.
   */
  copyToRuleset(
    id: string,
    target: {
      readonly rulesetVersion: string;
      readonly contentHash: string | null;
      readonly name: string;
    },
  ): SavedDeck | null {
    const source = this.get(id);
    if (source === null) {
      this.lastFailure = 'missing';
      return null;
    }
    const suffix = ` (${target.name})`.slice(0, DECK_NAME_MAX - 1);
    return this.create({
      ...source,
      rulesetVersion: target.rulesetVersion,
      contentHash: target.contentHash,
      name: source.name.slice(0, DECK_NAME_MAX - suffix.length) + suffix,
    });
  }

  /** False when storage refused the change (the deck is still there). */
  remove(id: string): boolean {
    return this.write(this.read().filter((d) => d.id !== id));
  }

  /**
   * Moves stored data that cannot be read aside ({@link UNREADABLE_DECKS_KEY}) and keeps every
   * readable deck. Runs at start-up and before each write, never while rendering.
   */
  repair(): void {
    const raw = this.store.getItem(DECKS_KEY);
    if (raw === null) {
      return;
    }
    const parsed = parse(raw);
    if (parsed === null) {
      this.keepAside(raw);
      this.store.removeItem(DECKS_KEY);
      return;
    }
    if (parsed.unreadable.length > 0) {
      this.keepAside(JSON.stringify({ version: 1, decks: parsed.unreadable }));
      this.store.setItem(DECKS_KEY, JSON.stringify({ version: 1, decks: parsed.decks }));
    }
  }

  private read(): SavedDeck[] {
    const raw = this.store.getItem(DECKS_KEY);
    return raw === null ? [] : (parse(raw)?.decks ?? []);
  }

  private keepAside(raw: string): void {
    const key =
      this.store.getItem(UNREADABLE_DECKS_KEY) === null
        ? UNREADABLE_DECKS_KEY
        : `${UNREADABLE_DECKS_KEY}.${String(this.now())}`;
    this.store.setItem(key, raw);
  }

  /**
   * Stores the list and reads it back: storage that is full or switched off drops a write without
   * an error, and a change must never look saved when it is not. Returns whether it was kept.
   */
  private write(decks: readonly SavedDeck[]): boolean {
    this.repair();
    const value = JSON.stringify({ version: 1, decks });
    this.store.setItem(DECKS_KEY, value);
    const kept = this.store.getItem(DECKS_KEY) === value;
    this.lastFailure = kept ? null : 'storage';
    this.listeners.forEach((listener) => {
      listener();
    });
    return kept;
  }
}

/** The readable decks and the unreadable entries of a stored value, or null if it is not a deck list. */
function parse(raw: string): { decks: SavedDeck[]; unreadable: unknown[] } | null {
  let json: unknown;
  try {
    json = JSON.parse(raw);
  } catch {
    return null;
  }
  const stored = StoredDecksSchema.safeParse(json);
  if (!stored.success) {
    return null;
  }
  const decks: SavedDeck[] = [];
  const unreadable: unknown[] = [];
  const ids = new Set<string>();
  for (const entry of stored.data.decks) {
    const deck = SavedDeckSchema.safeParse(entry);
    if (deck.success && !ids.has(deck.data.id)) {
      ids.add(deck.data.id);
      decks.push(deck.data);
    } else {
      unreadable.push(entry);
    }
  }
  return { decks, unreadable };
}
