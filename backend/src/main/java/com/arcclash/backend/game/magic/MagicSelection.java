package com.arcclash.backend.game.magic;

import com.arcclash.backend.game.rules.GameRuleException;
import com.arcclash.backend.game.rules.RuleViolation;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Per-set magic selection (LOCKED, design section 3.4): after drafting, a player freely chooses
 * exactly {@value #CARDS_PER_SET} of the {@value #MAGIC_DECK_SIZE} magic cards in their deck.
 * Every set starts a new selection, so the same cards may be chosen again.
 */
public final class MagicSelection {
    public static final int MAGIC_DECK_SIZE = 8;
    public static final int CARDS_PER_SET = MagicHand.HAND_SIZE;

    private final List<MagicCardDefinition> magicDeck;

    public MagicSelection(List<MagicCardDefinition> magicDeck) {
        if (magicDeck == null || magicDeck.size() != MAGIC_DECK_SIZE) {
            throw new IllegalArgumentException("a magic deck must contain exactly " + MAGIC_DECK_SIZE + " cards");
        }
        Set<String> ids = new HashSet<>();
        for (MagicCardDefinition card : magicDeck) {
            if (card == null || !ids.add(card.getId())) {
                throw new IllegalArgumentException("magic deck contains a missing or duplicate card");
            }
        }
        this.magicDeck = List.copyOf(magicDeck);
    }

    public List<MagicCardDefinition> getMagicDeck() {
        return magicDeck;
    }

    /** Creates this set's hand from exactly two distinct cards of the magic deck. */
    public MagicHand select(List<String> magicIds) {
        Objects.requireNonNull(magicIds, "magicIds");
        if (magicIds.size() != CARDS_PER_SET || new HashSet<>(magicIds).size() != CARDS_PER_SET) {
            throw new GameRuleException(RuleViolation.INVALID_MAGIC_SELECTION);
        }
        MagicHand hand = new MagicHand();
        for (String id : magicIds) {
            hand.addMagic(magicDeck.stream()
                    .filter(card -> card.getId().equals(id))
                    .findFirst()
                    .orElseThrow(() -> new GameRuleException(RuleViolation.INVALID_MAGIC_SELECTION)));
        }
        return hand;
    }
}
