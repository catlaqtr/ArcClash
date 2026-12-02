package com.arcclash.backend.game.effect;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stat;

import java.util.Objects;

/**
 * A transformation that swaps two of the target fighter's <em>current</em> stats (decision D8).
 * It applies after every additive modifier has been summed and floored, so buffs and debuffs move
 * with the swapped value; it never reads the catalog values.
 */
public record StatSwap(EffectSource source, PlayerSide target, Stat first, Stat second) implements DuelEffect {
    public StatSwap {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        Objects.requireNonNull(first, "first");
        Objects.requireNonNull(second, "second");
        if (first == second) {
            throw new IllegalArgumentException("a swap needs two different stats");
        }
    }

    @Override
    public boolean isHarmful() {
        return true;
    }
}
