package com.arcclash.backend.game.synergy;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.EffectSource;
import com.arcclash.backend.game.effect.EffectTarget;
import com.arcclash.backend.game.effect.PrintedEffect.StatChange;
import com.arcclash.backend.game.effect.SourceType;
import com.arcclash.backend.game.effect.StatModifier;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_ONE;
import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_TWO;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Synergy mechanics (decisions D2-D4). The definitions are test fixtures, not catalog content; the
 * Ninja tiers mirror the provisionally approved example (2 Ninjas +1 SPD, 3 Ninjas +2 SPD).
 */
class SynergyRulesTest {

    private static final RosterSynergy NINJA = new RosterSynergy("ninja-pack", "Ninja", List.of(
            new RosterSynergy.Tier(2, "Ninja Pack I", List.of(new StatChange(EffectTarget.SELF, Stat.SPEED, 1))),
            new RosterSynergy.Tier(3, "Ninja Pack II", List.of(new StatChange(EffectTarget.SELF, Stat.SPEED, 2)))));
    private static final RosterSynergy KNIGHT = new RosterSynergy("knight-guard", "Knight", List.of(
            new RosterSynergy.Tier(2, "Knight Guard I", List.of(new StatChange(EffectTarget.SELF, Stat.DEFENSE, 1)))));
    private static final BattleOrderSynergy NINJA_TO_PIRATE = new BattleOrderSynergy("surprise-raid", "Surprise Raid",
            "Ninja", "Pirate", List.of(new StatChange(EffectTarget.SELF, Stat.ATTACK, 2)));
    private static final BattleOrderSynergy NINJA_TO_KNIGHT = new BattleOrderSynergy("shadow-escort", "Shadow Escort",
            "Ninja", "Knight", List.of(new StatChange(EffectTarget.SELF, Stat.DEFENSE, 1)));

    private static final SynergyRules RULES = new SynergyRules(List.of(NINJA, KNIGHT), List.of(NINJA_TO_PIRATE, NINJA_TO_KNIGHT));

    private static CharacterDefinition fighter(String id, String... factions) {
        return new CharacterDefinition(id, id, new CharacterStats(5, 5, 5), Set.of(factions));
    }

    private static final CharacterDefinition N1 = fighter("n1", "Ninja");
    private static final CharacterDefinition N2 = fighter("n2", "Ninja");
    private static final CharacterDefinition N3 = fighter("n3", "Ninja");
    private static final CharacterDefinition K1 = fighter("k1", "Knight");
    private static final CharacterDefinition P1 = fighter("p1", "Pirate");
    private static final CharacterDefinition HYBRID = fighter("hybrid", "Ninja", "Knight");

    private static StatModifier modifier(DuelEffect effect) {
        return (StatModifier) effect;
    }

    @Test
    void onlyTheHighestTierReachedApplies() {
        assertThat(RULES.effectsFor(PLAYER_ONE, List.of(N1, K1, P1, fighter("x", "Mage"), fighter("y", "Mage")), N1, null))
                .as("one Ninja: no tier").isEmpty();

        List<DuelEffect> two = RULES.effectsFor(PLAYER_ONE, List.of(N1, N2, K1, P1, fighter("y", "Mage")), N1, null);
        assertThat(two).singleElement().satisfies(e -> {
            assertThat(modifier(e).amount()).isEqualTo(1);
            assertThat(e.source().name()).isEqualTo("Ninja Pack I");
        });

        List<DuelEffect> three = RULES.effectsFor(PLAYER_ONE, List.of(N1, N2, N3, K1, P1), N2, null);
        assertThat(three).as("tier II replaces tier I").singleElement().satisfies(e -> {
            assertThat(modifier(e).amount()).isEqualTo(2);
            assertThat(e.source()).isEqualTo(EffectSource.rosterSynergy("ninja-pack", "Ninja Pack II", PLAYER_ONE));
        });
    }

    @Test
    void theWholeDraftedRosterCountsIncludingConsumedFighters() {
        // n1 and n2 were played in earlier duels; the roster passed in is always all five drafted fighters.
        List<CharacterDefinition> drafted = List.of(N1, N2, N3, K1, P1);
        assertThat(RULES.effectsFor(PLAYER_ONE, drafted, N3, N2)).extracting(e -> modifier(e).amount())
                .containsExactly(2);
    }

    @Test
    void aFighterOutsideTheFactionGetsNothingFromThatSynergy() {
        assertThat(RULES.effectsFor(PLAYER_ONE, List.of(N1, N2, N3, fighter("m1", "Mage"), P1), P1, null)).isEmpty();
    }

