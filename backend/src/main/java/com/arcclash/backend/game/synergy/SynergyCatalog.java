package com.arcclash.backend.game.synergy;

import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.effect.PrintedEffect;
import com.arcclash.backend.game.effect.PrintedEffect.StatChange;

import java.util.List;

import static com.arcclash.backend.game.effect.EffectTarget.SELF;

/**
 * Synergy definitions approved by the owner on 2026-12-02 (decision D2; all values PROVISIONAL
 * until balance testing). Tier and synergy names appear in the duel log; they describe the bonus,
 * never the roster behind it. See docs/card-catalog.md.
 */
public final class SynergyCatalog {

    private static final List<RosterSynergy> ROSTER_SYNERGIES = List.of(
            roster("ninja-pack", "Ninja", "Ninja Pack", List.of(plus(Stat.SPEED, 1)), List.of(plus(Stat.SPEED, 2))),
            roster("knight-guard", "Knight", "Knight Guard",
                    List.of(plus(Stat.DEFENSE, 1)), List.of(plus(Stat.DEFENSE, 2))),
            roster("pirate-crew", "Pirate", "Pirate Crew",
                    List.of(plus(Stat.ATTACK, 1)), List.of(plus(Stat.ATTACK, 2))),
            roster("mage-circle", "Mage", "Mage Circle",
                    List.of(plus(Stat.ATTACK, 1)), List.of(plus(Stat.ATTACK, 1), plus(Stat.DEFENSE, 1))));

    private static final List<BattleOrderSynergy> BATTLE_ORDER_SYNERGIES = List.of(
            new BattleOrderSynergy("surprise-raid", "Surprise Raid", "Ninja", "Pirate", List.of(plus(Stat.ATTACK, 2))),
            new BattleOrderSynergy("tide-ambush", "Tide Ambush", "Pirate", "Ninja", List.of(plus(Stat.SPEED, 2))),
            new BattleOrderSynergy("warded-charge", "Warded Charge", "Mage", "Knight", List.of(plus(Stat.DEFENSE, 2))),
            new BattleOrderSynergy("shielded-casting", "Shielded Casting", "Knight", "Mage",
                    List.of(plus(Stat.ATTACK, 2))));

    /** The synergies of ruleset prototype-2. */
    public SynergyRules getPrototype2Synergies() {
        return new SynergyRules(ROSTER_SYNERGIES, BATTLE_ORDER_SYNERGIES);
    }

    /** Two tiers: 2 drafted fighters of the faction, then 3 or more (the higher tier replaces the lower). */
    private static RosterSynergy roster(String id, String faction, String name, List<PrintedEffect> tierOne,
                                        List<PrintedEffect> tierTwo) {
        return new RosterSynergy(id, faction, List.of(
                new RosterSynergy.Tier(2, name + " I", tierOne),
                new RosterSynergy.Tier(3, name + " II", tierTwo)));
    }

    private static PrintedEffect plus(Stat stat, int amount) {
        return new StatChange(SELF, stat, amount);
    }
}
