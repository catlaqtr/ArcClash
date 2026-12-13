package com.arcclash.backend.arena;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * One encounter of a run: its match and the opponent drawn for it (difficulty from the record before
 * it, a CPU deck unused in the run, a personality other than the previous encounter's). The outcome
 * is written once.
 */
@Entity
@Table(name = "arena_encounters")
public class ArenaEncounterEntity {
    @Id
    private UUID id;

    @Column(name = "run_id", nullable = false, updatable = false)
    private UUID runId;

    @Column(name = "encounter_number", nullable = false, updatable = false)
    private int encounterNumber;

    @Column(name = "match_id", nullable = false, updatable = false)
    private UUID matchId;

    @Column(name = "wins_before", nullable = false, updatable = false)
    private int winsBefore;

    @Column(name = "losses_before", nullable = false, updatable = false)
    private int lossesBefore;

    @Column(name = "difficulty", nullable = false, updatable = false)
    private String difficulty;

    @Column(name = "personality", nullable = false, updatable = false)
    private String personality;

    @Column(name = "strategy", nullable = false, updatable = false)
    private String strategy;

    @Column(name = "cpu_deck_id", nullable = false, updatable = false)
    private String cpuDeckId;

    @Enumerated(EnumType.STRING)
    @Column(name = "outcome")
    private EncounterOutcome outcome;

    @Column(name = "started_at", nullable = false, updatable = false)
    private OffsetDateTime startedAt;

    @Column(name = "finished_at")
    private OffsetDateTime finishedAt;

    protected ArenaEncounterEntity() {
    }

    public ArenaEncounterEntity(UUID runId, int encounterNumber, UUID matchId, int winsBefore, int lossesBefore,
                                String difficulty, String personality, String strategy, String cpuDeckId,
                                OffsetDateTime startedAt) {
        this.id = UUID.randomUUID();
        this.runId = Objects.requireNonNull(runId, "runId");
        this.encounterNumber = encounterNumber;
        this.matchId = Objects.requireNonNull(matchId, "matchId");
        this.winsBefore = winsBefore;
        this.lossesBefore = lossesBefore;
        this.difficulty = Objects.requireNonNull(difficulty, "difficulty");
        this.personality = Objects.requireNonNull(personality, "personality");
        this.strategy = Objects.requireNonNull(strategy, "strategy");
        this.cpuDeckId = Objects.requireNonNull(cpuDeckId, "cpuDeckId");
        this.startedAt = startedAt;
    }

    /** Writes the outcome; it can be written only once. */
    public void finish(EncounterOutcome result, OffsetDateTime now) {
        if (outcome != null) {
            throw new IllegalStateException("encounter " + encounterNumber + " of run " + runId + " already ended");
        }
        outcome = Objects.requireNonNull(result, "result");
        finishedAt = now;
    }

    public boolean isOpen() {
        return outcome == null;
    }

    public UUID getRunId() {
        return runId;
    }

    public int getEncounterNumber() {
        return encounterNumber;
    }

    public UUID getMatchId() {
        return matchId;
    }

    public int getWinsBefore() {
        return winsBefore;
    }

    public int getLossesBefore() {
        return lossesBefore;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public String getPersonality() {
        return personality;
    }

    public String getStrategy() {
        return strategy;
    }

    public String getCpuDeckId() {
        return cpuDeckId;
    }

    public EncounterOutcome getOutcome() {
        return outcome;
    }

    public OffsetDateTime getStartedAt() {
        return startedAt;
    }

    public OffsetDateTime getFinishedAt() {
        return finishedAt;
    }
}
