package com.arcclash.backend.e2e;

import com.arcclash.backend.TestcontainersConfiguration;
import com.arcclash.backend.e2e.HttpApiClient.Command;
import com.arcclash.backend.e2e.HttpApiClient.Player;
import com.arcclash.backend.e2e.HttpApiClient.Response;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.match.entity.MatchDuelSubmissionEntity;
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

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * E6 over real HTTP and PostgreSQL with the approved Wave 1 development content: the collection, the
 * stateless validation and analysis, and Quick Duels with a custom deck that the server validates and
 * pins, that the CPU never sees and that later deck changes never reach.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "arcclash.development-content.enabled=true")
@Import(TestcontainersConfiguration.class)
class CustomDeckAcceptanceTest {
    static final String PACK = "dev-e5-wave1";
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
    private JsonNode collection;

    @BeforeEach
    void setUp() {
        api = new HttpApiClient(port);
        invariants = new MatchInvariants(matches, sets, offers, picks, magic, eventOffers, duels, submissions);
        collection = api.send("GET", "/api/decks/collection/" + PACK, null, null, Map.of()).body();
    }

    private List<String> readyMade(String field) {
        return texts(collection.get("readyMadeDeck").get(field));
    }

    private static List<String> texts(JsonNode array) {
        List<String> values = new ArrayList<>();
        array.forEach(v -> values.add(v.asString()));
        return values;
    }

    private List<String> ids(String list) {
        List<String> values = new ArrayList<>();
        collection.get(list).forEach(card -> values.add(card.get("id").asString()));
        return values;
    }

    /** A legal custom deck that shares no card with the ready-made deck (the CPU's deck). */
    private Map<String, List<String>> customDeck() {
        List<String> characters = ids("characters").stream().filter(id -> !readyMade("characterIds").contains(id))
                .limit(21).toList();
        List<String> magicIds = ids("magic").stream().filter(id -> !readyMade("magicIds").contains(id)).limit(8).toList();
        return Map.of("characterIds", characters, "magicIds", magicIds);
    }

    private static Map<String, Object> request(Map<String, List<String>> deck) {
        Map<String, Object> body = new LinkedHashMap<>(deck);
        body.put("ruleset", PACK);
        return body;
    }

