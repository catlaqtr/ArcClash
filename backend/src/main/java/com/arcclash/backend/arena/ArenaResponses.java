package com.arcclash.backend.arena;

import com.arcclash.backend.match.view.MatchView;

import java.util.UUID;

/** Draft Arena responses that carry a token: shown once, never logged. */
public final class ArenaResponses {
    private ArenaResponses() {
    }

    /** @param participantToken the run's token; send it as {@code Authorization: Bearer <token>} */
    public record CreateRunResponse(UUID runId, String participantToken, String tokenType, ArenaView run) {
        @Override
        public String toString() {
            return "CreateRunResponse[runId=" + runId + ", participantToken=<redacted>]";
        }
    }

    /** @param participantToken the encounter match's token, for the match API */
    public record EncounterResponse(UUID runId, int encounterNumber, UUID matchId, String participantToken,
                                    String tokenType, ArenaView run, MatchView match) {
        @Override
        public String toString() {
            return "EncounterResponse[runId=" + runId + ", encounterNumber=" + encounterNumber + ", matchId=" + matchId
                    + ", participantToken=<redacted>]";
        }
    }
}