    @Test
    void aFighterWithSeveralFactionsCountsForAndReceivesEach() {
        List<DuelEffect> effects = RULES.effectsFor(PLAYER_TWO, List.of(HYBRID, N1, K1, P1, fighter("m", "Mage")), HYBRID, null);

        assertThat(effects).extracting(e -> e.source().name()).containsExactly("Knight Guard I", "Ninja Pack I");
        assertThat(effects).allSatisfy(e -> {
            assertThat(e.target()).isEqualTo(PLAYER_TWO);
            assertThat(e.source().controller()).isEqualTo(PLAYER_TWO);
            assertThat(e.source().type()).isEqualTo(SourceType.ROSTER_SYNERGY);
        });
    }

    @Test
    void battleOrderUsesTheOwnPreviousFighterAndIsAbsentInTheFirstDuel() {
        List<CharacterDefinition> drafted = List.of(N1, P1, K1, fighter("m1", "Mage"), fighter("m2", "Mage"));

        assertThat(RULES.effectsFor(PLAYER_ONE, drafted, P1, null)).as("first duel of a set").isEmpty();
        assertThat(RULES.effectsFor(PLAYER_ONE, drafted, P1, N1)).singleElement().satisfies(e -> {
            assertThat(e.source()).isEqualTo(EffectSource.battleOrderSynergy("surprise-raid", "Surprise Raid", PLAYER_ONE));
            assertThat(modifier(e).stat()).isEqualTo(Stat.ATTACK);
        });
        assertThat(RULES.effectsFor(PLAYER_ONE, drafted, P1, K1)).as("wrong previous faction").isEmpty();
    }

    @Test
    void allMatchingTransitionsApplyInIdOrderRegardlessOfDefinitionOrder() {
        SynergyRules reversed = new SynergyRules(List.of(KNIGHT, NINJA), List.of(NINJA_TO_KNIGHT, NINJA_TO_PIRATE));
        CharacterDefinition pirateKnight = fighter("pk", "Pirate", "Knight");
        List<CharacterDefinition> drafted = List.of(N1, pirateKnight, K1, P1, fighter("m", "Mage"));

        List<DuelEffect> effects = RULES.effectsFor(PLAYER_ONE, drafted, pirateKnight, N1);
        assertThat(reversed.effectsFor(PLAYER_ONE, drafted, pirateKnight, N1)).isEqualTo(effects);
        assertThat(effects).extracting(e -> e.source().id())
                .containsExactly("knight-guard", "shadow-escort", "surprise-raid");
    }

    @Test
    void invalidDefinitionsAreRejected() {
        assertThatThrownBy(() -> new RosterSynergy("s", "Ninja", List.of(
                new RosterSynergy.Tier(3, "a", List.of(new StatChange(EffectTarget.SELF, Stat.SPEED, 1))),
                new RosterSynergy.Tier(2, "b", List.of(new StatChange(EffectTarget.SELF, Stat.SPEED, 2))))))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new RosterSynergy.Tier(6, "x", List.of(new StatChange(EffectTarget.SELF, Stat.SPEED, 1))))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new SynergyRules(List.of(NINJA, NINJA), List.of()))
                .isInstanceOf(IllegalArgumentException.class);
        assertThat(SynergyRules.NONE.isEmpty()).isTrue();
    }

    /** Progress helpers for the viewer's own synergy view (B4): count, reached tier and next tier. */
    @Test
    void rosterProgressCountsHybridsAndNamesTheNextTier() {
        assertThat(NINJA.count(List.of())).isZero();
        assertThat(NINJA.nextTier(List.of())).get().extracting(RosterSynergy.Tier::name).isEqualTo("Ninja Pack I");

        List<CharacterDefinition> partial = List.of(N1, HYBRID);
        assertThat(NINJA.count(partial)).as("a hybrid counts for each of its factions").isEqualTo(2);
        assertThat(NINJA.highestTier(partial)).get().extracting(RosterSynergy.Tier::name).isEqualTo("Ninja Pack I");
        assertThat(NINJA.nextTier(partial)).get().extracting(RosterSynergy.Tier::name).isEqualTo("Ninja Pack II");

        List<CharacterDefinition> full = List.of(N1, N2, N3, K1, P1);
        assertThat(NINJA.count(full)).isEqualTo(3);
        assertThat(NINJA.nextTier(full)).as("no tier above the highest").isEmpty();
        assertThat(KNIGHT.count(full)).isEqualTo(1);
        assertThat(KNIGHT.highestTier(full)).isEmpty();
    }

    @Test
    void battleOrderIsTriggeredByThePreviousFighterFactionAlone() {
        assertThat(NINJA_TO_PIRATE.isTriggeredBy(null)).isFalse();
        assertThat(NINJA_TO_PIRATE.isTriggeredBy(K1)).isFalse();
        assertThat(NINJA_TO_PIRATE.isTriggeredBy(N1)).isTrue();
        assertThat(NINJA_TO_PIRATE.isTriggeredBy(HYBRID)).isTrue();
        assertThat(NINJA_TO_PIRATE.appliesTo(N1, P1)).isTrue();
        assertThat(NINJA_TO_PIRATE.appliesTo(N1, K1)).as("triggered, but the next fighter is not a Pirate").isFalse();
    }
}
