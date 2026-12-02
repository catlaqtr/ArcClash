package com.arcclash.backend.match.entity;

import com.arcclash.backend.game.duel.PlayerSide;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.Objects;
import java.util.UUID;

/** One of a player's two selected magic cards for a set, in slot 1 or 2 (private until committed in a duel). */
@Entity
@Table(name = "match_magic_selections")
public class MatchMagicSelectionEntity {
    @Id
    private UUID id;

    @Column(name = "match_id", nullable = false)
    private UUID matchId;

    @Column(name = "set_number", nullable = false)
    private int setNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "player_side", nullable = false)
    private PlayerSide playerSide;

    @Column(name = "slot", nullable = false)
    private int slot;

    @Column(name = "magic_id", nullable = false)
    private String magicId;

    protected MatchMagicSelectionEntity() {
    }

    public MatchMagicSelectionEntity(UUID matchId, int setNumber, PlayerSide playerSide, int slot, String magicId) {
        if (slot < 1 || slot > 2) {
            throw new IllegalArgumentException("magic slot must be 1 or 2");
        }
        this.id = UUID.randomUUID();
        this.matchId = Objects.requireNonNull(matchId, "matchId");
        this.setNumber = setNumber;
        this.playerSide = Objects.requireNonNull(playerSide, "playerSide");
        this.slot = slot;
        this.magicId = Objects.requireNonNull(magicId, "magicId");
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

    public PlayerSide getPlayerSide() {
        return playerSide;
    }

    public int getSlot() {
        return slot;
    }

    public String getMagicId() {
        return magicId;
    }
}
