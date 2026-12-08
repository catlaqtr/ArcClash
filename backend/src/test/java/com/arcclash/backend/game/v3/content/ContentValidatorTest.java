package com.arcclash.backend.game.v3.content;

import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.RandomContent;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.DuelSetupV3;
import com.arcclash.backend.game.v3.model.Amount;
import com.arcclash.backend.game.v3.model.Checkpoint;
import com.arcclash.backend.game.v3.model.Clause;
import com.arcclash.backend.game.v3.model.Comparison;
import com.arcclash.backend.game.v3.model.Condition;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.EffectSpec.AmplifyScope;
import com.arcclash.backend.game.v3.model.EffectSpec.SuppressReach;
import com.arcclash.backend.game.v3.model.EffectSpec.SuppressScope;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SourceKind;
import com.arcclash.backend.game.v3.model.Subject;
import com.arcclash.backend.game.v3.model.Target;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.IntStream;

import static com.arcclash.backend.game.v3.V3.KNIGHT;
import static com.arcclash.backend.game.v3.V3.NINJA;
import static com.arcclash.backend.game.v3.V3.ability;
import static com.arcclash.backend.game.v3.V3.always;
import static com.arcclash.backend.game.v3.V3.at;
import static com.arcclash.backend.game.v3.V3.event;
import static com.arcclash.backend.game.v3.V3.magic;
import static com.arcclash.backend.game.v3.V3.power;
import static com.arcclash.backend.game.v3.V3.rosterSynergy;
import static com.arcclash.backend.game.v3.V3.shield;
import static com.arcclash.backend.game.v3.V3.side;
import static com.arcclash.backend.game.v3.V3.stat;
import static com.arcclash.backend.game.v3.V3.when;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Acceptance criterion 10 of the E2 plan: the validator rejects a catalogue of invalid definitions,
 * each with its own code, path and message, and agrees with the engine: content it accepts resolves,
 * and content the engine refuses is refused by it first.
 */
class ContentValidatorTest {

    private static final Set<String> FACTIONS = Set.of("Ninja", "Knight", "Mage");
    private static final Set<String> EVENTS = Set.of("calm", "storm");

    // ---------------------------------------------------------------- sources

    @Test
    void conditionsMustBeReadableAtTheirClausesCheckpoint() {
        var early = magic("early", at(Checkpoint.REVEAL, new Condition.FinalStance(Subject.OWN, Stance.ATTACK),
                power(Target.SELF, 1)));
        var current = magic("current", at(Checkpoint.REVEAL, new Condition.StatCompare(Subject.OWN, Stat.ATTACK,
                com.arcclash.backend.game.v3.model.StatBasis.CURRENT, Comparison.AT_LEAST, 5, false), power(Target.SELF, 1)));
        var counters = magic("counters", at(Checkpoint.AFTER_STATS, new Condition.Counters(Subject.OWN),
                power(Target.SELF, 1)));

        assertCodes(early, "CONDITION_CHECKPOINT");
        assertCodes(current, "CONDITION_CHECKPOINT");
        assertCodes(counters, "CONDITION_CHECKPOINT");
        assertCodes(magic("fine", at(Checkpoint.AFTER_STANCES, new Condition.Counters(Subject.OWN), power(Target.SELF, 1))));
    }

    @Test
    void effectsMustBelongToAPhaseAfterTheirCheckpoint() {
        assertCodes(magic("late-stat", at(Checkpoint.AFTER_STATS, Condition.ALWAYS, stat(Target.SELF, Stat.ATTACK, 1))),
                "EFFECT_CHECKPOINT");
        assertCodes(magic("late-stance", at(Checkpoint.AFTER_STANCES, Condition.ALWAYS,
                new EffectSpec.ForceStance(Target.OPPONENT, Stance.SPEED))), "EFFECT_CHECKPOINT");
        assertCodes(magic("late-shield", at(Checkpoint.AFTER_STATS, Condition.ALWAYS, shield())), "EFFECT_CHECKPOINT");
        assertCodes(magic("late-control", at(Checkpoint.AFTER_STATS, Condition.ALWAYS,
                new EffectSpec.Suppress(SuppressScope.OPPONENT_ABILITY, null))), "EFFECT_CHECKPOINT");
        assertCodes(magic("late-random", at(Checkpoint.AFTER_STANCES, Condition.ALWAYS, new EffectSpec.RandomOneOf(
                List.of(power(Target.SELF, 1), stat(Target.SELF, Stat.ATTACK, 1))))), "EFFECT_CHECKPOINT");
        assertCodes(magic("on-time", at(Checkpoint.AFTER_STATS, Condition.ALWAYS,
                new EffectSpec.ForceStance(Target.OPPONENT, Stance.SPEED), power(Target.SELF, 1))));
    }

