package com.arcclash.backend.game.duel;

import com.arcclash.backend.game.random.SeededRandomSource;
import org.junit.jupiter.api.Test;

import java.util.EnumSet;
import java.util.Set;

import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_ONE;
import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_TWO;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DuelSetTest {

    @Test
    void firstPlayerToThreeWinsTakesTheSet() {
        DuelSet set = new DuelSet(PLAYER_ONE);
        set.recordWin(PLAYER_ONE);
        set.recordWin(PLAYER_TWO);
        set.recordWin(PLAYER_TWO);
        set.recordWin(PLAYER_ONE);
        assertThat(set.isFinished()).isFalse();
        assertThat(set.getWinner()).isNull();

        set.recordWin(PLAYER_TWO);

        assertThat(set.isFinished()).isTrue();
        assertThat(set.getWinner()).isEqualTo(PLAYER_TWO);
        assertThat(set.getDuelsPlayed()).isEqualTo(5);
        assertThat(set.getPlayerOneWins()).isEqualTo(2);
        assertThat(set.getPlayerTwoWins()).isEqualTo(3);
    }

    @Test
    void noDuelCanBeRecordedAfterTheSetEnds() {
        DuelSet set = new DuelSet(PLAYER_ONE);
        set.recordWin(PLAYER_ONE);
        set.recordWin(PLAYER_ONE);
        set.recordWin(PLAYER_ONE);

        assertThatThrownBy(() -> set.recordWin(PLAYER_TWO)).isInstanceOf(IllegalStateException.class);
        assertThat(set.getPlayerTwoWins()).isZero();
    }

    @Test
    void rejectsMissingWinner() {
        assertThatThrownBy(() -> new DuelSet(PLAYER_ONE).recordWin(null)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void priorityMarkerPassesToTheOtherPlayerAfterEveryDuel() {
        DuelSet set = new DuelSet(PLAYER_TWO);
        assertThat(set.getPriorityHolder()).isEqualTo(PLAYER_TWO);

        set.recordWin(PLAYER_ONE);
        assertThat(set.getPriorityHolder()).isEqualTo(PLAYER_ONE);

        set.recordWin(PLAYER_ONE);
        assertThat(set.getPriorityHolder()).as("passes regardless of who won").isEqualTo(PLAYER_TWO);

        set.recordWin(PLAYER_TWO);
        assertThat(set.getPriorityHolder()).isEqualTo(PLAYER_ONE);
    }

    @Test
    void randomStartUsesTheRandomSource() {
        assertThat(DuelSet.withRandomPriority(bound -> 0).getPriorityHolder()).isEqualTo(PLAYER_ONE);
        assertThat(DuelSet.withRandomPriority(bound -> 1).getPriorityHolder()).isEqualTo(PLAYER_TWO);

        SeededRandomSource random = new SeededRandomSource(42);
        Set<PlayerSide> holders = EnumSet.noneOf(PlayerSide.class);
        for (int i = 0; i < 50; i++) {
            holders.add(DuelSet.withRandomPriority(random).getPriorityHolder());
        }
        assertThat(holders).containsExactlyInAnyOrder(PLAYER_ONE, PLAYER_TWO);
    }

    @Test
    void restoreDerivesTheCurrentPriorityHolderFromDuelsPlayed() {
        assertThat(DuelSet.restore(PLAYER_ONE, 0, 0).getPriorityHolder()).isEqualTo(PLAYER_ONE);
        assertThat(DuelSet.restore(PLAYER_ONE, 1, 0).getPriorityHolder()).isEqualTo(PLAYER_TWO);
        assertThat(DuelSet.restore(PLAYER_ONE, 1, 1).getPriorityHolder()).isEqualTo(PLAYER_ONE);
        assertThat(DuelSet.restore(PLAYER_TWO, 2, 1).getPriorityHolder()).isEqualTo(PLAYER_ONE);

        DuelSet restored = DuelSet.restore(PLAYER_TWO, 2, 2);
        DuelSet played = new DuelSet(PLAYER_TWO);
        played.recordWin(PLAYER_ONE);
        played.recordWin(PLAYER_TWO);
        played.recordWin(PLAYER_ONE);
        played.recordWin(PLAYER_TWO);
        assertThat(restored.getPriorityHolder()).isEqualTo(played.getPriorityHolder());
        assertThat(restored.getPlayerOneWins()).isEqualTo(2);
        assertThat(restored.isFinished()).isFalse();
        assertThat(DuelSet.restore(PLAYER_ONE, 3, 1).getWinner()).isEqualTo(PLAYER_ONE);
    }

    @Test
    void restoreRejectsImpossibleScores() {
        assertThatThrownBy(() -> DuelSet.restore(PLAYER_ONE, 4, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> DuelSet.restore(PLAYER_ONE, 3, 3)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> DuelSet.restore(PLAYER_ONE, -1, 0)).isInstanceOf(IllegalArgumentException.class);
    }
}
