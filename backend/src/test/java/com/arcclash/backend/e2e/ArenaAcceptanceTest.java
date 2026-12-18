package com.arcclash.backend.e2e;

import com.arcclash.backend.TestcontainersConfiguration;
import com.arcclash.backend.arena.ArenaEncounterResults;
import com.arcclash.backend.e2e.HttpApiClient.Command;
import com.arcclash.backend.e2e.HttpApiClient.Player;
import com.arcclash.backend.e2e.HttpApiClient.Response;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.match.entity.MatchEntity;
import com.arcclash.backend.match.repository.MatchRepository;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.support.TransactionTemplate;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * E9 Draft Arena over real HTTP and PostgreSQL with the complete development collection
 * ({@code dev-e5-wave4}): the deck draft (21 + 8 picks of three distinct, never repeated, eligible
 * offers, stored so reloads and retries never redraw), encounters as ordinary Quick Duels against the
 * drawn CPU, the progressive difficulty, the record (once per encounter, ending at 7 wins or 3
 * losses), replays, concurrency, abandonment, hidden information and statistics.
 *
 * <p>Encounter results come from really played matches where the test says so; the exact records
 * (7–0, 7–2, 6–3, 0–3) are a controlled fixture: the encounter's match is completed with a chosen
 * winner and the completion listener is called exactly as the match command does in its transaction.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "arcclash.development-content.enabled=true")
@Import(TestcontainersConfiguration.class)
class ArenaAcceptanceTest {
    static final String PACK = "dev-e5-wave4";

    @LocalServerPort
    private int port;
    @Autowired
    private JdbcTemplate jdbc;
    @Autowired
    private MatchRepository matches;
    @Autowired
    private ArenaEncounterResults results;
    @Autowired
    private TransactionTemplate transactions;

    private HttpApiClient api;
    private static Map<String, String> characterFaction;
    private static Map<String, String> magicFaction;

    record Run(UUID id, String token) {
        String authorization() {
            return "Bearer " + token;
        }
    }

    @BeforeAll
    static void readContent() throws IOException {
        JsonNode ruleset;
        try (InputStream in = ArenaAcceptanceTest.class.getResourceAsStream(
                "/content/development/" + PACK + "/ruleset.json")) {
            ruleset = JsonMapper.builder().build().readTree(new String(in.readAllBytes(), StandardCharsets.UTF_8));
        }
        characterFaction = new HashMap<>();
        ruleset.get("characters").forEach(c -> characterFaction.put(c.get("id").asString(), c.get("faction").asString()));
        magicFaction = new HashMap<>();
        ruleset.get("magic").forEach(m -> magicFaction.put(m.get("id").asString(),
                m.has("faction") && !m.get("faction").isNull() ? m.get("faction").asString() : null));
    }

    @BeforeEach
    void setUp() {
        api = new HttpApiClient(port);
    }

    // ------------------------------------------------------------------ helpers

    private Response create(String pack, String key) {
        return api.send("POST", "/api/arena/runs", null, Map.of("developmentPack", pack),
                key == null ? Map.of() : Map.of("Idempotency-Key", key));
    }

    private Run newRun() {
        Response response = create(PACK, null);
        assertThat(response.status()).as(response.raw()).isEqualTo(201);
        return new Run(UUID.fromString(response.body().get("runId").asString()),
                response.body().get("participantToken").asString());
    }

    private Response view(Run run) {
        return api.send("GET", "/api/arena/runs/" + run.id(), run.authorization(), null, Map.of());
    }

    private Response post(Run run, String action, Object body) {
        return api.send("POST", "/api/arena/runs/" + run.id() + "/" + action, run.authorization(), body, Map.of());
    }

    private static List<String> texts(JsonNode array) {
        List<String> values = new ArrayList<>();
        array.forEach(v -> values.add(v.asString()));
        return values;
    }

