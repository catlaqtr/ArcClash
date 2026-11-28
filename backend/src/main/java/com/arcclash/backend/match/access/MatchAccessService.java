package com.arcclash.backend.match.access;

import com.arcclash.backend.match.entity.MatchParticipantEntity;
import com.arcclash.backend.match.error.MatchProblem;
import com.arcclash.backend.match.error.MatchProblemException;
import com.arcclash.backend.match.repository.MatchParticipantRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Resolves the caller's participant from the Authorization header for one match. Runs before any
 * other work in every match-specific request, including idempotent replays.
 *
 * <ul>
 *     <li>missing header: 401 participant-token-required</li>
 *     <li>malformed header or token: 401 participant-token-malformed</li>
 *     <li>well-formed token that is not a participant of this match (or unknown match): 404
 *         match-not-found, so the existence of other matches cannot be probed</li>
 * </ul>
 * Only human participants have tokens, so the CPU seat can never be acted for.
 */
@Service
public class MatchAccessService {
    private static final String BEARER = "Bearer ";

    private final ParticipantTokens tokens;
    private final MatchParticipantRepository participants;

    public MatchAccessService(ParticipantTokens tokens, MatchParticipantRepository participants) {
        this.tokens = tokens;
        this.participants = participants;
    }

    @Transactional(readOnly = true)
    public ParticipantAccess authorize(UUID matchId, String authorizationHeader) {
        if (authorizationHeader == null || authorizationHeader.isBlank()) {
            throw new MatchProblemException(MatchProblem.PARTICIPANT_TOKEN_REQUIRED);
        }
        if (!authorizationHeader.startsWith(BEARER)) {
            throw new MatchProblemException(MatchProblem.PARTICIPANT_TOKEN_MALFORMED);
        }
        String token = authorizationHeader.substring(BEARER.length()).trim();
        if (!tokens.isWellFormedToken(token)) {
            throw new MatchProblemException(MatchProblem.PARTICIPANT_TOKEN_MALFORMED);
        }
        MatchParticipantEntity participant = participants.findByMatchIdAndAccessTokenHash(matchId, tokens.hash(token))
                .orElseThrow(() -> new MatchProblemException(MatchProblem.MATCH_NOT_FOUND));
        return new ParticipantAccess(matchId, participant.getSeat());
    }
}
