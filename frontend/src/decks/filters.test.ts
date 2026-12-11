import { describe, expect, it } from 'vitest';

import { testCollection } from '../test/deckFixtures';
import { categoryLabel, filterCharacters, filterMagic, NO_FILTERS, UNIVERSAL } from './filters';

const none = new Set<string>();

describe('collection filters', () => {
  it('searches card and ability names, case-insensitively', () => {
    expect(
      filterCharacters(
        testCollection.characters,
        { ...NO_FILTERS, query: 'ninja tester 3' },
        none,
      ).map((c) => c.id),
    ).toEqual(['ninja_test_3']);
    expect(
      filterCharacters(
        testCollection.characters,
        { ...NO_FILTERS, query: 'MAGE TRICK 4' },
        none,
      ).map((c) => c.id),
    ).toEqual(['mage_test_4']);
  });

  it('combines faction, category, effect and minimum stat filters', () => {
    const result = filterCharacters(
      testCollection.characters,
      { ...NO_FILTERS, factions: ['Pirate', 'Knight'], category: 'battle-order', minDefense: 7 },
      none,
    );
    expect(result.length).toBeGreaterThan(0);
    for (const c of result) {
      expect(['Pirate', 'Knight']).toContain(c.faction);
      expect(c.abilityCategories).toContain('battle-order');
      expect(c.defense).toBeGreaterThanOrEqual(7);
    }
  });

  it.each(['attack', 'defense', 'speed', 'total'] as const)(
    'sorts by %s, highest first, then name',
    (sort) => {
      const result = filterCharacters(testCollection.characters, { ...NO_FILTERS, sort }, none);
      for (let i = 1; i < result.length; i++) {
        const [a, b] = [result[i - 1]!, result[i]!];
        expect(
          a[sort] > b[sort] || (a[sort] === b[sort] && a.name.localeCompare(b.name) <= 0),
        ).toBe(true);
      }
    },
  );

  it('separates cards in the deck from available ones', () => {
    const inDeck = new Set(['ninja_test_1', 'test_boost']);
    expect(
      filterCharacters(
        testCollection.characters,
        { ...NO_FILTERS, membership: 'in-deck' },
        inDeck,
      ).map((c) => c.id),
    ).toEqual(['ninja_test_1']);
    expect(
      filterCharacters(
        testCollection.characters,
        { ...NO_FILTERS, membership: 'available' },
        inDeck,
      ),
    ).toHaveLength(31);
    expect(
      filterMagic(testCollection.magic, { ...NO_FILTERS, membership: 'in-deck' }, inDeck).map(
        (m) => m.id,
      ),
    ).toEqual(['test_boost']);
  });

  it('filters magic by faction eligibility, universal included', () => {
    const universal = filterMagic(
      testCollection.magic,
      { ...NO_FILTERS, factions: [UNIVERSAL] },
      none,
    );
    expect(universal.every((m) => m.faction == null)).toBe(true);
    expect(
      filterMagic(testCollection.magic, { ...NO_FILTERS, factions: ['Mage'] }, none).map(
        (m) => m.id,
      ),
    ).toEqual(['test_mage_art']);
    expect(
      filterMagic(testCollection.magic, { ...NO_FILTERS, effectKind: 'STAT_STEAL' }, none).map(
        (m) => m.id,
      ),
    ).toEqual(['test_grab']);
  });

  it('labels categories readably', () => {
    expect(categoryLabel('stat-manipulation')).toBe('Stat manipulation');
    expect(categoryLabel('STAT_STEAL')).toBe('Stat steal');
  });
});
