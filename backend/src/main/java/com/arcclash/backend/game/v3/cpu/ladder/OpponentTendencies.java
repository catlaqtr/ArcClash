package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.duel.Stance;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * What the opponent's revealed duels say about its habits: how often it submitted each stance and
 * how often it committed magic. Read only from {@link RevealedDuel}s, which are public.
 */
record OpponentTendencies(Map<Stance, Integer> stanceCounts, int observations, int magicUses, int aligned) {

    static OpponentTendencies from(List<RevealedDuel> revealed) {
        Map<Stance, Integer> counts = new EnumMap<>(Stance.class);
        for (Stance stance : Stance.values()) {
            counts.put(stance, 0);
        }
        int magic = 0;
        int aligned = 0;
        for (RevealedDuel duel : revealed) {
            counts.merge(duel.opponentSubmittedStance(), 1, Integer::sum);
            if (duel.opponentMagicId() != null) {
                magic++;
            }
            var stats = duel.opponentFighter().stats();
            if (stats.get(duel.opponentSubmittedStance().matchingStat()) == Strength.peak(duel.opponentFighter())) {
                aligned++;
            }
        }
        return new OpponentTendencies(Map.copyOf(counts), revealed.size(), magic, aligned);
    }

    /** The observed share of a stance (0 with no observation). */
    double share(Stance stance) {
        return observations == 0 ? 0 : stanceCounts.get(stance) / (double) observations;
    }

    /** The stance distribution with a symmetric prior of {@code prior} per stance. */
    double smoothed(Stance stance, double prior) {
        return (stanceCounts.get(stance) + prior) / (observations + 3 * prior);
    }

    /**
     * How often the opponent submitted the stance of its fighter's highest printed stat, with a prior
     * of one half worth three duels.
     */
    double alignment() {
        return (aligned + 1.5) / (observations + 3.0);
    }

    double magicRate() {
        return observations == 0 ? 0 : magicUses / (double) observations;
    }
}
