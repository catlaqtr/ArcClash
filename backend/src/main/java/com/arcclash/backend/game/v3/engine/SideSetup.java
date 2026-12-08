package com.arcclash.backend.game.v3.engine;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SourceKind;

import java.util.List;
import java.util.Objects;

/**
 * One side's revealed commitment and the context its conditions may read.
 *
 * @param fighter         the committed fighter (its ability, if any, is a candidate source)
 * @param stance          the submitted stance
 * @param magic           the committed magic card, or {@code null}
 * @param synergies       the side's applicable roster and battle-order synergy sources (decided by
 *                        the synergy rules, E3)
 * @param rosterFactions  the factions of the side's five drafted fighters, consumed ones included
 * @param history         the side's resolved duels of this set, oldest first
 * @param wins            the side's duel wins in this set
 */
public record SideSetup(CharacterCard fighter, Stance stance, SourceDefinition magic, List<SourceDefinition> synergies,
                        List<String> rosterFactions, List<HistoryEntry> history, int wins) {
    public SideSetup {
        Objects.requireNonNull(fighter, "fighter");
        Objects.requireNonNull(stance, "stance");
        if (magic != null && magic.kind() != SourceKind.MAGIC) {
            throw new IllegalArgumentException("committed magic must be a magic source");
        }
        synergies = List.copyOf(synergies);
        if (synergies.stream().anyMatch(s -> s.kind() != SourceKind.ROSTER_SYNERGY
                && s.kind() != SourceKind.BATTLE_ORDER_SYNERGY)) {
            throw new IllegalArgumentException("synergies must be synergy sources");
        }
        if (fighter.ability() != null && fighter.ability().kind() != SourceKind.CHARACTER_ABILITY) {
            throw new IllegalArgumentException("an ability must be a character-ability source");
        }
        rosterFactions = List.copyOf(rosterFactions);
        history = List.copyOf(history);
        if (wins < 0) {
            throw new IllegalArgumentException("wins must not be negative");
        }
    }

    /** A side with no synergies, no history and no wins, its roster only the committed fighter's faction. */
    public static SideSetup simple(CharacterCard fighter, Stance stance, SourceDefinition magic) {
        return new SideSetup(fighter, stance, magic, List.of(), List.of(fighter.faction()), List.of(), 0);
    }
}
