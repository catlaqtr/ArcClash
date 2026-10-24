
package com.arcclash.backend.match.dto;

import com.arcclash.backend.game.match.MatchMode;
import jakarta.validation.constraints.NotNull;

public record CreateMatchRequest(
        @NotNull MatchMode mode
) {
}
