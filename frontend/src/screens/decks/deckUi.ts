import type {
  Collection,
  CollectionCharacter,
  CollectionMagic,
  DeckValidation,
} from '../../api/deckSchemas';
import type { Card } from '../../api/schemas';
import { ALL_FACTION_ORDER } from '../../art/factions';
import type { MagicTone } from '../../art/magicTone';
import { isComplete, type CardKind } from '../../decks/deckModel';
import type { SavedDeck } from '../../decks/deckStore';

/** A collection character in the shape the shared card component draws. */
export function toCard(character: CollectionCharacter): Card {
  return {
    id: character.id,
    name: character.name,
    factions: [character.faction],
    attack: character.attack,
    defense: character.defense,
    speed: character.speed,
    ability: character.ability ?? null,
  };
}

/** Decoration only: the rune colour of a magic card from its category. */
export function magicTone(magic: CollectionMagic): MagicTone {
  switch (magic.category) {
    case 'curse':
      return 'hex';
    case 'protection':
    case 'negation':
      return 'ward';
    case 'stance':
      return 'warp';
    default:
      return 'boon';
  }
}

export function eligibilityText(magic: CollectionMagic): string {
  return magic.faction == null ? 'Universal: any fighter' : `${magic.faction} fighters only`;
}

export interface CardRef {
  readonly kind: CardKind;
  readonly id: string;
}

export const percent = (chance: number) => `${(chance * 100).toFixed(1)}%`;

/** `unchecked`: the server could not be asked about the deck as it is now (offline, say). */
export type DeckState = 'ready' | 'draft' | 'invalid' | 'checking' | 'unchecked';

/** Ready only when the server says the deck is valid; a draft until it has its sizes. */
export function deckState(
  deck: SavedDeck,
  collection: Collection,
  validation: DeckValidation | undefined,
): DeckState {
  if (validation === undefined) {
    return 'checking';
  }
  if (validation.valid) {
    return 'ready';
  }
  const sizeOnly = validation.errors.every((e) => e.code === 'DECK_SIZE');
  return sizeOnly && !isComplete(deck, collection.deckRules) ? 'draft' : 'invalid';
}

export const STATE_LABEL: Record<DeckState, string> = {
  ready: 'Ready to play',
  draft: 'Draft',
  invalid: 'Needs changes',
  checking: 'Checking…',
  unchecked: 'Not checked',
};

/**
 * The ruleset's factions in the app's usual order (Ninja, Pirate, Knight, Mage, then Samurai, Demon,
 * Undead, Beast, then Celestial, Mech, Dragon, Spirit), then any others.
 */
export function orderedFactions(factions: readonly string[]): string[] {
  const known: readonly string[] = ALL_FACTION_ORDER;
  return [
    ...known.filter((f) => factions.includes(f)),
    ...factions.filter((f) => !known.includes(f)),
  ];
}
