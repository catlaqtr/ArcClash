package com.arcclash.backend.game.ruleset;

import com.arcclash.backend.game.deck.Deck;

import java.util.Objects;

/**
 * The content a new match pins at creation: its ruleset and the starter deck both players use
 * (until saved decks exist). A match keeps this content for its whole life, so changing
 * {@link #FOR_NEW_MATCHES} affects only matches created afterwards.
 */
public record StarterContent(Ruleset ruleset, Deck deck) {

    /** Phase 2 content: four events, no synergies, the original starter deck. */
    public static final StarterContent PROTOTYPE_1 = new StarterContent(Ruleset.PROTOTYPE_1, Deck.starter());

    /** Phase 3 content: synergies, Chaotic Battlefield, Mirror Curse and Spell Shield. */
    public static final StarterContent PROTOTYPE_2 = new StarterContent(Ruleset.PROTOTYPE_2, Deck.revisedStarter());

    /** What newly created matches pin (owner decision D11, 2026-12-02). The only switch; no runtime flag. */
    public static final StarterContent FOR_NEW_MATCHES = PROTOTYPE_2;

    public StarterContent {
        Objects.requireNonNull(ruleset, "ruleset");
        Objects.requireNonNull(deck, "deck");
    }
}
