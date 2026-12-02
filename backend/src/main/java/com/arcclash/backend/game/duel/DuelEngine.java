package com.arcclash.backend.game.duel;

import com.arcclash.backend.game.effect.CounterBonusCancel;
import com.arcclash.backend.game.effect.DirectPowerModifier;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.ForcedStance;
import com.arcclash.backend.game.effect.NegationReason;
import com.arcclash.backend.game.effect.Protection;
import com.arcclash.backend.game.effect.RandomStanceChange;
import com.arcclash.backend.game.effect.StatModifier;
import com.arcclash.backend.game.effect.StatSwap;
import com.arcclash.backend.game.random.RandomSource;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Pure, deterministic Duel Engine. Resolves one duel from both revealed commitments, the
 * effects that apply to them, the current tie-priority holder and, for random effects only, an
 * injected random source.
 *
 * <p>Formula (LOCKED, design section 4.3): Final Duel Power = final ATK + final DEF + final SPD
 * + the final stat matching the final stance again + stance-counter bonus + explicit direct
 * Duel Power modifiers. Higher power wins; ties go to higher final SPD, then to the priority
 * marker holder (PROVISIONAL tie rule).
 *
 * <p><b>Resolution phases</b> (timing contract v2, design section 5.5):
 * <ol>
 *     <li>Reveal both fighters and their submitted stances.</li>
 *     <li><b>Protection:</b> protections are raised before anything applies. Each one negates the
 *         first eligible harmful effect (in resolution order) aimed at its fighter: one atomic
 *         effect, never a whole source (decision D6).</li>
 *     <li><b>Additive stat modifiers</b>, summed per stat.</li>
 *     <li><b>Floor:</b> each summed stat is floored at 0, once (decision D3).</li>
 *     <li><b>Transformations:</b> stat swaps on the current, floored values (decision D8).</li>
 *     <li><b>Stance changes:</b> forced or random; a random change picks one of the two stances other
 *         than the current one with the injected random source (decision D7).</li>
 *     <li><b>Counter-rule changes:</b> counter-bonus cancellation.</li>
 *     <li><b>Power:</b> base power with the final stance, the counter bonus on both final stances
 *         (unless cancelled), then direct Duel Power modifiers.</li>
 *     <li>Compare and declare exactly one winner.</li>
 * </ol>
 *
 * <p><b>Deterministic order</b> (independent of the input list order): effects are sorted by
 * phase, source type (roster synergy, battle-order synergy, battlefield event, character ability,
 * magic), controller (neutral, player one, player two) and source id. Effects of one source keep
 * their printed order (stable sort), which is part of the source's definition. Every applied or
 * negated effect is logged.
 *
 * <p>Catalog definitions are never modified; every value is derived into new immutable objects.
 */
public final class DuelEngine {

    /** Resolution phases in application order. */
    enum Phase {
        PROTECTION, STAT, TRANSFORMATION, STANCE, COUNTER_RULE, POWER
    }

    /** Fails a resolution that tries to roll a random outcome without a random source. */
    private static final RandomSource NO_RANDOMNESS = bound -> {
        throw new IllegalStateException("this resolution has a random effect but no random source");
    };

    static final Comparator<DuelEffect> RESOLUTION_ORDER = Comparator
            .comparing(DuelEngine::phaseOf)
            .thenComparing(effect -> effect.source().type())
            .thenComparingInt(effect -> controllerRank(effect.source().controller()))
            .thenComparing(effect -> effect.source().id());

    private final DuelRules rules;

    public DuelEngine() {
        this(DuelRules.PROTOTYPE);
    }

    public DuelEngine(DuelRules rules) {
        this.rules = Objects.requireNonNull(rules, "rules");
    }

    public DuelRules rules() {
        return rules;
    }

    static Phase phaseOf(DuelEffect effect) {
        return switch (effect) {
            case Protection ignored -> Phase.PROTECTION;
            case StatModifier ignored -> Phase.STAT;
            case StatSwap ignored -> Phase.TRANSFORMATION;
            case ForcedStance ignored -> Phase.STANCE;
            case RandomStanceChange ignored -> Phase.STANCE;
            case CounterBonusCancel ignored -> Phase.COUNTER_RULE;
            case DirectPowerModifier ignored -> Phase.POWER;
        };
    }

