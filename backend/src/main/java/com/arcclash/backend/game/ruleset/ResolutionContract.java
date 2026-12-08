package com.arcclash.backend.game.ruleset;

/**
 * The resolution contract a ruleset's duels are resolved under (ADR-0007). A ruleset declares it;
 * a match never chooses one, so stored duels are never reinterpreted under another contract.
 */
public enum ResolutionContract {

    /**
     * Timing contract v2 (design section 5.5): the {@code DuelEngine} with its effect types. Every
     * {@link Ruleset} (prototype-1, prototype-2) resolves under v2, byte for byte as captured in the
     * golden files.
     */
    V2,

    /**
     * Resolution contract v3 (expansion specification section 7): the {@code game.v3} engine for
     * content-as-data rulesets. No playable ruleset uses it until expansion content is approved.
     */
    V3
}
