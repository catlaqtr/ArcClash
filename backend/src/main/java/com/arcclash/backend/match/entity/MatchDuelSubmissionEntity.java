package com.arcclash.backend.match.entity;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * A secret duel commitment. Hidden from the opponent until its duel is resolved; only legal,
 * accepted commitments are ever stored, so rejected submissions consume nothing.
 */
@Entity
@Table(name = "match_duel_submissions")
public class MatchDuelSubmissionEntity {
    @Id
    private UUID id;

    @Column(name = "duel_id", nullable = false)
    private UUID duelId;

    @Column(name = "match_id", nullable = false)
    private UUID matchId;

    @Column(name = "set_number", nullable = false)
    private int setNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "player_side", nullable = false)
    private PlayerSide playerSide;

    @Column(name = "character_id", nullable = false)
    private String characterId;

    @Enumerated(EnumType.STRING)
    @Column(name = "stance", nullable = false)
    private Stance stance;

    @Column(name = "magic_id")
    private String magicId;

    @Column(name = "submitted_at", nullable = false)
    private OffsetDateTime submittedAt;

    protected MatchDuelSubmissionEntity() {
    }

    public MatchDuelSubmissionEntity(MatchDuelEntity duel, PlayerSide playerSide, String characterId, Stance stance,
                                     String magicId, OffsetDateTime now) {
        this.id = UUID.randomUUID();
        this.duelId = duel.getId();
        this.matchId = duel.getMatchId();
        this.setNumber = duel.getSetNumber();
        this.playerSide = Objects.requireNonNull(playerSide, "playerSide");
        this.characterId = Objects.requireNonNull(characterId, "characterId");
        this.stance = Objects.requireNonNull(stance, "stance");
        this.magicId = magicId;
        this.submittedAt = Objects.requireNonNull(now, "now");
    }

    /** True if this stored commitment is exactly the given one (used for idempotent replays). */
    public boolean matches(String characterId, Stance stance, String magicId) {
        return this.characterId.equals(characterId) && this.stance == stance && Objects.equals(this.magicId, magicId);
    }

    public UUID getId() {
        return id;
    }

    public UUID getDuelId() {
        return duelId;
    }

    public UUID getMatchId() {
        return matchId;
    }

    public int getSetNumber() {
        return setNumber;
    }

    public PlayerSide getPlayerSide() {
        return playerSide;
    }

    public String getCharacterId() {
        return characterId;
    }

    public Stance getStance() {
        return stance;
    }

    public String getMagicId() {
        return magicId;
    }

    public OffsetDateTime getSubmittedAt() {
        return submittedAt;
    }
}
