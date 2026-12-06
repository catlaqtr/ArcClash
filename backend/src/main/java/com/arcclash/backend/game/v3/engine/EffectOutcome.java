package com.arcclash.backend.game.v3.engine;

/** What finally happened to one triggered effect (every one ends in exactly one outcome). */
public enum EffectOutcome {
    /** Applied (possibly changing nothing, for example a zero amount). */
    APPLIED,
    /** Negated by a protection charge. */
    NEGATED,
    /** An opposing stance change negated by a stance lock. */
    BLOCKED_BY_LOCK,
    /** Turned on its controller's fighter; the redirected effect has its own record. */
    REDIRECTED,
    /** Had no effect by rule (for example a second multiplication of one fighter stat). */
    WITHOUT_EFFECT
}
