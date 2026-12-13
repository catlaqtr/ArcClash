package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.synergy.SynergyEngine;
import com.arcclash.backend.game.v3.synergy.SynergySelection;

import java.util.ArrayList;
import java.util.List;

/**
 * The duel commitment of Beginner to Hard (expansion specification 12.2). Expert builds on Hard in
 * {@link Lookahead}.
 */
final class DuelPlanner {

    /** Hard's scored actions, kept for Expert. */
    record Scored(ActionTable table, double[] utility, OpponentModel model) {
    }

    private DuelPlanner() {
    }


    // ---------------------------------------------------------------- Beginner

    /** A weighted-random fighter, a fitting stance more often than not, magic now and then. */
    static CpuCommitment beginner(CpuDuelView view, PersonalityProfile profile, RandomSource random) {
        List<CharacterCard> remaining = view.state().ownRemaining();
        double[] weights = new double[remaining.size()];
        double best = remaining.stream().mapToDouble(Strength::proxy).max().orElse(0);
        for (int i = 0; i < remaining.size(); i++) {
            weights[i] = Math.exp(0.15 * (Strength.proxy(remaining.get(i)) - best));
        }
        CharacterCard fighter = remaining.get(Draws.weighted(weights, random));
        Stance stance;
        double[] stanceWeights = new double[3];
        for (Stance s : Stance.values()) {
            stanceWeights[s.ordinal()] = 1.0 + 4.0 * Math.max(0, profile.stanceBias(s));
        }
        stance = Draws.unit(random) < 0.6 ? Strength.strongestStance(fighter)
                : Stance.values()[Draws.weighted(stanceWeights, random)];
        List<SourceDefinition> usable = ActionSpace.usableMagic(view, fighter, stance);
        SourceDefinition magic = null;
        if (!usable.isEmpty() && Draws.unit(random) < 0.2 + Math.max(0, profile.magicEagerness())) {
            magic = Draws.any(usable, random);
        }
        return new CpuCommitment(fighter, stance, magic);
    }

    // ---------------------------------------------------------------- Easy

    /** Its own Duel Power against a neutral opponent (no counter either way); magic whenever it adds power. */
    static CpuCommitment easy(CpuDuelView view, PersonalityProfile profile, DuelEvaluator evaluator,
                              RandomSource random) {
        List<OwnAction> actions = ActionSpace.legal(view);
        double[] utility = new double[actions.size()];
        long seed = Draws.seed(random);
        CpuSetState state = view.state();
        for (int i = 0; i < actions.size(); i++) {
            OwnAction action = actions.get(i);
            SideSetup own = evaluator.ownSide(state, action);
            int power = evaluator.duel(state, view.event(), state.duelNumber(), own,
                    DuelEvaluator.neutral(action.stance()), seed).ownPower();
            utility[i] = power + 10 * profile.stanceBias(action.stance());
        }
        // Magic only when it adds at least a point over the same fighter and stance without it.
        for (int i = 0; i < actions.size(); i++) {
            OwnAction action = actions.get(i);
            if (action.magic() != null) {
                int plain = actions.indexOf(new OwnAction(action.fighter(), action.stance(), null));
                if (utility[i] < utility[plain] + 1) {
                    utility[i] = Double.NEGATIVE_INFINITY;
                }
            }
        }
        return actions.get(Draws.softmax(utility, Budget.temperature(CpuDifficulty.EASY) * 100, random)).commitment();
    }

    // ---------------------------------------------------------------- Normal

    /**
     * Every legal action against the most plausible public opponent fighters in each stance, with the
     * real engine; next-duel battle order; magic held unless it clearly helps or the set is on the line.
     */
    static CpuCommitment normal(CpuDuelView view, PersonalityProfile profile, DuelEvaluator evaluator, Budget budget,
                                RandomSource random) {
        CpuSetState state = view.state();
        OpponentModel model = OpponentModel.build(view.knowledge(), state, 1.0);
        List<ActionTable.Opponent> opponents = new ArrayList<>();
        for (CharacterCard fighter : model.representatives(budget.representatives())) {
            for (Stance stance : Stance.values()) {
                opponents.add(new ActionTable.Opponent(evaluator.side(fighter, stance, null, model.simpleRoster(fighter),
                        state.opponentHistory(), state.opponentWins()), Draws.seed(random)));
            }
        }
        List<OwnAction> actions = ActionSpace.legal(view);
        ActionTable table = ActionTable.evaluate(evaluator, view, actions, opponents);
        double[] utility = new double[actions.size()];
        boolean setOnTheLine = state.opponentWins() == 2 || state.ownWins() == 2;
        boolean spareMagic = state.ownUnusedMagic().size() >= state.ownRemaining().size();
        for (int i = 0; i < actions.size(); i++) {
            OwnAction action = actions.get(i);
            double u = table.winRate[i] + 0.004 * table.meanMargin[i] + profile.stanceBias(action.stance());
            u += 0.02 * profile.synergyWeight() * orderValue(view, action.fighter(), action.stance());
            if (action.magic() != null) {
                double gain = table.winRate[i] - table.withoutMagic(i);
                if (!setOnTheLine && !spareMagic && gain < 0.12) {
                    u -= 0.06 - profile.magicEagerness();
                }
                u += 0.02 * (ContentTraits.magicAffinity(action.magic(), profile) - 1);
            }
            utility[i] = u;
        }
        double temperature = Budget.temperature(CpuDifficulty.NORMAL) * profile.temperature();
        return actions.get(Draws.softmax(utility, temperature, random)).commitment();
    }

