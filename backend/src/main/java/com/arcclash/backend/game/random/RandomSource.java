package com.arcclash.backend.game.random;

/**
 * Source of randomness for authoritative game decisions (draft offers, event offers,
 * initial tie-priority holder, future random stance changes).
 *
 * <p>Game rules never create their own random generators; they receive a
 * {@code RandomSource}, so tests can be deterministic and production can use a
 * cryptographically strong generator. Every random outcome that affects a match must be
 * recorded by the caller (persisted offer, resolution log, set state) so it is never
 * re-rolled and can be explained later.
 */
@FunctionalInterface
public interface RandomSource {

    /**
     * Returns a uniformly distributed value in {@code [0, bound)}.
     *
     * @throws IllegalArgumentException if {@code bound <= 0}
     */
    int nextInt(int bound);
}
