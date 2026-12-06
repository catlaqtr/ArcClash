package com.arcclash.backend.match.snapshot;

import com.arcclash.backend.content.data.ContentDocuments;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.RandomContent;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.DuelSetupV3;
import com.arcclash.backend.game.v3.engine.EffectOutcome;
import com.arcclash.backend.game.v3.engine.ResolutionV3;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.engine.StepV3;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.match.error.MatchDataCorruptionException;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Stored format 3 (WP5, acceptance criterion 11): ruleset, deck and resolution documents round-trip
 * exactly, including every random outcome and the provenance of every effect; the committed fixtures
 * stay readable and re-encode identically; versions 1 and 2 belong to {@link GameSnapshotCodec} and
 * version 3 to this codec, and each refuses the other's.
 *
 * <p>The fixtures were written once by this codec ({@code -Darcclash.snapshot.capture=true} writes
 * fresh ones to {@code target/snapshot-capture} only) and must never be edited.
 */
class ContractV3CodecTest {

    private static final ObjectMapper JSON = JsonMapper.builder().build();
    private final ContractV3Codec codec = new ContractV3Codec();
    private final GameSnapshotCodec legacy = new GameSnapshotCodec();

    // ---------------------------------------------------------------- round trips

    @Test
    void everyResolutionRoundTripsExactlyWithItsRandomOutcomesAndProvenance() {
        DuelEngineV3 engine = new DuelEngineV3();
        RandomContent content = new RandomContent(77L);
        Set<Class<?>> stepTypes = new HashSet<>();
        int draws = 0;
        int redirected = 0;
        for (int i = 0; i < 5_000; i++) {
            DuelSetupV3 setup = content.duel();
            ResolutionV3 resolution = engine.resolve(setup, new SeededRandomSource(i));

            ContractV3Codec.StoredResolution stored = codec.readResolution(
                    codec.writeResolution(setup.event().id(), setup.duelNumber(), resolution));

            assertThat(stored.resolution()).as("duel %d", i).isEqualTo(resolution);
            assertThat(stored.eventId()).isEqualTo(setup.event().id());
            assertThat(stored.duelNumber()).isEqualTo(setup.duelNumber());
            resolution.steps().forEach(step -> stepTypes.add(step.getClass()));
            draws += resolution.randomOutcomes().size();
            redirected += (int) resolution.effects().stream().filter(r -> r.redirectedFrom() != null).count();
        }
        assertThat(stepTypes).containsExactlyInAnyOrder(StepV3.class.getPermittedSubclasses());
        assertThat(draws).isPositive();
        assertThat(redirected).isPositive();
    }

    @Test
    void theRulesetDocumentCarriesItsContentHashAndIsCheckedOnReading() throws IOException {
        ContentRuleset ruleset = synthetic();
        String json = codec.writeRuleset(ruleset);
        ObjectNode tree = (ObjectNode) JSON.readTree(json);

        assertThat(codec.readRuleset(json)).isEqualTo(ruleset);
        assertThat(tree.get("formatVersion").intValue()).isEqualTo(3);
        assertThat(tree.get("contract").stringValue()).isEqualTo("V3");
        assertThat(tree.get("contentHash").stringValue()).isEqualTo(ContentDocuments.hash(ruleset));

        ((ObjectNode) tree.get("content")).put("counterBonus", 5);
        assertThatThrownBy(() -> codec.readRuleset(JSON.writeValueAsString(tree)))
                .isInstanceOf(MatchDataCorruptionException.class).hasMessageContaining("content hash");
        ((ObjectNode) tree.get("content")).put("counterBonus", 4);
        tree.put("rulesetVersion", "other");
        assertThatThrownBy(() -> codec.readRuleset(JSON.writeValueAsString(tree)))
                .isInstanceOf(MatchDataCorruptionException.class);
        tree.put("rulesetVersion", ruleset.version());
        tree.put("contract", "V2");
        assertThatThrownBy(() -> codec.readRuleset(JSON.writeValueAsString(tree)))
                .isInstanceOf(MatchDataCorruptionException.class).hasMessageContaining("contract-v3");
    }

    @Test
    void aDeckIsItsCardIdsWithTheRulesetTheyReferTo() throws IOException {
        ContentRuleset ruleset = synthetic();
        ContentDeck deck = deck(ruleset);

        ContractV3Codec.StoredDeck stored = codec.readDeck(codec.writeDeck(deck, ruleset));

        assertThat(stored.deck()).isEqualTo(deck);
        assertThat(stored.rulesetVersion()).isEqualTo("test-v3-synthetic");
        assertThat(stored.rulesetHash()).isEqualTo(ContentDocuments.hash(ruleset));
    }

