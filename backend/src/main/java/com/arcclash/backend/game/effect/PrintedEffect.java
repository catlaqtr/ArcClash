package com.arcclash.backend.game.effect;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stat;

import java.util.Objects;

/**
 * Typed, owner-relative effect data printed on a magic card, a character ability or a synergy
 * (design section 5.1: one effect vocabulary for every source). {@link EffectTarget#SELF} is the
 * owner's fighter and {@link EffectTarget#OPPONENT} the opposing fighter.
 */
public sealed interface PrintedEffect {

    /** Converts this printed effect into the duel effect it produces for {@code owner}. */
    DuelEffect toDuelEffect(EffectSource source, PlayerSide owner);

    /** Additive change to one stat of the targeted fighter. */
    record StatChange(EffectTarget target, Stat stat, int amount) implements PrintedEffect {
        public StatChange {
            Objects.requireNonNull(target, "target");
            Objects.requireNonNull(stat, "stat");
            if (amount == 0) {
                throw new IllegalArgumentException("a stat change must change the stat");
            }
        }

        @Override
        public DuelEffect toDuelEffect(EffectSource source, PlayerSide owner) {
            return new StatModifier(source, target.resolve(owner), stat, amount);
        }
    }

    /** Explicit change to the targeted fighter's final Duel Power. */
    record PowerChange(EffectTarget target, int amount) implements PrintedEffect {
        public PowerChange {
            Objects.requireNonNull(target, "target");
            if (amount == 0) {
                throw new IllegalArgumentException("a power change must change Duel Power");
            }
        }

        @Override
        public DuelEffect toDuelEffect(EffectSource source, PlayerSide owner) {
            return new DirectPowerModifier(source, target.resolve(owner), amount);
        }
    }
}
