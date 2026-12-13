import { describe, expect, it } from 'vitest';

import { testCollection } from '../test/deckFixtures';
import {
  addCard,
  changedMagic,
  describeChanges,
  duplicateIds,
  hasRoom,
  isComplete,
  removeCard,
  unknownIds,
} from './deckModel';

const rules = testCollection.deckRules;
const empty = { characterIds: [], magicIds: [] };

describe('deck model', () => {
  it('never adds a card twice', () => {
    const once = addCard(empty, 'character', 'ninja_test_1', rules);
    const twice = addCard(once, 'character', 'ninja_test_1', rules);
    expect(twice).toBe(once);
    expect(twice.characterIds).toEqual(['ninja_test_1']);
  });

  it('never grows a deck past its sizes', () => {
    const full = testCollection.readyMadeDeck;
    expect(isComplete(full, rules)).toBe(true);
    expect(hasRoom(full, 'character', rules)).toBe(false);
    expect(addCard(full, 'character', 'mage_test_8', rules)).toBe(full);
    expect(addCard(full, 'magic', 'test_spare', rules)).toBe(full);
  });

  it('removes a card and leaves the other list alone', () => {
    const deck = { characterIds: ['a', 'b'], magicIds: ['a'] };
    expect(removeCard(deck, 'character', 'a')).toEqual({ characterIds: ['b'], magicIds: ['a'] });
    expect(removeCard(deck, 'magic', 'zzz')).toBe(deck);
  });

  it('finds unknown and repeated ids', () => {
    expect(
      unknownIds(
        { characterIds: ['ninja_test_1', 'gone'], magicIds: ['test_boost', 'old'] },
        testCollection,
      ),
    ).toEqual(['gone', 'old']);
    expect(duplicateIds(['a', 'b', 'a', 'a', 'c', 'b'])).toEqual(['a', 'b']);
  });

  it('lists the magic of a deck that a target ruleset defines differently', () => {
    const source = {
      magic: [
        { id: 'blade', name: 'Blade', description: 'ATK +3.' },
        { id: 'shield', name: 'Shield', description: 'Protects once.' },
        { id: 'unused', name: 'Unused', description: 'Old.' },
      ],
    };
    const target = {
      magic: [
        { id: 'blade', name: 'Blade', description: 'ATK +3.' },
        { id: 'shield', name: 'Shield', description: 'Protects twice.' },
        { id: 'unused', name: 'Unused', description: 'New.' },
      ],
    };
    const deck = { characterIds: [], magicIds: ['shield', 'blade', 'missing'] };
    const changes = changedMagic(deck, source, target);
    expect(changes).toEqual([
      { id: 'shield', name: 'Shield', before: 'Protects once.', after: 'Protects twice.' },
    ]);
    expect(describeChanges(changes)).toBe('Shield (was: “Protects once.”; now: “Protects twice.”)');
    expect(changedMagic(deck, source, source)).toEqual([]);
  });
});
