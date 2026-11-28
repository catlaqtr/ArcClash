package com.arcclash.backend.game.duel;

import com.arcclash.backend.game.character.CharacterDefinition;

import java.util.Objects;

/** One side's revealed commitment for a duel: the fighter and the submitted stance. */
public record DuelSide(CharacterDefinition fighter, Stance stance) {

    public DuelSide {
        Objects.requireNonNull(fighter, "fighter");
        Objects.requireNonNull(stance, "stance");
    }
}