    /** Drafts the whole deck with random picks; with {@code reloads}, every offer is read twice first. */
    private JsonNode draft(Run run, Random random, boolean reloads) {
        JsonNode view = view(run).body();
        Set<String> offered = new HashSet<>();
        for (int pick = 1; pick <= 21; pick++) {
            assertThat(view.get("status").asString()).isEqualTo("CHARACTER_DRAFT");
            assertThat(view.get("draft").get("kind").asString()).isEqualTo("CHARACTER");
            assertThat(view.get("draft").get("pickNumber").asInt()).isEqualTo(pick);
            List<String> offer = texts(view.get("draft").get("offer"));
            assertThat(offer).hasSize(3).doesNotHaveDuplicates();
            offer.forEach(id -> assertThat(offered.add(id)).as("%s offered twice", id).isTrue());
            if (reloads) {
                assertThat(texts(view(run).body().get("draft").get("offer"))).isEqualTo(offer);
            }
            Response response = post(run, "character-picks",
                    Map.of("pickNumber", pick, "characterId", offer.get(random.nextInt(3))));
            assertThat(response.status()).as(response.raw()).isEqualTo(200);
            view = response.body();
        }
        assertThat(view.get("status").asString()).isEqualTo("MAGIC_DRAFT");
        Set<String> factions = new HashSet<>();
        texts(view.get("deck").get("characterIds")).forEach(id -> factions.add(characterFaction.get(id)));
        Set<String> magicOffered = new HashSet<>();
        for (int pick = 1; pick <= 8; pick++) {
            assertThat(view.get("draft").get("kind").asString()).isEqualTo("MAGIC");
            assertThat(view.get("draft").get("pickNumber").asInt()).isEqualTo(pick);
            List<String> offer = texts(view.get("draft").get("offer"));
            assertThat(offer).hasSize(3).doesNotHaveDuplicates();
            for (String id : offer) {
                assertThat(magicOffered.add(id)).as("%s offered twice", id).isTrue();
                String faction = magicFaction.get(id);
                assertThat(faction == null || factions.contains(faction)).as("%s compatible", id).isTrue();
            }
            if (reloads) {
                assertThat(texts(view(run).body().get("draft").get("offer"))).isEqualTo(offer);
            }
            Response response = post(run, "magic-picks", Map.of("pickNumber", pick, "magicId", offer.get(random.nextInt(3))));
            assertThat(response.status()).as(response.raw()).isEqualTo(200);
            view = response.body();
        }
        assertThat(view.get("status").asString()).isEqualTo("ENCOUNTERS");
        assertThat(view.get("draft").isNull()).isTrue();
        assertThat(view.get("deck").get("complete").asBoolean()).isTrue();
        assertThat(view.get("deck").get("characterIds")).hasSize(21);
        assertThat(view.get("deck").get("magicIds")).hasSize(8);
        return view;
    }

    private Response open(Run run, int number) {
        return post(run, "encounters", Map.of("encounterNumber", number));
    }

    private Player openEncounter(Run run, int number) {
        Response response = open(run, number);
        assertThat(response.status()).as(response.raw()).isEqualTo(200);
        assertThat(response.body().get("encounterNumber").asInt()).isEqualTo(number);
        return new Player(UUID.fromString(response.body().get("matchId").asString()),
                response.body().get("participantToken").asString());
    }

    private JsonNode playToTheEnd(Player player, Random random, Run run) {
        JsonNode view = api.view(player).body();
        int guard = 0;
        while (!"NOTHING".equals(view.get("awaiting").asString())) {
            assertThat(guard++).isLessThan(200);
            assertThat(view.get("opponent").get("cpu").get("personality").isNull()).isTrue();
            assertThat(view.get("opponent").get("cpu").get("deck").isNull()).isTrue();
            assertThat(view.get("arena").get("runId").asString()).isEqualTo(run.id().toString());
            Command command = ExpansionDevelopmentAcceptanceTest.nextCommand(view, random);
            Response response = api.command(player, command.action(), command.body());
            assertThat(response.status()).as(command + " -> " + response.raw()).isEqualTo(200);
            view = response.body();
        }
        assertThat(view.get("status").asString()).isEqualTo("MATCH_COMPLETE");
        assertThat(view.get("mode").asString()).isEqualTo("QUICK_DUEL");
        assertThat(view.get("sets")).hasSize(1);
        return view;
    }

