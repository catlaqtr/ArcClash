package com.arcclash.backend.game.effect;

/**
 * Where an effect comes from. Declaration order is the deterministic application order
 * within a resolution phase (candidate v1 timing contract, design section 5.5, PROVISIONAL):
 * roster passives, battle-order passives, the public battlefield event, then character
 * abilities and committed magic.
 */
public enum SourceType {
    ROSTER_SYNERGY,
    BATTLE_ORDER_SYNERGY,
    BATTLEFIELD_EVENT,
    CHARACTER_ABILITY,
    MAGIC
}