    // ---------------------------------------------------------------- versions

    @Test
    void eachCodecReadsOnlyItsOwnFormatVersions() throws IOException {
        for (String v3 : List.of("ruleset-v3.json", "deck-v3.json", "resolution-v3.json")) {
            assertThat(ContractV3Codec.formatVersionOf(fixture(v3))).isEqualTo(3);
        }
        assertThatThrownBy(() -> legacy.readRuleset(fixture("ruleset-v3.json"))).isInstanceOf(MatchDataCorruptionException.class);
        assertThatThrownBy(() -> legacy.readDeck(fixture("deck-v3.json"))).isInstanceOf(MatchDataCorruptionException.class);
        assertThatThrownBy(() -> legacy.readResolution(fixture("resolution-v3.json")))
                .isInstanceOf(MatchDataCorruptionException.class);

        for (String old : List.of("ruleset-v1.json", "ruleset-v2.json")) {
            assertThatThrownBy(() -> codec.readRuleset(fixture(old))).isInstanceOf(MatchDataCorruptionException.class)
                    .hasMessageContaining("reads only format 3");
        }
        for (String old : List.of("deck-v1.json", "deck-v2.json", "deck-v2-abilities.json")) {
            assertThatThrownBy(() -> codec.readDeck(fixture(old))).isInstanceOf(MatchDataCorruptionException.class);
        }
        for (String old : List.of("resolution-v1.json", "resolution-v2.json")) {
            assertThat(ContractV3Codec.formatVersionOf(fixture(old))).isLessThan(3);
            assertThatThrownBy(() -> codec.readResolution(fixture(old))).isInstanceOf(MatchDataCorruptionException.class);
        }
        String future = fixture("deck-v3.json").replaceFirst("\"formatVersion\"\\s*:\\s*3","\"formatVersion\": 4");
        assertThat(ContractV3Codec.formatVersionOf(future)).isEqualTo(4);
        assertThatThrownBy(() -> codec.readDeck(future)).isInstanceOf(MatchDataCorruptionException.class);
    }

    @Test
    void corruptResolutionDocumentsAreRefused() throws IOException {
        ObjectNode tree = (ObjectNode) JSON.readTree(fixture("resolution-v3.json"));
        ObjectNode step = (ObjectNode) tree.get("steps").get(0);
        step.put("type", "TELEPORTED");
        assertThatThrownBy(() -> codec.readResolution(JSON.writeValueAsString(tree)))
                .isInstanceOf(MatchDataCorruptionException.class).hasMessageContaining("TELEPORTED");

        ObjectNode other = (ObjectNode) JSON.readTree(fixture("resolution-v3.json"));
        other.remove("winner");
        assertThatThrownBy(() -> codec.readResolution(JSON.writeValueAsString(other)))
                .isInstanceOf(MatchDataCorruptionException.class).hasMessageContaining("winner");
        assertThatThrownBy(() -> codec.readResolution("not json")).isInstanceOf(MatchDataCorruptionException.class);
    }

    // ---------------------------------------------------------------- committed fixtures

    /**
     * The committed format-3 fixtures decode and re-encode to the same document, so the stored format
     * cannot drift. Expected values are literals of the fixtures.
     */
    @Test
    void committedFormatVersionThreeFixturesStayReadable() throws IOException {
        ContentRuleset ruleset = codec.readRuleset(fixture("ruleset-v3.json"));
        assertThat(ruleset.version()).isEqualTo("test-v3-synthetic");
        assertThat(ruleset.characters()).hasSize(21);
        assertThat(JSON.readTree(codec.writeRuleset(ruleset))).isEqualTo(JSON.readTree(fixture("ruleset-v3.json")));

        ContractV3Codec.StoredDeck deck = codec.readDeck(fixture("deck-v3.json"));
        assertThat(deck.deck().characterIds()).hasSize(21).startsWith("test-ninja-01");
        assertThat(deck.deck().magicIds()).hasSize(8);
        assertThat(deck.rulesetHash()).isEqualTo(JSON.readTree(fixture("ruleset-v3.json")).get("contentHash").stringValue());
        assertThat(JSON.readTree(codec.writeDeck(deck.deck(), ruleset))).isEqualTo(JSON.readTree(fixture("deck-v3.json")));

        ContractV3Codec.StoredResolution stored = codec.readResolution(fixture("resolution-v3.json"));
        ResolutionV3 resolution = stored.resolution();
        assertThat(resolution.randomOutcomes()).isNotEmpty();
        assertThat(resolution.effects()).anyMatch(record -> record.outcome() == EffectOutcome.REDIRECTED);
        assertThat(resolution.effects()).anyMatch(record -> record.redirectedFrom() != null);
        assertThat(resolution.steps().getLast()).isInstanceOf(StepV3.WinnerDeclared.class);
        assertThat(JSON.readTree(codec.writeResolution(stored.eventId(), stored.duelNumber(), resolution)))
                .isEqualTo(JSON.readTree(fixture("resolution-v3.json")));
    }

