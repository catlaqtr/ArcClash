package com.arcclash.backend.game.v3.model;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;

import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * A printed effect of contract v3 (expansion specification 6.4): one effect component. Targets are
 * relative to the controller (or, for events, to the subject fighter); the engine turns a printed
 * effect into an applied one only when its clause triggers.
 */
public sealed interface EffectSpec {

    /** The name used in content documents, the log and the rules text. */
    String kind();

    /** The phase this effect applies in ({@link Phase#RANDOM} effects take the phase of the chosen outcome). */
    Phase phase();

    /** The interceptable family of this effect, or {@code null} if it can never be intercepted. */
    default InterceptKind interceptKind() {
        return null;
    }

    /** Resolution phases an effect can belong to (7.2). */
    enum Phase {
        SOURCE_CONTROL, AMPLIFICATION, SETUP, ADDITIVE, TRANSFORMATION, CROSS_TRANSFORMATION, STANCE, COUNTER, POWER,
        RANDOM;

        /** Whether a clause evaluated at {@code checkpoint} may produce effects of this phase (7.8, rule 2). */
        public boolean allowedAt(Checkpoint checkpoint) {
            return switch (checkpoint) {
                case REVEAL -> true;
                case AFTER_STATS -> this == STANCE || this == COUNTER || this == POWER;
                case AFTER_STANCES -> this == COUNTER || this == POWER;
            };
        }
    }

    /** The approved multiplication factors (Q-12): ×0.5, ×1.5, ×2, rounded down. */
    enum Factor {
        HALF(1, 2), ONE_AND_A_HALF(3, 2), DOUBLE(2, 1);

        private final int numerator;
        private final int denominator;

        Factor(int numerator, int denominator) {
            this.numerator = numerator;
            this.denominator = denominator;
        }

        /** The multiplied value, rounded down; non-negative for a non-negative value. */
        public int apply(int value) {
            return Math.floorDiv(value * numerator, denominator);
        }

        public String label() {
            return switch (this) {
                case HALF -> "×0.5";
                case ONE_AND_A_HALF -> "×1.5";
                case DOUBLE -> "×2";
            };
        }
    }

    enum EqualizeMode {
        /** The own fighter's stat becomes the opponent's value. */
        OWN_TO_OPPONENT,
        /** Both stats become the lower of the two. */
        BOTH_TO_LOWER,
        /** Both stats become their average, rounded down. */
        BOTH_TO_AVERAGE
    }

    /** What a suppression targets (7.4). The {@code ALL_*} scopes are for events only. */
    enum SuppressScope {
        OPPONENT_MAGIC, OPPONENT_ABILITY, OPPONENT_ROSTER_SYNERGIES, OPPONENT_BATTLE_ORDER_SYNERGY, EVENT,
        ALL_MAGIC, ALL_ABILITIES, ALL_SYNERGIES;

        public boolean forEvents() {
            return this == ALL_MAGIC || this == ALL_ABILITIES || this == ALL_SYNERGIES;
        }
    }

    /** How far an event suppression reaches (7.4). */
    enum SuppressReach {
        /** The event's effects on the suppressor's fighter are removed; duel-wide rules stay. */
        OWN_FIGHTER,
        /** The event has no effects at all in this duel. */
        DUEL
    }

    /** Which own sources an amplification raises (7.5). */
    enum AmplifyScope {
        OWN_MAGIC, OWN_ABILITY, OWN_SYNERGIES
    }

    // ---------------------------------------------------------------- additive

    record StatChange(Target target, Stat stat, Amount amount) implements EffectSpec {
        public StatChange {
            Objects.requireNonNull(target, "target");
            Objects.requireNonNull(stat, "stat");
            Objects.requireNonNull(amount, "amount");
        }

        @Override
        public String kind() {
            return "STAT_CHANGE";
        }

        @Override
        public Phase phase() {
            return Phase.ADDITIVE;
        }

        @Override
        public InterceptKind interceptKind() {
            return InterceptKind.STAT;
        }
    }

    /** One atomic change of two or three stats; counts as one component (Q-20). */
    record MultiStatChange(Target target, Map<Stat, Amount> amounts) implements EffectSpec {
        public MultiStatChange {
            Objects.requireNonNull(target, "target");
            if (amounts == null || amounts.size() < 2 || amounts.values().stream().anyMatch(Objects::isNull)) {
                throw new IllegalArgumentException("a multi-stat change names two or three stats");
            }
            amounts = Collections.unmodifiableMap(new EnumMap<>(amounts));
        }

        @Override
        public String kind() {
            return "MULTI_STAT_CHANGE";
        }

