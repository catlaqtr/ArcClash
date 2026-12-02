package com.arcclash.backend.game.cpu;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.DuelEngine;
import com.arcclash.backend.game.duel.DuelSide;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.effect.DirectPowerModifier;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.StatModifier;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.effect.PrintedEffect;
import com.arcclash.backend.game.effect.EffectTarget;
import com.arcclash.backend.game.random.RandomSource;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Simple rule-based CPU with weighted randomness (difficulty "weighted-v1", all weights
 * PROVISIONAL). Every option gets a heuristic score; the choice is sampled with softmax
 * weights, so better options are likelier without the CPU being predictable.
 *
 * <ul>
 *     <li><b>Draft:</b> stat total plus half the peak stat.</li>
 *     <li><b>Magic:</b> expected gain across the CPU's roster; buffs to a fighter's best stat count
 *         twice, opponent debuffs are weighted by the 1-in-3 chance of hitting the doubled stat.</li>
 *     <li><b>Event:</b> average best-stance gain for the CPU's remaining fighters minus the average for
 *         the opponent's publicly possible fighters.</li>
 *     <li><b>Duel:</b> the CPU's own Duel Power for each fighter/stance/magic option (computed with the
 *         real {@link DuelEngine}), plus the expected counter-bonus swing against the opponent's
 *         revealed stance tendencies (Laplace-smoothed), minus a small cost for spending magic.</li>
 * </ul>
 */
public final class WeightedCpuStrategy implements CpuStrategy {
    public static final String ID = "weighted-v1";

    private static final double DRAFT_TEMPERATURE = 1.0;
    private static final double MAGIC_TEMPERATURE = 1.0;
    private static final double EVENT_TEMPERATURE = 1.0;
    private static final double DUEL_TEMPERATURE = 2.0;
    private static final double MAGIC_RESERVE_COST = 2.5;
    private static final int WEIGHT_SCALE = 10_000;

    /** Neutral evaluation opponent: zero stats and no real faction, so it never alters own power. */
    private static final CharacterDefinition EVALUATION_OPPONENT = new CharacterDefinition(
            "cpu-evaluation-opponent", "Evaluation opponent", new CharacterStats(0, 0, 0), Set.of("None"));

    private final RandomSource random;

