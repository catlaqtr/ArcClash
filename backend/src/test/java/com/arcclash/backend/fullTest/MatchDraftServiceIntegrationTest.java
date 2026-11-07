package com.arcclash.backend.fullTest;

import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.match.service.MatchDraftPickService;
import com.arcclash.backend.match.service.MatchDraftService;
import com.arcclash.backend.match.service.MatchService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Testcontainers
public class MatchDraftServiceIntegrationTest {

    @Autowired
    private MatchService match;

    @Autowired
    private MatchDraftService draft;

    @Autowired
    private MatchDraftPickService pick;

    @Container
    @ServiceConnection
    private static final PostgreSQLContainer postgres =
            new PostgreSQLContainer("postgres:17");

    @Test
    public void shouldReuseExistingDraftOffers(){

   UUID theMatch = match.createMatch(MatchMode.QUICK_DUEL);
   match.startDrafting(theMatch);
   List<String> firstOffer =draft.getOrCreateDraftOffers(theMatch,PlayerSide.PLAYER_ONE,1,1);
        List<String> secondOffer =draft.getOrCreateDraftOffers(theMatch,PlayerSide.PLAYER_ONE,1,1);

        assertEquals(3,firstOffer.size());
        assertEquals(3,firstOffer.stream().collect(Collectors.toSet()).size());
        assertEquals(firstOffer,secondOffer);
    }
    @Test
    public void shouldCompleteFiveCharacterDraftWithoutDuplicates(){
        UUID theMatch = match.createMatch(MatchMode.QUICK_DUEL);
        match.startDrafting(theMatch);
        HashSet<String> set = new HashSet<>();
        for(int i=1;i<6;i++){
            List<String> offers =draft.getOrCreateDraftOffers(theMatch,PlayerSide.PLAYER_ONE,1,i);
            for(String offer : offers){
                assertFalse(set.contains(offer));
            }
        pick.saveDraftPick(theMatch,PlayerSide.PLAYER_ONE,1,i,offers.get(0));
        set.add(offers.get(0));
        }
        CharacterRoster roster =draft.buildRoster(theMatch, PlayerSide.PLAYER_ONE, 1);

        assertEquals(5,roster.getCharacters().size());
        assertEquals(5,set.size());
        assertThrows(IllegalArgumentException.class, () ->
                draft.getOrCreateDraftOffers(
                        theMatch, PlayerSide.PLAYER_ONE, 1, 5
                )
        );


    }


}
