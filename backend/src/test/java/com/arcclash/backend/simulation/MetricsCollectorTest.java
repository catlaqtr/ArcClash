package com.arcclash.backend.simulation;

import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.DuelResolution;
import com.arcclash.backend.game.duel.FighterResolution;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.TieBreak;
import com.arcclash.backend.game.ruleset.StarterContent;
import com.arcclash.backend.simulation.MatchRecord.BySide;
import com.arcclash.backend.simulation.Metrics.ClusterTally;
import com.arcclash.backend.simulation.SimulatedQuickDuel.GameSetup;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class MetricsCollectorTest {

    private static final StarterContent CONTENT = StarterContent.PROTOTYPE_2;

    private static MatchRecord match(long seedIndex) {
        SeedWorld seed = SeedWorld.of(42L, seedIndex);
        return new SimulatedQuickDuel(CONTENT).play(new GameSetup(
                new BySide<>(SimulationStrategy.WEIGHTED_V1, SimulationStrategy.GREEDY_POWER),
                new BySide<>(seed.x(), seed.y()), seed.eventsSeed(), seed.prioritySeed(), seed.engineSeed()));
    }

    private static long trials(ClusterTally tally, String suffix) {
        return tally.ratios.entrySet().stream().filter(e -> e.getKey().endsWith(suffix))
                .mapToLong(e -> e.getValue()[1]).sum();
    }

    private static long successes(ClusterTally tally, String suffix) {
        return tally.ratios.entrySet().stream().filter(e -> e.getKey().endsWith(suffix))
                .mapToLong(e -> e.getValue()[0]).sum();
    }

    /** The observations add up to exactly what happened in the match. */
    @Test
    void observationsAreConsistentWithTheTranscript() {
        for (long seed = 0; seed < 20; seed++) {
            MatchRecord record = match(seed);
            ClusterTally tally = new ClusterTally();
            new MetricsCollector(CONTENT).collect(record, tally);
            int duels = record.duels().size();

            assertThat(tally.games).isEqualTo(1);
            assertThat(trials(tally, ".duel_win")).isEqualTo(2L * 2 * duels); // per character and per faction
            assertThat(successes(tally, ".duel_win")).isEqualTo(2L * duels);  // exactly one winner per duel
            assertThat(trials(tally, ".pick_when_offered")).isEqualTo(2L * 2 * 15);
            assertThat(successes(tally, ".pick_when_offered")).isEqualTo(2L * 2 * 5);
            assertThat(trials(tally, ".played_when_drafted")).isEqualTo(2L * 5);
            assertThat(successes(tally, ".played_when_drafted")).isEqualTo(2L * duels);
            assertThat(trials(tally, ".selected")).isEqualTo(2L * 8);
            assertThat(successes(tally, ".selected")).isEqualTo(2L * 2);
            assertThat(tally.ratios.get("seat.player_one_win")).containsExactly(
                    record.winner() == PlayerSide.PLAYER_ONE ? 1 : 0, 1);
            Map<String, Long> score = tally.counts.get("shape.final_score");
            assertThat(score).containsOnlyKeys("3-" + (duels - 3));
            assertThat(tally.ratios.get("h2h.weighted-v1.vs.greedy-power")[0]
                    + tally.ratios.get("h2h.greedy-power.vs.weighted-v1")[0]).isEqualTo(1);
        }
    }

    @Test
    void swingIsTheChangeInTheSidesDuelPowerMargin() {
        DuelResolution actual = resolution(30, 25);
        DuelResolution without = resolution(27, 28);

        assertThat(MetricsCollector.swing(actual, without, PlayerSide.PLAYER_ONE)).isEqualTo(5 - (-1));
        assertThat(MetricsCollector.swing(actual, without, PlayerSide.PLAYER_TWO)).isEqualTo(-6);
    }

    @Test
    void archetypeIsTheUniqueHighestStat() {
        assertThat(MetricsCollector.archetype(new CharacterStats(9, 3, 8))).isEqualTo("ATTACK");
        assertThat(MetricsCollector.archetype(new CharacterStats(4, 10, 4))).isEqualTo("DEFENSE");
        assertThat(MetricsCollector.archetype(new CharacterStats(6, 5, 10))).isEqualTo("SPEED");
        assertThat(MetricsCollector.archetype(new CharacterStats(7, 7, 7))).isEqualTo("BALANCED");
        assertThat(MetricsCollector.archetype(new CharacterStats(8, 5, 8))).isEqualTo("BALANCED");
    }

    @Test
    void quantilesReadAnIntegerHistogram() {
        Metrics metrics = new Metrics();
        ClusterTally tally = new ClusterTally();
        for (int value = 1; value <= 100; value++) {
            tally.count("x", String.valueOf(value));
        }
        metrics.addCluster(tally);

        assertThat(SimulationReport.quantiles(metrics, "x", 0.1, 0.5, 0.99)).isEqualTo("10 / 50 / 99");
    }

    private static DuelResolution resolution(int playerOnePower, int playerTwoPower) {
        CharacterStats stats = new CharacterStats(1, 1, 1);
        FighterResolution one = new FighterResolution(PlayerSide.PLAYER_ONE, "a", stats, stats, Stance.ATTACK,
                Stance.ATTACK, 3, 1, 0, 0, playerOnePower, false);
        FighterResolution two = new FighterResolution(PlayerSide.PLAYER_TWO, "b", stats, stats, Stance.ATTACK,
                Stance.ATTACK, 3, 1, 0, 0, playerTwoPower, false);
        PlayerSide winner = playerOnePower >= playerTwoPower ? PlayerSide.PLAYER_ONE : PlayerSide.PLAYER_TWO;
        return new DuelResolution(winner, TieBreak.NONE, one, two, List.of());
    }
}
