package com.arcclash.backend.game.effect;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;

import java.util.Objects;

/** Sets the target fighter's current stance. The final stance decides the doubled stat and counters. */
public record ForcedStance(EffectSource source, PlayerSide target, Stance stance) implements DuelEffect {
    public ForcedStance {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        Objects.requireNonNull(stance, "stance");
    }

    @Override
    public boolean isHarmful() {
        return true;
    }
}
