import { describe, expect, it } from 'vitest';

import { testCollection, validate } from '../test/deckFixtures';
import { deckProblemSummary, findingText } from './findings';

const ready = testCollection.readyMadeDeck;

describe("deck findings in the player's words", () => {
  it('names the cards a finding points at', () => {
    const deck = {
      characterIds: [...ready.characterIds.slice(0, 20), 'ninja_test_1'],
      magicIds: [...ready.magicIds.slice(0, 7), 'ghost_magic'],
    };
    const texts = validate({ ruleset: testCollection.ruleset, ...deck }).errors.map((f) =>
      findingText(f, deck, testCollection),
    );
    expect(texts).toEqual([
      'Ninja Tester 1 is in the deck more than once. A deck holds each card once.',
      'ghost_magic is not a card of Test decks. Remove it to use this deck.',
    ]);
  });

  it('states the deck sizes from the collection', () => {
    const deck = { characterIds: ['ninja_test_1'], magicIds: [] };
    const texts = validate({ ruleset: testCollection.ruleset, ...deck }).errors.map((f) =>
      findingText(f, deck, testCollection),
    );
    expect(texts).toEqual([
      'A deck needs exactly 21 characters; this one has 1.',
      'A deck needs exactly 8 magic cards; this one has 0.',
    ]);
  });

  it('explains faction magic and falls back to the server text for unknown codes', () => {
    const deck = { characterIds: ['ninja_test_1', 'ninja_test_2'], magicIds: ['test_pirate_art'] };
    expect(
      findingText(
        { code: 'FACTION_MAGIC_UNUSABLE', path: 'magicIds[0]', message: 'x' },
        deck,
        testCollection,
      ),
    ).toBe('Test Pirate Art can be used only by Pirate fighters, and this deck has none.');
    expect(
      findingText(
        { code: 'FACTION_MAGIC_RARE', path: 'magicIds[0]', message: 'x' },
        { ...deck, magicIds: ['test_ninja_art'] },
        testCollection,
      ),
    ).toBe(
      'Test Ninja Art can be used only by Ninja fighters, and this deck has only 2: it is usable only in sets where you draft one.',
    );
    expect(
      findingText(
        { code: 'SOMETHING_NEW', path: 'deck', message: 'server text' },
        deck,
        testCollection,
      ),
    ).toBe('server text');
    expect(deckProblemSummary('UNKNOWN_CARD')).toBe('it lists a card this ruleset does not have');
  });
});
