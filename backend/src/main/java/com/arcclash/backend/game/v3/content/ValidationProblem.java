package com.arcclash.backend.game.v3.content;

import java.util.Objects;

/**
 * One finding of the {@link ContentValidator}: a stable code, where it is (a path such as
 * {@code characters[3].ability.clauses[0].effects[1]}) and a message for the author.
 *
 * @param severity errors make content unusable; warnings never block (specification 4.2, 5.2)
 */
public record ValidationProblem(Severity severity, String code, String path, String message) {

    public enum Severity {
        ERROR, WARNING
    }

    public ValidationProblem {
        Objects.requireNonNull(severity, "severity");
        Objects.requireNonNull(code, "code");
        Objects.requireNonNull(path, "path");
        Objects.requireNonNull(message, "message");
    }

    public boolean isError() {
        return severity == Severity.ERROR;
    }

    @Override
    public String toString() {
        return severity + " " + code + " at " + path + ": " + message;
    }
}
