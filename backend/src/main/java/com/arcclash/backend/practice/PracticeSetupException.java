package com.arcclash.backend.practice;

/**
 * A Duel Lab configuration that cannot describe a duel of real play (unknown ids, a fighter outside
 * its roster, an impossible history). Its message is a fixed client-safe text: every input came from
 * the caller, and it never contains server internals. Answered as {@code 422 invalid-practice-setup}.
 */
public class PracticeSetupException extends RuntimeException {
    public PracticeSetupException(String message) {
        super(message);
    }
}
