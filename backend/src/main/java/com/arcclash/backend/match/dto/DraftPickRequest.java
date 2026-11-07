package com.arcclash.backend.match.dto;

import com.arcclash.backend.game.duel.PlayerSide;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DraftPickRequest(@NotNull PlayerSide playerSide,
                               @Min(1) int setNumber,
                               @Min(1) @Max(5) int pickNumber, @NotBlank String characterId) {
}
