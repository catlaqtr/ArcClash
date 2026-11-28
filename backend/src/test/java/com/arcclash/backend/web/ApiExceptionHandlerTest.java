package com.arcclash.backend.web;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.match.controller.MatchDraftController;
import com.arcclash.backend.match.exception.MatchDataCorruptionException;
import com.arcclash.backend.match.exception.MatchNotFoundException;
import com.arcclash.backend.match.exception.MatchStateConflictException;
import com.arcclash.backend.match.service.MatchDraftPickService;
import com.arcclash.backend.match.service.MatchDraftService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.util.UUID;

import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.startsWith;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(MatchDraftController.class)
class ApiExceptionHandlerTest {

    private static final UUID MATCH = UUID.randomUUID();
    private static final String OFFER_BODY = "{\"playerSide\":\"PLAYER_ONE\",\"setNumber\":1,\"pickNumber\":1}";

    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private MatchDraftService draftService;
    @MockitoBean
    private MatchDraftPickService pickService;

    private ResultActions requestOffers(String body) throws Exception {
        return mockMvc.perform(post("/api/matches/{id}/draft/offers", MATCH)
                .contentType(MediaType.APPLICATION_JSON).content(body));
    }

    /**
     * Uses thenAnswer rather than thenThrow: thenThrow refills the stack trace at the mock call,
     * which would hide whether the exception originated in ArcClash code or in a library.
     */
    private void offersThrow(RuntimeException exception) {
        when(draftService.getOrCreateDraftOffers(eq(MATCH), eq(PlayerSide.PLAYER_ONE), anyInt(), anyInt()))
                .thenAnswer(invocation -> {
                    throw exception;
                });
    }

    private static IllegalArgumentException libraryIllegalArgument() {
        try {
            UUID.fromString("not-a-uuid");
            throw new AssertionError("expected a library exception");
        } catch (IllegalArgumentException fromJdk) {
            return fromJdk;
        }
    }

    @Test
    void applicationIllegalArgumentReturnsItsMessage() throws Exception {
        offersThrow(new IllegalArgumentException("set number must be between 1 and 1 for this match"));

        requestOffers(OFFER_BODY).andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("set number must be between 1 and 1 for this match"));
    }

    @Test
    void libraryIllegalArgumentMessageIsNotLeaked() throws Exception {
        offersThrow(libraryIllegalArgument());

        requestOffers(OFFER_BODY).andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("invalid request"));
    }

    @Test
    void gameStateViolationIsAConflict() throws Exception {
        offersThrow(new IllegalStateException("character has already been played this set"));

        requestOffers(OFFER_BODY).andExpect(status().isConflict())
                .andExpect(jsonPath("$.error").value("character has already been played this set"));
    }

    @Test
    void libraryIllegalStateIsAGenericServerError() throws Exception {
        IllegalStateException fromLibrary;
        try {
            java.util.List.of(1).iterator().remove();
            throw new AssertionError("expected an exception");
        } catch (UnsupportedOperationException unsupported) {
            fromLibrary = new IllegalStateException("internal detail");
            fromLibrary.setStackTrace(unsupported.getStackTrace());
        }
        offersThrow(fromLibrary);

        requestOffers(OFFER_BODY).andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.error").value("internal server error"));
    }

    @Test
    void explicitConflictAndNotFound() throws Exception {
        offersThrow(new MatchStateConflictException("match is not in the drafting phase"));
        requestOffers(OFFER_BODY).andExpect(status().isConflict())
                .andExpect(jsonPath("$.error").value("match is not in the drafting phase"));
    }

    @Test
    void unknownMatchIsNotFound() throws Exception {
        offersThrow(new MatchNotFoundException());
        requestOffers(OFFER_BODY).andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("match not found"));
    }

    @Test
    void concurrentDuplicateWriteIsAConflictWithoutDatabaseDetails() throws Exception {
        offersThrow(new DataIntegrityViolationException("duplicate key value violates unique constraint \"x\""));

        requestOffers(OFFER_BODY).andExpect(status().isConflict())
                .andExpect(jsonPath("$.error")
                        .value("the request conflicts with the current match state; reload and try again"));
    }

    @Test
    void corruptDataIsAGenericServerError() throws Exception {
        offersThrow(new MatchDataCorruptionException("stored draft of match 123 is inconsistent"));

        requestOffers(OFFER_BODY).andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.error").value("internal server error"));
    }

    @Test
    void malformedJsonIsRejected() throws Exception {
        requestOffers("{not json").andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("malformed request body"));
        requestOffers("{\"playerSide\":\"HACKER\",\"setNumber\":1,\"pickNumber\":1}")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("malformed request body"));
    }

    @Test
    void beanValidationErrorsNameTheFields() throws Exception {
        // Constraint texts are localized by the validator, so only the field names are asserted.
        requestOffers("{\"setNumber\":0,\"pickNumber\":9}").andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value(allOf(
                        startsWith("pickNumber "), containsString("; playerSide "), containsString("; setNumber "))));
    }

    @Test
    void invalidPathVariableDoesNotEchoInput() throws Exception {
        mockMvc.perform(post("/api/matches/{id}/draft/offers", "not-a-uuid")
                        .contentType(MediaType.APPLICATION_JSON).content(OFFER_BODY))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("invalid value for 'matchId'"));
    }
}
