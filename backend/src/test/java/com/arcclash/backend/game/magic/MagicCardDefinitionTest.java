package com.arcclash.backend.game.magic;

import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.effect.DirectPowerModifier;
import com.arcclash.backend.game.effect.EffectSource;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_ONE;
import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_TWO;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MagicCardDefinitionTest {

    @Test
    void powerChangeBecomesADirectPowerModifier() {
        MagicCardDefinition rally = new MagicCardDefinition("rally", "Rally", "Opponent -2 Duel Power.",
                List.of(new MagicEffect.PowerChange(MagicTarget.OPPONENT, -2)));

        assertThat(rally.effectsFor(PLAYER_TWO)).containsExactly(
                new DirectPowerModifier(EffectSource.magic("rally", "Rally", PLAYER_TWO), PLAYER_ONE, -2));
    }

    @Test
    void rejectsInvalidDefinitions() {
        List<MagicEffect> effects = List.of(new MagicEffect.StatChange(MagicTarget.SELF, Stat.ATTACK, 1));
        List<MagicEffect> withNull = new ArrayList<>(effects);
        withNull.add(null);

        assertThatThrownBy(() -> new MagicCardDefinition(" ", "Name", "Text", effects))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new MagicCardDefinition("id", "", "Text", effects))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new MagicCardDefinition("id", "Name", null, effects))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new MagicCardDefinition("id", "Name", "Text", List.of()))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new MagicCardDefinition("id", "Name", "Text", withNull))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new MagicEffect.StatChange(MagicTarget.SELF, Stat.ATTACK, 0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new MagicEffect.PowerChange(MagicTarget.SELF, 0))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void effectsListIsImmutable() {
        MagicCardDefinition card = new MagicCardCatalog().getStarterDeck().getFirst();
        assertThatThrownBy(() -> card.getEffects().clear()).isInstanceOf(UnsupportedOperationException.class);
    }
}
