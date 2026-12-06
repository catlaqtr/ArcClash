package com.arcclash.backend.game.v3.engine;

import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.model.Amount;
import com.arcclash.backend.game.v3.model.Checkpoint;
import com.arcclash.backend.game.v3.model.Comparison;
import com.arcclash.backend.game.v3.model.Condition;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.EffectSpec.Factor;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.InterceptKind;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.StatBasis;
import com.arcclash.backend.game.v3.model.Subject;
import com.arcclash.backend.game.v3.model.Target;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_ONE;
import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_TWO;
import static com.arcclash.backend.game.v3.V3.CALM;
import static com.arcclash.backend.game.v3.V3.KNIGHT;
import static com.arcclash.backend.game.v3.V3.NINJA;
import static com.arcclash.backend.game.v3.V3.ability;
import static com.arcclash.backend.game.v3.V3.always;
import static com.arcclash.backend.game.v3.V3.at;
import static com.arcclash.backend.game.v3.V3.duel;
import static com.arcclash.backend.game.v3.V3.event;
import static com.arcclash.backend.game.v3.V3.fighter;
import static com.arcclash.backend.game.v3.V3.magic;
import static com.arcclash.backend.game.v3.V3.power;
import static com.arcclash.backend.game.v3.V3.shield;
import static com.arcclash.backend.game.v3.V3.side;
import static com.arcclash.backend.game.v3.V3.stat;
import static com.arcclash.backend.game.v3.V3.when;
import static com.arcclash.backend.game.v3.V3.withAbility;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Acceptance criterion 1 of the E2 plan: every effect kind and its checkpoint rules. */
class DuelEngineV3EffectsTest {

    private final DuelEngineV3 engine = new DuelEngineV3();

    private ResolutionV3 resolve(SourceDefinition event, SideSetup one, SideSetup two) {
        return engine.resolve(duel(event, one, two), new SeededRandomSource(7));
    }

    private ResolutionV3 resolve(SideSetup one, SideSetup two) {
        return resolve(CALM, one, two);
    }

    static <T extends StepV3> List<T> steps(ResolutionV3 result, Class<T> type) {
        return result.steps().stream().filter(type::isInstance).map(type::cast).toList();
    }

    static EffectRecord only(ResolutionV3 result) {
        assertThat(result.effects()).hasSize(1);
        return result.effects().getFirst();
    }

    @Nested
    class Additive {

        @Test
        void statChangesApplyToSelfAndOpponentAndAreSummedBeforeTheFloor() {
            var card = magic("m", always(stat(Target.SELF, Stat.ATTACK, 2), stat(Target.OPPONENT, Stat.SPEED, -9)));
            ResolutionV3 result = resolve(side(NINJA, Stance.DEFENSE, card), side(KNIGHT, Stance.DEFENSE));

            assertThat(result.playerOne().finalStats()).isEqualTo(new CharacterStats(10, 3, 7));
            assertThat(result.playerTwo().finalStats()).isEqualTo(new CharacterStats(5, 9, 0));
            assertThat(steps(result, StepV3.StatFloored.class)).containsExactly(
                    new StepV3.StatFloored(PLAYER_TWO, Stat.SPEED, -5));
            assertThat(result.effects()).extracting(EffectRecord::outcome).containsOnly(EffectOutcome.APPLIED);
        }

