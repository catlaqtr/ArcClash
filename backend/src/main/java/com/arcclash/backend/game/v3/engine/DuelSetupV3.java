package com.arcclash.backend.game.v3.engine;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SourceKind;

import java.util.Objects;

/**
 * Everything one contract-v3 duel resolves from: the counter bonus of the ruleset, the public
 * active event, both revealed sides, the duel number and the tie-priority holder.
 */
public record DuelSetupV3(int counterBonus, SourceDefinition event, SideSetup playerOne, SideSetup playerTwo,
                          int duelNumber, PlayerSide priorityHolder) {
    public DuelSetupV3 {
        if (counterBonus < 0) {
            throw new IllegalArgumentException("counter bonus must not be negative");
        }
        Objects.requireNonNull(event, "event");
        if (event.kind() != SourceKind.EVENT) {
            throw new IllegalArgumentException("the active event must be an event source");
        }
        Objects.requireNonNull(playerOne, "playerOne");
        Objects.requireNonNull(playerTwo, "playerTwo");
        if (duelNumber < 1) {
            throw new IllegalArgumentException("duel numbers start at 1");
        }
        Objects.requireNonNull(priorityHolder, "priorityHolder");
    }

    public SideSetup side(PlayerSide side) {
        return side == PlayerSide.PLAYER_ONE ? playerOne : playerTwo;
    }

    /** The same duel with the seats exchanged (for fairness tests and simulations). */
    public DuelSetupV3 seatsSwapped() {
        return new DuelSetupV3(counterBonus, event, playerTwo, playerOne, duelNumber, priorityHolder.opponent());
    }
}
