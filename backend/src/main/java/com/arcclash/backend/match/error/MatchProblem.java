package com.arcclash.backend.match.error;

/**
 * Typed, client-safe application problems. Titles and details are fixed texts that never contain
 * hidden game state, tokens or internals; the web layer maps each to an HTTP status and an
 * RFC 9457 problem type {@code urn:arcclash:problem:<code>}.
 */
public enum MatchProblem {
    MATCH_NOT_FOUND("match-not-found", "Match not found",
            "The match does not exist or you are not one of its participants."),
    PARTICIPANT_TOKEN_REQUIRED("participant-token-required", "Participant token required",
            "Send your participant token in the header 'Authorization: Bearer <token>'."),
    PARTICIPANT_TOKEN_MALFORMED("participant-token-malformed", "Malformed participant token",
            "The Authorization header must be 'Bearer ' followed by the participant token issued at match creation."),
    UNSUPPORTED_MATCH_MODE("unsupported-match-mode", "Unsupported match mode",
            "This match mode is not offered by this server."),
    LEGACY_MATCH("legacy-match", "Legacy match",
            "This match was created by an earlier version and cannot be resumed."),
    MATCH_FINISHED("match-finished", "Match finished", "The match has already finished."),
    WRONG_PHASE("wrong-phase", "Wrong phase", "The match is not waiting for this action."),
    STALE_POSITION("stale-position", "Stale position",
            "This action is not for the current pick or duel. Reload the match and try again."),
    ALREADY_SUBMITTED("already-submitted", "Already submitted",
            "A different choice was already made for this position."),
    IDEMPOTENCY_KEY_MALFORMED("idempotency-key-malformed", "Malformed idempotency key",
            "The Idempotency-Key header must be 32 to 128 characters from A-Z, a-z, 0-9, '-' and '_'."),
    IDEMPOTENCY_KEY_REUSED("idempotency-key-reused", "Idempotency key reused",
            "This idempotency key was already used for a different request."),
    CREATION_REPLAY_EXPIRED("creation-replay-expired", "Creation can no longer be replayed",
            "This match was already created and its token can no longer be re-issued. Create a new match."),
    DEVELOPMENT_CONTENT_UNAVAILABLE("development-content-unavailable", "Development content unavailable",
            "Development content is not enabled on this server, or the requested pack does not exist."),
    CUSTOM_DECK_UNSUPPORTED("custom-deck-unsupported", "Custom deck unsupported",
            "Custom decks can be used only with a development pack in this version. No match was created."),
    CPU_OPTIONS_UNSUPPORTED("cpu-options-unsupported", "CPU options unsupported",
            "CPU options can be chosen only with a development pack that has CPU decks. No match was created."),
    CPU_OPTION_UNKNOWN("cpu-option-unknown", "Unknown CPU option",
            "The difficulty, personality or CPU deck is not offered by this server. No match was created."),
    ARENA_RUN_NOT_FOUND("arena-run-not-found", "Arena run not found",
            "The Draft Arena run does not exist or this token does not belong to it."),
    ARENA_UNSUPPORTED("arena-unsupported", "Draft Arena unsupported",
            "The Draft Arena needs a development pack with CPU decks. No run was created."),
    ARENA_FINISHED("arena-finished", "Arena run finished",
            "This Draft Arena run has already ended. Start a new run."),
    ARENA_CARD_NOT_OFFERED("card-not-offered", "Card not offered",
            "That card is not one of the three cards offered for this pick. Nothing was changed."),
    ENCOUNTER_IN_PROGRESS("encounter-in-progress", "Encounter in progress",
            "This encounter is already open and its key has been used. Continue it in the browser that opened it."),
    ARENA_ABANDON_UNCONFIRMED("abandon-unconfirmed", "Abandonment not confirmed",
            "Confirm the abandonment by sending confirm: true. Nothing was changed."),
    CONCURRENT_UPDATE("concurrent-update", "Concurrent update",
            "The match was changed by another request at the same time. Reload the match and try again.");

    private final String code;
    private final String title;
    private final String detail;

    MatchProblem(String code, String title, String detail) {
        this.code = code;
        this.title = title;
        this.detail = detail;
    }

    public String code() {
        return code;
    }

    public String title() {
        return title;
    }

    public String detail() {
        return detail;
    }
}
