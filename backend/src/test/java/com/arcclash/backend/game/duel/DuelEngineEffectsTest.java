package com.arcclash.backend.game.duel;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.effect.CounterBonusCancel;
import com.arcclash.backend.game.effect.DirectPowerModifier;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.EffectSource;
import com.arcclash.backend.game.effect.ForcedStance;
import com.arcclash.backend.game.effect.NegationReason;
import com.arcclash.backend.game.effect.Protection;
import com.arcclash.backend.game.effect.RandomStanceChange;
import com.arcclash.backend.game.effect.StatModifier;
import com.arcclash.backend.game.effect.StatSwap;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.random.SeededRandomSource;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_ONE;
import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_TWO;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Phase 3 effect types and their interactions: stat swaps (D8), stance changes (D7), counter
 * cancellation, protection (D6) and the deterministic resolution order.
 */
class DuelEngineEffectsTest {

    private static final CharacterDefinition NINJA = fighter("ninja", 8, 3, 7, "Ninja");
    private static final CharacterDefinition KNIGHT = fighter("knight", 5, 9, 4, "Knight");
    private static final CharacterDefinition BALANCED = fighter("balanced", 5, 5, 5, "Mage");

    private static final EffectSource EVENT = EffectSource.battlefieldEvent("event", "Event");
    private static final EffectSource MAGIC_ONE = EffectSource.magic("magic-one", "Magic One", PLAYER_ONE);
    private static final EffectSource MAGIC_TWO = EffectSource.magic("magic-two", "Magic Two", PLAYER_TWO);
    private static final EffectSource SHIELD_ONE = EffectSource.magic("spell-shield", "Spell Shield", PLAYER_ONE);
    private static final EffectSource SHIELD_TWO = EffectSource.magic("spell-shield", "Spell Shield", PLAYER_TWO);
    private static final EffectSource ABILITY_ONE = EffectSource.characterAbility("ability-one", "Ability One", PLAYER_ONE);
    private static final EffectSource ABILITY_TWO = EffectSource.characterAbility("ability-two", "Ability Two", PLAYER_TWO);
    private static final EffectSource SYNERGY_ONE = EffectSource.rosterSynergy("synergy-one", "Synergy One", PLAYER_ONE);

    private final DuelEngine engine = new DuelEngine();

    private static CharacterDefinition fighter(String id, int atk, int def, int spd, String faction) {
        return new CharacterDefinition(id, id, new CharacterStats(atk, def, spd), Set.of(faction));
    }

    private DuelResolution duel(CharacterDefinition one, Stance oneStance, CharacterDefinition two, Stance twoStance,
                                List<DuelEffect> effects) {
        return engine.resolve(new DuelSide(one, oneStance), new DuelSide(two, twoStance), effects, PLAYER_ONE);
    }

    private DuelResolution duel(CharacterDefinition one, Stance oneStance, CharacterDefinition two, Stance twoStance,
                                List<DuelEffect> effects, RandomSource random) {
        return engine.resolve(new DuelSide(one, oneStance), new DuelSide(two, twoStance), effects, PLAYER_ONE, random);
    }

    private static <T extends DuelStep> List<T> steps(DuelResolution result, Class<T> type) {
        return result.steps().stream().filter(type::isInstance).map(type::cast).toList();
    }

    @Nested
    class StatSwaps {

        @Test
        void swapActsOnCurrentValuesAfterAdditiveModifiers() {
            DuelResolution result = duel(KNIGHT, Stance.ATTACK, BALANCED, Stance.ATTACK, List.of(
                    new StatSwap(MAGIC_TWO, PLAYER_ONE, Stat.ATTACK, Stat.DEFENSE),
                    new StatModifier(EVENT, PLAYER_ONE, Stat.ATTACK, 2)));

            // ATK 5 + 2 = 7 is swapped with DEF 9: the buff moves with the value.
            assertThat(result.playerOne().finalStats()).isEqualTo(new CharacterStats(9, 7, 4));
            assertThat(result.playerOne().finalPower()).isEqualTo(20 + 9);
            assertThat(steps(result, DuelStep.StatsSwapped.class)).singleElement().satisfies(swap -> {
                assertThat(swap.before()).isEqualTo(new CharacterStats(7, 9, 4));
                assertThat(swap.after()).isEqualTo(new CharacterStats(9, 7, 4));
            });
        }

