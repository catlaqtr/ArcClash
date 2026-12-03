package com.arcclash.backend.simulation;

import com.arcclash.backend.game.cpu.CpuStrategy;
import com.arcclash.backend.game.cpu.WeightedCpuStrategy;
import com.arcclash.backend.game.random.RandomSource;

import java.util.List;
import java.util.Objects;
import java.util.function.Function;

/**
 * A CPU strategy taking part in simulations. A fresh instance is created for every seat of every
 * game, with that seat world's decision randomness, so games never share strategy state.
 */
record SimulationStrategy(String id, Function<RandomSource, CpuStrategy> factory) {

    static final SimulationStrategy WEIGHTED_V1 = new SimulationStrategy(WeightedCpuStrategy.ID, WeightedCpuStrategy::new);
    static final SimulationStrategy RANDOM_LEGAL = new SimulationStrategy(RandomLegalStrategy.ID, RandomLegalStrategy::new);
    static final SimulationStrategy GREEDY_POWER = new SimulationStrategy(GreedyPowerStrategy.ID, GreedyPowerStrategy::new);

    /** The strategies of the baseline (owner decision 2026-12-03). */
    static final List<SimulationStrategy> BASELINE = List.of(WEIGHTED_V1, RANDOM_LEGAL, GREEDY_POWER);

    SimulationStrategy {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(factory, "factory");
    }

    CpuStrategy create(RandomSource random) {
        CpuStrategy strategy = factory.apply(random);
        if (!strategy.id().equals(id)) {
            throw new IllegalStateException("strategy factory for " + id + " produced " + strategy.id());
        }
        return strategy;
    }
}
