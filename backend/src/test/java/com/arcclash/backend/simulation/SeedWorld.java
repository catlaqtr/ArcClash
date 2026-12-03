package com.arcclash.backend.simulation;

/**
 * All random streams of one simulation seed. A seed defines two <em>seat worlds</em> (X and Y), each
 * with its own draft-offer and decision-randomness stream, plus streams shared by both seats (event
 * draws, the initial priority marker and engine randomness for random effects). The games of a seed
 * rotate strategies and worlds over the seats, so every strategy meets the same worlds from both
 * seats.
 *
 * <p>Stream seeds are SplitMix64 mixes of (master seed, seed index, stream id): neighbouring
 * {@code java.util.Random} seeds produce correlated first values, so raw indexes are never used.
 */
record SeedWorld(long seedIndex, World x, World y, long eventsSeed, long prioritySeed, long engineSeed) {

    /** One seat world: the seat's private draft offers and its strategy's decision randomness. */
    record World(String name, long draftSeed, long decisionSeed) {
    }

    static SeedWorld of(long masterSeed, long seedIndex) {
        return new SeedWorld(seedIndex,
                new World("X", derive(masterSeed, seedIndex, 1), derive(masterSeed, seedIndex, 2)),
                new World("Y", derive(masterSeed, seedIndex, 3), derive(masterSeed, seedIndex, 4)),
                derive(masterSeed, seedIndex, 5),
                derive(masterSeed, seedIndex, 6),
                derive(masterSeed, seedIndex, 7));
    }

    static long derive(long masterSeed, long seedIndex, int stream) {
        return mix(mix(mix(masterSeed) ^ seedIndex) + stream);
    }

    /** SplitMix64 finaliser: a bijective, well-distributed 64-bit mix. */
    static long mix(long value) {
        long z = value + 0x9E3779B97F4A7C15L;
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        return z ^ (z >>> 31);
    }
}
