package com.arcclash.backend.game.match;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.DuelChoice;
import com.arcclash.backend.game.duel.DuelResolution;
import com.arcclash.backend.game.duel.DuelRules;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.ruleset.Ruleset;
import com.arcclash.backend.game.duel.DuelStep;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.effect.SourceType;
import com.arcclash.backend.game.event.BattlefieldEventCatalog;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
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

    private static final RandomSource NO_RANDOMNESS = bound -> {
        throw new AssertionError("no random effect expected");
    };
    private final MatchDuelCoordinator coordinator = new MatchDuelCoordinator();
    private final MagicSelection magicSelection = new MagicSelection(new MagicCardCatalog().getStarterDeck());
    private final List<BattlefieldEventDefinition> events = new BattlefieldEventCatalog().getPrototype1Events();
    private GameMatch match;
    private CharacterRoster roster1;
    private CharacterRoster roster2;
    private MagicHand hand1;
    private MagicHand hand2;

    private static CharacterRoster roster(String prefix, String faction) {
        CharacterRoster roster = new CharacterRoster();
        for (int i = 1; i <= 5; i++) {
            roster.addCharacter(new CharacterDefinition(prefix + "-" + i, "Fighter " + i,
                    new CharacterStats(5, 5, 5), Set.of(faction)));
        }
        return roster;
    }

    private BattlefieldEventDefinition event(String id) {
        return events.stream().filter(e -> e.getId().equals(id)).findFirst().orElseThrow();
    }

    private DuelResolution play(String fighter1, Stance stance1, String magic1,
                                String fighter2, Stance stance2, String magic2, String eventId) {
        return coordinator.playDuel(match, Ruleset.PROTOTYPE_1, NO_RANDOMNESS,
                new DuelCommitment(roster1, hand1, new DuelChoice(fighter1, stance1), magic1),
                new DuelCommitment(roster2, hand2, new DuelChoice(fighter2, stance2), magic2),
                event(eventId));
    }

    @BeforeEach
    void setUp() {
        match = new GameMatch(MatchMode.QUICK_DUEL, bound -> 1); // PLAYER_TWO holds priority first
        roster1 = roster("p1", "Knight");
        roster2 = roster("p2", "Pirate");
        hand1 = magicSelection.select(List.of("flame-blade", "iron-fortress"));
        hand2 = magicSelection.select(List.of("lightning-dash", "time-snare"));
    }

    @Test
    void committedMagicChangesTheResultAndIsConsumed() {
        DuelResolution result = play("p1-1", Stance.ATTACK, "flame-blade", "p2-1", Stance.ATTACK, null, "wind-festival");

        // Wind Festival affects neither faction. Mirror stance; P1 ATK 5+3 doubled: 18 + 8 = 26 vs 20.
        assertThat(result.winner()).isEqualTo(PLAYER_ONE);
        assertThat(result.playerOne().finalPower()).isEqualTo(26);
        assertThat(result.playerTwo().finalPower()).isEqualTo(20);
        assertThat(hand1.getPlayedMagicIds()).containsExactly("flame-blade");
        assertThat(hand2.getPlayedMagicIds()).isEmpty();
        assertThat(roster1.getPlayedCharacterIds()).containsExactly("p1-1");
        assertThat(roster2.getPlayedCharacterIds()).containsExactly("p2-1");
        assertThat(match.getCurrentSet().getPlayerOneWins()).isEqualTo(1);
    }

    @Test
    void activeEventEffectsAreAppliedAndLoggedBeforeMagic() {
        DuelResolution result = play("p1-1", Stance.DEFENSE, "iron-fortress", "p2-1", Stance.ATTACK, null, "knights-kingdom");

        // Knight: DEF 5 +3 (event) +3 (magic) = 11, Defense stance doubles it, counters Attack: 21 + 11 + 4 = 36.
        // Pirate: ATK 5 -1 (event) = 4, Attack stance: 14 + 4 = 18.
        assertThat(result.playerOne().finalStats()).isEqualTo(new CharacterStats(5, 11, 5));
        assertThat(result.playerTwo().finalStats()).isEqualTo(new CharacterStats(4, 5, 5));
        assertThat(result.playerOne().finalPower()).isEqualTo(36);
        assertThat(result.playerTwo().finalPower()).isEqualTo(18);
        assertThat(result.steps()).filteredOn(DuelStep.StatModified.class::isInstance)
                .extracting(step -> ((DuelStep.StatModified) step).source().type())
                .containsExactly(SourceType.BATTLEFIELD_EVENT, SourceType.BATTLEFIELD_EVENT, SourceType.MAGIC);
    }

    @Test
    void heavyFogAndSpeedDebuffAreSummedBeforeTheFloor() {
        DuelResolution result = play("p1-1", Stance.SPEED, null, "p2-1", Stance.SPEED, "time-snare", "heavy-fog");

        // P1 SPD 5 -2 (fog) -3 (snare) = 0; P2 SPD 5 -2 = 3. Neither floored below zero here.
        assertThat(result.playerOne().finalStats().getSpeed()).isZero();
        assertThat(result.playerTwo().finalStats().getSpeed()).isEqualTo(3);
        assertThat(result.steps()).noneMatch(step -> step instanceof DuelStep.StatFloored);
    }

    @Test
    void opponentTargetingMagicAppliesToTheOpponent() {
        DuelResolution result = play("p1-1", Stance.SPEED, null, "p2-1", Stance.SPEED, "time-snare", "blood-moon");

        assertThat(result.playerOne().finalStats()).isEqualTo(new CharacterStats(7, 5, 2));
        assertThat(result.winner()).isEqualTo(PLAYER_TWO);
    }

    @Test
    void usedMagicCannotBeCommittedAgainAndNothingChanges() {
        play("p1-1", Stance.ATTACK, "flame-blade", "p2-1", Stance.DEFENSE, null, "blood-moon");

        assertViolation(() -> play("p1-2", Stance.ATTACK, "flame-blade", "p2-2", Stance.DEFENSE, null, "blood-moon"),
                RuleViolation.MAGIC_ALREADY_USED);
        assertThat(match.getCurrentSet().getDuelsPlayed()).isEqualTo(1);
        assertThat(roster1.getPlayedCharacterIds()).containsExactly("p1-1");
        assertThat(roster2.getPlayedCharacterIds()).containsExactly("p2-1");
    }

    @Test
    void invalidSubmissionConsumesNothing() {
        assertViolation(() -> play("p1-1", Stance.ATTACK, "flame-blade", "p2-1", Stance.DEFENSE, "iron-fortress", "blood-moon"),
                RuleViolation.MAGIC_NOT_SELECTED);

        assertThat(hand1.getPlayedMagicIds()).isEmpty();
        assertThat(roster1.getPlayedCharacterIds()).isEmpty();
        assertThat(roster2.getPlayedCharacterIds()).isEmpty();
        assertThat(match.getCurrentSet().getDuelsPlayed()).isZero();
    }

    @Test
    void setIsCompletedWhenAPlayerReachesThreeWins() {
        for (int i = 1; i <= 3; i++) {
            play("p1-" + i, Stance.SPEED, null, "p2-" + i, Stance.ATTACK, null, "blood-moon");
        }

        assertThat(match.isFinished()).isTrue();
        assertThat(match.getWinner()).isEqualTo(PLAYER_TWO);
        assertThatThrownBy(() -> play("p1-4", Stance.ATTACK, null, "p2-4", Stance.ATTACK, null, "blood-moon"))
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    void playersCannotShareAMagicHand() {
        assertThatThrownBy(() -> coordinator.playDuel(match, Ruleset.PROTOTYPE_1, NO_RANDOMNESS,
                new DuelCommitment(roster1, hand1, new DuelChoice("p1-1", Stance.ATTACK), null),
                new DuelCommitment(roster2, hand1, new DuelChoice("p2-1", Stance.ATTACK), null),
                event("blood-moon")))
                .isInstanceOf(IllegalArgumentException.class);
        assertThat(Stat.values()).hasSize(3);
    }

    @Test
    void resolvesWithTheRulesItIsGivenNotAGlobalDefault() {
        DuelResolution resolution = coordinator.playDuel(match, new Ruleset("test", new DuelRules(9), events), NO_RANDOMNESS,
                new DuelCommitment(roster1, hand1, new DuelChoice("p1-1", Stance.DEFENSE), null),
                new DuelCommitment(roster2, hand2, new DuelChoice("p2-1", Stance.ATTACK), null),
                event("wind-festival"));

        assertThat(resolution.playerOne().counterBonus()).as("Defense counters Attack").isEqualTo(9);
        assertThat(resolution.playerOne().finalPower()).isEqualTo(15 + 5 + 9);
        assertThat(resolution.playerTwo().counterBonus()).isZero();
    }
}