    /** The controlled fixture: completes an encounter's match with a chosen winner, as the command would. */
    private void finishWith(UUID matchId, boolean playerWins) {
        transactions.executeWithoutResult(status -> {
            MatchEntity match = matches.findByIdForUpdate(matchId).orElseThrow();
            match.complete(playerWins ? PlayerSide.PLAYER_ONE : PlayerSide.PLAYER_TWO, OffsetDateTime.now());
            results.matchCompleted(match);
        });
    }

    private Run draftedRun(long seed) {
        Run run = newRun();
        draft(run, new Random(seed), false);
        return run;
    }

    private List<Map<String, Object>> encounterRows(Run run) {
        return jdbc.queryForList("SELECT encounter_number, wins_before, losses_before, difficulty, personality,"
                + " strategy, cpu_deck_id, outcome FROM arena_encounters WHERE run_id = ? ORDER BY encounter_number",
                run.id());
    }

    // ------------------------------------------------------------------ draft

    @Test
    void aRunDraftsExactly21And8PicksFromStoredOffersThatReloadsNeverRedraw() {
        Response created = create(PACK, null);
        assertThat(created.status()).isEqualTo(201);
        assertThat(created.header("Cache-Control")).contains("no-store");
        assertThat(created.body().get("run").get("status").asString()).isEqualTo("CHARACTER_DRAFT");
        assertThat(created.body().get("run").get("development").asBoolean()).isTrue();
        Run run = new Run(UUID.fromString(created.body().get("runId").asString()),
                created.body().get("participantToken").asString());
        JsonNode view = draft(run, new Random(11), true);

        assertThat(jdbc.queryForObject("SELECT count(*) FROM arena_offers WHERE run_id = ? AND kind = 'CHARACTER'",
                Long.class, run.id())).isEqualTo(63);
        assertThat(jdbc.queryForObject("SELECT count(*) FROM arena_offers WHERE run_id = ? AND kind = 'MAGIC'",
                Long.class, run.id())).isEqualTo(24);
        assertThat(jdbc.queryForObject("SELECT count(*) FROM arena_picks WHERE run_id = ?", Long.class, run.id()))
                .isEqualTo(29);
        List<String> snapshot = jdbc.queryForList("SELECT jsonb_array_elements_text(deck_snapshot -> 'characterIds')"
                + " FROM arena_runs WHERE id = ?", String.class, run.id());
        assertThat(snapshot).isEqualTo(texts(view.get("deck").get("characterIds")));
        assertThat(view.get("nextEncounter").get("encounterNumber").asInt()).isEqualTo(1);
        assertThat(view.get("nextEncounter").get("difficulty").asString()).isEqualTo("easy");
        assertThat(view.get("wins").asInt()).isZero();
        assertThat(view.get("losses").asInt()).isZero();
    }

    @Test
    void picksAreIdempotentAndRefuseWhatIsNotTheNextOfferedPick() {
        Run run = newRun();
        JsonNode view = view(run).body();
        List<String> offer = texts(view.get("draft").get("offer"));
        Response first = post(run, "character-picks", Map.of("pickNumber", 1, "characterId", offer.get(0)));
        assertThat(first.status()).isEqualTo(200);
        List<String> second = texts(first.body().get("draft").get("offer"));

        Response replay = post(run, "character-picks", Map.of("pickNumber", 1, "characterId", offer.get(0)));
        assertThat(replay.status()).isEqualTo(200);
        assertThat(texts(replay.body().get("draft").get("offer"))).as("a replay never redraws").isEqualTo(second);
        assertThat(post(run, "character-picks", Map.of("pickNumber", 1, "characterId", offer.get(1))).body()
                .get("code").asString()).isEqualTo("already-submitted");
        assertThat(post(run, "character-picks", Map.of("pickNumber", 3, "characterId", second.get(0))).body()
                .get("code").asString()).isEqualTo("stale-position");
        Response notOffered = post(run, "character-picks", Map.of("pickNumber", 2, "characterId", offer.get(1)));
        assertThat(notOffered.status()).isEqualTo(422);
        assertThat(notOffered.body().get("code").asString()).isEqualTo("card-not-offered");
        assertThat(post(run, "magic-picks", Map.of("pickNumber", 1, "magicId", "anything")).body().get("code").asString())
                .isEqualTo("wrong-phase");
        assertThat(open(run, 1).body().get("code").asString()).isEqualTo("wrong-phase");
        assertThat(post(run, "character-picks", Map.of("pickNumber", 22, "characterId", "x")).status()).isEqualTo(400);
        assertThat(jdbc.queryForObject("SELECT count(*) FROM arena_picks WHERE run_id = ?", Long.class, run.id()))
                .isEqualTo(1);
        assertThat(texts(view(run).body().get("draft").get("offer"))).isEqualTo(second);
    }

