package com.arcclash.backend.game.v3.synergy;

import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SynergyShape;

import java.util.Objects;

/**
 * A synergy source with its place in the synergy structure.
 *
 * @param source what the synergy does, resolved by the v3 engine
 * @param shape  when the synergy rules select it
 */
public record ShapedSynergy(SourceDefinition source, SynergyShape shape) {
    public ShapedSynergy {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(shape, "shape");
        if (source.kind() != shape.sourceKind()) {
            throw new IllegalArgumentException("a " + shape.type() + " synergy is a " + shape.sourceKind()
                    + " source, not " + source.kind() + ": " + source.id());
        }
    }

    public String id() {
        return source.id();
    }
}