    private static int controllerRank(PlayerSide controller) {
        return controller == null ? 0 : controller == PlayerSide.PLAYER_ONE ? 1 : 2;
    }

    /** Resolves a duel whose effects involve no randomness. */
    public DuelResolution resolve(DuelSide playerOne, DuelSide playerTwo, List<DuelEffect> effects,
                                  PlayerSide priorityHolder) {
        return resolve(playerOne, playerTwo, effects, priorityHolder, NO_RANDOMNESS);
    }

    public DuelResolution resolve(DuelSide playerOne, DuelSide playerTwo, List<DuelEffect> effects,
                                  PlayerSide priorityHolder, RandomSource random) {
        Objects.requireNonNull(playerOne, "playerOne");
        Objects.requireNonNull(playerTwo, "playerTwo");
        Objects.requireNonNull(effects, "effects");
        Objects.requireNonNull(priorityHolder, "priorityHolder");
        Objects.requireNonNull(random, "random");

        List<DuelEffect> ordered = new ArrayList<>(effects.size());
        for (DuelEffect effect : effects) {
            ordered.add(Objects.requireNonNull(effect, "effect"));
        }
        ordered.sort(RESOLUTION_ORDER); // List.sort is stable: one source keeps its printed order
        Map<Phase, List<DuelEffect>> byPhase = new EnumMap<>(Phase.class);
        for (Phase phase : Phase.values()) {
            byPhase.put(phase, new ArrayList<>());
        }
        ordered.forEach(effect -> byPhase.get(phaseOf(effect)).add(effect));
        // Positions in the resolution order: negation is decided per effect, even for equal records.
        Map<DuelEffect, Deque<Integer>> positions = new java.util.IdentityHashMap<>();
        for (int i = 0; i < ordered.size(); i++) {
            positions.computeIfAbsent(ordered.get(i), e -> new ArrayDeque<>()).add(i);
        }

        Map<PlayerSide, SideState> sides = new EnumMap<>(PlayerSide.class);
        sides.put(PlayerSide.PLAYER_ONE, new SideState(PlayerSide.PLAYER_ONE, playerOne));
        sides.put(PlayerSide.PLAYER_TWO, new SideState(PlayerSide.PLAYER_TWO, playerTwo));
        List<DuelStep> steps = new ArrayList<>();

        for (SideState side : sides.values()) {
            steps.add(new DuelStep.FighterRevealed(side.side, side.input.fighter().getId(),
                    side.input.fighter().getStats(), side.input.stance()));
        }

        Protection[] negatedBy = planNegations(ordered, steps);
        Negations negations = new Negations(negatedBy, positions);

        for (DuelEffect effect : byPhase.get(Phase.STAT)) {
            if (negated(effect, negations, steps)) {
                continue;
            }
            StatModifier modifier = (StatModifier) effect;
            SideState target = sides.get(modifier.target());
            int before = target.summed(modifier.stat());
            int after = before + modifier.amount();
            target.summedStats.put(modifier.stat(), after);
            steps.add(new DuelStep.StatModified(target.side, modifier.source(), modifier.stat(),
                    modifier.amount(), before, after));
        }

        for (SideState side : sides.values()) {
            side.finalizeStats(steps);
            side.finalStance = side.input.stance();
        }

        for (DuelEffect effect : byPhase.get(Phase.TRANSFORMATION)) {
            if (negated(effect, negations, steps)) {
                continue;
            }
            StatSwap swap = (StatSwap) effect;
            SideState target = sides.get(swap.target());
            CharacterStats before = target.finalStats;
            target.finalStats = swapped(before, swap.first(), swap.second());
            steps.add(new DuelStep.StatsSwapped(target.side, swap.source(), swap.first(), swap.second(), before,
                    target.finalStats));
        }

        for (DuelEffect effect : byPhase.get(Phase.STANCE)) {
            if (negated(effect, negations, steps)) {
                continue;
            }
            SideState target = sides.get(effect.target());
            Stance from = target.finalStance;
            boolean randomOutcome = effect instanceof RandomStanceChange;
            Stance to = switch (effect) {
                case ForcedStance forced -> forced.stance();
                case RandomStanceChange ignored -> randomOtherStance(from, random);
                default -> throw new IllegalStateException("not a stance effect: " + effect);
            };
            target.finalStance = to;
            steps.add(new DuelStep.StanceChanged(target.side, effect.source(), from, to, randomOutcome));
        }

        for (DuelEffect effect : byPhase.get(Phase.COUNTER_RULE)) {
            if (negated(effect, negations, steps)) {
                continue;
            }
            SideState target = sides.get(effect.target());
            target.counterBonusCancelled = true;
            steps.add(new DuelStep.CounterBonusCancelled(target.side, effect.source()));
        }

        for (SideState side : sides.values()) {
            side.baseTotal = side.finalStats.total();
            side.stanceStatValue = side.finalStats.get(side.finalStance.matchingStat());
            side.power = side.baseTotal + side.stanceStatValue;
            steps.add(new DuelStep.BasePowerCalculated(side.side, side.finalStats, side.finalStance,
                    side.baseTotal, side.stanceStatValue, side.power));
        }

        for (SideState side : sides.values()) {
            Stance opponentStance = sides.get(side.side.opponent()).finalStance;
            if (side.finalStance.counters(opponentStance) && rules.counterBonus() > 0) {
                if (side.counterBonusCancelled) {
                    steps.add(new DuelStep.CounterBonusWithheld(side.side, side.finalStance, opponentStance,
                            rules.counterBonus()));
                    continue;
                }
                int before = side.power;
                side.counterBonus = rules.counterBonus();
                side.power += side.counterBonus;
                steps.add(new DuelStep.CounterBonusApplied(side.side, side.finalStance, opponentStance,
                        side.counterBonus, before, side.power));
            }
        }

        for (DuelEffect effect : byPhase.get(Phase.POWER)) {
            if (negated(effect, negations, steps)) {
                continue;
            }
            DirectPowerModifier modifier = (DirectPowerModifier) effect;
            SideState target = sides.get(modifier.target());
            int before = target.power;
            target.power += modifier.amount();
            target.directPowerModifier += modifier.amount();
            steps.add(new DuelStep.PowerModified(target.side, modifier.source(), modifier.amount(), before,
                    target.power));
        }

        for (SideState side : sides.values()) {
            steps.add(new DuelStep.FinalPower(side.side, side.power));
        }

        SideState one = sides.get(PlayerSide.PLAYER_ONE);
        SideState two = sides.get(PlayerSide.PLAYER_TWO);
        PlayerSide winner;
        TieBreak tieBreak;
        if (one.power != two.power) {
            winner = one.power > two.power ? PlayerSide.PLAYER_ONE : PlayerSide.PLAYER_TWO;
            tieBreak = TieBreak.NONE;
        } else {
            int speedOne = one.finalStats.getSpeed();
            int speedTwo = two.finalStats.getSpeed();
            if (speedOne != speedTwo) {
                winner = speedOne > speedTwo ? PlayerSide.PLAYER_ONE : PlayerSide.PLAYER_TWO;
                tieBreak = TieBreak.FINAL_SPEED;
            } else {
                winner = priorityHolder;
                tieBreak = TieBreak.PRIORITY_MARKER;
            }
            steps.add(new DuelStep.TieBroken(tieBreak, winner, speedOne, speedTwo, priorityHolder));
        }
        steps.add(new DuelStep.WinnerDeclared(winner, sides.get(winner).power, sides.get(winner.opponent()).power));

        return new DuelResolution(winner, tieBreak, one.toResolution(), two.toResolution(), steps);
    }

