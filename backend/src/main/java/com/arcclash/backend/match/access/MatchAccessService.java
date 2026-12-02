package com.arcclash.backend.match.access;

import com.arcclash.backend.match.entity.MatchParticipantEntity;
import com.arcclash.backend.match.error.MatchProblem;
import com.arcclash.backend.match.error.MatchProblemException;
import com.arcclash.backend.match.repository.MatchParticipantRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.OffsetDateTime;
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
 *
 * <p><b>First use.</b> The first request a token authorizes is recorded in its own transaction, so
 * it stays recorded even when the command itself is then rejected. From then on a creation retry
 * can no longer replace that token (ADR-0002); an authorization therefore cannot become stale
 * while the request continues. The record is conditional on the token still being current, so it
 * cannot race with a concurrent replacement: whichever commits first wins, and the other one fails
 * cleanly (404 for this request, {@code creation-replay-expired} for the retry).
 */
@Service
public class MatchAccessService {
    private static final String BEARER = "Bearer ";

    private final ParticipantTokens tokens;
    private final MatchParticipantRepository participants;
    private final Clock clock;

    public MatchAccessService(ParticipantTokens tokens, MatchParticipantRepository participants, Clock clock) {
        this.tokens = tokens;
        this.participants = participants;
        this.clock = clock;
    }

    @Transactional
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
        String tokenHash = tokens.hash(token);
        MatchParticipantEntity participant = participants.findByMatchIdAndAccessTokenHash(matchId, tokenHash)
                .orElseThrow(() -> new MatchProblemException(MatchProblem.MATCH_NOT_FOUND));
        if (participant.getAccessTokenUsedAt() == null
                && participants.markTokenUsed(participant.getId(), tokenHash, OffsetDateTime.now(clock)) == 0
                && !participants.holdsToken(participant.getId(), tokenHash)) {
            // A creation retry replaced this never-used token while this request was running.
            throw new MatchProblemException(MatchProblem.MATCH_NOT_FOUND);
        }
        return new ParticipantAccess(matchId, participant.getSeat());
    }
}
