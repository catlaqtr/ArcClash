package com.arcclash.backend.game.cpu;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.magic.MagicCardDefinition;

import java.util.Objects;

/**
 * The CPU's secret duel commitment.
 *
 * @param magic the committed magic card, or {@code null} for none
 */
public record CpuDuelDecision(CharacterDefinition fighter, Stance stance, MagicCardDefinition magic) {
    public CpuDuelDecision {
        Objects.requireNonNull(fighter, "fighter");
        Objects.requireNonNull(stance, "stance");
    }

    public String magicId() {
        return magic == null ? null : magic.getId();
    }
}
