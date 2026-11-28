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

/** One card of a server-generated draft offer (private to its player). */
@Entity
@Table(name = "match_draft_offers")
public class MatchDraftOfferEntity {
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

    @Column(name = "option_number", nullable = false)
    private int optionNumber;

    protected MatchDraftOfferEntity() {
    }

    public MatchDraftOfferEntity(UUID matchId, PlayerSide playerSide, int setNumber, int pickNumber,
                                 String characterId, int optionNumber) {
        this.id = UUID.randomUUID();
        this.matchId = Objects.requireNonNull(matchId, "matchId");
        this.playerSide = Objects.requireNonNull(playerSide, "playerSide");
        this.setNumber = setNumber;
        this.pickNumber = pickNumber;
        this.characterId = Objects.requireNonNull(characterId, "characterId");
        this.optionNumber = optionNumber;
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

    public int getOptionNumber() {
        return optionNumber;
    }
}
