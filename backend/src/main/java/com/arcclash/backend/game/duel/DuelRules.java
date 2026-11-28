package com.arcclash.backend.game.duel;

/**
 * Numeric duel rules that are expected to change through balance testing.
 *
 * @param counterBonus Duel Power granted to a fighter whose final stance counters the
 *                     opponent's final stance
 */
public record DuelRules(int counterBonus) {

    /** First-prototype values: +4 counter bonus (PROVISIONAL, design section 4.2). */
    public static final DuelRules PROTOTYPE = new DuelRules(4);

    public DuelRules {
        if (counterBonus < 0) {
            throw new IllegalArgumentException("counterBonus cannot be negative");
        }
    }
}
