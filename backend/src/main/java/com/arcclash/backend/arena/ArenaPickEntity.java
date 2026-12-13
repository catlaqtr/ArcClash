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

/** One card the player picked for the run's temporary deck. */
@Entity
@Table(name = "arena_picks")
public class ArenaPickEntity {
    @Id
    private UUID id;

    @Column(name = "run_id", nullable = false, updatable = false)
    private UUID runId;

    @Enumerated(EnumType.STRING)
    @Column(name = "kind", nullable = false, updatable = false)
    private ArenaCardKind kind;

    @Column(name = "pick_number", nullable = false, updatable = false)
    private int pickNumber;

    @Column(name = "card_id", nullable = false, updatable = false)
    private String cardId;

    @Column(name = "picked_at", nullable = false, updatable = false)
    private OffsetDateTime pickedAt;

    protected ArenaPickEntity() {
    }

    public ArenaPickEntity(UUID runId, ArenaCardKind kind, int pickNumber, String cardId, OffsetDateTime pickedAt) {
        this.id = UUID.randomUUID();
        this.runId = Objects.requireNonNull(runId, "runId");
        this.kind = Objects.requireNonNull(kind, "kind");
        this.pickNumber = pickNumber;
        this.cardId = Objects.requireNonNull(cardId, "cardId");
        this.pickedAt = pickedAt;
    }

    public ArenaCardKind getKind() {
        return kind;
    }

    public int getPickNumber() {
        return pickNumber;
    }

    public String getCardId() {
        return cardId;
    }
}
