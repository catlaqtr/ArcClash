import { z } from 'zod';

import type { Collection } from '../api/deckSchemas';
import { duplicateIds, isComplete, unknownIds } from './deckModel';
import { cleanName, DECK_NAME_MAX, MAX_IDS, type NewDeck, type SavedDeck } from './deckStore';

/*
 * The versioned deck export (E6 plan D10): a deck's name, its ruleset and its card ids, and
 * nothing else. It never holds a participant token, an idempotency key or any match data.
 */

export const DECK_FILE_FORMAT = 'arcclash-deck';
export const DECK_FILE_VERSION = 1;
/** Imports larger than this are refused before parsing. */
export const MAX_IMPORT_BYTES = 64 * 1024;

const IdSchema = z.string().min(1).max(80);

const DeckFileSchema = z
  .object({
    format: z.literal(DECK_FILE_FORMAT),
    version: z.literal(DECK_FILE_VERSION),
    name: z.string().max(200),
    ruleset: z
      .object({ version: z.string().min(1).max(40), contentHash: z.string().max(64).nullable() })
      .strict(),
    characterIds: z.array(IdSchema).max(MAX_IDS),
    magicIds: z.array(IdSchema).max(MAX_IDS),
  })
  .strict();

export type DeckFile = z.infer<typeof DeckFileSchema>;

/** The export of a saved deck: exactly the fields of {@link DeckFile}, as readable JSON. */
export function exportDeck(deck: SavedDeck): string {
  const file: DeckFile = {
    format: DECK_FILE_FORMAT,
    version: DECK_FILE_VERSION,
    name: deck.name,
    ruleset: { version: deck.rulesetVersion, contentHash: deck.contentHash },
    characterIds: [...deck.characterIds],
    magicIds: [...deck.magicIds],
  };
  return `${JSON.stringify(file, null, 2)}\n`;
}

/** A safe download name such as `four-banners.arcclash-deck.json`. */
export function exportFileName(name: string): string {
  const slug = name
    .toLowerCase()
    .replace(/[^a-z0-9]+/g, '-')
    .replace(/^-+|-+$/g, '')
    .slice(0, DECK_NAME_MAX);
  return `${slug === '' ? 'deck' : slug}.${DECK_FILE_FORMAT}.json`;
}

export type ParsedImport =
  | { readonly ok: true; readonly file: DeckFile }
  | { readonly ok: false; readonly errors: readonly string[] };

/**
 * Reads an export: bounded size, valid JSON, the known format and version, no repeated card.
 * Whether the cards exist is checked against the ruleset's collection ({@link checkImport}).
 */
export function parseDeckFile(text: string): ParsedImport {
  if (new TextEncoder().encode(text).length > MAX_IMPORT_BYTES) {
    return { ok: false, errors: ['The file is too large to be a deck export.'] };
  }
  if (text.trim() === '') {
    return { ok: false, errors: ['The file is empty.'] };
  }
  let json: unknown;
  try {
    json = JSON.parse(text);
  } catch {
    return { ok: false, errors: ['The file is not a deck export: it is not valid JSON.'] };
  }
  const header = z.object({ format: z.unknown(), version: z.unknown() }).safeParse(json);
  if (!header.success || header.data.format !== DECK_FILE_FORMAT) {
    return { ok: false, errors: ['The file is not an ArcClash deck export.'] };
  }
  if (header.data.version !== DECK_FILE_VERSION) {
    return {
      ok: false,
      errors: [
        typeof header.data.version === 'number' && header.data.version > DECK_FILE_VERSION
          ? 'This deck was exported by a newer version of ArcClash.'
          : 'The deck export has an unknown version.',
      ],
    };
  }
  const parsed = DeckFileSchema.safeParse(json);
  if (!parsed.success) {
    return {
      ok: false,
      errors: ['The deck export is damaged: it has missing, extra or malformed fields.'],
    };
  }
  const repeated = [
    ...duplicateIds(parsed.data.characterIds),
    ...duplicateIds(parsed.data.magicIds),
  ];
  if (repeated.length > 0) {
    return {
      ok: false,
      errors: [`The deck lists a card more than once: ${repeated.join(', ')}.`],
    };
  }
  return { ok: true, file: parsed.data };
}

export type CheckedImport =
  | { readonly ok: true; readonly deck: NewDeck; readonly notices: readonly string[] }
  | { readonly ok: false; readonly errors: readonly string[] };

/**
 * Checks a parsed export against the collection of its ruleset (`null` when this server does not
 * offer that ruleset). Unknown cards are refused; an incomplete deck is kept as a draft; a deck
 * from another content version is imported unchanged with a notice (spec 16.2).
 */
export function checkImport(file: DeckFile, collection: Collection | null): CheckedImport {
  if (collection === null) {
    return {
      ok: false,
      errors: [
        `This deck was built for "${file.ruleset.version}", which this server does not offer for custom decks.`,
      ],
    };
  }
  const unknown = unknownIds(file, collection);
  if (unknown.length > 0) {
    return {
      ok: false,
      errors: [
        `The deck lists ${String(unknown.length)} card${unknown.length === 1 ? '' : 's'} that ${collection.label} does not have: ${unknown.join(', ')}.`,
      ],
    };
  }
  const notices: string[] = [];
  if (file.ruleset.contentHash !== null && file.ruleset.contentHash !== collection.contentHash) {
    notices.push(
      'The cards changed since this deck was exported. It was imported unchanged; check it before playing.',
    );
  }
  if (!isComplete(file, collection.deckRules)) {
    notices.push(
      `The deck is incomplete (${String(file.characterIds.length)}/${String(collection.deckRules.characters)} characters, ${String(file.magicIds.length)}/${String(collection.deckRules.magic)} magic) and was saved as a draft.`,
    );
  }
  return {
    ok: true,
    notices,
    deck: {
      name: cleanName(file.name),
      rulesetVersion: collection.ruleset,
      contentHash: collection.contentHash,
      characterIds: file.characterIds,
      magicIds: file.magicIds,
    },
  };
}
