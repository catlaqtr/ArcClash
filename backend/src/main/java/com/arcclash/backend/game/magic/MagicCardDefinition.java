package com.arcclash.backend.game.magic;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.EffectSource;
import com.arcclash.backend.game.effect.PrintedEffect;

import java.util.List;
import java.util.Objects;

/** Immutable magic card definition: stable id, display text and typed effects. */
public final class MagicCardDefinition {

    private final String id;
    private final String name;
    private final String description;
    private final List<PrintedEffect> effects;

    public MagicCardDefinition(String id, String name, String description, List<PrintedEffect> effects) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("magic id must not be blank");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("magic name must not be blank");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("magic description must not be blank");
        }
        // Stream check: List.of(...).contains(null) would throw instead of returning false.
        if (effects == null || effects.isEmpty() || effects.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("magic must have at least one effect");
        }
        this.id = id;
        this.name = name;
        this.description = description;
        this.effects = List.copyOf(effects);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public List<PrintedEffect> getEffects() {
        return effects;
    }

    /** The duel effects this card produces when committed by {@code caster}, in printed order. */
    public List<DuelEffect> effectsFor(PlayerSide caster) {
        Objects.requireNonNull(caster, "caster");
        EffectSource source = EffectSource.magic(id, name, caster);
        return effects.stream().map(effect -> effect.toDuelEffect(source, caster)).toList();
    }
}