    @Test
    void onlyTheRunTokenReachesTheRun() {
        Run run = newRun();
        Run other = newRun();
        assertThat(api.send("GET", "/api/arena/runs/" + run.id(), null, null, Map.of()).status()).isEqualTo(401);
        assertThat(api.send("GET", "/api/arena/runs/" + run.id(), "Token x", null, Map.of()).status()).isEqualTo(401);
        Response foreign = api.send("GET", "/api/arena/runs/" + run.id(), other.authorization(), null, Map.of());
        assertThat(foreign.status()).isEqualTo(404);
        assertThat(foreign.body().get("code").asString()).isEqualTo("arena-run-not-found");
        assertThat(api.send("GET", "/api/arena/runs/" + UUID.randomUUID(), run.authorization(), null, Map.of()).status())
                .isEqualTo(404);
        assertThat(foreign.raw()).doesNotContain(run.token()).doesNotContain(other.token());
    }

    @Test
    void runAndEncounterTokensNeverStandInForEachOther() {
        Run run = draftedRun(21);
        Run other = draftedRun(22);
        Player encounter = openEncounter(run, 1);
        Player otherEncounter = openEncounter(other, 1);
        // The encounter's match token does not reach its own run or any other run.
        for (UUID runId : List.of(run.id(), other.id())) {
            Response withMatchToken = api.send("GET", "/api/arena/runs/" + runId, encounter.authorization(), null, Map.of());
            assertThat(withMatchToken.status()).isEqualTo(404);
            assertThat(withMatchToken.body().get("code").asString()).isEqualTo("arena-run-not-found");
            assertThat(api.send("POST", "/api/arena/runs/" + runId + "/abandon", encounter.authorization(),
                    Map.of("confirm", true), Map.of()).status()).isEqualTo(404);
        }
        // The run token does not reach the encounter's match, and one run's encounter is not another's.
        assertThat(api.send("GET", "/api/matches/" + encounter.matchId(), run.authorization(), null, Map.of()).status())
                .isEqualTo(404);
        assertThat(api.send("GET", "/api/matches/" + otherEncounter.matchId(), encounter.authorization(), null, Map.of())
                .status()).isEqualTo(404);
        assertThat(view(run).body().get("status").asString()).as("nothing was abandoned").isEqualTo("ENCOUNTERS");
        assertThat(api.view(encounter).status()).isEqualTo(200);
        assertThat(api.view(otherEncounter).status()).isEqualTo(200);
    }

    @Test
    void creationRetriesReturnTheSameRunUntilItsTokenIsUsed() {
        String key = UUID.randomUUID().toString();
        Response first = create(PACK, key);
        Response retry = create(PACK, key);
        assertThat(first.status()).isEqualTo(201);
        assertThat(retry.status()).isEqualTo(200);
        assertThat(retry.body().get("runId").asString()).isEqualTo(first.body().get("runId").asString());
        assertThat(texts(retry.body().get("run").get("draft").get("offer")))
                .isEqualTo(texts(first.body().get("run").get("draft").get("offer")));
        Run stale = new Run(UUID.fromString(first.body().get("runId").asString()),
                first.body().get("participantToken").asString());
        assertThat(view(stale).status()).as("the replaced token").isEqualTo(404);
        Run current = new Run(stale.id(), retry.body().get("participantToken").asString());
        assertThat(view(current).status()).isEqualTo(200);
        Response expired = create(PACK, key);
        assertThat(expired.status()).isEqualTo(409);
        assertThat(expired.body().get("code").asString()).isEqualTo("creation-replay-expired");
        assertThat(jdbc.queryForObject("SELECT count(*) FROM arena_runs WHERE id = ?", Long.class, stale.id())).isEqualTo(1);
    }

