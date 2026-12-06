package com.arcclash.backend.game.v3.engine;

import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.duel.TieBreak;
import com.arcclash.backend.game.v3.model.Checkpoint;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.InterceptKind;

import java.util.List;
import java.util.Set;

/**
 * One entry of the ordered contract-v3 duel log (expansion specification 7.9). The order is the
 * order in which the engine applied each step. Every step that applies an effect names its source
 * and the id of the effect in the ledger. The shared log holds only what the reveal exposes: clauses
 * whose conditions failed are never logged.
 */
public sealed interface StepV3 {

    /** When a random draw was made: a clause's random choice at its checkpoint, or a random stance change. */
    enum RandomStage {
        REVEAL_CLAUSES, AFTER_STATS_CLAUSES, STANCE_PHASE, AFTER_STANCES_CLAUSES
    }

    record FighterRevealed(PlayerSide side, String characterId, String faction, CharacterStats baseStats,
                           Stance stance) implements StepV3 {
    }

    // ---------------------------------------------------------------- source control and amplification

    /**
     * A suppression clause's condition held (R2).
     *
     * @param subject the side the clause was evaluated for (the controller; for an event, the fighter)
     */
    record SuppressionActivated(SourceRef suppressor, int clauseIndex, PlayerSide subject,
                                EffectSpec.SuppressScope scope, EffectSpec.SuppressReach reach) implements StepV3 {
    }

    /** A candidate source contributes nothing to this duel; {@code by} names every active suppression of it. */
    record SourceSuppressed(SourceRef target, List<SourceRef> by) implements StepV3 {
    }

    /** A suppression aimed at an unsuppressible source was ignored (rule 1). */
    record SuppressionIgnored(SourceRef target, SourceRef by) implements StepV3 {
    }

    /** Event reach {@code OWN_FIGHTER}: the event's effects on this side's fighter are removed; its rules stay. */
    record EventEffectsRemoved(PlayerSide side, SourceRef event, SourceRef by) implements StepV3 {
    }

    /** A source's beneficial amounts were raised (R3). */
    record SourceAmplified(SourceRef target, SourceRef by, int amount) implements StepV3 {
    }

    // ---------------------------------------------------------------- clauses, randomness, setup

    /** A clause's condition held at its checkpoint; its effects follow. */
    record ClauseTriggered(SourceRef source, int clauseIndex, Checkpoint checkpoint, PlayerSide subject)
            implements StepV3 {
    }

    /**
     * A random outcome drawn during resolution, after both commitments (Q-13). Recorded so a stored
     * duel is never re-rolled.
     *
     * @param side    the controller of the random choice, or the fighter whose stance was randomized
     *                (for the event: the subject fighter)
     * @param bound   the number of possible outcomes
     * @param value   the drawn index in {@code [0, bound)}
     * @param outcome a readable name of the drawn outcome
     */
    record RandomOutcome(SourceRef source, RandomStage stage, PlayerSide side, int bound, int value, String outcome)
            implements StepV3 {
    }

    record ProtectionGranted(PlayerSide side, SourceRef source, int charges, Set<InterceptKind> kinds)
            implements StepV3 {
    }

    record RedirectGranted(PlayerSide side, SourceRef source, int charges, Set<InterceptKind> kinds)
            implements StepV3 {
    }

    record StanceLockGranted(PlayerSide side, SourceRef source) implements StepV3 {
    }

    /** A counter-cycle reversal took effect; one or more reversals mean the cycle is reversed. */
    record CounterCycleReversed(SourceRef source) implements StepV3 {
    }

    // ---------------------------------------------------------------- interception

    /** A protection charge negated an eligible harmful opposing effect aimed at {@code side}. */
    record EffectNegated(int effectId, PlayerSide side, SourceRef source, String kind, SourceRef protection)
            implements StepV3 {
    }

    /** A stance lock negated an opposing stance change aimed at {@code side}. */
    record StanceChangeBlocked(int effectId, PlayerSide side, SourceRef source, SourceRef lock) implements StepV3 {
    }

