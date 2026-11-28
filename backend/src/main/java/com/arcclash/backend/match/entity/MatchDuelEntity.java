package com.arcclash.backend.match.entity;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.TieBreak;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

/** One duel: its public event and, once resolved, the immutable result. */
@Entity
@Table(name = "match_duels")
public class MatchDuelEntity {
    @Id
    private UUID id;

    @Column(name = "match_id", nullable = false)
    private UUID matchId;

    @Column(name = "set_number", nullable = false)
    private int setNumber;

    @Column(name = "duel_number", nullable = false)
    private int duelNumber;

    @Column(name = "event_id", nullable = false)
    private String eventId;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority_holder", nullable = false)
    private PlayerSide priorityHolder;

    @Enumerated(EnumType.STRING)
    @Column(name = "winner_side")
    private PlayerSide winnerSide;

    @Enumerated(EnumType.STRING)
    @Column(name = "tie_break")
    private TieBreak tieBreak;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "resolution")
    private String resolution;

    @Column(name = "resolved_at")
    private OffsetDateTime resolvedAt;

    protected MatchDuelEntity() {
    }

    public MatchDuelEntity(UUID matchId, int setNumber, int duelNumber, String eventId, PlayerSide priorityHolder) {
        this.id = UUID.randomUUID();
        this.matchId = Objects.requireNonNull(matchId, "matchId");
        this.setNumber = setNumber;
        this.duelNumber = duelNumber;
        this.eventId = Objects.requireNonNull(eventId, "eventId");
        this.priorityHolder = Objects.requireNonNull(priorityHolder, "priorityHolder");
    }

    /** Stores the result. A duel is resolved exactly once. */
    public void resolve(PlayerSide winner, TieBreak tieBreak, String resolutionJson, OffsetDateTime now) {
        if (isResolved()) {
            throw new IllegalStateException("duel " + id + " is already resolved");
        }
        this.winnerSide = Objects.requireNonNull(winner, "winner");
        this.tieBreak = Objects.requireNonNull(tieBreak, "tieBreak");
        this.resolution = Objects.requireNonNull(resolutionJson, "resolutionJson");
        this.resolvedAt = Objects.requireNonNull(now, "now");
    }

    public boolean isResolved() {
        return winnerSide != null;
    }

    public UUID getId() {
        return id;
    }

    public UUID getMatchId() {
        return matchId;
    }

    public int getSetNumber() {
        return setNumber;
    }

    public int getDuelNumber() {
        return duelNumber;
    }

    public String getEventId() {
        return eventId;
    }

    public PlayerSide getPriorityHolder() {
        return priorityHolder;
    }

    public PlayerSide getWinnerSide() {
        return winnerSide;
    }

    public TieBreak getTieBreak() {
        return tieBreak;
    }

    public String getResolution() {
        return resolution;
    }

    public OffsetDateTime getResolvedAt() {
        return resolvedAt;
    }
}
