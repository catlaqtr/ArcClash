package com.arcclash.backend.game.character;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.EffectSource;
import com.arcclash.backend.game.effect.PrintedEffect;

import java.util.List;
import java.util.Objects;

/**
 * A character ability (decision D5: the mechanism exists, but no catalog character has one until
 * abilities are designed and balanced). Effects are printed relative to the ability's owner and
 * resolve at the {@code CHARACTER_ABILITY} source position, after events and before magic.
 */
public record AbilityDefinition(String id, String name, String description, AbilityCondition condition,
                                List<PrintedEffect> effects) {
    public AbilityDefinition {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ability id must not be blank");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("ability name must not be blank");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("ability description must not be blank");
        }
        Objects.requireNonNull(condition, "condition");
        if (effects == null || effects.isEmpty() || effects.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("an ability needs at least one effect");
        }
        effects = List.copyOf(effects);
    }

    /** The duel effects of this ability for its owner, in printed order, or none if the condition fails. */
    public List<DuelEffect> effectsFor(PlayerSide owner, AbilityContext context) {
        Objects.requireNonNull(owner, "owner");
        Objects.requireNonNull(context, "context");
        if (!condition.holds(context)) {
            return List.of();
        }
        EffectSource source = EffectSource.characterAbility(id, name, owner);
        return effects.stream().map(effect -> effect.toDuelEffect(source, owner)).toList();
    }
}
