package com.arcclash.backend.game.rules;

import java.util.Objects;

/**
 * A player's command broke a game rule. Thrown only for violations a player can cause; programming
 * errors keep using {@link IllegalArgumentException} / {@link IllegalStateException}.
 */
public class GameRuleException extends RuntimeException {

    private final RuleViolation violation;

    public GameRuleException(RuleViolation violation) {
        super(Objects.requireNonNull(violation, "violation").message());
        this.violation = violation;
    }

    public RuleViolation violation() {
        return violation;
    }
}
