package com.arcclash.backend.game.match;

import com.arcclash.backend.game.duel.DuelSet;
import com.arcclash.backend.game.duel.PlayerSide;

import com.arcclash.backend.game.match.GameMatch;
import com.arcclash.backend.game.match.MatchMode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GameMatchTest {

    @Test
    public void gameMatch(){
        GameMatch match = new GameMatch(MatchMode.QUICK_DUEL);
        match.isFinished();
        DuelSet set = match.getCurrentSet();
        set.recordWin(PlayerSide.PLAYER_ONE);
        set.recordWin(PlayerSide.PLAYER_ONE);
        set.recordWin(PlayerSide.PLAYER_ONE);
        match.completeSet();
        assertTrue(match.isFinished());
        assertEquals(PlayerSide.PLAYER_ONE, match.getWinner());

        GameMatch match1 = new GameMatch(MatchMode.CHAMPIONSHIP);
        DuelSet set1 = match1.getCurrentSet();
        set1.recordWin(PlayerSide.PLAYER_ONE);
        set1.recordWin(PlayerSide.PLAYER_TWO);
        match1.getCurrentSet();
        set1.recordWin(PlayerSide.PLAYER_TWO);
        set1.recordWin(PlayerSide.PLAYER_TWO);
        match1.completeSet();
        assertEquals(1, match1.getPlayerTwoSetWins());
        assertFalse(match1.isFinished());

        DuelSet set2 = match1.getCurrentSet();

        set2.recordWin(PlayerSide.PLAYER_TWO);
        set2.recordWin(PlayerSide.PLAYER_TWO);
        set2.recordWin(PlayerSide.PLAYER_TWO);

        match1.completeSet();

        assertTrue(match1.isFinished());
        assertEquals(2, match1.getPlayerTwoSetWins());
        assertEquals(PlayerSide.PLAYER_TWO, match1.getWinner());
    }
}
