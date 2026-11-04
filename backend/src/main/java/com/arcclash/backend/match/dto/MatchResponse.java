
package com.arcclash.backend.match.dto;

import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.game.match.MatchStatus;

import java.time.OffsetDateTime;
import java.util.UUID;

public record MatchResponse(
        UUID id,
        MatchMode mode,
        int playerOneSetWins,
        int playerTwoSetWins,
        boolean finished,
        OffsetDateTime createdAt,
        MatchStatus status
) {
}
