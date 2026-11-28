package com.arcclash.backend.game.magic;

import com.arcclash.backend.game.duel.PlayerSide;

/** Whose fighter a magic effect applies to, relative to the caster. */
public enum MagicTarget {
    SELF,
    OPPONENT;

    public PlayerSide resolve(PlayerSide caster) {
        return this == SELF ? caster : caster.opponent();
    }
}
