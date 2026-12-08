package com.arcclash.backend.game.v3.model;

/** A comparison of two integers in a condition. */
public enum Comparison {
    AT_LEAST,
    AT_MOST,
    EXACTLY,
    MORE_THAN,
    LESS_THAN;

    public boolean test(int value, int other) {
        return switch (this) {
            case AT_LEAST -> value >= other;
            case AT_MOST -> value <= other;
            case EXACTLY -> value == other;
            case MORE_THAN -> value > other;
            case LESS_THAN -> value < other;
        };
    }
}
