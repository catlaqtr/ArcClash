package com.arcclash.backend.simulation;

import com.arcclash.backend.game.ruleset.StarterContent;
import com.arcclash.backend.simulation.SimulationRunner.Config;
import com.arcclash.backend.simulation.SimulationRunner.Pairing;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import java.nio.file.Path;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The opt-in balance baseline (docs/simulation.md). It runs only when {@code simulation.seeds} is
 * set, so the normal build stays fast:
 *
 * <pre>
 * ./mvnw test -Dtest=BalanceBaselineSimulation -Dsimulation.seeds=10000 -Djacoco.skip=true [-Dsimulation.masterSeed=20261203]
 * </pre>
 *
 * <p>Output: {@code target/simulation/baseline/report.md} and {@code metrics.json}. The same seeds
 * always produce the same numbers. The run measures only; it never changes content.
 */
@EnabledIfSystemProperty(named = "simulation.seeds", matches = "[1-9][0-9]*")
class BalanceBaselineSimulation {

    static final long DEFAULT_MASTER_SEED = 20_261_203L;

    @Test
    void runBaseline() throws Exception {
        long seeds = Long.parseLong(System.getProperty("simulation.seeds"));
        long masterSeed = Long.parseLong(System.getProperty("simulation.masterSeed", String.valueOf(DEFAULT_MASTER_SEED)));
        Config config = new Config(StarterContent.PROTOTYPE_2, masterSeed, seeds,
                SimulationRunner.allPairings(SimulationStrategy.BASELINE));

        Map<Pairing, Metrics> results = SimulationRunner.run(config, true, System.out::println);
        SimulationReport report = new SimulationReport(config, results);
        Path output = Path.of("target", "simulation", "baseline");
        report.write(output);
        System.out.println("Report written to " + output.toAbsolutePath().resolve("report.md"));

        results.values().forEach(metrics -> assertThat(metrics.clusters).isEqualTo(seeds));
    }
}
