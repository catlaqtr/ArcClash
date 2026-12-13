package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.v3.model.SourceDefinition;

import java.util.List;
import java.util.Objects;

/** The CPU's choice of the next event after it lost a duel: its set and the two public options. */
public record CpuEventView(PublicKnowledge knowledge, CpuSetState state, List<SourceDefinition> offered) {
    public CpuEventView {
        Objects.requireNonNull(knowledge, "knowledge");
        Objects.requireNonNull(state, "state");
        offered = List.copyOf(offered);
        if (offered.isEmpty()) {
            throw new IllegalArgumentException("at least one event must be offered");
        }
    }
}
