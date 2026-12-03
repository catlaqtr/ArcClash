package com.arcclash.backend.game.effect;

import com.arcclash.backend.game.duel.PlayerSide;

import java.util.Objects;

/**
 * The target fighter receives no stance-counter bonus in this duel, even if its final stance
 * counters the opponent's. The counter relationship itself is unchanged and still logged.
 */
public record CounterBonusCancel(EffectSource source, PlayerSide target) implements DuelEffect {
    public CounterBonusCancel {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
    }

    @Override
    public boolean isHarmful() {
        return true;
    }
}
