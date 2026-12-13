package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;

import java.util.ArrayList;
import java.util.List;

/**
 * Draft picks by difficulty. Everything read here is the CPU's own deck, offers and picks and the
 * public synergy rules.
 */
final class DraftPlanner {

    private DraftPlanner() {
    }

    static CharacterCard pick(CpuDifficulty difficulty, CpuDraftView view, PersonalityProfile profile,
                              RandomSource random) {
        List<CharacterCard> offer = view.offer();
        double[] utility = new double[offer.size()];
        switch (difficulty) {
            case BEGINNER -> {
                double best = offer.stream().mapToDouble(Strength::proxy).max().orElse(0);
                double[] weights = new double[offer.size()];
                for (int i = 0; i < offer.size(); i++) {
                    weights[i] = Math.exp(0.25 * (Strength.proxy(offer.get(i)) - best));
                }
                return offer.get(Draws.weighted(weights, random));
            }
            case EASY -> {
                for (int i = 0; i < offer.size(); i++) {
                    utility[i] = Strength.total(offer.get(i)) * 10 + Strength.peak(offer.get(i));
                }
                return offer.get(Draws.softmax(utility, 0.2, random));
            }
            case NORMAL -> {
                for (int i = 0; i < offer.size(); i++) {
                    utility[i] = value(offer.get(i), view.ownPicks(), profile, view.knowledge().catalog());
                }
            }
            case HARD, EXPERT -> {
                for (int i = 0; i < offer.size(); i++) {
                    utility[i] = value(offer.get(i), view.ownPicks(), profile, view.knowledge().catalog())
                            + completion(offer.get(i), view, profile);
                }
            }
        }
        double temperature = Budget.temperature(difficulty) * 5 * profile.temperature();
        return offer.get(Draws.softmax(utility, temperature, random));
    }

    /** Printed strength (with the personality's stat focus), ability strength, synergy gain, stance coverage. */
    static double value(CharacterCard card, List<CharacterCard> picks, PersonalityProfile profile,
                        SynergyCatalog catalog) {
        double stats = (Strength.total(card) + Strength.peak(card)) / 10.0
                + (profile.draftAttack() * card.stats().getAttack() + profile.draftDefense() * card.stats().getDefense()
                + profile.draftSpeed() * card.stats().getSpeed()) / 10.0;
        double ability = switch (card.strength()) {
            case WEAK -> 0.0;
            case MODERATE -> 0.15;
            case STRONG -> 0.3;
            case EXCEPTIONAL -> 0.45;
        };
        List<String> before = picks.stream().map(CharacterCard::faction).toList();
        List<String> after = new ArrayList<>(before);
        after.add(card.faction());
        double synergy = profile.synergyWeight()
                * (Strength.synergyPotential(after, catalog) - Strength.synergyPotential(before, catalog));
        boolean newStance = picks.stream().noneMatch(p -> Strength.strongestStance(p) == Strength.strongestStance(card));
        return stats + ability + synergy + (newStance ? 0.05 : 0);
    }

    /** Hard: the chance that later offers from its own never-offered cards extend this card's faction. */
    private static double completion(CharacterCard card, CpuDraftView view, PersonalityProfile profile) {
        int picksLeft = 5 - view.ownPicks().size() - 1;
        if (picksLeft <= 0) {
            return 0;
        }
        List<CharacterCard> unseen = view.ownNeverOffered();
        if (unseen.isEmpty()) {
            return 0;
        }
        long sameFaction = unseen.stream().filter(c -> c.faction().equals(card.faction())).count();
        double miss = Math.pow(1 - sameFaction / (double) unseen.size(), 3.0 * picksLeft);
        long already = view.ownPicks().stream().filter(c -> c.faction().equals(card.faction())).count();
        return 0.25 * profile.synergyWeight() * (1 - miss) * (already >= 1 ? 1.0 : 0.5);
    }
}
