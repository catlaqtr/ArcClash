package com.arcclash.backend.game.magic;

import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.effect.PrintedEffect;
import com.arcclash.backend.game.effect.PrintedEffect.StatChange;

import java.util.List;

import static com.arcclash.backend.game.effect.EffectTarget.OPPONENT;
import static com.arcclash.backend.game.effect.EffectTarget.SELF;

/**
 * Every magic card definition (names and values PROVISIONAL; see docs/card-catalog.md). The
 * catalog may hold more than 8 cards: only a player's deck is limited to exactly 8 (LOCKED). Each
 * named starter deck lists its cards explicitly, so adding a card never changes an existing deck.
 */
public final class MagicCardCatalog {

    private static final List<MagicCardDefinition> ALL_CARDS = List.of(
            card("flame-blade", "Flame Blade", "Your fighter gains +3 ATK.",
                    new StatChange(SELF, Stat.ATTACK, 3)),
            card("iron-fortress", "Iron Fortress", "Your fighter gains +3 DEF.",
                    new StatChange(SELF, Stat.DEFENSE, 3)),
            card("lightning-dash", "Lightning Dash", "Your fighter gains +3 SPD.",
                    new StatChange(SELF, Stat.SPEED, 3)),
            card("dual-momentum", "Dual Momentum", "Your fighter gains +2 ATK and +2 SPD.",
                    new StatChange(SELF, Stat.ATTACK, 2), new StatChange(SELF, Stat.SPEED, 2)),
            card("weakening-curse", "Weakening Curse", "The opposing fighter loses 3 ATK.",
                    new StatChange(OPPONENT, Stat.ATTACK, -3)),
            card("armor-shatter", "Armor Shatter", "The opposing fighter loses 3 DEF.",
                    new StatChange(OPPONENT, Stat.DEFENSE, -3)),
            card("time-snare", "Time Snare", "The opposing fighter loses 3 SPD.",
                    new StatChange(OPPONENT, Stat.SPEED, -3)),
            card("winters-grasp", "Winter's Grasp", "The opposing fighter loses 2 DEF and 2 SPD.",
                    new StatChange(OPPONENT, Stat.DEFENSE, -2), new StatChange(OPPONENT, Stat.SPEED, -2)),
            // Approved provisionally 2026-12-02 (D1); in no deck used for play until the rollout decision (D11).
            card("mirror-curse", "Mirror Curse", "Swap the opposing fighter's current ATK and DEF.",
                    new PrintedEffect.Swap(OPPONENT, Stat.ATTACK, Stat.DEFENSE)),
            card("spell-shield", "Spell Shield",
                    "Negate the first harmful effect the opponent aims at your fighter this duel."
                            + " Battlefield events and your own effects cannot be negated.",
                    new PrintedEffect.Shield())
    );

    /** The starter deck of ruleset prototype-1, fixed forever. */
    private static final List<String> STARTER_DECK = List.of("flame-blade", "iron-fortress", "lightning-dash",
            "dual-momentum", "weakening-curse", "armor-shatter", "time-snare", "winters-grasp");

    /**
     * The revised starter deck approved provisionally on 2026-12-02 (D1): Mirror Curse and Spell
     * Shield replace Dual Momentum and Winter's Grasp. Not used for new matches until the rollout
     * decision (D11).
     */
    private static final List<String> REVISED_STARTER_DECK = List.of("flame-blade", "iron-fortress", "lightning-dash",
            "mirror-curse", "weakening-curse", "armor-shatter", "time-snare", "spell-shield");

    /** Every defined magic card, including ones in no deck yet. */
    public List<MagicCardDefinition> getAllCards() {
        return ALL_CARDS;
    }

    /** The 8-card starter deck both players use until saved decks exist (prototype-1 content). */
    public List<MagicCardDefinition> getStarterDeck() {
        return STARTER_DECK.stream().map(this::card).toList();
    }

    /** The approved revised starter deck (D1), not yet used for play. */
    public List<MagicCardDefinition> getRevisedStarterDeck() {
        return REVISED_STARTER_DECK.stream().map(this::card).toList();
    }

    public MagicCardDefinition card(String id) {
        return ALL_CARDS.stream().filter(c -> c.getId().equals(id)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("unknown magic card " + id));
    }

    private static MagicCardDefinition card(String id, String name, String description, PrintedEffect... effects) {
        return new MagicCardDefinition(id, name, description, List.of(effects));
    }
}
