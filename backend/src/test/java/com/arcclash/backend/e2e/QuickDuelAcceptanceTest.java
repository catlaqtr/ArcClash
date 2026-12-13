package com.arcclash.backend.e2e;

import com.arcclash.backend.TestcontainersConfiguration;
import com.arcclash.backend.e2e.HttpApiClient.Command;
import com.arcclash.backend.e2e.HttpApiClient.Player;
import com.arcclash.backend.e2e.HttpApiClient.Response;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.match.entity.MatchDraftOfferEntity;
import com.arcclash.backend.match.entity.MatchDraftPickEntity;
import com.arcclash.backend.match.entity.MatchDuelEntity;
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
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import tools.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Phase 2 acceptance: complete PvE Quick Duels over real HTTP, from creation to the final winner,
 * without touching the database or domain classes for gameplay. The database is only read to
 * verify rules and privacy.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import(TestcontainersConfiguration.class)
@ExtendWith(OutputCaptureExtension.class)
class QuickDuelAcceptanceTest {

    private static final Set<String> VIEW_KEYS = Set.of("matchId", "mode", "status", "you", "rulesetVersion",
            "setNumber", "duelNumber", "awaiting", "score", "priorityHolder", "activeEvent", "draft", "roster", "magic",
            "yourSynergies", "eventChoice", "opponent", "duels", "winner", "version",
            // E4 (additive): contract-v2 views carry only these two; contract-v3 views add more
            "contract", "development",
            // E8 (additive): every set of the match with its duel score and winner
            "sets",
            // E9 (additive): the Draft Arena run of an arena encounter (null otherwise)
            "arena");
    private static final Set<String> OPPONENT_KEYS = Set.of("seat", "kind", "ready", "fightersRemaining",
            "revealedFighters", "revealedMagic");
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

    @Test
    void completeQuickDuelsAreSafeRetryableAndPrivate(CapturedOutput output) {
        List<String> secrets = new ArrayList<>();
        for (long seed = 1; seed <= 4; seed++) {
            Random random = new Random(seed);
            Response created = api.createMatch("QUICK_DUEL", null);
            assertThat(created.status()).isEqualTo(201);
            assertThat(created.header("Location")).isEqualTo("/api/matches/" + created.body().get("matchId").asString());
            assertThat(created.header("Cache-Control")).isEqualTo("no-store");
            Player player = new Player(UUID.fromString(created.body().get("matchId").asString()),
                    created.body().get("participantToken").asString());
            secrets.add(player.token());
            assertPrivate(created.body().get("match"), player.matchId());

            JsonNode view = created.body().get("match");
            int commandCount = 0;
            while (!view.get("awaiting").asString().equals("NOTHING")) {
                Command command = HttpApiClient.nextCommand(view, random);
                Response first = api.command(player, command.action(), command.body());
                assertThat(first.status()).as(first.raw()).isEqualTo(200);
                assertThat(first.header("Cache-Control")).isEqualTo("no-store");
                Response retry = api.command(player, command.action(), command.body());
                assertThat(retry.status()).as("retries are safe: " + retry.raw()).isEqualTo(200);
                assertThat(retry.body()).as("a retry neither advances nor changes the match").isEqualTo(first.body());
                view = first.body();
                assertPrivate(view, player.matchId());
                invariants.assertConsistent(player.matchId());
                assertThat(api.view(player).body()).as("GET is read-only and consistent").isEqualTo(view);
                commandCount++;
            }

            assertAcceptance(view, player.matchId());
            // 5 picks + 1 magic selection + 3..5 duels + 0..2 event choices (the human chooses only after
            // losing a non-final duel, which happens at most twice before a side reaches 3 wins).
            assertThat(commandCount).isBetween(9, 13);
        }
        assertThat(output.getAll()).as("tokens never reach the logs").doesNotContain(secrets);
    }

