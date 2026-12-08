package com.arcclash.backend.game.v3.model;

/**
 * The kind of an effect source. The declaration order is the source-type order of the resolution
 * (roster synergy, battle-order synergy, event, ability, magic), kept from contract v2.
 */
public enum SourceKind {
    ROSTER_SYNERGY,
    BATTLE_ORDER_SYNERGY,
    EVENT,
    CHARACTER_ABILITY,
    MAGIC
}
