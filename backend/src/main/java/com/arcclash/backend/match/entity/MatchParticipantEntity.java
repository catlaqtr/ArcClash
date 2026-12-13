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

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * A seat in a match. A human holds a participant token (only its hash is stored); the CPU never does.
 *
 * <p>The token columns are never written through this entity after insert: they change only through
 * the conditional updates in {@code MatchParticipantRepository}, so a stale managed copy can never
 * overwrite a token replacement or the record of the token's first use.
 */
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

    @Column(name = "access_token_hash", updatable = false)
    private String accessTokenHash;

    @Column(name = "access_token_used_at", updatable = false)
    private OffsetDateTime accessTokenUsedAt;

    @Column(name = "cpu_strategy")
    private String cpuStrategy;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "deck_snapshot", nullable = false)
    private String deckSnapshot;

    @Column(name = "cpu_deck_id", updatable = false)
    private String cpuDeckId;

    @Column(name = "cpu_deck_randomized", nullable = false, updatable = false)
    private boolean cpuDeckRandomized;

    @Column(name = "cpu_personality_randomized", nullable = false, updatable = false)
    private boolean cpuPersonalityRandomized;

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

    /**
     * An E7 CPU (ADR-0010): its ladder strategy id, the catalogued deck whose card list
     * {@code deckSnapshot} pins, and whether the player asked for a random personality or deck.
     */
    public static MatchParticipantEntity configuredCpu(UUID matchId, PlayerSide seat, String cpuStrategy,
                                                       String deckSnapshot, String cpuDeckId, boolean deckRandomized,
                                                       boolean personalityRandomized) {
        MatchParticipantEntity participant = cpu(matchId, seat, cpuStrategy, deckSnapshot);
        participant.cpuDeckId = Objects.requireNonNull(cpuDeckId, "cpuDeckId");
        participant.cpuDeckRandomized = deckRandomized;
        participant.cpuPersonalityRandomized = personalityRandomized;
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

    /** When the current token first authorized a request; {@code null} while it is unused. */
    public OffsetDateTime getAccessTokenUsedAt() {
        return accessTokenUsedAt;
    }

    public String getCpuStrategy() {
        return cpuStrategy;
    }

    public String getDeckSnapshot() {
        return deckSnapshot;
    }

    /** E7: the catalogued CPU deck, or {@code null} for a human or an earlier CPU. */
    public String getCpuDeckId() {
        return cpuDeckId;
    }

    public boolean isCpuDeckRandomized() {
        return cpuDeckRandomized;
    }

    public boolean isCpuPersonalityRandomized() {
        return cpuPersonalityRandomized;
    }
}
