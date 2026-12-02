package com.arcclash.backend.game.event;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.EffectSource;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Immutable public battlefield event: stable id, display text and typed effects. */
public final class BattlefieldEventDefinition {
    private final String id;
    private final String name;
    private final String description;
    private final List<EventEffect> effects;

    public BattlefieldEventDefinition(String id, String name, String description, List<EventEffect> effects) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("event id must not be blank");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("event name must not be blank");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("event description must not be blank");
        }
        if (effects == null || effects.isEmpty() || effects.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("event must have at least one effect");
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

    public List<EventEffect> getEffects() {
        return effects;
    }

    /**
     * The duel effects this event produces for the two committed fighters, in printed effect
     * order and, within one effect, player one before player two.
     */
    public List<DuelEffect> effectsFor(CharacterDefinition playerOneFighter, CharacterDefinition playerTwoFighter) {
        Objects.requireNonNull(playerOneFighter, "playerOneFighter");
        Objects.requireNonNull(playerTwoFighter, "playerTwoFighter");
        EffectSource source = EffectSource.battlefieldEvent(id, name);
        List<DuelEffect> result = new ArrayList<>();
        for (EventEffect effect : effects) {
            effect.toDuelEffect(source, PlayerSide.PLAYER_ONE, playerOneFighter).ifPresent(result::add);
            effect.toDuelEffect(source, PlayerSide.PLAYER_TWO, playerTwoFighter).ifPresent(result::add);
        }
        return List.copyOf(result);
    }
}