    @Test
    void targetsDependOnTheSourceKind() {
        assertCodes(magic("wide", always(power(Target.ALL_FIGHTERS, 1))), "TARGET");
        assertCodes(event("narrow", always(power(Target.SELF, 1))), "TARGET");
        assertCodes(event("faction", always(power(Target.factionFighters("Ninja"), 1))));
        assertCodes(event("samurai", always(power(Target.factionFighters("Samurai"), 1))), "UNKNOWN_FACTION");
    }

    @Test
    void effectsThatNeedAControllerAreNotForEvents() {
        for (EffectSpec effect : List.of(new EffectSpec.Steal(Stat.ATTACK, Amount.of(1)),
                new EffectSpec.Equalize(Stat.SPEED, EffectSpec.EqualizeMode.BOTH_TO_LOWER), new EffectSpec.StanceLock(),
                new EffectSpec.Redirect(1, null))) {
            assertCodes(event("e", always(effect)), "NOT_FOR_EVENTS");
        }
    }

    @Test
    void onlyEventsReverseTheCounterCycleAndOnlyForTheWholeDuel() {
        assertCodes(magic("m", always(new EffectSpec.CounterCycleReverse())), "EVENT_ONLY");
        assertCodes(event("e", when(new Condition.OwnSubmittedStance(Stance.ATTACK), new EffectSpec.CounterCycleReverse())),
                "CYCLE_CONDITION");
        assertCodes(event("e", when(new Condition.AllOf(List.of(new Condition.EventTag("storm"),
                new Condition.DuelNumber(Comparison.AT_LEAST, 2))), new EffectSpec.CounterCycleReverse())));
    }

    @Test
    void suppressionScopesDependOnTheSourceKind() {
        assertCodes(magic("m", always(new EffectSpec.Suppress(SuppressScope.ALL_MAGIC, null))), "SUPPRESS_SCOPE");
        assertCodes(event("e", always(new EffectSpec.Suppress(SuppressScope.OPPONENT_MAGIC, null))), "SUPPRESS_SCOPE");
        assertCodes(event("e", always(new EffectSpec.Suppress(SuppressScope.EVENT, SuppressReach.DUEL))), "SUPPRESS_SCOPE");
        assertCodes(magic("m", always(new EffectSpec.Suppress(SuppressScope.EVENT, SuppressReach.OWN_FIGHTER))));
    }

    @Test
    void amplificationIsPositiveNeverByEventsAndNeverOfItself() {
        assertCodes(event("e", always(new EffectSpec.Amplify(AmplifyScope.OWN_MAGIC, 1))), "AMPLIFY_EVENT");
        assertCodes(magic("m", always(new EffectSpec.Amplify(AmplifyScope.OWN_ABILITY, 0))), "AMPLIFY_AMOUNT");
        assertCodes(magic("m", always(new EffectSpec.Amplify(AmplifyScope.OWN_MAGIC, 1))), "AMPLIFY_SELF");
        assertCodes(ability("a", always(new EffectSpec.Amplify(AmplifyScope.OWN_ABILITY, 1))), "AMPLIFY_SELF");
        assertCodes(rosterSynergy("s", always(new EffectSpec.Amplify(AmplifyScope.OWN_SYNERGIES, 1))));
    }

    @Test
    void randomOutcomesArePlainEffects() {
        var nested = new EffectSpec.RandomOneOf(List.of(power(Target.SELF, 1), stat(Target.SELF, Stat.SPEED, 1)));
        assertCodes(magic("m", always(new EffectSpec.RandomOneOf(List.of(nested, power(Target.SELF, 2))))), "RANDOM_OUTCOME");
        assertCodes(magic("m", always(new EffectSpec.RandomOneOf(List.of(power(Target.SELF, 2),
                new EffectSpec.Suppress(SuppressScope.OPPONENT_MAGIC, null))))), "RANDOM_OUTCOME");
        assertCodes(magic("m", always(new EffectSpec.RandomOneOf(List.of(power(Target.SELF, 2), power(Target.ALL_FIGHTERS, 1))))),
                "TARGET");
    }

