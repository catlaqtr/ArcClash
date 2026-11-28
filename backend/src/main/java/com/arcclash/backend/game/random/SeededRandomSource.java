package com.arcclash.backend.game.random;

import java.util.Random;

/**
 * Reproducible randomness for tests and simulations. The same seed always yields the same
 * sequence. Not suitable for production matches because outputs are predictable.
 */
public final class SeededRandomSource implements RandomSource {

    private final Random random;

    public SeededRandomSource(long seed) {
        this.random = new Random(seed);
    }

    @Override
    public int nextInt(int bound) {
        if (bound <= 0) {
            throw new IllegalArgumentException("bound must be positive");
        }
        return random.nextInt(bound);
    }
}
