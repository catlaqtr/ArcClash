import { describe, expect, it } from 'vitest';

import { memoryStore, type KeyValueStore } from '../session/storage';
import { DECKS_KEY, DeckStore, UNREADABLE_DECKS_KEY, storeFailureText } from './deckStore';

const deck = {
  name: 'Four Banners',
  rulesetVersion: 'dev-e5-wave1',
  contentHash: 'h'.repeat(64),
  characterIds: ['a', 'b'],
  magicIds: ['m'],
};

function counter() {
  let n = 0;
  return () => {
    n += 1;
    return n;
  };
}

describe('deck store', () => {
  it('keeps drafts across a reload of the page (a new store on the same storage)', () => {
    const store = memoryStore();
    const first = new DeckStore(store, counter());
    const saved = first.create(deck)!;
    first.update(saved.id, { name: '  Renamed   deck ', characterIds: ['a', 'b', 'c'] });

    const reloaded = new DeckStore(store);
    expect(reloaded.list()).toHaveLength(1);
    expect(reloaded.get(saved.id)).toMatchObject({
      name: 'Renamed deck',
      characterIds: ['a', 'b', 'c'],
      magicIds: ['m'],
      rulesetVersion: 'dev-e5-wave1',
    });
  });

  it('creates, duplicates and deletes several decks, newest edit first', () => {
    const store = new DeckStore(memoryStore(), counter());
    const a = store.create(deck)!;
    const b = store.create({ ...deck, name: '' })!;
    const copy = store.duplicate(a.id)!;

    expect(b.name).toBe('Untitled deck');
    expect(copy.name).toBe('Four Banners (copy)');
    expect(copy.id).not.toBe(a.id);
    expect(copy.characterIds).toEqual(a.characterIds);
    expect(store.list().map((d) => d.id)).toEqual([copy.id, b.id, a.id]);

    store.remove(b.id);
    expect(store.list().map((d) => d.id)).toEqual([copy.id, a.id]);
  });

  it('copies a deck to another ruleset as a new deck and never changes the original', () => {
    const store = new DeckStore(memoryStore(), counter());
    const original = store.create(deck)!;
    const copy = store.copyToRuleset(original.id, {
      rulesetVersion: 'dev-e5-wave2',
      contentHash: 'w'.repeat(64),
      name: 'E5 Wave 2',
    })!;

    expect(copy).toMatchObject({
      name: 'Four Banners (E5 Wave 2)',
      rulesetVersion: 'dev-e5-wave2',
      contentHash: 'w'.repeat(64),
      characterIds: ['a', 'b'],
      magicIds: ['m'],
    });
    expect(copy.id).not.toBe(original.id);
    expect(store.get(original.id)).toEqual(original);
    expect(store.list()).toHaveLength(2);

    const long = store.create({ ...deck, name: 'x'.repeat(40) })!;
    const named = store.copyToRuleset(long.id, {
      rulesetVersion: 'dev-e5-wave2',
      contentHash: null,
      name: 'E5 Wave 2',
    })!;
    expect(named.name).toHaveLength(40);
    expect(named.name.endsWith(' (E5 Wave 2)')).toBe(true);

    expect(
      store.copyToRuleset('gone', { rulesetVersion: 'dev-e5-wave2', contentHash: null, name: 'x' }),
    ).toBeNull();
    expect(store.lastFailure).toBe('missing');
  });

  it('tells subscribers about every change', () => {
    const store = new DeckStore(memoryStore());
    let calls = 0;
    const stop = store.subscribe(() => {
      calls += 1;
    });
    const saved = store.create(deck)!;
    store.update(saved.id, { name: 'x' });
    stop();
    store.remove(saved.id);
    expect(calls).toBe(2);
  });

  it('moves unreadable data aside instead of deleting it, and keeps the readable decks', () => {
    const store = memoryStore();
    const good = new DeckStore(store).create(deck)!;
    const stored = JSON.parse(store.getItem(DECKS_KEY)!) as { decks: unknown[] };
    store.setItem(
      DECKS_KEY,
      JSON.stringify({ version: 1, decks: [...stored.decks, { id: 'broken', name: 42 }] }),
    );

    const reloaded = new DeckStore(store);
    expect(reloaded.list().map((d) => d.id)).toEqual([good.id]);
    expect(reloaded.hasUnreadable()).toBe(true);
    expect(store.getItem(UNREADABLE_DECKS_KEY)).toContain('broken');
  });

  it('moves a value that is not a deck list aside whole', () => {
    const store = memoryStore();
    store.setItem(DECKS_KEY, '{not json');
    const decks = new DeckStore(store);
    expect(decks.list()).toEqual([]);
    expect(store.getItem(UNREADABLE_DECKS_KEY)).toBe('{not json');
    expect(store.getItem(DECKS_KEY)).toBeNull();
  });

  it('stores card ids and names only, never anything else', () => {
    const store = memoryStore();
    new DeckStore(store).create(deck);
    const [saved] = (JSON.parse(store.getItem(DECKS_KEY)!) as { decks: object[] }).decks;
    expect(Object.keys(saved!).sort()).toEqual([
      'characterIds',
      'contentHash',
      'createdAt',
      'id',
      'magicIds',
      'name',
      'rulesetVersion',
      'updatedAt',
    ]);
  });

  it('never reports a change as saved when storage drops it (full or switched off)', () => {
    const inner = memoryStore();
    let full = false;
    // Web storage that is full or disabled drops writes without an error (webStore swallows it).
    const storage: KeyValueStore = {
      ...inner,
      setItem(key, value) {
        if (!full) {
          inner.setItem(key, value);
        }
      },
    };
    const store = new DeckStore(storage);
    const saved = store.create(deck);
    expect(saved).not.toBeNull();
    expect(store.lastFailure).toBeNull();

    full = true;
    expect(store.create(deck)).toBeNull();
    expect(store.lastFailure).toBe('storage');
    expect(store.update(saved?.id ?? '', { name: 'Renamed' })).toBeNull();
    expect(store.remove(saved?.id ?? '')).toBe(false);
    expect(store.list().map((d) => d.name)).toEqual(['Four Banners']);
    expect(storeFailureText(store.lastFailure)).toMatch(/storage is full or switched off/);

    full = false;
    expect(store.update(saved?.id ?? '', { name: 'Renamed' })?.name).toBe('Renamed');
    expect(store.lastFailure).toBeNull();
  });

  it('reports a deck deleted in another tab instead of recreating it', () => {
    const storage = memoryStore();
    const here = new DeckStore(storage);
    const other = new DeckStore(storage);
    const saved = here.create(deck);
    other.remove(saved?.id ?? '');

    expect(here.update(saved?.id ?? '', { characterIds: ['a'] })).toBeNull();
    expect(here.lastFailure).toBe('missing');
    expect(here.duplicate(saved?.id ?? '')).toBeNull();
    expect(here.list()).toEqual([]);
    expect(storeFailureText(here.lastFailure)).toMatch(/another tab/);
  });

  it('keeps edits made in two tabs to different decks (each write rereads the list)', () => {
    const storage = memoryStore();
    const first = new DeckStore(storage);
    const second = new DeckStore(storage);
    const a = first.create({ ...deck, name: 'A' });
    const b = second.create({ ...deck, name: 'B' });
    first.update(a?.id ?? '', { name: 'A2' });
    second.update(b?.id ?? '', { name: 'B2' });

    expect(
      new DeckStore(storage)
        .list()
        .map((d) => d.name)
        .sort(),
    ).toEqual(['A2', 'B2']);
  });
});
