package com.arcclash.backend.match.service;

import com.arcclash.backend.game.character.DraftSystem;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.match.entity.MatchDraftOfferEntity;
import com.arcclash.backend.match.entity.MatchEntity;
import com.arcclash.backend.match.exception.MatchStateConflictException;
import com.arcclash.backend.match.repository.MatchDraftOfferRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

/** Persists server-generated draft offers so a repeated request can never re-roll them. */
@Service
public class MatchDraftOfferService {

    private final MatchDraftOfferRepository repository;

    public MatchDraftOfferService(MatchDraftOfferRepository repository) {
        this.repository = repository;
    }

    /** Offered character ids for one pick, ordered by option number. */
    @Transactional(readOnly = true)
    public List<String> getDraftOfferIds(UUID matchId, PlayerSide playerSide, int setNumber, int pickNumber) {
        return repository.findAllByMatchIdAndPlayerSideAndSetNumberAndPickNumber(matchId, playerSide, setNumber, pickNumber)
                .stream()
                .sorted(Comparator.comparingInt(MatchDraftOfferEntity::getOptionNumber))
                .map(MatchDraftOfferEntity::getCharacterId)
                .toList();
    }

    /** Every character offered to the player so far in the given set, ordered by pick and option. */
    @Transactional(readOnly = true)
    public List<String> getSetOfferIds(UUID matchId, PlayerSide playerSide, int setNumber) {
        return repository.findAllByMatchIdAndPlayerSideAndSetNumber(matchId, playerSide, setNumber)
                .stream()
                .sorted(Comparator.comparingInt(MatchDraftOfferEntity::getPickNumber)
                        .thenComparingInt(MatchDraftOfferEntity::getOptionNumber))
                .map(MatchDraftOfferEntity::getCharacterId)
                .toList();
    }

    @Transactional
    public void saveDraftOffers(MatchEntity match, PlayerSide playerSide, int setNumber, int pickNumber,
                                List<String> characterIds) {
        if (characterIds == null || characterIds.size() != DraftSystem.OFFER_SIZE
                || characterIds.stream().anyMatch(id -> id == null || id.isBlank())
                || new HashSet<>(characterIds).size() != DraftSystem.OFFER_SIZE) {
            throw new IllegalArgumentException("an offer must contain " + DraftSystem.OFFER_SIZE + " distinct characters");
        }
        if (!repository.findAllByMatchIdAndPlayerSideAndSetNumberAndPickNumber(
                match.getId(), playerSide, setNumber, pickNumber).isEmpty()) {
            throw new MatchStateConflictException("draft offers already exist for this pick");
        }
        List<MatchDraftOfferEntity> offers = new ArrayList<>();
        for (int i = 0; i < characterIds.size(); i++) {
            offers.add(new MatchDraftOfferEntity(match, playerSide, setNumber, pickNumber, characterIds.get(i), i + 1));
        }
        repository.saveAll(offers);
    }
}
