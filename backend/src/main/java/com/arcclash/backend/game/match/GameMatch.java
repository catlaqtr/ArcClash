package com.arcclash.backend.game.match;

import com.arcclash.backend.game.duel.DuelSet;
import com.arcclash.backend.game.duel.PlayerSide;

public class GameMatch {
    private final MatchMode mode;
    private int playerOneSetWins;
    private int playerTwoSetWins;
    private DuelSet currentSet;
    private boolean finished;

    public GameMatch(MatchMode mode) {
        if(mode == null){
        throw new IllegalArgumentException("cant be null");
        }
        this.mode = mode;
        this.playerOneSetWins = 0;
        this.playerTwoSetWins = 0;
        this.currentSet = new DuelSet();
        this.finished = false;
    }

    public PlayerSide getWinner(){
        if (!finished) {
            return null;
        }
    if(playerOneSetWins > playerTwoSetWins){
        return PlayerSide.PLAYER_ONE;
    }else{
        return PlayerSide.PLAYER_TWO;
    }

    }


    public void completeSet(){
    if(finished == true){
        throw new IllegalArgumentException("game is finished");
    }
    if(!currentSet.isFinished()){
        throw new IllegalArgumentException("set is not done");
    }
       PlayerSide winner = currentSet.getWinner();
       if(winner == PlayerSide.PLAYER_ONE){
           playerOneSetWins ++;
       }else{
           playerTwoSetWins ++;
       }
        if (mode == MatchMode.CHAMPIONSHIP &&
                (playerTwoSetWins == 2 || playerOneSetWins == 2)) {

            finished = true;

        } else if (mode == MatchMode.QUICK_DUEL &&
                (playerTwoSetWins == 1 || playerOneSetWins == 1)) {

            finished = true;
        }
    if(finished == false) {


        currentSet = new DuelSet();
    }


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

    public DuelSet getCurrentSet() {
        return currentSet;
    }
}