    @Test
    void theArenaNeedsAnEnabledPackWithCpuDecks() {
        Response unknown = create("dev-no-such-pack", null);
        assertThat(unknown.status()).isEqualTo(404);
        assertThat(unknown.body().get("code").asString()).isEqualTo("development-content-unavailable");
        Response withoutCpuDecks = create("dev-e5-wave3", null);
        assertThat(withoutCpuDecks.status()).isEqualTo(422);
        assertThat(withoutCpuDecks.body().get("code").asString()).isEqualTo("arena-unsupported");
    }

    @Test
    void simultaneousPicksRecordExactlyOnePick() throws Exception {
        Run run = newRun();
        List<String> offer = texts(view(run).body().get("draft").get("offer"));
        List<Response> responses = concurrently(9, i -> post(run, "character-picks",
                Map.of("pickNumber", 1, "characterId", offer.get(i % 3))));
        List<Map<String, Object>> picks = jdbc.queryForList("SELECT card_id FROM arena_picks WHERE run_id = ?", run.id());
        assertThat(picks).hasSize(1);
        String picked = (String) picks.getFirst().get("card_id");
        for (int i = 0; i < responses.size(); i++) {
            Response response = responses.get(i);
            if (offer.get(i % 3).equals(picked)) {
                assertThat(response.status()).as(response.raw()).isEqualTo(200);
            } else {
                assertThat(response.status()).as(response.raw()).isEqualTo(409);
            }
        }
        assertThat(jdbc.queryForObject("SELECT count(*) FROM arena_offers WHERE run_id = ?", Long.class, run.id()))
                .as("exactly two offers drawn").isEqualTo(6);
    }

    // ------------------------------------------------------------------ encounters

    @Test
    void aReallyPlayedRunEndsAtSevenWinsOrThreeLossesAndCountsEveryResultOnce() {
        Run run = draftedRun(21);
        Random random = new Random(21);
        int number = 1;
        JsonNode view = view(run).body();
        while (view.get("status").asString().equals("ENCOUNTERS")) {
            assertThat(number).isLessThanOrEqualTo(9);
            int wins = view.get("wins").asInt();
            assertThat(view.get("nextEncounter").get("encounterNumber").asInt()).isEqualTo(number);
            Player player = openEncounter(run, number);
            JsonNode during = view(run).body();
            assertThat(during.get("openEncounter").asInt()).isEqualTo(number);
            assertThat(during.get("nextEncounter").isNull()).isTrue();
            JsonNode open = during.get("encounters").get(number - 1);
            assertThat(open.get("difficulty").asString()).isEqualTo(difficulty(wins));
            assertThat(open.get("personality").isNull()).as("hidden while the match runs").isTrue();
            assertThat(open.get("cpuDeck").isNull()).isTrue();
            assertThat(open.get("strategy").isNull()).isTrue();
            assertThat(open.get("outcome").isNull()).isTrue();
            assertThat(open.toString()).doesNotContain("cpu2-");

            JsonNode end = playToTheEnd(player, random, run);
            boolean won = "PLAYER_ONE".equals(end.get("winner").asString());
            view = view(run).body();
            JsonNode finished = view.get("encounters").get(number - 1);
            assertThat(finished.get("outcome").asString()).isEqualTo(won ? "WIN" : "LOSS");
            assertThat(finished.get("personality").asString()).isNotBlank();
            assertThat(finished.get("cpuDeck").get("id").asString()).isNotBlank();
            assertThat(finished.get("yourDuelWins").asInt()).isEqualTo(won ? 3 : end.get("score").get("yourDuelWins").asInt());
            assertThat(view.get("wins").asInt() + view.get("losses").asInt()).isEqualTo(number);
            assertThat(open(run, number).status()).as("a finished encounter is never reopened").isEqualTo(409);
            number++;
        }
        assertThat(view.get("status").asString()).isEqualTo("COMPLETE");
        int wins = view.get("wins").asInt();
        int losses = view.get("losses").asInt();
        assertThat(wins == 7 || losses == 3).isTrue();
        assertThat(view.get("endReason").asString()).isEqualTo(wins == 7 ? "SEVEN_WINS" : "THREE_LOSSES");
        assertThat(view.get("completedAt").isNull()).isFalse();
        assertOpponentRules(encounterRows(run));
        Response after = open(run, Math.min(number, 9));
        assertThat(after.status()).isEqualTo(409);
        assertThat(after.body().get("code").asString()).isEqualTo("arena-finished");
        assertThat(post(run, "abandon", Map.of("confirm", true)).body().get("code").asString()).isEqualTo("arena-finished");
        assertThat(jdbc.queryForObject("SELECT count(*) FROM matches WHERE arena_run_id = ?", Long.class, run.id()))
                .isEqualTo(number - 1L);
    }

