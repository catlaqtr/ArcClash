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

/** One draft pick (private to its player until the fighter is revealed in a duel). */
@Entity
@Table(name = "match_draft_picks")
public class MatchDraftPickEntity {
    @Id
    private UUID id;

    @Column(name = "match_id", nullable = false)
    private UUID matchId;

    @Enumerated(EnumType.STRING)
    @Column(name = "player_side", nullable = false)
    private PlayerSide playerSide;

    @Column(name = "set_number", nullable = false)
    private int setNumber;

    @Column(name = "pick_number", nullable = false)
    private int pickNumber;

    @Column(name = "character_id", nullable = false)
    private String characterId;

    protected MatchDraftPickEntity() {
    }

    public MatchDraftPickEntity(UUID matchId, PlayerSide playerSide, int setNumber, int pickNumber, String characterId) {
        this.id = UUID.randomUUID();
        this.matchId = Objects.requireNonNull(matchId, "matchId");
        this.playerSide = Objects.requireNonNull(playerSide, "playerSide");
        this.setNumber = setNumber;
        this.pickNumber = pickNumber;
        this.characterId = Objects.requireNonNull(characterId, "characterId");
    }

    public UUID getId() {
        return id;
    }

    public UUID getMatchId() {
        return matchId;
    }

    public PlayerSide getPlayerSide() {
        return playerSide;
    }

    public int getSetNumber() {
        return setNumber;
    }

    public int getPickNumber() {
        return pickNumber;
    }

    public String getCharacterId() {
        return characterId;
    }
}
