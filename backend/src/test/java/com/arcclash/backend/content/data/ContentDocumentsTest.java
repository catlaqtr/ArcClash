package com.arcclash.backend.content.data;

import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.content.ContentValidator;
import com.arcclash.backend.game.v3.content.ValidationReport;
import com.arcclash.backend.game.v3.model.Amount;
import com.arcclash.backend.game.v3.model.Checkpoint;
import com.arcclash.backend.game.v3.model.Clause;
import com.arcclash.backend.game.v3.model.Condition;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * The content format (WP4, acceptance criterion 10): the synthetic test ruleset reads, validates
 * cleanly and uses every effect, condition, scale, scope and checkpoint; reading is strict; the
 * canonical form and the content hash are stable.
 */
class ContentDocumentsTest {

    /**
     * The content hash of the synthetic ruleset. Pinned like a published ruleset's hash (TD-2): it
     * changes only when the document or the canonical form changes, and either is a deliberate act.
     */
    static final String SYNTHETIC_HASH = "c6fcb4de5495932b92bed174f19e55a5e5c90f31c4dd9417cd16f5bb1b7a130f";

    static String synthetic() {
        try (InputStream in = ContentDocumentsTest.class.getResourceAsStream("/content/synthetic-v3.json")) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    static ContentRuleset syntheticRuleset() {
        return ContentDocuments.read(synthetic());
    }

    // ---------------------------------------------------------------- the synthetic ruleset

    /**
     * The E2 synthetic ruleset predates synergy structure (E3): its three synergies are free-form
     * sources, which development validation reports as never selected by the synergy rules.
     */
    @Test
    void theSyntheticRulesetIsValidWithOnlyTheUnstructuredSynergyWarnings() {
        ContentRuleset ruleset = syntheticRuleset();
        ValidationReport report = ContentValidator.validate(ruleset);

        assertThat(report.problems()).extracting(p -> p.severity() + " " + p.code() + " " + p.path()).containsExactly(
                "WARNING SYNERGY_UNSTRUCTURED synergies[0]", "WARNING SYNERGY_UNSTRUCTURED synergies[1]",
                "WARNING SYNERGY_UNSTRUCTURED synergies[2]");
        assertThat(report.isValid()).isTrue();
        assertThat(report.unsuppressible()).containsExactly("test-nullify");
        assertThat(ruleset.version()).isEqualTo("test-v3-synthetic");
        assertThat(ruleset.characters()).hasSize(21);
        assertThat(ruleset.contract().name()).isEqualTo("V3");
    }

    @Test
    void theSyntheticRulesetUsesEveryEffectConditionScaleScopeAndCheckpoint() {
        List<SourceDefinition> sources = sources(syntheticRuleset());
        Set<Class<?>> effects = new java.util.HashSet<>();
        Set<Class<?>> conditions = new java.util.HashSet<>();
        Set<String> conditionKinds = new TreeSet<>();
        Set<Amount.Scale> scales = new java.util.HashSet<>();
        Set<String> scopes = new TreeSet<>();
        Set<Checkpoint> checkpoints = new java.util.HashSet<>();
        for (SourceDefinition source : sources) {
            for (Clause clause : source.clauses()) {
                checkpoints.add(clause.checkpoint());
                walk(clause.condition(), conditions, conditionKinds);
                for (EffectSpec effect : clause.effects()) {
                    walk(effect, effects, scales, scopes);
                }
            }
        }

        assertThat(effects).containsExactlyInAnyOrder(EffectSpec.class.getPermittedSubclasses());
        assertThat(conditions).containsExactlyInAnyOrder(Condition.class.getPermittedSubclasses());
        assertThat(conditionKinds).hasSize(30);
        assertThat(scales).containsExactlyInAnyOrder(Arrays.stream(Amount.Scale.values())
                .filter(scale -> scale != Amount.Scale.NONE).toArray(Amount.Scale[]::new));
        assertThat(scopes).containsExactlyInAnyOrderElementsOf(
                Arrays.stream(EffectSpec.SuppressScope.values()).map(Enum::name).collect(Collectors.toSet())
                        .stream().map(name -> "SUPPRESS " + name).collect(Collectors.toCollection(TreeSet::new)))
                .isNotEmpty();
        assertThat(checkpoints).containsExactlyInAnyOrder(Checkpoint.values());
    }

    @Test
    void theSyntheticRulesetHasAPinnedContentHash() {
        assertThat(ContentDocuments.hash(syntheticRuleset())).isEqualTo(SYNTHETIC_HASH);
    }

    // ---------------------------------------------------------------- canonical form and hash

    @Test
    void theCanonicalFormIsAFixedPoint() {
        String canonical = ContentDocuments.write(syntheticRuleset());

        assertThat(ContentDocuments.write(ContentDocuments.read(canonical))).isEqualTo(canonical);
        assertThat(ContentDocuments.write(ContentDocuments.read(ContentDocuments.writePretty(syntheticRuleset()))))
                .isEqualTo(canonical);
        assertThat(ContentDocuments.read(canonical)).isEqualTo(syntheticRuleset());
        assertThat(ContentDocuments.hash(syntheticRuleset())).isEqualTo(ContentDocuments.sha256(canonical))
                .hasSize(64).matches("[0-9a-f]{64}");
    }

    @Test
    void documentsThatMeanTheSameHaveTheSameHash() {
        String terse = document("""
                {"id": "test-flame", "name": "Flame", "tags": ["b", "a"],
                 "clauses": [{"effects": [{"kind": "SHIELD"}]}]}""");
        String explicit = document("""
                {"clauses": [{"checkpoint": "REVEAL", "condition": {"kind": "ALWAYS"},
                   "effects": [{"kind": "SHIELD", "charges": 1, "kinds": ["COUNTER", "STANCE", "STAT", "POWER", "TRANSFORMATION"]}]}],
                 "unsuppressible": false, "tags": ["a", "b"], "name": "Flame", "id": "test-flame"}""");

        assertThat(ContentDocuments.hash(ContentDocuments.read(terse)))
                .isEqualTo(ContentDocuments.hash(ContentDocuments.read(explicit)));
    }

    @Test
    void anyChangeOfMeaningChangesTheHash() {
        String base = document("""
                {"id": "test-flame", "name": "Flame", "clauses": [{"effects": [
                  {"kind": "STAT_CHANGE", "target": "SELF", "stat": "ATTACK", "amount": 3}]}]}""");
        String hash = ContentDocuments.hash(ContentDocuments.read(base));

        for (String changed : List.of(base.replace("\"amount\": 3", "\"amount\": 2"),
                base.replace("ATTACK", "SPEED"), base.replace("\"counterBonus\": 4", "\"counterBonus\": 5"),
                base.replace("\"name\": \"Flame\"", "\"name\": \"Flames\""),
                base.replace("\"name\": \"Flame\",", "\"name\": \"Flame\", \"unsuppressible\": true,"))) {
            assertThat(ContentDocuments.hash(ContentDocuments.read(changed))).isNotEqualTo(hash);
        }
    }

    // ---------------------------------------------------------------- strict reading

    @ParameterizedTest(name = "{0}")
    @CsvSource(delimiter = '|', textBlock = """
            unknown field              | {"id": "m", "name": "M", "power": 3, "clauses": []}                                         | $.magic[0].power
            missing name               | {"id": "m", "clauses": [{"effects": [{"kind": "SHIELD"}]}]}                                 | $.magic[0].name
            wrong type                 | {"id": "m", "name": 7, "clauses": [{"effects": [{"kind": "SHIELD"}]}]}                      | $.magic[0].name
            fraction                   | {"id": "m", "name": "M", "clauses": [{"effects": [{"kind": "POWER_CHANGE", "target": "SELF", "amount": 1.5}]}]} | $.magic[0].clauses[0].effects[0].amount
            unknown effect             | {"id": "m", "name": "M", "clauses": [{"effects": [{"kind": "HEAL"}]}]}                      | $.magic[0].clauses[0].effects[0].kind
            unknown enum               | {"id": "m", "name": "M", "clauses": [{"effects": [{"kind": "FORCE_STANCE", "target": "SELF", "stance": "DODGE"}]}]} | $.magic[0].clauses[0].effects[0].stance
            bad target                 | {"id": "m", "name": "M", "clauses": [{"effects": [{"kind": "RANDOMIZE_STANCE", "target": "BOTH"}]}]} | $.magic[0].clauses[0].effects[0].target
            model refusal              | {"id": "m", "name": "M", "clauses": [{"effects": [{"kind": "SUPPRESS", "scope": "EVENT"}]}]} | $.magic[0].clauses[0].effects[0]
            empty clauses              | {"id": "m", "name": "M", "clauses": []}                                                     | $.magic[0]
            empty protection kinds     | {"id": "m", "name": "M", "clauses": [{"effects": [{"kind": "SHIELD", "kinds": []}]}]}       | $.magic[0].clauses[0].effects[0].kinds
            repeated tag               | {"id": "m", "name": "M", "tags": ["x", "x"], "clauses": [{"effects": [{"kind": "SHIELD"}]}]} | $.magic[0].tags[1]
            value and other fighter    | {"id": "m", "name": "M", "clauses": [{"condition": {"kind": "STAT_COMPARE", "subject": "OWN", "stat": "ATTACK", "basis": "BASE", "comparison": "AT_LEAST", "value": 3, "otherFighter": true}, "effects": [{"kind": "SHIELD"}]}]} | $.magic[0].clauses[0].condition
            unknown condition          | {"id": "m", "name": "M", "clauses": [{"condition": {"kind": "FULL_MOON"}, "effects": [{"kind": "SHIELD"}]}]} | $.magic[0].clauses[0].condition.kind
            """)
    void readingIsStrictAndNamesThePath(String what, String magic, String path) {
        assertThatThrownBy(() -> ContentDocuments.read(document(magic)))
                .isInstanceOf(ContentFormatException.class)
                .satisfies(e -> assertThat(((ContentFormatException) e).path()).as(what).isEqualTo(path));
    }

    @ParameterizedTest
    @CsvSource({"OPPONENT_ROSTER_FACTION_COUNT", "OPPONENT_DRAFT_CONTAINS", "OPPONENT_SELECTED_MAGIC",
            "OPPONENT_DECK_HAS", "OPPONENT_UNUSED_FIGHTERS", "OPPONENT_REMAINING_MAGIC"})
    void conditionsOnTheOpponentsPrivateInformationAreForbidden(String kind) {
        assertThatThrownBy(() -> ContentDocuments.read(document("{\"id\": \"m\", \"name\": \"M\", \"clauses\": [{\"condition\": "
                + "{\"kind\": \"" + kind + "\"}, \"effects\": [{\"kind\": \"SHIELD\"}]}]}")))
                .isInstanceOf(ContentFormatException.class)
                .hasMessageContaining("opponent's private information");
    }

    @ParameterizedTest
    @CsvSource({"RANDOM_OUTCOME_IS", "PREVIOUS_RANDOM_STANCE", "RANDOM_CHOICE"})
    void conditionsOnRandomOutcomesAreForbidden(String kind) {
        assertThatThrownBy(() -> ContentDocuments.read(document("{\"id\": \"m\", \"name\": \"M\", \"clauses\": [{\"condition\": "
                + "{\"kind\": \"" + kind + "\"}, \"effects\": [{\"kind\": \"SHIELD\"}]}]}")))
                .isInstanceOf(ContentFormatException.class)
                .hasMessageContaining("random outcome");
    }

    @Test
    void duplicateKeysMalformedJsonAndUnknownFormatsAreRefused() {
        assertThatThrownBy(() -> ContentDocuments.read(document(
                "{\"id\": \"m\", \"id\": \"n\", \"name\": \"M\", \"clauses\": [{\"effects\": [{\"kind\": \"SHIELD\"}]}]}")))
                .isInstanceOf(ContentFormatException.class).hasMessageContaining("not a valid JSON document");
        assertThatThrownBy(() -> ContentDocuments.read("{\"contentFormat\": 1,"))
                .isInstanceOf(ContentFormatException.class);
        assertThatThrownBy(() -> ContentDocuments.read(document("{\"id\": \"m\", \"name\": \"M\", \"clauses\": "
                + "[{\"effects\": [{\"kind\": \"SHIELD\"}]}]}").replace("\"contentFormat\": 1", "\"contentFormat\": 2")))
                .isInstanceOf(ContentFormatException.class).hasMessageContaining("unsupported content format 2");
        assertThatThrownBy(() -> ContentDocuments.read("[]")).isInstanceOf(ContentFormatException.class)
                .hasMessageContaining("expected an object");
    }

    @Test
    void anAbilityHasNoIdOrKindOfItsOwnAndTakesTheCharactersId() {
        String json = """
                {"contentFormat": 1, "version": "v", "counterBonus": 4, "magic": [], "events": [], "synergies": [],
                 "characters": [{"id": "test-ninja", "name": "N", "faction": "Ninja", "strength": "MODERATE",
                   "stats": {"attack": 7, "defense": 6, "speed": 6},
                   "ability": {"name": "Swift", "clauses": [{"effects": [
                     {"kind": "STAT_CHANGE", "target": "SELF", "stat": "SPEED", "amount": 1}]}]}}]}""";
        CharacterCard card = ContentDocuments.read(json).characters().getFirst();

        assertThat(card.ability().id()).isEqualTo("test-ninja");
        assertThatThrownBy(() -> ContentDocuments.read(json.replace("{\"name\": \"Swift\"", "{\"id\": \"x\", \"name\": \"Swift\"")))
                .isInstanceOf(ContentFormatException.class).hasMessageContaining("unknown field 'id'");
    }

    // ---------------------------------------------------------------- helpers

    /** A minimal ruleset document around one magic card. */
    private static String document(String magic) {
        return "{\"contentFormat\": 1, \"version\": \"v\", \"counterBonus\": 4, \"characters\": [], \"magic\": ["
                + magic + "], \"events\": [], \"synergies\": []}";
    }

    static List<SourceDefinition> sources(ContentRuleset ruleset) {
        List<SourceDefinition> sources = new ArrayList<>();
        ruleset.characters().forEach(card -> sources.add(card.ability()));
        sources.addAll(ruleset.magic());
        sources.addAll(ruleset.events());
        sources.addAll(ruleset.synergies());
        return sources;
    }

    private static void walk(Condition condition, Set<Class<?>> types, Set<String> kinds) {
        types.add(condition.getClass());
        kinds.add(condition.kind());
        switch (condition) {
            case Condition.AllOf all -> all.conditions().forEach(child -> walk(child, types, kinds));
            case Condition.AnyOf any -> any.conditions().forEach(child -> walk(child, types, kinds));
            case Condition.Not not -> walk(not.condition(), types, kinds);
            default -> {
            }
        }
    }

    private static void walk(EffectSpec effect, Set<Class<?>> types, Set<Amount.Scale> scales, Set<String> scopes) {
        types.add(effect.getClass());
        switch (effect) {
            case EffectSpec.StatChange e -> scales.add(e.amount().scale());
            case EffectSpec.MultiStatChange e -> e.amounts().values().forEach(amount -> scales.add(amount.scale()));
            case EffectSpec.PowerChange e -> scales.add(e.amount().scale());
            case EffectSpec.Suppress e -> scopes.add("SUPPRESS " + e.scope());
            case EffectSpec.RandomOneOf e -> e.outcomes().forEach(outcome -> walk(outcome, types, scales, scopes));
            default -> {
            }
        }
        scales.remove(Amount.Scale.NONE);
    }
}
