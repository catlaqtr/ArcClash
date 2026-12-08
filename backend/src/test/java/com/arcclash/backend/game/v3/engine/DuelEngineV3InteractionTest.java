package com.arcclash.backend.game.v3.engine;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.model.Amount;
import com.arcclash.backend.game.v3.model.Condition;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.EffectSpec.AmplifyScope;
import com.arcclash.backend.game.v3.model.EffectSpec.SuppressReach;
import com.arcclash.backend.game.v3.model.EffectSpec.SuppressScope;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SourceKind;
import com.arcclash.backend.game.v3.model.Target;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_ONE;
import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_TWO;
import static com.arcclash.backend.game.v3.V3.CALM;
import static com.arcclash.backend.game.v3.V3.KNIGHT;
import static com.arcclash.backend.game.v3.V3.NINJA;
import static com.arcclash.backend.game.v3.V3.ability;
import static com.arcclash.backend.game.v3.V3.always;
import static com.arcclash.backend.game.v3.V3.duel;
import static com.arcclash.backend.game.v3.V3.event;
import static com.arcclash.backend.game.v3.V3.magic;
import static com.arcclash.backend.game.v3.V3.power;
import static com.arcclash.backend.game.v3.V3.rosterSynergy;
import static com.arcclash.backend.game.v3.V3.shield;
import static com.arcclash.backend.game.v3.V3.side;
import static com.arcclash.backend.game.v3.V3.stat;
import static com.arcclash.backend.game.v3.V3.unsuppressible;
import static com.arcclash.backend.game.v3.V3.when;
import static com.arcclash.backend.game.v3.V3.withAbility;
import static com.arcclash.backend.game.v3.engine.DuelEngineV3EffectsTest.steps;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Acceptance criteria 3, 4 and 7 of the E2 plan: suppression (the six rules of 7.4), amplification
 * (7.5), interception and redirection (7.6) and one test per row of the contradiction table (7.7).
 */
class DuelEngineV3InteractionTest {

    private final DuelEngineV3 engine = new DuelEngineV3();

    private ResolutionV3 resolve(SourceDefinition event, SideSetup one, SideSetup two) {
        return engine.resolve(duel(event, one, two), new SeededRandomSource(11));
    }

    private ResolutionV3 resolve(SideSetup one, SideSetup two) {
        return resolve(CALM, one, two);
    }

    private static SourceDefinition suppressor(String id, SourceKind kind, SuppressScope scope) {
        return SourceDefinition.of(id, id, kind, always(new EffectSpec.Suppress(scope, null)));
    }

    private static final SourceDefinition BOOST = magic("boost", always(power(Target.SELF, 5)));

    @Nested
    class Suppression {

        @Test
        void rule1_anUnsuppressibleSourceIsNeverSuppressed() {
            var seal = ability("seal", always(new EffectSpec.Suppress(SuppressScope.OPPONENT_MAGIC, null)));

            ResolutionV3 result = resolve(side(withAbility(NINJA, seal), Stance.DEFENSE),
                    side(KNIGHT, Stance.DEFENSE, unsuppressible(BOOST)));

            assertThat(result.playerTwo().directPowerModifier()).isEqualTo(5);
            assertThat(steps(result, StepV3.SuppressionIgnored.class)).singleElement()
                    .extracting(step -> step.target().id()).isEqualTo("boost");
            assertThat(steps(result, StepV3.SourceSuppressed.class)).isEmpty();
        }

        @Test
        void rule2_suppressionIsDecidedBeforeAmplification() {
            var amplifier = ability("focus", always(new EffectSpec.Amplify(AmplifyScope.OWN_MAGIC, 3)));
            var seal = magic("seal", always(new EffectSpec.Suppress(SuppressScope.OPPONENT_ABILITY, null)));

            ResolutionV3 result = resolve(side(withAbility(NINJA, amplifier), Stance.DEFENSE, BOOST),
                    side(KNIGHT, Stance.DEFENSE, seal));

            assertThat(result.playerOne().directPowerModifier()).isEqualTo(5);
            assertThat(steps(result, StepV3.SourceAmplified.class)).isEmpty();
        }

