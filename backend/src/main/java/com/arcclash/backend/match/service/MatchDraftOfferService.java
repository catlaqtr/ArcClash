package com.arcclash.backend.match.service;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.match.MatchStatus;
import com.arcclash.backend.match.entity.MatchDraftOfferEntity;
import com.arcclash.backend.match.entity.MatchEntity;
import com.arcclash.backend.match.repository.MatchDraftOfferRepository;
import com.arcclash.backend.match.repository.MatchRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

@Service
public class MatchDraftOfferService {

    private final MatchDraftOfferRepository repository;
    private final MatchRepository matchRepository;


    public MatchDraftOfferService(MatchDraftOfferRepository repository, MatchRepository matchRepository) {
        this.repository = repository;
        this.matchRepository = matchRepository;
    }

    public List<MatchDraftOfferEntity> getDraftOffers(UUID match, PlayerSide playerSide, int setNumber, int pickNumber){

        return repository.findAllByMatchIdAndPlayerSideAndSetNumberAndPickNumber(match,playerSide,setNumber,pickNumber);
    }

    @Transactional
    public void saveDraftOffers(UUID match, PlayerSide playerSide, int setNumber,int pickNumber,List<String> iD){
        MatchEntity theMatch = matchRepository.findById(match)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Match not found"
                ));
        if(theMatch.getStatus() != MatchStatus.DRAFTING) {
            throw new IllegalArgumentException("not drafting");
        }

            if(!repository.findAllByMatchIdAndPlayerSideAndSetNumberAndPickNumber(match,playerSide,setNumber,pickNumber).isEmpty()){
                throw new IllegalArgumentException("it contains");
            }
            if(iD == null || iD.size() !=3){
                throw new IllegalArgumentException("error");
            }

        HashSet<String> set = new HashSet<>();
            for(int i =0; i<iD.size();i++){
                if(iD.get(i) ==null ||iD.get(i).isBlank()){
                    throw new IllegalArgumentException("error");
                }
                if(set.add(iD.get(i)) == false) {
                    throw new IllegalArgumentException("error");
                }

            }
        ArrayList<MatchDraftOfferEntity> lala = new ArrayList<>();
            for(int i=0;i <3;i++){
                lala.add(new MatchDraftOfferEntity(theMatch,playerSide,setNumber,pickNumber,iD.get(i),i+1));
            }
            repository.saveAll(lala);
        }
        }

