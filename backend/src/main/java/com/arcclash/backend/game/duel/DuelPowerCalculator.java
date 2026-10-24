package com.arcclash.backend.game.duel;

import com.arcclash.backend.game.effect.DuelModifier;

public class DuelPowerCalculator {

    public int calculate(CharacterStats stats, Stance ownStance, Stance opponentStance, DuelModifier modifier){
        int effectiveAttack = stats.getAttack() + modifier.getAttackBonus();
        int effectiveDefense = stats.getDefense() + modifier.getDefenseBonus();
        int effectiveSpeed = stats.getSpeed() + modifier.getSpeedBonus();
        int duel = effectiveAttack + effectiveDefense + effectiveSpeed;
        switch(ownStance){
            case Stance.ATTACK:
                duel += effectiveAttack;
                break;
            case Stance.DEFENSE:
                duel +=effectiveDefense;
                break;
            case Stance.SPEED:
                duel += effectiveSpeed;
                break;

        }

        if(ownStance.counters(opponentStance)){
            duel=duel +4;
        }
        return duel + modifier.getPowerBonus();
    }
}