    @Test
    void amountsStatsAndChargesMustMeanSomething() {
        assertCodes(magic("m", always(stat(Target.SELF, Stat.ATTACK, 0))), "AMOUNT_ZERO");
        assertCodes(magic("m", always(new EffectSpec.PowerChange(Target.SELF, new Amount(2, 0, Amount.Scale.OWN_WINS, null)))),
                "AMOUNT_SCALE");
        assertCodes(magic("m", always(new EffectSpec.Steal(Stat.ATTACK, Amount.of(-1)))), "AMOUNT_NOT_POSITIVE");
        assertCodes(magic("m", always(new EffectSpec.Convert(Target.SELF, Stat.ATTACK, Stat.SPEED, Amount.of(0)))),
                "AMOUNT_NOT_POSITIVE");
        assertCodes(magic("m", always(new EffectSpec.Swap(Target.SELF, Stat.ATTACK, Stat.ATTACK))), "SAME_STAT");
        assertCodes(magic("m", always(new EffectSpec.Convert(Target.SELF, Stat.SPEED, Stat.SPEED, null))), "SAME_STAT");
        assertCodes(magic("m", always(new EffectSpec.Shield(0, null))), "CHARGES");
        assertCodes(magic("m", always(new EffectSpec.Redirect(0, null))), "CHARGES");
        assertCodes(magic("m", always(new EffectSpec.MultiStatChange(Target.SELF, Map.of(Stat.ATTACK, Amount.of(1),
                Stat.SPEED, Amount.of(0))))), "AMOUNT_ZERO");
        assertCodes(magic("m", always(new EffectSpec.PowerChange(Target.SELF,
                new Amount(0, 1, Amount.Scale.OWN_ROSTER_FACTION_COUNT, "Samurai")))), "UNKNOWN_FACTION");
    }

    @Test
    void referencesAndCountsAreChecked() {
        assertCodes(magic("m", when(new Condition.EventIs("blizzard"), power(Target.SELF, 1))), "UNKNOWN_EVENT");
        assertCodes(magic("m", when(new Condition.Not(new Condition.FighterFaction(Subject.OPPONENT, "Samurai")),
                power(Target.SELF, 1))), "UNKNOWN_FACTION");
        assertCodes(magic("m", when(new Condition.AnyOf(List.of(new Condition.Wins(Subject.OWN, Comparison.AT_LEAST, -1),
                new Condition.PreviousFighterFaction(Subject.OWN, "Pirate"))), power(Target.SELF, 1))),
                "NEGATIVE_COUNT", "UNKNOWN_FACTION");
        assertCodes(new SourceDefinition("m", "M", SourceKind.MAGIC, "Samurai", null, Set.of(), false,
                List.of(always(power(Target.SELF, 1)))), "UNKNOWN_FACTION");
        assertCodes(new SourceDefinition("e", "E", SourceKind.EVENT, "Ninja", null, Set.of(), false,
                List.of(always(power(Target.ALL_FIGHTERS, 1)))), "FACTION_ONLY_MAGIC");
    }

    @Test
    void problemsNameTheirPath() {
        var source = magic("m", always(shield()), when(new Condition.EventIs("calm"),
                new EffectSpec.RandomOneOf(List.of(power(Target.SELF, 1), stat(Target.SELF, Stat.SPEED, 0)))));

        assertThat(ContentValidator.validateSource(source, FACTIONS, EVENTS))
                .singleElement()
                .satisfies(problem -> {
                    assertThat(problem.path()).isEqualTo("source.clauses[1].effects[0].outcomes[1].amount");
                    assertThat(problem.isError()).isTrue();
                    assertThat(problem.toString()).contains("AMOUNT_ZERO", "always 0");
                });
    }

    // ---------------------------------------------------------------- rulesets

