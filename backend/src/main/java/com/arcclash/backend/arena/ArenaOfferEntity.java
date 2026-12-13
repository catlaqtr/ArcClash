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

/** One offered card of a run's deck draft (private to the run's player); stored when drawn. */
@Entity
@Table(name = "arena_offers")
public class ArenaOfferEntity {
    @Id
    private UUID id;

    @Column(name = "run_id", nullable = false, updatable = false)
    private UUID runId;

    @Enumerated(EnumType.STRING)
    @Column(name = "kind", nullable = false, updatable = false)
    private ArenaCardKind kind;

    @Column(name = "pick_number", nullable = false, updatable = false)
    private int pickNumber;

    @Column(name = "slot", nullable = false, updatable = false)
    private int slot;

    @Column(name = "card_id", nullable = false, updatable = false)
    private String cardId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    protected ArenaOfferEntity() {
    }

    public ArenaOfferEntity(UUID runId, ArenaCardKind kind, int pickNumber, int slot, String cardId,
                            OffsetDateTime createdAt) {
        this.id = UUID.randomUUID();
        this.runId = Objects.requireNonNull(runId, "runId");
        this.kind = Objects.requireNonNull(kind, "kind");
        this.pickNumber = pickNumber;
        this.slot = slot;
        this.cardId = Objects.requireNonNull(cardId, "cardId");
        this.createdAt = createdAt;
    }

    public UUID getRunId() {
        return runId;
    }

    public ArenaCardKind getKind() {
        return kind;
    }

    public int getPickNumber() {
        return pickNumber;
    }

    public int getSlot() {
        return slot;
    }

    public String getCardId() {
        return cardId;
    }
}
