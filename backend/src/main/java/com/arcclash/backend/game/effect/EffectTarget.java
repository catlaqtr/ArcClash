package com.arcclash.backend.game.effect;

import com.arcclash.backend.game.duel.PlayerSide;

/** Whose fighter a printed effect applies to, relative to the effect's owner (caster or card holder). */
public enum EffectTarget {
    SELF,
    OPPONENT;

    public PlayerSide resolve(PlayerSide owner) {
        return this == SELF ? owner : owner.opponent();
    }
}
