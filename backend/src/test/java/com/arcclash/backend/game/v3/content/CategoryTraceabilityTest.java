package com.arcclash.backend.game.v3.content;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.DuelSetupV3;
import com.arcclash.backend.game.v3.engine.EffectOutcome;
import com.arcclash.backend.game.v3.engine.ResolutionV3;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.engine.StepV3;
import com.arcclash.backend.game.v3.model.Amount;
import com.arcclash.backend.game.v3.model.Checkpoint;
import com.arcclash.backend.game.v3.model.Clause;
import com.arcclash.backend.game.v3.model.Comparison;
import com.arcclash.backend.game.v3.model.Condition;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.EffectSpec.AmplifyScope;
import com.arcclash.backend.game.v3.model.EffectSpec.SuppressReach;
import com.arcclash.backend.game.v3.model.EffectSpec.SuppressScope;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SourceKind;
import com.arcclash.backend.game.v3.model.StatBasis;
import com.arcclash.backend.game.v3.model.Subject;
import com.arcclash.backend.game.v3.model.Target;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

import static com.arcclash.backend.game.v3.V3.KNIGHT;
import static com.arcclash.backend.game.v3.V3.NINJA;
import static com.arcclash.backend.game.v3.V3.ability;
import static com.arcclash.backend.game.v3.V3.always;
import static com.arcclash.backend.game.v3.V3.at;
import static com.arcclash.backend.game.v3.V3.magic;
import static com.arcclash.backend.game.v3.V3.power;
import static com.arcclash.backend.game.v3.V3.rosterSynergy;
import static com.arcclash.backend.game.v3.V3.stat;
import static com.arcclash.backend.game.v3.V3.when;
import static com.arcclash.backend.game.v3.V3.withAbility;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Traceability of the approved categories to the model: the sixteen ability categories (specification
 * 5.3) and the twenty magic categories (8.4) are each written with the implemented conditions and
 * effects, pass the validator, get generated rules text and take effect in a duel built to meet their
 * condition. Category names are tags only; the sources here are illustrations, not game content.
 */
class CategoryTraceabilityTest {

    private static final Set<String> FACTIONS = Set.of("Ninja", "Knight", "Mage");
    private static final Set<String> EVENTS = Set.of("storm");

    /** A public event with a category and a tag; its own clause never triggers. */
    private static final SourceDefinition STORM = new SourceDefinition("storm", "Storm", SourceKind.EVENT, null,
            "weather", Set.of("wind"), false, List.of(new Clause(Checkpoint.REVEAL,
            new Condition.DuelNumber(Comparison.MORE_THAN, 99), List.of(power(Target.ALL_FIGHTERS, 1)))));

    private static final List<HistoryEntry> TWO_WINS = List.of(
            new HistoryEntry("Ninja", Stance.ATTACK, DuelResult.WON),
            new HistoryEntry("Knight", Stance.ATTACK, DuelResult.WON));

    private static Clause afterStances(Condition condition, EffectSpec... effects) {
        return at(Checkpoint.AFTER_STANCES, condition, effects);
    }

    private static Clause afterStats(Condition condition, EffectSpec... effects) {
        return at(Checkpoint.AFTER_STATS, condition, effects);
    }

    private static Condition all(Condition... conditions) {
        return new Condition.AllOf(List.of(conditions));
    }

