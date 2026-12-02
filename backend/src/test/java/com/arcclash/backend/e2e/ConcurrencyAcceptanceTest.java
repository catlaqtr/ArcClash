package com.arcclash.backend.e2e;

import com.arcclash.backend.TestcontainersConfiguration;
import com.arcclash.backend.e2e.HttpApiClient.Command;
import com.arcclash.backend.e2e.HttpApiClient.Player;
import com.arcclash.backend.e2e.HttpApiClient.Response;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.match.entity.MatchDuelEntity;
import com.arcclash.backend.match.repository.MatchDraftPickRepository;
import com.arcclash.backend.match.repository.MatchDuelRepository;
import com.arcclash.backend.match.repository.MatchDuelSubmissionRepository;
import com.arcclash.backend.match.repository.MatchParticipantRepository;
import com.arcclash.backend.match.repository.MatchRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Import;
import tools.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntFunction;

import static org.assertj.core.api.Assertions.assertThat;

/** Concurrent HTTP requests can never resolve a duel twice or consume a resource twice. */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import(TestcontainersConfiguration.class)
class ConcurrencyAcceptanceTest {

    private static final int THREADS = 8;

    @LocalServerPort
    private int port;
    @Autowired
    private MatchRepository matches;
    @Autowired
    private MatchParticipantRepository participants;
    @Autowired
    private MatchDraftPickRepository picks;
    @Autowired
    private MatchDuelRepository duels;
    @Autowired
    private MatchDuelSubmissionRepository submissions;

    private HttpApiClient api;

    @BeforeEach
    void setUp() {
        api = new HttpApiClient(port);
    }

