package com.arcclash.backend.simulation;

import com.arcclash.backend.game.ruleset.StarterContent;
import com.arcclash.backend.simulation.SimulationRunner.Config;
import com.arcclash.backend.simulation.SimulationRunner.Pairing;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Small run inside the normal build: every pairing plays a few seeds with all rule invariants and the
 * duel-reconstruction check active, and a report is generated. It never asserts balance numbers.
 */
class SimulationSmokeTest {

    private static final Config CONFIG = new Config(StarterContent.PROTOTYPE_2, 7L, 12,
            SimulationRunner.allPairings(SimulationStrategy.BASELINE));

    @Test
    void everyPairingPlaysLegalMatchesAndProducesAReport() throws Exception {
        Map<Pairing, Metrics> results = SimulationRunner.run(CONFIG, true, message -> { });

        assertThat(results).hasSize(6);
        results.forEach((pairing, metrics) -> {
            assertThat(metrics.clusters).isEqualTo(12);
            assertThat(metrics.games).isEqualTo(12L * pairing.gamesPerSeed());
        });
        // 12 seeds x (3 self-play pairings x 2 games + 3 cross pairings x 4 games)
        assertThat(results.values().stream().mapToLong(m -> m.games).sum()).isEqualTo(216);

        Path output = Path.of("target", "simulation", "smoke");
        new SimulationReport(CONFIG, results).write(output);
        String markdown = Files.readString(output.resolve("report.md"));
        assertThat(markdown).contains("# Balance simulation report: prototype-2", "## Strategy head-to-head",
                "## Self-play: weighted-v1", "## Self-play: random-legal", "## Self-play: greedy-power",
                "### Characters", "### Magic", "### Synergies", "### Events", "### Duel Power and stacking");
        String json = Files.readString(output.resolve("metrics.json"));
        assertThat(json).contains("\"rulesetVersion\" : \"prototype-2\"");
        // Fixed field order, so the file is byte-identical across JVMs (Map.of order is per-JVM).
        assertThat(json).containsPattern("\"count\" : \\d+,\\s+\"mean\" : [-0-9.E]+,\\s+\"sd\" : ");
    }

    @Test
    void resultsDoNotDependOnThreadScheduling() {
        Config config = new Config(StarterContent.PROTOTYPE_2, 99L, 8,
                SimulationRunner.allPairings(SimulationStrategy.BASELINE));

        String sequential = new SimulationReport(config, SimulationRunner.run(config, false, message -> { })).json();
        String parallel = new SimulationReport(config, SimulationRunner.run(config, true, message -> { })).json();

        assertThat(parallel).isEqualTo(sequential);
    }
}
