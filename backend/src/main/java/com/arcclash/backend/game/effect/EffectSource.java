package com.arcclash.backend.game.effect;

import com.arcclash.backend.game.duel.PlayerSide;

import java.util.Objects;

/**
 * Identifies the card, event or synergy that produced an effect, for deterministic ordering
 * and for the player-facing explanation log.
 *
 * @param type       kind of source
 * @param id         stable catalog id of the source (e.g. a magic card id)
 * @param name       display name
 * @param controller side that owns the source, or {@code null} for neutral sources such as a
 *                   public battlefield event
 */
public record EffectSource(SourceType type, String id, String name, PlayerSide controller) {

    public EffectSource {
        Objects.requireNonNull(type, "type");
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("source id must not be blank");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("source name must not be blank");
        }
    }

    public static EffectSource magic(String id, String name, PlayerSide caster) {
        return new EffectSource(SourceType.MAGIC, id, name, Objects.requireNonNull(caster, "caster"));
    }

    public static EffectSource rosterSynergy(String id, String name, PlayerSide owner) {
        return new EffectSource(SourceType.ROSTER_SYNERGY, id, name, Objects.requireNonNull(owner, "owner"));
    }

    public static EffectSource battleOrderSynergy(String id, String name, PlayerSide owner) {
        return new EffectSource(SourceType.BATTLE_ORDER_SYNERGY, id, name, Objects.requireNonNull(owner, "owner"));
    }

    public static EffectSource characterAbility(String id, String name, PlayerSide owner) {
        return new EffectSource(SourceType.CHARACTER_ABILITY, id, name, Objects.requireNonNull(owner, "owner"));
    }

    public static EffectSource battlefieldEvent(String id, String name) {
        return new EffectSource(SourceType.BATTLEFIELD_EVENT, id, name, null);
    }
}
