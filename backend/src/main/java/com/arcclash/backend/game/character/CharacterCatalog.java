package com.arcclash.backend.game.character;

import com.arcclash.backend.game.duel.CharacterStats;

import java.util.List;
import java.util.Set;

/**
 * Fixed starter deck used by both players until saved decks exist (design section 6.1 allows a
 * fixed sample deck). Card names and stats are PROVISIONAL content; see docs/card-catalog.md.
 */
public class CharacterCatalog {

    private static final List<CharacterDefinition> STARTER_DECK = List.of(
            character("ninja_shadow_blade", "Shadow Blade", 8, 4, 9, "Ninja"),
            character("ninja_mist_runner", "Mist Runner", 6, 5, 10, "Ninja"),
            character("ninja_silent_fang", "Silent Fang", 9, 3, 8, "Ninja"),
            character("ninja_ember_step", "Ember Step", 7, 5, 8, "Ninja"),
            character("ninja_moon_veil", "Moon Veil", 5, 7, 9, "Ninja"),
            character("ninja_steel_leaf", "Steel Leaf", 7, 7, 7, "Ninja"),

            character("pirate_storm_captain", "Storm Captain", 8, 6, 6, "Pirate"),
            character("pirate_reef_warden", "Reef Warden", 5, 9, 5, "Pirate"),
            character("pirate_tide_raider", "Tide Raider", 8, 5, 8, "Pirate"),
            character("pirate_blackwake", "Blackwake", 9, 5, 5, "Pirate"),
            character("pirate_salt_scout", "Salt Scout", 6, 5, 9, "Pirate"),

            character("mage_flame_weaver", "Flame Weaver", 9, 3, 6, "Mage"),
            character("mage_frost_seer", "Frost Seer", 6, 7, 6, "Mage"),
            character("mage_rune_keeper", "Rune Keeper", 7, 8, 4, "Mage"),
            character("mage_star_sage", "Star Sage", 8, 5, 6, "Mage"),
            character("mage_storm_caller", "Storm Caller", 9, 4, 7, "Mage"),

            character("knight_iron_guard", "Iron Guard", 5, 10, 3, "Knight"),
            character("knight_sun_lancer", "Sun Lancer", 8, 7, 5, "Knight"),
            character("knight_stone_wall", "Stone Wall", 4, 10, 4, "Knight"),
            character("knight_dawn_sentinel", "Dawn Sentinel", 7, 8, 5, "Knight"),
            character("knight_ash_paladin", "Ash Paladin", 7, 9, 4, "Knight")
    );

    public List<CharacterDefinition> getStarterDeck() {
        return STARTER_DECK;
    }

    private static CharacterDefinition character(
            String id, String name, int attack, int defense, int speed, String faction) {
        return new CharacterDefinition(
                id,
                name,
                new CharacterStats(attack, defense, speed),
                Set.of(faction)
        );
    }
}
