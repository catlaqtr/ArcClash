package com.arcclash.backend.match.entity;

import com.arcclash.backend.game.match.MatchMode;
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
    }

    public MatchMode getMode() {
        return mode;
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
}
