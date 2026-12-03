package com.arcclash.backend.game.duel;

import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.EffectSource;
import com.arcclash.backend.game.effect.NegationReason;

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

    /** A protection was raised on the side's fighter before any effect applied. */
    record ProtectionGranted(PlayerSide side, EffectSource source) implements DuelStep {
    }

    /**
     * A protection negated an effect on the side's fighter at the moment it would have applied.
     *
     * @param protection the protection that was used
     * @param negated    the negated effect (its source names the blocked card, ability or synergy)
     * @param reason     why it was eligible
     */
    record EffectNegated(PlayerSide side, EffectSource protection, DuelEffect negated, NegationReason reason)
            implements DuelStep {
    }

    /** An additive stat modifier was applied; values are the running (not yet floored) totals. */
    record StatModified(PlayerSide side, EffectSource source, Stat stat, int amount, int before, int after)
            implements DuelStep {
    }

    /** A stat whose summed value was negative was raised to the floor of 0. */
    record StatFloored(PlayerSide side, Stat stat, int summedValue) implements DuelStep {
    }

    /** Two current (already floored) stats of the side's fighter were swapped. */
    record StatsSwapped(PlayerSide side, EffectSource source, Stat first, Stat second, CharacterStats before,
                        CharacterStats after) implements DuelStep {
    }

    /** The side's fighter changed stance; {@code random} marks a server-chosen outcome. */
    record StanceChanged(PlayerSide side, EffectSource source, Stance from, Stance to, boolean random)
            implements DuelStep {
    }

    /** The side's fighter will receive no stance-counter bonus in this duel. */
    record CounterBonusCancelled(PlayerSide side, EffectSource source) implements DuelStep {
    }

    /** Base Duel Power: final ATK + DEF + SPD plus the final-stance stat counted again. */
    record BasePowerCalculated(PlayerSide side, CharacterStats finalStats, Stance finalStance,
                               int baseTotal, int stanceStatValue, int power) implements DuelStep {
    }

    /** The side's final stance countered the opponent's final stance. */
    record CounterBonusApplied(PlayerSide side, Stance stance, Stance opponentStance, int bonus, int before,
                               int after) implements DuelStep {
    }

    /** The side's final stance countered the opponent's, but its counter bonus was cancelled. */
    record CounterBonusWithheld(PlayerSide side, Stance stance, Stance opponentStance, int bonus)
            implements DuelStep {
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
