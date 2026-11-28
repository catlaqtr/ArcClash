package com.arcclash.backend.game.match;

import com.arcclash.backend.game.duel.DuelSet;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.random.RandomSource;

import java.util.Objects;

/**
 * Match-level score. Quick Duel is one set; Championship is first to two sets (LOCKED).
 * Each new set starts with a randomly chosen tie-priority holder.
 */
public class GameMatch {
    private final MatchMode mode;
    private final RandomSource random;
    private int playerOneSetWins;
    private int playerTwoSetWins;
    private int setNumber;
    private DuelSet currentSet;
    private boolean finished;

    public GameMatch(MatchMode mode, RandomSource random) {
        this.mode = Objects.requireNonNull(mode, "mode");
        this.random = Objects.requireNonNull(random, "random");
        this.setNumber = 1;
        this.currentSet = DuelSet.withRandomPriority(random);
    }

    /**
     * Rebuilds a match score from persisted state.
     *
     * @param currentSet the set in progress, or the last set once the match is finished
     */
    public static GameMatch restore(MatchMode mode, RandomSource random, int playerOneSetWins, int playerTwoSetWins,
                                    DuelSet currentSet) {
        GameMatch match = new GameMatch(mode, random);
        int setsToWin = mode.setsToWin();
        if (playerOneSetWins < 0 || playerTwoSetWins < 0 || playerOneSetWins > setsToWin || playerTwoSetWins > setsToWin
                || (playerOneSetWins == setsToWin && playerTwoSetWins == setsToWin)) {
            throw new IllegalArgumentException("invalid match score");
        }
        match.playerOneSetWins = playerOneSetWins;
        match.playerTwoSetWins = playerTwoSetWins;
        match.finished = playerOneSetWins == setsToWin || playerTwoSetWins == setsToWin;
        match.setNumber = match.finished ? playerOneSetWins + playerTwoSetWins : playerOneSetWins + playerTwoSetWins + 1;
        match.currentSet = Objects.requireNonNull(currentSet, "currentSet");
        return match;
    }

    /** The match winner, or {@code null} while the match is in progress. */
    public PlayerSide getWinner() {
        if (!finished) {
            return null;
        }
        return playerOneSetWins > playerTwoSetWins ? PlayerSide.PLAYER_ONE : PlayerSide.PLAYER_TWO;
    }

    /** Scores the finished current set and either finishes the match or starts the next set. */
    public void completeSet() {
        if (finished) {
            throw new IllegalStateException("match is already finished");
        }
        if (!currentSet.isFinished()) {
            throw new IllegalStateException("current set is not finished");
        }
        if (currentSet.getWinner() == PlayerSide.PLAYER_ONE) {
            playerOneSetWins++;
        } else {
            playerTwoSetWins++;
        }
        int setsToWin = mode.setsToWin();
        if (playerOneSetWins == setsToWin || playerTwoSetWins == setsToWin) {
            finished = true;
        } else {
            setNumber++;
            currentSet = DuelSet.withRandomPriority(random);
        }
    }

    public MatchMode getMode() {
        return mode;
    }

    public boolean isFinished() {
        return finished;
    }

    public int getPlayerOneSetWins() {
        return playerOneSetWins;
    }

    public int getPlayerTwoSetWins() {
        return playerTwoSetWins;
    }

    /** 1-based number of the current (or, once finished, last) set. */
    public int getSetNumber() {
        return setNumber;
    }

    public DuelSet getCurrentSet() {
        return currentSet;
    }
}
