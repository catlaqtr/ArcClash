package com.arcclash.backend.game.effect;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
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

    /** Swaps two current stats of the targeted fighter (a transformation, decision D8). */
    record Swap(EffectTarget target, Stat first, Stat second) implements PrintedEffect {
        public Swap {
            Objects.requireNonNull(target, "target");
            Objects.requireNonNull(first, "first");
            Objects.requireNonNull(second, "second");
            if (first == second) {
                throw new IllegalArgumentException("a swap needs two different stats");
            }
        }

        @Override
        public DuelEffect toDuelEffect(EffectSource source, PlayerSide owner) {
            return new StatSwap(source, target.resolve(owner), first, second);
        }
    }

    /** Protects the owner's fighter from the first eligible harmful opposing source (decision D6). */
    record Shield() implements PrintedEffect {
        @Override
        public DuelEffect toDuelEffect(EffectSource source, PlayerSide owner) {
            return new Protection(source, owner);
        }
    }

    /** Sets the targeted fighter's stance. */
    record ForceStance(EffectTarget target, Stance stance) implements PrintedEffect {
        public ForceStance {
            Objects.requireNonNull(target, "target");
            Objects.requireNonNull(stance, "stance");
        }

        @Override
        public DuelEffect toDuelEffect(EffectSource source, PlayerSide owner) {
            return new ForcedStance(source, target.resolve(owner), stance);
        }
    }

    /** Changes the targeted fighter's stance to one of the two others, at random (decision D7). */
    record RandomizeStance(EffectTarget target) implements PrintedEffect {
        public RandomizeStance {
            Objects.requireNonNull(target, "target");
        }

        @Override
        public DuelEffect toDuelEffect(EffectSource source, PlayerSide owner) {
            return new RandomStanceChange(source, target.resolve(owner));
        }
    }

    /** The targeted fighter receives no stance-counter bonus. */
    record CancelCounterBonus(EffectTarget target) implements PrintedEffect {
        public CancelCounterBonus {
            Objects.requireNonNull(target, "target");
        }

        @Override
        public DuelEffect toDuelEffect(EffectSource source, PlayerSide owner) {
            return new CounterBonusCancel(source, target.resolve(owner));
        }
    }
}
