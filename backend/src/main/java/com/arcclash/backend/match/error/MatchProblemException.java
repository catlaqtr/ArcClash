package com.arcclash.backend.match.error;

import java.util.Objects;

/** Signals a typed {@link MatchProblem}; the message is the problem's fixed, client-safe detail. */
public class MatchProblemException extends RuntimeException {

    private final MatchProblem problem;

    public MatchProblemException(MatchProblem problem) {
        super(Objects.requireNonNull(problem, "problem").detail());
        this.problem = problem;
    }

    public MatchProblem problem() {
        return problem;
    }
}
