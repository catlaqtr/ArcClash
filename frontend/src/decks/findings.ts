import type { Collection, DeckIds, DeckValidation } from '../api/deckSchemas';

export type Finding = DeckValidation['errors'][number];

/** The card a finding's path (`characterIds[3]`, `magicIds[0]`) points at, if any. */
function cardAt(finding: Finding, deck: DeckIds): string | undefined {
  const match = /^(characterIds|magicIds)\[(\d+)\]$/.exec(finding.path);
  if (match === null) {
    return undefined;
  }
  const list = match[1] === 'characterIds' ? deck.characterIds : deck.magicIds;
  return list[Number(match[2])];
}

/**
 * A server finding (spec 4.2) in the player's words, with card names. The server decides every
 * finding; this only phrases the known codes and falls back to the server's own text.
 */
export function findingText(finding: Finding, deck: DeckIds, collection: Collection): string {
  const id = cardAt(finding, deck);
  const character = collection.characters.find((c) => c.id === id);
  const magic = collection.magic.find((m) => m.id === id);
  const name = character?.name ?? magic?.name ?? id ?? 'A card';
  const rules = collection.deckRules;
  const ofFaction = (faction: string) =>
    deck.characterIds.filter(
      (c) => collection.characters.find((x) => x.id === c)?.faction === faction,
    ).length;
  switch (finding.code) {
    case 'DECK_SIZE':
      return finding.path === 'magicIds'
        ? `A deck needs exactly ${String(rules.magic)} magic cards; this one has ${String(deck.magicIds.length)}.`
        : `A deck needs exactly ${String(rules.characters)} characters; this one has ${String(deck.characterIds.length)}.`;
    case 'DUPLICATE_CARD':
      return `${name} is in the deck more than once. A deck holds each card once.`;
    case 'UNKNOWN_CARD':
      return `${id ?? 'A card'} is not a card of ${collection.label}. Remove it to use this deck.`;
    case 'FACTION_MAGIC_UNUSABLE':
      return magic?.faction == null
        ? finding.message
        : `${name} can be used only by ${magic.faction} fighters, and this deck has none.`;
    case 'FACTION_MAGIC_RARE':
      return magic?.faction == null
        ? finding.message
        : `${name} can be used only by ${magic.faction} fighters, and this deck has only ${String(ofFaction(magic.faction))}: it is usable only in sets where you draft one.`;
    case 'FEW_UNIVERSAL_MAGIC':
      return 'Fewer than two universal magic cards: most of your magic depends on drafting fighters of the right faction.';
    default:
      return finding.message;
  }
}

/** Why a saved deck cannot start a match, without card names (the main menu). */
export function deckProblemSummary(code: string): string {
  switch (code) {
    case 'DECK_SIZE':
      return 'it does not have exactly the deck sizes yet';
    case 'DUPLICATE_CARD':
      return 'it lists a card more than once';
    case 'UNKNOWN_CARD':
      return 'it lists a card this ruleset does not have';
    default:
      return 'the server does not accept it';
  }
}
