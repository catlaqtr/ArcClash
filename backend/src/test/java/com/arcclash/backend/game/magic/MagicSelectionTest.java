package com.arcclash.backend.game.magic;

import com.arcclash.backend.game.rules.RuleViolation;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static com.arcclash.backend.game.rules.RuleAssertions.assertViolation;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MagicSelectionTest {

    private final List<MagicCardDefinition> deck = new MagicCardCatalog().getStarterDeck();
    private final MagicSelection selection = new MagicSelection(deck);

    /** LOCKED: any 2 of the 8 can be chosen; a free choice, not a random offer. */
    @Test
    void everyPairOfTheEightCardsCanBeSelected() {
        int pairs = 0;
        for (int i = 0; i < deck.size(); i++) {
            for (int j = i + 1; j < deck.size(); j++) {
                MagicHand hand = selection.select(List.of(deck.get(i).getId(), deck.get(j).getId()));
                assertThat(hand.getMagicCards()).containsExactly(deck.get(i), deck.get(j));
                assertThat(hand.isComplete()).isTrue();
                pairs++;
            }
        }
        assertThat(pairs).isEqualTo(28);
    }

    @Test
    void mustSelectExactlyTwoDistinctCardsFromTheDeck() {
        assertViolation(() -> selection.select(List.of("flame-blade")), RuleViolation.INVALID_MAGIC_SELECTION);
        assertViolation(() -> selection.select(List.of("flame-blade", "iron-fortress", "time-snare")), RuleViolation.INVALID_MAGIC_SELECTION);
        assertViolation(() -> selection.select(List.of("flame-blade", "flame-blade")), RuleViolation.INVALID_MAGIC_SELECTION);
        assertViolation(() -> selection.select(List.of("flame-blade", "spirit-burst")), RuleViolation.INVALID_MAGIC_SELECTION);
    }

    /** LOCKED: selections and usage reset every set, so the same cards can be chosen again. */
    @Test
    void eachSetGetsAFreshHand() {
        MagicHand setOne = selection.select(List.of("flame-blade", "time-snare"));
        setOne.playMagic("flame-blade");

        MagicHand setTwo = selection.select(List.of("flame-blade", "time-snare"));

        assertThat(setTwo).isNotSameAs(setOne);
        assertThat(setTwo.getPlayedMagicIds()).isEmpty();
        assertThat(setTwo.getAvailableMagic("flame-blade").getId()).isEqualTo("flame-blade");
    }

    @Test
    void magicDeckMustHaveEightDistinctCards() {
        assertThatThrownBy(() -> new MagicSelection(deck.subList(0, 7))).isInstanceOf(IllegalArgumentException.class);
        List<MagicCardDefinition> nine = new ArrayList<>(deck);
        nine.add(deck.getFirst());
        assertThatThrownBy(() -> new MagicSelection(nine)).isInstanceOf(IllegalArgumentException.class);
        List<MagicCardDefinition> duplicate = new ArrayList<>(deck);
        duplicate.set(7, deck.getFirst());
        assertThatThrownBy(() -> new MagicSelection(duplicate)).isInstanceOf(IllegalArgumentException.class);
    }
}
