package com.arcclash.backend.game.effect;

import com.arcclash.backend.game.duel.PlayerSide;

import java.util.Objects;

/**
 * Changes the target fighter's stance to one of the two stances other than its <em>current</em>
 * stance, chosen by the server's injected random source (decision D7). The outcome is recorded in
 * the resolution log.
 */
public record RandomStanceChange(EffectSource source, PlayerSide target) implements DuelEffect {
    public RandomStanceChange {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
    }

    @Override
    public boolean isHarmful() {
        return true;
    }
}
