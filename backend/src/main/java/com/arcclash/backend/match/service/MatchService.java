package com.arcclash.backend.match.service;

import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.match.dto.MatchResponse;
import com.arcclash.backend.match.entity.MatchEntity;
import com.arcclash.backend.match.exception.MatchNotFoundException;
import com.arcclash.backend.match.repository.MatchRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class MatchService {

    private final MatchRepository repository;

    public MatchService(MatchRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public UUID createMatch(MatchMode mode) {
        UUID id = UUID.randomUUID();
        repository.save(new MatchEntity(id, mode));
        return id;
    }

    @Transactional(readOnly = true)
    public MatchResponse getMatch(UUID id) {
        MatchEntity match = find(id);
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

    @Transactional
    public void startDrafting(UUID id) {
        find(id).startDrafting();
    }

    @Transactional
    public void playing(UUID id) {
        find(id).inProgress();
    }

    @Transactional
    public void finished(UUID id) {
        find(id).finishMatch();
    }

    private MatchEntity find(UUID id) {
        return repository.findById(id).orElseThrow(MatchNotFoundException::new);
    }
}
