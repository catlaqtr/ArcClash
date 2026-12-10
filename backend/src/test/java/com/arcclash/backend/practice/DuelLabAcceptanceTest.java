package com.arcclash.backend.practice;

import com.arcclash.backend.TestcontainersConfiguration;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.DuelSetupV3;
import com.arcclash.backend.game.v3.engine.ResolutionV3;
import com.arcclash.backend.game.v3.match.QuickDuelRulesV3;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.match.snapshot.ContractV3Codec;
import com.arcclash.backend.ruleset.development.DevelopmentContent;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/** The Duel Lab over HTTP: the real engine, reproducible seeds, real-play validation, nothing stored. */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "arcclash.development-content.enabled=true")
@Import(TestcontainersConfiguration.class)
class DuelLabAcceptanceTest {
    private static final ObjectMapper JSON = JsonMapper.builder().build();
    private static final List<String> ONE = List.of("lab-ninja-alpha", "lab-ninja-beta", "lab-ninja-gamma",
            "lab-pirate-alpha", "lab-pirate-beta");
    private static final List<String> TWO = List.of("lab-knight-alpha", "lab-knight-beta", "lab-mage-alpha",
            "lab-mage-beta", "lab-mage-gamma");

    @LocalServerPort
    private int port;
    @Autowired
    private DevelopmentContent development;
    @Autowired
    private ContractV3Codec codec;
    @Autowired
    private JdbcTemplate jdbc;

    private record Reply(int status, JsonNode body) {
    }

