package com.arcclash.backend.simulation;

import com.arcclash.backend.game.v3.SyntheticExpansion;
import com.arcclash.backend.simulation.V3SimulationRunner.Config;
import com.arcclash.backend.simulation.V3SimulationRunner.DeckPlan;
import com.arcclash.backend.simulation.V3SimulationRunner.Pairing;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The opt-in contract-v3 simulation (simulation harness v2, docs/simulation.md) on the synthetic
 * expansion. It runs only when {@code simulation.v3.seeds} is set:
 *
 * <pre>
 * ./mvnw test -Dtest=ExpansionSimulation -Dsimulation.v3.seeds=2000 -Djacoco.skip=true
 *     [-Dsimulation.masterSeed=20261207] [-Dsimulation.v3.decks=Ninja,Pirate]
 * </pre>
 *
 * <p>{@code simulation.v3.decks} names the factions of one fixed deck for every seat (taken in turn,
 * at least two); without it every seat world gets a random archetype deck. Output:
 * {@code target/simulation/v3/report.md} and {@code metrics.json}. The same settings always produce
 * the same files. It measures only, on synthetic content; it never changes content and says nothing
 * about the balance of the real expansion.
 */
@EnabledIfSystemProperty(named = "simulation.v3.seeds", matches = "[1-9][0-9]*")
class ExpansionSimulation {

    static final long DEFAULT_MASTER_SEED = 20_261_207L;

    @Test
    void runSyntheticExpansion() throws Exception {
        long seeds = Long.parseLong(System.getProperty("simulation.v3.seeds"));
        long masterSeed = Long.parseLong(System.getProperty("simulation.masterSeed", String.valueOf(DEFAULT_MASTER_SEED)));
        String deckFactions = System.getProperty("simulation.v3.decks");
        DeckPlan decks = deckFactions == null || deckFactions.isBlank() ? DeckPlan.ARCHETYPES
                : DeckPlan.fixed("deck", Arrays.stream(deckFactions.split(",")).map(String::trim).toList(), 0);
        Config config = new Config("synthetic expansion", SyntheticExpansion.ruleset(), masterSeed, seeds,
                V3SimulationRunner.allPairings(V3Strategies.ALL), decks);

        Map<Pairing, Metrics> results = V3SimulationRunner.run(config, true, System.out::println);
        Path output = Path.of("target", "simulation", "v3");
        new V3SimulationReport(config, results).write(output);
        System.out.println("Report written to " + output.toAbsolutePath().resolve("report.md"));

        results.values().forEach(metrics -> assertThat(metrics.clusters).isEqualTo(seeds));
        assertThat(List.copyOf(results.keySet())).hasSize(6);
    }
}