    private static <T> List<T> concurrently(int threads, IntFunction<T> call) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(threads);
        try {
            CountDownLatch start = new CountDownLatch(1);
            List<Future<T>> futures = new ArrayList<>();
            for (int i = 0; i < threads; i++) {
                int index = i;
                Callable<T> task = () -> {
                    start.await();
                    return call.apply(index);
                };
                futures.add(executor.submit(task));
            }
            start.countDown();
            List<T> results = new ArrayList<>();
            for (Future<T> future : futures) {
                results.add(future.get());
            }
            return results;
        } finally {
            executor.shutdownNow();
        }
    }

    /** Plays legal commands until the match waits for a duel submission. */
    private JsonNode advanceToDuel(Player player, Random random) {
        JsonNode view = api.view(player).body();
        while (!view.get("awaiting").asString().equals("YOUR_DUEL_SUBMISSION")) {
            Command command = HttpApiClient.nextCommand(view, random);
            view = api.command(player, command.action(), command.body()).body();
        }
        return view;
    }

    private long resolvedDuels(UUID matchId) {
        return duels.findAllByMatchIdOrderBySetNumberAscDuelNumberAsc(matchId).stream()
                .filter(MatchDuelEntity::isResolved).count();
    }

    @Test
    void identicalConcurrentSubmissionsResolveTheDuelExactlyOnce() throws Exception {
        Player player = api.createQuickDuel();
        JsonNode view = advanceToDuel(player, new Random(3));
        Command submission = HttpApiClient.nextCommand(view, new Random(4));

        List<Response> responses = concurrently(THREADS, i -> api.command(player, submission.action(), submission.body()));

        assertThat(responses).allSatisfy(r -> assertThat(r.status()).as(r.raw()).isEqualTo(200));
        assertThat(responses).extracting(Response::body).as("every retry sees the same outcome").containsOnly(responses.getFirst().body());
        assertThat(resolvedDuels(player.matchId())).isEqualTo(1);
        UUID duelOne = duels.findAllByMatchIdOrderBySetNumberAscDuelNumberAsc(player.matchId()).getFirst().getId();
        assertThat(submissions.findAllByMatchId(player.matchId()).stream().filter(s -> s.getDuelId().equals(duelOne)))
                .as("exactly one submission per side for the duel").hasSize(2);
    }

    @Test
    void differentConcurrentSubmissionsAcceptExactlyOne() throws Exception {
        Player player = api.createQuickDuel();
        JsonNode view = advanceToDuel(player, new Random(5));
        List<String> fighters = new ArrayList<>();
        view.get("roster").forEach(entry -> fighters.add(entry.get("character").get("id").asString()));
        String magicId = view.get("magic").get("selected").get(0).get("card").get("id").asString();

        List<Response> responses = concurrently(fighters.size(), i -> {
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("setNumber", 1);
            body.put("duelNumber", 1);
            body.put("characterId", fighters.get(i));
            body.put("stance", "SPEED");
            body.put("magicId", magicId);
            return api.command(player, "duel-submissions", body);
        });

        assertThat(responses.stream().filter(r -> r.status() == 200)).hasSize(1);
        assertThat(responses.stream().filter(r -> r.status() != 200)).allSatisfy(r -> {
            assertThat(r.status()).isEqualTo(409);
            assertThat(r.body().get("code").asString()).isIn("already-submitted", "concurrent-update");
        });
        assertThat(resolvedDuels(player.matchId())).isEqualTo(1);
        assertThat(submissions.findAllByMatchId(player.matchId()).stream()
                .filter(s -> s.getPlayerSide() == PlayerSide.PLAYER_ONE && magicId.equals(s.getMagicId())))
                .as("the magic card is consumed once").hasSize(1);
    }

    @Test
    void identicalConcurrentDraftPicksStoreOnePick() throws Exception {
        Player player = api.createQuickDuel();
        JsonNode view = api.view(player).body();
        Command pick = HttpApiClient.nextCommand(view, new Random(6));

        List<Response> responses = concurrently(THREADS, i -> api.command(player, pick.action(), pick.body()));

        assertThat(responses).allSatisfy(r -> assertThat(r.status()).isEqualTo(200));
        assertThat(picks.findAllByMatchIdOrderBySetNumberAscPickNumberAsc(player.matchId()).stream()
                .filter(p -> p.getPlayerSide() == PlayerSide.PLAYER_ONE)).hasSize(1);
    }

    @Test
    void concurrentCreationsWithOneIdempotencyKeyCreateOneMatch() throws Exception {
        String key = UUID.randomUUID() + "-" + UUID.randomUUID();
        long before = matches.count();

        List<Response> responses = concurrently(5, i -> api.createMatch("QUICK_DUEL", key));

        assertThat(responses).allSatisfy(r -> assertThat(r.status()).as(r.raw()).isIn(200, 201));
        assertThat(new HashSet<>(responses.stream().map(r -> r.body().get("matchId").asString()).toList())).hasSize(1);
        assertThat(matches.count()).isEqualTo(before + 1);
        UUID matchId = UUID.fromString(responses.getFirst().body().get("matchId").asString());
        long workingTokens = responses.stream()
                .map(r -> api.view(new Player(matchId, r.body().get("participantToken").asString())).status())
                .filter(status -> status == 200).count();
        assertThat(workingTokens).as("only the most recently issued token is valid").isEqualTo(1);
        assertThat(participants.findAllByMatchId(matchId)).hasSize(2);
        assertThat(api.createMatch("QUICK_DUEL", key).status()).as("the token is in use now").isEqualTo(409);
    }

    /**
     * A creation retry racing the token's first use: either the use wins (the retry is refused) or
     * the retry wins (the old token is refused). Never both, so a key cannot take over a match whose
     * owner already acts on it, and exactly one token works afterwards.
     */
    @Test
    void creationRetriesRacingTheFirstUseNeverLeaveTwoWorkingTokens() throws Exception {
        for (int round = 0; round < 5; round++) {
            String key = UUID.randomUUID() + "-" + UUID.randomUUID();
            Response created = api.createMatch("QUICK_DUEL", key);
            Player owner = new Player(UUID.fromString(created.body().get("matchId").asString()),
                    created.body().get("participantToken").asString());

            List<Response> responses = concurrently(THREADS,
                    i -> i % 2 == 0 ? api.view(owner) : api.createMatch("QUICK_DUEL", key));

            List<Response> uses = new ArrayList<>();
            List<Response> retries = new ArrayList<>();
            for (int i = 0; i < responses.size(); i++) {
                (i % 2 == 0 ? uses : retries).add(responses.get(i));
            }
            assertThat(uses).allSatisfy(r -> assertThat(r.status()).as(r.raw()).isIn(200, 404));
            assertThat(retries).allSatisfy(r -> assertThat(r.status()).as(r.raw()).isIn(200, 409));
            boolean ownerWon = uses.stream().anyMatch(r -> r.status() == 200);
            boolean retryWon = retries.stream().anyMatch(r -> r.status() == 200);
            assertThat(ownerWon).as("the owner's use and a token replacement exclude each other").isNotEqualTo(retryWon);

            List<String> candidates = new ArrayList<>(List.of(owner.token()));
            retries.stream().filter(r -> r.status() == 200)
                    .forEach(r -> candidates.add(r.body().get("participantToken").asString()));
            long working = candidates.stream()
                    .filter(token -> api.view(new Player(owner.matchId(), token)).status() == 200).count();
            assertThat(working).as("exactly one token works").isEqualTo(1);
            assertThat(api.view(owner).status()).isEqualTo(ownerWon ? 200 : 404);
        }
    }

    /**
     * Every view is read from one consistent snapshot, even while commands on the same match
     * commit concurrently: the score always matches the listed duels and the phase always matches
     * what the view offers.
     */
    @Test
    void viewsReadDuringConcurrentCommandsAreInternallyConsistent() throws Exception {
        Player player = api.createQuickDuel();
        AtomicBoolean finished = new AtomicBoolean();
        AtomicInteger checkedViews = new AtomicInteger();
        ExecutorService readers = Executors.newFixedThreadPool(4);
        try {
            List<Future<?>> readerResults = new ArrayList<>();
            for (int r = 0; r < 4; r++) {
                readerResults.add(readers.submit(() -> {
                    while (!finished.get()) {
                        Response response = api.view(player);
                        assertThat(response.status()).as(response.raw()).isEqualTo(200);
                        assertInternallyConsistent(response.body());
                        checkedViews.incrementAndGet();
                    }
                    return null;
                }));
            }
            JsonNode view = api.view(player).body();
            Random random = new Random(11);
            while (!view.get("awaiting").asString().equals("NOTHING")) {
                Command command = HttpApiClient.nextCommand(view, random);
                Response response = api.command(player, command.action(), command.body());
                assertThat(response.status()).as(response.raw()).isEqualTo(200);
                view = response.body();
            }
            finished.set(true);
            for (Future<?> result : readerResults) {
                result.get();
            }
        } finally {
            finished.set(true);
            readers.shutdownNow();
        }
        assertThat(checkedViews.get()).isPositive();
    }

    private static void assertInternallyConsistent(JsonNode view) {
        String status = view.get("status").asString();
        int set = view.get("setNumber").asInt();
        int resolvedInSet = 0;
        for (JsonNode duel : view.get("duels")) {
            if (duel.get("setNumber").asInt() == set) {
                resolvedInSet++;
            }
        }
        JsonNode score = view.get("score");
        assertThat(score.get("yourDuelWins").asInt() + score.get("opponentDuelWins").asInt())
                .as("score matches the resolved duels: %s", view).isEqualTo(resolvedInSet);
        switch (status) {
            case "DRAFTING" -> {
                assertThat(view.get("draft").get("currentOffer")).as("offer: %s", view).hasSize(3);
                assertThat(view.get("roster")).hasSize(view.get("draft").get("pickNumber").asInt() - 1);
            }
            case "MAGIC_SELECTION" -> assertThat(view.get("roster")).as("roster: %s", view).hasSize(5);
            case "EVENT_SELECTION" -> {
                assertThat(view.get("eventChoice")).as("event choice: %s", view).hasSize(2);
                assertThat(view.get("duelNumber").asInt()).isEqualTo(resolvedInSet);
            }
            case "AWAITING_DUEL_SUBMISSION" -> {
                assertThat(view.get("duelNumber").asInt()).as("open duel: %s", view).isEqualTo(resolvedInSet + 1);
                assertThat(view.get("magic").get("selected")).hasSize(2);
            }
            case "MATCH_COMPLETE" -> assertThat(view.get("winner").isNull()).isFalse();
            default -> throw new AssertionError("unexpected status " + status);
        }
    }
}