        @Test
        void swapActsOnFlooredValues() {
            DuelResolution result = duel(fighter("weak", 2, 6, 3, "Mage"), Stance.ATTACK, BALANCED, Stance.ATTACK,
                    List.of(new StatModifier(MAGIC_TWO, PLAYER_ONE, Stat.ATTACK, -5),
                            new StatSwap(EVENT, PLAYER_ONE, Stat.ATTACK, Stat.DEFENSE)));

            assertThat(result.playerOne().finalStats()).isEqualTo(new CharacterStats(6, 0, 3));
            List<String> order = result.steps().stream().map(step -> step.getClass().getSimpleName())
                    .filter(name -> List.of("StatModified", "StatFloored", "StatsSwapped").contains(name)).toList();
            assertThat(order).containsExactly("StatModified", "StatFloored", "StatsSwapped");
        }

        @Test
        void multipleSwapsApplyInSourceOrderAndTheSamePairTwiceCancelsOut() {
            DuelResolution twice = duel(KNIGHT, Stance.DEFENSE, BALANCED, Stance.ATTACK, List.of(
                    new StatSwap(MAGIC_TWO, PLAYER_ONE, Stat.ATTACK, Stat.DEFENSE),
                    new StatSwap(EVENT, PLAYER_ONE, Stat.ATTACK, Stat.DEFENSE)));
            assertThat(twice.playerOne().finalStats()).isEqualTo(KNIGHT.getStats());
            assertThat(steps(twice, DuelStep.StatsSwapped.class)).extracting(DuelStep.StatsSwapped::source)
                    .containsExactly(EVENT, MAGIC_TWO);

            // Event swaps ATK/DEF first (5/9/4 -> 9/5/4), then the magic swaps DEF/SPD (-> 9/4/5).
            DuelResolution chained = duel(KNIGHT, Stance.DEFENSE, BALANCED, Stance.ATTACK, List.of(
                    new StatSwap(MAGIC_TWO, PLAYER_ONE, Stat.DEFENSE, Stat.SPEED),
                    new StatSwap(EVENT, PLAYER_ONE, Stat.ATTACK, Stat.DEFENSE)));
            assertThat(chained.playerOne().finalStats()).isEqualTo(new CharacterStats(9, 4, 5));
        }

        @Test
        void tieBreakUsesTheFinalSwappedSpeed() {
            // Both 5/5/5 Attack (no counter): power 20 each; swapping P2's DEF/SPD keeps power but not speed.
            DuelResolution result = duel(BALANCED, Stance.ATTACK, fighter("slow", 5, 7, 3, "Mage"), Stance.ATTACK,
                    List.of(new StatSwap(MAGIC_ONE, PLAYER_TWO, Stat.DEFENSE, Stat.SPEED)));

            assertThat(result.playerOne().finalPower()).isEqualTo(result.playerTwo().finalPower());
            assertThat(result.playerTwo().finalStats().getSpeed()).isEqualTo(7);
            assertThat(result.tieBreak()).isEqualTo(TieBreak.FINAL_SPEED);
            assertThat(result.winner()).isEqualTo(PLAYER_TWO);
        }

        @Test
        void swappingStatsThatAreNotDoubledKeepsPower() {
            DuelResolution result = duel(KNIGHT, Stance.SPEED, BALANCED, Stance.SPEED,
                    List.of(new StatSwap(MAGIC_TWO, PLAYER_ONE, Stat.ATTACK, Stat.DEFENSE)));
            assertThat(result.playerOne().finalPower()).isEqualTo(18 + 4);
        }
    }

    @Nested
    class StanceChanges {

        @ParameterizedTest
        @EnumSource(Stance.class)
        void forcedStanceDecidesTheDoubledStatAndBothCounters(Stance forced) {
            for (Stance opponent : Stance.values()) {
                DuelResolution result = duel(KNIGHT, Stance.ATTACK, BALANCED, opponent,
                        List.of(new ForcedStance(MAGIC_TWO, PLAYER_ONE, forced)));

                int expectedOne = 18 + KNIGHT.getStats().get(forced.matchingStat()) + (forced.counters(opponent) ? 4 : 0);
                int expectedTwo = 15 + 5 + (opponent.counters(forced) ? 4 : 0);
                assertThat(result.playerOne().submittedStance()).isEqualTo(Stance.ATTACK);
                assertThat(result.playerOne().finalStance()).isEqualTo(forced);
                assertThat(result.playerOne().finalPower()).as("%s vs %s", forced, opponent).isEqualTo(expectedOne);
                assertThat(result.playerTwo().finalPower()).as("%s vs %s", forced, opponent).isEqualTo(expectedTwo);
            }
        }

