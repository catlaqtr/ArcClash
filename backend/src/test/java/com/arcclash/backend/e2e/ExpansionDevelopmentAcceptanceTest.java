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
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * E4 over real HTTP with development content enabled: development matches on contract v3 (stored
 * ruleset document, owner-only synergy preview and magic checks, server-resolved duels with the
 * format-3 explanation log), the refusals of incompatible magic, idempotent replays, and the
 * untouched Standard path.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "arcclash.development-content.enabled=true")
@Import(TestcontainersConfiguration.class)
class ExpansionDevelopmentAcceptanceTest {
    static final String PACK = "dev-e4-lab";
    private static final PlayerSide HUMAN = PlayerSide.PLAYER_ONE;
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

    @BeforeEach
    void setUp() {
        api = new HttpApiClient(port);
        invariants = new MatchInvariants(matches, sets, offers, picks, magic, eventOffers, duels, submissions);
    }

    Player createDevelopmentMatch(String mode, String key) {
        Response response = api.send("POST", "/api/matches", null, Map.of("mode", mode, "developmentPack", PACK),
                key == null ? Map.of() : Map.of("Idempotency-Key", key));
        assertThat(response.status()).as(response.raw()).isEqualTo(201);
        return new Player(UUID.fromString(response.body().get("matchId").asString()),
                response.body().get("participantToken").asString());
    }

    @Test
    void developmentContentDescribesTheLabPackWithItsDeckAndRulesText() {
        JsonNode content = api.send("GET", "/api/development/content", null, null, Map.of()).body();

        JsonNode pack = content.get("packs").get(0);
        assertThat(pack.get("id").asString()).isEqualTo(PACK);
        assertThat(pack.get("rulesetVersion").asString()).startsWith("dev-");
        assertThat(pack.get("contentHash").asString()).matches("[0-9a-f]{64}");
        assertThat(pack.get("deck").get("characterIds")).hasSize(21);
        assertThat(pack.get("deck").get("magicIds")).hasSize(8);
        assertThat(pack.get("characters").get(0).get("ability").get("rulesText").asString()).isNotBlank();
        assertThat(pack.get("synergies").size()).isPositive();
    }

    @Test
    void developmentMatchesPlayContractThreeEndToEndWithPrivatePreviewsAndAreExcludedFromStatistics() {
        Set<String> stepTypes = new HashSet<>();
        for (long seed = 1; seed <= 12; seed++) {
            Random random = new Random(seed);
            Player player = createDevelopmentMatch("QUICK_DUEL", null);
            JsonNode view = api.view(player).body();
            assertThat(view.get("contract").asString()).isEqualTo("V3");
            assertThat(view.get("development").asBoolean()).isTrue();
            assertThat(view.get("rulesetVersion").asString()).isEqualTo(PACK);
            String hash = view.get("rulesetHash").asString();
            assertThat(jdbc.queryForObject("SELECT ruleset_version FROM ruleset_documents WHERE content_hash = ?",
                    String.class, hash)).isEqualTo(PACK);

            int guard = 0;
            while (!"NOTHING".equals(view.get("awaiting").asString())) {
                assertThat(guard++).isLessThan(200);
                checkPrivacy(player, view);
                Command command = nextCommand(view, random);
                Response response = api.command(player, command.action(), command.body());
                assertThat(response.status()).as(command + " -> " + response.raw()).isEqualTo(200);
                view = response.body();
            }
            assertThat(view.get("status").asString()).isEqualTo("MATCH_COMPLETE");
            for (JsonNode duel : view.get("duels")) {
                assertThat(duel.get("contract").asString()).isEqualTo("V3");
                JsonNode steps = duel.get("steps");
                assertThat(steps.get(0).get("type").asString()).isEqualTo("FIGHTER_REVEALED");
                List<String> types = new ArrayList<>();
                steps.forEach(step -> types.add(step.get("type").asString()));
                assertThat(types).containsOnlyOnce("WINNER_DECLARED");
                // after the winner only the consumption of magic that combat suppressed may follow (9.3)
                assertThat(types.subList(types.indexOf("WINNER_DECLARED") + 1, types.size()))
                        .allMatch("SUPPRESSED_MAGIC_CONSUMED"::equals);
                stepTypes.addAll(types);
            }
            invariants.assertConsistent(player.matchId());
            assertThat(jdbc.queryForObject("SELECT COUNT(*) FROM statistics_matches WHERE id = ?", Integer.class,
                    player.matchId())).as("development matches never count").isZero();
            assertThat(jdbc.queryForObject("SELECT development FROM matches WHERE id = ?", Boolean.class,
                    player.matchId())).isTrue();
        }
        assertThat(stepTypes).contains("FIGHTER_REVEALED", "BASE_POWER_CALCULATED", "FINAL_POWER", "WINNER_DECLARED");
    }

