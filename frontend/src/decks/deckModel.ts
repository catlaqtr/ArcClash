import type { Collection, DeckIds } from '../api/deckSchemas';

export type CardKind = 'character' | 'magic';

/** The deck sizes the server serves with the collection (spec 4.1: 21 characters, 8 magic). */
export type DeckRules = Collection['deckRules'];

const listOf = (kind: CardKind): keyof DeckIds =>
  kind === 'character' ? 'characterIds' : 'magicIds';

const limitOf = (kind: CardKind, rules: DeckRules): number =>
  kind === 'character' ? rules.characters : rules.magic;

export function hasCard(deck: DeckIds, kind: CardKind, id: string): boolean {
  return deck[listOf(kind)].includes(id);
}

/** Whether another card of this kind fits: a deck never holds more than its size. */
export function hasRoom(deck: DeckIds, kind: CardKind, rules: DeckRules): boolean {
  return deck[listOf(kind)].length < limitOf(kind, rules);
}

/**
 * Adds a card unless it is already in the deck (no duplicates, spec 4.1) or the deck is full.
 * Returns the same object when nothing changed.
 */
export function addCard(deck: DeckIds, kind: CardKind, id: string, rules: DeckRules): DeckIds {
  if (hasCard(deck, kind, id) || !hasRoom(deck, kind, rules)) {
    return deck;
  }
  const key = listOf(kind);
  return { ...deck, [key]: [...deck[key], id] };
}

export function removeCard(deck: DeckIds, kind: CardKind, id: string): DeckIds {
  const key = listOf(kind);
  if (!deck[key].includes(id)) {
    return deck;
  }
  return { ...deck, [key]: deck[key].filter((card) => card !== id) };
}

/** Whether the deck has exactly its sizes; only the server says whether it is valid. */
export function isComplete(deck: DeckIds, rules: DeckRules): boolean {
  return deck.characterIds.length === rules.characters && deck.magicIds.length === rules.magic;
}

/** The card lists of a collection or of a development pack: enough to know which ids exist. */
export interface CardIds {
  readonly characters: readonly { readonly id: string }[];
  readonly magic: readonly { readonly id: string }[];
}

/**
 * Card ids the collection does not have (retired by a later ruleset, or never part of it). A deck
 * is copied to another ruleset only when the target has every card.
 */
export function unknownIds(deck: DeckIds, collection: CardIds): string[] {
  const characters = new Set(collection.characters.map((c) => c.id));
  const magic = new Set(collection.magic.map((m) => m.id));
  return [
    ...deck.characterIds.filter((id) => !characters.has(id)),
    ...deck.magicIds.filter((id) => !magic.has(id)),
  ];
}

/** A magic card's name and rules text, as a collection or a development pack serves them. */
export interface MagicTexts {
  readonly magic: readonly {
    readonly id: string;
    readonly name: string;
    readonly description: string;
  }[];
}

/** A magic card of the deck whose name or rules text differs in the target ruleset. */
export interface MagicChange {
  readonly id: string;
  readonly name: string;
  readonly before: string;
  readonly after: string;
}

/**
 * The deck's magic cards that the target ruleset defines differently (a retained universal card
 * adjusted by a later wave), in deck order. A copy keeps the ids, so these changes must be shown
 * to the player before and after copying; the original deck and its ruleset stay as they are.
 */
export function changedMagic(deck: DeckIds, source: MagicTexts, target: MagicTexts): MagicChange[] {
  const before = new Map(source.magic.map((m) => [m.id, m]));
  const after = new Map(target.magic.map((m) => [m.id, m]));
  return deck.magicIds.flatMap((id) => {
    const old = before.get(id);
    const now = after.get(id);
    if (old === undefined || now === undefined) {
      return [];
    }
    return old.name === now.name && old.description === now.description
      ? []
      : [{ id, name: now.name, before: old.description, after: now.description }];
  });
}

/** "Flame Blade (was: “…”; now: “…”)", joined for a message. */
export function describeChanges(changes: readonly MagicChange[]): string {
  return changes.map((c) => `${c.name} (was: “${c.before}”; now: “${c.after}”)`).join('; ');
}

/** Repeated ids in a list (an imported or hand-edited deck; the builder never adds one). */
export function duplicateIds(ids: readonly string[]): string[] {
  const seen = new Set<string>();
  const repeated = new Set<string>();
  for (const id of ids) {
    if (seen.has(id)) {
      repeated.add(id);
    }
    seen.add(id);
  }
  return [...repeated];
}
