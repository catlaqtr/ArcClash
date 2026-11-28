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
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/** Read-only, viewer-specific match views. Never generates or changes anything. */
@Service
public class MatchViewService {
    private final MatchAccessService access;
    private final MatchRepository matches;
    private final MatchStateStore store;
    private final MatchViewAssembler assembler;

    public MatchViewService(MatchAccessService access, MatchRepository matches, MatchStateStore store,
                            MatchViewAssembler assembler) {
        this.access = access;
        this.matches = matches;
        this.store = store;
        this.assembler = assembler;
    }

    @Transactional(readOnly = true)
    public MatchView view(UUID matchId, String authorization) {
        ParticipantAccess caller = access.authorize(matchId, authorization);
        return viewFor(caller);
    }

    /** The view for an already authorized caller (e.g. right after a command or creation). */
    @Transactional(readOnly = true)
    public MatchView viewFor(ParticipantAccess caller) {
        MatchEntity match = matches.findById(caller.matchId())
                .orElseThrow(() -> new MatchProblemException(MatchProblem.MATCH_NOT_FOUND));
        if (match.getStatus() == MatchStatus.LEGACY) {
            throw new MatchProblemException(MatchProblem.LEGACY_MATCH);
        }
        return assembler.assemble(store.load(match), caller.seat());
    }

    @Transactional(readOnly = true)
    public MatchView viewFor(UUID matchId, PlayerSide seat) {
        return viewFor(new ParticipantAccess(matchId, seat));
    }
}
