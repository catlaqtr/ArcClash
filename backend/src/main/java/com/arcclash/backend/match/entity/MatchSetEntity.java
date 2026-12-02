package com.arcclash.backend.match.entity;

import com.arcclash.backend.game.duel.DuelSet;
import com.arcclash.backend.game.duel.PlayerSide;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.Objects;
import java.util.UUID;

/** Score of one set and its initial tie-priority holder (the current holder is derived). */
@Entity
@Table(name = "match_sets")
public class MatchSetEntity {
    @Id
    private UUID id;

    @Column(name = "match_id", nullable = false)
    private UUID matchId;

    @Column(name = "set_number", nullable = false)
    private int setNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "initial_priority_holder", nullable = false)
    private PlayerSide initialPriorityHolder;

    @Column(name = "player_one_wins", nullable = false)
    private int playerOneWins;

    @Column(name = "player_two_wins", nullable = false)
    private int playerTwoWins;

    @Enumerated(EnumType.STRING)
    @Column(name = "winner_side")
    private PlayerSide winnerSide;

    protected MatchSetEntity() {
    }

    public MatchSetEntity(UUID matchId, int setNumber, PlayerSide initialPriorityHolder) {
        this.id = UUID.randomUUID();
        this.matchId = Objects.requireNonNull(matchId, "matchId");
        this.setNumber = setNumber;
        this.initialPriorityHolder = Objects.requireNonNull(initialPriorityHolder, "initialPriorityHolder");
    }

    public DuelSet toDomain() {
        return DuelSet.restore(initialPriorityHolder, playerOneWins, playerTwoWins);
    }

    /** Copies the score of the domain set after a duel. */
    public void recordScore(DuelSet set) {
        playerOneWins = set.getPlayerOneWins();
        playerTwoWins = set.getPlayerTwoWins();
        winnerSide = set.getWinner();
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

    public PlayerSide getInitialPriorityHolder() {
        return initialPriorityHolder;
    }

    public int getPlayerOneWins() {
        return playerOneWins;
    }

    public int getPlayerTwoWins() {
        return playerTwoWins;
    }

    public int wins(PlayerSide side) {
        return side == PlayerSide.PLAYER_ONE ? playerOneWins : playerTwoWins;
    }

    public PlayerSide getWinnerSide() {
        return winnerSide;
    }
}