    @Test
    void charactersFollowTheStatRulesAndTheComponentLimit() {
        ValidationReport report = ContentValidator.validate(ruleset(List.of(
                card("c-range", new CharacterStats(0, 10, 10), AbilityStrength.MODERATE),
                card("c-high", new CharacterStats(10, 10, 10), AbilityStrength.WEAK),
                card("c-low", new CharacterStats(4, 4, 4), AbilityStrength.EXCEPTIONAL),
                card("c-mismatch", new CharacterStats(8, 7, 7), AbilityStrength.MODERATE),
                new CharacterCard("c-none", "None", "Ninja", new CharacterStats(7, 6, 6), AbilityStrength.MODERATE, null),
                new CharacterCard("c-id", "Id", "Ninja", new CharacterStats(7, 6, 6), AbilityStrength.MODERATE,
                        ability("other", always(power(Target.SELF, 1)))),
                new CharacterCard("c-three", "Three", "Ninja", new CharacterStats(7, 6, 6), AbilityStrength.MODERATE,
                        ability("c-three", always(power(Target.SELF, 1), stat(Target.SELF, Stat.ATTACK, 1)),
                                always(stat(Target.SELF, Stat.SPEED, 1)))),
                new CharacterCard("c-kind", "Kind", "Ninja", new CharacterStats(7, 6, 6), AbilityStrength.MODERATE,
                        magic("c-kind", always(power(Target.SELF, 1))))), List.of(), events()));

        assertThat(problems(report)).containsExactly(
                "WARNING TOO_FEW_CARDS characters", "WARNING TOO_FEW_CARDS magic",
                "ERROR STAT_RANGE characters[0].stats", "ERROR STAT_TOTAL characters[1].stats",
                "ERROR STAT_TOTAL characters[2].stats", "WARNING STRENGTH_MISMATCH characters[3].stats",
                "ERROR MISSING_ABILITY characters[4].ability", "ERROR ABILITY_ID characters[5].ability.id",
                "ERROR ABILITY_COMPONENTS characters[6].ability", "ERROR SOURCE_KIND characters[7].ability");
        assertThat(report.isValid()).isFalse();
        assertThat(report.warnings()).hasSize(3);
    }

    @Test
    void idsAreWellFormedAndUnique() {
        ValidationReport report = ContentValidator.validate(ruleset(List.of(card("ninja-1"), card("ninja-1"), card("Bad Id")),
                List.of(magic("calm", always(power(Target.SELF, 1)))), events()));

        assertThat(errors(report)).containsExactly("ERROR DUPLICATE_ID characters[1].id", "ERROR ID_FORMAT characters[2].id",
                "ERROR DUPLICATE_ID events[0].id");
    }

    @Test
    void sectionsHoldTheirKindsAndTheRulesetNeedsEnoughEvents() {
        ValidationReport report = ContentValidator.validate(new ContentRuleset("r", -1, List.of(card("ninja-1")),
                List.of(event("wrong", always(power(Target.ALL_FIGHTERS, 1)))), List.of(event("calm", always(
                        power(Target.ALL_FIGHTERS, 1)))), List.of(magic("magic-as-synergy", always(power(Target.SELF, 1))))));

        assertThat(errors(report)).containsExactly("ERROR COUNTER_BONUS counterBonus", "ERROR TOO_FEW_EVENTS events",
                "ERROR SOURCE_KIND magic[0]", "ERROR SOURCE_KIND synergies[0]");
    }

    @Test
    void unsuppressibleSourcesAreCountedForTheWaveReport() {
        var guarded = new CharacterCard("ninja-1", "N", "Ninja", new CharacterStats(7, 6, 6), AbilityStrength.MODERATE,
                com.arcclash.backend.game.v3.V3.unsuppressible(ability("ninja-1", always(power(Target.SELF, 1)))));
        ValidationReport report = ContentValidator.validate(ruleset(List.of(guarded),
                List.of(com.arcclash.backend.game.v3.V3.unsuppressible(magic("ward", always(shield())))), events()));

        assertThat(report.unsuppressible()).containsExactly("ward", "ninja-1");
        assertThat(report.isValid()).isTrue();
    }

    // ---------------------------------------------------------------- decks

    @Test
    void aDeckHas21CharactersAnd8MagicCardsWithoutRepeatsFromItsRuleset() {
        ContentRuleset ruleset = deckRuleset();
        List<String> characters = new ArrayList<>(ruleset.characters().stream().map(CharacterCard::id).toList());
        List<String> universal = List.of("u1", "u2", "u3", "u4", "u5", "u6", "u7", "u8");

        assertThat(ContentValidator.validateDeck(ruleset, new ContentDeck(characters.subList(0, 21), universal)).problems())
                .isEmpty();

        List<String> repeated = new ArrayList<>(characters.subList(0, 20));
        repeated.add(characters.getFirst());
        ValidationReport report = ContentValidator.validateDeck(ruleset, new ContentDeck(repeated,
                List.of("u1", "u2", "u3", "u4", "u5", "u6", "u7", "nowhere", "u1")));
        assertThat(problems(report)).containsExactly("ERROR DECK_SIZE magicIds", "ERROR DUPLICATE_CARD characterIds[20]",
                "ERROR UNKNOWN_CARD magicIds[7]", "ERROR DUPLICATE_CARD magicIds[8]");

        List<String> unknown = new ArrayList<>(characters.subList(0, 20));
        unknown.add("retired-card");
        assertThat(errors(ContentValidator.validateDeck(ruleset, new ContentDeck(unknown, universal))))
                .containsExactly("ERROR UNKNOWN_CARD characterIds[20]");
        assertThat(errors(ContentValidator.validateDeck(ruleset, new ContentDeck(characters.subList(0, 20), universal))))
                .containsExactly("ERROR DECK_SIZE characterIds");
    }