        @Override
        public Phase phase() {
            return Phase.ADDITIVE;
        }

        @Override
        public InterceptKind interceptKind() {
            return InterceptKind.STAT;
        }
    }

    // ---------------------------------------------------------------- transformations

    record Swap(Target target, Stat first, Stat second) implements EffectSpec {
        public Swap {
            Objects.requireNonNull(target, "target");
            Objects.requireNonNull(first, "first");
            Objects.requireNonNull(second, "second");
        }

        @Override
        public String kind() {
            return "SWAP";
        }

        @Override
        public Phase phase() {
            return Phase.TRANSFORMATION;
        }

        @Override
        public InterceptKind interceptKind() {
            return InterceptKind.TRANSFORMATION;
        }
    }

    /** Moves up to {@code amount} (or everything when {@code amount} is {@code null}) from one stat to another. */
    record Convert(Target target, Stat from, Stat to, Amount amount) implements EffectSpec {
        public Convert {
            Objects.requireNonNull(target, "target");
            Objects.requireNonNull(from, "from");
            Objects.requireNonNull(to, "to");
        }

        @Override
        public String kind() {
            return "STAT_CONVERT";
        }

        @Override
        public Phase phase() {
            return Phase.TRANSFORMATION;
        }

        @Override
        public InterceptKind interceptKind() {
            return InterceptKind.TRANSFORMATION;
        }
    }

    record Multiply(Target target, Stat stat, Factor factor) implements EffectSpec {
        public Multiply {
            Objects.requireNonNull(target, "target");
            Objects.requireNonNull(stat, "stat");
            Objects.requireNonNull(factor, "factor");
        }

        @Override
        public String kind() {
            return "STAT_MULTIPLY";
        }

        @Override
        public Phase phase() {
            return Phase.TRANSFORMATION;
        }

        @Override
        public InterceptKind interceptKind() {
            return InterceptKind.TRANSFORMATION;
        }
    }

    /** Moves up to {@code amount} of a stat from the opposing fighter to the own fighter. */
    record Steal(Stat stat, Amount amount) implements EffectSpec {
        public Steal {
            Objects.requireNonNull(stat, "stat");
            Objects.requireNonNull(amount, "amount");
        }

        @Override
        public String kind() {
            return "STAT_STEAL";
        }

        @Override
        public Phase phase() {
            return Phase.CROSS_TRANSFORMATION;
        }

        @Override
        public InterceptKind interceptKind() {
            return InterceptKind.TRANSFORMATION;
        }
    }

    record Equalize(Stat stat, EqualizeMode mode) implements EffectSpec {
        public Equalize {
            Objects.requireNonNull(stat, "stat");
            Objects.requireNonNull(mode, "mode");
        }

        @Override
        public String kind() {
            return "STAT_EQUALIZE";
        }

        @Override
        public Phase phase() {
            return Phase.CROSS_TRANSFORMATION;
        }

        @Override
        public InterceptKind interceptKind() {
            return InterceptKind.TRANSFORMATION;
        }

        /** Whether the mode can lower the opposing fighter (then it is harmful, 6.4). */
        public boolean canLowerOpponent() {
            return mode != EqualizeMode.OWN_TO_OPPONENT;
        }
    }

    // ---------------------------------------------------------------- stances and counters

    record ForceStance(Target target, Stance stance) implements EffectSpec {
        public ForceStance {
            Objects.requireNonNull(target, "target");
            Objects.requireNonNull(stance, "stance");
        }

        @Override
        public String kind() {
            return "FORCE_STANCE";
        }

        @Override
        public Phase phase() {
            return Phase.STANCE;
        }

        @Override
        public InterceptKind interceptKind() {
            return InterceptKind.STANCE;
        }
    }

    /** Changes the stance to one of the two others, drawn during resolution (Q-13). */
    record RandomizeStance(Target target) implements EffectSpec {
        public RandomizeStance {
            Objects.requireNonNull(target, "target");
        }

        @Override
        public String kind() {
            return "RANDOMIZE_STANCE";
        }

        @Override
        public Phase phase() {
            return Phase.STANCE;
        }

        @Override
        public InterceptKind interceptKind() {
            return InterceptKind.STANCE;
        }
    }

    /** The own fighter's stance cannot be changed by opposing effects (events still apply). */
    record StanceLock() implements EffectSpec {
        @Override
        public String kind() {
            return "STANCE_LOCK";
        }

        @Override
        public Phase phase() {
            return Phase.SETUP;
        }
    }

    record CancelCounterBonus(Target target) implements EffectSpec {
        public CancelCounterBonus {
            Objects.requireNonNull(target, "target");
        }

