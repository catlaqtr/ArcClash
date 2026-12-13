package com.arcclash.backend.arena;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** Draft Arena request bodies; each command names the position it fills, so retries are idempotent. */
public final class ArenaRequests {
    private ArenaRequests() {
    }

    /** @param developmentPack a development pack with CPU decks ({@code GET /api/development/content}) */
    public record CreateRunRequest(@NotBlank @Size(max = 40) String developmentPack) {
    }

    public record CharacterPickRequest(@Min(1) @Max(21) int pickNumber, @NotBlank @Size(max = 80) String characterId) {
    }

    public record MagicPickRequest(@Min(1) @Max(8) int pickNumber, @NotBlank @Size(max = 80) String magicId) {
    }

    public record EncounterRequest(@Min(1) @Max(9) int encounterNumber) {
    }

    /** @param confirm must be {@code true}: abandoning ends the run for good */
    public record AbandonRequest(@NotNull Boolean confirm) {
    }
}
