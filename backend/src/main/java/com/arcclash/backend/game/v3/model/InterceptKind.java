package com.arcclash.backend.game.v3.model;

/**
 * The families of harmful effects a protection or redirection can intercept (its "kinds"). A
 * protection with all kinds behaves like today's Spell Shield.
 */
public enum InterceptKind {
    /** Additive stat reductions (STAT_CHANGE, MULTI_STAT_CHANGE). */
    STAT,
    /** Direct Duel Power reductions. */
    POWER,
    /** Swap, convert, multiply, steal and equalize. */
    TRANSFORMATION,
    /** Forced and random stance changes. */
    STANCE,
    /** Counter-bonus cancellation and reductions. */
    COUNTER
}
