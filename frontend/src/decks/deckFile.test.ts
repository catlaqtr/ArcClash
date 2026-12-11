import { describe, expect, it } from 'vitest';

import { TEST_HASH, TEST_RULESET, testCollection } from '../test/deckFixtures';
import {
  checkImport,
  exportDeck,
  exportFileName,
  MAX_IMPORT_BYTES,
  parseDeckFile,
  type DeckFile,
} from './deckFile';
import type { SavedDeck } from './deckStore';

const saved: SavedDeck = {
  id: 'local-id',
  name: 'Four Banners',
  rulesetVersion: TEST_RULESET,
  contentHash: TEST_HASH,
  characterIds: testCollection.readyMadeDeck.characterIds,
  magicIds: testCollection.readyMadeDeck.magicIds,
  createdAt: 1,
  updatedAt: 2,
};

const fileOf = (changes: Partial<DeckFile>) =>
  JSON.stringify({ ...(JSON.parse(exportDeck(saved)) as DeckFile), ...changes });

function parsed(text: string): DeckFile {
  const result = parseDeckFile(text);
  if (!result.ok) {
    throw new Error(result.errors.join(' '));
  }
  return result.file;
}

describe('deck export and import', () => {
  it('round-trips a deck exactly', () => {
    const file = parsed(exportDeck(saved));
    const checked = checkImport(file, testCollection);
    expect(checked).toEqual({
      ok: true,
      notices: [],
      deck: {
        name: 'Four Banners',
        rulesetVersion: TEST_RULESET,
        contentHash: TEST_HASH,
        characterIds: saved.characterIds,
        magicIds: saved.magicIds,
      },
    });
  });

  it('exports names, ruleset and card ids only: no local id, time, token or key', () => {
    const json = JSON.parse(exportDeck(saved)) as Record<string, unknown>;
    expect(Object.keys(json).sort()).toEqual([
      'characterIds',
      'format',
      'magicIds',
      'name',
      'ruleset',
      'version',
    ]);
    expect(exportDeck(saved)).not.toContain('local-id');
  });

  it('gives the download a safe file name', () => {
    expect(exportFileName('Four Banners!')).toBe('four-banners.arcclash-deck.json');
    expect(exportFileName('../../etc/passwd')).toBe('etc-passwd.arcclash-deck.json');
    expect(exportFileName('???')).toBe('deck.arcclash-deck.json');
  });

  it.each([
    ['', 'The file is empty.'],
    ['{"format": "arcclash-deck",', 'not valid JSON'],
    ['[1, 2, 3]', 'not an ArcClash deck export'],
    ['{"format": "something-else", "version": 1}', 'not an ArcClash deck export'],
  ])('refuses malformed input %#', (text, message) => {
    const result = parseDeckFile(text);
    expect(result.ok).toBe(false);
    expect(result.ok ? '' : result.errors.join(' ')).toContain(message);
  });

  it('refuses unknown versions, extra fields and wrong types', () => {
    expect(parseDeckFile(fileOf({ version: 2 as 1 }))).toMatchObject({
      ok: false,
      errors: ['This deck was exported by a newer version of ArcClash.'],
    });
    expect(
      parseDeckFile(JSON.stringify({ ...JSON.parse(exportDeck(saved)), token: 'secret' })).ok,
    ).toBe(false);
    expect(parseDeckFile(fileOf({ characterIds: 'ninja' as unknown as string[] })).ok).toBe(false);
  });

  it('refuses a file larger than an export can be', () => {
    const result = parseDeckFile(' '.repeat(MAX_IMPORT_BYTES + 1));
    expect(result).toMatchObject({
      ok: false,
      errors: ['The file is too large to be a deck export.'],
    });
  });

  it('refuses duplicate cards', () => {
    const ids = [...saved.characterIds.slice(0, 20), saved.characterIds[0]!];
    expect(parseDeckFile(fileOf({ characterIds: ids }))).toMatchObject({
      ok: false,
      errors: [`The deck lists a card more than once: ${saved.characterIds[0]!}.`],
    });
  });

  it('refuses unknown cards and rulesets the server does not offer', () => {
    const unknown = checkImport(
      parsed(fileOf({ magicIds: ['test_boost', 'retired_magic'] })),
      testCollection,
    );
    expect(unknown).toMatchObject({ ok: false });
    expect(unknown.ok ? '' : unknown.errors[0]).toContain('retired_magic');

    const otherRuleset = checkImport(parsed(exportDeck(saved)), null);
    expect(otherRuleset.ok ? '' : otherRuleset.errors[0]).toContain(TEST_RULESET);
  });

  it('imports an incomplete deck as a draft and notes changed content', () => {
    const checked = checkImport(
      parsed(
        fileOf({
          characterIds: ['ninja_test_1'],
          ruleset: { version: TEST_RULESET, contentHash: 'b'.repeat(64) },
        }),
      ),
      testCollection,
    );
    expect(checked.ok).toBe(true);
    expect(checked.ok ? checked.notices.join(' ') : '').toMatch(/cards changed.*saved as a draft/s);
    expect(checked.ok ? checked.deck.contentHash : '').toBe(TEST_HASH);
  });
});
