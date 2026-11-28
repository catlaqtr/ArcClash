package com.arcclash.backend.match.entity;

import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.game.match.MatchStatus;
import com.arcclash.backend.match.entity.MatchEntity;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MatchEntityTest {

    @Test
    public void theTest(){
        MatchEntity entity = new MatchEntity(UUID.randomUUID(), MatchMode.QUICK_DUEL);
        assertTrue(entity.getStatus() == MatchStatus.CREATED);
        entity.startDrafting();
        assertTrue(entity.getStatus() == MatchStatus.DRAFTING);
    }
}
