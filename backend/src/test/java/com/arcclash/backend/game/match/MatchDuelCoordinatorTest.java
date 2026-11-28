package com.arcclash.backend.game.match;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.DuelChoice;
import com.arcclash.backend.game.duel.DuelResolution;
import com.arcclash.backend.game.duel.DuelSetEngine;
import com.arcclash.backend.game.duel.DuelStep;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.magic.MagicCardCatalog;
import com.arcclash.backend.game.magic.MagicHand;
import com.arcclash.backend.game.magic.MagicSelection;
import com.arcclash.backend.game.rules.RuleViolation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_ONE;
import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_TWO;
import static com.arcclash.backend.game.rules.RuleAssertions.assertViolation;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MatchDuelCoordinatorTest {

    private final MatchDuelCoordinator coordinator = new MatchDuelCoordinator(new DuelSetEngine());
    private final MagicSelection magicSelection = new MagicSelection(new MagicCardCatalog().getStarterDeck());
    private GameMatch match;
    private CharacterRoster roster1;
    private CharacterRoster roster2;
    private MagicHand hand1;
    private MagicHand hand2;

    private static CharacterRoster roster(String prefix) {
        CharacterRoster roster = new CharacterRoster();
        for (int i = 1; i <= 5; i++) {
            roster.addCharacter(new CharacterDefinition(prefix + "-" + i, "Fighter " + i,
                    new CharacterStats(5, 5, 5), Set.of("Knight")));
        }
        return roster;
    }

    private MagicHand hand(String firstId, String secondId) {
        return magicSelection.select(List.of(firstId, secondId));
    }

    @BeforeEach
    void setUp() {
        match = new GameMatch(MatchMode.QUICK_DUEL, bound -> 1); // PLAYER_TWO holds priority first
        roster1 = roster("p1");
        roster2 = roster("p2");
        hand1 = hand("flame-blade", "iron-fortress");
        hand2 = hand("lightning-dash", "time-snare");
    }

    @Test
    void committedMagicChangesTheResultAndIsConsumed() {
        DuelResolution result = coordinator.playDuel(match, roster1, roster2,
                new DuelChoice("p1-1", Stance.ATTACK), new DuelChoice("p2-1", Stance.ATTACK),
                hand1, hand2, "flame-blade", null);

        // Mirror stance; P1 ATK 5+3 doubled: 18 + 8 = 26 vs 20.
        assertThat(result.winner()).isEqualTo(PLAYER_ONE);
        assertThat(result.playerOne().finalPower()).isEqualTo(26);
        assertThat(result.playerTwo().finalPower()).isEqualTo(20);
        assertThat(result.steps()).anySatisfy(step -> assertThat(step).isInstanceOf(DuelStep.StatModified.class));
        assertThat(hand1.getPlayedMagicIds()).containsExactly("flame-blade");
        assertThat(hand2.getPlayedMagicIds()).isEmpty();
        assertThat(roster1.getPlayedCharacterIds()).containsExactly("p1-1");
        assertThat(roster2.getPlayedCharacterIds()).containsExactly("p2-1");
        assertThat(match.getCurrentSet().getPlayerOneWins()).isEqualTo(1);
    }

    @Test
    void opponentTargetingMagicAppliesToTheOpponent() {
        DuelResolution result = coordinator.playDuel(match, roster1, roster2,
                new DuelChoice("p1-1", Stance.SPEED), new DuelChoice("p2-1", Stance.SPEED),
                hand1, hand2, null, "time-snare");

        assertThat(result.playerOne().finalStats()).isEqualTo(new CharacterStats(5, 5, 2));
        assertThat(result.winner()).isEqualTo(PLAYER_TWO);
    }

    @Test
    void usedMagicCannotBeCommittedAgainAndNothingChanges() {
        coordinator.playDuel(match, roster1, roster2,
                new DuelChoice("p1-1", Stance.ATTACK), new DuelChoice("p2-1", Stance.DEFENSE),
                hand1, hand2, "flame-blade", null);

        assertViolation(() -> coordinator.playDuel(match, roster1, roster2,
                new DuelChoice("p1-2", Stance.ATTACK), new DuelChoice("p2-2", Stance.DEFENSE),
                hand1, hand2, "flame-blade", null), RuleViolation.MAGIC_ALREADY_USED);
        assertThat(match.getCurrentSet().getDuelsPlayed()).isEqualTo(1);
        assertThat(roster1.getPlayedCharacterIds()).containsExactly("p1-1");
    }

    @Test
    void setIsCompletedWhenAPlayerReachesThreeWins() {
        for (int i = 1; i <= 3; i++) {
            coordinator.playDuel(match, roster1, roster2,
                    new DuelChoice("p1-" + i, Stance.SPEED), new DuelChoice("p2-" + i, Stance.ATTACK),
                    hand1, hand2, null, null);
        }

        assertThat(match.isFinished()).isTrue();
        assertThat(match.getWinner()).isEqualTo(PLAYER_TWO);
        assertThatThrownBy(() -> coordinator.playDuel(match, roster1, roster2,
                new DuelChoice("p1-4", Stance.ATTACK), new DuelChoice("p2-4", Stance.ATTACK),
                hand1, hand2, null, null))
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    void playersCannotShareAMagicHand() {
        assertThatThrownBy(() -> coordinator.playDuel(match, roster1, roster2,
                new DuelChoice("p1-1", Stance.ATTACK), new DuelChoice("p2-1", Stance.ATTACK),
                hand1, hand1, null, null))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