        @Test
        void aMultiStatChangeIsOneAtomicComponentNegatedAsAWhole() {
            Map<Stat, Amount> amounts = new EnumMap<>(Stat.class);
            amounts.put(Stat.ATTACK, Amount.of(-2));
            amounts.put(Stat.SPEED, Amount.of(-1));
            var curse = magic("curse", always(new EffectSpec.MultiStatChange(Target.OPPONENT, amounts)));
            var ward = magic("ward", always(shield()));

            ResolutionV3 unprotected = resolve(side(NINJA, Stance.DEFENSE, curse), side(KNIGHT, Stance.DEFENSE));
            assertThat(unprotected.playerTwo().finalStats()).isEqualTo(new CharacterStats(3, 9, 3));
            assertThat(steps(unprotected, StepV3.StatModified.class)).hasSize(2)
                    .allMatch(step -> step.effectId() == unprotected.effects().getFirst().effectId());

            ResolutionV3 protectedResult = resolve(side(NINJA, Stance.DEFENSE, curse), side(KNIGHT, Stance.DEFENSE, ward));
            assertThat(protectedResult.playerTwo().finalStats()).isEqualTo(KNIGHT.stats());
            assertThat(steps(protectedResult, StepV3.EffectNegated.class)).hasSize(1);
        }

        @Test
        void scaledAmountsReadTheSubjectsScoreAndRoster() {
            var surge = magic("surge", always(new EffectSpec.StatChange(Target.SELF, Stat.ATTACK,
                    new Amount(1, 2, Amount.Scale.OPPONENT_WINS, null))));
            var pack = magic("pack", always(new EffectSpec.PowerChange(Target.SELF,
                    new Amount(0, 1, Amount.Scale.OWN_ROSTER_FACTION_COUNT, null))));
            SideSetup behind = new SideSetup(NINJA, Stance.DEFENSE, surge, List.of(), List.of("Ninja"), List.of(), 0);
            SideSetup ahead = new SideSetup(KNIGHT, Stance.DEFENSE, pack, List.of(),
                    List.of("Knight", "Knight", "Mage", "Knight", "Ninja"), List.of(), 2);

            ResolutionV3 result = resolve(behind, ahead);

            assertThat(result.playerOne().finalStats().getAttack()).isEqualTo(8 + 1 + 2 * 2);
            assertThat(result.playerTwo().directPowerModifier()).isEqualTo(3);
        }
    }

    @Nested
    class Transformations {

        @Test
        void swapExchangesCurrentValuesAfterTheFloor() {
            var card = magic("m", always(stat(Target.OPPONENT, Stat.ATTACK, -9),
                    new EffectSpec.Swap(Target.OPPONENT, Stat.ATTACK, Stat.DEFENSE)));
            ResolutionV3 result = resolve(side(NINJA, Stance.DEFENSE, card), side(KNIGHT, Stance.DEFENSE));

            assertThat(result.playerTwo().finalStats()).isEqualTo(new CharacterStats(9, 0, 4));
        }

        @Test
        void convertMovesAtMostWhatTheStatHoldsOrEverything() {
            var some = magic("some", always(new EffectSpec.Convert(Target.SELF, Stat.DEFENSE, Stat.ATTACK, Amount.of(5))));
            var all = magic("all", always(new EffectSpec.Convert(Target.SELF, Stat.SPEED, Stat.DEFENSE, null)));

            ResolutionV3 result = resolve(side(NINJA, Stance.DEFENSE, some), side(KNIGHT, Stance.DEFENSE, all));

            assertThat(result.playerOne().finalStats()).isEqualTo(new CharacterStats(11, 0, 7));
            assertThat(result.playerTwo().finalStats()).isEqualTo(new CharacterStats(5, 13, 0));
            assertThat(steps(result, StepV3.StatConverted.class)).extracting(StepV3.StatConverted::moved)
                    .containsExactly(3, 4);
        }

        @ParameterizedTest(name = "{0} of 7 -> {1}")
        @CsvSource({"HALF,3", "ONE_AND_A_HALF,10", "DOUBLE,14"})
        void multiplicationUsesTheApprovedFactorsRoundedDown(Factor factor, int expected) {
            var card = magic("m", always(new EffectSpec.Multiply(Target.SELF, Stat.SPEED, factor)));
            ResolutionV3 result = resolve(side(NINJA, Stance.DEFENSE, card), side(KNIGHT, Stance.DEFENSE));

            assertThat(result.playerOne().finalStats().getSpeed()).isEqualTo(expected);
        }

