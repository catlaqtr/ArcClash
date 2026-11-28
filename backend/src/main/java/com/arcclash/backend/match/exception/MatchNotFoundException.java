package com.arcclash.backend.match.exception;

/** The requested match does not exist (HTTP 404). */
public class MatchNotFoundException extends RuntimeException {

    public MatchNotFoundException() {
        super("match not found");
    }
}
