
package com.arcclash.backend.match.dto;

import com.arcclash.backend.game.match.MatchMode;

import java.time.OffsetDateTime;
import java.util.UUID;

public record MatchResponse(
        UUID id,
        MatchMode mode,
        int playerOneSetWins,
        int playerTwoSetWins,
        boolean finished,
        OffsetDateTime createdAt
) {
}