        @Test
        void forcedStanceCanHandTheCounterToTheOpponent() {
            // Knight Defense counters Attack (+4); forced into Speed, the Attack opponent now counters it.
            DuelResolution result = duel(KNIGHT, Stance.DEFENSE, BALANCED, Stance.ATTACK,
                    List.of(new ForcedStance(MAGIC_TWO, PLAYER_ONE, Stance.SPEED)));

            assertThat(result.playerOne().counterBonus()).isZero();
            assertThat(result.playerTwo().counterBonus()).isEqualTo(4);
            assertThat(steps(result, DuelStep.StanceChanged.class)).containsExactly(
                    new DuelStep.StanceChanged(PLAYER_ONE, MAGIC_TWO, Stance.DEFENSE, Stance.SPEED, false));
        }

        @Test
        void randomChangePicksOneOfTheTwoOtherStancesWithTheInjectedSource() {
            List<Integer> bounds = new ArrayList<>();
            for (int roll = 0; roll < 2; roll++) {
                int fixed = roll;
                DuelResolution result = duel(KNIGHT, Stance.ATTACK, BALANCED, Stance.ATTACK,
                        List.of(new RandomStanceChange(MAGIC_TWO, PLAYER_ONE)), bound -> {
                            bounds.add(bound);
                            return fixed;
                        });
                Stance expected = roll == 0 ? Stance.DEFENSE : Stance.SPEED;
                assertThat(result.playerOne().finalStance()).isEqualTo(expected);
                assertThat(steps(result, DuelStep.StanceChanged.class)).containsExactly(
                        new DuelStep.StanceChanged(PLAYER_ONE, MAGIC_TWO, Stance.ATTACK, expected, true));
            }
            assertThat(bounds).containsExactly(2, 2);
        }

        @Test
        void randomChangeIsRelativeToTheCurrentStanceAndTheLastChangeCounts() {
            // The event forces Speed first; the magic's random change then picks from Attack/Defense.
            DuelResolution result = duel(KNIGHT, Stance.DEFENSE, BALANCED, Stance.ATTACK, List.of(
                    new RandomStanceChange(MAGIC_TWO, PLAYER_ONE),
                    new ForcedStance(EVENT, PLAYER_ONE, Stance.SPEED)), bound -> 1);

            assertThat(steps(result, DuelStep.StanceChanged.class)).containsExactly(
                    new DuelStep.StanceChanged(PLAYER_ONE, EVENT, Stance.DEFENSE, Stance.SPEED, false),
                    new DuelStep.StanceChanged(PLAYER_ONE, MAGIC_TWO, Stance.SPEED, Stance.DEFENSE, true));
            assertThat(result.playerOne().finalStance()).isEqualTo(Stance.DEFENSE);
        }

        @Test
        void seededRandomOutcomesAreReproducibleAndCoverBothStances() {
            List<Stance> outcomes = new ArrayList<>();
            RandomSource first = new SeededRandomSource(42);
            RandomSource again = new SeededRandomSource(42);
            List<DuelEffect> effects = List.of(new RandomStanceChange(MAGIC_TWO, PLAYER_ONE));
            for (int i = 0; i < 40; i++) {
                DuelResolution one = duel(KNIGHT, Stance.SPEED, BALANCED, Stance.ATTACK, effects, first);
                assertThat(duel(KNIGHT, Stance.SPEED, BALANCED, Stance.ATTACK, effects, again)).isEqualTo(one);
                outcomes.add(one.playerOne().finalStance());
            }
            assertThat(outcomes).containsOnly(Stance.ATTACK, Stance.DEFENSE).contains(Stance.ATTACK, Stance.DEFENSE);
        }

        @Test
        void aRandomEffectWithoutARandomSourceIsAProgrammingError() {
            assertThatThrownBy(() -> duel(KNIGHT, Stance.SPEED, BALANCED, Stance.ATTACK,
                    List.of(new RandomStanceChange(MAGIC_TWO, PLAYER_ONE))))
                    .isInstanceOf(IllegalStateException.class);
        }

