package com.arcclash.backend.deck;

import com.arcclash.backend.deck.DeckViews.AnalysisView;
import com.arcclash.backend.deck.DeckViews.CollectionMagic;
import com.arcclash.backend.deck.DeckViews.CollectionView;
import com.arcclash.backend.match.view.MatchView.SynergyInfoView;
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
import java.util.function.Function;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The E6 deck builder on the complete Wave 4 pack: all 240 cards (180 characters, 24 universal and 36
 * faction magic) with the whole synergy structure, the documented Wave 4 decks, and every documented
 * deck of Waves 1 to 3 staying valid when copied into Wave 4 with the same rules text for each of its
 * cards (a copy keeps ids; a card that works differently would have to be shown to the player).
 */
class Wave4DeckBuilderTest {

    static final String WAVE_4 = "dev-e5-wave4";
    static final Path NOTES = Path.of("..", "docs", "expansion", "content", "wave-4", "design-notes.json");
    static final Map<String, Path> EARLIER = Map.of(
            "dev-e5-wave1", Path.of("..", "docs", "expansion", "content", "wave-1", "design-notes.json"),
            "dev-e5-wave2", Path.of("..", "docs", "expansion", "content", "wave-2", "design-notes.json"),
            "dev-e5-wave3", Path.of("..", "docs", "expansion", "content", "wave-3", "design-notes.json"));

    private final DeckService decks = new DeckService(new DevelopmentContent(true, new MockEnvironment()));

    @Test
    void theCollectionHasAllTwoHundredFortyCardsAndTheWholeSynergyStructure() {
        CollectionView collection = decks.collection(WAVE_4);
        assertThat(collection.development()).isTrue();
        assertThat(collection.characters()).hasSize(180);
        assertThat(collection.magic()).hasSize(60);
        assertThat(collection.characters().size() + collection.magic().size()).isEqualTo(240);
        assertThat(collection.magic().stream().filter(m -> m.faction() == null)).as("universal filter").hasSize(24);
        assertThat(collection.magic().stream().filter(m -> m.faction() != null)
                .collect(Collectors.groupingBy(CollectionMagic::faction, Collectors.counting())))
                .as("faction filter").hasSize(12).allSatisfy((f, n) -> assertThat(n).isEqualTo(3));
        assertThat(collection.magic()).allSatisfy(m -> {
            assertThat(m.description()).as(m.id()).isNotBlank();
            assertThat(m.category()).as(m.id()).isNotBlank();
        });
        assertThat(collection.synergies()).hasSize(168);
        assertThat(collection.readyMadeDeck().magicIds()).hasSize(8);
        assertThat(decks.collection("dev-e5-wave3").magic()).as("Wave 3 stays as it was").hasSize(44);
    }

    @Test
    void everyDocumentedWaveFourDeckIsValidAndAnalysed() throws IOException {
        JsonNode notes = JsonMapper.builder().build().readTree(Files.readString(NOTES, StandardCharsets.UTF_8));
        for (Map.Entry<String, JsonNode> entry : notes.get("decks").properties()) {
            AnalysisView view = decks.analyse(new DeckRequest(WAVE_4, strings(entry.getValue().get("characterIds")),
                    strings(entry.getValue().get("magicIds"))));
            assertThat(view.validation().valid()).as(entry.getKey()).isTrue();
            DeckAnalysis.Result analysis = view.analysis();
            assertThat(analysis.characterCount()).isEqualTo(21);
            assertThat(analysis.magic()).extracting(DeckAnalysis.MagicCompatibility::status).containsOnly("UNIVERSAL");
            assertThat(analysis.partnerships()).as("Knight-Celestial and Knight-Dragon, both sides").hasSize(4);
            assertThat(analysis.chains()).as("the new Holy Crusade chain is reachable")
                    .extracting(DeckAnalysis.PotentialChain::synergyId).contains("holy-crusade");
        }
    }

    @Test
    void everyEarlierDeckCopiesIntoWaveFourWithTheSameCardsAndRulesText() throws IOException {
        Map<String, String> waveFourTexts = texts(WAVE_4);
        for (Map.Entry<String, Path> wave : EARLIER.entrySet()) {
            Map<String, String> earlierTexts = texts(wave.getKey());
            JsonNode notes = JsonMapper.builder().build().readTree(Files.readString(wave.getValue(),
                    StandardCharsets.UTF_8));
            for (Map.Entry<String, JsonNode> entry : notes.get("decks").properties()) {
                List<String> characters = strings(entry.getValue().get("characterIds"));
                List<String> magic = strings(entry.getValue().get("magicIds"));
                assertThat(decks.validate(new DeckRequest(WAVE_4, characters, magic)).valid()).as(entry.getKey())
                        .isTrue();
                for (String id : magic) {
                    assertThat(waveFourTexts.get(id)).as(entry.getKey() + ": " + id + " works the same in Wave 4")
                            .isEqualTo(earlierTexts.get(id));
                }
                assertThat(decks.analyse(new DeckRequest(WAVE_4, characters, magic)).analysis().partnerships())
                        .as("the partnerships of an earlier deck stay the same in Wave 4")
                        .isEqualTo(decks.analyse(new DeckRequest(wave.getKey(), characters, magic)).analysis()
                                .partnerships());
            }
        }
    }

    @Test
    void theSynergyAnalysisListsTheNewChainsWithTheirRulesText() {
        Map<String, SynergyInfoView> synergies = decks.collection(WAVE_4).synergies().stream()
                .collect(Collectors.toMap(SynergyInfoView::id, Function.identity()));
        assertThat(synergies).containsKeys("holy-crusade", "ghost-in-the-machine");
        assertThat(synergies.get("holy-crusade").toString()).contains("Celestial", "Knight", "Dragon");
        assertThat(synergies.get("ghost-in-the-machine").toString()).contains("Spirit", "Undead", "Mech");
    }

    private Map<String, String> texts(String ruleset) {
        return decks.collection(ruleset).magic().stream()
                .collect(Collectors.toMap(CollectionMagic::id, m -> m.name() + ": " + m.description()));
    }

    private static List<String> strings(JsonNode array) {
        List<String> values = new ArrayList<>();
        array.forEach(value -> values.add(value.asString()));
        return values;
    }
}
