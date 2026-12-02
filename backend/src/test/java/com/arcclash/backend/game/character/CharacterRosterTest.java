package com.arcclash.backend.game.character;

import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.rules.RuleViolation;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.arcclash.backend.game.rules.RuleAssertions.assertViolation;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CharacterRosterTest {

    private final List<CharacterDefinition> five = Deck.starter().characters().subList(0, 5);

    @Test
    void restoreRebuildsPlayedState() {
        CharacterRoster roster = CharacterRoster.restore(five, List.of(five.get(2).getId(), five.get(0).getId()));

        assertThat(roster.getCharacters()).isEqualTo(five);
        assertThat(roster.getPlayedCharacterIds()).containsExactly(five.get(2).getId(), five.get(0).getId());
        assertViolation(() -> roster.getAvailableCharacter(five.get(2).getId()), RuleViolation.CHARACTER_ALREADY_PLAYED);
        assertThat(roster.getAvailableCharacter(five.get(1).getId())).isEqualTo(five.get(1));
    }

    @Test
    void restoreRejectsInconsistentState() {
        assertThatThrownBy(() -> CharacterRoster.restore(five.subList(0, 4), List.of(five.getFirst().getId())))
                .as("cannot play from an incomplete roster").isInstanceOf(IllegalStateException.class);
        assertViolation(() -> CharacterRoster.restore(five, List.of("unknown")), RuleViolation.CHARACTER_NOT_IN_ROSTER);
    }
}