    private Response create(Map<String, List<String>> deck, String key) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("mode", "QUICK_DUEL");
        body.put("developmentPack", PACK);
        if (deck != null) {
            body.put("deck", deck);
        }
        return api.send("POST", "/api/matches", null, body, key == null ? Map.of() : Map.of("Idempotency-Key", key));
    }

    private static Player player(Response response) {
        assertThat(response.status()).as(response.raw()).isIn(200, 201);
        return new Player(UUID.fromString(response.body().get("matchId").asString()),
                response.body().get("participantToken").asString());
    }

    private String deckSnapshot(UUID matchId, String seat) {
        return jdbc.queryForObject("SELECT deck_snapshot::text FROM match_participants WHERE match_id = ? AND seat = ?",
                String.class, matchId, seat);
    }

    private List<String> snapshotIds(UUID matchId, String seat, String field) {
        return jdbc.queryForList("SELECT jsonb_array_elements_text(deck_snapshot -> '" + field
                + "') FROM match_participants WHERE match_id = ? AND seat = ?", String.class, matchId, seat);
    }

    private long matchCount() {
        return jdbc.queryForObject("SELECT COUNT(*) FROM matches", Long.class);
    }

    @Test
    void theCollectionListsEveryCardWithItsRulesTextAndCategoriesAndRevalidatesByContentHash() {
        Response response = api.send("GET", "/api/decks/collection/" + PACK, null, null, Map.of());

        assertThat(response.status()).isEqualTo(200);
        JsonNode body = response.body();
        assertThat(body.get("ruleset").asString()).isEqualTo(PACK);
        assertThat(body.get("development").asBoolean()).isTrue();
        assertThat(body.get("characters")).hasSize(60);
        assertThat(body.get("magic")).hasSize(20);
        assertThat(body.get("deckRules").get("characters").asInt()).isEqualTo(21);
        assertThat(body.get("deckRules").get("magic").asInt()).isEqualTo(8);
        assertThat(body.get("factions")).hasSize(4);
        JsonNode goldTooth = null;
        for (JsonNode card : body.get("characters")) {
            assertThat(card.get("total").asInt())
                    .isEqualTo(card.get("attack").asInt() + card.get("defense").asInt() + card.get("speed").asInt());
            assertThat(card.get("ability").get("rulesText").asString()).isNotBlank();
            if (card.get("id").asString().equals("pirate_gold_tooth")) {
                goldTooth = card;
            }
        }
        assertThat(goldTooth.get("ability").get("name").asString()).isEqualTo("Gilded Grab");
        assertThat(texts(goldTooth.get("effectKinds"))).contains("STAT_STEAL");
        assertThat(body.get("magic")).anySatisfy(m -> assertThat(m.has("faction")).isFalse());
        assertThat(body.get("magic")).allSatisfy(m -> assertThat(m.get("category").asString()).isNotBlank());
        assertThat(body.get("synergies").size()).isEqualTo(32);
        assertThat(texts(body.get("readyMadeDeck").get("characterIds"))).hasSize(21);

        String etag = response.headers().get("ETag").getFirst();
        assertThat(etag).isEqualTo("\"" + body.get("contentHash").asString() + "\"");
        assertThat(response.headers().get("Cache-Control").getFirst()).contains("no-cache");
        Response unchanged = api.send("GET", "/api/decks/collection/" + PACK, null, null, Map.of("If-None-Match", etag));
        assertThat(unchanged.status()).isEqualTo(304);

        Response unknown = api.send("GET", "/api/decks/collection/dev-none", null, null, Map.of());
        assertThat(unknown.status()).isEqualTo(404);
        assertThat(unknown.body().get("code").asString()).isEqualTo("development-content-unavailable");
        Response standard = api.send("GET", "/api/decks/collection/prototype-2", null, null, Map.of());
        assertThat(standard.status()).as("Standard content keeps its fixed starter deck").isEqualTo(404);
    }

    @Test
    void validationReportsErrorsAndWarningsAndStoresNothing() {
        long before = matchCount();
        List<String> characters = readyMade("characterIds");
        List<String> magicIds = readyMade("magicIds");

        JsonNode valid = validate(characters, magicIds);
        assertThat(valid.get("valid").asBoolean()).isTrue();
        assertThat(valid.get("errors")).isEmpty();
        assertThat(valid.get("contentHash").asString()).isEqualTo(collection.get("contentHash").asString());

        assertThat(codes(validate(characters.subList(0, 20), magicIds).get("errors"))).containsExactly("DECK_SIZE");
        List<String> duplicate = new ArrayList<>(characters);
        duplicate.set(1, duplicate.getFirst());
        assertThat(codes(validate(duplicate, magicIds).get("errors"))).containsExactly("DUPLICATE_CARD");
        List<String> unknown = new ArrayList<>(characters);
        unknown.set(0, "ninja_not_a_card");
        assertThat(codes(validate(unknown, magicIds).get("errors"))).containsExactly("UNKNOWN_CARD");

        // Faction magic without a fighter of its faction warns but never blocks (4.2, Q-6).
        List<String> noMages = ids("characters").stream().filter(id -> !id.startsWith("mage_")).limit(21).toList();
        String mageMagic = collection.get("magic").valueStream().filter(m -> "Mage".equals(m.path("faction").asString()))
                .findFirst().orElseThrow().get("id").asString();
        List<String> withMageMagic = new ArrayList<>(magicIds.stream().filter(id -> !id.equals(mageMagic)).limit(7).toList());
        withMageMagic.add(mageMagic);
        JsonNode warned = validate(noMages, withMageMagic);
        assertThat(warned.get("valid").asBoolean()).isTrue();
        assertThat(codes(warned.get("warnings"))).contains("FACTION_MAGIC_UNUSABLE");

        Response tooMany = api.send("POST", "/api/decks/validation", null, Map.of("ruleset", PACK,
                "characterIds", IntStream.range(0, 65).mapToObj(i -> "c" + i).toList(), "magicIds", List.of()), Map.of());
        assertThat(tooMany.status()).isEqualTo(400);
        assertThat(tooMany.body().get("code").asString()).isEqualTo("invalid-request");
        Response longId = api.send("POST", "/api/decks/validation", null, Map.of("ruleset", PACK,
                "characterIds", List.of("x".repeat(81)), "magicIds", List.of()), Map.of());
        assertThat(longId.status()).isEqualTo(400);
        Response unknownRuleset = api.send("POST", "/api/decks/analysis", null, Map.of("ruleset", "prototype-2",
                "characterIds", List.of(), "magicIds", List.of()), Map.of());
        assertThat(unknownRuleset.status()).isEqualTo(404);

        assertThat(matchCount()).as("the deck endpoints store nothing").isEqualTo(before);
    }

    private JsonNode validate(List<String> characters, List<String> magicIds) {
        Response response = api.send("POST", "/api/decks/validation", null,
                request(Map.of("characterIds", characters, "magicIds", magicIds)), Map.of());
        assertThat(response.status()).as(response.raw()).isEqualTo(200);
        assertThat(response.headers().get("Cache-Control").getFirst()).contains("no-store");
        return response.body();
    }

    private static List<String> codes(JsonNode findings) {
        List<String> codes = new ArrayList<>();
        findings.forEach(f -> codes.add(f.get("code").asString()));
        return codes;
    }

    @Test
    void analysisDescribesTheDeckAndOnlyPotentialSynergies() {
        List<String> characters = new ArrayList<>(ids("characters").stream().filter(id -> id.startsWith("ninja_")).toList());
        characters.addAll(ids("characters").stream().filter(id -> id.startsWith("pirate_")).limit(6).toList());
        Response response = api.send("POST", "/api/decks/analysis", null,
                request(Map.of("characterIds", characters, "magicIds", readyMade("magicIds"))), Map.of());

        assertThat(response.status()).as(response.raw()).isEqualTo(200);
        JsonNode analysis = response.body().get("analysis");
        assertThat(response.body().get("validation").get("valid").asBoolean()).isTrue();
        assertThat(analysis.get("characterCount").asInt()).isEqualTo(21);
        assertThat(analysis.get("factions").get(0).get("faction").asString()).isEqualTo("Ninja");
        assertThat(analysis.get("factions").get(0).get("characters").asInt()).isEqualTo(15);
        Set<String> tierFactions = new HashSet<>();
        analysis.get("tiers").forEach(t -> tierFactions.add(t.get("faction").asString()));
        assertThat(tierFactions).containsExactlyInAnyOrder("Ninja", "Pirate");
        assertThat(analysis.get("partnerships")).allSatisfy(p -> assertThat(List.of(p.get("first").asString(),
                p.get("second").asString())).containsExactly("Ninja", "Pirate"));
        assertThat(analysis.get("pairs").size()).isPositive();
        assertThat(analysis.get("magic")).hasSize(8);
        assertThat(analysis.get("magic")).anySatisfy(m -> assertThat(m.get("status").asString()).isEqualTo("UNUSABLE"));
    }

    @Test
    void aCustomDeckIsPinnedForTheHumanAloneAndPlaysACompleteQuickDuelWithoutRevealingTheCpuDeck() {
        Map<String, List<String>> deck = customDeck();
        Player player = player(create(deck, null));

        assertThat(snapshotIds(player.matchId(), "PLAYER_ONE", "characterIds")).isEqualTo(deck.get("characterIds"));
        assertThat(snapshotIds(player.matchId(), "PLAYER_ONE", "magicIds")).isEqualTo(deck.get("magicIds"));
        assertThat(snapshotIds(player.matchId(), "PLAYER_TWO", "characterIds")).isEqualTo(readyMade("characterIds"));
        assertThat(snapshotIds(player.matchId(), "PLAYER_TWO", "magicIds")).isEqualTo(readyMade("magicIds"));
        Set<String> cpuDeck = new HashSet<>(readyMade("characterIds"));
        cpuDeck.addAll(readyMade("magicIds"));

        Random random = new Random(66);
        JsonNode view = api.view(player).body();
        assertThat(view.get("rulesetVersion").asString()).isEqualTo(PACK);
        int guard = 0;
        while (!"NOTHING".equals(view.get("awaiting").asString())) {
            assertThat(guard++).isLessThan(200);
            view.path("draft").path("offer").forEach(card ->
                    assertThat(deck.get("characterIds")).contains(card.get("id").asString()));
            assertOnlyRevealedCpuCards(player, cpuDeck);
            Command command = ExpansionDevelopmentAcceptanceTest.nextCommand(view, random);
            Response response = api.command(player, command.action(), command.body());
            assertThat(response.status()).as(command + " -> " + response.raw()).isEqualTo(200);
            view = response.body();
        }
        assertThat(view.get("status").asString()).isEqualTo("MATCH_COMPLETE");
        assertOnlyRevealedCpuCards(player, cpuDeck);
        assertThat(picks.findAll().stream().filter(p -> p.getMatchId().equals(player.matchId())))
                .allSatisfy(p -> assertThat(p.getPlayerSide() == CPU ? readyMade("characterIds") : deck.get("characterIds"))
                        .contains(p.getCharacterId()));
        invariants.assertConsistent(player.matchId());
        assertThat(jdbc.queryForObject("SELECT COUNT(*) FROM statistics_matches WHERE id = ?", Integer.class,
                player.matchId())).as("development matches never count").isZero();
    }

    /** The human's view names a card of the CPU's deck only once a resolved duel revealed it. */
    private void assertOnlyRevealedCpuCards(Player player, Set<String> cpuDeck) {
        Set<String> revealed = new HashSet<>();
        submissions.findAllByMatchId(player.matchId()).stream()
                .filter(s -> s.getPlayerSide() == CPU)
                .filter(s -> duels.findById(s.getDuelId()).orElseThrow().isResolved())
                .forEach(s -> {
                    revealed.add(s.getCharacterId());
                    if (s.getMagicId() != null) {
                        revealed.add(s.getMagicId());
                    }
                });
        String raw = api.view(player).raw();
        for (String id : cpuDeck) {
            if (!revealed.contains(id)) {
                assertThat(raw).as("unrevealed CPU card %s", id).doesNotContain("\"" + id + "\"");
            }
        }
    }

    @Test
    void anInvalidOrMisplacedCustomDeckCreatesNothing() {
        long before = matchCount();
        Map<String, List<String>> deck = customDeck();
        List<String> characters = deck.get("characterIds");

        assertRefused(create(Map.of("characterIds", characters.subList(0, 20), "magicIds", deck.get("magicIds")), null),
                422, "deck-size");
        List<String> duplicate = new ArrayList<>(characters);
        duplicate.set(3, duplicate.get(2));
        assertRefused(create(Map.of("characterIds", duplicate, "magicIds", deck.get("magicIds")), null), 422,
                "duplicate-card");
        List<String> unknown = new ArrayList<>(characters);
        unknown.set(0, "knight_retired_card");
        assertRefused(create(Map.of("characterIds", unknown, "magicIds", deck.get("magicIds")), null), 422,
                "unknown-card");
        Response standard = api.send("POST", "/api/matches", null, Map.of("mode", "QUICK_DUEL", "deck", deck), Map.of());
        assertRefused(standard, 422, "custom-deck-unsupported");
        Response oversized = create(Map.of("characterIds", Collections.nCopies(65, "x"), "magicIds", List.of()), null);
        assertRefused(oversized, 400, "invalid-request");

        assertThat(matchCount()).as("nothing was created").isEqualTo(before);
    }

    private static void assertRefused(Response response, int status, String code) {
        assertThat(response.status()).as(response.raw()).isEqualTo(status);
        assertThat(response.body().get("code").asString()).isEqualTo(code);
        assertThat(response.raw()).doesNotContain("knight_retired_card");
    }

    @Test
    void aCreationReplayMustRepeatTheSameDeck() {
        Map<String, List<String>> deck = customDeck();
        String key = "deck-key-" + UUID.randomUUID();
        Player first = player(create(deck, key));

        Response replay = create(deck, key);
        assertThat(replay.status()).isEqualTo(200);
        assertThat(replay.body().get("matchId").asString()).isEqualTo(first.matchId().toString());

        List<String> other = new ArrayList<>(deck.get("characterIds"));
        Collections.reverse(other);
        assertRefused(create(Map.of("characterIds", other, "magicIds", deck.get("magicIds")), key), 422,
                "idempotency-key-reused");
        assertRefused(create(null, key), 422, "idempotency-key-reused");
    }

    @Test
    void aLaterDeckNeverChangesAMatchAlreadyCreated() {
        Map<String, List<String>> deck = customDeck();
        Player original = player(create(deck, null));
        String pinned = deckSnapshot(original.matchId(), "PLAYER_ONE");
        JsonNode before = api.view(original).body();

        // The player edits the deck in the browser and starts another match with the edited version.
        List<String> edited = new ArrayList<>(deck.get("characterIds"));
        edited.set(0, readyMade("characterIds").getFirst());
        Player next = player(create(Map.of("characterIds", edited, "magicIds", deck.get("magicIds")), null));

        assertThat(deckSnapshot(original.matchId(), "PLAYER_ONE")).isEqualTo(pinned);
        assertThat(api.view(original).body()).isEqualTo(before);
        assertThat(snapshotIds(next.matchId(), "PLAYER_ONE", "characterIds")).isEqualTo(edited);
    }
}
