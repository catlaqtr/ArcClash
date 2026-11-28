package com.arcclash.backend.game.duel;

import java.util.List;
import java.util.Objects;

/**
 * Authoritative outcome of one duel: exactly one winner, both fighters' final numbers and the
 * ordered explanation log.
 */
public record DuelResolution(
        PlayerSide winner,
        TieBreak tieBreak,
        FighterResolution playerOne,
        FighterResolution playerTwo,
        List<DuelStep> steps
) {
    public DuelResolution {
        Objects.requireNonNull(winner, "winner");
        Objects.requireNonNull(tieBreak, "tieBreak");
        Objects.requireNonNull(playerOne, "playerOne");
        Objects.requireNonNull(playerTwo, "playerTwo");
        steps = List.copyOf(steps);
    }

    public PlayerSide loser() {
        return winner.opponent();
    }

    public FighterResolution fighter(PlayerSide side) {
        return side == PlayerSide.PLAYER_ONE ? playerOne : playerTwo;
    }
}
