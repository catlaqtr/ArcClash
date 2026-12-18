package com.arcclash.backend.match.entity;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.match.model.MatchStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.OffsetDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.UUID;

/**
 * Match aggregate root. Every gameplay command locks this row first (see MatchRepository).
 *
 * <p>Every state change goes through one of the mutators below, and each of them changes
 * {@code updatedAt} to a strictly later value. That keeps the entity dirty, so the optimistic
 * {@code version} (shown to clients as the view version) increases on every change, even when
 * the clock has not advanced since the previous change.
 */
@Entity
@Table(name = "matches")
public class MatchEntity {
    @Id
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(name = "mode", nullable = false)
    private MatchMode mode;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private MatchStatus status;

    @Version
    @Column(name = "version", nullable = false)
    private long version;

    @Column(name = "current_set_number")
    private Integer currentSetNumber;

    @Column(name = "ruleset_version")
    private String rulesetVersion;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "ruleset_snapshot")
    private String rulesetSnapshot;

    @Enumerated(EnumType.STRING)
    @Column(name = "winner_side")
    private PlayerSide winnerSide;

    @Column(name = "completed_at")
    private OffsetDateTime completedAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    @Column(name = "creation_key_hash")
    private String creationKeyHash;

    /** Content hash of the pinned format-3 ruleset document (contract v3); {@code null} for inline snapshots. */
    @Column(name = "ruleset_hash", updatable = false)
    private String rulesetHash;

    /** Played with local development content: never counted in any statistic. */
    @Column(name = "development", nullable = false, updatable = false)
    private boolean development;

    /** E9: the Draft Arena run this match is an encounter of; {@code null} for ordinary matches. */
    @Column(name = "arena_run_id", updatable = false)
    private UUID arenaRunId;

    @Column(name = "arena_encounter_number", updatable = false)
    private Integer arenaEncounterNumber;

    protected MatchEntity() {
    }

    public static MatchEntity create(UUID id, MatchMode mode, String rulesetVersion, String rulesetSnapshot,
                                     String creationKeyHash, OffsetDateTime now) {
        MatchEntity match = new MatchEntity();
        match.id = Objects.requireNonNull(id, "id");
        match.mode = Objects.requireNonNull(mode, "mode");
        match.status = MatchStatus.DRAFTING;
        match.currentSetNumber = 1;
        match.rulesetVersion = Objects.requireNonNull(rulesetVersion, "rulesetVersion");
        match.rulesetSnapshot = Objects.requireNonNull(rulesetSnapshot, "rulesetSnapshot");
        match.creationKeyHash = creationKeyHash;
        match.createdAt = now;
        match.updatedAt = now;
        return match;
    }

    /**
     * A match that pins a stored format-3 ruleset document by its content hash (contract v3)
     * instead of an inline snapshot.
     */
    public static MatchEntity createPinned(UUID id, MatchMode mode, String rulesetVersion, String rulesetHash,
                                           boolean development, String creationKeyHash, OffsetDateTime now) {
        MatchEntity match = new MatchEntity();
        match.id = Objects.requireNonNull(id, "id");
        match.mode = Objects.requireNonNull(mode, "mode");
        match.status = MatchStatus.DRAFTING;
        match.currentSetNumber = 1;
        match.rulesetVersion = Objects.requireNonNull(rulesetVersion, "rulesetVersion");
        match.rulesetHash = Objects.requireNonNull(rulesetHash, "rulesetHash");
        match.development = development;
        match.creationKeyHash = creationKeyHash;
        match.createdAt = now;
        match.updatedAt = now;
        return match;
    }

    /** E9: makes a new, not yet stored match an encounter of a Draft Arena run (a Quick Duel). */
    public void linkToArena(UUID runId, int encounterNumber) {
        if (arenaRunId != null || mode != MatchMode.QUICK_DUEL) {
            throw new IllegalStateException("match " + id + " cannot become an arena encounter");
        }
        arenaRunId = Objects.requireNonNull(runId, "runId");
        arenaEncounterNumber = encounterNumber;
    }

    public UUID getArenaRunId() {
        return arenaRunId;
    }

    public Integer getArenaEncounterNumber() {
        return arenaEncounterNumber;
    }

    /** Moves to the next waiting phase. */
    public void moveTo(MatchStatus next, OffsetDateTime now) {
        if (!status.isActive()) {
            throw new IllegalStateException("match " + id + " is not active");
        }
        if (next == MatchStatus.MATCH_COMPLETE || next == MatchStatus.LEGACY) {
            throw new IllegalArgumentException("use complete() to finish a match");
        }
        status = next;
        changed(now);
    }

    public void startSet(int setNumber, OffsetDateTime now) {
        currentSetNumber = setNumber;
        moveTo(MatchStatus.DRAFTING, now);
    }

    public void complete(PlayerSide winner, OffsetDateTime now) {
        if (!status.isActive()) {
            throw new IllegalStateException("match " + id + " is not active");
        }
        status = MatchStatus.MATCH_COMPLETE;
        winnerSide = Objects.requireNonNull(winner, "winner");
        completedAt = now;
        changed(now);
    }

    /** Records a change that does not move the phase, so the optimistic version still increases. */
    public void touch(OffsetDateTime now) {
        changed(now);
    }

    /** Moves {@code updatedAt} strictly forward (by at least the column's 1 microsecond precision). */
    private void changed(OffsetDateTime now) {
        updatedAt = now.isAfter(updatedAt) ? now : updatedAt.plus(1, ChronoUnit.MICROS);
    }

    public UUID getId() {
        return id;
    }

    public MatchMode getMode() {
        return mode;
    }

    public MatchStatus getStatus() {
        return status;
    }

    public long getVersion() {
        return version;
    }

    public Integer getCurrentSetNumber() {
        return currentSetNumber;
    }

    public String getRulesetVersion() {
        return rulesetVersion;
    }

    public String getRulesetSnapshot() {
        return rulesetSnapshot;
    }

    public PlayerSide getWinnerSide() {
        return winnerSide;
    }

    public OffsetDateTime getCompletedAt() {
        return completedAt;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public String getCreationKeyHash() {
        return creationKeyHash;
    }

    public String getRulesetHash() {
        return rulesetHash;
    }

    public boolean isDevelopment() {
        return development;
    }
}
