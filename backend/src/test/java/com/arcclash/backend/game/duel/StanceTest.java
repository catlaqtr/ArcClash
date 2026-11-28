package com.arcclash.backend.game.duel;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class StanceTest {

    /** LOCKED counter cycle: Attack beats Speed, Speed beats Defense, Defense beats Attack. */
    @ParameterizedTest(name = "{0} counters {1}: {2}")
    @CsvSource({
            "ATTACK,  ATTACK,  false",
            "ATTACK,  DEFENSE, false",
            "ATTACK,  SPEED,   true",
            "DEFENSE, ATTACK,  true",
            "DEFENSE, DEFENSE, false",
            "DEFENSE, SPEED,   false",
            "SPEED,   ATTACK,  false",
            "SPEED,   DEFENSE, true",
            "SPEED,   SPEED,   false"
    })
    void counterMatrix(Stance stance, Stance opponent, boolean counters) {
        assertThat(stance.counters(opponent)).isEqualTo(counters);
    }

    @ParameterizedTest
    @CsvSource({"ATTACK, ATTACK", "DEFENSE, DEFENSE", "SPEED, SPEED"})
    void eachStanceDoublesItsMatchingStat(Stance stance, Stat stat) {
        assertThat(stance.matchingStat()).isEqualTo(stat);
    }
}
