package com.arcclash.backend.game.effect;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.magic.MagicCardDefinition;

import java.util.List;
import java.util.Objects;

/** Translates a committed magic card into the typed duel effects it produces (values PROVISIONAL). */
public class MagicEffectResolver {

    public List<DuelEffect> effectsOf(MagicCardDefinition card, PlayerSide caster) {
        Objects.requireNonNull(card, "card");
        Objects.requireNonNull(caster, "caster");
        EffectSource source = EffectSource.magic(card.getId(), card.getName(), caster);
        PlayerSide self = caster;
        PlayerSide opponent = caster.opponent();

        return switch (card.getId()) {
            case "flame-blade" -> List.of(new StatModifier(source, self, Stat.ATTACK, 3));
            case "iron-fortress" -> List.of(new StatModifier(source, self, Stat.DEFENSE, 3));
            case "lightning-dash" -> List.of(new StatModifier(source, self, Stat.SPEED, 3));
            case "spirit-burst" -> List.of(new DirectPowerModifier(source, self, 5));
            case "weakening-curse" -> List.of(new StatModifier(source, opponent, Stat.ATTACK, -3));
            case "armor-shatter" -> List.of(new StatModifier(source, opponent, Stat.DEFENSE, -3));
            case "time-snare" -> List.of(new StatModifier(source, opponent, Stat.SPEED, -3));
            case "dual-momentum" -> List.of(
                    new StatModifier(source, self, Stat.ATTACK, 2),
                    new StatModifier(source, self, Stat.SPEED, 2));
            case "winters-grasp" -> List.of(
                    new StatModifier(source, opponent, Stat.DEFENSE, -2),
                    new StatModifier(source, opponent, Stat.SPEED, -2));
            default -> throw new IllegalArgumentException("unknown magic card: " + card.getId());
        };
    }
}
