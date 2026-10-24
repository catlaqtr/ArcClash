package com.arcclash.backend.game.duel;

import com.arcclash.backend.game.effect.DuelModifier;

public class DuelResolver {
    public PlayerSide resolve(CharacterStats firstStats, Stance firstStance, CharacterStats secondStats, Stance secondStance, PlayerSide tiePriority, DuelModifier firstModifier, DuelModifier secondModifier){
        DuelPowerCalculator duel = new DuelPowerCalculator();
        int p1 =duel.calculate(firstStats,firstStance,secondStance,firstModifier);
        int p2 = duel.calculate(secondStats,secondStance,firstStance,secondModifier);
        if(p1 > p2){
            return PlayerSide.PLAYER_ONE;
        }else if(p2>p1){
            return  PlayerSide.PLAYER_TWO;
        }else{
            int pl1 = firstModifier.getSpeedBonus();
            int pl2 = secondModifier.getSpeedBonus();
            if(firstStats.getSpeed() + pl1 > secondStats.getSpeed() +pl2){
                return  PlayerSide.PLAYER_ONE;
            }else if(secondStats.getSpeed() +pl2 > firstStats.getSpeed() + pl1){
                return PlayerSide.PLAYER_TWO;
            }else{
                return tiePriority;
            }
        }

    }
}
