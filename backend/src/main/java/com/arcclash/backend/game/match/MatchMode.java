package com.arcclash.backend.game.match;

/** Match formats (LOCKED): Quick Duel is one set; Championship is first to two sets. */
public enum MatchMode {
    QUICK_DUEL(1),
    CHAMPIONSHIP(2);

    private final int setsToWin;

    MatchMode(int setsToWin) {
        this.setsToWin = setsToWin;
    }

    public int setsToWin() {
        return setsToWin;
    }

    /** Largest number of sets the format can require (Quick Duel 1, Championship 3). */
    public int maxSets() {
        return setsToWin * 2 - 1;
    }
}
