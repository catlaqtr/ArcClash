package com.arcclash.backend.game.magic;

import com.arcclash.backend.game.rules.GameRuleException;
import com.arcclash.backend.game.rules.RuleViolation;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * A player's two selected magic cards for one set. Each may be committed once per set; a duel
 * accepts at most one committed magic per player (LOCKED).
 */
public class MagicHand {
    public static final int HAND_SIZE = 2;

    /** Rebuilds a set's hand from the persisted selection and the magic already used this set. */
    public static MagicHand restore(List<MagicCardDefinition> selected, Collection<String> usedMagicIds) {
        MagicHand hand = new MagicHand();
        selected.forEach(hand::addMagic);
        for (String used : usedMagicIds) {
            hand.playMagic(used);
        }
        return hand;
    }

    private final List<MagicCardDefinition> magicCards = new ArrayList<>();
    private final List<String> playedMagicIds = new ArrayList<>();

    public void addMagic(MagicCardDefinition magic) {
        if (magic == null) {
            throw new IllegalArgumentException("magic card is required");
        }
        for (MagicCardDefinition existing : magicCards) {
            if (existing.getId().equals(magic.getId())) {
                throw new IllegalArgumentException("magic card is already in the hand");
            }
        }
        if (magicCards.size() == HAND_SIZE) {
            throw new IllegalStateException("hand already has " + HAND_SIZE + " magic cards");
        }
        magicCards.add(magic);
    }

    public List<MagicCardDefinition> getMagicCards() {
        return List.copyOf(magicCards);
    }

    public boolean isComplete() {
        return magicCards.size() == HAND_SIZE;
    }

    /** Marks a selected, unused magic card as consumed for the rest of the set. */
    public void playMagic(String magicId) {
        getAvailableMagic(magicId);
        playedMagicIds.add(magicId);
    }

    public List<String> getPlayedMagicIds() {
        return List.copyOf(playedMagicIds);
    }

    /** Returns the selected magic card if it has not been used this set. */
    public MagicCardDefinition getAvailableMagic(String magicId) {
        if (!isComplete()) {
            throw new IllegalStateException("magic selection is not complete");
        }
        if (playedMagicIds.contains(magicId)) {
            throw new GameRuleException(RuleViolation.MAGIC_ALREADY_USED);
        }
        for (MagicCardDefinition magic : magicCards) {
            if (magic.getId().equals(magicId)) {
                return magic;
            }
        }
        throw new GameRuleException(RuleViolation.MAGIC_NOT_SELECTED);
    }
}
