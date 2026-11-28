package com.arcclash.backend.match;

import com.arcclash.backend.TestcontainersConfiguration;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.match.service.MatchDraftPickService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

/**
 * End-to-end HTTP behaviour against PostgreSQL, including regressions for the failures found in
 * the 2026-11-28 audit (HTTP 500s, leaked library messages, unbounded set numbers).
 */
@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class MatchApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private MatchDraftPickService picks;

    private record Response(int status, String body) {
    }

    private Response post(String url, String json) throws Exception {
        var request = org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post(url);
        if (json != null) {
            request = request.contentType(MediaType.APPLICATION_JSON).content(json);
        }
        MvcResult result = mockMvc.perform(request).andReturn();
        return new Response(result.getResponse().getStatus(), result.getResponse().getContentAsString());
    }

    private UUID createDraftingMatch(String mode) throws Exception {
        Response created = post("/api/matches", "{\"mode\":\"" + mode + "\"}");
        assertThat(created.status()).isEqualTo(201);
        UUID id = UUID.fromString(objectMapper.readValue(created.body(), String.class));
        assertThat(post("/api/matches/" + id + "/start-drafting", null).status()).isEqualTo(204);
        return id;
    }

    private static String offerRequest(int setNumber, int pickNumber) {
        return "{\"playerSide\":\"PLAYER_ONE\",\"setNumber\":" + setNumber + ",\"pickNumber\":" + pickNumber + "}";
    }

    private static String pickRequest(int pickNumber, String characterId) {
        return "{\"playerSide\":\"PLAYER_ONE\",\"setNumber\":1,\"pickNumber\":" + pickNumber
                + ",\"characterId\":\"" + characterId + "\"}";
    }

    @Test
    void repeatedLifecycleTransitionIsAConflictNotAServerError() throws Exception {
        UUID id = createDraftingMatch("QUICK_DUEL");

        Response again = post("/api/matches/" + id + "/start-drafting", null);

        assertThat(again.status()).isEqualTo(409);
        assertThat(again.body()).contains("drafting can only start for a newly created match");
    }

    @Test
    void setNumbersBeyondTheModeAreRejectedCleanly() throws Exception {
        UUID quick = createDraftingMatch("QUICK_DUEL");
        UUID championship = createDraftingMatch("CHAMPIONSHIP");

        Response quickSetTwo = post("/api/matches/" + quick + "/draft/offers", offerRequest(2, 1));
        Response championshipSetFour = post("/api/matches/" + championship + "/draft/offers", offerRequest(4, 1));

        assertThat(quickSetTwo.status()).isEqualTo(400);
        assertThat(quickSetTwo.body()).contains("set number must be between 1 and 1");
        assertThat(championshipSetFour.status()).isEqualTo(400);
        assertThat(championshipSetFour.body()).contains("set number must be between 1 and 3")
                .doesNotContain("bound must be positive");
    }

    @Test
    void unknownMatchIsNotFound() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/matches/{id}", UUID.randomUUID())).andReturn();

        assertThat(result.getResponse().getStatus()).isEqualTo(404);
        assertThat(result.getResponse().getContentAsString()).contains("match not found");
    }

    @Test
    void concurrentFirstOfferRequestsNeverFailWithAServerError() throws Exception {
        UUID id = createDraftingMatch("QUICK_DUEL");

        List<Response> responses = concurrently(8, i -> post("/api/matches/" + id + "/draft/offers", offerRequest(1, 1)));

        assertThat(responses).extracting(Response::status).allMatch(status -> status == 200 || status == 409);
        List<String> successfulBodies = responses.stream().filter(r -> r.status() == 200).map(Response::body).toList();
        assertThat(successfulBodies).isNotEmpty();
        assertThat(successfulBodies).as("every successful request sees the same stored offer")
                .allMatch(body -> body.equals(successfulBodies.getFirst()));
    }

    @Test
    void concurrentPicksForTheSameSlotRecordExactlyOnePick() throws Exception {
        UUID id = createDraftingMatch("QUICK_DUEL");
        Response offer = post("/api/matches/" + id + "/draft/offers", offerRequest(1, 1));
        List<String> options = List.of(objectMapper.readValue(offer.body(), String[].class));

        List<Response> responses = concurrently(3, i -> post("/api/matches/" + id + "/draft/picks",
                pickRequest(1, options.get(i))));

        assertThat(responses).extracting(Response::status).containsOnly(204, 409);
        assertThat(responses).filteredOn(r -> r.status() == 204).hasSize(1);
        assertThat(picks.getSetCharacterIds(id, PlayerSide.PLAYER_ONE, 1)).hasSize(1);
    }

    @FunctionalInterface
    private interface Call {
        Response run(int index) throws Exception;
    }

    private static List<Response> concurrently(int threads, Call call) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(threads);
        try {
            CountDownLatch start = new CountDownLatch(1);
            List<Future<Response>> futures = new ArrayList<>();
            for (int i = 0; i < threads; i++) {
                int index = i;
                futures.add(executor.submit(() -> {
                    start.await();
                    return call.run(index);
                }));
            }
            start.countDown();
            List<Response> responses = new ArrayList<>();
            for (Future<Response> future : futures) {
                responses.add(future.get());
            }
            return responses;
        } finally {
            executor.shutdownNow();
        }
    }
}
