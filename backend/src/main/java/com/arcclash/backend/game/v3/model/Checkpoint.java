package com.arcclash.backend.game.v3.model;

/**
 * When a clause's condition is evaluated (expansion specification 6.2, 7.2). Each clause is
 * evaluated exactly once, at its checkpoint, and may only produce effects of later phases.
 */
public enum Checkpoint {
    /** After both commitments are revealed, before any effect applies (R2–R4). */
    REVEAL,
    /** After additive changes, the floor and the transformations (CP1, before the stance phase). */
    AFTER_STATS,
    /** After the stance phase (CP2, before the counter rules). */
    AFTER_STANCES
}