        /** Q-12: one multiplication per fighter stat; own controller's first, whatever the seat. */
        @Test
        void aSecondMultiplicationOfOneFighterStatHasNoEffectAndTheSeatNeverDecidesWhichApplies() {
            var halveOwn = magic("halve", always(new EffectSpec.Multiply(Target.SELF, Stat.ATTACK, Factor.HALF)));
            var doubleTheirs = magic("double", always(new EffectSpec.Multiply(Target.OPPONENT, Stat.ATTACK, Factor.DOUBLE)));

            ResolutionV3 asPlayerOne = resolve(side(NINJA, Stance.DEFENSE, halveOwn), side(KNIGHT, Stance.DEFENSE, doubleTheirs));
            ResolutionV3 asPlayerTwo = resolve(side(KNIGHT, Stance.DEFENSE, doubleTheirs), side(NINJA, Stance.DEFENSE, halveOwn));

            assertThat(asPlayerOne.playerOne().finalStats().getAttack()).isEqualTo(4);
            assertThat(asPlayerTwo.playerTwo().finalStats().getAttack()).isEqualTo(4);
            assertThat(steps(asPlayerOne, StepV3.EffectWithoutEffect.class)).singleElement()
                    .extracting(StepV3.EffectWithoutEffect::source).extracting(SourceRef::id).isEqualTo("double");
            assertThat(asPlayerOne.effects()).extracting(EffectRecord::outcome)
                    .containsExactlyInAnyOrder(EffectOutcome.APPLIED, EffectOutcome.WITHOUT_EFFECT);
        }

        @Test
        void theEventsMultiplicationComesFirst() {
            var sun = event("sun", always(new EffectSpec.Multiply(Target.ALL_FIGHTERS, Stat.DEFENSE, Factor.DOUBLE)));
            var halve = magic("halve", always(new EffectSpec.Multiply(Target.SELF, Stat.DEFENSE, Factor.HALF)));

            ResolutionV3 result = resolve(sun, side(NINJA, Stance.DEFENSE, halve), side(KNIGHT, Stance.DEFENSE));

            assertThat(result.playerOne().finalStats().getDefense()).isEqualTo(6);
            assertThat(result.playerTwo().finalStats().getDefense()).isEqualTo(18);
        }

        @Test
        void stealMovesOnlyWhatTheVictimHeldAndDrawsOnOneBudgetPerController() {
            var thief = magic("thief", always(new EffectSpec.Steal(Stat.SPEED, Amount.of(3)),
                    new EffectSpec.Steal(Stat.SPEED, Amount.of(3))));

            ResolutionV3 result = resolve(side(NINJA, Stance.DEFENSE, thief), side(KNIGHT, Stance.DEFENSE));

            assertThat(result.playerTwo().finalStats().getSpeed()).isZero();
            assertThat(result.playerOne().finalStats().getSpeed()).isEqualTo(11);
            assertThat(steps(result, StepV3.StatStolen.class)).extracting(StepV3.StatStolen::moved).containsExactly(3, 1);
        }

        @Test
        void mutualStealsAreSimultaneous() {
            var thief = magic("thief", always(new EffectSpec.Steal(Stat.SPEED, Amount.of(4))));

            ResolutionV3 result = resolve(side(NINJA, Stance.DEFENSE, thief), side(KNIGHT, Stance.DEFENSE, thief));

            assertThat(result.playerOne().finalStats().getSpeed()).isEqualTo(7);
            assertThat(result.playerTwo().finalStats().getSpeed()).isEqualTo(4);
        }

