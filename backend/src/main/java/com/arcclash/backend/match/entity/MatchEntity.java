package com.arcclash.backend.match.entity;

import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.game.match.MatchStatus;
import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name ="matches")
public class MatchEntity {
    @Id
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(name = "mode", nullable = false)
    private MatchMode mode;

    @Enumerated(EnumType.STRING)
    @Column(name = "status",nullable = false)
    private MatchStatus status;

    @Column(name="player_one_set_wins",nullable = false)
    private int playerOneSetWins;
    @Column(name="player_two_set_wins",nullable = false)
            private int playerTwoSetWins;
    @Column(name="finished",nullable = false)
            private boolean finished;
    @Column(name="created_at",
            nullable = false,
            insertable = false,
            updatable = false)
            private OffsetDateTime createdAt;

    protected MatchEntity() {
    }

    public MatchEntity(UUID id, MatchMode mode) {
        this.id = id;
        this.mode = mode;
        this.status = MatchStatus.CREATED;
    }

    public MatchMode getMode() {
        return mode;
    }

    public MatchStatus getStatus() {
        return status;
    }

    public int getPlayerOneSetWins() {
        return playerOneSetWins;
    }

    public int getPlayerTwoSetWins() {
        return playerTwoSetWins;
    }

    public boolean isFinished() {
        return finished;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public UUID getId() {
        return id;
    }

    public void startDrafting() {
        requireStatus(MatchStatus.CREATED, "drafting can only start for a newly created match");
        status = MatchStatus.DRAFTING;
    }

    public void inProgress() {
        requireStatus(MatchStatus.DRAFTING, "play can only start after drafting");
        status = MatchStatus.IN_PROGRESS;
    }

    public void finishMatch() {
        requireStatus(MatchStatus.IN_PROGRESS, "only a match in progress can be finished");
        status = MatchStatus.FINISHED;
        finished = true;
    }

    private void requireStatus(MatchStatus expected, String message) {
        if (status != expected) {
            throw new IllegalStateException(message);
        }
    }
}
