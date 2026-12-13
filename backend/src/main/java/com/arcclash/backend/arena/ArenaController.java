package com.arcclash.backend.arena;

import com.arcclash.backend.arena.ArenaRequests.AbandonRequest;
import com.arcclash.backend.arena.ArenaRequests.CharacterPickRequest;
import com.arcclash.backend.arena.ArenaRequests.CreateRunRequest;
import com.arcclash.backend.arena.ArenaRequests.EncounterRequest;
import com.arcclash.backend.arena.ArenaRequests.MagicPickRequest;
import com.arcclash.backend.arena.ArenaResponses.CreateRunResponse;
import com.arcclash.backend.arena.ArenaResponses.EncounterResponse;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.match.controller.MatchController;
import com.arcclash.backend.match.service.MatchViewService;
import jakarta.validation.Valid;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.UUID;

/**
 * Draft Arena API (E9, development content). Every run-specific endpoint requires
 * {@code Authorization: Bearer <run token>} (prototype authorization, ADR-0002); encounters are
 * played through the match API with their own match token. Responses are never cacheable.
 */
@RestController
@RequestMapping("/api/arena/runs")
public class ArenaController {
    private final ArenaService arena;
    private final ArenaViewService views;
    private final MatchViewService matchViews;

    public ArenaController(ArenaService arena, ArenaViewService views, MatchViewService matchViews) {
        this.arena = arena;
        this.views = views;
        this.matchViews = matchViews;
    }

    @PostMapping
    public ResponseEntity<CreateRunResponse> create(
            @Valid @RequestBody CreateRunRequest request,
            @RequestHeader(name = MatchController.IDEMPOTENCY_KEY, required = false) String idempotencyKey) {
        ArenaService.CreatedRun created = arena.create(request.developmentPack(), idempotencyKey);
        return ResponseEntity.status(created.replayed() ? HttpStatus.OK : HttpStatus.CREATED)
                .location(URI.create("/api/arena/runs/" + created.runId()))
                .cacheControl(CacheControl.noStore())
                .body(new CreateRunResponse(created.runId(), created.participantToken(), "Bearer",
                        views.viewFor(created.runId())));
    }

    @GetMapping("/{runId}")
    public ResponseEntity<ArenaView> get(@PathVariable UUID runId,
                                         @RequestHeader(name = HttpHeaders.AUTHORIZATION, required = false) String authorization) {
        return noStore(views.view(runId, authorization));
    }

    @PostMapping("/{runId}/character-picks")
    public ResponseEntity<ArenaView> pickCharacter(@PathVariable UUID runId,
                                                   @RequestHeader(name = HttpHeaders.AUTHORIZATION, required = false) String authorization,
                                                   @Valid @RequestBody CharacterPickRequest request) {
        arena.pickCharacter(runId, authorization, request.pickNumber(), request.characterId());
        return noStore(views.viewFor(runId));
    }

    @PostMapping("/{runId}/magic-picks")
    public ResponseEntity<ArenaView> pickMagic(@PathVariable UUID runId,
                                               @RequestHeader(name = HttpHeaders.AUTHORIZATION, required = false) String authorization,
                                               @Valid @RequestBody MagicPickRequest request) {
        arena.pickMagic(runId, authorization, request.pickNumber(), request.magicId());
        return noStore(views.viewFor(runId));
    }

    @PostMapping("/{runId}/encounters")
    public ResponseEntity<EncounterResponse> openEncounter(@PathVariable UUID runId,
                                                           @RequestHeader(name = HttpHeaders.AUTHORIZATION, required = false) String authorization,
                                                           @Valid @RequestBody EncounterRequest request) {
        ArenaService.OpenedEncounter opened = arena.openEncounter(runId, authorization, request.encounterNumber());
        return ResponseEntity.ok().cacheControl(CacheControl.noStore())
                .body(new EncounterResponse(runId, opened.encounterNumber(), opened.matchId(),
                        opened.participantToken(), "Bearer", views.viewFor(runId),
                        matchViews.viewFor(opened.matchId(), PlayerSide.PLAYER_ONE)));
    }

    @PostMapping("/{runId}/abandon")
    public ResponseEntity<ArenaView> abandon(@PathVariable UUID runId,
                                             @RequestHeader(name = HttpHeaders.AUTHORIZATION, required = false) String authorization,
                                             @Valid @RequestBody AbandonRequest request) {
        arena.abandon(runId, authorization, request.confirm());
        return noStore(views.viewFor(runId));
    }

    private static <T> ResponseEntity<T> noStore(T body) {
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(body);
    }
}
