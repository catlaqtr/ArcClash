package com.arcclash.backend.game.duel;

public enum PlayerSide {
    PLAYER_ONE,
    PLAYER_TWO;

    public PlayerSide opponent() {
        return this == PLAYER_ONE ? PLAYER_TWO : PLAYER_ONE;
    }
}