    @Test
    void theControlledRecordsEndExactlyAtTheLimits() {
        expectRun("WWWWWWW", 7, 0, "SEVEN_WINS", List.of("easy", "easy", "normal", "normal", "hard", "hard", "expert"));
        expectRun("LLL", 0, 3, "THREE_LOSSES", List.of("easy", "easy", "easy"));
        expectRun("LLWWWWWWW", 7, 2, "SEVEN_WINS",
                List.of("easy", "easy", "easy", "easy", "normal", "normal", "hard", "hard", "expert"));
        expectRun("WWWWWWLLL", 6, 3, "THREE_LOSSES",
                List.of("easy", "easy", "normal", "normal", "hard", "hard", "expert", "expert", "expert"));
        expectRun("WLWLWW", 4, 2, null, List.of("easy", "easy", "easy", "normal", "normal", "normal"));
    }

    private void expectRun(String outcomes, int wins, int losses, String endReason, List<String> difficulties) {
        Run run = draftedRun(outcomes.hashCode());
        for (int i = 0; i < outcomes.length(); i++) {
            Player player = openEncounter(run, i + 1);
            finishWith(player.matchId(), outcomes.charAt(i) == 'W');
            // The completion is recorded once: a repeated notification changes nothing.
            transactions.executeWithoutResult(status -> results.matchCompleted(
                    matches.findByIdForUpdate(player.matchId()).orElseThrow()));
        }
        JsonNode view = view(run).body();
        assertThat(view.get("wins").asInt()).as(outcomes).isEqualTo(wins);
        assertThat(view.get("losses").asInt()).as(outcomes).isEqualTo(losses);
        assertThat(view.get("status").asString()).isEqualTo(endReason == null ? "ENCOUNTERS" : "COMPLETE");
        assertThat(view.get("endReason").isNull() ? null : view.get("endReason").asString()).isEqualTo(endReason);
        List<Map<String, Object>> rows = encounterRows(run);
        assertThat(rows.stream().map(r -> (String) r.get("difficulty")).toList()).isEqualTo(difficulties);
        assertOpponentRules(rows);
        if (endReason != null) {
            assertThat(view.get("nextEncounter").isNull()).isTrue();
            assertThat(open(run, Math.min(outcomes.length() + 1, 9)).body().get("code").asString())
                    .isEqualTo("arena-finished");
        } else {
            assertThat(view.get("nextEncounter").get("difficulty").asString()).isEqualTo(difficulty(wins));
        }
    }

    private static void assertOpponentRules(List<Map<String, Object>> rows) {
        Set<Object> decks = new HashSet<>();
        Object previous = null;
        for (Map<String, Object> row : rows) {
            assertThat(decks.add(row.get("cpu_deck_id"))).as("CPU deck %s repeated", row.get("cpu_deck_id")).isTrue();
            assertThat(row.get("personality")).isNotEqualTo(previous);
            assertThat(row.get("strategy")).isEqualTo("cpu2-" + row.get("difficulty") + "-" + row.get("personality"));
            assertThat(row.get("difficulty")).isEqualTo(difficulty((Integer) row.get("wins_before")));
            previous = row.get("personality");
        }
    }

    private static String difficulty(int winsBefore) {
        return winsBefore <= 1 ? "easy" : winsBefore <= 3 ? "normal" : winsBefore <= 5 ? "hard" : "expert";
    }

