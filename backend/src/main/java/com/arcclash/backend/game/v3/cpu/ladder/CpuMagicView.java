package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.model.SourceDefinition;

import java.util.List;
import java.util.Objects;

/** The CPU's magic selection: its own eight cards, its own drafted roster and the revealed history. */
public record CpuMagicView(PublicKnowledge knowledge, int setNumber, List<SourceDefinition> ownDeckMagic,
                           List<CharacterCard> ownRoster, List<RevealedDuel> revealed) {
    public CpuMagicView {
        Objects.requireNonNull(knowledge, "knowledge");
        ownDeckMagic = List.copyOf(ownDeckMagic);
        ownRoster = List.copyOf(ownRoster);
        revealed = List.copyOf(revealed);
        if (ownDeckMagic.size() < 2) {
            throw new IllegalArgumentException("a magic deck holds at least two cards");
        }
    }
}
