import { describe, expect, it } from 'vitest';

import { memoryStore } from '../session/storage';
import { DECKS_KEY, DeckStore, UNREADABLE_DECKS_KEY } from './deckStore';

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
});