    /** category, the ability, player one's stance, player one's history. */
    static Stream<Arguments> abilityCategories() {
        return Stream.of(
                Arguments.of("passive", ability("passive", always(stat(Target.SELF, Stat.ATTACK, 1))),
                        Stance.ATTACK, TWO_WINS),
                Arguments.of("stance-based", ability("stance-based",
                        when(new Condition.OwnSubmittedStance(Stance.ATTACK), stat(Target.SELF, Stat.ATTACK, 1)),
                        afterStances(new Condition.FinalStance(Subject.OWN, Stance.ATTACK), power(Target.SELF, 1))),
                        Stance.ATTACK, TWO_WINS),
                Arguments.of("counter-based", ability("counter-based", afterStances(
                        new Condition.Counters(Subject.OWN), new EffectSpec.CounterBonusChange(Target.SELF, Amount.of(2)))),
                        Stance.ATTACK, TWO_WINS),
                Arguments.of("anti-counter", ability("anti-counter", afterStances(
                        new Condition.Counters(Subject.OPPONENT), new EffectSpec.CancelCounterBonus(Target.OPPONENT))),
                        Stance.DEFENSE, TWO_WINS),
                Arguments.of("opponent-based", ability("opponent-based", when(all(
                        new Condition.FighterFaction(Subject.OPPONENT, "Knight"),
                        new Condition.OpponentSubmittedStance(Stance.SPEED),
                        new Condition.MagicCommitted(Subject.OPPONENT, "curse"),
                        new Condition.StatCompare(Subject.OPPONENT, Stat.DEFENSE, StatBasis.BASE, Comparison.AT_LEAST, 8,
                                false)), power(Target.SELF, 2))),
                        Stance.ATTACK, TWO_WINS),
                Arguments.of("stat-based", ability("stat-based",
                        when(new Condition.StatCompare(Subject.OWN, Stat.SPEED, StatBasis.BASE, Comparison.AT_LEAST, 7,
                                false), stat(Target.SELF, Stat.SPEED, 1)),
                        afterStats(new Condition.StatCompare(Subject.OWN, Stat.ATTACK, StatBasis.CURRENT,
                                Comparison.MORE_THAN, 0, true), power(Target.SELF, 1))),
                        Stance.ATTACK, TWO_WINS),
                Arguments.of("stat manipulation", ability("stat-manipulation", always(
                        new EffectSpec.Swap(Target.SELF, Stat.ATTACK, Stat.DEFENSE),
                        new EffectSpec.Steal(Stat.SPEED, Amount.of(1)))),
                        Stance.ATTACK, TWO_WINS),
                Arguments.of("stance manipulation", ability("stance-manipulation", always(
                        new EffectSpec.ForceStance(Target.OPPONENT, Stance.DEFENSE), new EffectSpec.StanceLock())),
                        Stance.ATTACK, TWO_WINS),
                Arguments.of("magic amplification", ability("magic-amplification",
                        always(new EffectSpec.Amplify(AmplifyScope.OWN_MAGIC, 1))),
                        Stance.ATTACK, TWO_WINS),
                Arguments.of("magic negation", ability("magic-negation",
                        always(new EffectSpec.Suppress(SuppressScope.OPPONENT_MAGIC, null))),
                        Stance.ATTACK, TWO_WINS),
                Arguments.of("roster-based", ability("roster-based", when(all(
                        new Condition.RosterFactionCount(null, Comparison.AT_LEAST, 3),
                        new Condition.RosterDistinctFactions(Comparison.EXACTLY, 3)),
                        stat(Target.SELF, Stat.SPEED, 1),
                        new EffectSpec.PowerChange(Target.SELF, new Amount(0, 1, Amount.Scale.OWN_DISTINCT_FACTIONS, null)))),
                        Stance.ATTACK, TWO_WINS),
                Arguments.of("battle-order", ability("battle-order", when(all(
                        new Condition.PreviousFighterFaction(Subject.OWN, "Knight"),
                        new Condition.PreviousOwnStance(Stance.ATTACK),
                        new Condition.OwnConsecutiveStances(Stance.ATTACK, Comparison.AT_LEAST, 2)),
                        power(Target.SELF, 2))),
                        Stance.ATTACK, TWO_WINS),
                Arguments.of("previous victory", ability("previous-victory", when(all(
                        new Condition.PreviousOwnResult(DuelResult.WON),
                        new Condition.OwnConsecutiveResults(DuelResult.WON, Comparison.AT_LEAST, 2)),
                        stat(Target.SELF, Stat.ATTACK, 1))),
                        Stance.ATTACK, TWO_WINS),
                Arguments.of("previous defeat", ability("previous-defeat", when(
                        new Condition.PreviousOwnResult(DuelResult.LOST), stat(Target.SELF, Stat.DEFENSE, 2))),
                        Stance.ATTACK, List.of(new HistoryEntry("Ninja", Stance.ATTACK, DuelResult.WON),
                                new HistoryEntry("Mage", Stance.SPEED, DuelResult.LOST))),
                Arguments.of("score-based", ability("score-based", when(all(
                        new Condition.ScoreState(Condition.ScoreState.Standing.AHEAD),
                        new Condition.Wins(Subject.OWN, Comparison.AT_LEAST, 2)),
                        new EffectSpec.PowerChange(Target.SELF, new Amount(1, 1, Amount.Scale.OWN_WINS, null)))),
                        Stance.ATTACK, TWO_WINS),
                Arguments.of("battlefield event-based", ability("event-based", when(new Condition.AnyOf(List.of(
                        new Condition.EventIs("storm"), new Condition.EventCategory("weather"),
                        new Condition.EventTag("wind"))), stat(Target.SELF, Stat.SPEED, 2))),
                        Stance.ATTACK, TWO_WINS));
    }