        @ParameterizedTest(name = "{0}")
        @CsvSource({"OWN_TO_OPPONENT,9,9", "BOTH_TO_LOWER,3,3", "BOTH_TO_AVERAGE,6,6"})
        void equalizeModes(EffectSpec.EqualizeMode mode, int ninjaDefense, int knightDefense) {
            var card = magic("eq", always(new EffectSpec.Equalize(Stat.DEFENSE, mode)));

            ResolutionV3 result = resolve(side(NINJA, Stance.DEFENSE, card), side(KNIGHT, Stance.DEFENSE));

            assertThat(result.playerOne().finalStats().getDefense()).isEqualTo(ninjaDefense);
            assertThat(result.playerTwo().finalStats().getDefense()).isEqualTo(knightDefense);
        }

        /** 6.5 and 7.3: simultaneous losses on one stat are capped at the value held before the step. */
        @Test
        void simultaneousCrossFighterLossesAreCappedAtThePreviousValue() {
            CharacterCard weak = fighter("weak", "Pirate", 1, 5, 5);
            CharacterCard strong = fighter("strong", "Mech", 3, 5, 5);
            var steal = magic("steal", always(new EffectSpec.Steal(Stat.ATTACK, Amount.of(3))));
            var lower = magic("lower", always(new EffectSpec.Equalize(Stat.ATTACK, EffectSpec.EqualizeMode.BOTH_TO_LOWER)));

            ResolutionV3 result = resolve(side(weak, Stance.DEFENSE, steal), side(strong, Stance.DEFENSE, lower));

            assertThat(result.playerOne().finalStats().getAttack()).isEqualTo(4);
            assertThat(result.playerTwo().finalStats().getAttack()).isZero();
            assertThat(steps(result, StepV3.CrossTransformationApplied.class)).contains(
                    new StepV3.CrossTransformationApplied(PLAYER_TWO, Stat.ATTACK, 3, 0, true));
        }
    }

    @Nested
    class StancesAndCounters {

        @Test
        void forcedStanceChangesTheCounterAndTheDoubledStat() {
            var card = magic("m", always(new EffectSpec.ForceStance(Target.OPPONENT, Stance.SPEED)));

            ResolutionV3 result = resolve(side(NINJA, Stance.ATTACK, card), side(KNIGHT, Stance.DEFENSE));

            assertThat(result.playerTwo().finalStance()).isEqualTo(Stance.SPEED);
            assertThat(result.playerOne().countered()).isTrue();
            assertThat(result.playerOne().power()).isEqualTo(18 + 8 + 4);
        }

        @Test
        void aRandomStanceChangeIsDrawnDuringResolutionAndRecorded() {
            var card = magic("m", always(new EffectSpec.RandomizeStance(Target.OPPONENT)));

            ResolutionV3 first = engine.resolve(duel(side(NINJA, Stance.ATTACK, card), side(KNIGHT, Stance.DEFENSE)),
                    bound -> 1);

            assertThat(first.playerTwo().finalStance()).isEqualTo(Stance.SPEED);
            assertThat(first.randomOutcomes()).containsExactly(new StepV3.RandomOutcome(first.randomOutcomes().getFirst()
                    .source(), StepV3.RandomStage.STANCE_PHASE, PLAYER_TWO, 2, 1, "SPEED"));
            assertThatThrownBy(() -> engine.resolve(duel(side(NINJA, Stance.ATTACK, card), side(KNIGHT, Stance.DEFENSE))))
                    .isInstanceOf(IllegalStateException.class).hasMessageContaining("random");
        }

        @Test
        void theLastAppliedStanceChangeCountsAndOpposingEffectsComeLast() {
            var own = magic("own", always(new EffectSpec.ForceStance(Target.SELF, Stance.ATTACK)));
            var theirs = magic("theirs", always(new EffectSpec.ForceStance(Target.OPPONENT, Stance.SPEED)));

            ResolutionV3 result = resolve(side(NINJA, Stance.DEFENSE, own), side(KNIGHT, Stance.DEFENSE, theirs));

            assertThat(result.playerOne().finalStance()).isEqualTo(Stance.SPEED);
        }

