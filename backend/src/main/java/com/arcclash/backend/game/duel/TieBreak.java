package com.arcclash.backend.game.duel;

/** How the duel winner was determined (tie rule is PROVISIONAL, design section 4.3). */
public enum TieBreak {
    /** Higher final Duel Power won outright. */
    NONE,
    /** Duel Power tied; higher final SPD won. */
    FINAL_SPEED,
    /** Duel Power and final SPD tied; the holder of the alternating priority marker won. */
    PRIORITY_MARKER
}
