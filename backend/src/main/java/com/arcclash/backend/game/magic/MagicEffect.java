package com.arcclash.backend.game.magic;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.effect.DirectPowerModifier;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.EffectSource;
import com.arcclash.backend.game.effect.StatModifier;

import java.util.Objects;

/** Typed effect data printed on a magic card. */
public sealed interface MagicEffect {

    /** Converts this card effect into the duel effect it produces when cast by {@code caster}. */
    DuelEffect toDuelEffect(EffectSource source, PlayerSide caster);

    /** Additive change to one stat of the targeted fighter. */
    record StatChange(MagicTarget target, Stat stat, int amount) implements MagicEffect {
        public StatChange {
            Objects.requireNonNull(target, "target");
            Objects.requireNonNull(stat, "stat");
            if (amount == 0) {
                throw new IllegalArgumentException("a stat change must change the stat");
            }
        }

        @Override
        public DuelEffect toDuelEffect(EffectSource source, PlayerSide caster) {
            return new StatModifier(source, target.resolve(caster), stat, amount);
        }
    }

    /** Explicit change to the targeted fighter's final Duel Power. */
    record PowerChange(MagicTarget target, int amount) implements MagicEffect {
        public PowerChange {
            Objects.requireNonNull(target, "target");
            if (amount == 0) {
                throw new IllegalArgumentException("a power change must change Duel Power");
            }
        }

        @Override
        public DuelEffect toDuelEffect(EffectSource source, PlayerSide caster) {
            return new DirectPowerModifier(source, target.resolve(caster), amount);
        }
    }
}
