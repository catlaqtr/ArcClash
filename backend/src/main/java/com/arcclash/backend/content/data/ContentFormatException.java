package com.arcclash.backend.content.data;

/**
 * A content document that cannot be read: malformed JSON, an unknown or forbidden field or kind, a
 * wrong type, or a value the model refuses. The path names the place in the document, for example
 * {@code $.characters[3].ability.clauses[0].effects[1].amount}. Content is authored by the
 * developers, so this is a build-time and start-up failure, never a player-reachable error.
 */
public class ContentFormatException extends RuntimeException {

    private final String path;

    public ContentFormatException(String path, String message) {
        super(path + ": " + message);
        this.path = path;
    }

    public ContentFormatException(String path, String message, Throwable cause) {
        super(path + ": " + message, cause);
        this.path = path;
    }

    public String path() {
        return path;
    }
}