    @Test
    void factionMagicAndUniversalMagicGiveWarningsThatNeverBlock() {
        ContentRuleset ruleset = deckRuleset();
        // 19 Ninja and 2 Knight characters; no Mage.
        List<String> characters = new ArrayList<>();
        characters.addAll(IntStream.rangeClosed(1, 19).mapToObj(i -> "ninja-" + i).toList());
        characters.addAll(List.of("knight-1", "knight-2"));
        ValidationReport report = ContentValidator.validateDeck(ruleset, new ContentDeck(characters,
                List.of("u1", "ninja-magic", "knight-magic", "mage-magic", "ninja-magic-2", "ninja-magic-3", "ninja-magic-4",
                        "ninja-magic-5")));

        assertThat(problems(report)).containsExactly("WARNING FACTION_MAGIC_RARE magicIds[2]",
                "WARNING FACTION_MAGIC_UNUSABLE magicIds[3]", "WARNING FEW_UNIVERSAL_MAGIC magicIds");
        assertThat(report.warnings().get(0).message()).contains("92.9 %");
        assertThat(report.isValid()).isTrue();
    }

    /**
     * Specification 8.3. Exactly 1 − C(21−k, 15) / C(21, 15); for k = 4 that is 1 − 136/54264 ≈
     * 99.749 %, printed as 99.7 % (the specification's table printed 99.8 % until its correction of
     * 2026-12-07).
     */
    @Test
    void theOfferChanceMatchesTheSpecificationTable() {
        assertThat(String.format(java.util.Locale.ROOT, "%.1f %.1f %.1f %.1f", 100 * ContentValidator.offeredChance(1, 21),
                100 * ContentValidator.offeredChance(2, 21), 100 * ContentValidator.offeredChance(3, 21),
                100 * ContentValidator.offeredChance(4, 21))).isEqualTo("71.4 92.9 98.5 99.7");
        assertThat(ContentValidator.offeredChance(7, 21)).isEqualTo(1.0);
    }

    // ---------------------------------------------------------------- agreement with the engine

    @Test
    void contentTheEngineRefusesIsRefusedByTheValidatorFirst() {
        DuelEngineV3 engine = new DuelEngineV3();
        List<SourceDefinition> refused = List.of(
                event("e1", always(new EffectSpec.Steal(Stat.ATTACK, Amount.of(1)))),
                event("e2", always(new EffectSpec.StanceLock())),
                event("e3", at(Checkpoint.AFTER_STATS, Condition.ALWAYS, stat(Target.ALL_FIGHTERS, Stat.ATTACK, 1))),
                event("e4", always(new EffectSpec.RandomOneOf(List.of(power(Target.ALL_FIGHTERS, 1),
                        new EffectSpec.Suppress(SuppressScope.ALL_MAGIC, null))))),
                event("e5", at(Checkpoint.AFTER_STATS, Condition.ALWAYS, new EffectSpec.Suppress(SuppressScope.ALL_MAGIC, null))));
        for (SourceDefinition source : refused) {
            DuelSetupV3 setup = new DuelSetupV3(4, source, side(NINJA, Stance.ATTACK), side(KNIGHT, Stance.DEFENSE), 1,
                    com.arcclash.backend.game.duel.PlayerSide.PLAYER_ONE);

            assertThatThrownBy(() -> engine.resolve(setup, new SeededRandomSource(1))).as(source.id())
                    .isInstanceOfAny(IllegalArgumentException.class, IllegalStateException.class);
            assertThat(ContentValidator.validateSource(source, FACTIONS, EVENTS)).as(source.id())
                    .anyMatch(ValidationProblem::isError);
        }
    }

