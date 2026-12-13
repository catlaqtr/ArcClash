package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.model.SynergyShape;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Quick public estimates of a card's and a roster's strength, used where the engine is not needed. */
final class Strength {

    private Strength() {
    }

    static int total(CharacterCard card) {
        return card.stats().getAttack() + card.stats().getDefense() + card.stats().getSpeed();
    }

    static Stance strongestStance(CharacterCard card) {
        Stance best = Stance.ATTACK;
        for (Stance stance : Stance.values()) {
            if (card.stats().get(stance.matchingStat()) > card.stats().get(best.matchingStat())) {
                best = stance;
            }
        }
        return best;
    }

    static int peak(CharacterCard card) {
        return card.stats().get(strongestStance(card).matchingStat());
    }

    /** Printed Duel Power in its best stance plus a little for the declared ability strength. */
    static double proxy(CharacterCard card) {
        return total(card) + peak(card) + switch (card.strength()) {
            case WEAK -> 0.0;
            case MODERATE -> 1.0;
            case STRONG -> 2.0;
            case EXCEPTIONAL -> 3.0;
        };
    }

    /**
     * Synergy potential of a (partial) roster from the catalog alone: the faction tier its fighters
     * reach (one tier applies: I for 2, II for 3–4, III for 5), partnerships between two factions with at least
     * two fighters each, and the battle-order pairs and chains its factions can form.
     */
    static double synergyPotential(List<String> factions, SynergyCatalog catalog) {
        Map<String, Integer> counts = new HashMap<>();
        factions.forEach(f -> counts.merge(f, 1, Integer::sum));
        double value = 0;
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            int count = entry.getValue();
            if (count >= 5 && catalog.tier(entry.getKey(), SynergyShape.Tier.III).isPresent()) {
                value += 0.5 * count;
            } else if (count >= 3 && catalog.tier(entry.getKey(), SynergyShape.Tier.II).isPresent()) {
                value += 0.3 * count;
            } else if (count == 2 && catalog.tier(entry.getKey(), SynergyShape.Tier.I).isPresent()) {
                value += 0.15 * count;
            }
        }
        List<String> distinct = counts.keySet().stream().sorted().toList();
        int pairs = 0;
        int chains = 0;
        for (String a : distinct) {
            for (String b : distinct) {
                boolean twoFighters = !a.equals(b) || counts.get(a) >= 2;
                if (twoFighters && catalog.pair(a, b).isPresent()) {
                    pairs++;
                }
                if (!a.equals(b) && counts.get(a) >= 2 && counts.get(b) >= 2
                        && catalog.partnership(a, b, a).isPresent() && a.compareTo(b) < 0) {
                    value += 0.6;
                }
                for (String c : distinct) {
                    if (catalog.chain(a, b, c).isPresent() && fits(counts, a, b, c)) {
                        chains++;
                    }
                }
            }
        }
        return value + 0.15 * Math.min(pairs, 4) + 0.35 * Math.min(chains, 2);
    }

    private static boolean fits(Map<String, Integer> counts, String a, String b, String c) {
        Map<String, Integer> need = new HashMap<>();
        need.merge(a, 1, Integer::sum);
        need.merge(b, 1, Integer::sum);
        need.merge(c, 1, Integer::sum);
        return need.entrySet().stream().allMatch(e -> counts.getOrDefault(e.getKey(), 0) >= e.getValue());
    }
}