    /**
     * An effect aimed at {@code from} was turned on {@code to} (its original controller's fighter);
     * it keeps its original source. The redirected effect is {@code newEffectId}.
     */
    record EffectRedirected(int effectId, int newEffectId, SourceRef source, String kind, PlayerSide from,
                            PlayerSide to, SourceRef redirect) implements StepV3 {
    }

    /** An effect had no effect by rule (for example a second multiplication of one fighter stat). */
    record EffectWithoutEffect(int effectId, PlayerSide side, SourceRef source, String kind, String reason)
            implements StepV3 {
    }

    // ---------------------------------------------------------------- stats

    /** An additive change of one stat; values are running (not yet floored) totals. */
    record StatModified(int effectId, PlayerSide side, SourceRef source, Stat stat, int amount, int before, int after)
            implements StepV3 {
    }

    record StatFloored(PlayerSide side, Stat stat, int summedValue) implements StepV3 {
    }

    record StatsSwapped(int effectId, PlayerSide side, SourceRef source, Stat first, Stat second,
                        CharacterStats before, CharacterStats after) implements StepV3 {
    }

    record StatConverted(int effectId, PlayerSide side, SourceRef source, Stat from, Stat to, int moved,
                         CharacterStats before, CharacterStats after) implements StepV3 {
    }

    record StatMultiplied(int effectId, PlayerSide side, SourceRef source, Stat stat, EffectSpec.Factor factor,
                          int before, int after) implements StepV3 {
    }

    /**
     * A steal computed from the values before the cross-fighter step: {@code moved} is what the
     * controller's running budget allowed.
     */
    record StatStolen(int effectId, PlayerSide from, PlayerSide to, SourceRef source, Stat stat, int requested,
                      int moved) implements StepV3 {
    }

    /** An equalization computed from the values before the cross-fighter step. */
    record StatsEqualized(int effectId, SourceRef source, Stat stat, EffectSpec.EqualizeMode mode,
                          int playerOneDelta, int playerTwoDelta) implements StepV3 {
    }

    /**
     * The simultaneous result of all cross-fighter transformations on one fighter stat; {@code capped}
     * when the total loss was limited to the value held before the step.
     */
    record CrossTransformationApplied(PlayerSide side, Stat stat, int before, int after, boolean capped)
            implements StepV3 {
    }

    // ---------------------------------------------------------------- stances and counters

    record StanceChanged(int effectId, PlayerSide side, SourceRef source, Stance from, Stance to, boolean random)
            implements StepV3 {
    }

    record CounterBonusCancelled(int effectId, PlayerSide side, SourceRef source) implements StepV3 {
    }

    record CounterBonusChanged(int effectId, PlayerSide side, SourceRef source, int amount) implements StepV3 {
    }

    // ---------------------------------------------------------------- power and result

    record BasePowerCalculated(PlayerSide side, CharacterStats finalStats, Stance finalStance, int baseTotal,
                               int stanceStatValue, int power) implements StepV3 {
    }

    record CounterBonusApplied(PlayerSide side, Stance stance, Stance opponentStance, boolean reversedCycle, int bonus,
                               int before, int after) implements StepV3 {
    }

    record CounterBonusWithheld(PlayerSide side, Stance stance, Stance opponentStance, boolean reversedCycle)
            implements StepV3 {
    }

    record PowerModified(int effectId, PlayerSide side, SourceRef source, int amount, int before, int after)
            implements StepV3 {
    }

    record FinalPower(PlayerSide side, int power) implements StepV3 {
    }

    record TieBroken(TieBreak rule, PlayerSide winner, int playerOneFinalSpeed, int playerTwoFinalSpeed,
                     PlayerSide priorityHolder) implements StepV3 {
    }

    record WinnerDeclared(PlayerSide winner, int winnerPower, int loserPower) implements StepV3 {
    }

    /** Suppressed committed magic is still consumed (rule 4). */
    record SuppressedMagicConsumed(PlayerSide side, SourceRef magic) implements StepV3 {
    }
}