        @Test
        void rule3_mutualSuppressionSuppressesBoth() {
            var seal = SourceDefinition.of("seal", "seal", SourceKind.MAGIC,
                    always(new EffectSpec.Suppress(SuppressScope.OPPONENT_MAGIC, null)), always(power(Target.SELF, 2)));

            ResolutionV3 result = resolve(side(NINJA, Stance.DEFENSE, seal), side(KNIGHT, Stance.DEFENSE, seal));

            assertThat(steps(result, StepV3.SourceSuppressed.class)).hasSize(2);
            assertThat(result.playerOne().directPowerModifier()).isZero();
            assertThat(result.playerTwo().directPowerModifier()).isZero();
        }

        @Test
        void rule4_suppressedMagicIsConsumedAndContributesNothing() {
            var seal = ability("seal", always(new EffectSpec.Suppress(SuppressScope.OPPONENT_MAGIC, null)));

            ResolutionV3 result = resolve(side(withAbility(NINJA, seal), Stance.DEFENSE), side(KNIGHT, Stance.DEFENSE, BOOST));

            assertThat(result.playerTwo().directPowerModifier()).isZero();
            assertThat(result.effects()).isEmpty();
            assertThat(steps(result, StepV3.SuppressedMagicConsumed.class)).singleElement()
                    .extracting(StepV3.SuppressedMagicConsumed::side).isEqualTo(PLAYER_TWO);
        }

        @Test
        void rule5_protectionDoesNotStopSuppressionAndASuppressedShieldIsNeverGranted() {
            var seal = ability("seal", always(new EffectSpec.Suppress(SuppressScope.OPPONENT_MAGIC, null),
                    new EffectSpec.Suppress(SuppressScope.OPPONENT_ABILITY, null)));
            var ward = magic("ward", always(shield()));
            var guard = ability("guard", always(shield()));
            var curse = magic("curse", always(stat(Target.OPPONENT, Stat.ATTACK, -3)));

            ResolutionV3 result = resolve(side(withAbility(NINJA, seal), Stance.DEFENSE, curse),
                    side(withAbility(KNIGHT, guard), Stance.DEFENSE, ward));

            assertThat(steps(result, StepV3.ProtectionGranted.class)).isEmpty();
            assertThat(result.playerTwo().finalStats().getAttack()).isEqualTo(2);
        }

        @Test
        void rule6_aSuppressedEventIsStillTheActiveEventForConditions() {
            var bloodMoon = event("blood-moon", always(stat(Target.ALL_FIGHTERS, Stat.ATTACK, 2)));
            var hush = ability("hush", always(new EffectSpec.Suppress(SuppressScope.EVENT, SuppressReach.DUEL)));
            var moonlit = magic("moonlit", when(new Condition.EventIs("blood-moon"), power(Target.SELF, 1)));

            ResolutionV3 result = resolve(bloodMoon, side(withAbility(NINJA, hush), Stance.DEFENSE, moonlit),
                    side(KNIGHT, Stance.DEFENSE));

            assertThat(result.playerOne().finalStats().getAttack()).isEqualTo(8);
            assertThat(result.playerTwo().finalStats().getAttack()).isEqualTo(5);
            assertThat(result.playerOne().directPowerModifier()).isEqualTo(1);
        }