        @Test
        void effectsWithoutRandomnessNeverConsumeTheRandomSource() {
            AtomicInteger calls = new AtomicInteger();
            duel(KNIGHT, Stance.SPEED, BALANCED, Stance.ATTACK, List.of(
                    new ForcedStance(MAGIC_TWO, PLAYER_ONE, Stance.DEFENSE),
                    new StatSwap(EVENT, PLAYER_TWO, Stat.ATTACK, Stat.SPEED)), bound -> {
                calls.incrementAndGet();
                return 0;
            });
            assertThat(calls).hasValue(0);
        }
    }

    @Nested
    class CounterCancellation {

        @Test
        void cancelledSideKeepsItsCounterRelationshipButReceivesNoBonus() {
            DuelResolution result = duel(KNIGHT, Stance.DEFENSE, NINJA, Stance.ATTACK,
                    List.of(new CounterBonusCancel(MAGIC_TWO, PLAYER_ONE)));

            assertThat(result.playerOne().counterBonus()).isZero();
            assertThat(result.playerOne().counterBonusCancelled()).isTrue();
            assertThat(result.playerOne().finalPower()).isEqualTo(18 + 9);
            assertThat(result.playerTwo().counterBonusCancelled()).isFalse();
            assertThat(steps(result, DuelStep.CounterBonusCancelled.class)).containsExactly(
                    new DuelStep.CounterBonusCancelled(PLAYER_ONE, MAGIC_TWO));
            assertThat(steps(result, DuelStep.CounterBonusWithheld.class)).containsExactly(
                    new DuelStep.CounterBonusWithheld(PLAYER_ONE, Stance.DEFENSE, Stance.ATTACK, 4));
            assertThat(steps(result, DuelStep.CounterBonusApplied.class)).isEmpty();
        }

        @Test
        void cancellingASideThatDoesNotCounterOnlyLogsTheCancellation() {
            DuelResolution result = duel(KNIGHT, Stance.ATTACK, NINJA, Stance.DEFENSE,
                    List.of(new CounterBonusCancel(MAGIC_TWO, PLAYER_ONE)));

            assertThat(steps(result, DuelStep.CounterBonusWithheld.class)).isEmpty();
            assertThat(result.playerTwo().counterBonus()).as("the opponent's counter is untouched").isEqualTo(4);
        }

        @Test
        void cancellationIsEvaluatedOnTheFinalStance() {
            // P1 submits Attack (no counter vs Attack), is forced into Defense (counters Attack), but is cancelled.
            DuelResolution result = duel(KNIGHT, Stance.ATTACK, NINJA, Stance.ATTACK, List.of(
                    new ForcedStance(EVENT, PLAYER_ONE, Stance.DEFENSE),
                    new CounterBonusCancel(MAGIC_TWO, PLAYER_ONE)));

            assertThat(result.playerOne().finalStance()).isEqualTo(Stance.DEFENSE);
            assertThat(result.playerOne().counterBonus()).isZero();
            assertThat(steps(result, DuelStep.CounterBonusWithheld.class)).hasSize(1);
        }
    }

    @Nested
    class Protections {

        @Test
        void shieldNegatesTheOpponentsHarmfulMagicAndLogsWhichAndWhy() {
            StatModifier curse = new StatModifier(MAGIC_TWO, PLAYER_ONE, Stat.ATTACK, -3);
            DuelResolution result = duel(NINJA, Stance.ATTACK, KNIGHT, Stance.ATTACK, List.of(
                    curse, new Protection(SHIELD_ONE, PLAYER_ONE)));

            assertThat(result.playerOne().finalStats()).isEqualTo(NINJA.getStats());
            assertThat(steps(result, DuelStep.ProtectionGranted.class)).containsExactly(
                    new DuelStep.ProtectionGranted(PLAYER_ONE, SHIELD_ONE));
            assertThat(steps(result, DuelStep.EffectNegated.class)).containsExactly(
                    new DuelStep.EffectNegated(PLAYER_ONE, SHIELD_ONE, curse, NegationReason.HARMFUL_EFFECT_FROM_OPPONENT));
            assertThat(steps(result, DuelStep.StatModified.class)).isEmpty();
        }

