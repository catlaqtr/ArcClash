package com.arcclash.backend.deck;

import com.arcclash.backend.deck.DeckViews.AnalysisView;
import com.arcclash.backend.deck.DeckViews.CollectionView;
import com.arcclash.backend.game.v3.deck.DeckAnalysis;
import com.arcclash.backend.ruleset.development.DevelopmentContent;
import org.junit.jupiter.api.Test;
import org.springframework.mock.env.MockEnvironment;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The E6 deck builder on the cumulative Wave 3 pack: the 180-card collection with all twelve factions,
 * validation and analysis of every documented Wave 3 deck (each partnership concept reaches its
 * partnership, pairs and chains; faction magic has eligible fighters), and Wave 1 and Wave 2 decks
 * staying valid when copied into Wave 3 (every earlier id exists there unchanged).
 */
class Wave3DeckBuilderTest {

    static final String WAVE_3 = "dev-e5-wave3";
    static final Path NOTES = Path.of("..", "docs", "expansion", "content", "wave-3", "design-notes.json");
    static final Map<String, Path> EARLIER = Map.of(
            "dev-e5-wave1", Path.of("..", "docs", "expansion", "content", "wave-1", "design-notes.json"),
            "dev-e5-wave2", Path.of("..", "docs", "expansion", "content", "wave-2", "design-notes.json"));

    private final DeckService decks = new DeckService(new DevelopmentContent(true, new MockEnvironment()));

    @Test
    void theCollectionHasAllHundredEightyCharactersOfTwelveFactionsAndFortyFourMagic() {
        CollectionView collection = decks.collection(WAVE_3);
        assertThat(collection.development()).isTrue();
        assertThat(collection.characters()).hasSize(180);
        assertThat(collection.magic()).hasSize(44);
        assertThat(collection.synergies()).hasSize(166);
        assertThat(collection.factions()).containsExactlyInAnyOrder("Ninja", "Pirate", "Knight", "Mage", "Samurai",
                "Demon", "Undead", "Beast", "Celestial", "Mech", "Dragon", "Spirit");
        assertThat(collection.readyMadeDeck().characterIds()).hasSize(21);
        assertThat(decks.collection("dev-e5-wave1").characters()).as("Wave 1 stays as it was").hasSize(60);
        assertThat(decks.collection("dev-e5-wave2").characters()).as("Wave 2 stays as it was").hasSize(120);
    }

    @Test
    void everyDocumentedWaveThreeDeckIsValidAndReachesItsSynergies() throws IOException {
        JsonNode notes = JsonMapper.builder().build().readTree(Files.readString(NOTES, StandardCharsets.UTF_8));
        for (Map.Entry<String, JsonNode> entry : notes.get("decks").properties()) {
            DeckRequest request = new DeckRequest(WAVE_3, strings(entry.getValue().get("characterIds")),
                    strings(entry.getValue().get("magicIds")));
            AnalysisView view = decks.analyse(request);
            assertThat(view.validation().valid()).as(entry.getKey()).isTrue();
            DeckAnalysis.Result analysis = view.analysis();
            assertThat(analysis.characterCount()).isEqualTo(21);
            assertThat(analysis.magic()).as(entry.getKey() + ": faction magic has eligible fighters")
                    .allSatisfy(m -> assertThat(m.status()).isNotEqualTo("UNUSABLE"));
            Set<String> factions = analysis.factions().stream().filter(f -> f.characters() > 0)
                    .map(DeckAnalysis.FactionCount::faction).collect(Collectors.toSet());
            if (factions.size() == 2) {
                // A partnership concept: both sides, both directed pairs and a chain are reachable.
                assertThat(analysis.partnerships()).as(entry.getKey()).hasSize(2);
                assertThat(analysis.pairs().stream().filter(p -> !p.sameFaction())).as(entry.getKey()).hasSize(2);
                assertThat(analysis.chains()).as(entry.getKey()).isNotEmpty();
            }
        }
    }

    @Test
    void waveOneAndWaveTwoDecksAreValidInWaveThreeUnchanged() throws IOException {
        for (Map.Entry<String, Path> wave : EARLIER.entrySet()) {
            JsonNode notes = JsonMapper.builder().build().readTree(Files.readString(wave.getValue(),
                    StandardCharsets.UTF_8));
            for (Map.Entry<String, JsonNode> entry : notes.get("decks").properties()) {
                List<String> characters = strings(entry.getValue().get("characterIds"));
                List<String> magic = strings(entry.getValue().get("magicIds"));
                assertThat(decks.validate(new DeckRequest(wave.getKey(), characters, magic)).valid()).isTrue();
                assertThat(decks.validate(new DeckRequest(WAVE_3, characters, magic)).valid()).as(entry.getKey())
                        .isTrue();
                assertThat(decks.analyse(new DeckRequest(WAVE_3, characters, magic)).analysis().partnerships())
                        .as("the partnerships of an earlier deck stay the same in Wave 3")
                        .isEqualTo(decks.analyse(new DeckRequest(wave.getKey(), characters, magic)).analysis()
                                .partnerships());
            }
        }
    }

    private static List<String> strings(JsonNode array) {
        List<String> values = new ArrayList<>();
        array.forEach(value -> values.add(value.asString()));
        return values;
    }
}
