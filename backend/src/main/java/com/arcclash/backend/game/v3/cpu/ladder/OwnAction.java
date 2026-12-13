package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.model.SourceDefinition;

/** One legal own commitment; {@code magic} is {@code null} for none. */
record OwnAction(CharacterCard fighter, Stance stance, SourceDefinition magic) {
    CpuCommitment commitment() {
        return new CpuCommitment(fighter, stance, magic);
    }
}
