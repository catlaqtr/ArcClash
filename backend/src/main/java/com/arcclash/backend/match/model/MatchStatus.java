package com.arcclash.backend.match.model;

/**
 * Persisted lifecycle phase of a match. Each active phase is a point where the server waits for
 * the human participant; all CPU actions and transient steps (duel resolution, scoring, set
 * completion) happen inside the transaction of the command that makes them due.
 */
public enum MatchStatus {
    /** Created before V6; cannot be resumed by the gameplay API. */
    LEGACY,
    /** Waiting for the human's draft pick (the current offer is already stored). */
    DRAFTING,
    /** Waiting for the human to select 2 of 8 magic cards. */
    MAGIC_SELECTION,
    /** The human lost a non-final duel and must choose the next event from the stored offer. */
    EVENT_SELECTION,
    /** The event is public and the CPU has committed; waiting for the human's submission. */
    AWAITING_DUEL_SUBMISSION,
    /** Terminal: the match has a winner. */
    MATCH_COMPLETE;

    public boolean isActive() {
        return this != LEGACY && this != MATCH_COMPLETE;
    }
}
