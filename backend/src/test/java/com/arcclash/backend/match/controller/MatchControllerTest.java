
package com.arcclash.backend.match.controller;

import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.game.match.MatchStatus;
import com.arcclash.backend.match.dto.MatchResponse;
import com.arcclash.backend.match.service.MatchService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;
import com.arcclash.backend.match.exception.MatchNotFoundException;

import java.time.OffsetDateTime;
import java.util.UUID;

import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(MatchController.class)
class MatchControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private MatchService matchService;

    @Test
    void createMatchWithoutMode() throws Exception {

        mockMvc.perform(
                        post("/api/matches")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("{}")
                )
                .andExpect(status().isBadRequest());
    }
    @Test
    void createMatchSuccessfully() throws Exception {

        UUID id = UUID.randomUUID();

        when(matchService.createMatch(MatchMode.QUICK_DUEL))
                .thenReturn(id);

        mockMvc.perform(
                        post("/api/matches")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("{\"mode\":\"QUICK_DUEL\"}")
                )
                .andExpect(status().isCreated())
                .andExpect(content().string("\"" + id + "\""));
    }



    @Test
    void getMatchSuccessfully() throws Exception {
        UUID id = UUID.randomUUID();

        MatchResponse response = new MatchResponse(
                id,
                MatchMode.QUICK_DUEL,
                0,
                0,
                false,
                OffsetDateTime.now(),
                MatchStatus.CREATED
        );
        when(matchService.getMatch(id))
                .thenReturn(response);
        mockMvc.perform(get("/api/matches/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.mode").value("QUICK_DUEL"))
                .andExpect(jsonPath("$.status").value("CREATED"));
    }
    @Test
    void getMatchNotFound() throws Exception {
        UUID id = UUID.randomUUID();


        when(matchService.getMatch(id)).thenThrow(new MatchNotFoundException());
        mockMvc.perform(get("/api/matches/{id}", id))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("match not found"));
    }

    @Test
    void illegalLifecycleTransitionIsAConflict() throws Exception {
        UUID id = UUID.randomUUID();
        doThrow(new IllegalStateException("drafting can only start for a newly created match"))
                .when(matchService).startDrafting(id);

        mockMvc.perform(post("/api/matches/{id}/start-drafting", id))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.error").value("drafting can only start for a newly created match"));
    }

    @Test
    void createMatchWithUnknownModeIsRejected() throws Exception {
        mockMvc.perform(post("/api/matches").contentType(MediaType.APPLICATION_JSON).content("{\"mode\":\"HACK\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("malformed request body"));
    }


}
