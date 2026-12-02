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
     * Whether this effect counts as harmful to its target (decision D6). Judged by the effect's kind
     * and sign alone, never by its situational outcome, so eligibility for protection is predictable:
     * <ul>
     *     <li>stat and direct Duel Power changes: harmful when negative;</li>
     *     <li>stat swaps (one atomic transformation), forced and random stance changes, and
     *         counter-bonus cancellation: always harmful, even when they happen to help;</li>
     *     <li>protection: never harmful.</li>
     * </ul>
     * A harmful effect is eligible for negation only when its source is controlled by the target's
     * opponent.
     */
    boolean isHarmful();
}
