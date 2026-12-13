package com.arcclash.backend.e2e;

import com.arcclash.backend.TestcontainersConfiguration;
import com.arcclash.backend.e2e.HttpApiClient.Command;
import com.arcclash.backend.e2e.HttpApiClient.Player;
import com.arcclash.backend.e2e.HttpApiClient.Response;
import com.arcclash.backend.match.service.MatchInvariants;
import com.arcclash.backend.match.repository.MatchDraftOfferRepository;
import com.arcclash.backend.match.repository.MatchDraftPickRepository;
import com.arcclash.backend.match.repository.MatchDuelRepository;
import com.arcclash.backend.match.repository.MatchDuelSubmissionRepository;
import com.arcclash.backend.match.repository.MatchEventOfferRepository;
import com.arcclash.backend.match.repository.MatchMagicSelectionRepository;
import com.arcclash.backend.match.repository.MatchRepository;
import com.arcclash.backend.match.repository.MatchSetRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import tools.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * E8 Championship over real HTTP and PostgreSQL (expansion specification 13.2): best of three sets,
 * each a Quick Duel set with a fresh draft, a fresh choice of two magic, a fresh random duel-1 event
 * and a fresh tie-priority marker, while both decks, the ruleset and the CPU configuration stay pinned
 * for the whole match. Covers 2-0 and 2-1 results for both seats, every CPU difficulty, random CPU
 * configurations, custom decks, retries and concurrency at set boundaries, reloads, hidden
 * information and the statistics views.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "arcclash.development-content.enabled=true")
@Import(TestcontainersConfiguration.class)
class ChampionshipAcceptanceTest {
    static final String PACK = "dev-e5-wave4";
    private static final String HUMAN = "PLAYER_ONE";
    private static final String CPU = "PLAYER_TWO";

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

    @BeforeEach
    void setUp() {
        api = new HttpApiClient(port);
        invariants = new MatchInvariants(matches, sets, offers, picks, magic, eventOffers, duels, submissions);
    }

    // ------------------------------------------------------------------------------- creation

