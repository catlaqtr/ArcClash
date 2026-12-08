package com.arcclash.backend.game.v3.content;

import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.v3.model.SourceDefinition;

import java.util.Objects;

/**
 * A character of a contract-v3 ruleset: exactly one faction (Q-2), printed stats, the declared
 * ability strength and its ability (a {@code CHARACTER_ABILITY} source), if any. Content rules
 * (ranges, totals, component limit) are checked by the {@link ContentValidator}.
 */
public record CharacterCard(String id, String name, String faction, CharacterStats stats, AbilityStrength strength,
                            SourceDefinition ability) {
    public CharacterCard {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("character id must not be blank");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("character name must not be blank");
        }
        if (faction == null || faction.isBlank()) {
            throw new IllegalArgumentException("character faction must not be blank");
        }
        Objects.requireNonNull(stats, "stats");
        Objects.requireNonNull(strength, "strength");
    }
}
