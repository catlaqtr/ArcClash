package com.arcclash.backend.match.service;

import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.match.MatchStatus;
import com.arcclash.backend.match.entity.MatchEntity;
import com.arcclash.backend.match.exception.MatchStateConflictException;
import com.arcclash.backend.match.repository.MatchRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

/** Shared validation for draft commands. */
final class DraftRequests {

    private DraftRequests() {
    }

    static MatchEntity requireDraftingMatch(MatchRepository matches, UUID matchId) {
        MatchEntity match = matches.findById(matchId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Match not found"));
        if (match.getStatus() != MatchStatus.DRAFTING) {
            throw new MatchStateConflictException("match is not in the drafting phase");
        }
        return match;
    }

    static void requireValidPosition(MatchEntity match, int setNumber, int pickNumber) {
        int maxSets = match.getMode().maxSets();
        if (setNumber < 1 || setNumber > maxSets) {
            throw new IllegalArgumentException("set number must be between 1 and " + maxSets + " for this match");
        }
        if (pickNumber < 1 || pickNumber > CharacterRoster.ROSTER_SIZE) {
            throw new IllegalArgumentException("pick number must be between 1 and " + CharacterRoster.ROSTER_SIZE);
        }
    }
}