    /** The viewer's own preview and checks only; the opponent appears only through resolved duels. */
    private void checkPrivacy(Player player, JsonNode view) {
        Set<String> ownRoster = new HashSet<>();
        Set<String> ownRemaining = new HashSet<>();
        view.get("roster").forEach(entry -> {
            ownRoster.add(entry.get("character").get("id").asString());
            if (!entry.get("played").asBoolean()) {
                ownRemaining.add(entry.get("character").get("id").asString());
            }
        });
        JsonNode preview = view.get("synergyPreview");
        if (preview != null && !preview.isNull()) {
            Set<String> previewed = new HashSet<>();
            preview.get("nextDuel").forEach(f -> previewed.add(f.get("characterId").asString()));
            assertThat(previewed).as("preview of own remaining fighters only").isEqualTo(ownRemaining);
            int drafted = 0;
            for (JsonNode faction : preview.get("factions")) {
                drafted += faction.get("count").asInt();
            }
            assertThat(drafted).as("tier counts from own roster only").isEqualTo(ownRoster.size());
        }
        for (JsonNode check : view.path("magicChecks")) {
            assertThat(ownRemaining).contains(check.get("characterId").asString());
        }
        // The opponent section lists exactly the CPU fighters of resolved duels of the current set.
        int set = view.get("setNumber").asInt();
        List<String> revealed = new ArrayList<>();
        view.get("opponent").get("revealedFighters").forEach(f -> revealed.add(f.get("id").asString()));
        List<String> resolvedCpu = submissions.findAllByMatchId(player.matchId()).stream()
                .filter(s -> s.getSetNumber() == set && s.getPlayerSide() == CPU)
                .filter(s -> duels.findById(s.getDuelId()).orElseThrow().isResolved())
                .map(MatchDuelSubmissionEntity::getCharacterId).toList();
        assertThat(revealed).containsExactlyInAnyOrderElementsOf(resolvedCpu);
        if ("YOUR_DUEL_SUBMISSION".equals(view.get("awaiting").asString())) {
            String pendingCpu = submissions.findAllByMatchId(player.matchId()).stream()
                    .filter(s -> s.getSetNumber() == set && s.getPlayerSide() == CPU)
                    .filter(s -> !duels.findById(s.getDuelId()).orElseThrow().isResolved())
                    .map(MatchDuelSubmissionEntity::getCharacterId).findFirst().orElseThrow();
            assertThat(revealed).doesNotContain(pendingCpu);
        }
    }