    @Test
    void theEncounterMatchPinsTheRunDeckAndTheDrawnCpu() {
        Run run = draftedRun(5);
        JsonNode deck = view(run).body().get("deck");
        Player player = openEncounter(run, 1);
        Map<String, Object> encounter = encounterRows(run).getFirst();
        Map<String, Object> cpu = jdbc.queryForMap("SELECT cpu_strategy, cpu_deck_id, cpu_deck_randomized,"
                + " cpu_personality_randomized FROM match_participants WHERE match_id = ? AND seat = 'PLAYER_TWO'",
                player.matchId());
        assertThat(cpu.get("cpu_strategy")).isEqualTo(encounter.get("strategy"));
        assertThat(cpu.get("cpu_deck_id")).isEqualTo(encounter.get("cpu_deck_id"));
        assertThat(cpu.get("cpu_deck_randomized")).isEqualTo(true);
        assertThat(cpu.get("cpu_personality_randomized")).isEqualTo(true);
        assertThat(jdbc.queryForList("SELECT jsonb_array_elements_text(deck_snapshot -> 'characterIds')"
                + " FROM match_participants WHERE match_id = ? AND seat = 'PLAYER_ONE'", String.class, player.matchId()))
                .isEqualTo(texts(deck.get("characterIds")));
        Map<String, Object> match = jdbc.queryForMap("SELECT mode, development, ruleset_version, arena_encounter_number"
                + " FROM matches WHERE id = ?", player.matchId());
        assertThat(match).containsEntry("mode", "QUICK_DUEL").containsEntry("development", true)
                .containsEntry("ruleset_version", PACK).containsEntry("arena_encounter_number", 1);
        JsonNode matchView = api.view(player).body();
        assertThat(matchView.get("arena").get("encounterNumber").asInt()).isEqualTo(1);
        assertThat(matchView.get("opponent").get("cpu").get("difficulty").asString()).isEqualTo("easy");
        assertThat(matchView.toString()).doesNotContain((String) encounter.get("cpu_deck_id"))
                .doesNotContain((String) encounter.get("strategy"));
    }

    @Test
    void anOpenEncounterIsResumedNeverDuplicated() throws Exception {
        Run run = draftedRun(8);
        // A lost response: the token was never used, so a retry re-issues it for the same match.
        Player lost = openEncounter(run, 1);
        Player retried = openEncounter(run, 1);
        assertThat(retried.matchId()).isEqualTo(lost.matchId());
        assertThat(api.view(lost).status()).isEqualTo(404);
        assertThat(api.view(retried).status()).isEqualTo(200);
        Response inProgress = open(run, 1);
        assertThat(inProgress.status()).isEqualTo(409);
        assertThat(inProgress.body().get("code").asString()).isEqualTo("encounter-in-progress");
        assertThat(open(run, 2).body().get("code").asString()).isEqualTo("stale-position");
        assertThat(view(run).body().get("openEncounter").asInt()).isEqualTo(1);
        finishWith(retried.matchId(), true);

        List<Response> simultaneous = concurrently(6, i -> open(run, 2));
        assertThat(simultaneous).anyMatch(r -> r.status() == 200);
        Set<String> matchIds = new HashSet<>();
        simultaneous.stream().filter(r -> r.status() == 200).forEach(r -> matchIds.add(r.body().get("matchId").asString()));
        simultaneous.stream().filter(r -> r.status() != 200)
                .forEach(r -> assertThat(r.body().get("code").asString()).isIn("encounter-in-progress", "concurrent-update"));
        assertThat(matchIds).hasSize(1);
        assertThat(jdbc.queryForObject("SELECT count(*) FROM arena_encounters WHERE run_id = ?", Long.class, run.id()))
                .isEqualTo(2);
        assertThat(jdbc.queryForObject("SELECT count(*) FROM matches WHERE arena_run_id = ?", Long.class, run.id()))
                .isEqualTo(2);
    }

    // ------------------------------------------------------------------ abandonment

