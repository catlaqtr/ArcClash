package com.arcclash.backend.match.entity;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.match.model.ParticipantKind;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Objects;
import java.util.UUID;

/** A seat in a match. A human holds a participant token (only its hash is stored); the CPU never does. */
@Entity
@Table(name = "match_participants")
public class MatchParticipantEntity {
    @Id
    private UUID id;

    @Column(name = "match_id", nullable = false)
    private UUID matchId;

    @Enumerated(EnumType.STRING)
    @Column(name = "seat", nullable = false)
    private PlayerSide seat;

    @Enumerated(EnumType.STRING)
    @Column(name = "kind", nullable = false)
    private ParticipantKind kind;

    @Column(name = "access_token_hash")
    private String accessTokenHash;

    @Column(name = "cpu_strategy")
    private String cpuStrategy;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "deck_snapshot", nullable = false)
    private String deckSnapshot;

    protected MatchParticipantEntity() {
    }

    public static MatchParticipantEntity human(UUID matchId, PlayerSide seat, String accessTokenHash, String deckSnapshot) {
        MatchParticipantEntity participant = base(matchId, seat, ParticipantKind.HUMAN, deckSnapshot);
        participant.accessTokenHash = Objects.requireNonNull(accessTokenHash, "accessTokenHash");
        return participant;
    }

    public static MatchParticipantEntity cpu(UUID matchId, PlayerSide seat, String cpuStrategy, String deckSnapshot) {
        MatchParticipantEntity participant = base(matchId, seat, ParticipantKind.CPU, deckSnapshot);
        participant.cpuStrategy = Objects.requireNonNull(cpuStrategy, "cpuStrategy");
        return participant;
    }

    private static MatchParticipantEntity base(UUID matchId, PlayerSide seat, ParticipantKind kind, String deckSnapshot) {
        MatchParticipantEntity participant = new MatchParticipantEntity();
        participant.id = UUID.randomUUID();
        participant.matchId = Objects.requireNonNull(matchId, "matchId");
        participant.seat = Objects.requireNonNull(seat, "seat");
        participant.kind = kind;
        participant.deckSnapshot = Objects.requireNonNull(deckSnapshot, "deckSnapshot");
        return participant;
    }

    /** Replaces the human's token hash (used when a creation retry re-issues the token). */
    public void replaceAccessTokenHash(String newHash) {
        if (kind != ParticipantKind.HUMAN) {
            throw new IllegalStateException("only a human participant has a token");
        }
        accessTokenHash = Objects.requireNonNull(newHash, "newHash");
    }

    public UUID getId() {
        return id;
    }

    public UUID getMatchId() {
        return matchId;
    }

    public PlayerSide getSeat() {
        return seat;
    }

    public ParticipantKind getKind() {
        return kind;
    }

    public String getAccessTokenHash() {
        return accessTokenHash;
    }

    public String getCpuStrategy() {
        return cpuStrategy;
    }

    public String getDeckSnapshot() {
        return deckSnapshot;
    }
}