    /**
     * Raises all protections (logged first, in resolution order) and decides up front which effects
     * they negate (decision D6): walking the resolution order, each eligible harmful effect aimed at
     * a fighter takes that fighter's next unused protection. A protection negates exactly one atomic
     * effect; the source's other effects still apply. Deciding up front keeps the result
     * independent of the phases.
     *
     * @return for each position in {@code ordered}, the protection that negates it, or {@code null}
     */
    private static Protection[] planNegations(List<DuelEffect> ordered, List<DuelStep> steps) {
        Map<PlayerSide, Deque<Protection>> available = new EnumMap<>(PlayerSide.class);
        for (PlayerSide side : PlayerSide.values()) {
            available.put(side, new ArrayDeque<>());
        }
        for (DuelEffect effect : ordered) {
            if (effect instanceof Protection protection) {
                available.get(protection.target()).add(protection);
                steps.add(new DuelStep.ProtectionGranted(protection.target(), protection.source()));
            }
        }
        Protection[] negatedBy = new Protection[ordered.size()];
        for (int i = 0; i < ordered.size(); i++) {
            DuelEffect effect = ordered.get(i);
            if (isEligibleForNegation(effect)) {
                negatedBy[i] = available.get(effect.target()).poll();
            }
        }
        return negatedBy;
    }

