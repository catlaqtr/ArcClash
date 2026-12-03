package com.arcclash.backend.game.deck;

import com.arcclash.backend.game.character.CharacterCatalog;
import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.character.DraftSystem;
import com.arcclash.backend.game.magic.MagicCardCatalog;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.magic.MagicSelection;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * A personal deck (LOCKED): exactly 21 character cards and 8 magic cards, one copy of each
 * (duplicates are an open design question; the prototype forbids them). Matches snapshot the
 * deck at creation.
 */
public record Deck(List<CharacterDefinition> characters, List<MagicCardDefinition> magic) {

    public Deck {
        if (characters == null || characters.size() != DraftSystem.DECK_SIZE) {
            throw new IllegalArgumentException("a deck must contain exactly " + DraftSystem.DECK_SIZE + " characters");
        }
        if (magic == null || magic.size() != MagicSelection.MAGIC_DECK_SIZE) {
            throw new IllegalArgumentException("a deck must contain exactly " + MagicSelection.MAGIC_DECK_SIZE
                    + " magic cards");
        }
        Set<String> characterIds = new HashSet<>();
        characters.forEach(character -> {
            if (character == null || !characterIds.add(character.getId())) {
                throw new IllegalArgumentException("deck contains a missing or duplicate character");
            }
        });
        Set<String> magicIds = new HashSet<>();
        magic.forEach(card -> {
            if (card == null || !magicIds.add(card.getId())) {
                throw new IllegalArgumentException("deck contains a missing or duplicate magic card");
            }
        });
        characters = List.copyOf(characters);
        magic = List.copyOf(magic);
    }

    /** The starter deck of ruleset prototype-1 (fixed forever; matches pin their deck at creation). */
    public static Deck starter() {
        return new Deck(new CharacterCatalog().getStarterDeck(), new MagicCardCatalog().getStarterDeck());
    }

    /** The revised starter deck of ruleset prototype-2: same characters, revised magic (D1). */
    public static Deck revisedStarter() {
        return new Deck(new CharacterCatalog().getStarterDeck(), new MagicCardCatalog().getRevisedStarterDeck());
    }

    public CharacterDefinition character(String id) {
        return characters.stream().filter(c -> c.getId().equals(id)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("character is not in the deck"));
    }

    public MagicCardDefinition magicCard(String id) {
        return magic.stream().filter(m -> m.getId().equals(id)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("magic card is not in the deck"));
    }
}
