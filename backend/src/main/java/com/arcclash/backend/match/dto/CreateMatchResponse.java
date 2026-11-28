package com.arcclash.backend.match.dto;

import com.arcclash.backend.match.view.MatchView;

import java.util.UUID;

/**
 * Returned once at match creation (and on a permitted creation retry, with a re-issued token).
 *
 * @param participantToken prototype authorization for this match; send it as
 *                         {@code Authorization: Bearer <token>}. It is never shown again.
 */
public record CreateMatchResponse(UUID matchId, String participantToken, String tokenType, MatchView match) {

    @Override
    public String toString() {
        return "CreateMatchResponse[matchId=" + matchId + ", participantToken=<redacted>]";
    }
}
