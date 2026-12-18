package com.arcclash.backend.arena;

/** The phases of a Draft Arena run (E9). */
public enum ArenaStatus {
    CHARACTER_DRAFT, MAGIC_DRAFT, ENCOUNTERS, COMPLETE, ABANDONED;

    public boolean isFinished() {
        return this == COMPLETE || this == ABANDONED;
    }

    public boolean isDrafting() {
        return this == CHARACTER_DRAFT || this == MAGIC_DRAFT;
    }
}
