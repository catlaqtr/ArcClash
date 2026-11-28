package com.arcclash.backend.game.event;

import com.arcclash.backend.game.duel.PlayerSide;

import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.event.BattlefieldEventSystem;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BattlefieldEventSystemTest {
    @Test
    public void eventTest() {
        BattlefieldEventDefinition b1 = new BattlefieldEventDefinition("1", "Thunderstorn");
        BattlefieldEventDefinition b2 = new BattlefieldEventDefinition("2", "Shock");
        BattlefieldEventDefinition b3 = new BattlefieldEventDefinition("3", "rain");
        BattlefieldEventDefinition b4 = new BattlefieldEventDefinition("4", "snow");
        List<BattlefieldEventDefinition> li = new ArrayList<>();
        li.add(b1);
        li.add(b2);
        li.add(b3);
        li.add(b4);
        BattlefieldEventSystem sys = new BattlefieldEventSystem(li);
        sys.startSet();
        assertTrue(sys.getCurrentEvent() != null);
        List<BattlefieldEventDefinition> offer =
                sys.afterDuel(PlayerSide.PLAYER_ONE);
        assertTrue(offer.size() ==2);
        assertThrows(IllegalArgumentException.class,
                () -> sys.choice("2", PlayerSide.PLAYER_TWO));
        sys.choice(offer.get(0).getId(), PlayerSide.PLAYER_ONE);
        assertTrue(sys.getCurrentEvent() == offer.get(0));

        sys.startSet();
        assertNotNull(sys.getCurrentEvent());
    }

}
