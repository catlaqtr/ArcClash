package com.arcclash.backend.game.v3.engine;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.v3.model.Amount;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.Target;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

import static com.arcclash.backend.game.v3.V3.KNIGHT;
import static com.arcclash.backend.game.v3.V3.NINJA;
import static com.arcclash.backend.game.v3.V3.ability;
import static com.arcclash.backend.game.v3.V3.always;
import static com.arcclash.backend.game.v3.V3.duel;
import static com.arcclash.backend.game.v3.V3.event;
import static com.arcclash.backend.game.v3.V3.magic;
import static com.arcclash.backend.game.v3.V3.side;
import static com.arcclash.backend.game.v3.V3.withAbility;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Acceptance criterion 2 of the E2 plan: every effect kind against every other, on the same fighter
 * and on opposite fighters (each of the two effects aimed at its controller's own fighter or at the
 * opponent), with seat-symmetric, fully accounted results whose log follows the phase order.
 *
 * <p>The first matrix pairs the 18 kinds a controlled source can carry. {@code COUNTER_CYCLE_REVERSE}
 * is an event-only kind (Q-1), so it cannot sit on either of those sources; the second matrix pairs
 * every kind an event can carry, the reversal included, with every controlled kind and with event
 * suppression of both reaches, and checks that counters always follow the duel's active cycle.
 */
class DuelEngineV3InteractionMatrixTest {

    private final DuelEngineV3 engine = new DuelEngineV3();

    /** One representative instance of every effect kind, for a given target. */
    private static List<Function<Target, EffectSpec>> kinds() {
        Map<Stat, Amount> multi = new EnumMap<>(Stat.class);
        multi.put(Stat.ATTACK, Amount.of(-2));
        multi.put(Stat.SPEED, Amount.of(3));
        return List.of(
                t -> new EffectSpec.StatChange(t, Stat.DEFENSE, Amount.of(t == Target.SELF ? 3 : -3)),
                t -> new EffectSpec.MultiStatChange(t, multi),
                t -> new EffectSpec.PowerChange(t, Amount.of(t == Target.SELF ? 2 : -2)),
                t -> new EffectSpec.Swap(t, Stat.ATTACK, Stat.DEFENSE),
                t -> new EffectSpec.Convert(t, Stat.DEFENSE, Stat.SPEED, Amount.of(3)),
                t -> new EffectSpec.Multiply(t, Stat.SPEED, EffectSpec.Factor.DOUBLE),
                t -> new EffectSpec.Steal(Stat.SPEED, Amount.of(2)),
                t -> new EffectSpec.Equalize(Stat.DEFENSE, t == Target.SELF ? EffectSpec.EqualizeMode.OWN_TO_OPPONENT
                        : EffectSpec.EqualizeMode.BOTH_TO_AVERAGE),
                t -> new EffectSpec.ForceStance(t, Stance.SPEED),
                t -> new EffectSpec.RandomizeStance(t),
                t -> new EffectSpec.StanceLock(),
                t -> new EffectSpec.CancelCounterBonus(t),
                t -> new EffectSpec.CounterBonusChange(t, Amount.of(t == Target.SELF ? 2 : -2)),
                t -> new EffectSpec.Shield(1, Set.of()),
                t -> new EffectSpec.Redirect(1, Set.of()),
                t -> new EffectSpec.Suppress(t == Target.SELF ? EffectSpec.SuppressScope.OPPONENT_ABILITY
                        : EffectSpec.SuppressScope.OPPONENT_MAGIC, null),
                t -> new EffectSpec.Amplify(EffectSpec.AmplifyScope.OWN_MAGIC, 1),
                t -> new EffectSpec.RandomOneOf(List.of(new EffectSpec.PowerChange(t, Amount.of(1)),
                        new EffectSpec.ForceStance(t, Stance.ATTACK))));
    }

