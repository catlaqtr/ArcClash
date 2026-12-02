package com.arcclash.backend.game.character;

import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.effect.EffectSource;
import com.arcclash.backend.game.effect.EffectTarget;
import com.arcclash.backend.game.effect.PrintedEffect.StatChange;
import com.arcclash.backend.game.effect.StatModifier;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_ONE;
import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_TWO;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** The ability mechanism (decision D5). The abilities here are test fixtures, never catalog content. */
class AbilityDefinitionTest {

    private static final CharacterDefinition PIRATE =
            new CharacterDefinition("p", "Pirate", new CharacterStats(5, 5, 5), Set.of("Pirate"));

    private static AbilityDefinition ability(AbilityCondition condition, EffectTarget target, int amount) {
        return new AbilityDefinition("test-ability", "Test Ability", "For tests.", condition,
                List.of(new StatChange(target, Stat.ATTACK, amount)));
    }

    @Test
    void conditionsDecideWhetherTheAbilityApplies() {
        AbilityContext attackInFog = new AbilityContext(Stance.ATTACK, "heavy-fog", PIRATE);

        assertThat(ability(new AbilityCondition.Always(), EffectTarget.SELF, 1).effectsFor(PLAYER_ONE, attackInFog)).hasSize(1);
        assertThat(ability(new AbilityCondition.WhenSubmittedStance(Stance.ATTACK), EffectTarget.SELF, 1)
                .effectsFor(PLAYER_ONE, attackInFog)).hasSize(1);
        assertThat(ability(new AbilityCondition.WhenSubmittedStance(Stance.SPEED), EffectTarget.SELF, 1)
                .effectsFor(PLAYER_ONE, attackInFog)).isEmpty();
        assertThat(ability(new AbilityCondition.WhenEvent("heavy-fog"), EffectTarget.SELF, 1)
                .effectsFor(PLAYER_ONE, attackInFog)).hasSize(1);
        assertThat(ability(new AbilityCondition.WhenEvent("blood-moon"), EffectTarget.SELF, 1)
                .effectsFor(PLAYER_ONE, attackInFog)).isEmpty();
        assertThat(ability(new AbilityCondition.WhenOpponentFaction("Pirate"), EffectTarget.SELF, 1)
                .effectsFor(PLAYER_ONE, attackInFog)).hasSize(1);
        assertThat(ability(new AbilityCondition.WhenOpponentFaction("Pirate"), EffectTarget.SELF, 1)
                .effectsFor(PLAYER_ONE, new AbilityContext(Stance.ATTACK, "heavy-fog", null)))
                .as("unknown opponent").isEmpty();
    }

    @Test
    void effectsAreOwnerRelativeAndSourcedAsCharacterAbilities() {
        AbilityContext context = new AbilityContext(Stance.DEFENSE, "blood-moon", PIRATE);

        assertThat(ability(new AbilityCondition.Always(), EffectTarget.OPPONENT, -2).effectsFor(PLAYER_TWO, context))
                .containsExactly(new StatModifier(EffectSource.characterAbility("test-ability", "Test Ability", PLAYER_TWO),
                        PLAYER_ONE, Stat.ATTACK, -2));
    }

    @Test
    void catalogCharactersHaveNoAbilitiesYet() {
        assertThat(Deck.starter().characters()).allSatisfy(c -> assertThat(c.getAbilities()).isEmpty());
        assertThat(PIRATE.getAbilities()).isEmpty();
    }

    @Test
    void invalidAbilitiesAreRejected() {
        AbilityDefinition one = ability(new AbilityCondition.Always(), EffectTarget.SELF, 1);
        assertThatThrownBy(() -> new CharacterDefinition("x", "X", new CharacterStats(1, 1, 1), Set.of("Mage"),
                List.of(one, one))).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new AbilityDefinition("a", "A", "d", new AbilityCondition.Always(), List.of()))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
