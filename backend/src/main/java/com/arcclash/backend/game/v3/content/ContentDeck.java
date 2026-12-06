package com.arcclash.backend.game.v3.content;

import java.util.List;
import java.util.Objects;

/**
 * A deck of a contract-v3 ruleset: card ids only (21 characters and 8 magic, no duplicates,
 * checked by {@link ContentValidator#validateDeck}). Stored in format 3 together with the content
 * hash of its ruleset (ADR-0006).
 */
public record ContentDeck(List<String> characterIds, List<String> magicIds) {
    public static final int CHARACTERS = 21;
    public static final int MAGIC = 8;

    public ContentDeck {
        if (characterIds == null || characterIds.stream().anyMatch(Objects::isNull)
                || magicIds == null || magicIds.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("deck ids must not be null");
        }
        characterIds = List.copyOf(characterIds);
        magicIds = List.copyOf(magicIds);
    }
}
