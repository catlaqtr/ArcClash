package com.arcclash.backend.game.synergy;

import com.arcclash.backend.game.character.AbilityCondition;
import com.arcclash.backend.game.character.AbilityContext;
import com.arcclash.backend.game.character.AbilityDefinition;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.effect.EffectTarget;
import com.arcclash.backend.game.effect.PrintedEffect;
import com.arcclash.backend.game.event.EventEffect;
import org.assertj.core.api.ThrowableAssert.ThrowingCallable;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Invalid synergy, ability and printed-effect definitions are rejected when they are built. */
class SynergyDefinitionValidationTest {

    private static final List<PrintedEffect> ONE = List.of(new PrintedEffect.StatChange(EffectTarget.SELF, Stat.ATTACK, 1));

    private static void rejected(ThrowingCallable definition) {
        assertThatThrownBy(definition).isInstanceOf(RuntimeException.class);
    }

    @Test
    void invalidDefinitionsAreRejected() {
        List<PrintedEffect> withNull = new ArrayList<>(ONE);
        withNull.add(null);
        List<RosterSynergy.Tier> tierWithNull = new ArrayList<>();
        tierWithNull.add(null);

        rejected(() -> new BattleOrderSynergy(" ", "n", "Ninja", "Pirate", ONE));
        rejected(() -> new BattleOrderSynergy(null, "n", "Ninja", "Pirate", ONE));
        rejected(() -> new BattleOrderSynergy("id", "", "Ninja", "Pirate", ONE));
        rejected(() -> new BattleOrderSynergy("id", null, "Ninja", "Pirate", ONE));
        rejected(() -> new BattleOrderSynergy("id", "n", " ", "Pirate", ONE));
        rejected(() -> new BattleOrderSynergy("id", "n", "Ninja", null, ONE));
        rejected(() -> new BattleOrderSynergy("id", "n", "Ninja", "Pirate", List.of()));
        rejected(() -> new BattleOrderSynergy("id", "n", "Ninja", "Pirate", withNull));
        rejected(() -> new BattleOrderSynergy("id", "n", "Ninja", "Pirate", null));

        rejected(() -> new RosterSynergy("", "Ninja", List.of(new RosterSynergy.Tier(2, "t", ONE))));
        rejected(() -> new RosterSynergy(null, "Ninja", List.of(new RosterSynergy.Tier(2, "t", ONE))));
        rejected(() -> new RosterSynergy("id", " ", List.of(new RosterSynergy.Tier(2, "t", ONE))));
        rejected(() -> new RosterSynergy("id", null, List.of(new RosterSynergy.Tier(2, "t", ONE))));
        rejected(() -> new RosterSynergy("id", "Ninja", List.of()));
        rejected(() -> new RosterSynergy("id", "Ninja", null));
        rejected(() -> new RosterSynergy("id", "Ninja", tierWithNull));
        rejected(() -> new RosterSynergy.Tier(0, "t", ONE));
        rejected(() -> new RosterSynergy.Tier(2, " ", ONE));
        rejected(() -> new RosterSynergy.Tier(2, null, ONE));
        rejected(() -> new RosterSynergy.Tier(2, "t", List.of()));
        rejected(() -> new RosterSynergy.Tier(2, "t", null));
        rejected(() -> new RosterSynergy.Tier(2, "t", withNull));

        rejected(() -> new AbilityDefinition(" ", "n", "d", new AbilityCondition.Always(), ONE));
        rejected(() -> new AbilityDefinition("id", " ", "d", new AbilityCondition.Always(), ONE));
        rejected(() -> new AbilityDefinition("id", "n", " ", new AbilityCondition.Always(), ONE));
        rejected(() -> new AbilityDefinition("id", "n", "d", null, ONE));
        rejected(() -> new AbilityDefinition("id", "n", "d", new AbilityCondition.Always(), withNull));
        rejected(() -> new AbilityCondition.WhenSubmittedStance(null));
        rejected(() -> new AbilityCondition.WhenEvent(" "));
        rejected(() -> new AbilityCondition.WhenOpponentFaction(null));
        rejected(() -> new AbilityContext(null, "e", null));

        rejected(() -> new PrintedEffect.Swap(EffectTarget.SELF, Stat.ATTACK, Stat.ATTACK));
        rejected(() -> new PrintedEffect.Swap(null, Stat.ATTACK, Stat.DEFENSE));
        rejected(() -> new PrintedEffect.ForceStance(EffectTarget.SELF, null));
        rejected(() -> new PrintedEffect.RandomizeStance(null));
        rejected(() -> new PrintedEffect.CancelCounterBonus(null));
        rejected(() -> new EventEffect.SwapAllFighters(Stat.SPEED, Stat.SPEED));
        rejected(() -> new EventEffect.SwapAllFighters(null, Stat.SPEED));
        rejected(() -> new AbilityCondition.WhenSubmittedStance(Stance.ATTACK).holds(null));
    }
}