    @Test
    void everyPairOfEffectKindsResolvesSymmetricallyInPhaseOrder() {
        List<Function<Target, EffectSpec>> kinds = kinds();
        int duels = 0;
        for (Function<Target, EffectSpec> first : kinds) {
            for (Function<Target, EffectSpec> second : kinds) {
                for (Target firstTarget : List.of(Target.SELF, Target.OPPONENT)) {
                    for (Target secondTarget : List.of(Target.SELF, Target.OPPONENT)) {
                        SourceDefinition own = ability("a", always(first.apply(firstTarget)));
                        // The opponent's magic carries the second effect, plus a plain amount so amplification
                        // and suppression of it are visible.
                        SourceDefinition card = magic("m", always(second.apply(secondTarget),
                                new EffectSpec.PowerChange(Target.SELF, Amount.of(1))));
                        DuelSetupV3 setup = duel(side(withAbility(NINJA, own), Stance.ATTACK),
                                side(KNIGHT, Stance.DEFENSE, card));
                        ResolutionV3 result = engine.resolve(setup, bound -> bound - 1);

                        DuelEngineV3InvariantTest.assertBounded(result);
                        DuelEngineV3InvariantTest.assertAccounted(result);
                        DuelEngineV3InvariantTest.assertMirrored(engine, setup, result, duels);
                        assertPhaseOrder(result);
                        duels++;
                    }
                }
            }
        }
        assertThat(duels).isEqualTo(kinds.size() * kinds.size() * 4);
    }

    /** One representative instance of every effect kind an event can carry (6.4: no steal, equalize, lock, redirect or amplify). */
    private static List<EffectSpec> eventKinds() {
        Map<Stat, Amount> multi = new EnumMap<>(Stat.class);
        multi.put(Stat.DEFENSE, Amount.of(-2));
        multi.put(Stat.SPEED, Amount.of(2));
        Target all = Target.ALL_FIGHTERS;
        return List.of(
                new EffectSpec.StatChange(all, Stat.DEFENSE, Amount.of(-3)),
                new EffectSpec.MultiStatChange(all, multi),
                new EffectSpec.PowerChange(Target.factionFighters("Knight"), Amount.of(2)),
                new EffectSpec.Swap(all, Stat.ATTACK, Stat.DEFENSE),
                new EffectSpec.Convert(all, Stat.DEFENSE, Stat.SPEED, null),
                new EffectSpec.Multiply(all, Stat.SPEED, EffectSpec.Factor.HALF),
                new EffectSpec.ForceStance(Target.factionFighters("Ninja"), Stance.DEFENSE),
                new EffectSpec.RandomizeStance(all),
                new EffectSpec.CancelCounterBonus(Target.factionFighters("Knight")),
                new EffectSpec.CounterBonusChange(all, Amount.of(3)),
                new EffectSpec.CounterCycleReverse(),
                EffectSpec.Shield.spellShield(),
                new EffectSpec.Suppress(EffectSpec.SuppressScope.ALL_MAGIC, null),
                new EffectSpec.Suppress(EffectSpec.SuppressScope.ALL_ABILITIES, null),
                new EffectSpec.RandomOneOf(List.of(new EffectSpec.PowerChange(all, Amount.of(1)),
                        new EffectSpec.ForceStance(all, Stance.ATTACK))));
    }

