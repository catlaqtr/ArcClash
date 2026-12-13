package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.model.SourceDefinition;

import java.util.Objects;

/** The CPU's secret duel commitment. {@code magic} is {@code null} for none. */
public record CpuCommitment(CharacterCard fighter, Stance stance, SourceDefinition magic) {
    public CpuCommitment {
        Objects.requireNonNull(fighter, "fighter");
        Objects.requireNonNull(stance, "stance");
    }

    public String magicId() {
        return magic == null ? null : magic.id();
    }
}
