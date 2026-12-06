package com.arcclash.backend.game.v3.model;

import java.util.List;
import java.util.Objects;

/**
 * One clause of a source: a checkpoint, a condition and an ordered list of effects (each an effect
 * component). Evaluated exactly once per duel, at its checkpoint.
 */
public record Clause(Checkpoint checkpoint, Condition condition, List<EffectSpec> effects) {
    public Clause {
        Objects.requireNonNull(checkpoint, "checkpoint");
        Objects.requireNonNull(condition, "condition");
        if (effects == null || effects.isEmpty() || effects.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("a clause needs at least one effect");
        }
        effects = List.copyOf(effects);
    }

    public static Clause always(EffectSpec... effects) {
        return new Clause(Checkpoint.REVEAL, Condition.ALWAYS, List.of(effects));
    }
}
