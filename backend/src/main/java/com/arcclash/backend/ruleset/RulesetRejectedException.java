package com.arcclash.backend.ruleset;

/** Content that may not be stored or used as asked. Never shown to players (development and operator use). */
public class RulesetRejectedException extends RuntimeException {
    public RulesetRejectedException(String message) {
        super(message);
    }
}
