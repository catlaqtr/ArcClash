package com.arcclash.backend.match.entity;

import com.arcclash.backend.game.duel.PlayerSide;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "match_draft_picks")
public class MatchDraftPickEntity {
    @Id
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "match_id", nullable = false)
    private MatchEntity match;

    @Enumerated(EnumType.STRING)
    @Column(name = "player_side",nullable = false)
    private PlayerSide playerSide;

    @Column(name="set_number",nullable = false)
    private int setNumber;
    @Column(name="pick_number",nullable = false)
    private int pickNumber;
    @Column(name="character_id",nullable = false)
    private String characterId;

    protected MatchDraftPickEntity() {
    }

    public MatchDraftPickEntity(MatchEntity match, PlayerSide playerSide, int setNumber, int pickNumber, String characterId) {
        this.match = match;
        this.playerSide = playerSide;
        this.setNumber = setNumber;
        this.pickNumber = pickNumber;
        this.characterId = characterId;
        id = UUID.randomUUID();
    }

    public UUID getId() {
        return id;
    }

    public MatchEntity getMatch() {
        return match;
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
