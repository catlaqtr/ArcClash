package com.arcclash.backend.game.duel;

import com.arcclash.backend.game.random.RandomSource;

import java.util.Objects;

/**
 * Score of one set: first player to {@value #WINS_TO_WIN_SET} duel wins takes the set (LOCKED),
 * so a set lasts at most five duels.
 *
 * <p>Also holds the alternating tie-priority marker (PROVISIONAL, decision D4): a random holder
 * is chosen at set start, the holder wins a duel in which Duel Power and final SPD are both
 * tied, and the marker passes to the other player after every duel.
 */
public class DuelSet {
    public static final int WINS_TO_WIN_SET = 3;

    private int playerOneWins;
    private int playerTwoWins;
    private PlayerSide priorityHolder;

    public DuelSet(PlayerSide initialPriorityHolder) {
        this.priorityHolder = Objects.requireNonNull(initialPriorityHolder, "initialPriorityHolder");
    }

    /**
     * Rebuilds a set from persisted state. The current priority holder follows from the initial
     * holder and the number of duels played, because the marker passes after every duel.
     */
    public static DuelSet restore(PlayerSide initialPriorityHolder, int playerOneWins, int playerTwoWins) {
        if (playerOneWins < 0 || playerTwoWins < 0 || playerOneWins > WINS_TO_WIN_SET || playerTwoWins > WINS_TO_WIN_SET
                || (playerOneWins == WINS_TO_WIN_SET && playerTwoWins == WINS_TO_WIN_SET)) {
            throw new IllegalArgumentException("invalid set score");
        }
        DuelSet set = new DuelSet(initialPriorityHolder);
        set.playerOneWins = playerOneWins;
        set.playerTwoWins = playerTwoWins;
        if ((playerOneWins + playerTwoWins) % 2 == 1) {
            set.priorityHolder = initialPriorityHolder.opponent();
        }
        return set;
    }

    /** Starts a set with the priority marker given to a randomly chosen player. */
    public static DuelSet withRandomPriority(RandomSource random) {
        Objects.requireNonNull(random, "random");
        return new DuelSet(PlayerSide.values()[random.nextInt(PlayerSide.values().length)]);
    }

    /** Records the winner of a duel and passes the priority marker to the other player. */
    public void recordWin(PlayerSide winner) {
        if (winner == null) {
            throw new IllegalArgumentException("winner is required");
        }
        if (isFinished()) {
            throw new IllegalStateException("set is already finished");
        }
        if (winner == PlayerSide.PLAYER_ONE) {
            playerOneWins++;
        } else {
            playerTwoWins++;
        }
        priorityHolder = priorityHolder.opponent();
    }

    public int getPlayerOneWins() {
        return playerOneWins;
    }

    public int getPlayerTwoWins() {
        return playerTwoWins;
    }

    public int getDuelsPlayed() {
        return playerOneWins + playerTwoWins;
    }

    /** Holder of the tie-priority marker for the next duel. */
    public PlayerSide getPriorityHolder() {
        return priorityHolder;
    }

    public boolean isFinished() {
        return playerOneWins == WINS_TO_WIN_SET || playerTwoWins == WINS_TO_WIN_SET;
    }

    /** The set winner, or {@code null} while the set is in progress. */
    public PlayerSide getWinner() {
        if (playerOneWins == WINS_TO_WIN_SET) {
            return PlayerSide.PLAYER_ONE;
        }
        if (playerTwoWins == WINS_TO_WIN_SET) {
            return PlayerSide.PLAYER_TWO;
        }
        return null;
    }
}