        @Test
        void eventReachForOneFighterKeepsTheOtherFighterAndDuelWideRules() {
            var mirrorStorm = event("mirror-storm", always(new EffectSpec.CounterCycleReverse(),
                    stat(Target.ALL_FIGHTERS, Stat.ATTACK, -2)));
            var cloak = ability("cloak", always(new EffectSpec.Suppress(SuppressScope.EVENT, SuppressReach.OWN_FIGHTER)));

            ResolutionV3 result = resolve(mirrorStorm, side(withAbility(NINJA, cloak), Stance.ATTACK),
                    side(KNIGHT, Stance.SPEED));

            assertThat(result.playerOne().finalStats().getAttack()).isEqualTo(8);
            assertThat(result.playerTwo().finalStats().getAttack()).isEqualTo(3);
            assertThat(result.counterCycleReversed()).isTrue();
            assertThat(steps(result, StepV3.EventEffectsRemoved.class)).singleElement()
                    .extracting(StepV3.EventEffectsRemoved::side).isEqualTo(PLAYER_ONE);
        }

        @Test
        void eventReachForTheDuelRemovesRuleChangesToo() {
            var mirrorWorld = event("mirror-world", always(new EffectSpec.CounterCycleReverse()));
            var hush = ability("hush", always(new EffectSpec.Suppress(SuppressScope.EVENT, SuppressReach.DUEL)));

            ResolutionV3 result = resolve(mirrorWorld, side(withAbility(NINJA, hush), Stance.ATTACK),
                    side(KNIGHT, Stance.SPEED));

            assertThat(result.counterCycleReversed()).isFalse();
            assertThat(result.playerOne().countered()).isTrue();
        }

        @Test
        void anEventSuppressesBothSidesAlike() {
            var antiMagic = event("anti-magic", always(new EffectSpec.Suppress(SuppressScope.ALL_MAGIC, null)));

            ResolutionV3 result = resolve(antiMagic, side(NINJA, Stance.DEFENSE, BOOST), side(KNIGHT, Stance.DEFENSE, BOOST));

            assertThat(steps(result, StepV3.SourceSuppressed.class)).hasSize(2);
            assertThat(steps(result, StepV3.SuppressedMagicConsumed.class)).hasSize(2);
        }

        @Test
        void synergyScopesTargetOnlyTheOpposingSynergies() {
            var pack = rosterSynergy("pack", always(power(Target.SELF, 1)));
            var silence = suppressor("silence", SourceKind.MAGIC, SuppressScope.OPPONENT_ROSTER_SYNERGIES);

            ResolutionV3 result = resolve(side(NINJA, Stance.DEFENSE, silence, pack), side(KNIGHT, Stance.DEFENSE, null, pack));

            assertThat(result.playerOne().directPowerModifier()).isEqualTo(1);
            assertThat(result.playerTwo().directPowerModifier()).isZero();
        }

        @Test
        void aSourceHitBySeveralSuppressionsIsSuppressedOnceAndNamesAll() {
            var seal = ability("seal", always(new EffectSpec.Suppress(SuppressScope.OPPONENT_MAGIC, null)));
            var antiMagic = event("anti-magic", always(new EffectSpec.Suppress(SuppressScope.ALL_MAGIC, null)));

            ResolutionV3 result = resolve(antiMagic, side(withAbility(NINJA, seal), Stance.DEFENSE),
                    side(KNIGHT, Stance.DEFENSE, BOOST));

            assertThat(steps(result, StepV3.SourceSuppressed.class)).singleElement()
                    .extracting(step -> step.by().stream().map(SourceRef::id).toList())
                    .isEqualTo(List.of("anti-magic", "seal"));
        }
    }

    @Nested
    class Amplification {

        @Test
        void amplificationRaisesOnlyBeneficialAmountsOfOwnSources() {
            var focus = ability("focus", always(new EffectSpec.Amplify(AmplifyScope.OWN_MAGIC, 2)));
            var mixed = magic("mixed", always(stat(Target.SELF, Stat.ATTACK, 2), stat(Target.SELF, Stat.DEFENSE, -1),
                    stat(Target.OPPONENT, Stat.SPEED, -1), new EffectSpec.ForceStance(Target.SELF, Stance.ATTACK)));

            ResolutionV3 result = resolve(side(withAbility(NINJA, focus), Stance.DEFENSE, mixed), side(KNIGHT, Stance.DEFENSE));

            assertThat(result.playerOne().finalStats()).isEqualTo(new com.arcclash.backend.game.duel.CharacterStats(12, 2, 7));
            assertThat(result.playerTwo().finalStats().getSpeed()).isEqualTo(1);
            assertThat(result.playerOne().finalStance()).isEqualTo(Stance.ATTACK);
        }

