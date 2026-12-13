package com.arcclash.backend.e2e;

import com.arcclash.backend.TestcontainersConfiguration;
import com.arcclash.backend.e2e.HttpApiClient.Player;
import com.arcclash.backend.e2e.HttpApiClient.Response;
import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.game.ruleset.StarterContent;
import com.arcclash.backend.match.access.ParticipantTokens;
import com.arcclash.backend.match.repository.MatchParticipantRepository;
import com.arcclash.backend.match.repository.MatchRepository;
import com.arcclash.backend.match.service.MatchCreationService;
import com.arcclash.backend.match.service.MatchCreationService.CreatedMatch;
import com.arcclash.backend.match.service.MatchModePolicy;
import com.arcclash.backend.match.service.MatchProgression;
import com.arcclash.backend.match.service.MatchStateStore;
import com.arcclash.backend.match.snapshot.GameSnapshotCodec;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.support.TransactionTemplate;
import tools.jackson.databind.JsonNode;

import java.time.Clock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * {@code GET /api/content/current} over real HTTP (owner decision B1): public, read-only, the same
 * content new matches pin, and separate from match snapshots, so an existing match keeps
 * rendering its own pinned content.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import(TestcontainersConfiguration.class)
class ContentApiAcceptanceTest {

    @LocalServerPort
    private int port;
    @Autowired
    private MatchRepository matches;
    @Autowired
    private MatchParticipantRepository participants;
    @Autowired
    private MatchStateStore store;
    @Autowired
    private MatchProgression progression;
    @Autowired
    private MatchModePolicy modes;
    @Autowired
    private ParticipantTokens tokens;
    @Autowired
    private GameSnapshotCodec codec;
    @Autowired
    private TransactionTemplate transactions;
    @Autowired
    private com.arcclash.backend.ruleset.development.DevelopmentContent development;
    @Autowired
    private com.arcclash.backend.ruleset.RulesetDocumentStore rulesets;
    @Autowired
    private com.arcclash.backend.match.snapshot.ContractV3Codec v3Codec;
    @Autowired
    private Clock clock;

    private HttpApiClient api;

    @BeforeEach
    void setUp() {
        api = new HttpApiClient(port);
    }

    @Test
    void contentIsPublicAndDescribesWhatNewMatchesPin() {
        Response content = api.send("GET", "/api/content/current", null, null, Map.of());

        assertThat(content.status()).isEqualTo(200);
        assertThat(content.header("Content-Type")).startsWith("application/json");
        assertThat(content.header("Cache-Control")).isEqualTo("no-cache");
        JsonNode body = content.body();
        assertThat(body.get("rulesetVersion").asString()).isEqualTo("prototype-2");
        assertThat(body.get("characters")).hasSize(21);
        assertThat(body.get("magic")).hasSize(8);
        assertThat(body.get("counterBonus").asInt()).isEqualTo(4);
        assertThat(body.get("rosterSynergies")).hasSize(4);
        assertThat(body.get("battleOrderSynergies")).hasSize(4);
        assertThat(body.get("magic").get(0).get("effects").get(0).has("faction"))
                .as("effect fields that do not apply are omitted").isFalse();

        // A new match pins exactly this content: its magic deck and every drafted card match.
        Player player = api.createQuickDuel();
        JsonNode view = api.view(player).body();
        assertThat(view.get("rulesetVersion").asString()).isEqualTo(body.get("rulesetVersion").asString());
        JsonNode offered = view.get("draft").get("currentOffer").get(0);
        JsonNode sameCard = find(body.get("characters"), offered.get("id").asString());
        assertThat(sameCard).isEqualTo(offered);
        view = playUntil(player, view, "YOUR_MAGIC_SELECTION");
        assertThat(ids(view.get("magic").get("deck"))).containsExactlyElementsOf(ids(body.get("magic")));
    }

    @Test
    void contentNeedsNoTokenAndIgnoresOne() {
        Response withToken = api.send("GET", "/api/content/current", "Bearer not-a-real-token", null, Map.of());
        Response anonymous = api.send("GET", "/api/content/current", null, null, Map.of());

        assertThat(withToken.status()).isEqualTo(200);
        assertThat(withToken.raw()).isEqualTo(anonymous.raw());
    }

    @Test
    void contentIsReadOnly() {
        Response post = api.send("POST", "/api/content/current", null, Map.of("rulesetVersion", "x"), Map.of());

        assertThat(post.status()).isEqualTo(405);
        assertThat(post.body().get("code").asString()).isEqualTo("method-not-allowed");
    }

    /** A match created with older content keeps it, while the content resource shows the current content. */
    @Test
    void anExistingMatchKeepsItsPinnedContentAfterTheCurrentContentChanged() {
        MatchCreationService olderContent = new MatchCreationService(matches, participants, store, progression, modes,
                tokens, codec, transactions, clock, StarterContent.PROTOTYPE_1, development, rulesets, v3Codec,
                new com.arcclash.backend.game.random.SeededRandomSource(1));
        CreatedMatch created = olderContent.create(MatchMode.QUICK_DUEL, null);
        Player player = new Player(created.matchId(), created.participantToken());

        JsonNode view = api.view(player).body();
        assertThat(view.get("rulesetVersion").asString()).isEqualTo("prototype-1");
        view = playUntil(player, view, "YOUR_MAGIC_SELECTION");
        assertThat(ids(view.get("magic").get("deck"))).contains("dual-momentum", "winters-grasp")
                .doesNotContain("spell-shield", "mirror-curse");
        assertThat(view.get("yourSynergies").get("roster")).as("prototype-1 has no synergies").isEmpty();

        JsonNode current = api.send("GET", "/api/content/current", null, null, Map.of()).body();
        assertThat(current.get("rulesetVersion").asString()).isEqualTo("prototype-2");
        assertThat(ids(current.get("magic"))).contains("spell-shield", "mirror-curse");
    }

    private JsonNode playUntil(Player player, JsonNode view, String awaiting) {
        Random random = new Random(7);
        while (!view.get("awaiting").asString().equals(awaiting)) {
            HttpApiClient.Command command = HttpApiClient.nextCommand(view, random);
            Response response = api.command(player, command.action(), command.body());
            assertThat(response.status()).as(response.raw()).isEqualTo(200);
            view = response.body();
        }
        return view;
    }

    private static JsonNode find(JsonNode cards, String id) {
        for (JsonNode card : cards) {
            if (card.get("id").asString().equals(id)) {
                return card;
            }
        }
        throw new AssertionError("no card " + id);
    }

    private static List<String> ids(JsonNode cards) {
        List<String> ids = new ArrayList<>();
        cards.forEach(card -> ids.add(card.get("id").asString()));
        return ids;
    }
}
