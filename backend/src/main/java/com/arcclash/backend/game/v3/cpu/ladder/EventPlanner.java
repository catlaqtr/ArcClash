package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.model.SourceDefinition;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * The previous loser's choice of the next event, by difficulty: each offered event is judged by how
 * well its own remaining fighters fare under it, against the opponents the difficulty can imagine.
 */
final class EventPlanner {

    private EventPlanner() {
    }

    static SourceDefinition choose(CpuDifficulty difficulty, CpuEventView view, PersonalityProfile profile,
                                   DuelEvaluator evaluator, Budget budget, RandomSource random) {
        List<SourceDefinition> offered = view.offered();
        if (difficulty == CpuDifficulty.BEGINNER || offered.size() == 1) {
            return Draws.any(offered, random);
        }
        double[] utility = new double[offered.size()];
        for (int e = 0; e < offered.size(); e++) {
            CpuDuelView duel = new CpuDuelView(view.knowledge(), view.state(), offered.get(e));
            utility[e] = switch (difficulty) {
                case EASY -> easyValue(duel, evaluator, random);
                case NORMAL -> normalValue(duel, evaluator, budget, random);
                default -> hardValue(duel, profile, evaluator, budget, random);
            } + (difficulty == CpuDifficulty.EASY ? 0 : ContentTraits.eventTilt(offered.get(e), profile));
        }
        double temperature = difficulty == CpuDifficulty.EASY ? 0.2
                : Budget.temperature(difficulty) * profile.temperature();
        return offered.get(Draws.softmax(utility, temperature, random));
    }

    /** Easy: the best own Duel Power of a remaining fighter under the event, against nobody. */
    private static double easyValue(CpuDuelView view, DuelEvaluator evaluator, RandomSource random) {
        long seed = Draws.seed(random);
        double best = 0;
        for (CharacterCard fighter : view.state().ownRemaining()) {
            for (Stance stance : Stance.values()) {
                SideSetup own = evaluator.ownSide(view.state(), new OwnAction(fighter, stance, null));
                best = Math.max(best, evaluator.duel(view.state(), view.event(), view.state().duelNumber(), own,
                        DuelEvaluator.neutral(stance), seed).ownPower());
            }
        }
        return best;
    }

    private static List<OwnAction> plainActions(CpuDuelView view) {
        List<OwnAction> actions = new ArrayList<>();
        for (CharacterCard fighter : view.state().ownRemaining()) {
            for (Stance stance : Stance.values()) {
                actions.add(new OwnAction(fighter, stance, null));
            }
        }
        return actions;
    }

    /** Normal: the best win rate of an own fighter against the most plausible public opponents. */
    private static double normalValue(CpuDuelView view, DuelEvaluator evaluator, Budget budget, RandomSource random) {
        CpuSetState state = view.state();
        OpponentModel model = OpponentModel.build(view.knowledge(), state, 1.0);
        List<ActionTable.Opponent> opponents = new ArrayList<>();
        for (CharacterCard fighter : model.representatives(Math.max(2, budget.representatives() / 2))) {
            for (Stance stance : Stance.values()) {
                opponents.add(new ActionTable.Opponent(evaluator.side(fighter, stance, null, model.simpleRoster(fighter),
                        state.opponentHistory(), state.opponentWins()), Draws.seed(random)));
            }
        }
        ActionTable table = ActionTable.evaluate(evaluator, view, plainActions(view), opponents);
        return Arrays.stream(table.winRate).max().orElse(0);
    }

    /**
     * Hard and Expert: own fighters against the modelled opponents under the event; the best and the
     * second-best fighter count, because the event lasts one duel but the roster must last the set.
     */
    private static double hardValue(CpuDuelView view, PersonalityProfile profile, DuelEvaluator evaluator,
                                    Budget budget, RandomSource random) {
        OpponentModel model = OpponentModel.build(view.knowledge(), view.state(), profile.predictionTrust());
        List<ActionTable.Opponent> opponents = DuelPlanner.modelledOpponents(view, model, evaluator,
                budget.eventSamples() / 2, random);
        ActionTable table = ActionTable.evaluate(evaluator, view, plainActions(view), opponents);
        List<Double> perFighter = new ArrayList<>();
        for (CharacterCard fighter : view.state().ownRemaining()) {
            perFighter.add(table.best(fighter, null));
        }
        perFighter.sort((a, b) -> Double.compare(b, a));
        double best = perFighter.get(0);
        double second = perFighter.size() > 1 ? perFighter.get(1) : best;
        return 0.7 * best + 0.3 * second;
    }
}
