package com.arcclash.backend.match.error;

/**
 * Persisted match data violates a game invariant. This is a server fault, never a client error:
 * the detail is logged and the client receives a generic HTTP 500.
 */
public class MatchDataCorruptionException extends RuntimeException {

    public MatchDataCorruptionException(String message) {
        super(message);
    }

    public MatchDataCorruptionException(String message, Throwable cause) {
        super(message, cause);
    }
}
