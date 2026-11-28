package com.arcclash.backend.game.duel;

import com.arcclash.backend.game.effect.DirectPowerModifier;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.StatModifier;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Pure, deterministic Duel Engine. Resolves one duel from both revealed commitments, the
 * effects that apply to them and the current tie-priority holder.
 *
 * <p>Formula (LOCKED, design section 4.3): Final Duel Power = final ATK + final DEF + final SPD
 * + the final stat matching the final stance again + stance-counter bonus + explicit direct
 * Duel Power modifiers. Higher power wins; ties go to higher final SPD, then to the priority
 * marker holder (PROVISIONAL tie rule).
 *
 * <p>Resolution order (candidate v1 timing contract, design section 5.5):
 * <ol>
 *     <li>Reveal both fighters and submitted stances.</li>
 *     <li>Apply additive stat modifiers in source order (roster synergy, battle-order synergy,
 *         battlefield event, character ability, magic); within one source type, in input order.</li>
 *     <li>Floor each summed stat at 0, once, after all additive modifiers (decision D3).</li>
 *     <li>Determine final stances (no stance-changing effects exist yet).</li>
 *     <li>Base power, then the counter bonus against the opponent's final stance.</li>
 *     <li>Apply direct Duel Power modifiers.</li>
 *     <li>Compare and declare exactly one winner.</li>
 * </ol>
 *
 * <p>Catalog definitions are never modified; every value is derived into new immutable objects.
 */
public final class DuelEngine {

    private static final Comparator<DuelEffect> APPLICATION_ORDER =
            Comparator.comparing(effect -> effect.source().type());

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

    public DuelResolution resolve(DuelSide playerOne, DuelSide playerTwo, List<DuelEffect> effects,
                                  PlayerSide priorityHolder) {
        Objects.requireNonNull(playerOne, "playerOne");
        Objects.requireNonNull(playerTwo, "playerTwo");
        Objects.requireNonNull(effects, "effects");
        Objects.requireNonNull(priorityHolder, "priorityHolder");

        // Stream.sorted is stable for ordered streams, so equal source types keep input order.
        List<DuelEffect> ordered = effects.stream()
                .map(effect -> Objects.requireNonNull(effect, "effect"))
                .sorted(APPLICATION_ORDER)
                .toList();

        Map<PlayerSide, SideState> sides = new EnumMap<>(PlayerSide.class);
        sides.put(PlayerSide.PLAYER_ONE, new SideState(PlayerSide.PLAYER_ONE, playerOne));
        sides.put(PlayerSide.PLAYER_TWO, new SideState(PlayerSide.PLAYER_TWO, playerTwo));
        List<DuelStep> steps = new ArrayList<>();

        for (SideState side : sides.values()) {
            steps.add(new DuelStep.FighterRevealed(side.side, side.input.fighter().getId(),
                    side.input.fighter().getStats(), side.input.stance()));
        }

        for (DuelEffect effect : ordered) {
            if (effect instanceof StatModifier modifier) {
                SideState target = sides.get(modifier.target());
                int before = target.summed(modifier.stat());
                int after = before + modifier.amount();
                target.summedStats.put(modifier.stat(), after);
                steps.add(new DuelStep.StatModified(target.side, modifier.source(), modifier.stat(),
                        modifier.amount(), before, after));
            }
        }

        for (SideState side : sides.values()) {
            side.finalizeStats(steps);
            // Stance-changing effects will be resolved here; until then the submitted stance is final.
            side.finalStance = side.input.stance();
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
                int before = side.power;
                side.counterBonus = rules.counterBonus();
                side.power += side.counterBonus;
                steps.add(new DuelStep.CounterBonusApplied(side.side, side.finalStance, opponentStance,
                        side.counterBonus, before, side.power));
            }
        }

        for (DuelEffect effect : ordered) {
            if (effect instanceof DirectPowerModifier modifier) {
                SideState target = sides.get(modifier.target());
                int before = target.power;
                target.power += modifier.amount();
                target.directPowerModifier += modifier.amount();
                steps.add(new DuelStep.PowerModified(target.side, modifier.source(), modifier.amount(), before,
                        target.power));
            }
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

    /** Mutable working state for one side during a single resolution; never escapes this class. */
    private static final class SideState {
        private final PlayerSide side;
        private final DuelSide input;
        private final Map<Stat, Integer> summedStats = new EnumMap<>(Stat.class);
        private CharacterStats finalStats;
        private Stance finalStance;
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
                    power);
        }
    }
}
