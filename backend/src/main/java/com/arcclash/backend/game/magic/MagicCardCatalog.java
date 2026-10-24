
package com.arcclash.backend.game.magic;

import java.util.List;

public final class MagicCardCatalog {

    private MagicCardCatalog() {
    }

    public static List<MagicCardDefinition> createDeck() {
        return List.of(
                new MagicCardDefinition("flame-blade", "Flame Blade"),
                new MagicCardDefinition("iron-fortress", "Iron Fortress"),
                new MagicCardDefinition("lightning-dash", "Lightning Dash"),
                new MagicCardDefinition("spirit-burst", "Spirit Burst"),
                new MagicCardDefinition("weakening-curse", "Weakening Curse"),
                new MagicCardDefinition("armor-shatter", "Armor Shatter"),
                new MagicCardDefinition("time-snare", "Time Snare"),
                new MagicCardDefinition("dual-momentum", "Dual Momentum"),
                new MagicCardDefinition("winters-grasp", "Winter's Grasp")
        );
    }
}
