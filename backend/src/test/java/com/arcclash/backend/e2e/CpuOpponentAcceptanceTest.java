package com.arcclash.backend.e2e;

import com.arcclash.backend.TestcontainersConfiguration;
import com.arcclash.backend.e2e.HttpApiClient.Command;
import com.arcclash.backend.e2e.HttpApiClient.Player;
import com.arcclash.backend.e2e.HttpApiClient.Response;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.match.repository.MatchDraftOfferRepository;
import com.arcclash.backend.match.repository.MatchDraftPickRepository;
import com.arcclash.backend.match.repository.MatchDuelRepository;
import com.arcclash.backend.match.repository.MatchDuelSubmissionRepository;
import com.arcclash.backend.match.repository.MatchEventOfferRepository;
import com.arcclash.backend.match.repository.MatchMagicSelectionRepository;
import com.arcclash.backend.match.repository.MatchRepository;
import com.arcclash.backend.match.repository.MatchSetRepository;
import com.arcclash.backend.match.service.MatchInvariants;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * E7 over real HTTP and PostgreSQL with the complete development collection (dev-e5-wave4): the CPU
 * opponent options, creation with a difficulty, personality and CPU deck (chosen or random), what is
 * pinned, retries, refusals, complete matches for every difficulty, and what the view may show.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "arcclash.development-content.enabled=true")
@Import(TestcontainersConfiguration.class)
class CpuOpponentAcceptanceTest {
    static final String PACK = "dev-e5-wave4";
    private static final PlayerSide CPU = PlayerSide.PLAYER_TWO;

    @LocalServerPort
    private int port;
    @Autowired
    private MatchRepository matches;
    @Autowired
    private MatchSetRepository sets;
    @Autowired
    private MatchDraftOfferRepository offers;
    @Autowired
    private MatchDraftPickRepository picks;
    @Autowired
    private MatchMagicSelectionRepository magic;
    @Autowired
    private MatchEventOfferRepository eventOffers;
    @Autowired
    private MatchDuelRepository duels;
    @Autowired
    private MatchDuelSubmissionRepository submissions;
    @Autowired
    private JdbcTemplate jdbc;

    private HttpApiClient api;
    private MatchInvariants invariants;
    private static JsonNode cpuDecks;

    @BeforeEach
    void setUp() throws IOException {
        api = new HttpApiClient(port);
        invariants = new MatchInvariants(matches, sets, offers, picks, magic, eventOffers, duels, submissions);
        if (cpuDecks == null) {
            try (InputStream in = getClass().getResourceAsStream("/content/development/" + PACK + "/cpu-decks.json")) {
                cpuDecks = JsonMapper.builder().build().readTree(new String(in.readAllBytes(), StandardCharsets.UTF_8));
            }
        }
    }

    private static JsonNode deck(String id) {
        for (JsonNode deck : cpuDecks.get("decks")) {
            if (deck.get("id").asString().equals(id)) {
                return deck;
            }
        }
        throw new AssertionError(id);
    }

    private static List<String> texts(JsonNode array) {
        List<String> values = new ArrayList<>();
        array.forEach(v -> values.add(v.asString()));
        return values;
    }

