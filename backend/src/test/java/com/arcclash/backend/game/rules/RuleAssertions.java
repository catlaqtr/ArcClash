package com.arcclash.backend.game.rules;

import org.assertj.core.api.ThrowableAssert.ThrowingCallable;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Assertion helper for typed game-rule violations. */
public final class RuleAssertions {

    private RuleAssertions() {
    }

    public static void assertViolation(ThrowingCallable call, RuleViolation expected) {
        assertThatThrownBy(call).isInstanceOfSatisfying(GameRuleException.class,
                exception -> {
                    assertThat(exception.violation()).isEqualTo(expected);
                    assertThat(exception.getMessage()).isEqualTo(expected.message());
                });
    }
}
