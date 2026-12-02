package com.arcclash.backend.game.cpu;

import com.arcclash.backend.game.character.CharacterDefinition;

import java.util.List;

/**
 * CPU-private draft information.
 *
 * @param offer       the CPU's own current offer
 * @param rosterSoFar the CPU's own picks so far this set
 */
public record CpuDraftContext(List<CharacterDefinition> offer, List<CharacterDefinition> rosterSoFar) {
    public CpuDraftContext {
        offer = List.copyOf(offer);
        rosterSoFar = List.copyOf(rosterSoFar);
        if (offer.isEmpty()) {
            throw new IllegalArgumentException("offer must not be empty");
        }
    }
}
