package com.arcclash.backend.game.v3.engine;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.DuelEngine;
import com.arcclash.backend.game.duel.DuelResolution;
import com.arcclash.backend.game.duel.DuelSide;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.duel.TieBreak;
import com.arcclash.backend.game.effect.EffectSource;
import com.arcclash.backend.game.effect.StatModifier;
import com.arcclash.backend.game.effect.StatSwap;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.model.Target;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;

import java.util.List;
import java.util.Set;

import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_ONE;
import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_TWO;
import static com.arcclash.backend.game.v3.V3.KNIGHT;
import static com.arcclash.backend.game.v3.V3.NINJA;
import static com.arcclash.backend.game.v3.V3.always;
import static com.arcclash.backend.game.v3.V3.duel;
import static com.arcclash.backend.game.v3.V3.event;
import static com.arcclash.backend.game.v3.V3.magic;
import static com.arcclash.backend.game.v3.V3.rosterSynergy;
import static com.arcclash.backend.game.v3.V3.side;
import static com.arcclash.backend.game.v3.V3.stat;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Acceptance criterion 9 of the E2 plan: the master design's reference examples (section 4.4) give
 * the same results under contract v3 as under v2, and a v3 duel without effects matches the v2
 * engine for every stance pairing and tie situation.
 */
class DuelEngineV3ReferenceTest {

    private final DuelEngineV3 engine = new DuelEngineV3();
    private final DuelEngine v2 = new DuelEngine();

    @Test
    void exampleA_ninjaAttackVersusKnightDefense_knightWins31to26() {
        ResolutionV3 result = engine.resolve(duel(side(NINJA, Stance.ATTACK), side(KNIGHT, Stance.DEFENSE)));

        assertThat(result.playerOne().power()).isEqualTo(26);
        assertThat(result.playerTwo().power()).isEqualTo(31);
        assertThat(result.playerTwo().counterBonus()).isEqualTo(4);
        assertThat(result.winner()).isEqualTo(PLAYER_TWO);
        assertThat(result.tieBreak()).isEqualTo(TieBreak.NONE);
    }

    @Test
    void exampleB_ninjaSpeedVersusKnightDefense_ninjaWins29to27() {
        ResolutionV3 result = engine.resolve(duel(side(NINJA, Stance.SPEED), side(KNIGHT, Stance.DEFENSE)));

        assertThat(result.playerOne().power()).isEqualTo(29);
        assertThat(result.playerTwo().power()).isEqualTo(27);
        assertThat(result.winner()).isEqualTo(PLAYER_ONE);
    }

    @Test
    void exampleC_ninjaSpeedVersusKnightAttack_knightWins27to25() {
        ResolutionV3 result = engine.resolve(duel(side(NINJA, Stance.SPEED), side(KNIGHT, Stance.ATTACK)));

        assertThat(result.playerOne().power()).isEqualTo(25);
        assertThat(result.playerTwo().power()).isEqualTo(27);
        assertThat(result.winner()).isEqualTo(PLAYER_TWO);
    }

