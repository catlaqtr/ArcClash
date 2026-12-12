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
    EVENT_NOT_OFFERED("event-not-offered", "The event is not one of the offered choices."),
    /** Expansion specification 8.2: faction magic only with a committed fighter of its faction. */
    MAGIC_FACTION_MISMATCH("magic-faction-mismatch",
            "This magic card can only be used by a fighter of its faction. Nothing was used."),
    /** Expansion specification 7.4 (Q-25): the public event and your own choice guarantee full suppression. */
    MAGIC_SUPPRESSED_BY_EVENT("magic-suppressed-by-event",
            "The active battlefield event would suppress this magic card with your chosen fighter and stance. Nothing was used."),
    /** Expansion specification 4.1 and 4.2: a deck has exactly 21 characters and 8 magic cards. */
    DECK_SIZE("deck-size", "A deck needs exactly 21 characters and 8 magic cards. No match was created."),
    /** Expansion specification 4.1 and 4.2: no card twice in one deck. */
    DUPLICATE_CARD("duplicate-card", "A deck may hold each card only once. No match was created."),
    /** Expansion specification 4.2: every id must exist in the ruleset the match pins. */
    UNKNOWN_CARD("unknown-card", "The deck lists a card that this ruleset does not have. No match was created.");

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