    // ---------------------------------------------------------------- Hard

    /**
     * The opponent sides Hard tests against: the most plausible public opponent fighters (weighted by
     * the evidence of revealed factions), each in every stance weighted by the opponent's revealed
     * stance tendencies, around a roster drawn from the public model.
     */
    static List<ActionTable.Opponent> modelledOpponents(CpuDuelView view, OpponentModel model, DuelEvaluator evaluator,
                                                        int count, RandomSource random) {
        return modelledOpponents(view, model, evaluator, count, 0, 0.0, random);
    }

    /**
     * The modelled opponents, optionally (Expert) with the magic the opponent may commit and with
     * fighter weights that follow each fighter's own best Duel Power under the public event.
     *
     * @param magicSamples per fighter and stance, this many public magic cards its fighter could use
     *                     share the opponent's public chance of committing magic ({@link
     *                     OpponentModel#magicChance()}); the rest of the weight carries no magic
     * @param eventFocus   0 for plausibility only; otherwise each fighter's weight is multiplied by
     *                     exp(eventFocus × (its best power against a neutral side − the mean))
     */
    static List<ActionTable.Opponent> modelledOpponents(CpuDuelView view, OpponentModel model, DuelEvaluator evaluator,
                                                        int count, int magicSamples, double eventFocus,
                                                        RandomSource random) {
        CpuSetState state = view.state();
        List<CharacterCard> fighters = model.representatives(count);
        double[] weights = model.weightsOf(fighters);
        if (eventFocus > 0 && !fighters.isEmpty()) {
            double[] power = new double[fighters.size()];
            double mean = 0;
            for (int i = 0; i < fighters.size(); i++) {
                power[i] = ownBestPower(view, evaluator, fighters.get(i), model.simpleRoster(fighters.get(i)));
                mean += power[i];
            }
            mean /= fighters.size();
            for (int i = 0; i < fighters.size(); i++) {
                weights[i] *= Math.exp(eventFocus * (power[i] - mean));
            }
            weights = Draws.normalized(weights);
        }
        double magicChance = magicSamples > 0 ? model.magicChance() : 0;
        List<ActionTable.Opponent> opponents = new ArrayList<>();
        for (int i = 0; i < fighters.size(); i++) {
            CharacterCard fighter = fighters.get(i);
            double[] stances = model.stanceDistribution(fighter);
            List<String> roster = model.simpleRoster(fighter);
            long seed = Draws.seed(random);
            for (Stance stance : Stance.values()) {
                double weight = weights[i] * stances[stance.ordinal()];
                double plain = weight * (1 - magicChance);
                for (int k = 0; k < magicSamples && magicChance > 0; k++) {
                    SourceDefinition magic = model.sampleMagic(fighter, stance, view.event(), random);
                    double share = weight * magicChance / magicSamples;
                    if (magic == null) {
                        plain += share;
                    } else {
                        opponents.add(new ActionTable.Opponent(evaluator.side(fighter, stance, magic, roster,
                                state.opponentHistory(), state.opponentWins()), seed, share));
                    }
                }
                opponents.add(new ActionTable.Opponent(evaluator.side(fighter, stance, null, roster,
                        state.opponentHistory(), state.opponentWins()), seed, plain));
            }
        }
        return opponents;
    }

    /** A hypothetical opponent fighter's best own Duel Power under the public event, against a neutral side. */
    private static double ownBestPower(CpuDuelView view, DuelEvaluator evaluator, CharacterCard fighter,
                                       List<String> roster) {
        CpuSetState state = view.state();
        double best = Double.NEGATIVE_INFINITY;
        for (Stance stance : Stance.values()) {
            SideSetup side = evaluator.side(fighter, stance, null, roster, state.opponentHistory(),
                    state.opponentWins());
            // Seat the hypothetical fighter on the opponent's side; its power is the negative of the CPU side's margin.
            DuelEvaluator.Outcome outcome = evaluator.duel(state, view.event(), state.duelNumber(),
                    DuelEvaluator.neutral(Stance.ATTACK), side, 0L);
            best = Math.max(best, outcome.ownPower() - outcome.margin());
        }
        return best;
    }

