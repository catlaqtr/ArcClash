package com.arcclash.backend.simulation;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * Aggregated simulation measurements of one pairing. A <em>cluster</em> is one seed: its games
 * share their seat worlds and are therefore not independent observations.
 *
 * <p>Everything stored is an integer sum, so aggregation is associative and commutative: merging
 * partial results from any number of threads in any order gives identical numbers.
 */
final class Metrics {

    /** Sums for a cluster-robust ratio estimate (successes over trials, summed over clusters). */
    static final class RatioSums {
        long numerator;
        long denominator;
        long numeratorSquares;
        long denominatorSquares;
        long crossProducts;

        void addCluster(long num, long den) {
            numerator += num;
            denominator += den;
            numeratorSquares += num * num;
            denominatorSquares += den * den;
            crossProducts += num * den;
        }

        void merge(RatioSums other) {
            numerator += other.numerator;
            denominator += other.denominator;
            numeratorSquares += other.numeratorSquares;
            denominatorSquares += other.denominatorSquares;
            crossProducts += other.crossProducts;
        }
    }

    /** Count, sum and sum of squares of integer observations. */
    static final class Moments {
        long count;
        long sum;
        long sumOfSquares;

        void add(long value) {
            count++;
            sum += value;
            sumOfSquares += value * value;
        }

        void merge(Moments other) {
            count += other.count;
            sum += other.sum;
            sumOfSquares += other.sumOfSquares;
        }

        double mean() {
            return count == 0 ? Double.NaN : (double) sum / count;
        }

        double standardDeviation() {
            if (count < 2) {
                return Double.NaN;
            }
            double mean = mean();
            return Math.sqrt(Math.max(0, (sumOfSquares - count * mean * mean) / (count - 1)));
        }
    }

    long clusters;
    long games;
    final Map<String, RatioSums> ratios = new TreeMap<>();
    final Map<String, Moments> moments = new TreeMap<>();
    final Map<String, Map<String, Long>> counts = new TreeMap<>();
    final Map<String, Long> maxima = new TreeMap<>();

    /** Adds one seed's games. Ratio sums take the cluster's totals, so squares are per cluster. */
    void addCluster(ClusterTally tally) {
        clusters++;
        games += tally.games;
        tally.ratios.forEach((key, pair) -> ratios.computeIfAbsent(key, k -> new RatioSums()).addCluster(pair[0], pair[1]));
        tally.moments.forEach((key, value) -> moments.computeIfAbsent(key, k -> new Moments()).merge(value));
        tally.counts.forEach((key, labels) -> labels.forEach((label, n) ->
                counts.computeIfAbsent(key, k -> new TreeMap<>()).merge(label, n, Long::sum)));
        tally.maxima.forEach((key, value) -> maxima.merge(key, value, Math::max));
    }

    void merge(Metrics other) {
        clusters += other.clusters;
        games += other.games;
        other.ratios.forEach((key, value) -> ratios.computeIfAbsent(key, k -> new RatioSums()).merge(value));
        other.moments.forEach((key, value) -> moments.computeIfAbsent(key, k -> new Moments()).merge(value));
        other.counts.forEach((key, labels) -> labels.forEach((label, n) ->
                counts.computeIfAbsent(key, k -> new TreeMap<>()).merge(label, n, Long::sum)));
        other.maxima.forEach((key, value) -> maxima.merge(key, value, Math::max));
    }

    /** The cluster-robust estimate for a ratio, or {@code null} if it was never observed. */
    Estimate estimate(String key) {
        RatioSums sums = ratios.get(key);
        return sums == null || sums.denominator == 0 ? null : Estimate.of(sums, clusters);
    }

    /** Raw observations of one seed (cluster), before they are folded into {@link Metrics}. */
    static final class ClusterTally {
        long games;
        final Map<String, long[]> ratios = new HashMap<>();
        final Map<String, Moments> moments = new HashMap<>();
        final Map<String, Map<String, Long>> counts = new HashMap<>();
        final Map<String, Long> maxima = new HashMap<>();

        /** One trial of a ratio: counts towards the denominator, and towards the numerator on success. */
        void hit(String key, boolean success) {
            long[] pair = ratios.computeIfAbsent(key, k -> new long[2]);
            pair[1]++;
            if (success) {
                pair[0]++;
            }
        }

        void observe(String key, long value) {
            moments.computeIfAbsent(key, k -> new Moments()).add(value);
        }

        void count(String key, String label) {
            counts.computeIfAbsent(key, k -> new HashMap<>()).merge(label, 1L, Long::sum);
        }

        void max(String key, long value) {
            maxima.merge(key, value, Math::max);
        }
    }
}
