package com.arcclash.backend.game.effect;

import com.arcclash.backend.game.duel.PlayerSide;

/**
 * A single effect applied to one fighter during one duel. Effects never modify catalog card
 * definitions; they only change the temporary duel state.
 *
 * <p>The vocabulary is intentionally small and grows with the design (stat swaps, stance
 * changes, counter cancellation and protection are planned in later milestones).
 */
public sealed interface DuelEffect permits StatModifier, DirectPowerModifier {

    EffectSource source();

    /** The side whose fighter the effect applies to. */
    PlayerSide target();
}
