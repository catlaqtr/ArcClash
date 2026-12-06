package com.arcclash.backend.game.v3.content;

/**
 * The declared strength of a character's ability and the stat total the approved guideline pairs
 * with it (expansion specification 5.2): weak 21–22, moderate 19–20, strong 17–18, exceptional
 * 15–16. The validator warns when a total does not match.
 */
public enum AbilityStrength {
    WEAK(21, 22), MODERATE(19, 20), STRONG(17, 18), EXCEPTIONAL(15, 16);

    private final int minimumTotal;
    private final int maximumTotal;

    AbilityStrength(int minimumTotal, int maximumTotal) {
        this.minimumTotal = minimumTotal;
        this.maximumTotal = maximumTotal;
    }

    public boolean matches(int statTotal) {
        return statTotal >= minimumTotal && statTotal <= maximumTotal;
    }

    public int minimumTotal() {
        return minimumTotal;
    }

    public int maximumTotal() {
        return maximumTotal;
    }
}