        @Test
        void severalAmplifiersAddUpAndAnAmplifierIsNeverAmplified() {
            var focus = ability("focus", always(new EffectSpec.Amplify(AmplifyScope.OWN_MAGIC, 1)));
            var pack = rosterSynergy("pack", always(new EffectSpec.Amplify(AmplifyScope.OWN_MAGIC, 2)));
            var echo = magic("echo", always(new EffectSpec.Amplify(AmplifyScope.OWN_ABILITY, 5), power(Target.SELF, 1)));

            ResolutionV3 result = resolve(side(withAbility(NINJA, focus), Stance.DEFENSE, echo, pack),
                    side(KNIGHT, Stance.DEFENSE));

            assertThat(result.playerOne().directPowerModifier()).isEqualTo(1 + 1 + 2);
            assertThat(steps(result, StepV3.SourceAmplified.class)).extracting(step -> step.target().id(),
                    StepV3.SourceAmplified::amount).containsExactly(
                    org.assertj.core.groups.Tuple.tuple("echo", 2), org.assertj.core.groups.Tuple.tuple("echo", 1),
                    org.assertj.core.groups.Tuple.tuple("focus", 5));
        }

        @Test
        void theEventIsNeverAmplified() {
            var bloodMoon = event("blood-moon", always(stat(Target.ALL_FIGHTERS, Stat.ATTACK, 2)));
            var pack = rosterSynergy("pack", always(new EffectSpec.Amplify(AmplifyScope.OWN_SYNERGIES, 3)));

            ResolutionV3 result = resolve(bloodMoon, side(NINJA, Stance.DEFENSE, null, pack), side(KNIGHT, Stance.DEFENSE));

            assertThat(result.playerOne().finalStats().getAttack()).isEqualTo(10);
        }

        @Test
        void stealAndConvertAmountsAreAmplified() {
            var focus = ability("focus", always(new EffectSpec.Amplify(AmplifyScope.OWN_MAGIC, 1)));
            var heist = magic("heist", always(new EffectSpec.Steal(Stat.ATTACK, Amount.of(1)),
                    new EffectSpec.Convert(Target.SELF, Stat.DEFENSE, Stat.SPEED, Amount.of(1))));

            ResolutionV3 result = resolve(side(withAbility(NINJA, focus), Stance.DEFENSE, heist), side(KNIGHT, Stance.DEFENSE));

            assertThat(result.playerOne().finalStats()).isEqualTo(new com.arcclash.backend.game.duel.CharacterStats(10, 1, 9));
        }
    }

    @Nested
    class Redirection {

        private final SourceDefinition mirror = ability("mirror", always(new EffectSpec.Redirect(1, null)));
        private final SourceDefinition curse = magic("curse", always(stat(Target.OPPONENT, Stat.ATTACK, -3)));

        @Test
        void aRedirectedEffectTurnsOnItsControllerAndKeepsItsProvenance() {
            ResolutionV3 result = resolve(side(NINJA, Stance.DEFENSE, curse), side(withAbility(KNIGHT, mirror), Stance.DEFENSE));

            assertThat(result.playerOne().finalStats().getAttack()).isEqualTo(5);
            assertThat(result.playerTwo().finalStats().getAttack()).isEqualTo(5);
            StepV3.EffectRedirected step = steps(result, StepV3.EffectRedirected.class).getFirst();
            assertThat(step.source().id()).isEqualTo("curse");
            assertThat(step.from()).isEqualTo(PLAYER_TWO);
            assertThat(step.to()).isEqualTo(PLAYER_ONE);
            assertThat(step.redirect().id()).isEqualTo("mirror");
            assertThat(result.effects()).extracting(EffectRecord::outcome)
                    .contains(EffectOutcome.REDIRECTED, EffectOutcome.APPLIED);
            EffectRecord turned = result.effects().stream().filter(r -> r.redirectedFrom() != null).findFirst().orElseThrow();
            assertThat(turned.source().id()).isEqualTo("curse");
            assertThat(turned.target()).isEqualTo(PLAYER_ONE);
        }

