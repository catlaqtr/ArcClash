package com.arcclash.backend.game.synergy;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.EffectTarget;
import com.arcclash.backend.game.effect.PrintedEffect.StatChange;
import com.arcclash.backend.game.effect.StatModifier;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_ONE;
import static org.assertj.core.api.Assertions.assertThat;

/** The owner-approved prototype-2 synergy values (D2, 2026-12-02; all PROVISIONAL), pinned literally. */
class SynergyCatalogTest {

    private final SynergyRules rules = new SynergyCatalog().getPrototype2Synergies();

    private static StatChange plus(Stat stat, int amount) {
        return new StatChange(EffectTarget.SELF, stat, amount);
    }

    @Test
    void rosterSynergiesHaveTheApprovedTwoTierValues() {
        assertThat(rules.rosterSynergies()).extracting(RosterSynergy::id, RosterSynergy::faction).containsExactly(
                org.assertj.core.groups.Tuple.tuple("ninja-pack", "Ninja"),
                org.assertj.core.groups.Tuple.tuple("knight-guard", "Knight"),
                org.assertj.core.groups.Tuple.tuple("pirate-crew", "Pirate"),
                org.assertj.core.groups.Tuple.tuple("mage-circle", "Mage"));
        assertThat(tiers("ninja-pack")).containsExactly(
                new RosterSynergy.Tier(2, "Ninja Pack I", List.of(plus(Stat.SPEED, 1))),
                new RosterSynergy.Tier(3, "Ninja Pack II", List.of(plus(Stat.SPEED, 2))));
        assertThat(tiers("knight-guard")).containsExactly(
                new RosterSynergy.Tier(2, "Knight Guard I", List.of(plus(Stat.DEFENSE, 1))),
                new RosterSynergy.Tier(3, "Knight Guard II", List.of(plus(Stat.DEFENSE, 2))));
        assertThat(tiers("pirate-crew")).containsExactly(
                new RosterSynergy.Tier(2, "Pirate Crew I", List.of(plus(Stat.ATTACK, 1))),
                new RosterSynergy.Tier(3, "Pirate Crew II", List.of(plus(Stat.ATTACK, 2))));
        assertThat(tiers("mage-circle")).containsExactly(
                new RosterSynergy.Tier(2, "Mage Circle I", List.of(plus(Stat.ATTACK, 1))),
                new RosterSynergy.Tier(3, "Mage Circle II", List.of(plus(Stat.ATTACK, 1), plus(Stat.DEFENSE, 1))));
    }

    @Test
    void battleOrderSynergiesHaveTheApprovedTransitions() {
        assertThat(rules.battleOrderSynergies()).containsExactly(
                new BattleOrderSynergy("surprise-raid", "Surprise Raid", "Ninja", "Pirate", List.of(plus(Stat.ATTACK, 2))),
                new BattleOrderSynergy("tide-ambush", "Tide Ambush", "Pirate", "Ninja", List.of(plus(Stat.SPEED, 2))),
                new BattleOrderSynergy("warded-charge", "Warded Charge", "Mage", "Knight", List.of(plus(Stat.DEFENSE, 2))),
                new BattleOrderSynergy("shielded-casting", "Shielded Casting", "Knight", "Mage", List.of(plus(Stat.ATTACK, 2))));
    }

    @Test
    void factionsMatchTheCharacterCatalogAndTheHighestTierReplacesTheLowerOne() {
        Set<String> factions = new java.util.HashSet<>();
        Deck.revisedStarter().characters().forEach(c -> factions.addAll(c.getFactions()));
        assertThat(rules.rosterSynergies()).extracting(RosterSynergy::faction).containsExactlyInAnyOrderElementsOf(factions);

        CharacterDefinition mage = mage("m1");
        List<DuelEffect> effects = rules.effectsFor(PLAYER_ONE, List.of(mage, mage("m2"), mage("m3"), mage("m4"),
                new CharacterDefinition("k", "k", new CharacterStats(5, 5, 5), Set.of("Knight"))), mage, null);
        assertThat(effects).extracting(e -> ((StatModifier) e).stat(), e -> ((StatModifier) e).amount())
                .as("Mage Circle II only: +1 ATK and +1 DEF, no tier I bonus on top")
                .containsExactly(org.assertj.core.groups.Tuple.tuple(Stat.ATTACK, 1),
                        org.assertj.core.groups.Tuple.tuple(Stat.DEFENSE, 1));
    }

    private static CharacterDefinition mage(String id) {
        return new CharacterDefinition(id, id, new CharacterStats(5, 5, 5), Set.of("Mage"));
    }

    private List<RosterSynergy.Tier> tiers(String id) {
        return rules.rosterSynergies().stream().filter(s -> s.id().equals(id)).findFirst().orElseThrow().tiers();
    }
}
