package com.arcclash.backend.game.character;

import com.arcclash.backend.game.duel.Stance;

import java.util.Objects;

/**
 * What an ability condition may look at: the owner's submitted stance, the public event and the
 * opposing fighter, which is revealed by the time a duel resolves. {@code opponentFighter} is
 * {@code null} when it is unknown (for example in the CPU's own evaluation before the reveal).
 */
public record AbilityContext(Stance submittedStance, String activeEventId, CharacterDefinition opponentFighter) {
    public AbilityContext {
        Objects.requireNonNull(submittedStance, "submittedStance");
    }
}
