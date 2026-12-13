package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.v3.model.SourceDefinition;

import java.util.Objects;

/** The CPU's secret commitment: its set and the public event of the duel. */
public record CpuDuelView(PublicKnowledge knowledge, CpuSetState state, SourceDefinition event) {
    public CpuDuelView {
        Objects.requireNonNull(knowledge, "knowledge");
        Objects.requireNonNull(state, "state");
        Objects.requireNonNull(event, "event");
    }
}
