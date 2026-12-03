package com.arcclash.backend.simulation;

/**
 * A proportion with a 95% confidence interval that accounts for clustered (paired) observations.
 *
 * <p><b>Point estimate:</b> the ratio of summed successes to summed trials over all clusters (seeds).
 *
 * <p><b>Uncertainty:</b> games of one seed share their worlds, and a character may play several
 * duels in one game, so observations are not independent. The variance of the ratio is estimated
 * with the linearised (cluster-robust) ratio estimator:
 * {@code Var(p) = n/(n-1) * Σ(y_i - p·x_i)² / (Σx_i)²}, where {@code y_i} and {@code x_i} are cluster
 * {@code i}'s successes and trials and {@code n} the number of clusters.
 *
 * <p><b>Design effect:</b> its ratio to the independent binomial variance {@code p(1-p)/Σx} is the
 * design effect {@code deff}.
 * <ul>
 *     <li>Above 1: observations cluster.</li>
 *     <li>Below 1: the pairing cancels noise, for example seat effects in mirrored games.</li>
 * </ul>
 * It is 1 when {@code p} is 0 or 1.
 *
 * <p><b>Interval:</b> a Wilson score interval on the effective sample size {@code Σx / deff}. This
 * keeps the clustered variance and stays well-behaved near 0% and 100%, where a normal interval
 * would collapse to a point.
 *
 * @param successes    summed numerator
 * @param trials       summed denominator
 * @param value        successes / trials
 * @param lower        lower bound of the 95% interval
 * @param upper        upper bound of the 95% interval
 * @param designEffect clustered variance relative to independent observations
 * @param clusters     number of clusters (seeds) in the sample
 */
record Estimate(long successes, long trials, double value, double lower, double upper, double designEffect,
                long clusters) {

    static final double Z_95 = 1.959963984540054;
    /** Keeps the effective sample size finite when the pairing removes all variance. */
    private static final double MIN_DESIGN_EFFECT = 1e-6;

    static Estimate of(Metrics.RatioSums sums, long clusters) {
        double trials = sums.denominator;
        double p = sums.numerator / trials;
        double binomialVariance = p * (1 - p) / trials;
        double designEffect = 1;
        if (clusters > 1 && binomialVariance > 0) {
            double residualSquares = sums.numeratorSquares - 2 * p * sums.crossProducts + p * p * sums.denominatorSquares;
            double clusterVariance = clusters / (clusters - 1.0) * Math.max(0, residualSquares) / (trials * trials);
            designEffect = Math.max(MIN_DESIGN_EFFECT, clusterVariance / binomialVariance);
        }
        double n = trials / designEffect;
        double z2 = Z_95 * Z_95;
        double denominator = 1 + z2 / n;
        double centre = (p + z2 / (2 * n)) / denominator;
        double halfWidth = Z_95 * Math.sqrt(p * (1 - p) / n + z2 / (4 * n * n)) / denominator;
        return new Estimate(sums.numerator, sums.denominator, p, Math.max(0, centre - halfWidth),
                Math.min(1, centre + halfWidth), designEffect, clusters);
    }

    /** True if the interval lies entirely above or below {@code neutral}. */
    boolean excludes(double neutral) {
        return upper < neutral || lower > neutral;
    }
}
