package com.arcclash.backend.game.effect;

import com.arcclash.backend.game.duel.PlayerSide;

import java.util.Objects;

/**
 * Explicit change to the target fighter's final Duel Power, applied after the stance-counter
 * bonus. Distinct from stat changes: it is not doubled by the stance.
 */
public record DirectPowerModifier(EffectSource source, PlayerSide target, int amount) implements DuelEffect {

    public DirectPowerModifier {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
    }

    @Override
    public boolean isHarmful() {
        return amount < 0;
    }
}
