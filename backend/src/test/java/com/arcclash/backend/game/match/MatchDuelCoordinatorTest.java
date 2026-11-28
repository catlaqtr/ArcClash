
package com.arcclash.backend.game.match;

import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.DuelChoice;
import com.arcclash.backend.game.duel.DuelSetEngine;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.effect.MagicEffectResolver;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.magic.MagicHand;
import com.arcclash.backend.game.match.GameMatch;
import com.arcclash.backend.game.match.MatchDuelCoordinator;
import com.arcclash.backend.game.match.MatchMode;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MatchDuelCoordinatorTest {

    @Test
    void playDuelWithMagic() {

        GameMatch match = new GameMatch(MatchMode.QUICK_DUEL);

        MatchDuelCoordinator coordinator =
                new MatchDuelCoordinator(
                        new DuelSetEngine(),
                        new MagicEffectResolver()
                );

        CharacterRoster roster1 = createRoster("p1");
        CharacterRoster roster2 = createRoster("p2");

        DuelChoice choice1 =
                new DuelChoice("p1-1", Stance.ATTACK);

        DuelChoice choice2 =
                new DuelChoice("p2-1", Stance.ATTACK);

        MagicHand hand1 = new MagicHand();
        MagicHand hand2 = new MagicHand();

        hand1.addMagic(new MagicCardDefinition(
                "spirit-burst", "Spirit Burst"
        ));

        hand1.addMagic(new MagicCardDefinition(
                "flame-blade", "Flame Blade"
        ));

        hand2.addMagic(new MagicCardDefinition(
                "iron-fortress", "Iron Fortress"
        ));

        hand2.addMagic(new MagicCardDefinition(
                "time-snare", "Time Snare"
        ));

        PlayerSide winner = coordinator.playDuel(
                match,
                roster1,
                roster2,
                choice1,
                choice2,
                hand1,
                hand2,
                PlayerSide.PLAYER_TWO,
                "spirit-burst",
                null
        );

        assertEquals(PlayerSide.PLAYER_ONE, winner);
        assertEquals(1, match.getCurrentSet().getPlayerOneWins());
        assertTrue(roster1.getPlayedCharacterIds().contains("p1-1"));
        assertTrue(roster2.getPlayedCharacterIds().contains("p2-1"));
        assertTrue(hand1.getPlayedMagicIds().contains("spirit-burst"));
        assertTrue(hand2.getPlayedMagicIds().isEmpty());
        assertFalse(match.isFinished());
        assertEquals(0, match.getPlayerOneSetWins());


    }

    private CharacterRoster createRoster(String prefix) {

        CharacterRoster roster = new CharacterRoster();

        for (int i = 1; i <= 5; i++) {

            CharacterDefinition character =
                    new CharacterDefinition(
                            prefix + "-" + i,
                            "Fighter " + i,
                            new CharacterStats(5, 5, 5),
                            Set.of("Warrior")
                    );

            roster.addCharacter(character);
        }

        return roster;
    }
}
