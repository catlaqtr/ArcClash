package com.arcclash.backend.game.effect;

import com.arcclash.backend.game.duel.PlayerSide;

/**
 * A single effect applied to one fighter during one duel. Effects never modify catalog card
 * definitions; they only change the temporary duel state. The Duel Engine applies them in fixed
 * phases (see {@code DuelEngine}): protection, additive stat changes, stat floor, transformations,
 * stance changes, counter-rule changes, then direct Duel Power changes.
 */
public sealed interface DuelEffect permits StatModifier, DirectPowerModifier, StatSwap, ForcedStance,
        RandomStanceChange, CounterBonusCancel, Protection {

    EffectSource source();

    /** The side whose fighter the effect applies to. */
    PlayerSide target();

    /**
     * Whether this effect counts as harmful to its target, judged by its kind and sign alone, never
     * by its outcome: negative stat or Duel Power changes, stat swaps, stance changes and counter
     * cancellation are harmful; buffs and protection are not. A harmful effect whose source is
     * controlled by the target's opponent can be negated by protection (decision D6).
     */
    boolean isHarmful();
}