    @Test
    void everyEventKindAgainstEveryControlledKindFollowsTheActiveCycle() {
        List<Function<Target, EffectSpec>> controlled = new ArrayList<>(kinds());
        controlled.add(t -> new EffectSpec.Suppress(EffectSpec.SuppressScope.EVENT, EffectSpec.SuppressReach.OWN_FIGHTER));
        controlled.add(t -> new EffectSpec.Suppress(EffectSpec.SuppressScope.EVENT, EffectSpec.SuppressReach.DUEL));
        int duels = 0;
        int reversedDuels = 0;
        for (EffectSpec eventEffect : eventKinds()) {
            for (Function<Target, EffectSpec> kind : controlled) {
                for (Target target : List.of(Target.SELF, Target.OPPONENT)) {
                    EffectSpec effect = kind.apply(target);
                    SourceDefinition own = ability("a", always(effect));
                    SourceDefinition card = magic("m", always(new EffectSpec.PowerChange(Target.SELF, Amount.of(1))));
                    // Ninja (Attack) against Knight (Defense): the Knight counters under the normal cycle,
                    // the Ninja under the reversed one.
                    DuelSetupV3 setup = duel(event("e", always(eventEffect)),
                            side(withAbility(NINJA, own), Stance.ATTACK), side(KNIGHT, Stance.DEFENSE, card));
                    ResolutionV3 result = engine.resolve(setup, bound -> bound - 1);

                    DuelEngineV3InvariantTest.assertBounded(result);
                    DuelEngineV3InvariantTest.assertAccounted(result);
                    DuelEngineV3InvariantTest.assertMirrored(engine, setup, result, duels);
                    assertPhaseOrder(result);

                    boolean wholeEventSuppressed = effect instanceof EffectSpec.Suppress suppress
                            && suppress.reach() == EffectSpec.SuppressReach.DUEL;
                    boolean reversed = eventEffect instanceof EffectSpec.CounterCycleReverse && !wholeEventSuppressed;
                    assertThat(result.counterCycleReversed()).as("duel %d", duels).isEqualTo(reversed);
                    assertActiveCycle(result);
                    if (reversed) {
                        reversedDuels++;
                    }
                    duels++;
                }
            }
        }
        assertThat(duels).isEqualTo(eventKinds().size() * controlled.size() * 2);
        assertThat(reversedDuels).isEqualTo((controlled.size() - 1) * 2);
    }

    /** Who countered follows the final stances under the duel's active cycle; no bonus without a counter. */
    private static void assertActiveCycle(ResolutionV3 result) {
        for (FighterResultV3[] pair : new FighterResultV3[][] {
                {result.playerOne(), result.playerTwo()}, {result.playerTwo(), result.playerOne()}}) {
            FighterResultV3 own = pair[0];
            FighterResultV3 other = pair[1];
            boolean counters = result.counterCycleReversed()
                    ? other.finalStance().counters(own.finalStance())
                    : own.finalStance().counters(other.finalStance());
            assertThat(own.countered()).isEqualTo(counters);
            if (!own.countered() || own.counterBonusCancelled()) {
                assertThat(own.counterBonus()).isZero();
            }
        }
    }

    /** Applying steps appear in the order of the phases (7.2), whatever the sources. */
    private static void assertPhaseOrder(ResolutionV3 result) {
        List<Integer> ranks = new ArrayList<>();
        for (StepV3 step : result.steps()) {
            int rank = switch (step) {
                case StepV3.SuppressionActivated ignored -> 1;
                case StepV3.SourceSuppressed ignored -> 1;
                case StepV3.EventEffectsRemoved ignored -> 1;
                case StepV3.SourceAmplified ignored -> 2;
                case StepV3.CounterCycleReversed ignored -> 3;
                case StepV3.StatModified ignored -> 4;
                case StepV3.StatFloored ignored -> 4;
                case StepV3.StatsSwapped ignored -> 5;
                case StepV3.StatConverted ignored -> 5;
                case StepV3.StatMultiplied ignored -> 5;
                case StepV3.StatStolen ignored -> 6;
                case StepV3.StatsEqualized ignored -> 6;
                case StepV3.CrossTransformationApplied ignored -> 6;
                case StepV3.StanceChanged ignored -> 7;
                case StepV3.CounterBonusCancelled ignored -> 8;
                case StepV3.CounterBonusChanged ignored -> 8;
                case StepV3.BasePowerCalculated ignored -> 9;
                case StepV3.CounterBonusApplied ignored -> 9;
                case StepV3.PowerModified ignored -> 10;
                case StepV3.FinalPower ignored -> 11;
                case StepV3.WinnerDeclared ignored -> 12;
                default -> -1;
            };
            if (rank > 0) {
                ranks.add(rank);
            }
        }
        assertThat(ranks).isSorted();
    }
}
