package com.arcclash.backend.game.random;

import java.security.SecureRandom;

/** Production randomness backed by {@link SecureRandom}; outcomes cannot be predicted from earlier outputs. */
public final class SecureRandomSource implements RandomSource {

    private final SecureRandom random = new SecureRandom();

    @Override
    public int nextInt(int bound) {
        if (bound <= 0) {
            throw new IllegalArgumentException("bound must be positive");
        }
        return random.nextInt(bound);
    }
}
