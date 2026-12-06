package com.arcclash.backend.game.v3.model;

import java.util.Objects;

/**
 * Whom an effect applies to. Abilities, magic and synergies use {@code SELF} and {@code OPPONENT},
 * relative to their controller. Event clauses are evaluated once for each fighter as subject and use
 * {@code ALL_FIGHTERS} (the subject fighter) or {@code FACTION_FIGHTERS} (the subject fighter if it
 * belongs to the faction).
 */
public record Target(Kind kind, String faction) {

    public enum Kind {
        SELF, OPPONENT, ALL_FIGHTERS, FACTION_FIGHTERS
    }

    public static final Target SELF = new Target(Kind.SELF, null);
    public static final Target OPPONENT = new Target(Kind.OPPONENT, null);
    public static final Target ALL_FIGHTERS = new Target(Kind.ALL_FIGHTERS, null);

    public Target {
        Objects.requireNonNull(kind, "kind");
        if ((kind == Kind.FACTION_FIGHTERS) != (faction != null)) {
            throw new IllegalArgumentException("only FACTION_FIGHTERS names a faction, and it must");
        }
        if (faction != null && faction.isBlank()) {
            throw new IllegalArgumentException("faction must not be blank");
        }
    }

    public static Target factionFighters(String faction) {
        return new Target(Kind.FACTION_FIGHTERS, faction);
    }

    /** Whether this target is valid for an event (true) or for a controlled source (false). */
    public boolean isEventTarget() {
        return kind == Kind.ALL_FIGHTERS || kind == Kind.FACTION_FIGHTERS;
    }
}
