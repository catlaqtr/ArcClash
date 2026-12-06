package com.arcclash.backend.game.v3.model;

import com.arcclash.backend.game.duel.Stance;

import java.util.Objects;

/**
 * One resolved duel of the current set from one side's point of view: everything in it was revealed
 * when that duel resolved. Battle-history conditions (momentum, victories, defeats, consecutive
 * attacks) read these entries; no effect persists between duels (owner, 2026-12-06).
 *
 * @param fighterFaction the faction of the side's fighter in that duel
 * @param finalStance    the side's final stance in that duel
 * @param result         whether the side won or lost it
 */
public record HistoryEntry(String fighterFaction, Stance finalStance, DuelResult result) {
    public HistoryEntry {
        if (fighterFaction == null || fighterFaction.isBlank()) {
            throw new IllegalArgumentException("fighter faction must not be blank");
        }
        Objects.requireNonNull(finalStance, "finalStance");
        Objects.requireNonNull(result, "result");
    }
}