        @Test
        void publicEventsAndTheProtectedPlayersOwnEffectsCannotBeNegated() {
            DuelResolution result = duel(NINJA, Stance.ATTACK, KNIGHT, Stance.ATTACK, List.of(
                    shield(),
                    new StatModifier(EVENT, PLAYER_ONE, Stat.SPEED, -2),
                    new StatSwap(EVENT, PLAYER_ONE, Stat.ATTACK, Stat.DEFENSE),
                    new StatModifier(ABILITY_ONE, PLAYER_ONE, Stat.DEFENSE, -1)));

            assertThat(steps(result, DuelStep.EffectNegated.class)).isEmpty();
            assertThat(result.playerOne().finalStats()).isEqualTo(new CharacterStats(2, 8, 5));
        }

        @Test
        void everyHarmfulKindFromTheOpponentIsEligible() {
            List<DuelEffect> harmful = List.of(
                    new StatModifier(MAGIC_TWO, PLAYER_ONE, Stat.DEFENSE, -3),
                    new StatSwap(MAGIC_TWO, PLAYER_ONE, Stat.ATTACK, Stat.DEFENSE),
                    new ForcedStance(MAGIC_TWO, PLAYER_ONE, Stance.SPEED),
                    new RandomStanceChange(MAGIC_TWO, PLAYER_ONE),
                    new CounterBonusCancel(MAGIC_TWO, PLAYER_ONE),
                    new DirectPowerModifier(MAGIC_TWO, PLAYER_ONE, -2));
            for (DuelEffect effect : harmful) {
                DuelResolution result = duel(KNIGHT, Stance.DEFENSE, NINJA, Stance.ATTACK, List.of(effect, shield()),
                        bound -> 0);
                assertThat(steps(result, DuelStep.EffectNegated.class)).as(effect.toString()).singleElement()
                        .satisfies(negated -> assertThat(negated.negated()).isEqualTo(effect));
                assertThat(result.playerOne().finalPower()).as(effect.toString()).isEqualTo(18 + 9 + 4);
            }
        }

        @Test
        void beneficialEffectsFromTheOpponentAreNotHarmful() {
            DuelResolution result = duel(KNIGHT, Stance.ATTACK, NINJA, Stance.ATTACK, List.of(
                    shield(), new StatModifier(MAGIC_TWO, PLAYER_ONE, Stat.ATTACK, 2),
                    new DirectPowerModifier(MAGIC_TWO, PLAYER_ONE, 1)));

            assertThat(steps(result, DuelStep.EffectNegated.class)).isEmpty();
            assertThat(result.playerOne().finalPower()).isEqualTo(18 + 2 + 7 + 1);
        }

        /** D6: one shield blocks one atomic effect; the same card's other harmful effect applies normally. */
        @Test
        void oneShieldNegatesOnlyTheFirstEligibleEffectEvenWithinOneSource() {
            StatModifier minusDefense = new StatModifier(MAGIC_TWO, PLAYER_ONE, Stat.DEFENSE, -2);
            StatModifier minusSpeed = new StatModifier(MAGIC_TWO, PLAYER_ONE, Stat.SPEED, -2);
            DuelResolution result = duel(KNIGHT, Stance.DEFENSE, NINJA, Stance.ATTACK, List.of(
                    shield(), minusDefense, minusSpeed, new StatModifier(MAGIC_TWO, PLAYER_TWO, Stat.ATTACK, 2)));

            assertThat(steps(result, DuelStep.EffectNegated.class)).extracting(DuelStep.EffectNegated::negated)
                    .containsExactly(minusDefense);
            assertThat(result.playerOne().finalStats()).as("the second debuff applies normally")
                    .isEqualTo(new CharacterStats(5, 9, 2));
            assertThat(result.playerTwo().finalStats().getAttack()).as("the caster's own buff applies").isEqualTo(10);
        }

        @Test
        void twoShieldsNegateTwoEffectsOfOneSourceAndIdenticalEffectsCountSeparately() {
            EffectSource ward = EffectSource.characterAbility("ward", "Ward", PLAYER_ONE);
            StatModifier minusTwo = new StatModifier(MAGIC_TWO, PLAYER_ONE, Stat.DEFENSE, -2);
            DuelResolution twoShields = duel(KNIGHT, Stance.DEFENSE, NINJA, Stance.ATTACK, List.of(
                    shield(), new Protection(ward, PLAYER_ONE), minusTwo,
                    new StatModifier(MAGIC_TWO, PLAYER_ONE, Stat.DEFENSE, -2)));
            assertThat(steps(twoShields, DuelStep.EffectNegated.class)).hasSize(2);
            assertThat(twoShields.playerOne().finalStats()).isEqualTo(KNIGHT.getStats());

            // Two equal records from one card are two effects: one shield blocks only the first.
            DuelResolution oneShield = duel(KNIGHT, Stance.DEFENSE, NINJA, Stance.ATTACK, List.of(
                    shield(), minusTwo, new StatModifier(MAGIC_TWO, PLAYER_ONE, Stat.DEFENSE, -2)));
            assertThat(steps(oneShield, DuelStep.EffectNegated.class)).hasSize(1);
            assertThat(oneShield.playerOne().finalStats().getDefense()).isEqualTo(7);
        }

