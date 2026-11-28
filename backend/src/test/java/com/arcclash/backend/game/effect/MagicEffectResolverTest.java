package com.arcclash.backend.game.effect;

import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import org.junit.jupiter.api.Test;

import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_ONE;
import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_TWO;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MagicEffectResolverTest {

    private final MagicEffectResolver resolver = new MagicEffectResolver();

    @Test
    void selfBuffTargetsTheCaster() {
        MagicCardDefinition card = new MagicCardDefinition("dual-momentum", "Dual Momentum");
        EffectSource source = EffectSource.magic("dual-momentum", "Dual Momentum", PLAYER_TWO);

        assertThat(resolver.effectsOf(card, PLAYER_TWO)).containsExactly(
                new StatModifier(source, PLAYER_TWO, Stat.ATTACK, 2),
                new StatModifier(source, PLAYER_TWO, Stat.SPEED, 2));
    }

    @Test
    void debuffTargetsTheOpponent() {
        MagicCardDefinition card = new MagicCardDefinition("time-snare", "Time Snare");

        assertThat(resolver.effectsOf(card, PLAYER_ONE)).containsExactly(
                new StatModifier(EffectSource.magic("time-snare", "Time Snare", PLAYER_ONE), PLAYER_TWO, Stat.SPEED, -3));
    }

    @Test
    void unknownCardIsRejected() {
        assertThatThrownBy(() -> resolver.effectsOf(new MagicCardDefinition("unknown", "Unknown"), PLAYER_ONE))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
