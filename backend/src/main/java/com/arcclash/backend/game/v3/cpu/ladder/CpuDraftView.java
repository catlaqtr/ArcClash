package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.model.SourceDefinition;

import java.util.List;
import java.util.Objects;

/**
 * The CPU's draft pick: its own deck, its own current offer, its own picks and offers of this set,
 * and what the opponent revealed in earlier sets. No field can hold the opponent's deck, offers or
 * picks (ADR-0005).
 *
 * @param ownOfferedThisSet ids of every own card offered so far this set, the current offer included
 */
public record CpuDraftView(PublicKnowledge knowledge, int setNumber, List<CharacterCard> ownDeckCharacters,
                           List<SourceDefinition> ownDeckMagic, List<CharacterCard> offer,
                           List<CharacterCard> ownPicks, List<String> ownOfferedThisSet,
                           List<RevealedDuel> revealed) {
    public CpuDraftView {
        Objects.requireNonNull(knowledge, "knowledge");
        ownDeckCharacters = List.copyOf(ownDeckCharacters);
        ownDeckMagic = List.copyOf(ownDeckMagic);
        offer = List.copyOf(offer);
        ownPicks = List.copyOf(ownPicks);
        ownOfferedThisSet = List.copyOf(ownOfferedThisSet);
        revealed = List.copyOf(revealed);
        if (offer.isEmpty()) {
            throw new IllegalArgumentException("the offer must not be empty");
        }
    }

    /** Own deck cards never offered this set: the only cards later offers can show. */
    List<CharacterCard> ownNeverOffered() {
        return ownDeckCharacters.stream().filter(c -> !ownOfferedThisSet.contains(c.id())).toList();
    }
}