        /** A swap is one atomic transformation: one shield blocks the whole swap, not one of its two stats. */
        @Test
        void aSwapIsOneEffect() {
            StatSwap swap = new StatSwap(MAGIC_TWO, PLAYER_ONE, Stat.ATTACK, Stat.DEFENSE);
            DuelResolution result = duel(KNIGHT, Stance.DEFENSE, NINJA, Stance.ATTACK, List.of(shield(), swap,
                    new StatModifier(MAGIC_TWO, PLAYER_ONE, Stat.SPEED, -1)));

            // The stat debuff resolves first (stat phase) and takes the shield; the swap then applies whole.
            assertThat(steps(result, DuelStep.EffectNegated.class)).extracting(DuelStep.EffectNegated::negated)
                    .singleElement().isInstanceOf(StatModifier.class);
            assertThat(result.playerOne().finalStats()).isEqualTo(new CharacterStats(9, 5, 4));

            DuelResolution swapOnly = duel(KNIGHT, Stance.DEFENSE, NINJA, Stance.ATTACK, List.of(shield(), swap));
            assertThat(steps(swapOnly, DuelStep.EffectNegated.class)).extracting(DuelStep.EffectNegated::negated)
                    .containsExactly(swap);
            assertThat(swapOnly.playerOne().finalStats()).isEqualTo(KNIGHT.getStats());
        }

        @Test
        void theFirstEligibleEffectInResolutionOrderIsNegated() {
            // Phase order first: the magic's stat debuff (stat phase) precedes the ability's swap
            // (transformation phase), even though abilities precede magic within one phase.
            DuelResolution byPhase = duel(KNIGHT, Stance.DEFENSE, NINJA, Stance.ATTACK, List.of(
                    shield(),
                    new StatSwap(ABILITY_TWO, PLAYER_ONE, Stat.ATTACK, Stat.DEFENSE),
                    new StatModifier(MAGIC_TWO, PLAYER_ONE, Stat.DEFENSE, -3)));
            assertThat(steps(byPhase, DuelStep.EffectNegated.class)).extracting(n -> n.negated().source())
                    .containsExactly(MAGIC_TWO);
            assertThat(byPhase.playerOne().finalStats()).isEqualTo(new CharacterStats(9, 5, 4));

            // Within one phase, source order: the ability precedes the magic.
            DuelResolution bySource = duel(KNIGHT, Stance.DEFENSE, NINJA, Stance.ATTACK, List.of(
                    shield(),
                    new StatModifier(MAGIC_TWO, PLAYER_ONE, Stat.DEFENSE, -3),
                    new StatModifier(ABILITY_TWO, PLAYER_ONE, Stat.ATTACK, -1)));
            assertThat(steps(bySource, DuelStep.EffectNegated.class)).extracting(n -> n.negated().source())
                    .containsExactly(ABILITY_TWO);
            assertThat(bySource.playerOne().finalStats()).isEqualTo(new CharacterStats(5, 6, 4));
        }

        @Test
        void twoProtectionsNegateTwoSourcesAndAnUnusedOneOnlyAppearsAsGranted() {
            EffectSource abilityShield = EffectSource.characterAbility("ward", "Ward", PLAYER_ONE);
            DuelResolution result = duel(KNIGHT, Stance.DEFENSE, NINJA, Stance.ATTACK, List.of(
                    shield(), new Protection(abilityShield, PLAYER_ONE),
                    new StatModifier(ABILITY_TWO, PLAYER_ONE, Stat.ATTACK, -1),
                    new StatModifier(MAGIC_TWO, PLAYER_ONE, Stat.DEFENSE, -3)));

            // Protections are used in source order too: the ability's ward before the magic shield.
            assertThat(steps(result, DuelStep.EffectNegated.class)).extracting(DuelStep.EffectNegated::protection)
                    .containsExactly(abilityShield, SHIELD_ONE);
            assertThat(result.playerOne().finalStats()).isEqualTo(KNIGHT.getStats());

            DuelResolution unused = duel(KNIGHT, Stance.DEFENSE, NINJA, Stance.ATTACK, List.of(shield()));
            assertThat(steps(unused, DuelStep.ProtectionGranted.class)).hasSize(1);
            assertThat(steps(unused, DuelStep.EffectNegated.class)).isEmpty();
        }

