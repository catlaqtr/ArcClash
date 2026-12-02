package com.arcclash.backend.game.magic;

import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.effect.PrintedEffect;
import com.arcclash.backend.game.effect.PrintedEffect.StatChange;

import java.util.List;

import static com.arcclash.backend.game.effect.EffectTarget.OPPONENT;
import static com.arcclash.backend.game.effect.EffectTarget.SELF;

/**
 * Fixed 8-card starter magic deck used until saved decks exist. Names and values are
 * PROVISIONAL content; see docs/card-catalog.md.
 */
public final class MagicCardCatalog {

    private static final List<MagicCardDefinition> STARTER_DECK = List.of(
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
                    new StatChange(OPPONENT, Stat.DEFENSE, -2), new StatChange(OPPONENT, Stat.SPEED, -2))
    );

    public List<MagicCardDefinition> getStarterDeck() {
        return STARTER_DECK;
    }

    private static MagicCardDefinition card(String id, String name, String description, PrintedEffect... effects) {
        return new MagicCardDefinition(id, name, description, List.of(effects));
    }
}