    /** Acceptance criteria checked against the stored rows of both players. */
    private void assertAcceptance(JsonNode view, UUID matchId) {
        assertThat(view.get("status").asString()).isEqualTo("MATCH_COMPLETE");
        assertThat(view.get("winner").isNull()).isFalse();
        JsonNode score = view.get("score");
        assertThat(Math.max(score.get("yourDuelWins").asInt(), score.get("opponentDuelWins").asInt())).isEqualTo(3);
        assertThat(Math.min(score.get("yourDuelWins").asInt(), score.get("opponentDuelWins").asInt())).isLessThan(3);
        assertThat(view.get("winner").asString()).isEqualTo(
                score.get("yourDuelWins").asInt() == 3 ? HUMAN.name() : CPU.name());

        for (PlayerSide side : PlayerSide.values()) {
            List<MatchDraftPickEntity> sidePicks = picks.findAllByMatchIdOrderBySetNumberAscPickNumberAsc(matchId)
                    .stream().filter(p -> p.getPlayerSide() == side).toList();
            List<String> sideOffers = offers.findAllByMatchIdOrderBySetNumberAscPickNumberAscOptionNumberAsc(matchId)
                    .stream().filter(o -> o.getPlayerSide() == side).map(MatchDraftOfferEntity::getCharacterId).toList();
            assertThat(sidePicks).as(side + " made 5 legal picks").hasSize(5);
            assertThat(sideOffers).hasSize(15);
            assertThat(new HashSet<>(sideOffers)).as(side + " was offered 15 distinct characters").hasSize(15);
            assertThat(magic.findAllByMatchIdOrderBySetNumberAscSlotAsc(matchId).stream()
                    .filter(m -> m.getPlayerSide() == side)).as(side + " selected 2 magic cards").hasSize(2);
        }
        List<MatchDuelEntity> played = duels.findAllByMatchIdOrderBySetNumberAscDuelNumberAsc(matchId);
        assertThat(played).allMatch(MatchDuelEntity::isResolved);
        assertThat(eventOffers.findAllByMatchIdOrderBySetNumberAscDuelNumberAscOptionNumberAsc(matchId))
                .as("one random event, then two options before every later duel")
                .hasSize(1 + 2 * (played.size() - 1));
        assertThat(view.get("duels")).hasSize(played.size());
        invariants.assertConsistent(matchId);
    }

    /** The view contains only the caller's own private data and revealed opponent data. */
    private void assertPrivate(JsonNode view, UUID matchId) {
        assertThat(keys(view)).isSubsetOf(VIEW_KEYS);
        assertThat(keys(view.get("opponent"))).isSubsetOf(OPPONENT_KEYS);
        assertThat(view.get("you").asString()).isEqualTo(HUMAN.name());
        int set = view.get("setNumber").asInt();

        // Own draft offer and roster are exactly the caller's own stored rows.
        List<MatchDraftPickEntity> ownPicks = picks.findAllByMatchIdOrderBySetNumberAscPickNumberAsc(matchId).stream()
                .filter(p -> p.getPlayerSide() == HUMAN && p.getSetNumber() == set).toList();
        assertThat(ids(view.get("roster"), "character")).containsExactlyElementsOf(
                ownPicks.stream().map(MatchDraftPickEntity::getCharacterId).toList());
        if (!view.get("draft").isNull()) {
            int pick = view.get("draft").get("pickNumber").asInt();
            assertThat(ids(view.get("draft").get("currentOffer"), null)).containsExactlyElementsOf(
                    offers.findAllByMatchIdOrderBySetNumberAscPickNumberAscOptionNumberAsc(matchId).stream()
                            .filter(o -> o.getPlayerSide() == HUMAN && o.getSetNumber() == set && o.getPickNumber() == pick)
                            .map(MatchDraftOfferEntity::getCharacterId).toList());
        }

        // Opponent: only what resolved duels revealed.
        List<MatchDuelEntity> setDuels = duels.findAllByMatchIdOrderBySetNumberAscDuelNumberAsc(matchId).stream()
                .filter(d -> d.getSetNumber() == set).toList();
        Set<UUID> resolvedIds = new HashSet<>();
        setDuels.stream().filter(MatchDuelEntity::isResolved).forEach(d -> resolvedIds.add(d.getId()));
        List<MatchDuelSubmissionEntity> cpuRevealed = submissions.findAllByMatchId(matchId).stream()
                .filter(s -> s.getPlayerSide() == CPU && resolvedIds.contains(s.getDuelId()))
                .sorted((a, b) -> a.getSubmittedAt().compareTo(b.getSubmittedAt())).toList();
        assertThat(new HashSet<>(ids(view.get("opponent").get("revealedFighters"), null)))
                .isEqualTo(new HashSet<>(cpuRevealed.stream().map(MatchDuelSubmissionEntity::getCharacterId).toList()));
        assertThat(new HashSet<>(ids(view.get("opponent").get("revealedMagic"), null)))
                .isEqualTo(new HashSet<>(cpuRevealed.stream().map(MatchDuelSubmissionEntity::getMagicId)
                        .filter(id -> id != null).toList()));
        assertThat(view.get("opponent").get("fightersRemaining").asInt()).isEqualTo(5 - cpuRevealed.size());

        // Duel results only for resolved duels; the CPU's pending commitment never appears.
        long resolvedOverall = duels.findAllByMatchIdOrderBySetNumberAscDuelNumberAsc(matchId).stream()
                .filter(MatchDuelEntity::isResolved).count();
        assertThat(view.get("duels")).hasSize((int) resolvedOverall);
        boolean pendingCpuCommitment = setDuels.stream().anyMatch(d -> !d.isResolved());
        assertThat(view.get("opponent").get("ready").asBoolean()).isEqualTo(pendingCpuCommitment);
        if (view.get("awaiting").asString().equals("YOUR_EVENT_CHOICE")) {
            assertThat(view.get("eventChoice")).hasSize(2);
        } else {
            assertThat(view.get("eventChoice")).isEmpty();
        }
    }

