package com.arcclash.backend.simulation;

import com.arcclash.backend.game.random.RandomSource;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Engine randomness that records the values drawn during one duel, so the duel can be
 * reconstructed and re-resolved counterfactually with exactly the same random outcomes.
 */
final class RecordingRandomSource implements RandomSource {
    private final RandomSource delegate;
    private final List<int[]> draws = new ArrayList<>();

    RecordingRandomSource(RandomSource delegate) {
        this.delegate = Objects.requireNonNull(delegate, "delegate");
    }

    @Override
    public int nextInt(int bound) {
        int value = delegate.nextInt(bound);
        draws.add(new int[] {bound, value});
        return value;
    }

    /** The draws since the last call, then forgets them. */
    List<int[]> takeDraws() {
        List<int[]> taken = List.copyOf(draws);
        draws.clear();
        return taken;
    }

    /**
     * Replays recorded draws in order. A counterfactual resolution that needs a draw the real one did
     * not make cannot be reconstructed faithfully, so it fails instead of inventing a value.
     */
    static RandomSource replay(List<int[]> draws) {
        return new RandomSource() {
            private int next;

            @Override
            public int nextInt(int bound) {
                if (next >= draws.size() || draws.get(next)[0] != bound) {
                    throw new IllegalStateException("counterfactual needs a random draw the duel did not make");
                }
                return draws.get(next++)[1];
            }
        };
    }
}
