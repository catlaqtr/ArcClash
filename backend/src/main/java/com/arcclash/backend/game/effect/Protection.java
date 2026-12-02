package com.arcclash.backend.game.effect;

import com.arcclash.backend.game.duel.PlayerSide;

import java.util.Objects;

/**
 * Protects the target fighter in this duel (decision D6, e.g. Spell Shield). It negates the first
 * eligible harmful source in resolution order: a source controlled by the target's opponent with
 * at least one harmful effect on the target. All of that source's harmful effects on the target are
 * negated; its other effects still apply. Public battlefield events (no controller) and the
 * target's own effects are never eligible. One protection negates at most one source.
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
