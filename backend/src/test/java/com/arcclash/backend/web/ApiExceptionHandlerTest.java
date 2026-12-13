package com.arcclash.backend.web;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.game.rules.GameRuleException;
import com.arcclash.backend.game.rules.RuleViolation;
import com.arcclash.backend.match.access.ParticipantAccess;
import com.arcclash.backend.match.controller.MatchController;
import com.arcclash.backend.match.error.MatchDataCorruptionException;
import com.arcclash.backend.match.error.MatchProblem;
import com.arcclash.backend.match.error.MatchProblemException;
import com.arcclash.backend.match.service.MatchCommandService;
import com.arcclash.backend.match.service.MatchCreationService;
import com.arcclash.backend.match.service.MatchCreationService.CreatedMatch;
import com.arcclash.backend.match.service.MatchViewService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.PessimisticLockingFailureException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.util.UUID;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(MatchController.class)
class ApiExceptionHandlerTest {

    private static final UUID MATCH = UUID.randomUUID();
    private static final String AUTH = "Bearer " + "t".repeat(43);
    private static final String PICK = "{\"setNumber\":1,\"pickNumber\":1,\"characterId\":\"ninja_moon_veil\"}";

    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private MatchCreationService creation;
    @MockitoBean
    private MatchCommandService commands;
    @MockitoBean
    private MatchViewService views;

    private ResultActions pick(String body) throws Exception {
        return mockMvc.perform(post("/api/matches/{id}/draft-picks", MATCH).header(HttpHeaders.AUTHORIZATION, AUTH)
                .contentType(MediaType.APPLICATION_JSON).content(body));
    }

    private void pickThrows(RuntimeException exception) {
        when(commands.draftPick(eq(MATCH), eq(AUTH), any())).thenThrow(exception);
    }

    private static void problem(ResultActions result, int status, String code) throws Exception {
        result.andExpect(status().is(status))
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.type").value("urn:arcclash:problem:" + code))
                .andExpect(jsonPath("$.code").value(code))
                .andExpect(jsonPath("$.status").value(status))
                .andExpect(jsonPath("$.title").isNotEmpty())
                .andExpect(jsonPath("$.detail").isNotEmpty());
    }

    @ParameterizedTest
    @EnumSource(MatchProblem.class)
    void everyTypedProblemHasItsStatusCodeAndFixedDetail(MatchProblem matchProblem) throws Exception {
        pickThrows(new MatchProblemException(matchProblem));

        ResultActions result = pick(PICK);

        problem(result, ApiExceptionHandler.statusOf(matchProblem).value(), matchProblem.code());
        result.andExpect(jsonPath("$.detail").value(matchProblem.detail()))
                .andExpect(jsonPath("$.instance").value("/api/matches/" + MATCH + "/draft-picks"));
    }

    @Test
    void unauthorizedProblemsAdvertiseBearerAuthentication() throws Exception {
        pickThrows(new MatchProblemException(MatchProblem.PARTICIPANT_TOKEN_REQUIRED));

        pick(PICK).andExpect(status().isUnauthorized()).andExpect(header().string(HttpHeaders.WWW_AUTHENTICATE, "Bearer"));
    }

    @ParameterizedTest
    @EnumSource(RuleViolation.class)
    void ruleViolationsAreUnprocessableWithTheirCode(RuleViolation violation) throws Exception {
        pickThrows(new GameRuleException(violation));

        problem(pick(PICK), 422, violation.code());
    }

    @Test
    void concurrentWritesAreConflicts() throws Exception {
        pickThrows(new DataIntegrityViolationException("duplicate key value violates unique constraint (secret)"));
        problem(pick(PICK), 409, "concurrent-update");
        pick(PICK).andExpect(jsonPath("$.detail").value(not(containsString("secret"))));

        pickThrows(new PessimisticLockingFailureException("lock timeout"));
        problem(pick(PICK), 409, "concurrent-update");
    }

    @Test
    void unexpectedExceptionsAreGenericServerErrorsWithoutTheirMessage() throws Exception {
        for (RuntimeException unexpected : new RuntimeException[]{
                new IllegalArgumentException("secret internal detail"),
                new IllegalStateException("secret internal detail"),
                new NullPointerException("secret internal detail"),
                new MatchDataCorruptionException("secret internal detail")}) {
            pickThrows(unexpected);
            ResultActions result = pick(PICK);
            problem(result, 500, "internal-error");
            result.andExpect(content().string(not(containsString("secret"))));
        }
    }

