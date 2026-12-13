package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.MagicSuppressionCheck;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Expert's duel commitment (expansion specification 12.2): Hard's scores pick a shortlist of
 * fighter-and-magic candidates (the best per fighter, so keeping a strong fighter for later is
 * compared with playing it now). Each candidate is played out to the end of the set in sampled hidden
 * opponent worlds, which are drawn from the public collection consistent with what was revealed
 * ({@link OpponentModel#sampleWorld}), never from the opponent's real roster. The candidate with the
 * best set-winning rate is chosen, and its stance is drawn from a mixed strategy: a blend of the best
 * response to the opponent model and an approximate equilibrium of the 3×3 stance game, because a
 * deterministic best response in a simultaneous game can be read and exploited.
 */
final class Lookahead {

    private Lookahead() {
    }

    /** How strongly the play-outs move Hard's utilities (their noise is larger than the table's). */
    static final double LOOKAHEAD_WEIGHT = 0.6;
    /** The weight of the best response before any observation; each observed duel adds 0.05, to 0.9. */
    static final double TRUST_BASE = 0.6;

    private record Candidate(CharacterCard fighter, SourceDefinition magic, double utility, double[] stanceMix) {
    }

    static CpuCommitment expert(CpuDuelView view, PersonalityProfile profile, DuelEvaluator evaluator, Budget budget,
                                RandomSource random) {
        DuelPlanner.Scored scored = DuelPlanner.hardScores(view, profile, evaluator, budget.expertModelled(),
                budget.expertOpponentMagic(), budget.expertEventFocus(), random);
        ActionTable table = scored.table();
        List<Candidate> shortlist = shortlist(view, scored, profile, budget);

        int worlds = budget.worlds();
        long[] worldSeeds = new long[worlds];
        double[] stanceUnits = new double[worlds];
        for (int w = 0; w < worlds; w++) {
            worldSeeds[w] = Draws.seed(random);
            stanceUnits[w] = Draws.unit(random);
        }
        double[] score = new double[shortlist.size()];
        for (int c = 0; c < shortlist.size(); c++) {
            Candidate candidate = shortlist.get(c);
            double wins = 0;
            for (int w = 0; w < worlds; w++) {
                Stance stance = Stance.values()[Draws.byUnit(candidate.stanceMix(), stanceUnits[w])];
                wins += playOut(view, scored.model(), evaluator, new OwnAction(candidate.fighter(), stance,
                        candidate.magic()), new SeededRandomSource(worldSeeds[w]), table);
            }
            score[c] = wins / worlds;
        }
        // The play-outs adjust Hard's judgement rather than replace it: their noise is larger.
        double meanScore = 0;
        for (double v : score) {
            meanScore += v;
        }
        meanScore /= score.length;
        for (int c = 0; c < shortlist.size(); c++) {
            score[c] = shortlist.get(c).utility() + LOOKAHEAD_WEIGHT * (score[c] - meanScore);
        }
        double temperature = Budget.temperature(CpuDifficulty.EXPERT) * profile.temperature();
        Candidate chosen = shortlist.get(Draws.softmax(score, temperature, random));
        Stance stance = Stance.values()[Draws.weighted(chosen.stanceMix(), random)];
        OwnAction action = new OwnAction(chosen.fighter(), stance, chosen.magic());
        if (table.indexOf(action) < 0) {
            // The mix gives illegal stances no weight; keep the best legal stance if rounding ever does.
            action = bestStance(table, scored.utility(), chosen.fighter(), chosen.magic());
        }
        return action.commitment();
    }

    /** The best candidate per fighter (with or without magic), best first, within the budget. */
    private static List<Candidate> shortlist(CpuDuelView view, DuelPlanner.Scored scored, PersonalityProfile profile,
                                             Budget budget) {
        ActionTable table = scored.table();
        double[] utility = scored.utility();
        List<Candidate> best = new ArrayList<>();
        for (CharacterCard fighter : view.state().ownRemaining()) {
            Candidate top = null;
            List<SourceDefinition> magicOptions = new ArrayList<>();
            magicOptions.add(null);
            view.state().ownUnusedMagic().forEach(magicOptions::add);
            for (SourceDefinition magic : magicOptions) {
                double pairBest = Double.NEGATIVE_INFINITY;
                for (Stance stance : Stance.values()) {
                    int index = table.indexOf(new OwnAction(fighter, stance, magic));
                    if (index >= 0) {
                        pairBest = Math.max(pairBest, utility[index]);
                    }
                }
                if (pairBest > Double.NEGATIVE_INFINITY && (top == null || pairBest > top.utility())) {
                    top = new Candidate(fighter, magic, pairBest,
                            stanceMix(view, scored, profile, budget, fighter, magic));
                }
            }
            if (top != null) {
                best.add(top);
            }
        }
        best.sort((a, b) -> Double.compare(b.utility(), a.utility()));
        return List.copyOf(best.subList(0, Math.min(budget.shortlist(), best.size())));
    }

    /**
     * The stance mix of a candidate: λ × softmax best response to the model + (1 − λ) × the
     * equilibrium of its stance game, where λ grows with the revealed evidence.
     */
    static double[] stanceMix(CpuDuelView view, DuelPlanner.Scored scored, PersonalityProfile profile, Budget budget,
                              CharacterCard fighter, SourceDefinition magic) {
        ActionTable table = scored.table();
        double[][] payoff = new double[3][3];
        boolean[] legal = new boolean[3];
        double[] response = new double[3];
        for (Stance stance : Stance.values()) {
            int index = table.indexOf(new OwnAction(fighter, stance, magic));
            if (index < 0) {
                continue;
            }
            legal[stance.ordinal()] = true;
            response[stance.ordinal()] = scored.utility()[index];
            for (int t = 0; t < 3; t++) {
                payoff[stance.ordinal()][t] = table.countByOpponentStance[index][t] > 0
                        ? table.winByOpponentStance[index][t] : table.winRate[index];
            }
        }
        double[] equilibrium = equilibrium(payoff, legal, budget.equilibriumSteps());
        double best = Double.NEGATIVE_INFINITY;
        for (int s = 0; s < 3; s++) {
            if (legal[s]) {
                best = Math.max(best, response[s]);
            }
        }
        double temperature = 0.03 * profile.temperature();
        double[] responseMix = new double[3];
        for (int s = 0; s < 3; s++) {
            responseMix[s] = legal[s] ? Math.exp((response[s] - best) / temperature) : 0;
        }
        responseMix = Draws.normalized(responseMix);
        double trust = Math.min(0.9, TRUST_BASE + 0.05 * scored.model().tendencies().observations());
        double[] mix = new double[3];
        for (int s = 0; s < 3; s++) {
            mix[s] = legal[s] ? trust * responseMix[s] + (1 - trust) * equilibrium[s] : 0;
        }
        return Draws.normalized(mix);
    }

    /** Fictitious play on the stance game (the opponent minimizes the CPU's win rate), fixed steps. */
    static double[] equilibrium(double[][] payoff, boolean[] legal, int steps) {
        double[] rows = new double[3];
        double[] columns = {1, 1, 1};
        for (int s = 0; s < 3; s++) {
            rows[s] = legal[s] ? 1 : 0;
        }
        for (int step = 0; step < steps; step++) {
            int bestRow = -1;
            double bestValue = Double.NEGATIVE_INFINITY;
            for (int s = 0; s < 3; s++) {
                if (!legal[s]) {
                    continue;
                }
                double value = 0;
                for (int t = 0; t < 3; t++) {
                    value += columns[t] * payoff[s][t];
                }
                if (value > bestValue) {
                    bestValue = value;
                    bestRow = s;
                }
            }
            int bestColumn = 0;
            double lowest = Double.POSITIVE_INFINITY;
            for (int t = 0; t < 3; t++) {
                double value = 0;
                for (int s = 0; s < 3; s++) {
                    value += rows[s] * payoff[s][t];
                }
                if (value < lowest) {
                    lowest = value;
                    bestColumn = t;
                }
            }
            rows[bestRow]++;
            columns[bestColumn]++;
        }
        return Draws.normalized(rows);
    }

    private static OwnAction bestStance(ActionTable table, double[] utility, CharacterCard fighter,
                                        SourceDefinition magic) {
        OwnAction best = null;
        double value = Double.NEGATIVE_INFINITY;
        for (Stance stance : Stance.values()) {
            OwnAction action = new OwnAction(fighter, stance, magic);
            int index = table.indexOf(action);
            if (index >= 0 && utility[index] > value) {
                value = utility[index];
                best = action;
            }
        }
        return Objects.requireNonNull(best, "a shortlisted candidate has a legal stance");
    }

    // ---------------------------------------------------------------- play-out

    /** 1 if the CPU wins the set in this sampled world after committing {@code first}, else 0. */
    static int playOut(CpuDuelView view, OpponentModel model, DuelEvaluator evaluator, OwnAction first,
                       RandomSource world, ActionTable judged) {
        CpuSetState state = view.state();
        OpponentModel.World hidden = model.sampleWorld(world);
        if (hidden.remaining().isEmpty()) {
            return 0;
        }
        PlayerSide seat = state.seat();
        List<CharacterCard> ownLeft = new ArrayList<>(state.ownRemaining());
        List<SourceDefinition> ownMagic = new ArrayList<>(state.ownUnusedMagic());
        List<HistoryEntry> ownHistory = new ArrayList<>(state.ownHistory());
        List<CharacterCard> opponentLeft = new ArrayList<>(hidden.remaining());
        List<SourceDefinition> opponentMagic = new ArrayList<>(hidden.unusedMagic());
        List<HistoryEntry> opponentHistory = new ArrayList<>(state.opponentHistory());
        int ownWins = state.ownWins();
        int opponentWins = state.opponentWins();
        SourceDefinition event = view.event();
        List<SourceDefinition> events = view.knowledge().ruleset().events();
        OwnAction own = first;
        for (int duel = state.duelNumber(); ownWins < 3 && opponentWins < 3; duel++) {
            if (own == null) {
                if (ownLeft.isEmpty() || opponentLeft.isEmpty()) {
                    break;
                }
                own = fastOwn(ownLeft, ownMagic, event, ownWins, opponentWins, world, judged);
            }
            OwnAction opposing = fastOpponent(model, opponentLeft, opponentMagic, event, opponentWins, ownWins, world);
            SideSetup ownSide = evaluator.side(own.fighter(), own.stance(), own.magic(), state.ownRosterFactions(),
                    ownHistory, ownWins);
            SideSetup opponentSide = evaluator.side(opposing.fighter(), opposing.stance(), opposing.magic(),
                    hidden.rosterFactions(), opponentHistory, opponentWins);
            DuelEvaluator.Outcome outcome = evaluator.duel(seat, state.priorityHolder(), event, duel, ownSide,
                    opponentSide, Draws.seed(world));
            ownLeft.remove(own.fighter());
            ownMagic.remove(own.magic());
            opponentLeft.remove(opposing.fighter());
            opponentMagic.remove(opposing.magic());
            ownHistory.add(new HistoryEntry(own.fighter().faction(), own.stance(),
                    outcome.won() ? DuelResult.WON : DuelResult.LOST));
            opponentHistory.add(new HistoryEntry(opposing.fighter().faction(), opposing.stance(),
                    outcome.won() ? DuelResult.LOST : DuelResult.WON));
            if (outcome.won()) {
                ownWins++;
            } else {
                opponentWins++;
            }
            if (events.size() > 2) {
                SourceDefinition previous = event;
                List<SourceDefinition> eligible = new ArrayList<>(events.stream()
                        .filter(e -> !e.id().equals(previous.id())).toList());
                SourceDefinition a = eligible.remove(world.nextInt(eligible.size()));
                SourceDefinition b = eligible.get(world.nextInt(eligible.size()));
                event = world.nextInt(2) == 0 ? a : b;
            }
            own = null;
        }
        return ownWins >= 3 ? 1 : 0;
    }

    /**
     * The CPU's own later choices in a play-out: its fighters as Hard judged them for this duel (their
     * best win rate and stance), with noise, because later events and opponents differ.
     */
    private static OwnAction fastOwn(List<CharacterCard> left, List<SourceDefinition> magic, SourceDefinition event,
                                     int ownWins, int opponentWins, RandomSource random, ActionTable judged) {
        CharacterCard fighter = left.get(0);
        double best = Double.NEGATIVE_INFINITY;
        for (CharacterCard card : left) {
            double value = judged.best(card, null) + 0.15 * Draws.unit(random);
            if (value > best) {
                best = value;
                fighter = card;
            }
        }
        Stance stance = Draws.unit(random) < 0.7 ? bestJudgedStance(judged, fighter)
                : Stance.values()[random.nextInt(3)];
        return new OwnAction(fighter, stance, fastMagic(fighter, stance, magic, left.size(), event,
                ownWins == 2 || opponentWins == 2, random));
    }

    private static Stance bestJudgedStance(ActionTable judged, CharacterCard fighter) {
        Stance best = Strength.strongestStance(fighter);
        double value = -1;
        for (Stance stance : Stance.values()) {
            int index = judged.indexOf(new OwnAction(fighter, stance, null));
            if (index >= 0 && judged.winRate[index] > value) {
                value = judged.winRate[index];
                best = stance;
            }
        }
        return best;
    }

    private static OwnAction fastOpponent(OpponentModel model, List<CharacterCard> left, List<SourceDefinition> magic,
                                          SourceDefinition event, int ownWins, int opponentWins, RandomSource random) {
        double[] weights = new double[left.size()];
        for (int i = 0; i < left.size(); i++) {
            weights[i] = Math.exp(0.15 * Strength.proxy(left.get(i)));
        }
        CharacterCard fighter = left.get(Draws.weighted(weights, random));
        Stance stance = Stance.values()[Draws.weighted(model.stanceDistribution(fighter), random)];
        return new OwnAction(fighter, stance, fastMagic(fighter, stance, magic, left.size(), event,
                ownWins == 2 || opponentWins == 2, random));
    }

    private static SourceDefinition fastMagic(CharacterCard fighter, Stance stance, List<SourceDefinition> magic,
                                              int fightersLeft, SourceDefinition event, boolean decisive,
                                              RandomSource random) {
        if (magic.isEmpty()) {
            return null;
        }
        boolean use = decisive || magic.size() >= fightersLeft || Draws.unit(random) < 0.3;
        if (!use) {
            return null;
        }
        for (SourceDefinition card : magic) {
            if (DuelEngineV3.magicUsableBy(card, fighter.faction())
                    && !MagicSuppressionCheck.certainlySuppressed(event, card, fighter, stance)) {
                return card;
            }
        }
        return null;
    }
}
