package com.arcclash.backend.game.v3.content;

import java.util.List;

/**
 * The result of validating a ruleset or a deck: every problem found, in document order, and the ids
 * of the sources declared unsuppressible (counted and listed in every wave report, specification
 * 7.4).
 */
public record ValidationReport(List<ValidationProblem> problems, List<String> unsuppressible) {

    public ValidationReport {
        problems = List.copyOf(problems);
        unsuppressible = List.copyOf(unsuppressible);
    }

    public List<ValidationProblem> errors() {
        return problems.stream().filter(ValidationProblem::isError).toList();
    }

    public List<ValidationProblem> warnings() {
        return problems.stream().filter(problem -> !problem.isError()).toList();
    }

    /** Whether the content can be used: no errors (warnings never block). */
    public boolean isValid() {
        return problems.stream().noneMatch(ValidationProblem::isError);
    }
}