    @Test
    void malformedAndInvalidBodiesAreRejectedWithoutEchoingInput() throws Exception {
        problem(pick("{not json"), 400, "malformed-request");
        problem(pick("{\"setNumber\":1,\"pickNumber\":1,\"characterId\":\"x\",\"extra\":"), 400, "malformed-request");

        ResultActions invalid = pick("{\"setNumber\":0,\"pickNumber\":9}");
        problem(invalid, 400, "invalid-request");
        invalid.andExpect(jsonPath("$.detail").value(containsString("characterId")))
                .andExpect(jsonPath("$.detail").value(containsString("pickNumber")))
                .andExpect(jsonPath("$.detail").value(containsString("setNumber")));

        ResultActions badId = mockMvc.perform(get("/api/matches/{id}", "<script>").header(HttpHeaders.AUTHORIZATION, AUTH));
        problem(badId, 400, "invalid-request");
        // The detail never echoes the value; instance is the URL-encoded request path (RFC 9457).
        badId.andExpect(jsonPath("$.detail").value("The value of 'matchId' has the wrong format."))
                .andExpect(content().string(not(containsString("<script>"))));
    }

    @Test
    void frameworkErrorsAreProblemsToo() throws Exception {
        problem(mockMvc.perform(put("/api/matches/{id}", MATCH)), 405, "method-not-allowed");
        problem(mockMvc.perform(post("/api/matches/{id}/draft-picks", MATCH).header(HttpHeaders.AUTHORIZATION, AUTH)
                .contentType(MediaType.TEXT_PLAIN).content("x")), 415, "unsupported-media-type");
        problem(mockMvc.perform(get("/api/unknown")), 404, "not-found");
    }

    @Test
    void creationReturnsTheTokenOnceWithLocationAndNoStore() throws Exception {
        UUID id = UUID.randomUUID();
        when(creation.create(MatchMode.QUICK_DUEL, null, null, null, null))
                .thenReturn(new CreatedMatch(id, PlayerSide.PLAYER_ONE, "x".repeat(43), false));

        mockMvc.perform(post("/api/matches").contentType(MediaType.APPLICATION_JSON).content("{\"mode\":\"QUICK_DUEL\"}"))
                .andExpect(status().isCreated())
                .andExpect(header().string(HttpHeaders.LOCATION, "/api/matches/" + id))
                .andExpect(header().string(HttpHeaders.CACHE_CONTROL, "no-store"))
                .andExpect(jsonPath("$.matchId").value(id.toString()))
                .andExpect(jsonPath("$.participantToken").value("x".repeat(43)))
                .andExpect(jsonPath("$.tokenType").value("Bearer"));
    }

    @Test
    void permittedCreationReplayIsOkAndPassesTheIdempotencyKey() throws Exception {
        UUID id = UUID.randomUUID();
        String key = "k".repeat(40);
        when(creation.create(MatchMode.QUICK_DUEL, null, null, null, key))
                .thenReturn(new CreatedMatch(id, PlayerSide.PLAYER_ONE, "y".repeat(43), true));

        mockMvc.perform(post("/api/matches").header(MatchController.IDEMPOTENCY_KEY, key)
                        .contentType(MediaType.APPLICATION_JSON).content("{\"mode\":\"QUICK_DUEL\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.participantToken").value("y".repeat(43)));
    }

    @Test
    void commandsForwardTheAuthorizationHeaderAndAreNotCacheable() throws Exception {
        when(commands.draftPick(eq(MATCH), eq(AUTH), any())).thenReturn(new ParticipantAccess(MATCH, PlayerSide.PLAYER_ONE));

        pick(PICK).andExpect(status().isOk()).andExpect(header().string(HttpHeaders.CACHE_CONTROL, "no-store"));

        verify(commands).draftPick(eq(MATCH), eq(AUTH), eq(new MatchCommandService.DraftPick(1, 1, "ninja_moon_veil")));
        verify(views).viewFor(new ParticipantAccess(MATCH, PlayerSide.PLAYER_ONE));
    }

    @Test
    void missingAuthorizationIsPassedOnAsNull() throws Exception {
        when(views.view(MATCH, null)).thenThrow(new MatchProblemException(MatchProblem.PARTICIPANT_TOKEN_REQUIRED));

        problem(mockMvc.perform(get("/api/matches/{id}", MATCH)), 401, "participant-token-required");
    }
}
