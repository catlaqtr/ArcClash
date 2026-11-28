package com.arcclash.backend.game.duel;

/**
 * The three secret stances (LOCKED). Each stance counts its matching stat a second time
 * and counters exactly one other stance: Attack beats Speed, Speed beats Defense,
 * Defense beats Attack. A mirror match is not a counter.
 */
public enum Stance {
    ATTACK,
    DEFENSE,
    SPEED;

    /** The stat this stance adds to Duel Power a second time. */
    public Stat matchingStat() {
        return switch (this) {
            case ATTACK -> Stat.ATTACK;
            case DEFENSE -> Stat.DEFENSE;
            case SPEED -> Stat.SPEED;
        };
    }

    /** True if this stance counters the opponent's (final) stance. */
    public boolean counters(Stance opponent) {
        return switch (this) {
            case ATTACK -> opponent == SPEED;
            case DEFENSE -> opponent == ATTACK;
            case SPEED -> opponent == DEFENSE;
        };
    }
}
