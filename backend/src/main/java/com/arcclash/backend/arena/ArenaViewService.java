package com.arcclash.backend.arena;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.v3.arena.ArenaRules;
import com.arcclash.backend.match.entity.MatchSetEntity;
import com.arcclash.backend.match.model.MatchStatus;
import com.arcclash.backend.match.repository.MatchRepository;
import com.arcclash.backend.match.repository.MatchSetRepository;
import com.arcclash.backend.ruleset.development.DevelopmentPack;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.List;
import java.util.UUID;

/** Builds a run's view in one read-only REPEATABLE READ transaction, like the match views. */
@Service
public class ArenaViewService {
    private final ArenaAccessService access;
    private final ArenaService arena;
    private final ArenaRunRepository runs;
    private final MatchRepository matches;
    private final MatchSetRepository sets;
    private final TransactionTemplate snapshotReads;

    public ArenaViewService(ArenaAccessService access, ArenaService arena, ArenaRunRepository runs,
                            MatchRepository matches, MatchSetRepository sets,
                            PlatformTransactionManager transactionManager) {
        this.access = access;
        this.arena = arena;
        this.runs = runs;
        this.matches = matches;
        this.sets = sets;
        this.snapshotReads = new TransactionTemplate(transactionManager);
        this.snapshotReads.setReadOnly(true);
        this.snapshotReads.setIsolationLevel(TransactionDefinition.ISOLATION_REPEATABLE_READ);
    }

    /** Authorizes the caller (recording the token's first use), then builds the view. */
    public ArenaView view(UUID runId, String authorization) {
        access.authorize(runId, authorization);
        return viewFor(runId);
    }

    /** The view for an already authorized caller (right after a command or creation). */
    public ArenaView viewFor(UUID runId) {
        return snapshotReads.execute(status -> {
            ArenaRunEntity run = runs.findById(runId).orElseThrow();
            return assemble(arena.load(run), arena.pack(run));
        });
    }

    private ArenaView assemble(ArenaState state, DevelopmentPack pack) {
        ArenaRunEntity run = state.run();
        ArenaView.DraftView draft = null;
        if (run.getStatus().isDrafting()) {
            ArenaCardKind kind = run.getStatus() == ArenaStatus.CHARACTER_DRAFT ? ArenaCardKind.CHARACTER
                    : ArenaCardKind.MAGIC;
            int pick = state.picked(kind).size() + 1;
            draft = new ArenaView.DraftView(kind, pick,
                    kind == ArenaCardKind.CHARACTER ? ArenaRules.CHARACTER_PICKS : ArenaRules.MAGIC_PICKS,
                    state.offer(kind, pick));
        }
        boolean complete = run.getDeckSnapshot() != null;
        ArenaView.DeckView deck = new ArenaView.DeckView(state.picked(ArenaCardKind.CHARACTER),
                state.picked(ArenaCardKind.MAGIC), complete);
        Integer open = state.openEncounter().map(ArenaEncounterEntity::getEncounterNumber).orElse(null);
        ArenaView.NextEncounterView next = run.getStatus() == ArenaStatus.ENCOUNTERS && open == null
                ? new ArenaView.NextEncounterView(state.encounters().size() + 1, run.record().nextDifficulty().id())
                : null;
        List<ArenaView.EncounterView> encounters = state.encounters().stream().map(e -> encounter(e, pack)).toList();
        return new ArenaView(run.getId(), run.getStatus(), run.getRulesetVersion(), run.isDevelopment(),
                run.getVersion(), run.getWins(), run.getLosses(), ArenaRules.WINS_TO_COMPLETE,
                ArenaRules.LOSSES_TO_ELIMINATE, ArenaRules.MAX_ENCOUNTERS, draft, deck, next, open, encounters,
                run.getEndReason(), run.getCreatedAt(), run.getCompletedAt());
    }

    private ArenaView.EncounterView encounter(ArenaEncounterEntity encounter, DevelopmentPack pack) {
        boolean over = matches.findById(encounter.getMatchId())
                .map(m -> m.getStatus() == MatchStatus.MATCH_COMPLETE).orElse(false);
        MatchSetEntity set = sets.findAllByMatchIdOrderBySetNumberAsc(encounter.getMatchId()).stream().findFirst()
                .orElse(null);
        ArenaView.CpuDeckView cpuDeck = over ? pack.cpuDeck(encounter.getCpuDeckId())
                .map(d -> new ArenaView.CpuDeckView(d.id(), d.name(), d.archetype(), d.primaryFactions()))
                .orElse(null) : null;
        return new ArenaView.EncounterView(encounter.getEncounterNumber(), encounter.getMatchId(),
                encounter.getDifficulty(), over ? encounter.getPersonality() : null,
                over ? encounter.getStrategy() : null, cpuDeck, encounter.getOutcome(),
                set == null ? 0 : set.wins(PlayerSide.PLAYER_ONE), set == null ? 0 : set.wins(PlayerSide.PLAYER_TWO));
    }
}