        @Test
        void protectionComesBeforeRedirection() {
            var both = ability("both", always(shield(), new EffectSpec.Redirect(1, null)));

            ResolutionV3 result = resolve(side(NINJA, Stance.DEFENSE, curse), side(withAbility(KNIGHT, both), Stance.DEFENSE));

            assertThat(result.playerOne().finalStats().getAttack()).isEqualTo(8);
            assertThat(steps(result, StepV3.EffectNegated.class)).hasSize(1);
            assertThat(steps(result, StepV3.EffectRedirected.class)).isEmpty();
        }

        @Test
        void theNewTargetsProtectionCanBlockARedirectedEffect() {
            var ward = ability("ward", always(shield()));

            ResolutionV3 result = resolve(side(withAbility(NINJA, ward), Stance.DEFENSE, curse),
                    side(withAbility(KNIGHT, mirror), Stance.DEFENSE));

            assertThat(result.playerOne().finalStats().getAttack()).isEqualTo(8);
            assertThat(steps(result, StepV3.EffectNegated.class)).singleElement()
                    .extracting(StepV3.EffectNegated::side).isEqualTo(PLAYER_ONE);
        }

        @Test
        void aRedirectedEffectIsNeverRedirectedAgain() {
            ResolutionV3 result = resolve(side(withAbility(NINJA, mirror), Stance.DEFENSE, curse),
                    side(withAbility(KNIGHT, mirror), Stance.DEFENSE));

            assertThat(steps(result, StepV3.EffectRedirected.class)).hasSize(1);
            assertThat(result.playerOne().finalStats().getAttack()).isEqualTo(5);
        }

        @Test
        void aRedirectedStealStealsForTheRedirectingSide() {
            var heist = magic("heist", always(new EffectSpec.Steal(Stat.SPEED, Amount.of(2))));

            ResolutionV3 result = resolve(side(NINJA, Stance.DEFENSE, heist), side(withAbility(KNIGHT, mirror), Stance.DEFENSE));

            assertThat(result.playerOne().finalStats().getSpeed()).isEqualTo(5);
            assertThat(result.playerTwo().finalStats().getSpeed()).isEqualTo(6);
        }

        /**
         * Which effects are redirected depends on the other fighter's protection, which in turn could
         * depend on effects redirected to it: interception therefore meets every original effect of the
         * phase first and the redirected effects afterwards (the redirected effect still applies in its
         * source's place). Here the redirected hex would apply before the curse, yet the shield's one
         * charge goes to the curse, the original effect.
         */
        @Test
        void protectionMeetsTheOriginalEffectsOfAPhaseBeforeRedirectedOnes() {
            var ward = ability("ward", always(shield()));
            var hex = magic("a-hex", always(stat(Target.OPPONENT, Stat.ATTACK, -1)));
            var zCurse = magic("z-curse", always(stat(Target.OPPONENT, Stat.DEFENSE, -2)));

            ResolutionV3 result = resolve(side(withAbility(NINJA, ward), Stance.DEFENSE, hex),
                    side(withAbility(KNIGHT, mirror), Stance.DEFENSE, zCurse));

            assertThat(steps(result, StepV3.EffectNegated.class)).singleElement()
                    .extracting(step -> step.source().id()).isEqualTo("z-curse");
            assertThat(result.playerOne().finalStats()).isEqualTo(new com.arcclash.backend.game.duel.CharacterStats(7, 3, 7));
            List<StepV3.StatModified> applied = steps(result, StepV3.StatModified.class);
            assertThat(applied).singleElement().extracting(step -> step.source().id()).isEqualTo("a-hex");
            DuelEngineV3InvariantTest.assertMirrored(engine, duel(side(withAbility(NINJA, ward), Stance.DEFENSE, hex),
                    side(withAbility(KNIGHT, mirror), Stance.DEFENSE, zCurse)), result, 0);
        }

