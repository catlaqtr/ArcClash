package com.arcclash.backend.game.match;

import com.arcclash.backend.game.duel.DuelSet;
import com.arcclash.backend.game.duel.PlayerSide;
import org.junit.jupiter.api.Test;

import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_ONE;
import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_TWO;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class GameMatchTest {

    private static void winSet(DuelSet set, PlayerSide winner) {
        while (!set.isFinished()) {
            set.recordWin(winner);
        }
    }

    @Test
    void quickDuelEndsAfterOneSet() {
        GameMatch match = new GameMatch(MatchMode.QUICK_DUEL, bound -> 0);
        winSet(match.getCurrentSet(), PLAYER_ONE);

        match.completeSet();

        assertThat(match.isFinished()).isTrue();
        assertThat(match.getWinner()).isEqualTo(PLAYER_ONE);
        assertThat(match.getSetNumber()).isEqualTo(1);
    }

    @Test
    void championshipIsFirstToTwoSetsWithAFreshSetEachTime() {
        GameMatch match = new GameMatch(MatchMode.CHAMPIONSHIP, bound -> 0);
        DuelSet first = match.getCurrentSet();
        winSet(first, PLAYER_TWO);
        match.completeSet();

        assertThat(match.isFinished()).isFalse();
        assertThat(match.getWinner()).isNull();
        assertThat(match.getSetNumber()).isEqualTo(2);
        assertThat(match.getCurrentSet()).isNotSameAs(first);
        assertThat(match.getCurrentSet().getDuelsPlayed()).isZero();

        winSet(match.getCurrentSet(), PLAYER_ONE);
        match.completeSet();
        assertThat(match.getSetNumber()).isEqualTo(3);

        winSet(match.getCurrentSet(), PLAYER_TWO);
        match.completeSet();

        assertThat(match.isFinished()).isTrue();
        assertThat(match.getPlayerOneSetWins()).isEqualTo(1);
        assertThat(match.getPlayerTwoSetWins()).isEqualTo(2);
        assertThat(match.getWinner()).isEqualTo(PLAYER_TWO);
    }

    @Test
    void eachSetDrawsItsInitialPriorityHolderFromTheRandomSource() {
        int[] draws = {1, 0};
        int[] next = {0};
        GameMatch match = new GameMatch(MatchMode.CHAMPIONSHIP, bound -> draws[next[0]++]);
        assertThat(match.getCurrentSet().getPriorityHolder()).isEqualTo(PLAYER_TWO);

        winSet(match.getCurrentSet(), PLAYER_ONE);
        match.completeSet();

        assertThat(match.getCurrentSet().getPriorityHolder()).isEqualTo(PLAYER_ONE);
    }

    @Test
    void setCannotBeCompletedEarlyOrAfterTheMatchEnds() {
        GameMatch match = new GameMatch(MatchMode.QUICK_DUEL, bound -> 0);
        assertThatThrownBy(match::completeSet).isInstanceOf(IllegalStateException.class);

        winSet(match.getCurrentSet(), PLAYER_ONE);
        match.completeSet();
        assertThatThrownBy(match::completeSet).isInstanceOf(IllegalStateException.class);
    }

    @Test
    void modeDefinesSetsToWinAndMaximumSets() {
        assertThat(MatchMode.QUICK_DUEL.setsToWin()).isEqualTo(1);
        assertThat(MatchMode.QUICK_DUEL.maxSets()).isEqualTo(1);
        assertThat(MatchMode.CHAMPIONSHIP.setsToWin()).isEqualTo(2);
        assertThat(MatchMode.CHAMPIONSHIP.maxSets()).isEqualTo(3);
    }

    @Test
    void restoreRebuildsScoreAndSetNumber() {
        GameMatch inProgress = GameMatch.restore(MatchMode.CHAMPIONSHIP, bound -> 0, 1, 0, DuelSet.restore(PLAYER_TWO, 1, 2));
        assertThat(inProgress.isFinished()).isFalse();
        assertThat(inProgress.getSetNumber()).isEqualTo(2);
        assertThat(inProgress.getCurrentSet().getPlayerTwoWins()).isEqualTo(2);

        GameMatch quickInProgress = GameMatch.restore(MatchMode.QUICK_DUEL, bound -> 0, 0, 0, DuelSet.restore(PLAYER_ONE, 2, 2));
        winSet(quickInProgress.getCurrentSet(), PLAYER_TWO);
        quickInProgress.completeSet();
        assertThat(quickInProgress.getWinner()).isEqualTo(PLAYER_TWO);

        GameMatch finished = GameMatch.restore(MatchMode.QUICK_DUEL, bound -> 0, 1, 0, DuelSet.restore(PLAYER_ONE, 3, 0));
        assertThat(finished.isFinished()).isTrue();
        assertThat(finished.getSetNumber()).isEqualTo(1);
        assertThat(finished.getWinner()).isEqualTo(PLAYER_ONE);
        assertThatThrownBy(() -> GameMatch.restore(MatchMode.QUICK_DUEL, bound -> 0, 2, 0, DuelSet.restore(PLAYER_ONE, 0, 0)))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
