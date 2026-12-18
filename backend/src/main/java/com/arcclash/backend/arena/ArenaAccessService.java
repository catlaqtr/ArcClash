package com.arcclash.backend.arena;

import com.arcclash.backend.match.access.ParticipantTokens;
import com.arcclash.backend.match.error.MatchProblem;
import com.arcclash.backend.match.error.MatchProblemException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Resolves the run's player from the Authorization header, before anything else in every run-specific
 * request (replays included), exactly as {@code MatchAccessService} does for matches (ADR-0002): a
 * missing or malformed header is 401, a token that does not belong to the run (or an unknown run) is
 * 404 {@code arena-run-not-found}, and the first use is recorded in its own transaction, conditional on
 * the token still being current, so a creation retry can never replace a token that has been used.
 */
@Service
public class ArenaAccessService {
    private static final String BEARER = "Bearer ";

    private final ParticipantTokens tokens;
    private final ArenaRunRepository runs;
    private final Clock clock;

    public ArenaAccessService(ParticipantTokens tokens, ArenaRunRepository runs, Clock clock) {
        this.tokens = tokens;
        this.runs = runs;
        this.clock = clock;
    }

    @Transactional
    public void authorize(UUID runId, String authorizationHeader) {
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
        ArenaRunEntity run = runs.findById(runId)
                .filter(found -> found.getAccessTokenHash().equals(tokenHash))
                .orElseThrow(() -> new MatchProblemException(MatchProblem.ARENA_RUN_NOT_FOUND));
        if (run.getAccessTokenUsedAt() == null
                && runs.markTokenUsed(runId, tokenHash, OffsetDateTime.now(clock)) == 0
                && !runs.holdsToken(runId, tokenHash)) {
            // A creation retry replaced this never-used token while this request was running.
            throw new MatchProblemException(MatchProblem.ARENA_RUN_NOT_FOUND);
        }
    }
}