        @Override
        public String kind() {
            return "CANCEL_COUNTER_BONUS";
        }

        @Override
        public Phase phase() {
            return Phase.COUNTER;
        }

        @Override
        public InterceptKind interceptKind() {
            return InterceptKind.COUNTER;
        }
    }

    /** Changes the counter bonus the target receives if it counters (never below 0). */
    record CounterBonusChange(Target target, Amount amount) implements EffectSpec {
        public CounterBonusChange {
            Objects.requireNonNull(target, "target");
            Objects.requireNonNull(amount, "amount");
        }

        @Override
        public String kind() {
            return "COUNTER_BONUS_CHANGE";
        }

        @Override
        public Phase phase() {
            return Phase.COUNTER;
        }

        @Override
        public InterceptKind interceptKind() {
            return InterceptKind.COUNTER;
        }
    }

    /** Events only (Q-1): the counter cycle is reversed for this duel. A state, not a toggle. */
    record CounterCycleReverse() implements EffectSpec {
        @Override
        public String kind() {
            return "COUNTER_CYCLE_REVERSE";
        }

        @Override
        public Phase phase() {
            return Phase.SETUP;
        }
    }

    // ---------------------------------------------------------------- power

    record PowerChange(Target target, Amount amount) implements EffectSpec {
        public PowerChange {
            Objects.requireNonNull(target, "target");
            Objects.requireNonNull(amount, "amount");
        }

        @Override
        public String kind() {
            return "POWER_CHANGE";
        }

        @Override
        public Phase phase() {
            return Phase.POWER;
        }

        @Override
        public InterceptKind interceptKind() {
            return InterceptKind.POWER;
        }
    }

    // ---------------------------------------------------------------- interception and source control

    /** Protection of the own fighter: each charge negates one eligible harmful opposing effect of the given kinds. */
    record Shield(int charges, Set<InterceptKind> kinds) implements EffectSpec {
        public Shield {
            kinds = kinds == null || kinds.isEmpty() ? EnumSet.allOf(InterceptKind.class) : EnumSet.copyOf(kinds);
            kinds = Collections.unmodifiableSet(kinds);
        }

        public static Shield spellShield() {
            return new Shield(1, Set.of());
        }

        @Override
        public String kind() {
            return "SHIELD";
        }

        @Override
        public Phase phase() {
            return Phase.SETUP;
        }
    }

    /** Each charge turns one eligible harmful opposing effect of the given kinds on its controller's fighter (Q-11). */
    record Redirect(int charges, Set<InterceptKind> kinds) implements EffectSpec {
        public Redirect {
            kinds = kinds == null || kinds.isEmpty() ? EnumSet.allOf(InterceptKind.class) : EnumSet.copyOf(kinds);
            kinds = Collections.unmodifiableSet(kinds);
        }

        @Override
        public String kind() {
            return "REDIRECT";
        }

        @Override
        public Phase phase() {
            return Phase.SETUP;
        }
    }

    /** Source control (7.4). {@code reach} is required for scope {@code EVENT} and absent otherwise. */
    record Suppress(SuppressScope scope, SuppressReach reach) implements EffectSpec {
        public Suppress {
            Objects.requireNonNull(scope, "scope");
            if ((scope == SuppressScope.EVENT) != (reach != null)) {
                throw new IllegalArgumentException("an event suppression needs a reach, and only it");
            }
        }

        @Override
        public String kind() {
            return "SUPPRESS";
        }

        @Override
        public Phase phase() {
            return Phase.SOURCE_CONTROL;
        }
    }

    /** Adds {@code amount} to every beneficial amount of the targeted own sources, once (7.5). */
    record Amplify(AmplifyScope scope, int amount) implements EffectSpec {
        public Amplify {
            Objects.requireNonNull(scope, "scope");
        }

        @Override
        public String kind() {
            return "AMPLIFY";
        }

        @Override
        public Phase phase() {
            return Phase.AMPLIFICATION;
        }
    }

    // ---------------------------------------------------------------- randomness

    /** One of the listed outcomes (public in the card text), drawn during resolution after both commitments (Q-13). */
    record RandomOneOf(List<EffectSpec> outcomes) implements EffectSpec {
        public RandomOneOf {
            if (outcomes == null || outcomes.size() < 2 || outcomes.stream().anyMatch(Objects::isNull)) {
                throw new IllegalArgumentException("a random choice lists at least two outcomes");
            }
            outcomes = List.copyOf(outcomes);
        }

        @Override
        public String kind() {
            return "RANDOM_ONE_OF";
        }

        @Override
        public Phase phase() {
            return Phase.RANDOM;
        }
    }
}
