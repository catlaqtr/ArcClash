package com.arcclash.backend.game.cpu;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.duel.Stance;

import java.util.Objects;

/**
 * What the opponent openly played in an already resolved duel (public after the reveal).
 *
 * @param fighter   the revealed fighter
 * @param stance    the revealed submitted stance
 * @param magicId   the revealed magic card, or {@code null} if none was committed
 */
public record RevealedAction(CharacterDefinition fighter, Stance stance, String magicId) {
    public RevealedAction {
        Objects.requireNonNull(fighter, "fighter");
        Objects.requireNonNull(stance, "stance");
    }
}
