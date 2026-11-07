package com.arcclash.backend.match.service;

import com.arcclash.backend.game.character.CharacterCatalog;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.character.DraftSystem;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.match.MatchStatus;
import com.arcclash.backend.match.entity.MatchDraftOfferEntity;
import com.arcclash.backend.match.entity.MatchEntity;
import com.arcclash.backend.match.exception.MatchStateConflictException;
import com.arcclash.backend.match.repository.MatchRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.UUID;


@Service
public class MatchDraftService {
    private final CharacterCatalog catalog;
    private final MatchDraftPickService pickService;
    private final MatchDraftOfferService offerService;
    private final MatchRepository matchRepository;


    public MatchDraftService(CharacterCatalog catalog, MatchDraftPickService pickService, MatchDraftOfferService offerService, MatchRepository matchRepository) {
        this.catalog = catalog;
        this.pickService = pickService;
        this.offerService = offerService;
        this.matchRepository = matchRepository;
    }

    public CharacterRoster buildRoster(UUID match, PlayerSide playerSide, int setNumber){
       List<CharacterDefinition> starter = catalog.getStarterDeck();
       List<String> selected = pickService.getSetCharacterIds(match,playerSide,setNumber);
        CharacterRoster roster = new CharacterRoster();

        for(int i =0;i<selected.size();i++){
            for(int j=0;j< starter.size();j++) {
                if (selected.get(i).equals(starter.get(j).getId())) {
                    roster.addCharacter(starter.get(j));
                    break;
                }
            }
        }
        if(selected.size() !=roster.getCharacters().size()){
            throw new IllegalArgumentException("something went wrong");
        }
        return roster;
    }
    @Transactional
    public List<String> getOrCreateDraftOffers(UUID match, PlayerSide playerSide, int setNumber, int pickNumber){
        MatchEntity theMatch = matchRepository.findById(match)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Match not found"
                ));
        if (theMatch.getStatus() != MatchStatus.DRAFTING) {
            throw new MatchStateConflictException(
                    "Match is not in drafting state"
            );
        }



        if(setNumber <1){
           throw  new IllegalArgumentException("less than 1");
       }
        if(pickNumber <1 || pickNumber >5){
            throw  new IllegalArgumentException("not in between");
        }
        CharacterRoster roster =buildRoster(match,playerSide,setNumber);
        if(pickNumber != roster.getCharacters().size() + 1){
            throw new IllegalArgumentException("wrong");
        }
        List<MatchDraftOfferEntity> offers = offerService.getDraftOffers(match,playerSide,setNumber,pickNumber);
        if(offers.size() == 3){
        offers.sort(Comparator.comparingInt(MatchDraftOfferEntity::getOptionNumber));
        return offers.stream().map((k)->k.getCharacterId()).toList();
        }
        if(offers.size() !=0 && offers.size() !=3){
            throw new IllegalArgumentException("error");
        }

        Set<String> previouslyPickedIds = pickService.getSelectedCharacterIds(match,playerSide);

        DraftSystem draft = new DraftSystem(roster,catalog.getStarterDeck(),previouslyPickedIds);
        List<String> result = draft.draft().stream().map((k)->k.getId()).toList();
        offerService.saveDraftOffers(match,playerSide,setNumber,pickNumber,result);
        return result;
    }

}
