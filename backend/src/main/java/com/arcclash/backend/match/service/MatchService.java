
package com.arcclash.backend.match.service;

import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.match.dto.MatchResponse;
import com.arcclash.backend.match.entity.MatchEntity;
import com.arcclash.backend.match.repository.MatchRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
public class MatchService {

    private final MatchRepository repository;

    public MatchService(MatchRepository repository) {
        this.repository = repository;
    }

    public UUID createMatch(MatchMode mode) {

        UUID id = UUID.randomUUID();

        MatchEntity match = new MatchEntity(id, mode);

        repository.save(match);

        return id;
    }

    public MatchResponse getMatch(UUID id){
        MatchEntity match = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Match not found"
                ));
        return new MatchResponse(
                match.getId(),
                match.getMode(),
                match.getPlayerOneSetWins(),
                match.getPlayerTwoSetWins(),
                match.isFinished(),
                match.getCreatedAt(),
                match.getStatus()
        );
    }

    public void startDrafting(UUID id){
        MatchEntity match = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Match not found"
                ));
        match.startDrafting();
        repository.save(match);

    }
    public void playing(UUID id){
        MatchEntity match = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Match not found"
                ));
        match.inProgress();
        repository.save(match);

    }

    public void finished(UUID id){
        MatchEntity match = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Match not found"
                ));
        match.finishMatch();
        repository.save(match);

    }
}
