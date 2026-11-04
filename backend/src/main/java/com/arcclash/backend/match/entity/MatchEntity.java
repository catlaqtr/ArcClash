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

    public void startDrafting(){
        if(status == MatchStatus.CREATED){
            status = MatchStatus.DRAFTING;
        }else{
            throw new IllegalStateException("it hasnt created.");
        }

    }
    public void inProgress(){
        if(status == MatchStatus.DRAFTING){
            status = MatchStatus.IN_PROGRESS;
        }else{
            throw new IllegalStateException("didnt draft yet");
        }

    }

    public void finishMatch(){
        if(status == MatchStatus.IN_PROGRESS){
            status = MatchStatus.FINISHED;
            finished = true;
        }else{
            throw new IllegalStateException("didnt draft yet");
        }
    }
}
