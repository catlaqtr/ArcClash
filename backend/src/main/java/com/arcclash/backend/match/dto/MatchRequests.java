package com.arcclash.backend.match.dto;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.match.MatchMode;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * Request bodies. None of them names a player side: the server derives the acting participant
 * from the participant token. Each command names the position it fills (set, pick or duel), which
 * makes retries idempotent and detects stale clients.
 */
public final class MatchRequests {

    private MatchRequests() {
    }

    /**
     * @param developmentPack absent for Standard content; the id of a local development pack
     *                        ({@code GET /api/development/content}) for a development match
     * @param deck            E6: the player's own custom deck (card ids), only with a development pack;
     *                        absent for the pack's ready-made deck
     * @param cpu             E7: the CPU opponent, only with a development pack that has CPU decks;
     *                        absent for the development CPU and the pack's ready-made deck
     */
    public record CreateMatchRequest(@NotNull MatchMode mode, @Size(max = 40) String developmentPack,
                                     @Valid DeckIds deck, @Valid CpuOpponent cpu) {
        public CreateMatchRequest(MatchMode mode) {
            this(mode, null, null, null);
        }

        public CreateMatchRequest(MatchMode mode, String developmentPack) {
            this(mode, developmentPack, null, null);
        }

        public CreateMatchRequest(MatchMode mode, String developmentPack, DeckIds deck) {
            this(mode, developmentPack, deck, null);
        }
    }

    /**
     * E7: the CPU opponent ({@code GET /api/development/content} lists the options).
     *
     * @param personality a personality id or {@code "random"} (the default)
     * @param deck        a CPU deck id of the pack or {@code "random"} (the default)
     */
    public record CpuOpponent(@NotBlank @Size(max = 20) String difficulty, @Size(max = 20) String personality,
                              @Size(max = 60) String deck) {
    }

    /** A custom deck's card ids; the server validates them against the pinned ruleset (422 if invalid). */
    public record DeckIds(@NotNull @Size(max = 64) List<@NotBlank @Size(max = 80) String> characterIds,
                          @NotNull @Size(max = 64) List<@NotBlank @Size(max = 80) String> magicIds) {
    }

    public record DraftPickRequest(@Min(1) int setNumber, @Min(1) @Max(5) int pickNumber,
                                   @NotBlank String characterId) {
    }

    /** Exactly two different ids are required; the count is validated as a game rule (422). */
    public record MagicSelectionRequest(@Min(1) int setNumber, @NotNull List<@NotBlank String> magicIds) {
    }

    public record EventChoiceRequest(@Min(1) int setNumber, @Min(1) @Max(5) int duelNumber, @NotBlank String eventId) {
    }

    /** @param magicId optional magic card to commit, at most one per duel */
    public record DuelSubmissionRequest(@Min(1) int setNumber, @Min(1) @Max(5) int duelNumber,
                                        @NotBlank String characterId, @NotNull Stance stance, String magicId) {
    }
}
