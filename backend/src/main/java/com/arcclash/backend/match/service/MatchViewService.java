package com.arcclash.backend.match.service;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.match.access.MatchAccessService;
import com.arcclash.backend.match.access.ParticipantAccess;
import com.arcclash.backend.match.entity.MatchEntity;
import com.arcclash.backend.match.error.MatchProblem;
import com.arcclash.backend.match.error.MatchProblemException;
import com.arcclash.backend.match.model.MatchStatus;
import com.arcclash.backend.match.repository.MatchRepository;
import com.arcclash.backend.match.view.MatchView;
import com.arcclash.backend.match.view.MatchViewAssembler;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.UUID;

/**
 * Viewer-specific match views. Building a view never changes the match.
 *
 * <p>A view is assembled from several queries. They run in one read-only REPEATABLE READ
 * transaction, so all of them see the same committed snapshot: a view never mixes the state
 * before and after a concurrent command (under PostgreSQL's default READ COMMITTED, every query
 * would see the latest commit). Read-only snapshot transactions never block writers and never
 * fail with serialization errors.
 */
@Service
public class MatchViewService {
    private final MatchAccessService access;
    private final MatchRepository matches;
    private final MatchStateStore store;
    private final MatchViewAssembler assembler;
    private final TransactionTemplate snapshotReads;

    public MatchViewService(MatchAccessService access, MatchRepository matches, MatchStateStore store,
                            MatchViewAssembler assembler, PlatformTransactionManager transactionManager) {
        this.access = access;
        this.matches = matches;
        this.store = store;
        this.assembler = assembler;
        this.snapshotReads = new TransactionTemplate(transactionManager);
        this.snapshotReads.setReadOnly(true);
        this.snapshotReads.setIsolationLevel(TransactionDefinition.ISOLATION_REPEATABLE_READ);
    }

    /** Authorizes the caller (recording the token's first use), then builds the view. */
    public MatchView view(UUID matchId, String authorization) {
        ParticipantAccess caller = access.authorize(matchId, authorization);
        return viewFor(caller);
    }

    /** The view for an already authorized caller (e.g. right after a command or creation). */
    public MatchView viewFor(ParticipantAccess caller) {
        return snapshotReads.execute(status -> {
            MatchEntity match = matches.findById(caller.matchId())
                    .orElseThrow(() -> new MatchProblemException(MatchProblem.MATCH_NOT_FOUND));
            if (match.getStatus() == MatchStatus.LEGACY) {
                throw new MatchProblemException(MatchProblem.LEGACY_MATCH);
            }
            return assembler.assemble(store.load(match), caller.seat());
        });
    }

    public MatchView viewFor(UUID matchId, PlayerSide seat) {
        return viewFor(new ParticipantAccess(matchId, seat));
    }
}