        @Test
        void bothPlayersCanBeShieldedAtOnce() {
            DuelResolution result = duel(KNIGHT, Stance.DEFENSE, NINJA, Stance.ATTACK, List.of(
                    new Protection(SHIELD_ONE, PLAYER_ONE),
                    new Protection(SHIELD_TWO, PLAYER_TWO),
                    new StatModifier(ABILITY_ONE, PLAYER_TWO, Stat.ATTACK, -2),
                    new StatModifier(ABILITY_TWO, PLAYER_ONE, Stat.DEFENSE, -2)));

            // Player one's ability resolves first (controller order), so player two's shield acts first.
            assertThat(steps(result, DuelStep.EffectNegated.class)).extracting(DuelStep.EffectNegated::side)
                    .containsExactly(PLAYER_TWO, PLAYER_ONE);
            assertThat(result.playerOne().finalStats()).isEqualTo(KNIGHT.getStats());
            assertThat(result.playerTwo().finalStats()).isEqualTo(NINJA.getStats());
        }

        private static DuelEffect shield() {
            return new Protection(SHIELD_ONE, PLAYER_ONE);
        }
    }

    @Nested
    class OrderingAndInteractions {

        /** Every source type and phase at once, with the exact explanation log. */
        @Test
        void synergyEventAbilityMagicProtectionSwapStanceCounterAndTieBreakResolveInOrder() {
            EffectSource event = EffectSource.battlefieldEvent("chaotic-battlefield", "Chaotic Battlefield");
            EffectSource battleOrder = EffectSource.battleOrderSynergy("surprise-raid", "Surprise Raid", PLAYER_TWO);
            List<DuelEffect> effects = List.of(
                    new StatModifier(MAGIC_TWO, PLAYER_ONE, Stat.SPEED, -3),               // negated by P1's shield
                    new Protection(SHIELD_ONE, PLAYER_ONE),
                    new StatSwap(event, PLAYER_ONE, Stat.ATTACK, Stat.DEFENSE),
                    new StatSwap(event, PLAYER_TWO, Stat.ATTACK, Stat.DEFENSE),
                    new StatModifier(SYNERGY_ONE, PLAYER_ONE, Stat.ATTACK, 1),
                    new StatModifier(battleOrder, PLAYER_TWO, Stat.ATTACK, 2),
                    new ForcedStance(ABILITY_TWO, PLAYER_TWO, Stance.DEFENSE));
            // P1 knight 5/9/4 Attack: ATK 6 -> swap -> 9/6/4, Attack doubles 9: 19 + 9 = 28.
            // P2 ninja 8/3/7 Speed: ATK 10 -> swap -> 3/10/7, forced Defense doubles 10: 20 + 10 = 30,
            // and Defense counters Attack: 34.
            DuelResolution result = duel(KNIGHT, Stance.ATTACK, NINJA, Stance.SPEED, effects);

            assertThat(result.steps()).containsExactly(
                    new DuelStep.FighterRevealed(PLAYER_ONE, "knight", KNIGHT.getStats(), Stance.ATTACK),
                    new DuelStep.FighterRevealed(PLAYER_TWO, "ninja", NINJA.getStats(), Stance.SPEED),
                    new DuelStep.ProtectionGranted(PLAYER_ONE, SHIELD_ONE),
                    new DuelStep.StatModified(PLAYER_ONE, SYNERGY_ONE, Stat.ATTACK, 1, 5, 6),
                    new DuelStep.StatModified(PLAYER_TWO, battleOrder, Stat.ATTACK, 2, 8, 10),
                    new DuelStep.EffectNegated(PLAYER_ONE, SHIELD_ONE, effects.getFirst(),
                            NegationReason.HARMFUL_EFFECT_FROM_OPPONENT),
                    new DuelStep.StatsSwapped(PLAYER_ONE, event, Stat.ATTACK, Stat.DEFENSE,
                            new CharacterStats(6, 9, 4), new CharacterStats(9, 6, 4)),
                    new DuelStep.StatsSwapped(PLAYER_TWO, event, Stat.ATTACK, Stat.DEFENSE,
                            new CharacterStats(10, 3, 7), new CharacterStats(3, 10, 7)),
                    new DuelStep.StanceChanged(PLAYER_TWO, ABILITY_TWO, Stance.SPEED, Stance.DEFENSE, false),
                    new DuelStep.BasePowerCalculated(PLAYER_ONE, new CharacterStats(9, 6, 4), Stance.ATTACK, 19, 9, 28),
                    new DuelStep.BasePowerCalculated(PLAYER_TWO, new CharacterStats(3, 10, 7), Stance.DEFENSE, 20, 10, 30),
                    new DuelStep.CounterBonusApplied(PLAYER_TWO, Stance.DEFENSE, Stance.ATTACK, 4, 30, 34),
                    new DuelStep.FinalPower(PLAYER_ONE, 28),
                    new DuelStep.FinalPower(PLAYER_TWO, 34),
                    new DuelStep.WinnerDeclared(PLAYER_TWO, 34, 28));
        }

