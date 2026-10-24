package com.arcclash.backend.game.duel;

import com.arcclash.backend.game.effect.DuelModifier;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DuelPowerCalculatorTest {
    @Test
    public void calculatorTest() {
        CharacterStats character = new CharacterStats(5, 6, 7);
        DuelPowerCalculator cal = new DuelPowerCalculator();

        DuelModifier noEffects = new DuelModifier(0, 0, 0, 0);
        assertEquals(23,cal.calculate(character,Stance.ATTACK,Stance.DEFENSE,noEffects));
        assertEquals(28,cal.calculate(character,Stance.DEFENSE,Stance.ATTACK,noEffects));
        assertEquals(25,cal.calculate(character,Stance.SPEED,Stance.ATTACK,noEffects));
    }
}
