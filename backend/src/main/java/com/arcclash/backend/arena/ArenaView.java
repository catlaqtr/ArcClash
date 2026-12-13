package com.arcclash.backend.arena;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

/**
 * The run's owner's view of a Draft Arena run (E9). Cards are named by id; the client reads them
 * from the pack's public content. Every field is always present ({@code null} or empty when not
 * applicable).
 *
 * @param draft         only while drafting: the current pick and its three offered cards
 * @param deck          the cards picked so far; {@code complete} once all 21 + 8 are picked
 * @param nextEncounter only between encounters of an active run: the next number and its difficulty
 * @param openEncounter the number of the encounter being played, if any
 * @param encounters    every encounter so far; the drawn personality, strategy and CPU deck of one
 *                      are {@code null} until its match is over (as for any random CPU draw, E7)
 */
public record ArenaView(UUID runId, ArenaStatus status, String rulesetVersion, boolean development, long version,
                        int wins, int losses, int winsToComplete, int lossesToEliminate, int maxEncounters,
                        DraftView draft, DeckView deck, NextEncounterView nextEncounter, Integer openEncounter,
                        List<EncounterView> encounters, ArenaEndReason endReason, OffsetDateTime createdAt,
                        OffsetDateTime completedAt) {

    /** @param picks the number of picks of this kind: 21 characters or 8 magic */
    public record DraftView(ArenaCardKind kind, int pickNumber, int picks, List<String> offer) {
    }

    public record DeckView(List<String> characterIds, List<String> magicIds, boolean complete) {
    }

    public record NextEncounterView(int encounterNumber, String difficulty) {
    }

    public record EncounterView(int encounterNumber, UUID matchId, String difficulty, String personality,
                                String strategy, CpuDeckView cpuDeck, EncounterOutcome outcome, int yourDuelWins,
                                int opponentDuelWins) {
    }

    public record CpuDeckView(String id, String name, String archetype, List<String> primaryFactions) {
    }
}