    private Reply post(Object body) throws Exception {
        HttpResponse<String> response = HttpClient.newHttpClient().send(HttpRequest.newBuilder(
                        URI.create("http://localhost:" + port + "/api/practice/duel-lab"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(JSON.writeValueAsString(body))).build(),
                HttpResponse.BodyHandlers.ofString());
        return new Reply(response.statusCode(), JSON.readTree(response.body()));
    }

    private static Map<String, Object> side(List<String> roster, String fighter, String stance, String magic) {
        Map<String, Object> side = new LinkedHashMap<>();
        side.put("roster", roster);
        side.put("fighterId", fighter);
        side.put("stance", stance);
        if (magic != null) {
            side.put("magicId", magic);
        }
        return side;
    }

    private static Map<String, Object> request(Long seed, String event, Map<String, Object> one, Map<String, Object> two,
                                               List<Map<String, Object>> history) {
        Map<String, Object> request = new LinkedHashMap<>();
        request.put("ruleset", "dev-e4-lab");
        if (seed != null) {
            request.put("seed", seed);
        }
        request.put("eventId", event);
        request.put("priorityHolder", "PLAYER_TWO");
        request.put("playerOne", one);
        request.put("playerTwo", two);
        request.put("history", history);
        return request;
    }

    private static Map<String, Object> earlier(String winner, String oneFighter, String twoFighter) {
        return Map.of("winner", winner, "playerOne", Map.of("fighterId", oneFighter, "finalStance", "SPEED"),
                "playerTwo", Map.of("fighterId", twoFighter, "finalStance", "DEFENSE"));
    }

    private List<Map<String, Object>> twoEarlierDuels() {
        return List.of(earlier("PLAYER_ONE", "lab-ninja-alpha", "lab-knight-alpha"),
                earlier("PLAYER_TWO", "lab-pirate-alpha", "lab-mage-alpha"));
    }

    @Test
    void aSeededDuelIsReproducibleAndIsExactlyTheEnginesResolution() throws Exception {
        Map<String, Object> body = request(424242L, "lab-stance-storm",
                side(ONE, "lab-ninja-beta", "DEFENSE", "lab-smoke-bomb"),
                side(TWO, "lab-mage-beta", "ATTACK", "lab-surge"), twoEarlierDuels());

        Reply first = post(body);
        Reply second = post(body);
        assertThat(first.status()).as(first.body().toString()).isEqualTo(200);
        assertThat(second.body()).isEqualTo(first.body());
        assertThat(first.body().get("duelNumber").asInt()).isEqualTo(3);
        assertThat(first.body().get("playerOneWins").asInt()).isEqualTo(1);
        assertThat(first.body().get("playerTwoWins").asInt()).isEqualTo(1);
        assertThat(first.body().get("duel").get("contract").asString()).isEqualTo("V3");

        // The same duel straight from the engine and synergy rules gives the same log and numbers.
        ContentRuleset ruleset = development.pack("dev-e4-lab").orElseThrow().ruleset();
        SynergyCatalog catalog = SynergyCatalog.from(ruleset);
        var event = ruleset.event("lab-stance-storm").orElseThrow();
        List<CharacterCard> rosterOne = ONE.stream().map(id -> ruleset.character(id).orElseThrow()).toList();
        List<CharacterCard> rosterTwo = TWO.stream().map(id -> ruleset.character(id).orElseThrow()).toList();
        var one = QuickDuelRulesV3.side(catalog, new QuickDuelRulesV3.Commitment(ruleset.character("lab-ninja-beta").orElseThrow(),
                Stance.DEFENSE, ruleset.magicCard("lab-smoke-bomb").orElseThrow()), rosterOne,
                List.of(new HistoryEntry("Ninja", Stance.SPEED, DuelResult.WON),
                        new HistoryEntry("Pirate", Stance.SPEED, DuelResult.LOST)), 1);
        var two = QuickDuelRulesV3.side(catalog, new QuickDuelRulesV3.Commitment(ruleset.character("lab-mage-beta").orElseThrow(),
                Stance.ATTACK, ruleset.magicCard("lab-surge").orElseThrow()), rosterTwo,
                List.of(new HistoryEntry("Knight", Stance.DEFENSE, DuelResult.LOST),
                        new HistoryEntry("Mage", Stance.DEFENSE, DuelResult.WON)), 1);
        ResolutionV3 expected = new DuelEngineV3().resolve(new DuelSetupV3(ruleset.counterBonus(), event, one, two, 3,
                PlayerSide.PLAYER_TWO), new SeededRandomSource(424242L));
        JsonNode expectedSteps = JSON.readTree(codec.writeResolution(event.id(), 3, expected)).get("steps");

        assertThat(first.body().get("duel").get("steps")).isEqualTo(expectedSteps);
        assertThat(first.body().get("duel").get("winner").asString()).isEqualTo(expected.winner().name());
        assertThat(first.body().get("playerOne").get("power").asInt()).isEqualTo(expected.playerOne().power());
        assertThat(first.body().get("playerTwo").get("power").asInt()).isEqualTo(expected.playerTwo().power());
    }

    @Test
    void withoutASeedTheServerPicksOneThatReproducesTheDuel() throws Exception {
        Map<String, Object> body = request(null, "lab-stance-storm", side(ONE, "lab-ninja-gamma", "DEFENSE", null), side(TWO, "lab-knight-beta", "DEFENSE", null), List.of());
        Reply first = post(body);
        assertThat(first.status()).as(first.body().toString()).isEqualTo(200);
        long seed = first.body().get("seed").asLong();
        assertThat(seed).isBetween(0L, (1L << 52) - 1);

        Map<String, Object> again = new LinkedHashMap<>(body);
        again.put("seed", seed);
        assertThat(post(again).body()).isEqualTo(first.body());
    }

    @Test
    void theLabValidatesLikeRealPlayAndStoresNothing() throws Exception {
        int matches = jdbc.queryForObject("SELECT COUNT(*) FROM matches", Integer.class);
        int documents = jdbc.queryForObject("SELECT COUNT(*) FROM ruleset_documents", Integer.class);
        int duels = jdbc.queryForObject("SELECT COUNT(*) FROM match_duels", Integer.class);
        List<Reply> replies = new ArrayList<>();

        Reply notInRoster = post(request(1L, "lab-training-ground", side(ONE, "lab-mage-alpha", "SPEED", null),
                side(TWO, "lab-knight-alpha", "SPEED", null), List.of()));
        Reply alreadyPlayed = post(request(1L, "lab-training-ground", side(ONE, "lab-ninja-alpha", "SPEED", null),
                side(TWO, "lab-knight-beta", "SPEED", null), twoEarlierDuels()));
        Reply faction = post(request(1L, "lab-training-ground", side(ONE, "lab-pirate-beta", "SPEED", "lab-smoke-bomb"),
                side(TWO, "lab-knight-beta", "SPEED", null), List.of()));
        Reply suppressed = post(request(1L, "lab-null-zone", side(ONE, "lab-ninja-beta", "SPEED", "lab-flame-edge"),
                side(TWO, "lab-knight-beta", "SPEED", null), List.of()));
        Reply unsuppressible = post(request(1L, "lab-null-zone", side(ONE, "lab-ninja-beta", "SPEED", "lab-sealed-scroll"),
                side(TWO, "lab-knight-beta", "SPEED", null), List.of()));
        Reply unknownEvent = post(request(1L, "blood-moon", side(ONE, "lab-ninja-beta", "SPEED", null),
                side(TWO, "lab-knight-beta", "SPEED", null), List.of()));
        Reply foreignRoster = post(request(1L, "lab-training-ground",
                side(List.of("lab-ninja-alpha", "lab-ninja-beta", "lab-ninja-gamma", "lab-pirate-alpha", "ninja_moon_veil"),
                        "lab-ninja-beta", "SPEED", null), side(TWO, "lab-knight-beta", "SPEED", null), List.of()));
        Reply finished = post(request(1L, "lab-training-ground", side(ONE, "lab-pirate-beta", "SPEED", null), side(TWO, "lab-mage-gamma", "SPEED", null),
                List.of(earlier("PLAYER_ONE", "lab-ninja-alpha", "lab-knight-alpha"),
                        earlier("PLAYER_ONE", "lab-ninja-beta", "lab-knight-beta"),
                        earlier("PLAYER_ONE", "lab-ninja-gamma", "lab-mage-alpha"))));
        Reply shortRoster = post(request(1L, "lab-training-ground", side(ONE.subList(0, 4), "lab-ninja-beta", "SPEED", null),
                side(TWO, "lab-knight-beta", "SPEED", null), List.of()));
        Reply unknownPack = post(Map.of("ruleset", "dev-none", "eventId", "x", "priorityHolder", "PLAYER_ONE",
                "playerOne", side(ONE, "lab-ninja-beta", "SPEED", null), "playerTwo", side(TWO, "lab-knight-beta", "SPEED", null)));
        replies.addAll(List.of(notInRoster, alreadyPlayed, faction, suppressed, unknownEvent, foreignRoster, finished));

        assertThat(notInRoster.body().get("code").asString()).isEqualTo("character-not-in-roster");
        assertThat(alreadyPlayed.body().get("code").asString()).isEqualTo("character-already-played");
        assertThat(faction.body().get("code").asString()).isEqualTo("magic-faction-mismatch");
        assertThat(suppressed.body().get("code").asString()).isEqualTo("magic-suppressed-by-event");
        assertThat(unsuppressible.status()).as("an unsuppressible card is never refused").isEqualTo(200);
        assertThat(unknownEvent.body().get("code").asString()).isEqualTo("invalid-practice-setup");
        assertThat(foreignRoster.body().get("code").asString()).isEqualTo("invalid-practice-setup");
        assertThat(finished.body().get("code").asString()).isEqualTo("invalid-practice-setup");
        assertThat(replies).allSatisfy(reply -> assertThat(reply.status()).isEqualTo(422));
        assertThat(shortRoster.status()).isEqualTo(400);
        assertThat(unknownPack.status()).isEqualTo(404);
        assertThat(unknownPack.body().get("code").asString()).isEqualTo("development-content-unavailable");

        assertThat(jdbc.queryForObject("SELECT COUNT(*) FROM matches", Integer.class)).isEqualTo(matches);
        assertThat(jdbc.queryForObject("SELECT COUNT(*) FROM ruleset_documents", Integer.class)).isEqualTo(documents);
        assertThat(jdbc.queryForObject("SELECT COUNT(*) FROM match_duels", Integer.class)).isEqualTo(duels);
    }

    @Test
    void malformedOversizedAndInconsistentInputsAreRefusedSafelyAndStoreNothing() throws Exception {
        int matches = jdbc.queryForObject("SELECT COUNT(*) FROM matches", Integer.class);
        String huge = "x".repeat(DuelLabRequest.MAX_ID + 1);
        Map<String, Object> badStance = request(1L, "lab-training-ground", side(ONE, "lab-ninja-beta", "JUMP", null),
                side(TWO, "lab-knight-beta", "SPEED", null), List.of());
        Map<String, Object> negativeSeed = request(-1L, "lab-training-ground", side(ONE, "lab-ninja-beta", "SPEED", null),
                side(TWO, "lab-knight-beta", "SPEED", null), List.of());
        Map<String, Object> tooLargeSeed = request(DuelLabRequest.MAX_SEED + 1, "lab-training-ground",
                side(ONE, "lab-ninja-beta", "SPEED", null), side(TWO, "lab-knight-beta", "SPEED", null), List.of());
        Map<String, Object> fiveEarlier = request(1L, "lab-training-ground", side(ONE, "lab-ninja-beta", "SPEED", null),
                side(TWO, "lab-knight-beta", "SPEED", null), java.util.Collections.nCopies(5,
                        earlier("PLAYER_ONE", "lab-ninja-alpha", "lab-knight-alpha")));
        Map<String, Object> oversizedId = request(1L, "lab-training-ground", side(ONE, huge, "SPEED", null),
                side(TWO, "lab-knight-beta", "SPEED", null), List.of());
        Map<String, Object> oversizedEvent = request(1L, huge, side(ONE, "lab-ninja-beta", "SPEED", null),
                side(TWO, "lab-knight-beta", "SPEED", null), List.of());
        for (Map<String, Object> body : List.of(badStance, negativeSeed, tooLargeSeed, fiveEarlier, oversizedId,
                oversizedEvent)) {
            Reply reply = post(body);
            assertThat(reply.status()).as(body.toString().substring(0, 60)).isEqualTo(400);
            assertThat(reply.body().toString()).doesNotContain(huge);
        }

        Reply duplicateRoster = post(request(1L, "lab-training-ground",
                side(List.of("lab-ninja-alpha", "lab-ninja-alpha", "lab-ninja-gamma", "lab-pirate-alpha", "lab-pirate-beta"),
                        "lab-ninja-gamma", "SPEED", null), side(TWO, "lab-knight-beta", "SPEED", null), List.of()));
        Reply historyTwice = post(request(1L, "lab-training-ground", side(ONE, "lab-ninja-beta", "SPEED", null),
                side(TWO, "lab-mage-beta", "SPEED", null), List.of(earlier("PLAYER_ONE", "lab-ninja-alpha", "lab-knight-alpha"),
                        earlier("PLAYER_TWO", "lab-ninja-alpha", "lab-knight-beta"))));
        Reply historyOutsideRoster = post(request(1L, "lab-training-ground", side(ONE, "lab-ninja-beta", "SPEED", null),
                side(TWO, "lab-knight-beta", "SPEED", null), List.of(earlier("PLAYER_ONE", "lab-mage-alpha", "lab-knight-alpha"))));
        Reply unknownMagic = post(request(1L, "lab-training-ground", side(ONE, "lab-ninja-beta", "SPEED", "spell-shield"),
                side(TWO, "lab-knight-beta", "SPEED", null), List.of()));
        for (Reply reply : List.of(duplicateRoster, historyTwice, historyOutsideRoster, unknownMagic)) {
            assertThat(reply.status()).isEqualTo(422);
            assertThat(reply.body().get("code").asString()).isEqualTo("invalid-practice-setup");
        }
        assertThat(jdbc.queryForObject("SELECT COUNT(*) FROM matches", Integer.class)).isEqualTo(matches);
    }
}
