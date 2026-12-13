package com.arcclash.backend.game.v3.cpu.ladder;

import java.util.Arrays;
import java.util.Optional;

/**
 * The six personalities of expansion specification 12.2: weight profiles over the same scoring. A
 * personality changes the style, never the difficulty tier.
 */
public enum CpuPersonality {
    AGGRESSIVE("aggressive", "Aggressive", "Prefers Attack stance, high-ATK fighters, offensive magic and "
            + "events that raise attack; plays its strongest fighters early."),
    DEFENSIVE("defensive", "Defensive", "Prefers Defense stance, sturdy fighters, protection and negation; "
            + "keeps magic for the duels that decide the set and avoids risky events."),
    TACTICAL("tactical", "Tactical", "Reads you: trusts its prediction of your stance and fighter, values "
            + "answer cards and chooses events for the match-up."),
    COMBO("combo", "Combo Specialist", "Builds rosters for tiers, partnerships, pairs and chains, orders its "
            + "fighters to complete them and values amplification."),
    GAMBLER("gambler", "Gambler", "Seeks variance: high-risk events, random effects and bold stance guesses; "
            + "less predictable than the others."),
    ADAPTIVE("adaptive", "Adaptive", "Starts balanced and shifts towards whatever counters the habits you have "
            + "revealed: your favourite stance, your magic use.");

    private final String id;
    private final String displayName;
    private final String description;

    CpuPersonality(String id, String displayName, String description) {
        this.id = id;
        this.displayName = displayName;
        this.description = description;
    }

    public String id() {
        return id;
    }

    public String displayName() {
        return displayName;
    }

    public String description() {
        return description;
    }

    public PersonalityProfile profile() {
        return PersonalityProfile.of(this);
    }

    public static Optional<CpuPersonality> fromId(String id) {
        return Arrays.stream(values()).filter(p -> p.id.equals(id)).findFirst();
    }
}
