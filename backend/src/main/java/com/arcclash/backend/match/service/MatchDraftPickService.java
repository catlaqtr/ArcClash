package com.arcclash.backend.match.service;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.match.MatchStatus;
import com.arcclash.backend.match.entity.MatchDraftOfferEntity;
import com.arcclash.backend.match.entity.MatchDraftPickEntity;
import com.arcclash.backend.match.entity.MatchEntity;
import com.arcclash.backend.match.exception.MatchStateConflictException;
import com.arcclash.backend.match.repository.MatchDraftOfferRepository;
import com.arcclash.backend.match.repository.MatchDraftPickRepository;
import com.arcclash.backend.match.repository.MatchRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class MatchDraftPickService {

    private final MatchDraftPickRepository draftRepository;
    private final MatchRepository matchRepository;
    private final MatchDraftOfferRepository offerRepository;

    public MatchDraftPickService(MatchDraftPickRepository draftRepository, MatchRepository matchRepository, MatchDraftOfferRepository offerRepository) {
        this.draftRepository = draftRepository;
        this.matchRepository = matchRepository;
        this.offerRepository = offerRepository;
    }

    @Transactional
    public void saveDraftPick(UUID match, PlayerSide playerSide, int setNumber, int pickNumber, String characterId){
        MatchEntity theMatch = matchRepository.findById(match)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Match not found"
                ));
        if(theMatch.getStatus() != MatchStatus.DRAFTING) {
            throw new MatchStateConflictException("not drafting");
        }
        if (setNumber < 1 || pickNumber < 1 || pickNumber > 5) {
            throw new IllegalArgumentException("Invalid draft position");
        }
        int expectedPickNumber =
                getSetCharacterIds(match, playerSide, setNumber).size() + 1;
        if(expectedPickNumber != pickNumber){
            throw new MatchStateConflictException("Invalid draft pick order");
        }
        List<MatchDraftOfferEntity> list = offerRepository.findAllByMatchIdAndPlayerSideAndSetNumberAndPickNumber(match,playerSide,setNumber,pickNumber);

        if(!list.stream().anyMatch((k) -> k.getCharacterId().equals(characterId))){
            throw new IllegalArgumentException("error");
        }
        if(getSelectedCharacterIds(match,playerSide).contains(characterId)){
            throw new IllegalArgumentException("error");
        }

            MatchDraftPickEntity theResult = new MatchDraftPickEntity(theMatch,playerSide,setNumber,pickNumber,characterId);
            draftRepository.save(theResult);

        }

    public Set<String> getSelectedCharacterIds(UUID match,PlayerSide playerSide){
        return draftRepository.findAllByMatchIdAndPlayerSide(match,playerSide).stream().map((lala)->lala.getCharacterId()).collect(Collectors.toSet());

    }
    public List<String> getSetCharacterIds(UUID match, PlayerSide playerSide, int setNumber){
        List<MatchDraftPickEntity> result = draftRepository.findAllByMatchIdAndPlayerSideAndSetNumberOrderByPickNumberAsc(match,playerSide,setNumber);
        return result.stream().map((p) -> p.getCharacterId()).toList();
    }
    }


