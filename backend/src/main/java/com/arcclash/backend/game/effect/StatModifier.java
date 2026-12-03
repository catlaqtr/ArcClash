package com.arcclash.backend.game.effect;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stat;

import java.util.Objects;

/**
 * Additive change to one stat of the target fighter (e.g. +3 ATK, -2 SPD). All additive
 * modifiers to a stat are summed before the stat is floored at 0.
 */
public record StatModifier(EffectSource source, PlayerSide target, Stat stat, int amount) implements DuelEffect {

    public StatModifier {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        Objects.requireNonNull(stat, "stat");
    }

    @Override
    public boolean isHarmful() {
        return amount < 0;
    }
}