    @Test
    void cpuSeatCannotBeControlledAndOtherMatchesAreInaccessible() {
        Player player = api.createQuickDuel();
        Player other = api.createQuickDuel();
        JsonNode view = api.view(player).body();
        String offered = view.get("draft").get("currentOffer").get(0).get("id").asString();
        int cpuPicksBefore = (int) picks.findAllByMatchIdOrderBySetNumberAscPickNumberAsc(player.matchId()).stream()
                .filter(p -> p.getPlayerSide() == CPU).count();

        // A legacy client field naming the CPU's seat is ignored: the token decides who acts.
        Response impersonation = api.command(player, "draft-picks", Map.of("playerSide", "PLAYER_TWO",
                "setNumber", 1, "pickNumber", 1, "characterId", offered));
        assertThat(impersonation.status()).isEqualTo(200);
        assertThat(picks.findAllByMatchIdOrderBySetNumberAscPickNumberAsc(player.matchId()).stream()
                .filter(p -> p.getPlayerSide() == HUMAN)).singleElement()
                .satisfies(p -> assertThat(p.getCharacterId()).isEqualTo(offered));
        assertThat(picks.findAllByMatchIdOrderBySetNumberAscPickNumberAsc(player.matchId()).stream()
                .filter(p -> p.getPlayerSide() == CPU)).hasSize(cpuPicksBefore);

        String path = "/api/matches/" + player.matchId();
        Response noToken = api.send("GET", path, null, null, Map.of());
        assertThat(noToken.status()).isEqualTo(401);
        assertThat(noToken.header("WWW-Authenticate")).isEqualTo("Bearer");
        assertThat(noToken.body().get("code").asString()).isEqualTo("participant-token-required");
        assertThat(api.send("GET", path, "Bearer not-a-token", null, Map.of()).status()).isEqualTo(401);
        assertThat(api.send("GET", path, "Bearer " + HttpApiClient.randomToken(new Random(1)), null, Map.of()).status())
                .as("a guessed token (e.g. for the CPU seat) matches no participant").isEqualTo(404);
        assertThat(api.send("GET", path, other.authorization(), null, Map.of()).status())
                .as("another match's token gives no access").isEqualTo(404);
        Response foreignCommand = api.send("POST", path + "/draft-picks", other.authorization(),
                Map.of("setNumber", 1, "pickNumber", 2, "characterId", offered), Map.of());
        assertThat(foreignCommand.status()).isEqualTo(404);
        assertThat(foreignCommand.body().get("code").asString()).isEqualTo("match-not-found");
        assertThat(api.send("GET", "/api/matches/" + player.matchId() + "?token=" + player.token(), null, null, Map.of())
                .status()).as("tokens are only accepted in the Authorization header").isEqualTo(401);
    }

