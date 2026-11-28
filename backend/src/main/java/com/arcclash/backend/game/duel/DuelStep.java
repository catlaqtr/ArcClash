package com.arcclash.backend.game.duel;

import com.arcclash.backend.game.effect.EffectSource;

/**
 * One entry of the ordered, explanation-friendly duel log (design sections 5.6, 6.2, 11.3).
 * The list order is the order in which the engine applied each step; the frontend can
 * animate it directly.
 */
public sealed interface DuelStep {

    /** A fighter and its submitted stance are revealed. */
    record FighterRevealed(PlayerSide side, String characterId, CharacterStats baseStats, Stance stance)
            implements DuelStep {
    }

    /** An additive stat modifier was applied; values are the running (not yet floored) totals. */
    record StatModified(PlayerSide side, EffectSource source, Stat stat, int amount, int before, int after)
            implements DuelStep {
    }

    /** A stat whose summed value was negative was raised to the floor of 0. */
    record StatFloored(PlayerSide side, Stat stat, int summedValue) implements DuelStep {
    }

    /** Base Duel Power: final ATK + DEF + SPD plus the final-stance stat counted again. */
    record BasePowerCalculated(PlayerSide side, CharacterStats finalStats, Stance finalStance,
                               int baseTotal, int stanceStatValue, int power) implements DuelStep {
    }

    /** The side's final stance countered the opponent's final stance. */
    record CounterBonusApplied(PlayerSide side, Stance stance, Stance opponentStance, int bonus, int before,
                               int after) implements DuelStep {
    }

    /** An explicit direct Duel Power modifier was applied. */
    record PowerModified(PlayerSide side, EffectSource source, int amount, int before, int after)
            implements DuelStep {
    }

    /** Final Duel Power for one side. */
    record FinalPower(PlayerSide side, int power) implements DuelStep {
    }

    /** Duel Power tied and a tie-break rule decided the winner. */
    record TieBroken(TieBreak rule, PlayerSide winner, int playerOneFinalSpeed, int playerTwoFinalSpeed,
                     PlayerSide priorityHolder) implements DuelStep {
    }

    /** The single winner of the duel. */
    record WinnerDeclared(PlayerSide winner, int winnerPower, int loserPower) implements DuelStep {
    }
}
