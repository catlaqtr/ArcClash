package com.arcclash.backend.game.v3.engine;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.v3.model.SourceKind;

import java.util.Objects;

/**
 * Names one effect source of a duel in the log: id, display name, kind and controller
 * ({@code null} for the neutral event).
 */
public record SourceRef(String id, String name, SourceKind kind, PlayerSide controller) {
    public SourceRef {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(kind, "kind");
        if ((kind == SourceKind.EVENT) != (controller == null)) {
            throw new IllegalArgumentException("exactly the event is neutral");
        }
    }
}
