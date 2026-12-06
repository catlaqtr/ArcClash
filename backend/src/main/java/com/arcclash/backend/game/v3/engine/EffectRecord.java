package com.arcclash.backend.game.v3.engine;

import com.arcclash.backend.game.duel.PlayerSide;

import java.util.Objects;

/**
 * The ledger entry of one triggered effect: provenance and final outcome. The ledger proves that
 * every collected effect is accounted for; a redirected effect keeps its original source and points
 * to the record of the effect it became.
 *
 * @param target        the fighter the effect was aimed at ({@code null} for a duel-wide rule)
 * @param controller    who controlled it when it was created ({@code null}: the event)
 * @param redirectedTo  the id of the redirected effect, or {@code null}
 * @param redirectedFrom the id of the original effect if this one is a redirection, or {@code null}
 */
public record EffectRecord(int effectId, SourceRef source, int clauseIndex, int printedIndex, String kind,
                           PlayerSide controller, PlayerSide target, EffectOutcome outcome, Integer redirectedTo,
                           Integer redirectedFrom) {
    public EffectRecord {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(kind, "kind");
        Objects.requireNonNull(outcome, "outcome");
    }
}