    private Response create(String pack, Map<String, Object> cpu, String key) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("mode", "QUICK_DUEL");
        if (pack != null) {
            body.put("developmentPack", pack);
        }
        if (cpu != null) {
            body.put("cpu", cpu);
        }
        return api.send("POST", "/api/matches", null, body, key == null ? Map.of() : Map.of("Idempotency-Key", key));
    }

    private static Map<String, Object> cpu(String difficulty, String personality, String deck) {
        Map<String, Object> cpu = new LinkedHashMap<>();
        cpu.put("difficulty", difficulty);
        if (personality != null) {
            cpu.put("personality", personality);
        }
        if (deck != null) {
            cpu.put("deck", deck);
        }
        return cpu;
    }

    private static Player player(Response response) {
        assertThat(response.status()).as(response.raw()).isIn(200, 201);
        return new Player(UUID.fromString(response.body().get("matchId").asString()),
                response.body().get("participantToken").asString());
    }

    private Map<String, Object> cpuRow(UUID matchId) {
        return jdbc.queryForMap("SELECT cpu_strategy, cpu_deck_id, cpu_deck_randomized, cpu_personality_randomized"
                + " FROM match_participants WHERE match_id = ? AND seat = 'PLAYER_TWO'", matchId);
    }

    private List<String> snapshotIds(UUID matchId, String field) {
        return jdbc.queryForList("SELECT jsonb_array_elements_text(deck_snapshot -> '" + field
                + "') FROM match_participants WHERE match_id = ? AND seat = 'PLAYER_TWO'", String.class, matchId);
    }

    private List<String> humanDeck;

    private List<String> humanDeck() {
        if (humanDeck != null) {
            return humanDeck;
        }
        for (JsonNode pack : api.send("GET", "/api/development/content", null, null, Map.of()).body().get("packs")) {
            if (pack.get("id").asString().equals(PACK)) {
                humanDeck = texts(pack.get("deck").get("characterIds"));
                return humanDeck;
            }
        }
        throw new AssertionError(PACK);
    }

    private long matchCount() {
        return jdbc.queryForObject("SELECT COUNT(*) FROM matches", Long.class);
    }

    @Test
    void theContentListsTheOpponentOptionsWithoutAnyCpuDeckCardList() {
        Response response = api.send("GET", "/api/development/content", null, null, Map.of());
        assertThat(response.status()).isEqualTo(200);
        JsonNode wave4 = null;
        for (JsonNode pack : response.body().get("packs")) {
            if (pack.get("id").asString().equals(PACK)) {
                wave4 = pack;
            } else {
                assertThat(pack.has("cpu")).as("only packs with CPU decks offer CPU options").isFalse();
            }
        }
        JsonNode options = wave4.get("cpu");
        assertThat(options.get("difficulties").valueStream().map(d -> d.get("id").asString()).toList())
                .containsExactly("beginner", "easy", "normal", "hard", "expert");
        assertThat(options.get("personalities")).hasSize(6);
        assertThat(options.get("decks")).hasSize(24);
        Map<String, Integer> primary = new LinkedHashMap<>();
        for (JsonNode deck : options.get("decks")) {
            assertThat(deck.has("characterIds")).isFalse();
            assertThat(deck.has("magicIds")).isFalse();
            assertThat(deck.get("theme").asString()).isNotBlank();
            deck.get("primaryFactions").forEach(f -> primary.merge(f.asString(), 1, Integer::sum));
        }
        assertThat(primary).hasSize(12).allSatisfy((faction, count) -> assertThat(count).as(faction).isEqualTo(4));
    }

    @Test
    void everyDifficultyPlaysACompleteMatchWithItsPinnedStrategyAndDeck() {
        List<String> difficulties = List.of("beginner", "easy", "normal", "hard", "expert");
        List<String> personalities = List.of("aggressive", "defensive", "tactical", "combo", "gambler");
        List<String> decks = List.of("cpu-ninja-pirate", "cpu-knight-mage", "cpu-demon-undead", "cpu-beast-dragon",
                "cpu-celestial-spirit");
        for (int i = 0; i < difficulties.size(); i++) {
            Player player = player(create(PACK, cpu(difficulties.get(i), personalities.get(i), decks.get(i)), null));
            Map<String, Object> row = cpuRow(player.matchId());
            assertThat(row.get("cpu_strategy")).isEqualTo("cpu2-" + difficulties.get(i) + "-" + personalities.get(i));
            assertThat(row.get("cpu_deck_id")).isEqualTo(decks.get(i));
            assertThat(row.get("cpu_deck_randomized")).isEqualTo(false);
            assertThat(snapshotIds(player.matchId(), "characterIds")).isEqualTo(texts(deck(decks.get(i)).get("characterIds")));
            assertThat(snapshotIds(player.matchId(), "magicIds")).isEqualTo(texts(deck(decks.get(i)).get("magicIds")));

            List<String> deckCharacters = texts(deck(decks.get(i)).get("characterIds"));
            JsonNode view = playToTheEnd(player, new Random(70 + i), deckCharacters);
            JsonNode opponent = view.get("opponent").get("cpu");
            assertThat(opponent.get("difficulty").asString()).isEqualTo(difficulties.get(i));
            assertThat(opponent.get("personality").asString()).isEqualTo(personalities.get(i));
            assertThat(opponent.get("deck").get("id").asString()).isEqualTo(decks.get(i));
            assertThat(opponent.get("deck").has("characterIds")).isFalse();
            assertThat(picks.findAll().stream().filter(p -> p.getMatchId().equals(player.matchId())
                    && p.getPlayerSide() == CPU)).allSatisfy(p -> assertThat(deckCharacters).contains(p.getCharacterId()));
            invariants.assertConsistent(player.matchId());
        }
    }

    /** Plays random legal commands to the end, checking at every step that no unrevealed CPU card shows. */
    private JsonNode playToTheEnd(Player player, Random random, List<String> cpuCharacters) {
        JsonNode view = api.view(player).body();
        int guard = 0;
        while (!"NOTHING".equals(view.get("awaiting").asString())) {
            assertThat(guard++).isLessThan(200);
            assertOnlyRevealedCpuCards(player, cpuCharacters);
            Command command = ExpansionDevelopmentAcceptanceTest.nextCommand(view, random);
            Response response = api.command(player, command.action(), command.body());
            assertThat(response.status()).as(command + " -> " + response.raw()).isEqualTo(200);
            view = response.body();
        }
        assertThat(view.get("status").asString()).isEqualTo("MATCH_COMPLETE");
        return view;
    }

    private void assertOnlyRevealedCpuCards(Player player, List<String> cpuCharacters) {
        Set<String> revealed = new HashSet<>();
        submissions.findAllByMatchId(player.matchId()).stream()
                .filter(s -> s.getPlayerSide() == CPU)
                .filter(s -> duels.findById(s.getDuelId()).orElseThrow().isResolved())
                .forEach(s -> revealed.add(s.getCharacterId()));
        JsonNode body = api.view(player).body();
        // The human plays the pack's ready-made deck, which shares cards with some CPU decks: the
        // human's own cards may appear anywhere in its view, the CPU's only once revealed.
        Set<String> own = new HashSet<>(humanDeck());
        String raw = body.toString();
        for (String id : cpuCharacters) {
            if (!revealed.contains(id) && !own.contains(id)) {
                int at = raw.indexOf("\"" + id + "\"");
                assertThat(at).as("unrevealed CPU card %s near %s", id,
                        at < 0 ? "" : raw.substring(Math.max(0, at - 300), Math.min(raw.length(), at + 60))).isNegative();
            }
        }
    }

    @Test
    void aRandomPersonalityAndDeckArePinnedAndStayHiddenUntilTheMatchIsOver() {
        Player player = player(create(PACK, cpu("normal", "random", "random"), null));
        Map<String, Object> row = cpuRow(player.matchId());
        assertThat(row.get("cpu_deck_randomized")).isEqualTo(true);
        assertThat(row.get("cpu_personality_randomized")).isEqualTo(true);
        String deckId = (String) row.get("cpu_deck_id");
        String strategy = (String) row.get("cpu_strategy");
        assertThat(strategy).startsWith("cpu2-normal-");

        JsonNode hidden = api.view(player).body().get("opponent").get("cpu");
        assertThat(hidden.get("difficulty").asString()).isEqualTo("normal");
        assertThat(hidden.get("personality").isNull()).isTrue();
        assertThat(hidden.get("strategy").isNull()).isTrue();
        assertThat(hidden.get("deck").isNull()).isTrue();
        assertThat(hidden.get("personalityRandomized").asBoolean()).isTrue();
        assertThat(api.view(player).raw()).doesNotContain(deckId).doesNotContain(strategy);

        JsonNode end = playToTheEnd(player, new Random(7), texts(deck(deckId).get("characterIds")));
        JsonNode shown = end.get("opponent").get("cpu");
        assertThat(shown.get("strategy").asString()).isEqualTo(strategy);
        assertThat(shown.get("deck").get("id").asString()).isEqualTo(deckId);
        assertThat(shown.get("deck").get("name").asString()).isEqualTo(deck(deckId).get("name").asString());
    }

    @Test
    void aRetryReplaysOnlyTheSameOptionsAndRefusalsCreateNothing() {
        String key = UUID.randomUUID().toString() + "-e7";
        Player first = player(create(PACK, cpu("hard", "random", "cpu-mage-spirit"), key));
        Response replay = create(PACK, cpu("hard", "random", "cpu-mage-spirit"), key);
        assertThat(replay.status()).as(replay.raw()).isEqualTo(200);
        assertThat(replay.body().get("matchId").asString()).isEqualTo(first.matchId().toString());
        for (Map<String, Object> other : List.of(cpu("expert", "random", "cpu-mage-spirit"),
                cpu("hard", "tactical", "cpu-mage-spirit"), cpu("hard", "random", "random"))) {
            Response reused = create(PACK, other, key);
            assertThat(reused.status()).as(reused.raw()).isEqualTo(422);
            assertThat(reused.body().get("code").asString()).isEqualTo("idempotency-key-reused");
        }
        assertThat(create(PACK, null, key).body().get("code").asString()).isEqualTo("idempotency-key-reused");

        long before = matchCount();
        assertRefused(create(PACK, cpu("legendary", null, null), null), "cpu-option-unknown");
        assertRefused(create(PACK, cpu("easy", "berserker", null), null), "cpu-option-unknown");
        assertRefused(create(PACK, cpu("easy", null, "cpu-not-a-deck"), null), "cpu-option-unknown");
        assertRefused(create(null, cpu("easy", null, null), null), "cpu-options-unsupported");
        assertRefused(create("dev-e5-wave1", cpu("easy", null, null), null), "cpu-options-unsupported");
        Response blank = create(PACK, cpu("", null, null), null);
        assertThat(blank.status()).isEqualTo(400);
        assertThat(matchCount()).isEqualTo(before);
    }

    private static void assertRefused(Response response, String code) {
        assertThat(response.status()).as(response.raw()).isEqualTo(422);
        assertThat(response.body().get("code").asString()).isEqualTo(code);
    }

    /** The CPU's submissions of a match: duel number by set → "fighter stance magic at". */
    private Map<String, String> cpuSubmissions(UUID matchId) {
        Map<String, String> result = new LinkedHashMap<>();
        for (var duel : duels.findAllByMatchIdOrderBySetNumberAscDuelNumberAsc(matchId)) {
            List<String> rows = submissions.findAllByMatchId(matchId).stream()
                    .filter(s -> s.getDuelId().equals(duel.getId()) && s.getPlayerSide() == CPU)
                    .map(s -> s.getCharacterId() + " " + s.getStance() + " " + s.getMagicId() + " "
                            + s.getSubmittedAt().toInstant())
                    .toList();
            assertThat(rows).as("one CPU submission per duel").hasSize(1);
            result.put(duel.getSetNumber() + "/" + duel.getDuelNumber(), rows.getFirst());
        }
        return result;
    }

    /**
     * Specification 12.2 and E7-D6: the CPU commits when a duel opens, before the human can submit,
     * and nothing the human does before submitting (reloading the view, retrying the creation request,
     * which is refused once the token is in use) changes that commitment; resolution never rewrites it.
     */
    @Test
    void theCpuCommitsWhenEachDuelOpensAndReloadsOrRetriesNeverChangeIt() {
        String key = UUID.randomUUID().toString() + "-e7-commit";
        Map<String, Object> options = cpu("expert", "random", "random");
        Player player = player(create(PACK, options, key));
        Random random = new Random(11);
        JsonNode view = api.view(player).body();
        Map<String, String> committed = new LinkedHashMap<>();
        int duelsSeen = 0;
        int guard = 0;
        while (!"NOTHING".equals(view.get("awaiting").asString())) {
            assertThat(guard++).isLessThan(200);
            if ("YOUR_DUEL_SUBMISSION".equals(view.get("awaiting").asString())) {
                String current = view.get("setNumber").asInt() + "/" + view.get("duelNumber").asInt();
                Map<String, String> before = cpuSubmissions(player.matchId());
                assertThat(before).as("the CPU has committed duel %s already", current).containsKey(current);
                api.view(player);
                api.view(player);
                // The token is in use, so a creation retry is refused and never reaches the match.
                Response retry = create(PACK, options, key);
                assertThat(retry.status()).as(retry.raw()).isEqualTo(409);
                assertThat(retry.body().get("code").asString()).isEqualTo("creation-replay-expired");
                assertThat(cpuSubmissions(player.matchId())).isEqualTo(before);
                committed.putAll(before);
                duelsSeen++;
            }
            Command command = ExpansionDevelopmentAcceptanceTest.nextCommand(view, random);
            Response response = api.command(player, command.action(), command.body());
            assertThat(response.status()).as(command + " -> " + response.raw()).isEqualTo(200);
            view = response.body();
        }
        assertThat(duelsSeen).isGreaterThanOrEqualTo(3);
        // Every commitment seen before the human submitted is the one that was resolved.
        assertThat(cpuSubmissions(player.matchId())).containsAllEntriesOf(committed);
        submissions.findAllByMatchId(player.matchId()).stream().filter(s -> s.getPlayerSide() != CPU)
                .forEach(human -> assertThat(submissions.findAllByMatchId(player.matchId()).stream()
                        .filter(s -> s.getDuelId().equals(human.getDuelId()) && s.getPlayerSide() == CPU)
                        .findFirst().orElseThrow().getSubmittedAt()).isBeforeOrEqualTo(human.getSubmittedAt()));
    }

    @Test
    void withoutCpuOptionsADevelopmentMatchKeepsTheDevelopmentCpuAndShowsNoConfiguration() {
        Player player = player(create(PACK, null, null));
        Map<String, Object> row = cpuRow(player.matchId());
        assertThat(row.get("cpu_strategy")).isEqualTo("dev-basic-v3");
        assertThat(row.get("cpu_deck_id")).isNull();
        assertThat(api.view(player).body().get("opponent").has("cpu")).isFalse();
    }
}
