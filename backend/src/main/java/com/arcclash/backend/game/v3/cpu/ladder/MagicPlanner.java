package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.model.SourceDefinition;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * The selection of two of the eight own magic cards for a set, by difficulty. Normal and above measure
 * each card with the real engine: its gain in duels of its own usable fighters against typical public
 * opponents.
 */
final class MagicPlanner {

    private MagicPlanner() {
    }

    static List<SourceDefinition> select(CpuDifficulty difficulty, CpuMagicView view, PersonalityProfile profile,
                                         DuelEvaluator evaluator, RandomSource random) {
        List<SourceDefinition> deck = view.ownDeckMagic();
        List<CharacterCard> roster = view.ownRoster();
        return switch (difficulty) {
            case BEGINNER -> {
                double[] weights = new double[deck.size()];
                for (int i = 0; i < deck.size(); i++) {
                    weights[i] = usableCount(deck.get(i), roster) > 0 ? 3 : 1;
                }
                int first = Draws.weighted(weights, random);
                weights[first] = 0;
                int second = Draws.weighted(weights, random);
                if (second == first) {
                    second = (first + 1) % deck.size();
                }
                yield List.of(deck.get(first), deck.get(second));
            }
            case EASY -> {
                List<SourceDefinition> ranked = new ArrayList<>(deck);
                ranked.sort(Comparator.comparingInt((SourceDefinition m) -> -usableCount(m, roster))
                        .thenComparingInt(m -> "enhancement".equals(m.category()) ? 0 : 1));
                yield List.of(ranked.get(0), ranked.get(1));
            }
            case NORMAL, HARD, EXPERT -> measured(difficulty, view, profile, evaluator, random);
        };
    }

    static int usableCount(SourceDefinition magic, List<CharacterCard> roster) {
        return (int) roster.stream().filter(c -> DuelEngineV3.magicUsableBy(magic, c.faction())).count();
    }

    private static List<SourceDefinition> measured(CpuDifficulty difficulty, CpuMagicView view,
                                                   PersonalityProfile profile, DuelEvaluator evaluator,
                                                   RandomSource random) {
        List<SourceDefinition> deck = view.ownDeckMagic();
        List<CharacterCard> roster = view.ownRoster();
        List<String> factions = roster.stream().map(CharacterCard::faction).toList();
        SourceDefinition event = calmEvent(view.knowledge());
        List<CharacterCard> opponents = typicalOpponents(view.knowledge());
        int cases = opponents.size() * 3;
        long[] seeds = new long[cases];
        for (int i = 0; i < cases; i++) {
            seeds[i] = Draws.seed(random);
        }
        // The same duels without magic, once per fighter.
        double[][] baseWin = new double[roster.size()][cases];
        int[][] baseMargin = new int[roster.size()][cases];
        for (int f = 0; f < roster.size(); f++) {
            CharacterCard fighter = roster.get(f);
            SideSetup own = evaluator.side(fighter, Strength.strongestStance(fighter), null, factions, List.of(), 0);
            for (int c = 0; c < cases; c++) {
                DuelEvaluator.Outcome outcome = typical(evaluator, event, own, opponents, c, seeds[c]);
                baseWin[f][c] = outcome.won() ? 1 : 0;
                baseMargin[f][c] = outcome.margin();
            }
        }
        double opponentMagicRate = OpponentTendencies.from(view.revealed()).magicRate();
        double[] value = new double[deck.size()];
        for (int m = 0; m < deck.size(); m++) {
            SourceDefinition magic = deck.get(m);
            double gain = 0;
            for (int f = 0; f < roster.size(); f++) {
                CharacterCard fighter = roster.get(f);
                if (!DuelEngineV3.magicUsableBy(magic, fighter.faction())) {
                    continue;
                }
                SideSetup own = evaluator.side(fighter, Strength.strongestStance(fighter), magic, factions, List.of(), 0);
                for (int c = 0; c < cases; c++) {
                    DuelEvaluator.Outcome outcome = typical(evaluator, event, own, opponents, c, seeds[c]);
                    gain += (outcome.won() ? 1 : 0) - baseWin[f][c] + 0.01 * (outcome.margin() - baseMargin[f][c]);
                }
            }
            value[m] = gain / (roster.size() * (double) cases) * ContentTraits.magicAffinity(magic, profile);
            if (difficulty != CpuDifficulty.NORMAL && ContentTraits.protective(magic)) {
                // Answers have no target against an opponent without magic: value them by the habits seen.
                value[m] += 0.03 * (0.5 + opponentMagicRate) * profile.protectionMagic();
            }
        }
        int bestFirst = 0;
        int bestSecond = 1;
        double best = Double.NEGATIVE_INFINITY;
        for (int a = 0; a < deck.size(); a++) {
            for (int b = a + 1; b < deck.size(); b++) {
                double pair = value[a] + value[b];
                if (usableCount(deck.get(a), roster) == 1 && usableCount(deck.get(b), roster) == 1
                        && sameSingleUser(deck.get(a), deck.get(b), roster)) {
                    pair -= 0.5 * Math.min(value[a], value[b]);
                }
                if (pair > best) {
                    best = pair;
                    bestFirst = a;
                    bestSecond = b;
                }
            }
        }
        return List.of(deck.get(bestFirst), deck.get(bestSecond));
    }

    private static boolean sameSingleUser(SourceDefinition a, SourceDefinition b, List<CharacterCard> roster) {
        for (CharacterCard card : roster) {
            if (DuelEngineV3.magicUsableBy(a, card.faction()) && DuelEngineV3.magicUsableBy(b, card.faction())) {
                return true;
            }
        }
        return false;
    }

    private static DuelEvaluator.Outcome typical(DuelEvaluator evaluator, SourceDefinition event, SideSetup own,
                                                 List<CharacterCard> opponents, int index, long seed) {
        CharacterCard opponent = opponents.get(index / 3);
        Stance stance = Stance.values()[index % 3];
        SideSetup side = evaluator.side(opponent, stance, null, List.of(opponent.faction()), List.of(), 0);
        return evaluator.duel(PlayerSide.PLAYER_ONE, PlayerSide.PLAYER_ONE, event, 1, own, side, seed);
    }

    /** A public universal-stat event (the first by id), else the first event: the setting of the measurement. */
    static SourceDefinition calmEvent(PublicKnowledge knowledge) {
        return knowledge.ruleset().events().stream().filter(e -> "universal-stat".equals(e.category()))
                .min(Comparator.comparing(SourceDefinition::id))
                .orElseGet(() -> knowledge.ruleset().events().stream().min(Comparator.comparing(SourceDefinition::id))
                        .orElseThrow());
    }

    /** Three typical public opponents: the characters at the quartiles of printed strength. */
    static List<CharacterCard> typicalOpponents(PublicKnowledge knowledge) {
        List<CharacterCard> sorted = new ArrayList<>(knowledge.ruleset().characters());
        sorted.sort(Comparator.comparingDouble(Strength::proxy).thenComparing(CharacterCard::id));
        int n = sorted.size();
        return List.of(sorted.get(n / 4), sorted.get(n / 2), sorted.get(Math.min(n - 1, 3 * n / 4)));
    }
}
