package com.arcclash.backend.arena;

import com.arcclash.backend.game.v3.arena.ArenaRules.ArenaRecord;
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
 * One Draft Arena run (E9). It changes only through its mutators, each of which moves
 * {@code updatedAt} strictly forward so the optimistic {@code version} (the view version) increases on
 * every change. The database checks tie status, record and end reason together (V10).
 */
@Entity
@Table(name = "arena_runs")
public class ArenaRunEntity {
    @Id
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ArenaStatus status;

    @Version
    @Column(name = "version", nullable = false)
    private long version;

    @Column(name = "ruleset_version", nullable = false, updatable = false)
    private String rulesetVersion;

    @Column(name = "ruleset_hash", nullable = false, updatable = false)
    private String rulesetHash;

    @Column(name = "development", nullable = false, updatable = false)
    private boolean development;

    @Column(name = "wins", nullable = false)
    private int wins;

    @Column(name = "losses", nullable = false)
    private int losses;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "deck_snapshot")
    private String deckSnapshot;

    @Enumerated(EnumType.STRING)
    @Column(name = "end_reason")
    private ArenaEndReason endReason;

    @Column(name = "access_token_hash", nullable = false)
    private String accessTokenHash;

    @Column(name = "access_token_used_at")
    private OffsetDateTime accessTokenUsedAt;

    @Column(name = "creation_key_hash", updatable = false)
    private String creationKeyHash;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    @Column(name = "completed_at")
    private OffsetDateTime completedAt;

    protected ArenaRunEntity() {
    }

    public static ArenaRunEntity create(UUID id, String rulesetVersion, String rulesetHash, boolean development,
                                        String accessTokenHash, String creationKeyHash, OffsetDateTime now) {
        ArenaRunEntity run = new ArenaRunEntity();
        run.id = Objects.requireNonNull(id, "id");
        run.status = ArenaStatus.CHARACTER_DRAFT;
        run.rulesetVersion = Objects.requireNonNull(rulesetVersion, "rulesetVersion");
        run.rulesetHash = Objects.requireNonNull(rulesetHash, "rulesetHash");
        run.development = development;
        run.accessTokenHash = Objects.requireNonNull(accessTokenHash, "accessTokenHash");
        run.creationKeyHash = creationKeyHash;
        run.createdAt = now;
        run.updatedAt = now;
        return run;
    }

    /** The character draft is complete: magic drafting begins. */
    public void startMagicDraft(OffsetDateTime now) {
        require(ArenaStatus.CHARACTER_DRAFT);
        status = ArenaStatus.MAGIC_DRAFT;
        changed(now);
    }

    /** The deck is complete and pinned: encounters begin. */
    public void completeDeck(String snapshot, OffsetDateTime now) {
        require(ArenaStatus.MAGIC_DRAFT);
        deckSnapshot = Objects.requireNonNull(snapshot, "snapshot");
        status = ArenaStatus.ENCOUNTERS;
        changed(now);
    }

    /** Records one encounter's result; the run completes at its seventh win or third loss. */
    public void recordEncounter(boolean won, OffsetDateTime now) {
        require(ArenaStatus.ENCOUNTERS);
        ArenaRecord next = record().after(won);
        wins = next.wins();
        losses = next.losses();
        if (next.isOver()) {
            status = ArenaStatus.COMPLETE;
            endReason = won ? ArenaEndReason.SEVEN_WINS : ArenaEndReason.THREE_LOSSES;
            completedAt = now;
        }
        changed(now);
    }

    public void abandon(OffsetDateTime now) {
        if (status.isFinished()) {
            throw new IllegalStateException("run " + id + " has already ended");
        }
        status = ArenaStatus.ABANDONED;
        endReason = ArenaEndReason.ABANDONED;
        completedAt = now;
        changed(now);
    }

    /** A change that does not move the phase (a pick, an encounter started). */
    public void touch(OffsetDateTime now) {
        changed(now);
    }

    public ArenaRecord record() {
        return new ArenaRecord(wins, losses);
    }

    private void require(ArenaStatus expected) {
        if (status != expected) {
            throw new IllegalStateException("run " + id + " is " + status + ", not " + expected);
        }
    }

    private void changed(OffsetDateTime now) {
        updatedAt = now.isAfter(updatedAt) ? now : updatedAt.plus(1, ChronoUnit.MICROS);
    }

    public UUID getId() {
        return id;
    }

    public ArenaStatus getStatus() {
        return status;
    }

    public long getVersion() {
        return version;
    }

    public String getRulesetVersion() {
        return rulesetVersion;
    }

    public String getRulesetHash() {
        return rulesetHash;
    }

    public boolean isDevelopment() {
        return development;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public String getDeckSnapshot() {
        return deckSnapshot;
    }

    public ArenaEndReason getEndReason() {
        return endReason;
    }

    public String getAccessTokenHash() {
        return accessTokenHash;
    }

    public OffsetDateTime getAccessTokenUsedAt() {
        return accessTokenUsedAt;
    }

    public String getCreationKeyHash() {
        return creationKeyHash;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public OffsetDateTime getCompletedAt() {
        return completedAt;
    }
}
