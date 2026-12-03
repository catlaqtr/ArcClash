package com.arcclash.backend.game.effect;

import com.arcclash.backend.game.duel.PlayerSide;

import java.util.Objects;

/**
 * Protects the target fighter in this duel (decision D6, e.g. Spell Shield). It negates exactly one
 * <em>atomic</em> effect: the first eligible harmful effect aimed at the target in resolution order.
 * Other effects of the same source still apply. Eligible means harmful (see
 * {@link DuelEffect#isHarmful()}) and controlled by the target's opponent; public battlefield events
 * (no controller) and the target player's own effects are never eligible. Several protections on
 * one fighter negate the next eligible effects in order.
 */
public record Protection(EffectSource source, PlayerSide target) implements DuelEffect {
    public Protection {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
    }

    @Override
    public boolean isHarmful() {
        return false;
    }
}
