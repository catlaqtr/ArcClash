package com.arcclash.backend.game.v3.engine;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.TieBreak;

import java.util.List;
import java.util.Objects;

/**
 * The immutable result of one contract-v3 duel: exactly one winner, both sides' numbers, the
 * ordered log (every random outcome recorded in it) and the effect ledger.
 */
public record ResolutionV3(PlayerSide winner, TieBreak tieBreak, boolean counterCycleReversed,
                           FighterResultV3 playerOne, FighterResultV3 playerTwo, List<StepV3> steps,
                           List<EffectRecord> effects) {
    public ResolutionV3 {
        Objects.requireNonNull(winner, "winner");
        Objects.requireNonNull(tieBreak, "tieBreak");
        Objects.requireNonNull(playerOne, "playerOne");
        Objects.requireNonNull(playerTwo, "playerTwo");
        steps = List.copyOf(steps);
        effects = List.copyOf(effects);
    }

    public FighterResultV3 side(PlayerSide side) {
        return side == PlayerSide.PLAYER_ONE ? playerOne : playerTwo;
    }

    public PlayerSide loser() {
        return winner.opponent();
    }

    /** The random draws in the order they were made. */
    public List<StepV3.RandomOutcome> randomOutcomes() {
        return steps.stream().filter(StepV3.RandomOutcome.class::isInstance).map(StepV3.RandomOutcome.class::cast)
                .toList();
    }
}