    private Response create(String pack, Map<String, Object> cpu, Map<String, List<String>> deck, String key) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("mode", "CHAMPIONSHIP");
        if (pack != null) {
            body.put("developmentPack", pack);
        }
        if (deck != null) {
            body.put("deck", deck);
        }
        if (cpu != null) {
            body.put("cpu", cpu);
        }
        return api.send("POST", "/api/matches", null, body, key == null ? Map.of() : Map.of("Idempotency-Key", key));
    }

    private static Map<String, Object> cpu(String difficulty, String personality, String deck) {
        Map<String, Object> cpu = new LinkedHashMap<>();
        cpu.put("difficulty", difficulty);
        cpu.put("personality", personality);
        cpu.put("deck", deck);
        return cpu;
    }

    private static Player player(Response response) {
        assertThat(response.status()).as(response.raw()).isIn(200, 201);
        return new Player(UUID.fromString(response.body().get("matchId").asString()),
                response.body().get("participantToken").asString());
    }

    // ------------------------------------------------------------------------------- the human

    enum Intent { WIN, LOSE }

    /** No intent: random legal commands in every set. */
    private static final List<Intent> RANDOM_PLAY = java.util.Collections.singletonList(null);

    private static int total(JsonNode card) {
        return card.get("attack").asInt() + card.get("defense").asInt() + card.get("speed").asInt();
    }

    /** The stance of the card's highest stat (to win) or its lowest (to lose). */
    private static String stance(JsonNode card, Intent intent) {
        Map<String, Integer> stats = new LinkedHashMap<>();
        stats.put("ATTACK", card.get("attack").asInt());
        stats.put("DEFENSE", card.get("defense").asInt());
        stats.put("SPEED", card.get("speed").asInt());
        Comparator<Map.Entry<String, Integer>> order = Map.Entry.comparingByValue();
        return (intent == Intent.WIN ? stats.entrySet().stream().max(order) : stats.entrySet().stream().min(order))
                .orElseThrow().getKey();
    }

    /**
     * A deliberate player: to win a set it drafts and plays its strongest fighters in their best stance;
     * to lose, its weakest in their worst stance, without magic. Only its own view is used.
     */
    private static Command deliberate(JsonNode view, Intent intent, Random random) {
        int set = view.get("setNumber").asInt();
        Comparator<JsonNode> strength = Comparator.comparingInt(ChampionshipAcceptanceTest::total);
        if (intent == Intent.LOSE) {
            strength = strength.reversed();
        }
        switch (view.get("awaiting").asString()) {
            case "YOUR_DRAFT_PICK" -> {
                List<JsonNode> offer = new ArrayList<>();
                view.get("draft").get("currentOffer").forEach(offer::add);
                return new Command("draft-picks", Map.of("setNumber", set, "pickNumber",
                        view.get("draft").get("pickNumber").asInt(),
                        "characterId", offer.stream().max(strength).orElseThrow().get("id").asString()));
            }
            case "YOUR_DUEL_SUBMISSION" -> {
                List<JsonNode> remaining = new ArrayList<>();
                view.get("roster").forEach(entry -> {
                    if (!entry.get("played").asBoolean()) {
                        remaining.add(entry.get("character"));
                    }
                });
                JsonNode fighter = remaining.stream().max(strength).orElseThrow();
                Map<String, Object> body = new LinkedHashMap<>();
                body.put("setNumber", set);
                body.put("duelNumber", view.get("duelNumber").asInt());
                body.put("characterId", fighter.get("id").asString());
                body.put("stance", stance(fighter, intent));
                return new Command("duel-submissions", body);
            }
            default -> {
                return HttpApiClient.nextCommand(view, random);
            }
        }
    }

    /** What a played Championship looked like from the human's seat. */
    record Played(JsonNode last, List<String> setWinners, List<JsonNode> viewsAtSetStart) {
    }

    /**
     * Plays a Championship to the end with one intent per set (the last intent repeats), checking at
     * every step the invariants, the hidden-information boundary and the set boundaries.
     */
    private Played play(Player player, List<Intent> intents, Random random) {
        JsonNode view = api.view(player).body();
        List<JsonNode> setStarts = new ArrayList<>(List.of(view));
        int guard = 0;
        while (!"NOTHING".equals(view.get("awaiting").asString())) {
            assertThat(guard++).isLessThan(400);
            if ("V3".equals(view.get("contract").asString())) { // Standard: both seats play the same starter deck
                assertOnlyRevealedCpuCards(player, view);
            }
            int set = view.get("setNumber").asInt();
            Intent intent = intents.get(Math.min(set, intents.size()) - 1);
            Command command = intent != null ? deliberate(view, intent, random) : randomCommand(view, random);
            JsonNode next = send(player, command);
            if (next.get("setNumber").asInt() != set) {
                assertFreshSet(player, view, next);
                setStarts.add(next);
            }
            view = next;
            invariants.assertConsistent(player.matchId());
        }
        assertThat(view.get("status").asString()).isEqualTo("MATCH_COMPLETE");
        List<String> winners = new ArrayList<>();
        view.get("sets").forEach(s -> winners.add(s.get("winner").asString()));
        return new Played(view, winners, setStarts);
    }

    /** The first view of a new set: everything per set starts again; the set score carries on. */
    private void assertFreshSet(Player player, JsonNode before, JsonNode after) {
        int previous = before.get("setNumber").asInt();
        int set = after.get("setNumber").asInt();
        assertThat(set).isEqualTo(previous + 1);
        assertThat(after.get("status").asString()).isEqualTo("DRAFTING");
        assertThat(after.get("awaiting").asString()).isEqualTo("YOUR_DRAFT_PICK");
        assertThat(after.get("draft").get("pickNumber").asInt()).isEqualTo(1);
        assertThat(after.get("draft").get("currentOffer")).hasSize(3);
        assertThat(after.get("roster")).as("fresh roster").isEmpty();
        assertThat(after.get("magic").get("selected")).as("magic is chosen again").isEmpty();
        assertThat(after.get("duelNumber").isNull()).as("no duel of the new set yet").isTrue();
        assertThat(after.get("activeEvent").isNull()).as("no event of the new set yet").isTrue();
        assertThat(after.get("score").get("yourDuelWins").asInt()).isZero();
        assertThat(after.get("score").get("opponentDuelWins").asInt()).isZero();
        assertThat(after.get("opponent").get("revealedFighters")).as("opponent's set history resets").isEmpty();
        assertThat(after.get("opponent").get("revealedMagic")).isEmpty();
        assertThat(after.get("opponent").get("fightersRemaining").asInt()).isEqualTo(5);
        assertThat(after.path("magicChecks").isMissingNode() || after.get("magicChecks").isEmpty()).isTrue();
        if (after.has("synergyPreview")) {
            assertThat(after.get("synergyPreview").get("factions")).as("no roster synergies yet").isEmpty();
        }
        // The set score carries over; the completed set is listed with its winner.
        JsonNode completed = after.get("sets").get(previous - 1);
        assertThat(completed.get("setNumber").asInt()).isEqualTo(previous);
        assertThat(completed.get("winner").isNull()).isFalse();
        assertThat(Math.max(completed.get("yourDuelWins").asInt(), completed.get("opponentDuelWins").asInt()))
                .isEqualTo(3);
        int yourSets = 0;
        int theirSets = 0;
        for (JsonNode s : after.get("sets")) {
            if (HUMAN.equals(s.get("winner").asString())) {
                yourSets++;
            } else if (CPU.equals(s.get("winner").asString())) {
                theirSets++;
            }
        }
        assertThat(after.get("score").get("yourSetWins").asInt()).isEqualTo(yourSets);
        assertThat(after.get("score").get("opponentSetWins").asInt()).isEqualTo(theirSets);
        assertThat(Math.max(yourSets, theirSets)).as("no set starts after two set wins").isLessThan(2);
        JsonNode current = after.get("sets").get(set - 1);
        assertThat(current.get("winner").isNull()).isTrue();
        assertThat(current.get("yourDuelWins").asInt() + current.get("opponentDuelWins").asInt()).isZero();
        // The CPU drafted the whole new set from its own pinned deck; the human has one fresh offer.
        assertThat(rows("SELECT character_id FROM match_draft_picks WHERE match_id = ? AND set_number = ?"
                + " AND player_side = 'PLAYER_TWO'", player.matchId(), set)).hasSize(5);
        assertThat(rows("SELECT character_id FROM match_draft_offers WHERE match_id = ? AND set_number = ?"
                + " AND player_side = 'PLAYER_ONE'", player.matchId(), set)).hasSize(3);
        // A new tie-priority marker is stored for the new set.
        assertThat(rows("SELECT initial_priority_holder FROM match_sets WHERE match_id = ? AND set_number = ?",
                player.matchId(), set)).hasSize(1);
    }

    /** No unrevealed CPU card (and no card of a CPU draft) appears anywhere in the human's view. */
    private void assertOnlyRevealedCpuCards(Player player, JsonNode view) {
        Set<String> revealed = new HashSet<>(rows("SELECT s.character_id FROM match_duel_submissions s JOIN match_duels d"
                + " ON d.id = s.duel_id WHERE s.match_id = ? AND s.player_side = 'PLAYER_TWO' AND d.winner_side IS NOT NULL",
                player.matchId()));
        Set<String> own = new HashSet<>(rows("SELECT jsonb_array_elements_text(deck_snapshot -> 'characterIds')"
                + " FROM match_participants WHERE match_id = ? AND seat = 'PLAYER_ONE'", player.matchId()));
        String raw = view.toString();
        for (String id : rows("SELECT character_id FROM match_draft_picks WHERE match_id = ? AND player_side = 'PLAYER_TWO'",
                player.matchId())) {
            if (!revealed.contains(id) && !own.contains(id)) {
                assertThat(raw).as("unrevealed CPU pick %s", id).doesNotContain("\"" + id + "\"");
            }
        }
    }

    /** Sends a command that must succeed and returns the new view. */
    private JsonNode send(Player player, Command command) {
        Response response = api.command(player, command.action(), command.body());
        assertThat(response.status()).as(command + " -> " + response.raw()).isEqualTo(200);
        return response.body();
    }

    /** A random legal command (contract v3: magic only where the server's checks allow it). */
    private static Command randomCommand(JsonNode view, Random random) {
        return ExpansionDevelopmentAcceptanceTest.nextCommand(view, random);
    }

    private List<String> rows(String sql, Object... args) {
        return jdbc.queryForList(sql, String.class, args);
    }

    private String pinned(UUID matchId) {
        return String.join("|", rows("SELECT seat || ':' || coalesce(cpu_strategy, '-') || ':' || coalesce(cpu_deck_id, '-')"
                + " || ':' || cpu_deck_randomized || ':' || cpu_personality_randomized || ':' || md5(deck_snapshot::text)"
                + " FROM match_participants WHERE match_id = ? ORDER BY seat", matchId))
                + "|" + String.join("|", rows("SELECT mode || ':' || ruleset_version || ':' || coalesce(ruleset_hash, '-')"
                + " || ':' || development FROM matches WHERE id = ?", matchId));
    }

    // ---------------------------------------------------------------------------------- tests

    /**
     * 2-0 and 2-1 for the human and for the CPU. The server's random draws are not seeded, so each
     * result is played with a deliberate intent per set until it occurs (each attempt usually succeeds).
     */
    @Test
    void championshipsEndTwoNilOrTwoOneForEitherSeat() {
        Map<String, List<Intent>> targets = new LinkedHashMap<>();
        targets.put(HUMAN + "," + HUMAN, List.of(Intent.WIN, Intent.WIN));
        targets.put(HUMAN + "," + CPU + "," + HUMAN, List.of(Intent.WIN, Intent.LOSE, Intent.WIN));
        targets.put(CPU + "," + CPU, List.of(Intent.LOSE, Intent.LOSE));
        targets.put(CPU + "," + HUMAN + "," + CPU, List.of(Intent.LOSE, Intent.WIN, Intent.LOSE));
        Random random = new Random(8);
        for (Map.Entry<String, List<Intent>> target : targets.entrySet()) {
            Played reached = null;
            for (int attempt = 0; attempt < 20 && reached == null; attempt++) {
                Player player = player(create(PACK, cpu("beginner", "aggressive", "cpu-knight-mage"), null, null));
                String pinnedAtStart = pinned(player.matchId());
                Played played = play(player, target.getValue(), random);
                assertThat(pinned(player.matchId())).as("decks, ruleset and CPU stay pinned").isEqualTo(pinnedAtStart);
                if (String.join(",", played.setWinners()).equals(target.getKey())) {
                    reached = played;
                    assertCompleteChampionship(player, played);
                }
            }
            assertThat(reached).as("reached " + target.getKey()).isNotNull();
            String winner = target.getKey().split(",")[target.getKey().split(",").length - 1];
            assertThat(reached.last().get("winner").asString()).isEqualTo(winner);
            int sets = target.getKey().split(",").length;
            JsonNode score = reached.last().get("score");
            assertThat(score.get("yourSetWins").asInt() + score.get("opponentSetWins").asInt()).isEqualTo(sets);
            assertThat(Math.max(score.get("yourSetWins").asInt(), score.get("opponentSetWins").asInt())).isEqualTo(2);
        }
    }

    /** A finished Championship: 2 or 3 sets, each with its own draft, magic, event 1 and marker. */
    private void assertCompleteChampionship(Player player, Played played) {
        UUID id = player.matchId();
        int setCount = played.setWinners().size();
        assertThat(setCount).isBetween(2, 3);
        assertThat(rows("SELECT set_number::text FROM match_sets WHERE match_id = ? ORDER BY set_number", id))
                .hasSize(setCount);
        for (int set = 1; set <= setCount; set++) {
            for (String seat : List.of(HUMAN, CPU)) {
                assertThat(rows("SELECT character_id FROM match_draft_picks WHERE match_id = ? AND set_number = ?"
                        + " AND player_side = ?", id, set, seat)).as("five fresh picks, set %d", set).hasSize(5);
                assertThat(rows("SELECT magic_id FROM match_magic_selections WHERE match_id = ? AND set_number = ?"
                        + " AND player_side = ?", id, set, seat)).as("two fresh magic, set %d", set).hasSize(2);
            }
            // Duel 1 of every set: one server-drawn event that nobody chose; its marker is the set's own.
            assertThat(rows("SELECT coalesce(chooser_side, 'none') FROM match_event_offers WHERE match_id = ?"
                    + " AND set_number = ? AND duel_number = 1", id, set)).containsExactly("none");
            assertThat(rows("SELECT d.priority_holder FROM match_duels d JOIN match_sets s ON s.match_id = d.match_id"
                    + " AND s.set_number = d.set_number WHERE d.match_id = ? AND d.set_number = ? AND d.duel_number = 1"
                    + " AND d.priority_holder = s.initial_priority_holder", id, set)).hasSize(1);
        }
        // Each set's duels: the fighters of one set are never blocked by an earlier set.
        JsonNode last = played.last();
        assertThat(last.get("sets")).hasSize(setCount);
        int duelCount = 0;
        for (JsonNode s : last.get("sets")) {
            duelCount += s.get("yourDuelWins").asInt() + s.get("opponentDuelWins").asInt();
        }
        assertThat(last.get("duels")).hasSize(duelCount);
        assertThat(rows("SELECT id::text FROM match_duels WHERE match_id = ? AND winner_side IS NOT NULL", id))
                .hasSize(duelCount);
        // Nothing more can happen.
        Response after = api.command(player, "draft-picks", Map.of("setNumber", setCount + 1, "pickNumber", 1,
                "characterId", "x"));
        assertThat(after.status()).isEqualTo(409);
        assertThat(after.body().get("code").asString()).isEqualTo("match-finished");
        assertThat(rows("SELECT id::text FROM match_sets WHERE match_id = ?", id)).hasSize(setCount);
        // Reloading the finished Championship shows the same result.
        JsonNode reloaded = api.view(player).body();
        assertThat(reloaded.get("version").asLong()).isEqualTo(last.get("version").asLong());
        assertThat(reloaded.get("sets")).isEqualTo(last.get("sets"));
        assertThat(reloaded.get("winner")).isEqualTo(last.get("winner"));
        assertThat(reloaded.get("duels")).isEqualTo(last.get("duels"));
    }

    /** Every difficulty plays a whole Championship with one pinned strategy and deck in every set. */
    @Test
    void everyDifficultyKeepsItsPinnedStrategyAndDeckForTheWholeChampionship() {
        List<String> difficulties = List.of("beginner", "easy", "normal", "hard", "expert");
        List<String> personalities = List.of("defensive", "tactical", "combo", "gambler", "adaptive");
        List<String> decks = List.of("cpu-ninja-pirate", "cpu-demon-undead", "cpu-beast-dragon", "cpu-celestial-spirit",
                "cpu-mech-undead");
        for (int i = 0; i < difficulties.size(); i++) {
            Player player = player(create(PACK, cpu(difficulties.get(i), personalities.get(i), decks.get(i)), null, null));
            String pinnedAtStart = pinned(player.matchId());
            Played played = play(player, RANDOM_PLAY, new Random(80 + i));
            assertThat(pinned(player.matchId())).isEqualTo(pinnedAtStart);
            assertThat(rows("SELECT cpu_strategy FROM match_participants WHERE match_id = ? AND seat = 'PLAYER_TWO'",
                    player.matchId())).containsExactly("cpu2-" + difficulties.get(i) + "-" + personalities.get(i));
            List<String> cpuDeck = rows("SELECT jsonb_array_elements_text(deck_snapshot -> 'characterIds')"
                    + " FROM match_participants WHERE match_id = ? AND seat = 'PLAYER_TWO'", player.matchId());
            assertThat(rows("SELECT character_id FROM match_draft_picks WHERE match_id = ? AND player_side = 'PLAYER_TWO'",
                    player.matchId())).hasSize(5 * played.setWinners().size()).allSatisfy(id -> assertThat(cpuDeck).contains(id));
            JsonNode shown = played.last().get("opponent").get("cpu");
            assertThat(shown.get("difficulty").asString()).isEqualTo(difficulties.get(i));
            assertThat(shown.get("personality").asString()).isEqualTo(personalities.get(i));
            assertThat(shown.get("deck").get("id").asString()).isEqualTo(decks.get(i));
            // The CPU committed before the human in every duel of every set.
            assertThat(rows("SELECT h.id::text FROM match_duel_submissions h JOIN match_duel_submissions c"
                    + " ON c.duel_id = h.duel_id AND c.player_side = 'PLAYER_TWO' WHERE h.match_id = ?"
                    + " AND h.player_side = 'PLAYER_ONE' AND c.submitted_at > h.submitted_at", player.matchId())).isEmpty();
        }
    }

    /** A random personality and deck are drawn once, stay the same in every set and hidden until the end. */
    @Test
    void aRandomCpuConfigurationIsDrawnOnceAndStaysHiddenUntilTheChampionshipEnds() {
        Player player = player(create(PACK, cpu("normal", "random", "random"), null, null));
        String pinnedAtStart = pinned(player.matchId());
        JsonNode view = api.view(player).body();
        Random random = new Random(21);
        Set<Integer> setsSeenHidden = new HashSet<>();
        while (!"NOTHING".equals(view.get("awaiting").asString())) {
            JsonNode shown = view.get("opponent").get("cpu");
            assertThat(shown.get("personality").isNull()).isTrue();
            assertThat(shown.get("strategy").isNull()).isTrue();
            assertThat(shown.get("deck").isNull()).isTrue();
            assertThat(shown.get("difficulty").asString()).isEqualTo("normal");
            setsSeenHidden.add(view.get("setNumber").asInt());
            assertThat(pinned(player.matchId())).isEqualTo(pinnedAtStart);
            Command command = randomCommand(view, random);
            view = send(player, command);
        }
        assertThat(setsSeenHidden).hasSizeGreaterThanOrEqualTo(2);
        JsonNode shown = view.get("opponent").get("cpu");
        String row = rows("SELECT cpu_strategy || ':' || cpu_deck_id FROM match_participants WHERE match_id = ?"
                + " AND seat = 'PLAYER_TWO'", player.matchId()).getFirst();
        assertThat(shown.get("strategy").asString() + ":" + shown.get("deck").get("id").asString()).isEqualTo(row);
        assertThat(pinned(player.matchId())).isEqualTo(pinnedAtStart);
    }

    /** A custom deck is the human's deck in every set; only its cards are offered. */
    @Test
    void aCustomDeckIsUsedForEverySet() {
        JsonNode collection = api.send("GET", "/api/decks/collection/" + PACK, null, null, Map.of()).body();
        List<String> readyMade = new ArrayList<>();
        collection.get("readyMadeDeck").get("characterIds").forEach(v -> readyMade.add(v.asString()));
        List<String> characters = new ArrayList<>();
        collection.get("characters").forEach(c -> {
            if (!readyMade.contains(c.get("id").asString()) && characters.size() < 21) {
                characters.add(c.get("id").asString());
            }
        });
        List<String> magicIds = new ArrayList<>();
        collection.get("magic").forEach(m -> {
            if (magicIds.size() < 8) {
                magicIds.add(m.get("id").asString());
            }
        });
        Map<String, List<String>> deck = Map.of("characterIds", characters, "magicIds", magicIds);
        Player player = player(create(PACK, cpu("easy", "combo", "cpu-ninja-samurai"), deck, null));
        Played played = play(player, RANDOM_PLAY, new Random(33));
        assertThat(rows("SELECT character_id FROM match_draft_offers WHERE match_id = ? AND player_side = 'PLAYER_ONE'",
                player.matchId())).allSatisfy(id -> assertThat(characters).contains(id));
        assertThat(rows("SELECT magic_id FROM match_magic_selections WHERE match_id = ? AND player_side = 'PLAYER_ONE'",
                player.matchId())).hasSize(2 * played.setWinners().size()).allSatisfy(id -> assertThat(magicIds).contains(id));
        assertThat(rows("SELECT jsonb_array_elements_text(deck_snapshot -> 'characterIds') FROM match_participants"
                + " WHERE match_id = ? AND seat = 'PLAYER_ONE'", player.matchId())).isEqualTo(characters);
    }

    /**
     * At a set boundary: parallel identical deciding submissions resolve once and start exactly one
     * next set; replays answer with the current view; other content conflicts; reloading during the
     * new draft never re-rolls its offer; parallel identical first picks of the new set store one pick.
     */
    @Test
    void theSetBoundaryIsIdempotentUnderRetriesConcurrencyAndReloads() throws Exception {
        String key = UUID.randomUUID() + "-e8-boundary";
        Player player = player(create(PACK, cpu("easy", "aggressive", "cpu-beast-pirate"), null, key));
        Random random = new Random(5);
        JsonNode view = api.view(player).body();
        // Advance until the next human submission decides set 1.
        while (!("YOUR_DUEL_SUBMISSION".equals(view.get("awaiting").asString())
                && Math.max(view.get("score").get("yourDuelWins").asInt(), view.get("score").get("opponentDuelWins").asInt()) == 2)) {
            view = send(player, randomCommand(view, random));
            assertThat(view.get("setNumber").asInt()).isEqualTo(1);
        }
        Command deciding = randomCommand(view, random);
        List<Response> responses = ConcurrencyAcceptanceTest.concurrently(6,
                i -> api.command(player, deciding.action(), deciding.body()));
        assertThat(responses).allSatisfy(r -> assertThat(r.status()).as(r.raw()).isEqualTo(200));
        UUID id = player.matchId();
        assertThat(rows("SELECT set_number::text FROM match_sets WHERE match_id = ? ORDER BY set_number", id))
                .containsExactly("1", "2");
        assertThat(rows("SELECT s.id::text FROM match_duel_submissions s JOIN match_duels d ON d.id = s.duel_id"
                + " WHERE s.match_id = ? AND d.set_number = 1 AND d.duel_number = ? AND s.player_side = 'PLAYER_ONE'",
                id, deciding.body().get("duelNumber"))).hasSize(1);
        assertThat(rows("SELECT id::text FROM match_draft_picks WHERE match_id = ? AND set_number = 2"
                + " AND player_side = 'PLAYER_TWO'", id)).hasSize(5);
        assertThat(rows("SELECT id::text FROM match_draft_offers WHERE match_id = ? AND set_number = 2"
                + " AND player_side = 'PLAYER_ONE'", id)).hasSize(3);
        invariants.assertConsistent(id);

        JsonNode setTwo = api.view(player).body();
        long version = setTwo.get("version").asLong();
        assertThat(setTwo.get("setNumber").asInt()).isEqualTo(2);
        // A late replay of the deciding submission answers with the current view and changes nothing.
        Response replay = api.command(player, deciding.action(), deciding.body());
        assertThat(replay.status()).isEqualTo(200);
        assertThat(replay.body().get("setNumber").asInt()).isEqualTo(2);
        assertThat(replay.body().get("version").asLong()).isEqualTo(version);
        // Other content for that filled position conflicts; a set-1 position that is not filled is stale.
        Map<String, Object> other = new LinkedHashMap<>(deciding.body());
        other.put("stance", "ATTACK".equals(other.get("stance")) ? "SPEED" : "ATTACK");
        Response conflict = api.command(player, deciding.action(), other);
        assertThat(conflict.status()).isEqualTo(409);
        assertThat(conflict.body().get("code").asString()).isEqualTo("already-submitted");
        Response stale = api.command(player, "draft-picks", Map.of("setNumber", 2, "pickNumber", 2, "characterId", "x"));
        assertThat(stale.status()).isEqualTo(409);
        assertThat(stale.body().get("code").asString()).isEqualTo("stale-position");
        // A creation retry with the same key no longer reaches the match.
        Response retry = create(PACK, cpu("easy", "aggressive", "cpu-beast-pirate"), null, key);
        assertThat(retry.status()).isEqualTo(409);
        assertThat(retry.body().get("code").asString()).isEqualTo("creation-replay-expired");
        // Reloads during the new draft never re-roll the offer.
        for (int i = 0; i < 3; i++) {
            JsonNode again = api.view(player).body();
            assertThat(again.get("draft")).isEqualTo(setTwo.get("draft"));
            assertThat(again.get("version").asLong()).isEqualTo(version);
        }
        // Parallel identical first picks of set 2 store one pick.
        Command firstPick = HttpApiClient.nextCommand(setTwo, random);
        List<Response> pickResponses = ConcurrencyAcceptanceTest.concurrently(6,
                i -> api.command(player, firstPick.action(), firstPick.body()));
        assertThat(pickResponses).allSatisfy(r -> assertThat(r.status()).as(r.raw()).isEqualTo(200));
        assertThat(rows("SELECT character_id FROM match_draft_picks WHERE match_id = ? AND set_number = 2"
                + " AND player_side = 'PLAYER_ONE'", id)).hasSize(1);
        invariants.assertConsistent(id);
    }

    /**
     * A Standard (prototype-2) Championship counts as one match in the statistics, with its sets and
     * duels counted apart; a development Championship counts in none of them. A Quick Duel stays one set.
     */
    @Test
    void statisticsCountOneMatchItsSetsAndItsDuelsAndNeverDevelopmentChampionships() {
        Player standard = player(create(null, null, null, null));
        Played played = play(standard, RANDOM_PLAY, new Random(44));
        UUID id = standard.matchId();
        assertThat(played.last().get("rulesetVersion").asString()).isEqualTo("prototype-2");
        assertThat(played.last().get("mode").asString()).isEqualTo("CHAMPIONSHIP");
        assertThat(rows("SELECT mode FROM statistics_matches WHERE id = ?", id)).containsExactly("CHAMPIONSHIP");
        List<String> setWinners = rows("SELECT winner_side FROM statistics_sets WHERE match_id = ? ORDER BY set_number", id);
        assertThat(setWinners).isEqualTo(played.setWinners());
        int duelCount = played.last().get("duels").size();
        assertThat(rows("SELECT winner_side FROM statistics_duels WHERE match_id = ?", id)).hasSize(duelCount);
        String winner = played.last().get("winner").asString();
        assertThat(setWinners.stream().filter(winner::equals)).hasSize(2);

        Player development = player(create(PACK, cpu("beginner", "gambler", "cpu-knight-mage"), null, null));
        play(development, RANDOM_PLAY, new Random(45));
        assertThat(rows("SELECT mode FROM statistics_matches WHERE id = ?", development.matchId())).isEmpty();
        assertThat(rows("SELECT winner_side FROM statistics_sets WHERE match_id = ?", development.matchId())).isEmpty();
        assertThat(rows("SELECT winner_side FROM statistics_duels WHERE match_id = ?", development.matchId())).isEmpty();

        Player quickDuel = player(api.createMatch("QUICK_DUEL", null));
        JsonNode view = api.view(quickDuel).body();
        assertThat(view.get("mode").asString()).isEqualTo("QUICK_DUEL");
        assertThat(view.get("sets")).hasSize(1);
        Random random = new Random(46);
        while (!"NOTHING".equals(view.get("awaiting").asString())) {
            view = send(quickDuel, randomCommand(view, random));
        }
        assertThat(view.get("sets")).hasSize(1);
        assertThat(rows("SELECT winner_side FROM statistics_sets WHERE match_id = ?", quickDuel.matchId())).hasSize(1);
        invariants.assertConsistent(quickDuel.matchId());
    }

    /** Every new set draws its own priority marker: across many set starts both seats hold it. */
    @Test
    void everySetStartDrawsItsOwnPriorityMarker() {
        Set<String> holders = new HashSet<>();
        for (int i = 0; i < 24 && holders.size() < 2; i++) {
            Player player = player(create(PACK, cpu("beginner", "aggressive", "cpu-ninja-pirate"), null, null));
            holders.addAll(rows("SELECT initial_priority_holder FROM match_sets WHERE match_id = ?", player.matchId()));
        }
        assertThat(holders).containsExactlyInAnyOrder(HUMAN, CPU);
    }
}