    public WeightedCpuStrategy(RandomSource random) {
        this.random = Objects.requireNonNull(random, "random");
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public CharacterDefinition chooseDraftPick(CpuDraftContext context) {
        List<CharacterDefinition> offer = context.offer();
        double[] scores = new double[offer.size()];
        for (int i = 0; i < offer.size(); i++) {
            CharacterStats stats = offer.get(i).getStats();
            scores[i] = stats.total() + 0.5 * peak(stats);
        }
        return offer.get(sample(scores, DRAFT_TEMPERATURE));
    }

    @Override
    public List<MagicCardDefinition> chooseMagic(CpuMagicContext context) {
        List<MagicCardDefinition> remaining = new ArrayList<>(context.magicDeck());
        List<MagicCardDefinition> chosen = new ArrayList<>();
        while (chosen.size() < 2) {
            double[] scores = new double[remaining.size()];
            for (int i = 0; i < remaining.size(); i++) {
                scores[i] = magicValue(remaining.get(i), context.roster());
            }
            chosen.add(remaining.remove(sample(scores, MAGIC_TEMPERATURE)));
        }
        return List.copyOf(chosen);
    }

    @Override
    public BattlefieldEventDefinition chooseEvent(CpuEventContext context) {
        List<BattlefieldEventDefinition> options = context.options();
        double[] scores = new double[options.size()];
        for (int i = 0; i < options.size(); i++) {
            BattlefieldEventDefinition event = options.get(i);
            double own = averageEventGain(event, context.ownAvailableFighters());
            double opponent = context.opponentCandidateFighters().isEmpty()
                    ? 0 : averageEventGain(event, context.opponentCandidateFighters());
            scores[i] = own - opponent;
        }
        return options.get(sample(scores, EVENT_TEMPERATURE));
    }

    @Override
    public CpuDuelDecision chooseDuel(CpuDuelContext context) {
        DuelEngine engine = new DuelEngine(context.rules());
        Map<Stance, Double> opponentStance = opponentStanceProbabilities(context.opponentRevealedActions());
        List<MagicCardDefinition> magicOptions = new ArrayList<>();
        magicOptions.add(null);
        magicOptions.addAll(context.ownAvailableMagic());

        List<CpuDuelDecision> options = new ArrayList<>();
        List<Double> scores = new ArrayList<>();
        for (CharacterDefinition fighter : context.ownAvailableFighters()) {
            List<DuelEffect> eventEffects = eventEffectsOn(context.activeEvent(), fighter);
            for (MagicCardDefinition magic : magicOptions) {
                List<DuelEffect> ownEffects = new ArrayList<>(eventEffects);
                double opponentDebuff = 0;
                if (magic != null) {
                    ownEffects.addAll(selfEffects(magic));
                    opponentDebuff = opponentDebuffValue(magic, opponentStance);
                }
                for (Stance stance : Stance.values()) {
                    double score = ownPower(engine, fighter, stance, ownEffects)
                            + opponentDebuff
                            + expectedCounterSwing(stance, opponentStance, context.rules().counterBonus())
                            - (magic == null ? 0 : MAGIC_RESERVE_COST);
                    options.add(new CpuDuelDecision(fighter, stance, magic));
                    scores.add(score);
                }
            }
        }
        double[] scoreArray = scores.stream().mapToDouble(Double::doubleValue).toArray();
        return options.get(sample(scoreArray, DUEL_TEMPERATURE));
    }

    // --- evaluation helpers -------------------------------------------------------------------

    private static int peak(CharacterStats stats) {
        return Math.max(stats.getAttack(), Math.max(stats.getDefense(), stats.getSpeed()));
    }

    private static Stat bestStat(CharacterStats stats) {
        Stat best = Stat.ATTACK;
        for (Stat stat : Stat.values()) {
            if (stats.get(stat) > stats.get(best)) {
                best = stat;
            }
        }
        return best;
    }

    private static double magicValue(MagicCardDefinition card, List<CharacterDefinition> roster) {
        double total = 0;
        for (CharacterDefinition fighter : roster) {
            for (PrintedEffect effect : card.getEffects()) {
                total += switch (effect) {
                    case PrintedEffect.StatChange change when change.target() == EffectTarget.SELF ->
                            change.amount() * (bestStat(fighter.getStats()) == change.stat() ? 2.0 : 1.0);
                    case PrintedEffect.StatChange change -> -change.amount() * (1.0 + 1.0 / 3.0);
                    case PrintedEffect.PowerChange change when change.target() == EffectTarget.SELF -> change.amount();
                    case PrintedEffect.PowerChange change -> -change.amount();
                };
            }
        }
        return roster.isEmpty() ? 0 : total / roster.size();
    }

    /** Average improvement of each fighter's best-stance power under the event. */
    private static double averageEventGain(BattlefieldEventDefinition event, List<CharacterDefinition> fighters) {
        DuelEngine engine = new DuelEngine();
        double total = 0;
        for (CharacterDefinition fighter : fighters) {
            total += bestPower(engine, fighter, eventEffectsOn(event, fighter)) - bestPower(engine, fighter, List.of());
        }
        return total / fighters.size();
    }

    /** The event's effects on {@code fighter}, evaluated as player one against a neutral opponent. */
    private static List<DuelEffect> eventEffectsOn(BattlefieldEventDefinition event, CharacterDefinition fighter) {
        return event.effectsFor(fighter, EVALUATION_OPPONENT).stream()
                .filter(effect -> effect.target() == PlayerSide.PLAYER_ONE)
                .toList();
    }

    /** The card's effects that land on the caster's own fighter, evaluated as player one. */
    private static List<DuelEffect> selfEffects(MagicCardDefinition card) {
        return card.effectsFor(PlayerSide.PLAYER_ONE).stream()
                .filter(effect -> effect.target() == PlayerSide.PLAYER_ONE)
                .toList();
    }

    private static double opponentDebuffValue(MagicCardDefinition card, Map<Stance, Double> opponentStance) {
        double value = 0;
        for (DuelEffect effect : card.effectsFor(PlayerSide.PLAYER_ONE)) {
            if (effect.target() != PlayerSide.PLAYER_TWO) {
                continue;
            }
            if (effect instanceof StatModifier modifier) {
                double doubled = 0;
                for (Stance stance : Stance.values()) {
                    if (stance.matchingStat() == modifier.stat()) {
                        doubled += opponentStance.get(stance);
                    }
                }
                value += -modifier.amount() * (1.0 + doubled);
            } else if (effect instanceof DirectPowerModifier modifier) {
                value += -modifier.amount();
            }
        }
        return value;
    }

    private static double ownPower(DuelEngine engine, CharacterDefinition fighter, Stance stance, List<DuelEffect> effects) {
        // Mirror stance against a neutral opponent: no counter bonus, so this is the fighter's own power.
        return engine.resolve(new DuelSide(fighter, stance), new DuelSide(EVALUATION_OPPONENT, stance), effects,
                PlayerSide.PLAYER_ONE).playerOne().finalPower();
    }

    private static double bestPower(DuelEngine engine, CharacterDefinition fighter, List<DuelEffect> effects) {
        double best = Double.NEGATIVE_INFINITY;
        for (Stance stance : Stance.values()) {
            best = Math.max(best, ownPower(engine, fighter, stance, effects));
        }
        return best;
    }

    /** Laplace-smoothed frequencies of the opponent's revealed stances this set. */
    private static Map<Stance, Double> opponentStanceProbabilities(List<RevealedAction> revealed) {
        Map<Stance, Double> probabilities = new EnumMap<>(Stance.class);
        for (Stance stance : Stance.values()) {
            long count = revealed.stream().filter(action -> action.stance() == stance).count();
            probabilities.put(stance, (count + 1.0) / (revealed.size() + Stance.values().length));
        }
        return probabilities;
    }

    private static double expectedCounterSwing(Stance own, Map<Stance, Double> opponentStance, int counterBonus) {
        double swing = 0;
        for (Stance theirs : Stance.values()) {
            if (own.counters(theirs)) {
                swing += counterBonus * opponentStance.get(theirs);
            } else if (theirs.counters(own)) {
                swing -= counterBonus * opponentStance.get(theirs);
            }
        }
        return swing;
    }

    /** Softmax sampling over scores using integer weights from the injected random source. */
    private int sample(double[] scores, double temperature) {
        double max = Double.NEGATIVE_INFINITY;
        for (double score : scores) {
            max = Math.max(max, score);
        }
        int[] weights = new int[scores.length];
        int total = 0;
        for (int i = 0; i < scores.length; i++) {
            weights[i] = Math.max(1, (int) Math.round(Math.exp((scores[i] - max) / temperature) * WEIGHT_SCALE));
            total += weights[i];
        }
        int pick = random.nextInt(total);
        for (int i = 0; i < weights.length; i++) {
            pick -= weights[i];
            if (pick < 0) {
                return i;
            }
        }
        return weights.length - 1;
    }
}
