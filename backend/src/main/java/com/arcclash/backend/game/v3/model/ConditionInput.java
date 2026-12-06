package com.arcclash.backend.game.v3.model;

/**
 * What a leaf condition reads. Used by the validator (checkpoint consistency, duel-wide event rules)
 * and by the Q-25 check, which may only decide from the public event and the player's own
 * submission. There is deliberately no input for the opponent's private roster, draft, magic
 * selection or deck, nor for random outcomes: such conditions cannot be expressed.
 */
public enum ConditionInput {
    /** Nothing (ALWAYS). */
    NOTHING,
    /** The public active event. */
    EVENT,
    /** The public duel number. */
    DUEL,
    /** The subject's own committed fighter, submitted stance and committed magic. */
    OWN_SUBMISSION,
    /** The subject's own drafted roster. */
    OWN_ROSTER,
    /** The subject's own resolved duels of this set. */
    OWN_HISTORY,
    /** The current set score. */
    SCORE,
    /** The opponent's revealed fighter, stance and magic, and its resolved duels. */
    OPPONENT_REVEALED,
    /** Current stat values (after the stat phases). */
    CURRENT_STATS,
    /** Final stances and who counters (after the stance phase). */
    FINAL_STANCES
}