    @Test
    void refusedMagicIsNotConsumedAndALegalSubmissionReplaysIdempotently() {
        // Find a duel in which the human holds a magic card that the checks refuse for some choice.
        for (long seed = 1; seed <= 40; seed++) {
            Random random = new Random(seed);
            Player player = createDevelopmentMatch("QUICK_DUEL", null);
            JsonNode view = api.view(player).body();
            while (!"YOUR_DUEL_SUBMISSION".equals(view.get("awaiting").asString())) {
                Command command = nextCommand(view, random);
                view = api.command(player, command.action(), command.body()).body();
            }
            JsonNode refused = null;
            for (JsonNode check : view.path("magicChecks")) {
                if (!check.get("refusal").isNull()) {
                    refused = check;
                    break;
                }
            }
            if (refused == null) {
                continue;
            }
            long version = view.get("version").asLong();
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("setNumber", 1);
            body.put("duelNumber", view.get("duelNumber").asInt());
            body.put("characterId", refused.get("characterId").asString());
            body.put("stance", refused.get("stance").asString());
            body.put("magicId", refused.get("magicId").asString());
            Response rejection = api.command(player, "duel-submissions", body);

            assertThat(rejection.status()).isEqualTo(422);
            assertThat(rejection.body().get("code").asString()).isEqualTo(refused.get("refusal").asString());
            assertThat(rejection.body().get("detail").asString()).contains("Nothing was used");
            JsonNode after = api.view(player).body();
            assertThat(after.get("version").asLong()).as("nothing changed").isEqualTo(version);
            assertThat(after.get("magic").get("selected")).allSatisfy(m -> assertThat(m.get("used").asBoolean()).isFalse());
            assertThat(after.get("awaiting").asString()).isEqualTo("YOUR_DUEL_SUBMISSION");

            body.remove("magicId");
            Response accepted = api.command(player, "duel-submissions", body);
            assertThat(accepted.status()).as(accepted.raw()).isEqualTo(200);
            JsonNode firstResult = accepted.body().get("duels").get(0);
            Response replay = api.command(player, "duel-submissions", body);
            assertThat(replay.status()).isEqualTo(200);
            assertThat(replay.body().get("duels")).hasSize(1);
            assertThat(replay.body().get("duels").get(0)).as("no reroll on retry").isEqualTo(firstResult);
            assertThat(api.view(player).body().get("duels").get(0)).as("no reroll on reload").isEqualTo(firstResult);
            return;
        }
        throw new AssertionError("no seed produced a refusable magic card");
    }

    @Test
    void identicalConcurrentSubmissionsResolveTheDuelOnceAndDifferentOnesAreRefused() throws Exception {
        Player player = createDevelopmentMatch("QUICK_DUEL", null);
        Random random = new Random(21);
        JsonNode view = api.view(player).body();
        while (!"YOUR_DUEL_SUBMISSION".equals(view.get("awaiting").asString())) {
            Command command = nextCommand(view, random);
            view = api.command(player, command.action(), command.body()).body();
        }
        Command submission = nextCommand(view, random);
        List<String> fighters = new ArrayList<>();
        view.get("roster").forEach(entry -> fighters.add(entry.get("character").get("id").asString()));

        List<Response> responses = ConcurrencyAcceptanceTest.concurrently(8, i -> {
            if (i % 2 == 0) {
                return api.command(player, submission.action(), submission.body());
            }
            Map<String, Object> other = new LinkedHashMap<>(submission.body());
            other.remove("magicId");
            other.put("characterId", fighters.stream().filter(f -> !f.equals(submission.body().get("characterId")))
                    .toList().get(i % 4));
            return api.command(player, submission.action(), other);
        });

        long resolved = duels.findAllByMatchIdOrderBySetNumberAscDuelNumberAsc(player.matchId()).stream()
                .filter(d -> d.isResolved()).count();
        assertThat(resolved).as("the duel resolved exactly once").isEqualTo(1);
        UUID duelOne = duels.findAllByMatchIdOrderBySetNumberAscDuelNumberAsc(player.matchId()).getFirst().getId();
        assertThat(submissions.findAllByMatchId(player.matchId()).stream().filter(s -> s.getDuelId().equals(duelOne)))
                .as("exactly one submission per side for the duel").hasSize(2);
        List<JsonNode> results = responses.stream().filter(r -> r.status() == 200)
                .map(r -> r.body().get("duels").get(0)).toList();
        assertThat(results).isNotEmpty().containsOnly(results.getFirst());
        assertThat(responses.stream().filter(r -> r.status() != 200)).allSatisfy(r -> {
            assertThat(r.status()).isEqualTo(409);
            assertThat(r.body().get("code").asString()).isIn("already-submitted", "concurrent-update");
        });
        invariants.assertConsistent(player.matchId());
    }

