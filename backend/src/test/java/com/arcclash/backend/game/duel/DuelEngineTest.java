package com.arcclash.backend.game.duel;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.effect.DirectPowerModifier;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.EffectSource;
import com.arcclash.backend.game.effect.SourceType;
import com.arcclash.backend.game.effect.StatModifier;
import com.arcclash.backend.game.effect.StatSwap;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;

import java.util.List;
import java.util.Set;

import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_ONE;
import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_TWO;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DuelEngineTest {

    /** Reference fighters from design section 4.4 (illustrative cards, not catalog content). */
    private static final CharacterDefinition SHADOW_NINJA = fighter("shadow_ninja", 8, 3, 7, "Ninja");
    private static final CharacterDefinition IRON_KNIGHT = fighter("iron_knight", 5, 9, 4, "Knight");

    private final DuelEngine engine = new DuelEngine();

    private static CharacterDefinition fighter(String id, int atk, int def, int spd, String faction) {
        return new CharacterDefinition(id, id, new CharacterStats(atk, def, spd), Set.of(faction));
    }

    private static EffectSource source(SourceType type, String id) {
        return new EffectSource(type, id, id, type == SourceType.BATTLEFIELD_EVENT ? null : PLAYER_ONE);
    }

    private DuelResolution duel(CharacterDefinition one, Stance oneStance, CharacterDefinition two, Stance twoStance,
                                List<DuelEffect> effects, PlayerSide priorityHolder) {
        return engine.resolve(new DuelSide(one, oneStance), new DuelSide(two, twoStance), effects, priorityHolder);
    }

    private DuelResolution duel(CharacterDefinition one, Stance oneStance, CharacterDefinition two, Stance twoStance) {
        return duel(one, oneStance, two, twoStance, List.of(), PLAYER_ONE);
    }

    @Nested
    class ReferenceExamples {

        @Test
        void exampleA_ninjaAttackVersusKnightDefense_knightWins31to26() {
            DuelResolution result = duel(SHADOW_NINJA, Stance.ATTACK, IRON_KNIGHT, Stance.DEFENSE);

            assertThat(result.playerOne().finalPower()).isEqualTo(26);
            assertThat(result.playerTwo().finalPower()).isEqualTo(31);
            assertThat(result.playerTwo().counterBonus()).isEqualTo(4);
            assertThat(result.playerOne().receivedCounterBonus()).isFalse();
            assertThat(result.winner()).isEqualTo(PLAYER_TWO);
            assertThat(result.tieBreak()).isEqualTo(TieBreak.NONE);
        }

        @Test
        void exampleB_ninjaSpeedVersusKnightDefense_ninjaWins29to27() {
            DuelResolution result = duel(SHADOW_NINJA, Stance.SPEED, IRON_KNIGHT, Stance.DEFENSE);

            assertThat(result.playerOne().finalPower()).isEqualTo(29);
            assertThat(result.playerTwo().finalPower()).isEqualTo(27);
            assertThat(result.playerOne().counterBonus()).isEqualTo(4);
            assertThat(result.winner()).isEqualTo(PLAYER_ONE);
        }

        @Test
        void exampleC_ninjaSpeedVersusKnightAttack_knightWins27to25() {
            DuelResolution result = duel(SHADOW_NINJA, Stance.SPEED, IRON_KNIGHT, Stance.ATTACK);

            assertThat(result.playerOne().finalPower()).isEqualTo(25);
            assertThat(result.playerTwo().finalPower()).isEqualTo(27);
            assertThat(result.playerTwo().counterBonus()).isEqualTo(4);
            assertThat(result.winner()).isEqualTo(PLAYER_TWO);
        }

        /**
         * Example D, natively: the event gives the Attack-stance Ninja +1 SPD and a roster synergy
         * +2 SPD (26 -> 29); the Ninja's magic swaps the Knight's current ATK and DEF, so the Knight's
         * Defense stance now doubles DEF 5: 9 + 5 + 4 + 5 + 4 counter = 27. Ninja wins 29-27. The
         * effects are passed in a scrambled order: resolution order never depends on input order.
         */
        @Test
        void exampleD_eventSynergyAndStatSwap_ninjaWins29to27() {
            EffectSource windFestival = EffectSource.battlefieldEvent("wind-festival", "Wind Festival");
            EffectSource ninjaPack = EffectSource.rosterSynergy("ninja-pack", "Ninja Pack", PLAYER_ONE);
            EffectSource mirrorCurse = EffectSource.magic("mirror-curse", "Mirror Curse", PLAYER_ONE);
            List<DuelEffect> effects = List.of(
                    new StatSwap(mirrorCurse, PLAYER_TWO, Stat.ATTACK, Stat.DEFENSE),
                    new StatModifier(windFestival, PLAYER_ONE, Stat.SPEED, 1),
                    new StatModifier(ninjaPack, PLAYER_ONE, Stat.SPEED, 2));

            DuelResolution result = duel(SHADOW_NINJA, Stance.ATTACK, IRON_KNIGHT, Stance.DEFENSE, effects, PLAYER_ONE);

            assertThat(result.playerOne().finalPower()).isEqualTo(29);
            assertThat(result.playerTwo().finalPower()).isEqualTo(27);
            assertThat(result.playerTwo().finalStats()).isEqualTo(new CharacterStats(9, 5, 4));
            assertThat(result.playerTwo().counterBonus()).isEqualTo(4);
            assertThat(result.winner()).isEqualTo(PLAYER_ONE);
            assertThat(result.steps()).containsExactly(
                    new DuelStep.FighterRevealed(PLAYER_ONE, "shadow_ninja", new CharacterStats(8, 3, 7), Stance.ATTACK),
                    new DuelStep.FighterRevealed(PLAYER_TWO, "iron_knight", new CharacterStats(5, 9, 4), Stance.DEFENSE),
                    new DuelStep.StatModified(PLAYER_ONE, ninjaPack, Stat.SPEED, 2, 7, 9),
                    new DuelStep.StatModified(PLAYER_ONE, windFestival, Stat.SPEED, 1, 9, 10),
                    new DuelStep.StatsSwapped(PLAYER_TWO, mirrorCurse, Stat.ATTACK, Stat.DEFENSE,
                            new CharacterStats(5, 9, 4), new CharacterStats(9, 5, 4)),
                    new DuelStep.BasePowerCalculated(PLAYER_ONE, new CharacterStats(8, 3, 10), Stance.ATTACK, 21, 8, 29),
                    new DuelStep.BasePowerCalculated(PLAYER_TWO, new CharacterStats(9, 5, 4), Stance.DEFENSE, 18, 5, 23),
                    new DuelStep.CounterBonusApplied(PLAYER_TWO, Stance.DEFENSE, Stance.ATTACK, 4, 23, 27),
                    new DuelStep.FinalPower(PLAYER_ONE, 29),
                    new DuelStep.FinalPower(PLAYER_TWO, 27),
                    new DuelStep.WinnerDeclared(PLAYER_ONE, 29, 27));
            assertThat(IRON_KNIGHT.getStats()).as("the card definition is unchanged").isEqualTo(new CharacterStats(5, 9, 4));
        }
    }

    /** Every stance pairing for the reference fighters, with explicit expected numbers. */
    @ParameterizedTest(name = "Ninja {0} vs Knight {1} -> {2} vs {3}, winner {4}")
    @CsvSource({
            "ATTACK,  ATTACK,  26, 23, PLAYER_ONE",
            "ATTACK,  DEFENSE, 26, 31, PLAYER_TWO",
            "ATTACK,  SPEED,   30, 22, PLAYER_ONE",
            "DEFENSE, ATTACK,  25, 23, PLAYER_ONE",
            "DEFENSE, DEFENSE, 21, 27, PLAYER_TWO",
            "DEFENSE, SPEED,   21, 26, PLAYER_TWO",
            "SPEED,   ATTACK,  25, 27, PLAYER_TWO",
            "SPEED,   DEFENSE, 29, 27, PLAYER_ONE",
            "SPEED,   SPEED,   25, 22, PLAYER_ONE"
    })
    void fullStanceMatrix(Stance ninjaStance, Stance knightStance, int ninjaPower, int knightPower,
                          PlayerSide winner) {
        DuelResolution result = duel(SHADOW_NINJA, ninjaStance, IRON_KNIGHT, knightStance);

        assertThat(result.playerOne().finalPower()).isEqualTo(ninjaPower);
        assertThat(result.playerTwo().finalPower()).isEqualTo(knightPower);
        assertThat(result.winner()).isEqualTo(winner);
        assertThat(result.playerOne().receivedCounterBonus()).isEqualTo(ninjaStance.counters(knightStance));
        assertThat(result.playerTwo().receivedCounterBonus()).isEqualTo(knightStance.counters(ninjaStance));
        assertThat(result.playerOne().receivedCounterBonus() && result.playerTwo().receivedCounterBonus())
                .as("at most one side can receive the counter bonus").isFalse();
    }

    @ParameterizedTest
    @EnumSource(Stance.class)
    void stanceDoublesOnlyItsMatchingFinalStat(Stance stance) {
        CharacterDefinition distinct = fighter("distinct", 2, 3, 5, "Mage");
        DuelResolution result = duel(distinct, stance, distinct, stance);

        int expectedDoubled = distinct.getStats().get(stance.matchingStat());
        assertThat(result.playerOne().stanceStatValue()).isEqualTo(expectedDoubled);
        assertThat(result.playerOne().finalPower()).isEqualTo(10 + expectedDoubled);
        assertThat(result.playerOne().counterBonus()).as("mirror stance never counters").isZero();
    }

    @Nested
    class StatModifiers {

        @Test
        void plusTwoSpeedInSpeedStanceAddsFourPower() {
            List<DuelEffect> buff = List.of(
                    new StatModifier(source(SourceType.MAGIC, "haste"), PLAYER_ONE, Stat.SPEED, 2));

            int without = duel(SHADOW_NINJA, Stance.SPEED, IRON_KNIGHT, Stance.SPEED).playerOne().finalPower();
            int with = duel(SHADOW_NINJA, Stance.SPEED, IRON_KNIGHT, Stance.SPEED, buff, PLAYER_ONE)
                    .playerOne().finalPower();

            assertThat(with - without).isEqualTo(4);
        }

        @Test
        void plusTwoSpeedInAttackStanceAddsTwoPower() {
            List<DuelEffect> buff = List.of(
                    new StatModifier(source(SourceType.MAGIC, "haste"), PLAYER_ONE, Stat.SPEED, 2));

            int without = duel(SHADOW_NINJA, Stance.ATTACK, IRON_KNIGHT, Stance.ATTACK).playerOne().finalPower();
            int with = duel(SHADOW_NINJA, Stance.ATTACK, IRON_KNIGHT, Stance.ATTACK, buff, PLAYER_ONE)
                    .playerOne().finalPower();

            assertThat(with - without).isEqualTo(2);
        }

        @Test
        void modifiersOnlyAffectTheirTargetSide() {
            List<DuelEffect> debuff = List.of(
                    new StatModifier(source(SourceType.MAGIC, "armor_shatter"), PLAYER_TWO, Stat.DEFENSE, -3));

            DuelResolution result = duel(SHADOW_NINJA, Stance.ATTACK, IRON_KNIGHT, Stance.DEFENSE, debuff, PLAYER_ONE);

            assertThat(result.playerOne().finalStats()).isEqualTo(SHADOW_NINJA.getStats());
            assertThat(result.playerTwo().finalStats()).isEqualTo(new CharacterStats(5, 6, 4));
            assertThat(result.playerTwo().finalPower()).isEqualTo(15 + 6 + 4);
        }

        @Test
        void negativeSumIsFlooredAtZero() {
            CharacterDefinition weak = fighter("weak", 2, 5, 5, "Pirate");
            List<DuelEffect> debuff = List.of(
                    new StatModifier(source(SourceType.MAGIC, "curse"), PLAYER_ONE, Stat.ATTACK, -6));

            DuelResolution result = duel(weak, Stance.ATTACK, IRON_KNIGHT, Stance.ATTACK, debuff, PLAYER_ONE);

            assertThat(result.playerOne().finalStats()).isEqualTo(new CharacterStats(0, 5, 5));
            assertThat(result.playerOne().finalPower()).isEqualTo(10);
            assertThat(result.steps()).contains(new DuelStep.StatFloored(PLAYER_ONE, Stat.ATTACK, -4));
        }

        /** Decision D3: all additive modifiers are summed first, then the stat is floored once. */
        @Test
        void floorIsAppliedOnceAfterSummingAllModifiers() {
            CharacterDefinition slow = fighter("slow", 5, 5, 3, "Knight");
            List<DuelEffect> effects = List.of(
                    new StatModifier(EffectSource.battlefieldEvent("heavy_fog", "Heavy Fog"), PLAYER_ONE, Stat.SPEED, -5),
                    new StatModifier(source(SourceType.MAGIC, "haste"), PLAYER_ONE, Stat.SPEED, 3));

            DuelResolution result = duel(slow, Stance.SPEED, IRON_KNIGHT, Stance.ATTACK, effects, PLAYER_ONE);

            assertThat(result.playerOne().finalStats().getSpeed()).isEqualTo(1);
            assertThat(result.steps()).noneMatch(step -> step instanceof DuelStep.StatFloored);
        }

        @Test
        void directPowerModifierIsAddedAfterCounterBonusAndNotDoubled() {
            List<DuelEffect> burst = List.of(
                    new DirectPowerModifier(source(SourceType.MAGIC, "burst"), PLAYER_ONE, 5));

            DuelResolution result = duel(SHADOW_NINJA, Stance.SPEED, IRON_KNIGHT, Stance.DEFENSE, burst, PLAYER_ONE);

            assertThat(result.playerOne().finalPower()).isEqualTo(29 + 5);
            assertThat(result.playerOne().directPowerModifier()).isEqualTo(5);
            assertThat(result.playerOne().finalStats()).isEqualTo(SHADOW_NINJA.getStats());
            int counterIndex = indexOf(result, DuelStep.CounterBonusApplied.class);
            int powerIndex = indexOf(result, DuelStep.PowerModified.class);
            assertThat(counterIndex).isLessThan(powerIndex);
        }

        @Test
        void counterBonusComesFromRules() {
            DuelEngine customEngine = new DuelEngine(new DuelRules(7));

            DuelResolution result = customEngine.resolve(new DuelSide(SHADOW_NINJA, Stance.SPEED),
                    new DuelSide(IRON_KNIGHT, Stance.DEFENSE), List.of(), PLAYER_ONE);

            assertThat(result.playerOne().counterBonus()).isEqualTo(7);
            assertThat(result.playerOne().finalPower()).isEqualTo(18 + 7 + 7);
        }
    }

    @Nested
    class TieBreaks {

        @Test
        void equalPowerIsWonByHigherFinalSpeed() {
            CharacterDefinition quick = fighter("quick", 5, 6, 7, "Ninja");   // ATK stance: 18 + 5 = 23
            CharacterDefinition sturdy = fighter("sturdy", 6, 6, 5, "Knight"); // ATK stance: 17 + 6 = 23

            DuelResolution result = duel(quick, Stance.ATTACK, sturdy, Stance.ATTACK, List.of(), PLAYER_TWO);

            assertThat(result.playerOne().finalPower()).isEqualTo(result.playerTwo().finalPower());
            assertThat(result.winner()).isEqualTo(PLAYER_ONE);
            assertThat(result.tieBreak()).isEqualTo(TieBreak.FINAL_SPEED);
        }

        @Test
        void speedTieBreakUsesFinalSpeedAfterModifiers() {
            CharacterDefinition quick = fighter("quick", 5, 6, 7, "Ninja");
            CharacterDefinition sturdy = fighter("sturdy", 6, 6, 5, "Knight");
            // P1 loses 3 SPD (power 20); P2 loses 3 ATK (power 17) — then +3 direct power ties at 20.
            List<DuelEffect> effects = List.of(
                    new StatModifier(source(SourceType.MAGIC, "snare"), PLAYER_ONE, Stat.SPEED, -3),
                    new StatModifier(source(SourceType.MAGIC, "weaken"), PLAYER_TWO, Stat.ATTACK, -3),
                    new DirectPowerModifier(source(SourceType.MAGIC, "rally"), PLAYER_TWO, 3));

            DuelResolution result = duel(quick, Stance.ATTACK, sturdy, Stance.ATTACK, effects, PLAYER_ONE);

            assertThat(result.playerOne().finalPower()).isEqualTo(20);
            assertThat(result.playerTwo().finalPower()).isEqualTo(20);
            assertThat(result.playerOne().finalStats().getSpeed()).isEqualTo(4);
            assertThat(result.playerTwo().finalStats().getSpeed()).isEqualTo(5);
            assertThat(result.winner()).isEqualTo(PLAYER_TWO);
            assertThat(result.tieBreak()).isEqualTo(TieBreak.FINAL_SPEED);
        }

        @ParameterizedTest
        @EnumSource(PlayerSide.class)
        void fullTieIsWonByPriorityMarkerHolder(PlayerSide holder) {
            DuelResolution result = duel(SHADOW_NINJA, Stance.DEFENSE, SHADOW_NINJA, Stance.DEFENSE, List.of(), holder);

            assertThat(result.winner()).isEqualTo(holder);
            assertThat(result.tieBreak()).isEqualTo(TieBreak.PRIORITY_MARKER);
            assertThat(result.steps()).contains(new DuelStep.TieBroken(TieBreak.PRIORITY_MARKER, holder, 7, 7, holder));
        }
    }

    @Nested
    class ResolutionLog {

        @Test
        void logRecordsEveryStepInOrder() {
            List<DuelEffect> effects = List.of(
                    new StatModifier(source(SourceType.MAGIC, "flame"), PLAYER_ONE, Stat.ATTACK, 3),
                    new StatModifier(EffectSource.battlefieldEvent("blood_moon", "Blood Moon"), PLAYER_TWO, Stat.ATTACK, 2));

            DuelResolution result = duel(SHADOW_NINJA, Stance.ATTACK, IRON_KNIGHT, Stance.DEFENSE, effects, PLAYER_ONE);

            assertThat(result.steps()).extracting(step -> step.getClass().getSimpleName()).containsExactly(
                    "FighterRevealed", "FighterRevealed",
                    "StatModified", "StatModified",
                    "BasePowerCalculated", "BasePowerCalculated",
                    "CounterBonusApplied",
                    "FinalPower", "FinalPower",
                    "WinnerDeclared");
            // Ninja ATK 11/3/7 in Attack stance = 32; Knight ATK 7/9/4 in Defense stance + counter = 33.
            assertThat(result.steps().getLast()).isEqualTo(new DuelStep.WinnerDeclared(PLAYER_TWO, 33, 32));
        }

        @Test
        void effectsApplyInSourceOrderRegardlessOfInputOrder() {
            EffectSource magic = source(SourceType.MAGIC, "flame");
            EffectSource event = EffectSource.battlefieldEvent("blood_moon", "Blood Moon");
            EffectSource roster = source(SourceType.ROSTER_SYNERGY, "ninja_pair");
            List<DuelEffect> effects = List.of(
                    new StatModifier(magic, PLAYER_ONE, Stat.ATTACK, 3),
                    new StatModifier(event, PLAYER_ONE, Stat.ATTACK, 2),
                    new StatModifier(roster, PLAYER_ONE, Stat.ATTACK, 1));

            DuelResolution result = duel(SHADOW_NINJA, Stance.ATTACK, IRON_KNIGHT, Stance.DEFENSE, effects, PLAYER_ONE);

            assertThat(result.steps()).filteredOn(DuelStep.StatModified.class::isInstance)
                    .containsExactly(
                            new DuelStep.StatModified(PLAYER_ONE, roster, Stat.ATTACK, 1, 8, 9),
                            new DuelStep.StatModified(PLAYER_ONE, event, Stat.ATTACK, 2, 9, 11),
                            new DuelStep.StatModified(PLAYER_ONE, magic, Stat.ATTACK, 3, 11, 14));
        }

        @Test
        void tieBreakIsLoggedOnlyWhenPowersTie() {
            assertThat(duel(SHADOW_NINJA, Stance.ATTACK, IRON_KNIGHT, Stance.DEFENSE).steps())
                    .noneMatch(step -> step instanceof DuelStep.TieBroken);
        }
    }

    @Test
    void resolutionIsDeterministic() {
        List<DuelEffect> effects = List.of(
                new StatModifier(source(SourceType.MAGIC, "flame"), PLAYER_ONE, Stat.ATTACK, 3),
                new DirectPowerModifier(source(SourceType.MAGIC, "burst"), PLAYER_TWO, 5));

        DuelResolution first = duel(SHADOW_NINJA, Stance.SPEED, IRON_KNIGHT, Stance.ATTACK, effects, PLAYER_TWO);
        DuelResolution second = duel(SHADOW_NINJA, Stance.SPEED, IRON_KNIGHT, Stance.ATTACK, effects, PLAYER_TWO);

        assertThat(second).isEqualTo(first);
    }

    @Test
    void catalogDefinitionsAreNeverModified() {
        CharacterStats before = SHADOW_NINJA.getStats();
        List<DuelEffect> effects = List.of(
                new StatModifier(source(SourceType.MAGIC, "curse"), PLAYER_ONE, Stat.ATTACK, -8),
                new StatModifier(source(SourceType.MAGIC, "haste"), PLAYER_ONE, Stat.SPEED, 4));

        duel(SHADOW_NINJA, Stance.ATTACK, IRON_KNIGHT, Stance.DEFENSE, effects, PLAYER_ONE);
        DuelResolution later = duel(SHADOW_NINJA, Stance.ATTACK, IRON_KNIGHT, Stance.DEFENSE);

        assertThat(SHADOW_NINJA.getStats()).isSameAs(before).isEqualTo(new CharacterStats(8, 3, 7));
        assertThat(later.playerOne().finalPower()).isEqualTo(26);
    }

    @Test
    void rejectsMissingInputs() {
        DuelSide side = new DuelSide(SHADOW_NINJA, Stance.ATTACK);
        assertThatThrownBy(() -> engine.resolve(null, side, List.of(), PLAYER_ONE)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> engine.resolve(side, side, null, PLAYER_ONE)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> engine.resolve(side, side, List.of(), null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> new DuelRules(-1)).isInstanceOf(IllegalArgumentException.class);
    }

    private static int indexOf(DuelResolution result, Class<? extends DuelStep> type) {
        for (int i = 0; i < result.steps().size(); i++) {
            if (type.isInstance(result.steps().get(i))) {
                return i;
            }
        }
        throw new AssertionError("no step of type " + type.getSimpleName());
    }
}
