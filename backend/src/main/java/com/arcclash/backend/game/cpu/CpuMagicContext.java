package com.arcclash.backend.game.cpu;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;

import java.util.List;

/**
 * CPU-private magic-selection information.
 *
 * @param magicDeck the CPU's own 8 magic cards
 * @param roster    the CPU's own drafted roster for this set
 */
public record CpuMagicContext(List<MagicCardDefinition> magicDeck, List<CharacterDefinition> roster) {
    public CpuMagicContext {
        magicDeck = List.copyOf(magicDeck);
        roster = List.copyOf(roster);
        if (magicDeck.size() < 2) {
            throw new IllegalArgumentException("magic deck must contain at least 2 cards");
        }
    }
}
