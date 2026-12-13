package com.arcclash.backend.game.v3.cpu.ladder;

/**
 * Fixed computational budgets (expansion specification 12.4): counts, never wall-clock time, so a
 * seed reproduces every decision on any machine. When a budget is reached the remaining candidates
 * keep their heuristic order (the deterministic fallback).
 *
 * @param representatives  Normal: the most plausible opponent fighters it scores against
 * @param modelled         Hard: the most plausible opponent fighters, each in every stance
 * @param expertModelled   Expert: the same, deeper (more plausible fighters scored)
 * @param eventSamples     Hard and Expert: twice the modelled opponent fighters per offered event
 * @param shortlist        Expert: fighter-and-magic candidates taken into the lookahead
 * @param worlds           Expert: sampled hidden opponent states, each played to the end of the set
 * @param equilibriumSteps Expert: fictitious-play steps for the mixed stance
 */
record Budget(int representatives, int modelled, int expertModelled, int eventSamples, int shortlist, int worlds, int equilibriumSteps) {

    static final Budget STANDARD = new Budget(6, 10, 20, 12, 5, 16, 64);

    static double temperature(CpuDifficulty difficulty) {
        return switch (difficulty) {
            case BEGINNER -> 0.0;
            case EASY -> 0.002;
            case NORMAL -> 0.03;
            case HARD -> 0.02;
            case EXPERT -> 0.012;
        };
    }
}