    @Test
    void unknownOrMissingModesAreRejectedAndCreateNothing() {
        long before = matches.count();

        Response unknown = api.createMatch("BEST_OF_NINE", null);
        Response missing = api.send("POST", "/api/matches", null, Map.of(), Map.of());

        assertThat(unknown.status()).isEqualTo(400);
        assertThat(missing.status()).isEqualTo(400);
        assertThat(missing.header("Content-Type")).startsWith("application/problem+json");
        assertThat(matches.count()).isEqualTo(before);
    }

    @Test
    void creationRetryWithIdempotencyKeyReturnsTheSameMatchWithAFreshToken(CapturedOutput output) {
        String key = UUID.randomUUID() + "-" + UUID.randomUUID();
        Response first = api.createMatch("QUICK_DUEL", key);
        Response retry = api.createMatch("QUICK_DUEL", key);

        assertThat(first.status()).isEqualTo(201);
        assertThat(retry.status()).isEqualTo(200);
        assertThat(retry.body().get("matchId")).isEqualTo(first.body().get("matchId"));
        String oldToken = first.body().get("participantToken").asString();
        String newToken = retry.body().get("participantToken").asString();
        assertThat(newToken).isNotEqualTo(oldToken);
        UUID matchId = UUID.fromString(first.body().get("matchId").asString());
        assertThat(api.view(new Player(matchId, oldToken)).status()).as("the earlier token is invalidated").isEqualTo(404);
        assertThat(api.view(new Player(matchId, newToken)).status()).isEqualTo(200);
        Response afterUse = api.createMatch("QUICK_DUEL", key);
        assertThat(afterUse.status()).as("a used token is never replaced").isEqualTo(409);
        assertThat(afterUse.body().get("code").asString()).isEqualTo("creation-replay-expired");
        assertThat(afterUse.raw()).doesNotContain(newToken);
        assertThat(api.view(new Player(matchId, newToken)).status()).isEqualTo(200);
        assertThat(api.createMatch("QUICK_DUEL", "short").status()).isEqualTo(400);
        assertThat(api.createMatch("QUICK_DUEL", "0".repeat(40)).status()).as("obviously non-random key").isEqualTo(400);
        assertThat(output.getAll()).doesNotContain(key, oldToken, newToken);
    }

    @Test
    void legacyMatchesCannotBeResumed() {
        UUID legacy = UUID.randomUUID();
        jdbc.update("INSERT INTO matches (id, mode, status) VALUES (?, 'QUICK_DUEL', 'LEGACY')", legacy);

        Response response = api.send("GET", "/api/matches/" + legacy,
                "Bearer " + HttpApiClient.randomToken(new Random(2)), null, Map.of());

        assertThat(response.status()).isEqualTo(404);
        assertThat(jdbc.queryForObject("SELECT status FROM matches WHERE id = ?", String.class, legacy))
                .as("legacy rows are kept untouched").isEqualTo("LEGACY");
    }

    @Test
    void staleAndWrongPhaseCommandsAreRejectedWithProblems() {
        Player player = api.createQuickDuel();

        Response stale = api.command(player, "draft-picks", Map.of("setNumber", 1, "pickNumber", 3, "characterId", "x"));
        Response wrongPhase = api.command(player, "duel-submissions",
                Map.of("setNumber", 1, "duelNumber", 1, "characterId", "x", "stance", "ATTACK"));
        Response notOffered = api.command(player, "draft-picks",
                Map.of("setNumber", 1, "pickNumber", 1, "characterId", "no-such-character"));

        assertThat(stale.status()).isEqualTo(409);
        assertThat(stale.body().get("code").asString()).isEqualTo("stale-position");
        assertThat(wrongPhase.status()).isEqualTo(409);
        assertThat(wrongPhase.body().get("code").asString()).isEqualTo("wrong-phase");
        assertThat(notOffered.status()).isEqualTo(422);
        assertThat(notOffered.body().get("code").asString()).isEqualTo("character-not-offered");
        assertThat(notOffered.raw()).doesNotContain("no-such-character");
    }

    private static Set<String> keys(JsonNode node) {
        Set<String> keys = new HashSet<>();
        node.properties().forEach(entry -> keys.add(entry.getKey()));
        return keys;
    }

    private static List<String> ids(JsonNode array, String nested) {
        List<String> ids = new ArrayList<>();
        array.forEach(item -> ids.add((nested == null ? item : item.get(nested)).get("id").asString()));
        return ids;
    }
}