        @Test
        void fullTiesAfterTransformationsStillProduceExactlyOneWinner() {
            DuelResolution result = engine.resolve(new DuelSide(BALANCED, Stance.ATTACK),
                    new DuelSide(fighter("mirror", 5, 5, 5, "Ninja"), Stance.DEFENSE), List.of(
                            new ForcedStance(MAGIC_ONE, PLAYER_TWO, Stance.ATTACK),
                            new StatSwap(EVENT, PLAYER_ONE, Stat.ATTACK, Stat.SPEED)), PLAYER_TWO);

            assertThat(result.tieBreak()).isEqualTo(TieBreak.PRIORITY_MARKER);
            assertThat(result.winner()).isEqualTo(PLAYER_TWO);
        }

        /**
         * A random interleaving of the sources. Effects of one source keep their printed order, which
         * is part of the source's definition; everything else about the input order is arbitrary.
         */
        private static List<DuelEffect> interleaveSources(List<DuelEffect> effects, Random random) {
            java.util.Map<EffectSource, java.util.ArrayDeque<DuelEffect>> bySource = new java.util.LinkedHashMap<>();
            effects.forEach(e -> bySource.computeIfAbsent(e.source(), k -> new java.util.ArrayDeque<>()).add(e));
            List<java.util.ArrayDeque<DuelEffect>> queues = new ArrayList<>(bySource.values());
            List<DuelEffect> result = new ArrayList<>();
            while (!queues.isEmpty()) {
                int pick = random.nextInt(queues.size());
                result.add(queues.get(pick).poll());
                if (queues.get(pick).isEmpty()) {
                    queues.remove(pick);
                }
            }
            return result;
        }

        @Test
        void resolutionIsIndependentOfTheInputOrder() {
            EffectSource event = EffectSource.battlefieldEvent("chaotic-battlefield", "Chaotic Battlefield");
            List<DuelEffect> effects = new ArrayList<>(List.of(
                    new StatModifier(MAGIC_TWO, PLAYER_ONE, Stat.SPEED, -3),
                    new Protection(SHIELD_ONE, PLAYER_ONE),
                    new StatSwap(event, PLAYER_ONE, Stat.ATTACK, Stat.DEFENSE),
                    new StatSwap(event, PLAYER_TWO, Stat.ATTACK, Stat.DEFENSE),
                    new StatModifier(SYNERGY_ONE, PLAYER_ONE, Stat.ATTACK, 1),
                    new StatModifier(ABILITY_TWO, PLAYER_ONE, Stat.DEFENSE, -1),
                    new RandomStanceChange(ABILITY_ONE, PLAYER_TWO),
                    new ForcedStance(MAGIC_TWO, PLAYER_TWO, Stance.DEFENSE),
                    new CounterBonusCancel(ABILITY_TWO, PLAYER_ONE),
                    new DirectPowerModifier(MAGIC_ONE, PLAYER_ONE, 2)));
            DuelResolution reference = duel(KNIGHT, Stance.ATTACK, NINJA, Stance.SPEED, effects,
                    new SeededRandomSource(7));
            Random shuffler = new Random(99);
            for (int i = 0; i < 200; i++) {
                assertThat(duel(KNIGHT, Stance.ATTACK, NINJA, Stance.SPEED, interleaveSources(effects, shuffler),
                        new SeededRandomSource(7))).isEqualTo(reference);
            }
        }
    }
}
