package com.arcclash.backend.simulation;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.duel.DuelResolution;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Transcript of one simulated Quick Duel: everything the metrics need, nothing more. It is kept
 * only while its seed is being measured.
 */
record MatchRecord(BySide<String> strategies, BySide<String> worlds, PlayerSide initialPriorityHolder,
                   BySide<SeatRecord> seats, List<DuelRecord> duels, PlayerSide winner) {

    MatchRecord {
        duels = List.copyOf(duels);
    }

    /** A value for each seat. */
    record BySide<T>(T playerOne, T playerTwo) {
        BySide {
            Objects.requireNonNull(playerOne, "playerOne");
            Objects.requireNonNull(playerTwo, "playerTwo");
        }

        T get(PlayerSide side) {
            return side == PlayerSide.PLAYER_ONE ? playerOne : playerTwo;
        }
    }

    /** One seat's private draft and magic selection. */
    record SeatRecord(List<List<CharacterDefinition>> offers, List<CharacterDefinition> picks,
                      List<MagicCardDefinition> magic) {
        SeatRecord {
            offers = offers.stream().map(List::copyOf).toList();
            picks = List.copyOf(picks);
            magic = List.copyOf(magic);
        }
    }

    /** One side's secret commitment for a duel. */
    record Commitment(CharacterDefinition fighter, Stance stance, MagicCardDefinition magic) {
        Commitment {
            Objects.requireNonNull(fighter, "fighter");
            Objects.requireNonNull(stance, "stance");
        }
    }

    /**
     * One resolved duel.
     *
     * @param eventChooser   the previous duel's loser who chose the event, or {@code null} for the
     *                       random first event
     * @param priorityHolder holder of the tie-priority marker for this duel
     * @param winsBefore     each side's duel wins before this duel
     */
    record DuelRecord(int duelNumber, BattlefieldEventDefinition event, PlayerSide eventChooser,
                      PlayerSide priorityHolder, BySide<Commitment> commitments, BySide<Integer> winsBefore,
                      DuelResolution resolution, Counterfactuals counterfactuals) {
    }

    /**
     * The same duel re-resolved with one group of effects removed (same fighters, stances, priority
     * holder and recorded randomness). An entry is {@code null} when the group had no effect to
     * remove.
     *
     * @param withoutEvent     without the battlefield event
     * @param withoutMagic     without the side's committed magic card
     * @param withoutSynergies without the side's roster and battle-order synergies
     * @param withoutOwn       without every effect the side controls (synergies, abilities, magic)
     * @param withoutEachSynergy per side: for each of its active synergies (by display name), the duel
     *                           without only that synergy
     */
    record Counterfactuals(DuelResolution withoutEvent, BySideNullable<DuelResolution> withoutMagic,
                           BySideNullable<DuelResolution> withoutSynergies,
                           BySideNullable<DuelResolution> withoutOwn,
                           BySide<Map<String, DuelResolution>> withoutEachSynergy) {
    }

    /** A possibly absent value for each seat. */
    record BySideNullable<T>(T playerOne, T playerTwo) {
        T get(PlayerSide side) {
            return side == PlayerSide.PLAYER_ONE ? playerOne : playerTwo;
        }
    }
}
