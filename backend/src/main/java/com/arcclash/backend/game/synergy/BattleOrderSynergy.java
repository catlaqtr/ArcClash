package com.arcclash.backend.game.synergy;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.effect.PrintedEffect;

import java.util.List;
import java.util.Objects;

/**
 * A battle-order synergy (design section 5.3, LOCKED concept; values PROVISIONAL): applies when
 * the player's <em>own</em> previously played fighter in this set belongs to {@code fromFaction}
 * and the committed fighter to {@code toFaction}, whether the previous fighter won or lost
 * (decision D4). There is none in the first duel of a set.
 */
public record BattleOrderSynergy(String id, String name, String fromFaction, String toFaction,
                                 List<PrintedEffect> effects) {
    public BattleOrderSynergy {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("synergy id must not be blank");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("synergy name must not be blank");
        }
        if (fromFaction == null || fromFaction.isBlank() || toFaction == null || toFaction.isBlank()) {
            throw new IllegalArgumentException("synergy factions must not be blank");
        }
        if (effects == null || effects.isEmpty() || effects.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("a synergy needs at least one effect");
        }
        effects = List.copyOf(effects);
    }

    public boolean appliesTo(CharacterDefinition previousOwnFighter, CharacterDefinition fighter) {
        return isTriggeredBy(previousOwnFighter) && fighter.getFactions().contains(toFaction);
    }

    /** Whether the owner's previous fighter makes this synergy available to a next fighter of {@code toFaction}. */
    public boolean isTriggeredBy(CharacterDefinition previousOwnFighter) {
        return previousOwnFighter != null && previousOwnFighter.getFactions().contains(fromFaction);
    }
}