        @Test
        void aStanceLockNegatesOpposingChangesButNotTheEventsOrItsOwn() {
            var lock = ability("anchor", always(new EffectSpec.StanceLock()));
            var push = magic("push", always(new EffectSpec.ForceStance(Target.OPPONENT, Stance.SPEED)));
            var storm = event("storm", always(new EffectSpec.ForceStance(Target.ALL_FIGHTERS, Stance.ATTACK)));

            ResolutionV3 opposed = resolve(side(withAbility(NINJA, lock), Stance.DEFENSE), side(KNIGHT, Stance.DEFENSE, push));
            assertThat(opposed.playerOne().finalStance()).isEqualTo(Stance.DEFENSE);
            assertThat(steps(opposed, StepV3.StanceChangeBlocked.class)).hasSize(1);

            ResolutionV3 eventful = resolve(storm, side(withAbility(NINJA, lock), Stance.DEFENSE), side(KNIGHT, Stance.DEFENSE));
            assertThat(eventful.playerOne().finalStance()).isEqualTo(Stance.ATTACK);
        }

        @Test
        void cancellationWinsOverABonusChange() {
            var boost = ability("boost", always(new EffectSpec.CounterBonusChange(Target.SELF, Amount.of(3))));
            var cancel = magic("cancel", always(new EffectSpec.CancelCounterBonus(Target.OPPONENT)));

            ResolutionV3 boosted = resolve(side(withAbility(NINJA, boost), Stance.SPEED), side(KNIGHT, Stance.DEFENSE));
            assertThat(boosted.playerOne().counterBonus()).isEqualTo(7);

            ResolutionV3 cancelled = resolve(side(withAbility(NINJA, boost), Stance.SPEED), side(KNIGHT, Stance.DEFENSE, cancel));
            assertThat(cancelled.playerOne().counterBonus()).isZero();
            assertThat(cancelled.playerOne().counterBonusCancelled()).isTrue();
            assertThat(steps(cancelled, StepV3.CounterBonusWithheld.class)).hasSize(1);
        }

        @Test
        void aReducedCounterBonusNeverGoesBelowZero() {
            var sap = magic("sap", always(new EffectSpec.CounterBonusChange(Target.OPPONENT, Amount.of(-9))));

            ResolutionV3 result = resolve(side(NINJA, Stance.SPEED), side(KNIGHT, Stance.DEFENSE, sap));

            assertThat(result.playerOne().countered()).isTrue();
            assertThat(result.playerOne().counterBonus()).isZero();
        }

        /** Q-1: an event may reverse the cycle for its own duel; a reversal is a state, not a toggle. */
        @Test
        void counterCycleReversalIsAStateOfTheDuel() {
            var mirrorWorld = event("mirror-world", always(new EffectSpec.CounterCycleReverse(),
                    new EffectSpec.CounterCycleReverse()));

            ResolutionV3 normal = resolve(side(NINJA, Stance.ATTACK), side(KNIGHT, Stance.SPEED));
            ResolutionV3 reversed = resolve(mirrorWorld, side(NINJA, Stance.ATTACK), side(KNIGHT, Stance.SPEED));

            assertThat(normal.playerOne().countered()).isTrue();
            assertThat(reversed.counterCycleReversed()).isTrue();
            assertThat(reversed.playerOne().countered()).isFalse();
            assertThat(reversed.playerTwo().countered()).isTrue();
            assertThat(steps(reversed, StepV3.CounterCycleReversed.class)).hasSize(2);
        }

        @Test
        void directPowerChangesApplyAfterTheCounterBonusAndAreNotDoubled() {
            var card = magic("m", always(power(Target.SELF, 3), power(Target.OPPONENT, -2)));

            ResolutionV3 result = resolve(side(NINJA, Stance.SPEED, card), side(KNIGHT, Stance.DEFENSE));

            assertThat(result.playerOne().power()).isEqualTo(29 + 3);
            assertThat(result.playerTwo().power()).isEqualTo(27 - 2);
        }
    }

    @Nested
    class Checkpoints {

