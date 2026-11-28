package com.arcclash.backend.game.duel;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.effect.DirectPowerModifier;
import com.arcclash.backend.game.effect.EffectSource;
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

class DuelSetEngineTest {

    private final DuelSetEngine engine = new DuelSetEngine();
    private CharacterRoster rosterOne;
    private CharacterRoster rosterTwo;

    /** All fighters share 5/5/5 so equal stances produce a full tie decided by the priority marker. */
    private static CharacterRoster roster(String prefix) {
        CharacterRoster roster = new CharacterRoster();
        for (int i = 1; i <= 5; i++) {
            roster.addCharacter(new CharacterDefinition(prefix + i, "Fighter " + i, new CharacterStats(5, 5, 5),
                    Set.of("Knight")));
        }
        return roster;
    }

    @BeforeEach
    void setUp() {
        rosterOne = roster("a");
        rosterTwo = roster("b");
    }

    @Test
    void playsDuelRecordsWinnerAndConsumesBothFighters() {
        DuelSet set = new DuelSet(PLAYER_TWO);
        EffectSource burst = EffectSource.magic("burst", "Burst", PLAYER_ONE);

        DuelResolution result = engine.playDuel(set, rosterOne, new DuelChoice("a1", Stance.ATTACK),
                rosterTwo, new DuelChoice("b1", Stance.ATTACK),
                List.of(new DirectPowerModifier(burst, PLAYER_ONE, 1)));

        assertThat(result.winner()).isEqualTo(PLAYER_ONE);
        assertThat(set.getPlayerOneWins()).isEqualTo(1);
        assertThat(set.getPlayerTwoWins()).isZero();
        assertThat(rosterOne.getPlayedCharacterIds()).containsExactly("a1");
        assertThat(rosterTwo.getPlayedCharacterIds()).as("loser's fighter is consumed too").containsExactly("b1");
    }

    @Test
    void fullTiesAreDecidedByTheSetMarkerWhichAlternates() {
        DuelSet set = new DuelSet(PLAYER_TWO);

        DuelResolution first = engine.playDuel(set, rosterOne, new DuelChoice("a1", Stance.SPEED),
                rosterTwo, new DuelChoice("b1", Stance.SPEED), List.of());
        DuelResolution second = engine.playDuel(set, rosterOne, new DuelChoice("a2", Stance.SPEED),
                rosterTwo, new DuelChoice("b2", Stance.SPEED), List.of());

        assertThat(first.tieBreak()).isEqualTo(TieBreak.PRIORITY_MARKER);
        assertThat(first.winner()).isEqualTo(PLAYER_TWO);
        assertThat(second.winner()).isEqualTo(PLAYER_ONE);
    }

    @Test
    void usedFighterCannotBeCommittedAgainAndNothingChanges() {
        DuelSet set = new DuelSet(PLAYER_ONE);
        engine.playDuel(set, rosterOne, new DuelChoice("a1", Stance.ATTACK),
                rosterTwo, new DuelChoice("b1", Stance.DEFENSE), List.of());

        assertViolation(() -> engine.playDuel(set, rosterOne, new DuelChoice("a2", Stance.ATTACK),
                rosterTwo, new DuelChoice("b1", Stance.DEFENSE), List.of()), RuleViolation.CHARACTER_ALREADY_PLAYED);

        assertThat(set.getDuelsPlayed()).isEqualTo(1);
        assertThat(rosterOne.getPlayedCharacterIds()).containsExactly("a1");
    }

    @Test
    void fighterOutsideTheRosterIsRejected() {
        DuelSet set = new DuelSet(PLAYER_ONE);

        assertViolation(() -> engine.playDuel(set, rosterOne, new DuelChoice("b1", Stance.ATTACK),
                rosterTwo, new DuelChoice("b2", Stance.DEFENSE), List.of()), RuleViolation.CHARACTER_NOT_IN_ROSTER);
        assertThat(set.getDuelsPlayed()).isZero();
    }

    @Test
    void bothSidesMustUseDifferentRosters() {
        assertThatThrownBy(() -> engine.playDuel(new DuelSet(PLAYER_ONE), rosterOne, new DuelChoice("a1", Stance.ATTACK),
                rosterOne, new DuelChoice("a2", Stance.DEFENSE), List.of()))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void finishedSetRejectsFurtherDuels() {
        DuelSet set = new DuelSet(PLAYER_ONE);
        set.recordWin(PLAYER_ONE);
        set.recordWin(PLAYER_ONE);
        set.recordWin(PLAYER_ONE);

        assertThatThrownBy(() -> engine.playDuel(set, rosterOne, new DuelChoice("a1", Stance.ATTACK),
                rosterTwo, new DuelChoice("b1", Stance.DEFENSE), List.of()))
                .isInstanceOf(IllegalStateException.class);
        assertThat(rosterOne.getPlayedCharacterIds()).isEmpty();
    }
}
