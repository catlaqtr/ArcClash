package com.arcclash.backend.simulation;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

class EstimateTest {

    private static Metrics.RatioSums sums(long[]... clusters) {
        Metrics.RatioSums sums = new Metrics.RatioSums();
        for (long[] cluster : clusters) {
            sums.addCluster(cluster[0], cluster[1]);
        }
        return sums;
    }

    /** Hand-computed: p = 3/6; cluster variance 3/36 is twice the binomial 1/24, so deff = 2 and n_eff = 3. */
    @Test
    void clusteredVarianceWidensTheIntervalByTheDesignEffect() {
        Estimate e = Estimate.of(sums(new long[] {1, 2}, new long[] {2, 2}, new long[] {0, 2}), 3);

        assertThat(e.value()).isEqualTo(0.5);
        assertThat(e.designEffect()).isCloseTo(2.0, within(1e-12));
        // Wilson with p = 0.5, n = 3: 0.5 ± 0.37467
        assertThat(e.lower()).isCloseTo(0.12533, within(1e-4));
        assertThat(e.upper()).isCloseTo(0.87467, within(1e-4));
    }

    @Test
    void independentObservationsGiveTheOrdinaryWilsonInterval() {
        // 20 clusters of one trial each, 10 successes: design effect n/(n-1) = 20/19.
        long[][] clusters = new long[20][];
        for (int i = 0; i < 20; i++) {
            clusters[i] = new long[] {i < 10 ? 1 : 0, 1};
        }
        Estimate e = Estimate.of(sums(clusters), 20);

        assertThat(e.designEffect()).isCloseTo(20.0 / 19.0, within(1e-12));
        assertThat(e.upper() - e.lower()).isBetween(0.40, 0.45);
    }

    /** A paired design where every seed splits 1–1 has no variance: the estimate is exact. */
    @Test
    void perfectlyBalancedPairsAreExact() {
        Estimate e = Estimate.of(sums(new long[] {1, 2}, new long[] {1, 2}, new long[] {1, 2}, new long[] {1, 2}), 4);

        assertThat(e.value()).isEqualTo(0.5);
        assertThat(e.upper() - e.lower()).isLessThan(1e-3);
        assertThat(e.excludes(0.5)).isFalse();
    }

    /** Near 0% the interval keeps a sensible upper bound instead of collapsing to a point. */
    @Test
    void zeroSuccessesStillHaveAnUpperBound() {
        Estimate e = Estimate.of(sums(new long[] {0, 3}, new long[] {0, 3}, new long[] {0, 4}), 3);

        assertThat(e.value()).isZero();
        assertThat(e.lower()).isZero();
        assertThat(e.upper()).isBetween(0.2, 0.3); // Wilson upper bound for 0 of 10: 0.278
    }

    @Test
    void mergingPartialSumsEqualsAccumulatingDirectly() {
        Metrics.RatioSums direct = sums(new long[] {1, 3}, new long[] {2, 2}, new long[] {0, 1}, new long[] {4, 5});
        Metrics.RatioSums left = sums(new long[] {1, 3}, new long[] {2, 2});
        left.merge(sums(new long[] {0, 1}, new long[] {4, 5}));

        assertThat(Estimate.of(left, 4)).isEqualTo(Estimate.of(direct, 4));
    }

    @Test
    void excludesReportsWhetherTheIntervalMissesAValue() {
        Estimate e = new Estimate(60, 100, 0.6, 0.55, 0.65, 1, 100);

        assertThat(e.excludes(0.5)).isTrue();
        assertThat(e.excludes(0.6)).isFalse();
    }
}
