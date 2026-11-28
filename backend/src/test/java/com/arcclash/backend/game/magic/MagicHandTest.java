package com.arcclash.backend.game.magic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MagicHandTest {

    private final List<MagicCardDefinition> deck = new MagicCardCatalog().getStarterDeck();
    private MagicHand hand;

    @BeforeEach
    void setUp() {
        hand = new MagicSelection(deck).select(List.of("flame-blade", "time-snare"));
    }

    @Test
    void eachSelectedCardCanBeUsedOncePerSet() {
        hand.playMagic("flame-blade");

        assertThat(hand.getPlayedMagicIds()).containsExactly("flame-blade");
        assertThatThrownBy(() -> hand.getAvailableMagic("flame-blade")).isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(() -> hand.playMagic("flame-blade")).isInstanceOf(IllegalStateException.class);
        assertThat(hand.getAvailableMagic("time-snare").getId()).isEqualTo("time-snare");
    }

    @Test
    void unselectedCardCannotBeUsed() {
        assertThatThrownBy(() -> hand.playMagic("iron-fortress")).isInstanceOf(IllegalArgumentException.class);
        assertThat(hand.getPlayedMagicIds()).isEmpty();
    }

    @Test
    void incompleteHandCannotBeUsed() {
        MagicHand partial = new MagicHand();
        partial.addMagic(deck.getFirst());

        assertThatThrownBy(() -> partial.getAvailableMagic("flame-blade")).isInstanceOf(IllegalStateException.class);
    }

    @Test
    void handHoldsAtMostTwoDistinctCards() {
        assertThatThrownBy(() -> hand.addMagic(deck.get(2))).isInstanceOf(IllegalStateException.class);

        MagicHand fresh = new MagicHand();
        fresh.addMagic(deck.getFirst());
        assertThatThrownBy(() -> fresh.addMagic(deck.getFirst())).isInstanceOf(IllegalArgumentException.class);
    }
}
