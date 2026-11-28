package com.arcclash.backend.game.random;

import org.junit.jupiter.api.Test;

import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RandomSourceTest {

    @Test
    void seededSourceIsReproducible() {
        SeededRandomSource first = new SeededRandomSource(123);
        SeededRandomSource second = new SeededRandomSource(123);

        int[] a = IntStream.range(0, 20).map(i -> first.nextInt(21)).toArray();
        int[] b = IntStream.range(0, 20).map(i -> second.nextInt(21)).toArray();

        assertThat(a).containsExactly(b);
    }

    @Test
    void valuesStayWithinBounds() {
        RandomSource secure = new SecureRandomSource();
        RandomSource seeded = new SeededRandomSource(1);
        for (int i = 0; i < 1_000; i++) {
            assertThat(secure.nextInt(3)).isBetween(0, 2);
            assertThat(seeded.nextInt(3)).isBetween(0, 2);
        }
    }

    @Test
    void nonPositiveBoundIsRejected() {
        assertThatThrownBy(() -> new SecureRandomSource().nextInt(0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new SeededRandomSource(1).nextInt(-1)).isInstanceOf(IllegalArgumentException.class);
    }
}
