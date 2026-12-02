package com.arcclash.backend.game.event;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.EffectSource;
import com.arcclash.backend.game.effect.StatModifier;
import com.arcclash.backend.game.effect.StatSwap;

import java.util.Objects;
import java.util.Optional;

/** Typed effect printed on a battlefield event. Events affect both sides' fighters symmetrically. */
public sealed interface EventEffect {

    /** The duel effect this event effect produces for one side's fighter, if the fighter qualifies. */
    Optional<DuelEffect> toDuelEffect(EffectSource source, PlayerSide side, CharacterDefinition fighter);

    /** Every fighter gains or loses a stat. */
    record AllFighters(Stat stat, int amount) implements EventEffect {
        public AllFighters {
            Objects.requireNonNull(stat, "stat");
            if (amount == 0) {
                throw new IllegalArgumentException("an event stat change must change the stat");
            }
        }

        @Override
        public Optional<DuelEffect> toDuelEffect(EffectSource source, PlayerSide side, CharacterDefinition fighter) {
            return Optional.of(new StatModifier(source, side, stat, amount));
        }
    }

    /** Fighters of one faction gain or lose a stat. */
    record FactionFighters(String faction, Stat stat, int amount) implements EventEffect {
        public FactionFighters {
            if (faction == null || faction.isBlank()) {
                throw new IllegalArgumentException("faction must not be blank");
            }
            Objects.requireNonNull(stat, "stat");
            if (amount == 0) {
                throw new IllegalArgumentException("an event stat change must change the stat");
            }
        }

        @Override
        public Optional<DuelEffect> toDuelEffect(EffectSource source, PlayerSide side, CharacterDefinition fighter) {
            return fighter.getFactions().contains(faction)
                    ? Optional.of(new StatModifier(source, side, stat, amount))
                    : Optional.empty();
        }
    }

    /** Every fighter's two current stats are swapped (e.g. Chaotic Battlefield), at the transformation stage. */
    record SwapAllFighters(Stat first, Stat second) implements EventEffect {
        public SwapAllFighters {
            Objects.requireNonNull(first, "first");
            Objects.requireNonNull(second, "second");
            if (first == second) {
                throw new IllegalArgumentException("a swap needs two different stats");
            }
        }

        @Override
        public Optional<DuelEffect> toDuelEffect(EffectSource source, PlayerSide side, CharacterDefinition fighter) {
            return Optional.of(new StatSwap(source, side, first, second));
        }
    }
}
