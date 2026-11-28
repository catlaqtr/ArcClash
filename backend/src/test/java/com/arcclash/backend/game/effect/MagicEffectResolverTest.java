package com.arcclash.backend.game.effect;

import com.arcclash.backend.game.effect.MagicEffectResolver;
import com.arcclash.backend.game.effect.MagicEffectResult;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MagicEffectResolverTest {
    @Test
    void magicEffectsCombineCorrectly() {
        MagicEffectResolver resolver = new MagicEffectResolver();

        MagicEffectResult result = resolver.resolve(
                "dual-momentum",
                "time-snare"
        );

        assertEquals(2, result.first().getAttackBonus());
        assertEquals(-1, result.first().getSpeedBonus());
        assertEquals(0, result.second().getSpeedBonus());
    }
}
