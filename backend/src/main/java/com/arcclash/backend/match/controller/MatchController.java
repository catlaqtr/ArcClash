package com.arcclash.backend.match.controller;

import com.arcclash.backend.match.access.ParticipantAccess;
import com.arcclash.backend.match.dto.CreateMatchResponse;
import com.arcclash.backend.match.dto.MatchRequests.CreateMatchRequest;
import com.arcclash.backend.match.dto.MatchRequests.DraftPickRequest;
import com.arcclash.backend.match.dto.MatchRequests.DuelSubmissionRequest;
import com.arcclash.backend.match.dto.MatchRequests.EventChoiceRequest;
import com.arcclash.backend.match.dto.MatchRequests.MagicSelectionRequest;
import com.arcclash.backend.match.service.MatchCommandService;
import com.arcclash.backend.match.service.MatchCommandService.DraftPick;
import com.arcclash.backend.match.service.MatchCommandService.DuelSubmission;
import com.arcclash.backend.match.service.MatchCommandService.EventChoice;
import com.arcclash.backend.match.service.MatchCommandService.MagicSelectionCommand;
import com.arcclash.backend.match.service.MatchCreationService;
import com.arcclash.backend.match.service.MatchCreationService.CreatedMatch;
import com.arcclash.backend.match.service.MatchViewService;
import com.arcclash.backend.match.view.MatchView;
import jakarta.validation.Valid;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import com.arcclash.backend.game.v3.content.ContentDeck;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.UUID;

/**
 * PvE match API. Every match-specific endpoint requires {@code Authorization: Bearer <participant
 * token>}; the token is prototype authorization, not production authentication (ADR-0002).
 * Responses are never cacheable because they contain private player data.
 */
@RestController
@RequestMapping("/api/matches")
public class MatchController {
    public static final String IDEMPOTENCY_KEY = "Idempotency-Key";

    private final MatchCreationService creation;
    private final MatchCommandService commands;
    private final MatchViewService views;

    public MatchController(MatchCreationService creation, MatchCommandService commands, MatchViewService views) {
        this.creation = creation;
        this.commands = commands;
        this.views = views;
    }

    @PostMapping
    public ResponseEntity<CreateMatchResponse> create(
            @Valid @RequestBody CreateMatchRequest request,
            @RequestHeader(name = IDEMPOTENCY_KEY, required = false) String idempotencyKey) {
        CreatedMatch created = creation.create(request.mode(), request.developmentPack(),
                request.deck() == null ? null : new ContentDeck(request.deck().characterIds(), request.deck().magicIds()),
                request.cpu() == null ? null : new MatchCreationService.CpuOptions(request.cpu().difficulty(),
                        request.cpu().personality(), request.cpu().deck()),
                idempotencyKey);
        MatchView view = views.viewFor(created.matchId(), created.seat());
        return ResponseEntity.status(created.replayed() ? HttpStatus.OK : HttpStatus.CREATED)
                .location(URI.create("/api/matches/" + created.matchId()))
                .cacheControl(CacheControl.noStore())
                .body(new CreateMatchResponse(created.matchId(), created.participantToken(), "Bearer", view));
    }

    @GetMapping("/{matchId}")
    public ResponseEntity<MatchView> get(@PathVariable UUID matchId,
                                         @RequestHeader(name = HttpHeaders.AUTHORIZATION, required = false) String authorization) {
        return noStore(views.view(matchId, authorization));
    }

    @PostMapping("/{matchId}/draft-picks")
    public ResponseEntity<MatchView> draftPick(@PathVariable UUID matchId,
                                               @RequestHeader(name = HttpHeaders.AUTHORIZATION, required = false) String authorization,
                                               @Valid @RequestBody DraftPickRequest request) {
        ParticipantAccess caller = commands.draftPick(matchId, authorization,
                new DraftPick(request.setNumber(), request.pickNumber(), request.characterId()));
        return noStore(views.viewFor(caller));
    }

    @PostMapping("/{matchId}/magic-selection")
    public ResponseEntity<MatchView> selectMagic(@PathVariable UUID matchId,
                                                 @RequestHeader(name = HttpHeaders.AUTHORIZATION, required = false) String authorization,
                                                 @Valid @RequestBody MagicSelectionRequest request) {
        ParticipantAccess caller = commands.selectMagic(matchId, authorization,
                new MagicSelectionCommand(request.setNumber(), request.magicIds()));
        return noStore(views.viewFor(caller));
    }

    @PostMapping("/{matchId}/event-choice")
    public ResponseEntity<MatchView> chooseEvent(@PathVariable UUID matchId,
                                                 @RequestHeader(name = HttpHeaders.AUTHORIZATION, required = false) String authorization,
                                                 @Valid @RequestBody EventChoiceRequest request) {
        ParticipantAccess caller = commands.chooseEvent(matchId, authorization,
                new EventChoice(request.setNumber(), request.duelNumber(), request.eventId()));
        return noStore(views.viewFor(caller));
    }

    @PostMapping("/{matchId}/duel-submissions")
    public ResponseEntity<MatchView> submitDuel(@PathVariable UUID matchId,
                                                @RequestHeader(name = HttpHeaders.AUTHORIZATION, required = false) String authorization,
                                                @Valid @RequestBody DuelSubmissionRequest request) {
        ParticipantAccess caller = commands.submitDuel(matchId, authorization, new DuelSubmission(request.setNumber(),
                request.duelNumber(), request.characterId(), request.stance(), request.magicId()));
        return noStore(views.viewFor(caller));
    }

    private static <T> ResponseEntity<T> noStore(T body) {
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(body);
    }
}
