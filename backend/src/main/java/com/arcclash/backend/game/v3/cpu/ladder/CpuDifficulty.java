package com.arcclash.backend.game.v3.cpu.ladder;

import java.util.Arrays;
import java.util.Locale;
import java.util.Optional;

/**
 * The five difficulties of expansion specification 12.2. A difficulty is better reasoning over the
 * same information, never a bonus, an extra resource, hidden information or another rule (12.1).
 */
public enum CpuDifficulty {
    BEGINNER("Beginner", "Mostly random legal choices with light preferences: decent stats, a fitting stance, "
            + "magic now and then, events at random."),
    EASY("Easy", "Plays its strongest fighter for the moment: greedy about its own Duel Power, ignores what you "
            + "might do and spends magic whenever it helps."),
    NORMAL("Normal", "Weighs every legal choice against plausible opponents: knows the counter cycle, the event, "
            + "abilities, magic and synergies, drafts for synergies and times its magic."),
    HARD("Hard", "Models you from what you have revealed: your stance habits and likely fighters. Tests its "
            + "options with the real duel rules, plans battle-order pairs and chains and manages magic for the set."),
    EXPERT("Expert", "Hard, plus it looks ahead over the rest of the set: it imagines rosters you could hold, plays "
            + "the remaining duels out, mixes its stances so it cannot be read, and plays to win the set.");

    private final String displayName;
    private final String description;

    CpuDifficulty(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    /** The lower-case id used in strategy ids and the API. */
    public String id() {
        return name().toLowerCase(Locale.ROOT);
    }

    public String displayName() {
        return displayName;
    }

    public String description() {
        return description;
    }

    public static Optional<CpuDifficulty> fromId(String id) {
        return Arrays.stream(values()).filter(d -> d.id().equals(id)).findFirst();
    }
}
