package com.arcclash.backend.simulation;

import com.arcclash.backend.game.ruleset.StarterContent;
import com.arcclash.backend.simulation.MatchRecord.BySide;
import com.arcclash.backend.simulation.Metrics.ClusterTally;
import com.arcclash.backend.simulation.SimulatedQuickDuel.GameSetup;
import com.arcclash.backend.simulation.SeedWorld.World;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.LongStream;

/**
 * Runs simulated Quick Duels for every pairing over a range of seeds.
 *
 * <p><b>Rotation.</b> Every seed is played with every assignment of strategies and seat worlds to
 * the seats:
 * <ul>
 *     <li>self-play (A vs A): 2 games, the worlds swapped between seats;</li>
 *     <li>cross-play (A vs B): 4 games, each strategy in each seat with each world.</li>
 * </ul>
 * The seat-neutral streams (events, initial priority marker, engine) are the same for every game
 * of a seed. One seed is one cluster for the confidence intervals ({@link Estimate}).
 *
 * <p>Seeds run in parallel. Results do not depend on scheduling, because each game's randomness
 * comes only from its seed, and {@link Metrics} sums integers only.
 */
final class SimulationRunner {

    /** Two strategies meeting; equal strategies mean self-play. */
    record Pairing(SimulationStrategy first, SimulationStrategy second) {
        Pairing {
            Objects.requireNonNull(first, "first");
            Objects.requireNonNull(second, "second");
        }

        boolean selfPlay() {
            return first.id().equals(second.id());
        }

        String label() {
            return first.id() + " vs " + second.id();
        }

        int gamesPerSeed() {
            return selfPlay() ? 2 : 4;
        }
    }

    record Config(StarterContent content, long masterSeed, long seeds, List<Pairing> pairings) {
        Config {
            Objects.requireNonNull(content, "content");
            if (seeds < 2) {
                throw new IllegalArgumentException("at least two seeds are needed for an interval");
            }
            pairings = List.copyOf(pairings);
        }
    }

    /** Every strategy against itself, then every distinct cross pairing. */
    static List<Pairing> allPairings(List<SimulationStrategy> strategies) {
        List<Pairing> pairings = new ArrayList<>();
        strategies.forEach(strategy -> pairings.add(new Pairing(strategy, strategy)));
        for (int i = 0; i < strategies.size(); i++) {
            for (int j = i + 1; j < strategies.size(); j++) {
                pairings.add(new Pairing(strategies.get(i), strategies.get(j)));
            }
        }
        return pairings;
    }

    static List<GameSetup> rotation(Pairing pairing, SeedWorld seed) {
        World x = seed.x();
        World y = seed.y();
        SimulationStrategy a = pairing.first();
        SimulationStrategy b = pairing.second();
        List<GameSetup> games = new ArrayList<>();
        if (pairing.selfPlay()) {
            games.add(setup(a, x, a, y, seed));
            games.add(setup(a, y, a, x, seed));
        } else {
            games.add(setup(a, x, b, y, seed));
            games.add(setup(a, y, b, x, seed));
            games.add(setup(b, x, a, y, seed));
            games.add(setup(b, y, a, x, seed));
        }
        return games;
    }

    private static GameSetup setup(SimulationStrategy playerOne, World playerOneWorld, SimulationStrategy playerTwo,
                                   World playerTwoWorld, SeedWorld seed) {
        return new GameSetup(new BySide<>(playerOne, playerTwo), new BySide<>(playerOneWorld, playerTwoWorld),
                seed.eventsSeed(), seed.prioritySeed(), seed.engineSeed());
    }

    /**
     * Runs every pairing; the map keeps the configured pairing order.
     *
     * @param parallel whether seeds run on all cores (results are identical either way)
     */
    static Map<Pairing, Metrics> run(Config config, boolean parallel, Consumer<String> progress) {
        SimulatedQuickDuel simulator = new SimulatedQuickDuel(config.content());
        MetricsCollector collector = new MetricsCollector(config.content());
        Map<Pairing, Metrics> results = new LinkedHashMap<>();
        for (Pairing pairing : config.pairings()) {
            long started = System.nanoTime();
            LongStream seeds = LongStream.range(0, config.seeds());
            Metrics metrics = (parallel ? seeds.parallel() : seeds)
                    .mapToObj(index -> playSeed(simulator, collector, config, pairing, index))
                    .collect(Metrics::new, Metrics::addCluster, Metrics::merge);
            results.put(pairing, metrics);
            progress.accept(String.format("%s: %d seeds, %d games in %.1f s", pairing.label(), metrics.clusters,
                    metrics.games, (System.nanoTime() - started) / 1e9));
        }
        return results;
    }

    private static ClusterTally playSeed(SimulatedQuickDuel simulator, MetricsCollector collector, Config config,
                                         Pairing pairing, long index) {
        SeedWorld seed = SeedWorld.of(config.masterSeed(), index);
        ClusterTally tally = new ClusterTally();
        for (GameSetup setup : rotation(pairing, seed)) {
            MatchRecord record = simulator.play(setup);
            MatchInvariants.check(record, config.content());
            collector.collect(record, tally);
        }
        return tally;
    }
}
