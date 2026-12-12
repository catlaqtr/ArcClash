package com.arcclash.backend.e2e;

import com.arcclash.backend.TestcontainersConfiguration;
import com.arcclash.backend.e2e.HttpApiClient.Response;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Import;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * With the default configuration development content does not exist: no pack, no development match,
 * no Lab, and no custom deck (E6: the deck endpoints and custom-deck matches serve development packs only).
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import(TestcontainersConfiguration.class)
class DevelopmentContentDisabledAcceptanceTest {
    @LocalServerPort
    private int port;

    @Test
    void everyDevelopmentEntryPointAnswersUnavailable() {
        HttpApiClient api = new HttpApiClient(port);
        Response content = api.send("GET", "/api/development/content", null, null, Map.of());
        Response match = api.send("POST", "/api/matches", null, Map.of("mode", "QUICK_DUEL", "developmentPack", "dev-e4-lab"),
                Map.of());
        Response lab = api.send("POST", "/api/practice/duel-lab", null, Map.of("ruleset", "dev-e4-lab", "eventId",
                "lab-null-zone", "priorityHolder", "PLAYER_ONE",
                "playerOne", Map.of("roster", List.of("a", "b", "c", "d", "e"), "fighterId", "a", "stance", "SPEED"),
                "playerTwo", Map.of("roster", List.of("a", "b", "c", "d", "e"), "fighterId", "a", "stance", "SPEED")),
                Map.of());

        Map<String, Object> deck = Map.of("characterIds", List.of("a"), "magicIds", List.of("b"));
        Response collection = api.send("GET", "/api/decks/collection/dev-e5-wave1", null, null, Map.of());
        Response validation = api.send("POST", "/api/decks/validation", null,
                Map.of("ruleset", "dev-e5-wave1", "characterIds", List.of("a"), "magicIds", List.of()), Map.of());
        Response analysis = api.send("POST", "/api/decks/analysis", null,
                Map.of("ruleset", "dev-e5-wave1", "characterIds", List.of("a"), "magicIds", List.of()), Map.of());
        Response customMatch = api.send("POST", "/api/matches", null,
                Map.of("mode", "QUICK_DUEL", "developmentPack", "dev-e5-wave1", "deck", deck), Map.of());

        for (Response response : List.of(content, match, lab, collection, validation, analysis, customMatch)) {
            assertThat(response.status()).as(response.raw()).isEqualTo(404);
            assertThat(response.body().get("code").asString()).isEqualTo("development-content-unavailable");
        }
        Response standard = api.createMatch("QUICK_DUEL", null);
        assertThat(standard.status()).isEqualTo(201);
    }
}