        @Test
        void anAfterStatsClauseSeesCurrentStats() {
            var surge = event("surge", always(stat(Target.ALL_FIGHTERS, Stat.SPEED, 3)));
            var quick = ability("quick", at(Checkpoint.AFTER_STATS, new Condition.StatCompare(Subject.OWN, Stat.SPEED,
                    StatBasis.CURRENT, Comparison.AT_LEAST, 10, false), power(Target.SELF, 5)));

            ResolutionV3 result = resolve(surge, side(withAbility(NINJA, quick), Stance.DEFENSE), side(KNIGHT, Stance.DEFENSE));

            assertThat(result.playerOne().directPowerModifier()).isEqualTo(5);
            assertThat(steps(result, StepV3.ClauseTriggered.class)).extracting(StepV3.ClauseTriggered::checkpoint)
                    .contains(Checkpoint.AFTER_STATS);
        }

        @Test
        void anAfterStancesClauseSeesFinalStancesAndTheActiveCycle() {
            var mirrorWorld = event("mirror-world", always(new EffectSpec.CounterCycleReverse()));
            var punish = ability("punish", at(Checkpoint.AFTER_STANCES, new Condition.Counters(Subject.OWN),
                    new EffectSpec.CounterBonusChange(Target.SELF, Amount.of(2))));

            ResolutionV3 result = resolve(mirrorWorld, side(withAbility(KNIGHT, punish), Stance.SPEED),
                    side(NINJA, Stance.ATTACK));

            assertThat(result.playerOne().countered()).isTrue();
            assertThat(result.playerOne().counterBonus()).isEqualTo(6);
        }

        @Test
        void aClauseThatWouldProduceAnEarlierPhaseIsRefused() {
            var late = ability("late", at(Checkpoint.AFTER_STANCES, Condition.ALWAYS, stat(Target.SELF, Stat.ATTACK, 1)));

            assertThatThrownBy(() -> resolve(side(withAbility(NINJA, late), Stance.DEFENSE), side(KNIGHT, Stance.DEFENSE)))
                    .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("checkpoint");
        }

        @Test
        void readingLaterStateTooEarlyIsRefused() {
            var early = ability("early", when(new Condition.FinalStance(Subject.OWN, Stance.ATTACK), power(Target.SELF, 1)));

            assertThatThrownBy(() -> resolve(side(withAbility(NINJA, early), Stance.DEFENSE), side(KNIGHT, Stance.DEFENSE)))
                    .isInstanceOf(IllegalStateException.class).hasMessageContaining("AFTER_STANCES");
        }

        /** Battle history (momentum, consecutive attacks) is read as an activation condition only. */
        @Test
        void battleHistoryConditionsActivateTheFightersOwnAbility() {
            var momentum = ability("momentum", when(new Condition.AllOf(List.of(
                    new Condition.OwnConsecutiveResults(DuelResult.WON, Comparison.AT_LEAST, 2),
                    new Condition.OwnConsecutiveStances(Stance.ATTACK, Comparison.AT_LEAST, 2))), power(Target.SELF, 4)));
            CharacterCard fighter = withAbility(NINJA, momentum);
            List<HistoryEntry> streak = List.of(new HistoryEntry("Knight", Stance.DEFENSE, DuelResult.LOST),
                    new HistoryEntry("Ninja", Stance.ATTACK, DuelResult.WON),
                    new HistoryEntry("Pirate", Stance.ATTACK, DuelResult.WON));
            SideSetup hot = new SideSetup(fighter, Stance.DEFENSE, null, List.of(), List.of("Ninja"), streak, 2);
            SideSetup cold = new SideSetup(fighter, Stance.DEFENSE, null, List.of(), List.of("Ninja"), streak.subList(0, 2), 1);

            assertThat(resolve(hot, side(KNIGHT, Stance.DEFENSE)).playerOne().directPowerModifier()).isEqualTo(4);
            assertThat(resolve(cold, side(KNIGHT, Stance.DEFENSE)).playerOne().directPowerModifier()).isZero();
        }
    }