    static Stream<Arguments> magicCategories() {
        Map<Stat, Amount> both = Map.of(Stat.ATTACK, Amount.of(1), Stat.SPEED, Amount.of(1));
        return Stream.of(
                Arguments.of("stat enhancement", magic("stat-enhancement", always(stat(Target.SELF, Stat.ATTACK, 3)))),
                Arguments.of("stat reduction", magic("stat-reduction", always(stat(Target.OPPONENT, Stat.DEFENSE, -3)))),
                Arguments.of("multi-stat enhancement", magic("multi-stat",
                        always(new EffectSpec.MultiStatChange(Target.SELF, both)))),
                Arguments.of("direct power increase", magic("power-increase", always(power(Target.SELF, 3)))),
                Arguments.of("direct power reduction", magic("power-reduction", always(power(Target.OPPONENT, -3)))),
                Arguments.of("stat swapping", magic("stat-swapping",
                        always(new EffectSpec.Swap(Target.SELF, Stat.ATTACK, Stat.DEFENSE)))),
                Arguments.of("stat conversion", magic("stat-conversion",
                        always(new EffectSpec.Convert(Target.SELF, Stat.DEFENSE, Stat.ATTACK, Amount.of(2))))),
                Arguments.of("stat stealing", magic("stat-stealing", always(new EffectSpec.Steal(Stat.SPEED, Amount.of(2))))),
                Arguments.of("stat multiplication", magic("stat-multiplication",
                        always(new EffectSpec.Multiply(Target.SELF, Stat.ATTACK, EffectSpec.Factor.ONE_AND_A_HALF)))),
                Arguments.of("stat equalization", magic("stat-equalization",
                        always(new EffectSpec.Equalize(Stat.DEFENSE, EffectSpec.EqualizeMode.OWN_TO_OPPONENT)))),
                Arguments.of("magic protection", magic("magic-protection", always(EffectSpec.Shield.spellShield()))),
                Arguments.of("ability suppression", magic("ability-suppression",
                        always(new EffectSpec.Suppress(SuppressScope.OPPONENT_ABILITY, null)))),
                Arguments.of("ability amplification", magic("ability-amplification",
                        always(new EffectSpec.Amplify(AmplifyScope.OWN_ABILITY, 1)))),
                Arguments.of("stance manipulation", magic("stance-manipulation",
                        always(new EffectSpec.ForceStance(Target.OPPONENT, Stance.DEFENSE)))),
                Arguments.of("random stance manipulation", magic("random-stance",
                        always(new EffectSpec.RandomizeStance(Target.OPPONENT)))),
                Arguments.of("counter enhancement", magic("counter-enhancement",
                        always(new EffectSpec.CounterBonusChange(Target.SELF, Amount.of(2))))),
                Arguments.of("counter cancellation", magic("counter-cancellation",
                        always(new EffectSpec.CancelCounterBonus(Target.OPPONENT)))),
                Arguments.of("synergy amplification", magic("synergy-amplification",
                        always(new EffectSpec.Amplify(AmplifyScope.OWN_SYNERGIES, 1)))),
                Arguments.of("event suppression", magic("event-suppression",
                        always(new EffectSpec.Suppress(SuppressScope.EVENT, SuppressReach.OWN_FIGHTER)))),
                Arguments.of("conditional effects", magic("conditional", when(
                        new Condition.Not(new Condition.OwnSubmittedStance(Stance.DEFENSE)), power(Target.SELF, 2)))));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("abilityCategories")
    void everyAbilityCategoryIsRepresentable(String category, SourceDefinition ability, Stance stance,
                                             List<HistoryEntry> history) {
        assertThat(ability.componentCount()).as("Q-20").isLessThanOrEqualTo(2);
        SourceDefinition ownMagic = new SourceDefinition("own-magic", "own-magic", SourceKind.MAGIC, null, "boon",
                Set.of(), false, List.of(always(power(Target.SELF, 1))));
        assertRepresentable(category, ability, playerOne(ability, ownMagic, stance, history));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("magicCategories")
    void everyMagicCategoryIsRepresentable(String category, SourceDefinition card) {
        SourceDefinition ownAbility = ability("own-ability", always(power(Target.SELF, 1)));
        assertRepresentable(category, card, playerOne(ownAbility, card, Stance.ATTACK, TWO_WINS));
    }

    private static SideSetup playerOne(SourceDefinition ability, SourceDefinition card, Stance stance,
                                       List<HistoryEntry> history) {
        return new SideSetup(withAbility(NINJA, ability), stance, card,
                List.of(rosterSynergy("own-synergy", always(power(Target.SELF, 1)))),
                List.of("Ninja", "Ninja", "Knight", "Mage", "Ninja"), history, 2);
    }

    private static void assertRepresentable(String category, SourceDefinition source, SideSetup playerOne) {
        assertThat(ContentValidator.validateSource(source, FACTIONS, EVENTS)).as(category)
                .noneMatch(ValidationProblem::isError);
        assertThat(RulesText.of(source)).as(category).isNotBlank();

        SourceDefinition hex = new SourceDefinition("opp-hex", "opp-hex", SourceKind.MAGIC, null, "curse", Set.of(),
                false, List.of(always(stat(Target.OPPONENT, Stat.ATTACK, -1))));
        SideSetup playerTwo = new SideSetup(withAbility(KNIGHT, ability("guard", always(power(Target.SELF, 1)))),
                Stance.SPEED, hex, List.of(), List.of("Knight", "Knight", "Mage", "Mage", "Knight"),
                List.of(new HistoryEntry("Knight", Stance.SPEED, DuelResult.LOST),
                        new HistoryEntry("Mage", Stance.DEFENSE, DuelResult.LOST)), 0);
        ResolutionV3 result = new DuelEngineV3().resolve(
                new DuelSetupV3(4, STORM, playerOne, playerTwo, 3, PlayerSide.PLAYER_ONE), bound -> 0);

        boolean applied = result.effects().stream().anyMatch(record -> record.source().id().equals(source.id())
                && record.outcome() == EffectOutcome.APPLIED);
        boolean controlled = result.steps().stream().anyMatch(step -> switch (step) {
            case StepV3.SourceSuppressed s -> s.by().stream().anyMatch(by -> by.id().equals(source.id()));
            case StepV3.SourceAmplified s -> s.by().id().equals(source.id());
            case StepV3.EventEffectsRemoved s -> s.by().id().equals(source.id());
            default -> false;
        });
        assertThat(applied || controlled).as(category + " takes effect").isTrue();
        for (int ci = 0; ci < source.clauses().size(); ci++) {
            int index = ci;
            boolean control = source.clauses().get(ci).effects().stream().allMatch(effect ->
                    effect instanceof EffectSpec.Suppress || effect instanceof EffectSpec.Amplify);
            if (!control) {
                assertThat(result.steps()).as(category + " clause " + ci + " triggers").anyMatch(step ->
                        step instanceof StepV3.ClauseTriggered t && t.source().id().equals(source.id())
                                && t.clauseIndex() == index);
            }
        }
    }
}