        @Test
        void eventsAndOwnEffectsAreNeverIntercepted() {
            var frost = event("frost", always(stat(Target.ALL_FIGHTERS, Stat.SPEED, -1)));
            var drawback = ability("drawback", always(stat(Target.SELF, Stat.DEFENSE, -1), shield(),
                    new EffectSpec.Redirect(1, null)));

            ResolutionV3 result = resolve(frost, side(withAbility(NINJA, drawback), Stance.DEFENSE), side(KNIGHT, Stance.DEFENSE));

            assertThat(result.playerOne().finalStats()).isEqualTo(new com.arcclash.backend.game.duel.CharacterStats(8, 2, 6));
            assertThat(steps(result, StepV3.EffectNegated.class)).isEmpty();
            assertThat(steps(result, StepV3.EffectRedirected.class)).isEmpty();
        }
    }

    /** One test per row of the contradiction table (7.7) not already covered above. */
    @Nested
    class ContradictionTable {

        @Test
        void protectionChargesAreConsumedInApplicationOrderAcrossPhases() {
            var ward = ability("ward", always(new EffectSpec.Shield(2, null)));
            var hex = magic("hex", always(power(Target.OPPONENT, -2), stat(Target.OPPONENT, Stat.ATTACK, -1),
                    new EffectSpec.ForceStance(Target.OPPONENT, Stance.SPEED)));

            ResolutionV3 result = resolve(side(withAbility(NINJA, ward), Stance.DEFENSE), side(KNIGHT, Stance.DEFENSE, hex));

            assertThat(result.effects()).extracting(EffectRecord::kind, EffectRecord::outcome).containsExactlyInAnyOrder(
                    org.assertj.core.groups.Tuple.tuple("SHIELD", EffectOutcome.APPLIED),
                    org.assertj.core.groups.Tuple.tuple("STAT_CHANGE", EffectOutcome.NEGATED),
                    org.assertj.core.groups.Tuple.tuple("FORCE_STANCE", EffectOutcome.NEGATED),
                    org.assertj.core.groups.Tuple.tuple("POWER_CHANGE", EffectOutcome.APPLIED));
        }

        @Test
        void aTransformationCanNeverMakeAStatNegative() {
            CharacterCardHolder.check(engine);
        }
    }

    /** Builds a duel where every transformation reaches for more than the stats hold. */
    private static final class CharacterCardHolder {
        static void check(DuelEngineV3 engine) {
            var greedy = magic("greedy", always(new EffectSpec.Steal(Stat.SPEED, Amount.of(50)),
                    new EffectSpec.Convert(Target.OPPONENT, Stat.ATTACK, Stat.DEFENSE, Amount.of(50)),
                    new EffectSpec.Multiply(Target.OPPONENT, Stat.DEFENSE, EffectSpec.Factor.HALF),
                    new EffectSpec.Equalize(Stat.ATTACK, EffectSpec.EqualizeMode.BOTH_TO_LOWER)));
            ResolutionV3 result = engine.resolve(duel(side(NINJA, Stance.DEFENSE, greedy), side(KNIGHT, Stance.DEFENSE, greedy)));
            for (FighterResultV3 fighter : List.of(result.playerOne(), result.playerTwo())) {
                for (Stat stat : Stat.values()) {
                    assertThat(fighter.finalStats().get(stat)).isNotNegative();
                }
            }
        }
    }
}