    @Test
    void abandoningNeedsConfirmationAndKeepsTheHistory() {
        Run drafting = newRun();
        Response unconfirmed = post(drafting, "abandon", Map.of("confirm", false));
        assertThat(unconfirmed.status()).isEqualTo(422);
        assertThat(unconfirmed.body().get("code").asString()).isEqualTo("abandon-unconfirmed");
        assertThat(view(drafting).body().get("status").asString()).isEqualTo("CHARACTER_DRAFT");
        Response abandoned = post(drafting, "abandon", Map.of("confirm", true));
        assertThat(abandoned.status()).isEqualTo(200);
        assertThat(abandoned.body().get("status").asString()).isEqualTo("ABANDONED");
        assertThat(abandoned.body().get("endReason").asString()).isEqualTo("ABANDONED");
        assertThat(abandoned.body().get("deck").get("complete").asBoolean()).isFalse();
        assertThat(abandoned.body().get("draft").isNull()).isTrue();
        assertThat(post(drafting, "abandon", Map.of("confirm", true)).status()).as("idempotent").isEqualTo(200);
        String offered = texts(abandoned.body().get("deck").get("characterIds")).stream().findFirst().orElse("x");
        assertThat(post(drafting, "character-picks", Map.of("pickNumber", 1, "characterId", offered)).body()
                .get("code").asString()).isEqualTo("arena-finished");

        Run playing = draftedRun(13);
        Player first = openEncounter(playing, 1);
        finishWith(first.matchId(), false);
        Player second = openEncounter(playing, 2);
        assertThat(api.view(second).status()).isEqualTo(200);
        JsonNode ended = post(playing, "abandon", Map.of("confirm", true)).body();
        assertThat(ended.get("status").asString()).isEqualTo("ABANDONED");
        assertThat(ended.get("wins").asInt()).isZero();
        assertThat(ended.get("losses").asInt()).as("an abandoned encounter is never a loss").isEqualTo(1);
        assertThat(ended.get("encounters").get(1).get("outcome").asString()).isEqualTo("ABANDONED");
        assertThat(ended.get("openEncounter").isNull()).isTrue();
        assertThat(api.view(second).status()).as("the open encounter's key is revoked").isEqualTo(404);
        assertThat(open(playing, 3).body().get("code").asString()).isEqualTo("arena-finished");
        // Even if that match were completed later, the run would not change.
        finishWith(second.matchId(), true);
        JsonNode after = view(playing).body();
        assertThat(after.get("wins").asInt()).isZero();
        assertThat(after.get("encounters").get(1).get("outcome").asString()).isEqualTo("ABANDONED");
        assertThat(after.get("deck").get("complete").asBoolean()).as("the deck stays for copying").isTrue();
    }

    // ------------------------------------------------------------------ statistics

    @Test
    void arenaEncountersNeverReachTheStatistics() {
        Run run = draftedRun(3);
        Player player = openEncounter(run, 1);
        finishWith(player.matchId(), true);
        assertThat(jdbc.queryForObject("SELECT count(*) FROM statistics_matches WHERE id = ?", Long.class,
                player.matchId())).isZero();
        assertThat(jdbc.queryForObject("SELECT count(*) FROM statistics_sets WHERE match_id = ?", Long.class,
                player.matchId())).isZero();
        assertThat(jdbc.queryForObject("SELECT count(*) FROM statistics_duels WHERE match_id = ?", Long.class,
                player.matchId())).isZero();
        post(run, "abandon", Map.of("confirm", true));
        assertThat(jdbc.queryForObject("SELECT count(*) FROM statistics_arena_runs WHERE id = ?", Long.class, run.id()))
                .as("a development run").isZero();
        assertThat(jdbc.queryForObject("SELECT count(*) FROM statistics_matches WHERE arena_run_id IS NOT NULL OR development",
                Long.class)).isZero();
    }

    @Test
    void ordinaryMatchViewsHaveNoArenaLink() {
        Player player = api.createQuickDuel();
        assertThat(api.view(player).body().get("arena").isNull()).isTrue();
    }

    // ------------------------------------------------------------------ plumbing

    private interface Indexed<T> {
        T call(int index);
    }

    private static <T> List<T> concurrently(int count, Indexed<T> task) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(count);
        try {
            CountDownLatch start = new CountDownLatch(1);
            List<Future<T>> futures = new ArrayList<>();
            for (int i = 0; i < count; i++) {
                int index = i;
                Callable<T> call = () -> {
                    start.await();
                    return task.call(index);
                };
                futures.add(pool.submit(call));
            }
            start.countDown();
            List<T> results = new ArrayList<>();
            for (Future<T> future : futures) {
                results.add(future.get());
            }
            return results;
        } finally {
            pool.shutdownNow();
        }
    }
}
