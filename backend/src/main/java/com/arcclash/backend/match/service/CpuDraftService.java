package com.arcclash.backend.match.service;

import com.arcclash.backend.game.duel.PlayerSide;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CpuDraftService {

    private final MatchDraftService service;

    private final MatchDraftPickService pickService;

    public CpuDraftService(MatchDraftService service, MatchDraftPickService pickService) {
        this.service = service;
        this.pickService = pickService;
    }

    public void draftCpuRoster(UUID matchId, int setNumber){

        for(int i=1;i<6;i++){

           List<String> offers = service.getOrCreateDraftOffers(matchId, PlayerSide.PLAYER_TWO,setNumber,i);
            pickService.saveDraftPick(matchId,PlayerSide.PLAYER_TWO,setNumber,i, offers.get(0));

        }
    }
}