    /** Example D in v3 terms: event +1 SPD to Ninjas, roster synergy +2 SPD, the Ninja's magic swaps the Knight's ATK and DEF. */
    @Test
    void exampleD_eventSynergyAndStatSwap_ninjaWins29to27() {
        var windFestival = event("wind-festival", always(stat(Target.factionFighters("Ninja"), Stat.SPEED, 1)));
        var ninjaPack = rosterSynergy("ninja-pack", always(stat(Target.SELF, Stat.SPEED, 2)));
        var mirrorCurse = magic("mirror-curse", always(new com.arcclash.backend.game.v3.model.EffectSpec.Swap(
                Target.OPPONENT, Stat.ATTACK, Stat.DEFENSE)));

        ResolutionV3 result = engine.resolve(duel(windFestival, side(NINJA, Stance.ATTACK, mirrorCurse, ninjaPack),
                side(KNIGHT, Stance.DEFENSE)));

        assertThat(result.playerOne().power()).isEqualTo(29);
        assertThat(result.playerTwo().power()).isEqualTo(27);
        assertThat(result.playerTwo().finalStats()).isEqualTo(new CharacterStats(9, 5, 4));
        assertThat(result.playerOne().finalStats()).isEqualTo(new CharacterStats(8, 3, 10));
        assertThat(result.winner()).isEqualTo(PLAYER_ONE);
        assertThat(NINJA.stats()).as("the card definition is unchanged").isEqualTo(new CharacterStats(8, 3, 7));

        // The same duel in v2 terms gives the same numbers.
        DuelResolution reference = v2.resolve(new DuelSide(v2(NINJA), Stance.ATTACK), new DuelSide(v2(KNIGHT), Stance.DEFENSE),
                List.of(new StatSwap(EffectSource.magic("mirror-curse", "m", PLAYER_ONE), PLAYER_TWO, Stat.ATTACK, Stat.DEFENSE),
                        new StatModifier(EffectSource.battlefieldEvent("wind-festival", "w"), PLAYER_ONE, Stat.SPEED, 1),
                        new StatModifier(EffectSource.rosterSynergy("ninja-pack", "n", PLAYER_ONE), PLAYER_ONE, Stat.SPEED, 2)),
                PLAYER_ONE);
        assertThat(result.playerOne().power()).isEqualTo(reference.playerOne().finalPower());
        assertThat(result.playerTwo().power()).isEqualTo(reference.playerTwo().finalPower());
    }

    @ParameterizedTest(name = "Ninja {0} vs Knight {1}")
    @CsvSource({
            "ATTACK,ATTACK", "ATTACK,DEFENSE", "ATTACK,SPEED", "DEFENSE,ATTACK", "DEFENSE,DEFENSE", "DEFENSE,SPEED",
            "SPEED,ATTACK", "SPEED,DEFENSE", "SPEED,SPEED"})
    void everyStancePairingMatchesContractV2WithoutEffects(Stance one, Stance two) {
        for (PlayerSide holder : PlayerSide.values()) {
            ResolutionV3 result = engine.resolve(new DuelSetupV3(4, com.arcclash.backend.game.v3.V3.CALM,
                    side(NINJA, one), side(KNIGHT, two), 1, holder));
            DuelResolution reference = v2.resolve(new DuelSide(v2(NINJA), one), new DuelSide(v2(KNIGHT), two), List.of(),
                    holder);
            assertSame(result, reference);
        }
    }

    @ParameterizedTest
    @EnumSource(PlayerSide.class)
    void tiesAreBrokenByFinalSpeedThenThePriorityMarkerAsInContractV2(PlayerSide holder) {
        CharacterCard mirror = com.arcclash.backend.game.v3.V3.fighter("mirror", "Knight", 5, 5, 5);
        CharacterCard slower = com.arcclash.backend.game.v3.V3.fighter("slower", "Knight", 6, 5, 4);
        for (CharacterCard opponent : List.of(mirror, slower)) {
            ResolutionV3 result = engine.resolve(new DuelSetupV3(4, com.arcclash.backend.game.v3.V3.CALM,
                    side(mirror, Stance.DEFENSE), side(opponent, Stance.DEFENSE), 1, holder));
            DuelResolution reference = v2.resolve(new DuelSide(v2(mirror), Stance.DEFENSE),
                    new DuelSide(v2(opponent), Stance.DEFENSE), List.of(), holder);
            assertSame(result, reference);
        }
    }

    private static void assertSame(ResolutionV3 result, DuelResolution reference) {
        assertThat(result.winner()).isEqualTo(reference.winner());
        assertThat(result.tieBreak()).isEqualTo(reference.tieBreak());
        assertThat(result.playerOne().power()).isEqualTo(reference.playerOne().finalPower());
        assertThat(result.playerTwo().power()).isEqualTo(reference.playerTwo().finalPower());
        assertThat(result.playerOne().counterBonus()).isEqualTo(reference.playerOne().counterBonus());
        assertThat(result.playerTwo().counterBonus()).isEqualTo(reference.playerTwo().counterBonus());
        assertThat(result.playerOne().finalStats()).isEqualTo(reference.playerOne().finalStats());
        assertThat(result.effects()).isEmpty();
    }

    private static CharacterDefinition v2(CharacterCard card) {
        return new CharacterDefinition(card.id(), card.name(), card.stats(), Set.of(card.faction()));
    }
}
