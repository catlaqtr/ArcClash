package com.arcclash.backend.game.v3.cpu.ladder;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * A pinned strategy id of the contract-v3 CPU ladder: {@code cpu2-<difficulty>-<personality>}, for
 * example {@code cpu2-expert-tactical} (expansion specification 12.4). The generation token
 * {@code cpu2} names the behaviour: a changed behaviour gets a new generation, and matches keep the
 * one they pinned.
 */
public record LadderStrategyId(CpuDifficulty difficulty, CpuPersonality personality) {
    public static final String GENERATION = "cpu2";

    public LadderStrategyId {
        Objects.requireNonNull(difficulty, "difficulty");
        Objects.requireNonNull(personality, "personality");
    }

    public String id() {
        return GENERATION + "-" + difficulty.id() + "-" + personality.id();
    }

    @Override
    public String toString() {
        return id();
    }

    public static Optional<LadderStrategyId> parse(String id) {
        if (id == null) {
            return Optional.empty();
        }
        String[] parts = id.split("-", -1);
        if (parts.length != 3 || !GENERATION.equals(parts[0])) {
            return Optional.empty();
        }
        Optional<CpuDifficulty> difficulty = CpuDifficulty.fromId(parts[1]);
        Optional<CpuPersonality> personality = CpuPersonality.fromId(parts[2]);
        if (difficulty.isEmpty() || personality.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(new LadderStrategyId(difficulty.get(), personality.get()));
    }

    /** All 30 ids, by difficulty then personality. */
    public static List<LadderStrategyId> all() {
        List<LadderStrategyId> ids = new ArrayList<>();
        for (CpuDifficulty difficulty : CpuDifficulty.values()) {
            for (CpuPersonality personality : CpuPersonality.values()) {
                ids.add(new LadderStrategyId(difficulty, personality));
            }
        }
        return List.copyOf(ids);
    }
}