    /** Writes fresh fixtures to {@code target/snapshot-capture} when asked; never to the committed ones. */
    @Test
    void captureFixturesWhenAsked() throws IOException {
        if (!Boolean.getBoolean("arcclash.snapshot.capture")) {
            return;
        }
        ContentRuleset ruleset = synthetic();
        Path directory = Path.of("target", "snapshot-capture");
        Files.createDirectories(directory);
        Files.writeString(directory.resolve("ruleset-v3.json"), pretty(codec.writeRuleset(ruleset)));
        Files.writeString(directory.resolve("deck-v3.json"), pretty(codec.writeDeck(deck(ruleset), ruleset)));
        DuelEngineV3 engine = new DuelEngineV3();
        for (int seed = 0; seed < 100_000; seed++) {
            DuelSetupV3 setup = richDuel(ruleset, seed);
            ResolutionV3 resolution = engine.resolve(setup, new SeededRandomSource(seed));
            boolean rich = !resolution.randomOutcomes().isEmpty()
                    && resolution.effects().stream().anyMatch(r -> r.redirectedFrom() != null)
                    && resolution.steps().stream().anyMatch(StepV3.SourceSuppressed.class::isInstance)
                    && resolution.steps().stream().anyMatch(StepV3.EffectNegated.class::isInstance);
            if (rich) {
                Files.writeString(directory.resolve("resolution-v3.json"),
                        pretty(codec.writeResolution(setup.event().id(), setup.duelNumber(), resolution)));
                return;
            }
        }
        throw new AssertionError("no rich duel found");
    }

    // ---------------------------------------------------------------- helpers

    private static DuelSetupV3 richDuel(ContentRuleset ruleset, int seed) {
        Random random = new Random(seed);
        return new DuelSetupV3(4, pick(random, ruleset.events()), side(random, ruleset), side(random, ruleset),
                2 + random.nextInt(3), PlayerSide.PLAYER_ONE);
    }

    private static SideSetup side(Random random, ContentRuleset ruleset) {
        CharacterCard fighter = pick(random, ruleset.characters());
        List<SourceDefinition> usable = ruleset.magic().stream()
                .filter(card -> card.faction() == null || card.faction().equals(fighter.faction())).toList();
        List<String> roster = new ArrayList<>(List.of(fighter.faction(), fighter.faction(), fighter.faction(), "Mage", "Knight"));
        List<HistoryEntry> history = List.of(new HistoryEntry("Knight", Stance.DEFENSE, DuelResult.WON));
        return new SideSetup(fighter, pick(random, List.of(Stance.values())), pick(random, usable), ruleset.synergies(),
                roster, history, 1);
    }

    private static <T> T pick(Random random, List<T> values) {
        return values.get(random.nextInt(values.size()));
    }

    private static ContentDeck deck(ContentRuleset ruleset) {
        return new ContentDeck(ruleset.characters().stream().map(CharacterCard::id).toList(),
                ruleset.magic().stream().map(SourceDefinition::id).limit(8).toList());
    }

    private static String pretty(String json) {
        return JSON.writerWithDefaultPrettyPrinter().writeValueAsString(JSON.readTree(json)) + "\n";
    }

    private static ContentRuleset synthetic() throws IOException {
        try (InputStream in = ContractV3CodecTest.class.getResourceAsStream("/content/synthetic-v3.json")) {
            return ContentDocuments.read(new String(in.readAllBytes(), StandardCharsets.UTF_8));
        }
    }

    private static String fixture(String name) throws IOException {
        try (InputStream in = ContractV3CodecTest.class.getResourceAsStream("/snapshots/" + name)) {
            if (in == null) {
                throw new IOException("missing fixture " + name);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
