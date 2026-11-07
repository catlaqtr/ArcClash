package com.arcclash.backend.match.controller;

import com.arcclash.backend.match.dto.DraftOffersRequest;
import com.arcclash.backend.match.dto.DraftPickRequest;
import com.arcclash.backend.match.service.MatchDraftPickService;
import com.arcclash.backend.match.service.MatchDraftService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/matches")
public class MatchDraftController {
        private final MatchDraftService service;
        private final MatchDraftPickService pickService;

    public MatchDraftController(MatchDraftService service, MatchDraftPickService pickService) {
        this.service = service;
        this.pickService = pickService;
    }

    @PostMapping("/{matchId}/draft/offers")
        public List<String> offers(@PathVariable UUID matchId,@Valid @RequestBody DraftOffersRequest request){

        return service.getOrCreateDraftOffers(matchId,request.playerSide(), request.setNumber(), request.pickNumber());
    }
    @PostMapping("/{matchId}/draft/picks")
    public ResponseEntity<Void> selectCharacter(
            @PathVariable UUID matchId,
            @RequestBody @Valid DraftPickRequest request) {
        pickService.saveDraftPick(matchId,request.playerSide(), request.setNumber(), request.pickNumber(), request.characterId());
return ResponseEntity.noContent().build();
    }

}