    /**
     * Eligible for negation (decision D6): harmful by kind and sign (see {@link DuelEffect#isHarmful()})
     * and controlled by the target's opponent. Public events have no controller, and a player's own
     * effects are controlled by that player, so neither is ever eligible.
     */
    static boolean isEligibleForNegation(DuelEffect effect) {
        return effect.isHarmful() && effect.source().controller() == effect.target().opponent();
    }

    /** Which positions of the resolution order are negated; consumed as the phases apply them. */
    private record Negations(Protection[] negatedBy, Map<DuelEffect, Deque<Integer>> positions) {
    }

    private static boolean negated(DuelEffect effect, Negations negations, List<DuelStep> steps) {
        int position = negations.positions().get(effect).poll();
        Protection protection = negations.negatedBy()[position];
        if (protection == null) {
            return false;
        }
        steps.add(new DuelStep.EffectNegated(effect.target(), protection.source(), effect,
                NegationReason.HARMFUL_EFFECT_FROM_OPPONENT));
        return true;
    }

    private static CharacterStats swapped(CharacterStats stats, Stat first, Stat second) {
        Map<Stat, Integer> values = new EnumMap<>(Stat.class);
        for (Stat stat : Stat.values()) {
            values.put(stat, stats.get(stat));
        }
        values.put(first, stats.get(second));
        values.put(second, stats.get(first));
        return new CharacterStats(values.get(Stat.ATTACK), values.get(Stat.DEFENSE), values.get(Stat.SPEED));
    }

    /** One of the two stances other than {@code current}, in declaration order, chosen at random. */
    private static Stance randomOtherStance(Stance current, RandomSource random) {
        List<Stance> others = new ArrayList<>(2);
        for (Stance stance : Stance.values()) {
            if (stance != current) {
                others.add(stance);
            }
        }
        return others.get(random.nextInt(others.size()));
    }

    /** Mutable working state for one side during a single resolution; never escapes this class. */
    private static final class SideState {
        private final PlayerSide side;
        private final DuelSide input;
        private final Map<Stat, Integer> summedStats = new EnumMap<>(Stat.class);
        private CharacterStats finalStats;
        private Stance finalStance;
        private boolean counterBonusCancelled;
        private int baseTotal;
        private int stanceStatValue;
        private int counterBonus;
        private int directPowerModifier;
        private int power;

        private SideState(PlayerSide side, DuelSide input) {
            this.side = side;
            this.input = input;
            for (Stat stat : Stat.values()) {
                summedStats.put(stat, input.fighter().getStats().get(stat));
            }
        }

        private int summed(Stat stat) {
            return summedStats.get(stat);
        }

        private void finalizeStats(List<DuelStep> steps) {
            Map<Stat, Integer> floored = new EnumMap<>(Stat.class);
            for (Stat stat : Stat.values()) {
                int value = summed(stat);
                if (value < 0) {
                    steps.add(new DuelStep.StatFloored(side, stat, value));
                    value = 0;
                }
                floored.put(stat, value);
            }
            finalStats = new CharacterStats(floored.get(Stat.ATTACK), floored.get(Stat.DEFENSE),
                    floored.get(Stat.SPEED));
        }

        private FighterResolution toResolution() {
            return new FighterResolution(side, input.fighter().getId(), input.fighter().getStats(), finalStats,
                    input.stance(), finalStance, baseTotal, stanceStatValue, counterBonus, directPowerModifier,
                    power, counterBonusCancelled);
        }
    }
}
