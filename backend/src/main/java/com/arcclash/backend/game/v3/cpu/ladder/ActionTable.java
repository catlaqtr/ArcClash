package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.v3.engine.SideSetup;

import java.util.List;

/**
 * Every own action resolved against the same opponent sides with the same seeds (common random
 * numbers, so differences between actions are not noise between draws).
 */
final class ActionTable {
    final List<OwnAction> actions;
    final double[] winRate;
    final double[] meanMargin;
    final double[] marginSpread;
    /** Win rate split by the opponent's sampled stance: [action][stance]. */
    final double[][] winByOpponentStance;
    final int[][] countByOpponentStance;

    private ActionTable(List<OwnAction> actions) {
        this.actions = actions;
        int n = actions.size();
        this.winRate = new double[n];
        this.meanMargin = new double[n];
        this.marginSpread = new double[n];
        this.winByOpponentStance = new double[n][3];
        this.countByOpponentStance = new int[n][3];
    }

    /** An opponent side to test against, with the seed of its random outcomes and its weight. */
    record Opponent(SideSetup side, long seed, double weight) {
        Opponent(SideSetup side, long seed) {
            this(side, seed, 1.0);
        }
    }

    static ActionTable evaluate(DuelEvaluator evaluator, CpuDuelView view, List<OwnAction> actions,
                                List<Opponent> opponents) {
        ActionTable table = new ActionTable(actions);
        CpuSetState state = view.state();
        for (int a = 0; a < actions.size(); a++) {
            SideSetup own = evaluator.ownSide(state, actions.get(a));
            double wins = 0;
            double margin = 0;
            double square = 0;
            double total = 0;
            double[] stanceWeight = new double[3];
            for (Opponent opponent : opponents) {
                DuelEvaluator.Outcome outcome = evaluator.duel(state, view.event(), state.duelNumber(), own,
                        opponent.side(), opponent.seed());
                int stance = opponent.side().stance().ordinal();
                double w = opponent.weight();
                table.countByOpponentStance[a][stance]++;
                stanceWeight[stance] += w;
                if (outcome.won()) {
                    wins += w;
                    table.winByOpponentStance[a][stance] += w;
                }
                margin += w * outcome.margin();
                square += w * (double) outcome.margin() * outcome.margin();
                total += w;
            }
            double n = total <= 0 ? 1 : total;
            table.winRate[a] = wins / n;
            table.meanMargin[a] = margin / n;
            table.marginSpread[a] = Math.sqrt(Math.max(0, square / n - table.meanMargin[a] * table.meanMargin[a]));
            for (int s = 0; s < 3; s++) {
                if (stanceWeight[s] > 0) {
                    table.winByOpponentStance[a][s] /= stanceWeight[s];
                }
            }
        }
        return table;
    }

    int indexOf(OwnAction action) {
        return actions.indexOf(action);
    }

    /** The win rate of the same fighter and stance without magic. */
    double withoutMagic(int index) {
        OwnAction action = actions.get(index);
        int plain = actions.indexOf(new OwnAction(action.fighter(), action.stance(), null));
        return plain < 0 ? winRate[index] : winRate[plain];
    }

    /** The best win rate of a fighter over stances, with or without a given magic card ({@code null}). */
    double best(com.arcclash.backend.game.v3.content.CharacterCard fighter,
                com.arcclash.backend.game.v3.model.SourceDefinition magic) {
        double best = -1;
        for (Stance stance : Stance.values()) {
            int index = actions.indexOf(new OwnAction(fighter, stance, magic));
            if (index >= 0) {
                best = Math.max(best, winRate[index]);
            }
        }
        return best;
    }
}