    /**
     * The seeded generator of the invariant tests produces content the engine resolves in thousands
     * of duels; the validator accepts all of it except amounts that are always 0, scaled amounts
     * without a per-unit value and a magic card amplifying itself, which resolve but mean nothing.
     */
    @Test
    void generatedContentTheEngineResolvesPassesTheValidator() {
        RandomContent content = new RandomContent(42L);
        Set<String> meaningless = Set.of("AMOUNT_ZERO", "AMOUNT_SCALE", "AMPLIFY_SELF");
        for (int i = 0; i < 2_000; i++) {
            DuelSetupV3 setup = content.duel();
            List<SourceDefinition> sources = new ArrayList<>();
            sources.add(setup.event());
            for (var side : List.of(setup.playerOne(), setup.playerTwo())) {
                if (side.fighter().ability() != null) {
                    sources.add(side.fighter().ability());
                }
                if (side.magic() != null) {
                    sources.add(side.magic());
                }
                sources.addAll(side.synergies());
            }
            for (SourceDefinition source : sources) {
                assertThat(ContentValidator.validateSource(source, Set.copyOf(RandomContent.FACTIONS), Set.of()))
                        .as(source.toString()).filteredOn(ValidationProblem::isError)
                        .allMatch(problem -> meaningless.contains(problem.code()));
            }
        }
    }

    // ---------------------------------------------------------------- helpers

    private static void assertCodes(SourceDefinition source, String... codes) {
        assertThat(ContentValidator.validateSource(source, FACTIONS, EVENTS)).as(source.id())
                .extracting(ValidationProblem::code).containsExactly(codes);
    }

    private static List<String> problems(ValidationReport report) {
        return report.problems().stream().map(p -> p.severity() + " " + p.code() + " " + p.path()).toList();
    }

    private static List<String> errors(ValidationReport report) {
        return report.errors().stream().map(p -> p.severity() + " " + p.code() + " " + p.path()).toList();
    }

    private static CharacterCard card(String id) {
        return card(id, new CharacterStats(7, 6, 6), AbilityStrength.MODERATE);
    }

    private static CharacterCard card(String id, CharacterStats stats, AbilityStrength strength) {
        String faction = id.startsWith("knight") ? "Knight" : id.startsWith("mage") ? "Mage" : "Ninja";
        return new CharacterCard(id, id, faction, stats, strength, ability(id, always(power(Target.SELF, 1))));
    }

    private static List<SourceDefinition> events() {
        return List.of(event("calm", always(power(Target.ALL_FIGHTERS, 1))), event("storm",
                always(new EffectSpec.RandomizeStance(Target.ALL_FIGHTERS))), event("fog",
                always(stat(Target.ALL_FIGHTERS, Stat.SPEED, -1))));
    }

    private static ContentRuleset ruleset(List<CharacterCard> characters, List<SourceDefinition> magic,
                                          List<SourceDefinition> events) {
        return new ContentRuleset("r", 4, characters, magic, events, List.of());
    }

    /** 25 Ninja, 2 Knight and 1 Mage character; 8 universal and 7 faction magic cards. */
    private static ContentRuleset deckRuleset() {
        List<CharacterCard> characters = new ArrayList<>();
        IntStream.rangeClosed(1, 25).forEach(i -> characters.add(card("ninja-" + i)));
        characters.add(card("knight-1"));
        characters.add(card("knight-2"));
        characters.add(card("mage-1"));
        List<SourceDefinition> magic = new ArrayList<>();
        IntStream.rangeClosed(1, 8).forEach(i -> magic.add(magic("u" + i, always(power(Target.SELF, 1)))));
        magic.add(factionMagic("ninja-magic", "Ninja"));
        IntStream.rangeClosed(2, 5).forEach(i -> magic.add(factionMagic("ninja-magic-" + i, "Ninja")));
        magic.add(factionMagic("knight-magic", "Knight"));
        magic.add(factionMagic("mage-magic", "Mage"));
        Collections.shuffle(magic, new java.util.Random(3));
        ContentRuleset ruleset = ruleset(characters, magic, events());
        assertThat(ContentValidator.validate(ruleset).problems()).isEmpty();
        return ruleset;
    }

    private static SourceDefinition factionMagic(String id, String faction) {
        return new SourceDefinition(id, id, SourceKind.MAGIC, faction, null, Set.of(), false,
                List.of(always(power(Target.SELF, 2))));
    }
}
