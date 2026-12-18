package com.arcclash.backend.arena;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.match.entity.MatchEntity;
import com.arcclash.backend.match.error.MatchDataCorruptionException;
import com.arcclash.backend.match.service.MatchCompletionListener;
import org.springframework.stereotype.Component;

import java.time.Clock;
import java.time.OffsetDateTime;

/**
 * Records an arena encounter's result in the transaction in which its match completes (the match row
 * is locked; this locks the run row after it, the only order in which both are ever locked). A match
 * completes once, and an encounter's outcome is written once, so a result can never be counted twice;
 * an encounter that ended with its run's abandonment keeps {@code ABANDONED} and changes nothing.
 */
@Component
public class ArenaEncounterResults implements MatchCompletionListener {
    private final ArenaRunRepository runs;
    private final ArenaEncounterRepository encounters;
    private final Clock clock;

    public ArenaEncounterResults(ArenaRunRepository runs, ArenaEncounterRepository encounters, Clock clock) {
        this.runs = runs;
        this.encounters = encounters;
        this.clock = clock;
    }

    @Override
    public void matchCompleted(MatchEntity match) {
        if (match.getArenaRunId() == null) {
            return;
        }
        ArenaRunEntity run = runs.findByIdForUpdate(match.getArenaRunId())
                .orElseThrow(() -> new MatchDataCorruptionException("arena match " + match.getId() + " without its run"));
        ArenaEncounterEntity encounter = encounters.findByMatchId(match.getId())
                .orElseThrow(() -> new MatchDataCorruptionException("arena match " + match.getId() + " without its encounter"));
        if (!encounter.isOpen()) {
            return; // the run was abandoned during this encounter
        }
        boolean won = match.getWinnerSide() == PlayerSide.PLAYER_ONE;
        OffsetDateTime now = OffsetDateTime.now(clock);
        encounter.finish(won ? EncounterOutcome.WIN : EncounterOutcome.LOSS, now);
        run.recordEncounter(won, now);
    }
}
