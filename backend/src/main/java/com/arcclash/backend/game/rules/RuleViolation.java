package com.arcclash.backend.game.rules;

/**
 * Game-rule violations a player can cause with their own command. Each code has a fixed,
 * client-safe message that only refers to the acting player's own resources, so it can be shown
 * to that player without revealing anything hidden about the opponent.
 */
public enum RuleViolation {
    CHARACTER_NOT_OFFERED("character-not-offered", "The character is not in your current draft offer."),
    CHARACTER_NOT_IN_ROSTER("character-not-in-roster", "The character is not in your roster for this set."),
    CHARACTER_ALREADY_PLAYED("character-already-played", "The character has already fought in this set."),
    INVALID_MAGIC_SELECTION("invalid-magic-selection", "Select exactly 2 different magic cards from your magic deck."),
    MAGIC_NOT_SELECTED("magic-not-selected", "The magic card is not one of your selected magic cards for this set."),
    MAGIC_ALREADY_USED("magic-already-used", "The magic card has already been used in this set."),
    EVENT_NOT_OFFERED("event-not-offered", "The event is not one of the offered choices.");

    private final String code;
    private final String message;

    RuleViolation(String code, String message) {
        this.code = code;
        this.message = message;
    }

    /** Stable, kebab-case identifier for API clients. */
    public String code() {
        return code;
    }

    public String message() {
        return message;
    }
}
