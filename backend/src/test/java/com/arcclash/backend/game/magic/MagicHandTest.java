package com.arcclash.backend.game.magic;

import com.arcclash.backend.game.rules.RuleViolation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.arcclash.backend.game.rules.RuleAssertions.assertViolation;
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
        assertViolation(() -> hand.getAvailableMagic("flame-blade"), RuleViolation.MAGIC_ALREADY_USED);
        assertViolation(() -> hand.playMagic("flame-blade"), RuleViolation.MAGIC_ALREADY_USED);
        assertThat(hand.getAvailableMagic("time-snare").getId()).isEqualTo("time-snare");
    }

    @Test
    void unselectedCardCannotBeUsed() {
        assertViolation(() -> hand.playMagic("iron-fortress"), RuleViolation.MAGIC_NOT_SELECTED);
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

    @Test
    void restoreRebuildsUsage() {
        MagicHand restored = MagicHand.restore(hand.getMagicCards(), List.of("time-snare"));

        assertThat(restored.getPlayedMagicIds()).containsExactly("time-snare");
        assertViolation(() -> restored.getAvailableMagic("time-snare"), RuleViolation.MAGIC_ALREADY_USED);
        assertThat(restored.getAvailableMagic("flame-blade").getId()).isEqualTo("flame-blade");
        assertViolation(() -> MagicHand.restore(hand.getMagicCards(), List.of("iron-fortress")), RuleViolation.MAGIC_NOT_SELECTED);
    }
}
