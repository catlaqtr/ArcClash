package com.arcclash.backend.game.v3.model;

/** Which stat values a stat comparison reads. */
public enum StatBasis {
    /** The printed stats of the card. */
    BASE,
    /** The values after the additive phase, the floor and the transformations (checkpoint AFTER_STATS or later). */
    CURRENT
}
