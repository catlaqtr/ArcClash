package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.random.RandomSource;

import java.util.List;

/** Random helpers over the injected {@link RandomSource}: never a generator of their own. */
final class Draws {
    private static final int UNIT = 1 << 30;

    private Draws() {
    }

    /** A uniform value in [0, 1). */
    static double unit(RandomSource random) {
        return random.nextInt(UNIT) / (double) UNIT;
    }

    /** A seed for a derived evaluation stream, drawn from the injected source. */
    static long seed(RandomSource random) {
        return ((long) random.nextInt(UNIT) << 30) ^ random.nextInt(UNIT);
    }

    /** An index drawn with probability proportional to {@code weights} (non-negative, not all zero). */
    static int weighted(double[] weights, RandomSource random) {
        double total = 0;
        for (double w : weights) {
            total += Math.max(0, w);
        }
        if (total <= 0) {
            return random.nextInt(weights.length);
        }
        double target = unit(random) * total;
        double running = 0;
        for (int i = 0; i < weights.length; i++) {
            running += Math.max(0, weights[i]);
            if (target < running) {
                return i;
            }
        }
        return weights.length - 1;
    }

    /** An index by inverse CDF for a given uniform value (common random numbers). */
    static int byUnit(double[] probabilities, double u) {
        double running = 0;
        for (int i = 0; i < probabilities.length; i++) {
            running += probabilities[i];
            if (u < running) {
                return i;
            }
        }
        return probabilities.length - 1;
    }

    /**
     * A softmax choice over utilities. A temperature of (almost) zero picks the first best; otherwise
     * options within a few temperatures of the best keep a real chance, so no personality is fully
     * predictable.
     */
    static int softmax(double[] utilities, double temperature, RandomSource random) {
        int best = 0;
        for (int i = 1; i < utilities.length; i++) {
            if (utilities[i] > utilities[best]) {
                best = i;
            }
        }
        if (temperature <= 1e-9) {
            return best;
        }
        double[] weights = new double[utilities.length];
        for (int i = 0; i < utilities.length; i++) {
            weights[i] = Math.exp((utilities[i] - utilities[best]) / temperature);
        }
        return weighted(weights, random);
    }

    static double[] normalized(double[] weights) {
        double total = 0;
        for (double w : weights) {
            total += w;
        }
        double[] result = new double[weights.length];
        for (int i = 0; i < weights.length; i++) {
            result[i] = total <= 0 ? 1.0 / weights.length : weights[i] / total;
        }
        return result;
    }

    static <T> T any(List<T> values, RandomSource random) {
        return values.get(random.nextInt(values.size()));
    }
}