    @Test
    void creationReplaysByKeyAndRefusesAnotherContentChoiceUnderTheSameKey() {
        String key = "dev-key-" + UUID.randomUUID();
        Player first = createDevelopmentMatch("QUICK_DUEL", key);
        Response replay = api.send("POST", "/api/matches", null, Map.of("mode", "QUICK_DUEL", "developmentPack", PACK),
                Map.of("Idempotency-Key", key));
        assertThat(replay.status()).isEqualTo(200);
        assertThat(replay.body().get("matchId").asString()).isEqualTo(first.matchId().toString());

        Response standard = api.createMatch("QUICK_DUEL", key);
        assertThat(standard.status()).isEqualTo(422);
        assertThat(standard.body().get("code").asString()).isEqualTo("idempotency-key-reused");

        Response unknown = api.send("POST", "/api/matches", null, Map.of("mode", "QUICK_DUEL", "developmentPack", "dev-none"),
                Map.of());
        assertThat(unknown.status()).isEqualTo(404);
        assertThat(unknown.body().get("code").asString()).isEqualTo("development-content-unavailable");
    }

    @Test
    void aStoredDeckThatIsNotValidForItsPinnedRulesetIsRefusedAsCorruption() {
        Player player = createDevelopmentMatch("QUICK_DUEL", null);
        assertThat(api.view(player).status()).isEqualTo(200);
        // Same ruleset version and hash, but a card repeated: the deck no longer fits its ruleset.
        String first = jdbc.queryForObject("SELECT deck_snapshot -> 'characterIds' ->> 0 FROM match_participants"
                + " WHERE match_id = ? AND seat = 'PLAYER_ONE'", String.class, player.matchId());
        jdbc.update("UPDATE match_participants SET deck_snapshot = jsonb_set(deck_snapshot, '{characterIds,1}',"
                + " deck_snapshot -> 'characterIds' -> 0) WHERE match_id = ? AND seat = 'PLAYER_ONE'", player.matchId());

        Response view = api.view(player);
        assertThat(view.status()).isEqualTo(500);
        assertThat(view.body().get("code").asString()).isEqualTo("internal-error");
        assertThat(view.raw()).doesNotContain(first).doesNotContain("deck");
    }

    @Test
    void standardMatchesStayOnPrototypeTwoAndContractTwo() {
        Player player = api.createQuickDuel();
        JsonNode view = api.view(player).body();

        assertThat(view.get("rulesetVersion").asString()).isEqualTo("prototype-2");
        assertThat(view.get("contract").asString()).isEqualTo("V2");
        assertThat(view.get("development").asBoolean()).isFalse();
        assertThat(view.has("rulesetHash")).as("omitted for contract v2").isFalse();
        assertThat(view.has("synergyPreview")).isFalse();
        assertThat(jdbc.queryForObject("SELECT COUNT(*) FROM statistics_matches WHERE id = ?", Integer.class,
                player.matchId())).isOne();
    }

    /** Random legal commands from the caller's own view; magic only where the checks allow it. */
    static Command nextCommand(JsonNode view, Random random) {
        if (!"YOUR_DUEL_SUBMISSION".equals(view.get("awaiting").asString())) {
            return HttpApiClient.nextCommand(view, random);
        }
        List<String> fighters = new ArrayList<>();
        view.get("roster").forEach(entry -> {
            if (!entry.get("played").asBoolean()) {
                fighters.add(entry.get("character").get("id").asString());
            }
        });
        String fighter = fighters.get(random.nextInt(fighters.size()));
        String stance = List.of("ATTACK", "DEFENSE", "SPEED").get(random.nextInt(3));
        List<String> allowed = new ArrayList<>();
        for (JsonNode check : view.path("magicChecks")) {
            if (check.get("characterId").asString().equals(fighter) && check.get("stance").asString().equals(stance)
                    && check.get("refusal").isNull()) {
                allowed.add(check.get("magicId").asString());
            }
        }
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("setNumber", view.get("setNumber").asInt());
        body.put("duelNumber", view.get("duelNumber").asInt());
        body.put("characterId", fighter);
        body.put("stance", stance);
        if (!allowed.isEmpty() && random.nextBoolean()) {
            body.put("magicId", allowed.get(random.nextInt(allowed.size())));
        }
        return new Command("duel-submissions", body);
    }
}