    @Nested
    class RandomChoices {

        @Test
        void aRandomChoiceIsDrawnAtItsCheckpointAndRecorded() {
            var gamble = magic("gamble", always(new EffectSpec.RandomOneOf(List.of(power(Target.SELF, 5),
                    stat(Target.OPPONENT, Stat.ATTACK, -3)))));

            ResolutionV3 result = engine.resolve(duel(side(NINJA, Stance.DEFENSE, gamble), side(KNIGHT, Stance.DEFENSE)),
                    bound -> bound - 1);

            assertThat(result.playerTwo().finalStats().getAttack()).isEqualTo(2);
            assertThat(result.randomOutcomes()).singleElement().satisfies(outcome -> {
                assertThat(outcome.stage()).isEqualTo(StepV3.RandomStage.REVEAL_CLAUSES);
                assertThat(outcome.side()).isEqualTo(PLAYER_ONE);
                assertThat(outcome.bound()).isEqualTo(2);
                assertThat(outcome.value()).isEqualTo(1);
                assertThat(outcome.outcome()).isEqualTo("STAT_CHANGE");
            });
        }
    }

    @Test
    void factionMagicIsUsableOnlyByItsFaction() {
        var ninjaOnly = new SourceDefinition("ninja-art", "Ninja Art", com.arcclash.backend.game.v3.model.SourceKind.MAGIC,
                "Ninja", null, Set.of(), false, List.of(always(power(Target.SELF, 1))));

        assertThat(DuelEngineV3.magicUsableBy(ninjaOnly, "Ninja")).isTrue();
        assertThat(resolve(side(NINJA, Stance.DEFENSE, ninjaOnly), side(KNIGHT, Stance.DEFENSE))
                .playerOne().directPowerModifier()).isEqualTo(1);
        assertThatThrownBy(() -> resolve(side(KNIGHT, Stance.DEFENSE, ninjaOnly), side(NINJA, Stance.DEFENSE)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void protectionKindsAndChargesLimitWhatAShieldBlocks() {
        var stanceWard = ability("stance-ward", always(new EffectSpec.Shield(2, Set.of(InterceptKind.STANCE))));
        var hex = magic("hex", always(stat(Target.OPPONENT, Stat.ATTACK, -2),
                new EffectSpec.ForceStance(Target.OPPONENT, Stance.SPEED)));

        ResolutionV3 result = resolve(side(withAbility(NINJA, stanceWard), Stance.DEFENSE), side(KNIGHT, Stance.DEFENSE, hex));

        assertThat(result.playerOne().finalStats().getAttack()).isEqualTo(6);
        assertThat(result.playerOne().finalStance()).isEqualTo(Stance.DEFENSE);
        assertThat(result.effects()).extracting(EffectRecord::kind, EffectRecord::outcome).contains(
                org.assertj.core.groups.Tuple.tuple("STAT_CHANGE", EffectOutcome.APPLIED),
                org.assertj.core.groups.Tuple.tuple("FORCE_STANCE", EffectOutcome.NEGATED));
    }

    @Test
    void theHistoryOfTheOtherSideIsTheOpponentsRevealedHistory() {
        var scout = ability("scout", when(new Condition.PreviousFighterFaction(Subject.OPPONENT, "Mage"), power(Target.SELF, 2)));
        SideSetup one = side(withAbility(NINJA, scout), Stance.DEFENSE);
        SideSetup two = new SideSetup(KNIGHT, Stance.DEFENSE, null, List.of(), List.of("Knight"),
                List.of(new HistoryEntry("Mage", Stance.SPEED, DuelResult.WON)), 1);

        assertThat(resolve(one, two).playerOne().directPowerModifier()).isEqualTo(2);
        assertThat(PlayerSide.PLAYER_ONE.opponent()).isEqualTo(PLAYER_TWO);
    }
}
