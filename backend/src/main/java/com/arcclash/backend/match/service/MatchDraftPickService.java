package com.arcclash.backend.match.service;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.match.entity.MatchDraftOfferEntity;
import com.arcclash.backend.match.entity.MatchDraftPickEntity;
import com.arcclash.backend.match.entity.MatchEntity;
import com.arcclash.backend.match.exception.MatchStateConflictException;
import com.arcclash.backend.match.repository.MatchDraftOfferRepository;
import com.arcclash.backend.match.repository.MatchDraftPickRepository;
import com.arcclash.backend.match.repository.MatchRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/** Validates and persists one draft pick from the current server-generated offer. */
@Service
public class MatchDraftPickService {

    private final MatchDraftPickRepository pickRepository;
    private final MatchRepository matchRepository;
    private final MatchDraftOfferRepository offerRepository;

    public MatchDraftPickService(MatchDraftPickRepository pickRepository, MatchRepository matchRepository,
                                 MatchDraftOfferRepository offerRepository) {
        this.pickRepository = pickRepository;
        this.matchRepository = matchRepository;
        this.offerRepository = offerRepository;
    }

    @Transactional
    public void saveDraftPick(UUID matchId, PlayerSide playerSide, int setNumber, int pickNumber, String characterId) {
        MatchEntity match = DraftRequests.requireDraftingMatch(matchRepository, matchId);
        DraftRequests.requireValidPosition(match, setNumber, pickNumber);

        int expectedPickNumber = getSetCharacterIds(matchId, playerSide, setNumber).size() + 1;
        if (pickNumber != expectedPickNumber) {
            throw new MatchStateConflictException("pick " + pickNumber + " is not the current draft pick");
        }
        List<MatchDraftOfferEntity> offers = offerRepository
                .findAllByMatchIdAndPlayerSideAndSetNumberAndPickNumber(matchId, playerSide, setNumber, pickNumber);
        if (offers.isEmpty()) {
            throw new MatchStateConflictException("no offer has been made for this pick yet");
        }
        if (offers.stream().noneMatch(offer -> offer.getCharacterId().equals(characterId))) {
            throw new IllegalArgumentException("character was not offered for this pick");
        }
        pickRepository.save(new MatchDraftPickEntity(match, playerSide, setNumber, pickNumber, characterId));
    }

    /** Characters picked by the player in the given set, in pick order. */
    @Transactional(readOnly = true)
    public List<String> getSetCharacterIds(UUID matchId, PlayerSide playerSide, int setNumber) {
        return pickRepository.findAllByMatchIdAndPlayerSideAndSetNumberOrderByPickNumberAsc(matchId, playerSide, setNumber)
                .stream()
                .map(MatchDraftPickEntity::getCharacterId)
                .toList();
    }
}