    /**
     * Win probability against the modelled opponents; pair and chain planning; magic held unless it
     * clearly helps or the set is on the line; the personality's tilts.
     */
    static Scored hardScores(CpuDuelView view, PersonalityProfile profile, DuelEvaluator evaluator, Budget budget,
                             RandomSource random) {
        return hardScores(view, profile, evaluator, budget.modelled(), random);
    }

    /** Hard's scoring against the {@code modelled} most plausible opponent fighters (Expert models more). */
    static Scored hardScores(CpuDuelView view, PersonalityProfile profile, DuelEvaluator evaluator, int modelled,
                             RandomSource random) {
        return hardScores(view, profile, evaluator, modelled, 0, 0.0, random);
    }

    /** Hard's scoring with Expert's optional opponent magic and event focus. */
    static Scored hardScores(CpuDuelView view, PersonalityProfile profile, DuelEvaluator evaluator, int modelled,
                             int opponentMagic, double eventFocus, RandomSource random) {
        CpuSetState state = view.state();
        OpponentModel model = OpponentModel.build(view.knowledge(), state, profile.predictionTrust());
        List<ActionTable.Opponent> opponents = modelledOpponents(view, model, evaluator, modelled, opponentMagic,
                eventFocus, random);
        List<OwnAction> actions = ActionSpace.legal(view);
        ActionTable table = ActionTable.evaluate(evaluator, view, actions, opponents);

        List<CharacterCard> remaining = state.ownRemaining();
        double[] bestPlain = new double[remaining.size()];
        double meanBest = 0;
        for (int f = 0; f < remaining.size(); f++) {
            bestPlain[f] = table.best(remaining.get(f), null);
            meanBest += bestPlain[f];
        }
        meanBest /= remaining.size();
        boolean mustWinNow = state.opponentWins() == 2;
        boolean closing = state.ownWins() == 2;
        boolean spareMagic = state.ownUnusedMagic().size() >= remaining.size();
        double keepWeight = mustWinNow ? 0.0 : 0.25;

        double[] utility = new double[actions.size()];
        for (int i = 0; i < actions.size(); i++) {
            OwnAction action = actions.get(i);
            int f = remaining.indexOf(action.fighter());
            double u = table.winRate[i] + 0.004 * table.meanMargin[i] + 0.004 * profile.risk() * table.marginSpread[i];
            u += profile.stanceBias(action.stance());
            u += 0.03 * profile.synergyWeight() * orderValue(view, action.fighter(), action.stance());
            if (remaining.size() > 1) {
                double future = (meanBest * remaining.size() - bestPlain[f]) / (remaining.size() - 1);
                u += keepWeight * future;
            }
            u += profile.earlyStrength() * (bestPlain[f] - meanBest);
            if (action.magic() != null) {
                double gainNow = table.winRate[i] - table.withoutMagic(i);
                if (!mustWinNow && !closing && !spareMagic && gainNow < 0.12) {
                    u -= 0.06 - profile.magicEagerness();
                }
                u += 0.02 * (ContentTraits.magicAffinity(action.magic(), profile) - 1);
            }
            utility[i] = u;
        }
        return new Scored(table, utility, model);
    }

    static CpuCommitment hard(CpuDuelView view, PersonalityProfile profile, DuelEvaluator evaluator, Budget budget,
                              RandomSource random) {
        Scored scored = hardScores(view, profile, evaluator, budget, random);
        double temperature = Budget.temperature(CpuDifficulty.HARD) * profile.temperature();
        return scored.table().actions.get(Draws.softmax(scored.utility(), temperature, random)).commitment();
    }

    // ---------------------------------------------------------------- shared

    /**
     * Battle-order value of fielding {@code fighter} now: 2 if a remaining fighter could then complete a
     * chain, 1 for a pair, 0 otherwise. Read from the synergy rules with this fighter appended to the
     * own history (pairs follow the previous fighter whatever its result).
     */
    static double orderValue(CpuDuelView view, CharacterCard fighter, Stance stance) {
        CpuSetState state = view.state();
        if (state.ownHistory().size() >= SynergyEngine.MAXIMUM_HISTORY || state.ownRemaining().size() < 2) {
            return 0;
        }
        List<HistoryEntry> history = new ArrayList<>(state.ownHistory());
        history.add(new HistoryEntry(fighter.faction(), stance, DuelResult.WON));
        double best = 0;
        for (CharacterCard next : state.ownRemaining()) {
            if (next == fighter) {
                continue;
            }
            SynergySelection selection = SynergyEngine.select(view.knowledge().catalog(), state.ownRosterFactions(),
                    history, next.faction());
            if (selection.chainApplies()) {
                best = Math.max(best, 2);
            } else if (selection.battleOrder().isPresent()) {
                best = Math.max(best, 1);
            }
        }
        return best;
    }
}
