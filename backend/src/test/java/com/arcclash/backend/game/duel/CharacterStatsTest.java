package com.arcclash.backend.game.duel;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CharacterStatsTest {

    @Test
    void exposesEachStat() {
        CharacterStats stats = new CharacterStats(5, 6, 7);

        assertThat(stats.getAttack()).isEqualTo(5);
        assertThat(stats.getDefense()).isEqualTo(6);
        assertThat(stats.getSpeed()).isEqualTo(7);
        assertThat(stats.get(Stat.ATTACK)).isEqualTo(5);
        assertThat(stats.get(Stat.DEFENSE)).isEqualTo(6);
        assertThat(stats.get(Stat.SPEED)).isEqualTo(7);
        assertThat(stats.total()).isEqualTo(18);
    }

    @Test
    void zeroIsAllowedButNegativeIsRejected() {
        assertThat(new CharacterStats(0, 0, 0).total()).isZero();
        assertThatThrownBy(() -> new CharacterStats(-1, 6, 7)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new CharacterStats(5, -1, 7)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new CharacterStats(5, 6, -1)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void hasValueEquality() {
        assertThat(new CharacterStats(1, 2, 3))
                .isEqualTo(new CharacterStats(1, 2, 3))
                .hasSameHashCodeAs(new CharacterStats(1, 2, 3))
                .isNotEqualTo(new CharacterStats(3, 2, 1));
    }
}
