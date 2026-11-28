package com.arcclash.backend.game.rules;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;

class RuleViolationTest {

    @Test
    void codesAreUniqueKebabCaseAndMessagesAreSet() {
        assertThat(Arrays.stream(RuleViolation.values()).map(RuleViolation::code))
                .doesNotHaveDuplicates()
                .allMatch(code -> code.matches("[a-z]+(-[a-z]+)*"));
        assertThat(RuleViolation.values()).allSatisfy(violation -> assertThat(violation.message()).isNotBlank());
    }

    @Test
    void exceptionCarriesItsViolation() {
        GameRuleException exception = new GameRuleException(RuleViolation.MAGIC_ALREADY_USED);

        assertThat(exception.violation()).isEqualTo(RuleViolation.MAGIC_ALREADY_USED);
        assertThat(exception).hasMessage(RuleViolation.MAGIC_ALREADY_USED.message());
    }
}
