package com.arcclash.backend.match.controller;

import com.arcclash.backend.match.dto.CreateMatchRequest;
import com.arcclash.backend.match.dto.MatchResponse;
import com.arcclash.backend.match.service.MatchService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/matches")
public class MatchController {
    private final MatchService match;

    public MatchController(MatchService match) {
        this.match = match;
    }

@PostMapping
@ResponseStatus(HttpStatus.CREATED)
    public UUID createMatch(@Valid @RequestBody CreateMatchRequest request ){
        UUID id = match.createMatch(request.mode());

        return id;
    }
    @GetMapping("/{id}")
   public MatchResponse getMatch( @PathVariable UUID id){
        return match.getMatch(id);
    }
}
