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

/**
 * A stored event option for a duel: the single server-random event for duel 1, or one of the two
 * options offered to the previous duel's loser. Stored before it is shown, so it is never re-rolled.
 */
@Entity
@Table(name = "match_event_offers")
public class MatchEventOfferEntity {
    @Id
    private UUID id;

    @Column(name = "match_id", nullable = false)
    private UUID matchId;

    @Column(name = "set_number", nullable = false)
    private int setNumber;

    @Column(name = "duel_number", nullable = false)
    private int duelNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "chooser_side")
    private PlayerSide chooserSide;

    @Column(name = "option_number", nullable = false)
    private int optionNumber;

    @Column(name = "event_id", nullable = false)
    private String eventId;

    protected MatchEventOfferEntity() {
    }

    public MatchEventOfferEntity(UUID matchId, int setNumber, int duelNumber, PlayerSide chooserSide,
                                 int optionNumber, String eventId) {
        this.id = UUID.randomUUID();
        this.matchId = Objects.requireNonNull(matchId, "matchId");
        this.setNumber = setNumber;
        this.duelNumber = duelNumber;
        this.chooserSide = chooserSide;
        this.optionNumber = optionNumber;
        this.eventId = Objects.requireNonNull(eventId, "eventId");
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

    public PlayerSide getChooserSide() {
        return chooserSide;
    }

    public int getOptionNumber() {
        return optionNumber;
    }

    public String getEventId() {
        return eventId;
    }
}
