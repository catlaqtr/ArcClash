package com.arcclash.backend.game.v3.model;

import java.util.Objects;

/**
 * An integer effect amount, optionally scaled (expansion specification 6.5): {@code base + perUnit
 * × count}, where the count is read from the subject's point of view when the clause triggers. The
 * game structure bounds every count (at most 4 or 5), so amounts stay small.
 *
 * @param faction for {@link Scale#OWN_ROSTER_FACTION_COUNT} only: the faction counted, or
 *                {@code null} for the faction of the own committed fighter
 */
public record Amount(int base, int perUnit, Scale scale, String faction) {

    /** What a scaled amount counts. */
    public enum Scale {
        NONE,
        OWN_WINS,
        OWN_DEFEATS,
        OPPONENT_WINS,
        /** The duel number minus one: the duels already played in this set. */
        DUELS_PLAYED,
        OWN_ROSTER_FACTION_COUNT,
        OWN_DISTINCT_FACTIONS
    }

    public Amount {
        Objects.requireNonNull(scale, "scale");
        if (scale == Scale.NONE && perUnit != 0) {
            throw new IllegalArgumentException("an unscaled amount has no per-unit value");
        }
        if (scale != Scale.OWN_ROSTER_FACTION_COUNT && faction != null) {
            throw new IllegalArgumentException("only a roster faction count names a faction");
        }
        if (faction != null && faction.isBlank()) {
            throw new IllegalArgumentException("faction must not be blank");
        }
    }

    public static Amount of(int value) {
        return new Amount(value, 0, Scale.NONE, null);
    }

    public boolean isScaled() {
        return scale != Scale.NONE;
    }

    /** The amount for the clause's subject. */
    public int evaluate(ConditionView view) {
        return base + perUnit * count(view);
    }

    private int count(ConditionView view) {
        return switch (scale) {
            case NONE -> 0;
            case OWN_WINS -> view.ownWins();
            case OWN_DEFEATS -> (int) view.ownHistory().stream().filter(e -> e.result() == DuelResult.LOST).count();
            case OPPONENT_WINS -> view.opponentWins();
            case DUELS_PLAYED -> view.duelNumber() - 1;
            case OWN_ROSTER_FACTION_COUNT -> {
                String wanted = faction == null ? view.ownFaction() : faction;
                yield (int) view.ownRosterFactions().stream().filter(wanted::equals).count();
            }
            case OWN_DISTINCT_FACTIONS -> (int) view.ownRosterFactions().stream().distinct().count();
        };
    }

    /** The largest absolute value this amount can take (counts are at most 5). */
    public int maximumMagnitude() {
        return Math.abs(base) + Math.abs(perUnit) * 5;
    }
}
