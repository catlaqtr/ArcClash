package com.arcclash.backend.simulation;

import com.arcclash.backend.game.character.AbilityContext;
import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.cpu.CpuDraftContext;
import com.arcclash.backend.game.cpu.CpuDuelContext;
import com.arcclash.backend.game.cpu.CpuDuelDecision;
import com.arcclash.backend.game.cpu.CpuEventContext;
import com.arcclash.backend.game.cpu.CpuMagicContext;
import com.arcclash.backend.game.cpu.CpuStrategy;
import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.DuelEngine;
import com.arcclash.backend.game.duel.DuelRules;
import com.arcclash.backend.game.duel.DuelSide;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.effect.DirectPowerModifier;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.StatModifier;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.random.RandomSource;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Simulation-only baseline that maximises its own expected Duel Power margin, deterministically
 * and without modelling the opponent: the opposing stance is assumed uniformly random, so the
 * expected counter swing of every stance is zero, and an opposing stat penalty is worth its amount
 * plus the one-in-three chance of hitting the doubled stat. Effects whose value depends on the
 * opponent's hidden choices (swaps, protection, stance changes) are worth nothing to it.
 *
 * <ul>
 *     <li><b>Draft:</b> highest stat total, then highest peak stat.</li>
 *     <li><b>Magic:</b> the two cards with the highest average gain for its roster.</li>
 *     <li><b>Event:</b> the option that most raises its remaining fighters' best Duel Power.</li>
 *     <li><b>Duel:</b> the fighter, stance and magic with the highest expected margin. It spends magic
 *         whenever that helps and fields its strongest fighter first.</li>
 * </ul>
 * Ties keep the earliest option. Never offered to real matches.
 */
final class GreedyPowerStrategy implements CpuStrategy {
    static final String ID = "greedy-power";

    private static final double DOUBLED_STAT_CHANCE = 1.0 / 3.0;
    /** Zero stats and no real faction, so it never changes the evaluated fighter's own power. */
    private static final CharacterDefinition NEUTRAL = new CharacterDefinition("greedy-evaluation-opponent",
            "Evaluation opponent", new CharacterStats(0, 0, 0), Set.of("None"));

    private final RandomSource random;

    GreedyPowerStrategy(RandomSource random) {
        this.random = Objects.requireNonNull(random, "random");
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public CharacterDefinition chooseDraftPick(CpuDraftContext context) {
        CharacterDefinition best = null;
        for (CharacterDefinition candidate : context.offer()) {
            if (best == null || draftValue(candidate) > draftValue(best)) {
                best = candidate;
            }
        }
        return best;
    }

    @Override
    public List<MagicCardDefinition> chooseMagic(CpuMagicContext context) {
        DuelEngine engine = new DuelEngine(DuelRules.PROTOTYPE);
        List<MagicCardDefinition> remaining = new ArrayList<>(context.magicDeck());
        List<MagicCardDefinition> chosen = new ArrayList<>();
        while (chosen.size() < 2) {
            MagicCardDefinition best = null;
            double bestValue = Double.NEGATIVE_INFINITY;
            for (MagicCardDefinition card : remaining) {
                double value = 0;
                for (CharacterDefinition fighter : context.roster()) {
                    value += bestPower(engine, fighter, ownTargeted(card.effectsFor(PlayerSide.PLAYER_ONE)))
                            - bestPower(engine, fighter, List.of());
                }
                value = value / context.roster().size() + expectedOpponentLoss(card);
                if (value > bestValue) {
                    best = card;
                    bestValue = value;
                }
            }
            chosen.add(best);
            remaining.remove(best);
        }
        return List.copyOf(chosen);
    }

    @Override
    public BattlefieldEventDefinition chooseEvent(CpuEventContext context) {
        DuelEngine engine = new DuelEngine(context.rules());
        BattlefieldEventDefinition best = null;
        double bestValue = Double.NEGATIVE_INFINITY;
        for (BattlefieldEventDefinition event : context.options()) {
            double value = 0;
            for (CharacterDefinition fighter : context.ownAvailableFighters()) {
                value += bestPower(engine, fighter, eventEffectsOn(event, fighter)) - bestPower(engine, fighter, List.of());
            }
            if (value > bestValue) {
                best = event;
                bestValue = value;
            }
        }
        return best;
    }

    @Override
    public CpuDuelDecision chooseDuel(CpuDuelContext context) {
        DuelEngine engine = new DuelEngine(context.rules());
        List<MagicCardDefinition> magicOptions = new ArrayList<>();
        magicOptions.add(null);
        magicOptions.addAll(context.ownAvailableMagic());
        CpuDuelDecision best = null;
        double bestValue = Double.NEGATIVE_INFINITY;
        for (CharacterDefinition fighter : context.ownAvailableFighters()) {
            List<DuelEffect> passive = new ArrayList<>(eventEffectsOn(context.activeEvent(), fighter));
            passive.addAll(ownTargeted(context.synergies().effectsFor(PlayerSide.PLAYER_ONE, context.ownDraftedRoster(),
                    fighter, context.ownPreviousFighter())));
            for (MagicCardDefinition magic : magicOptions) {
                for (Stance stance : Stance.values()) {
                    List<DuelEffect> effects = new ArrayList<>(passive);
                    AbilityContext abilityContext = new AbilityContext(stance, context.activeEvent().getId(), null);
                    fighter.getAbilities().forEach(ability ->
                            effects.addAll(ownTargeted(ability.effectsFor(PlayerSide.PLAYER_ONE, abilityContext))));
                    double value = 0;
                    if (magic != null) {
                        effects.addAll(ownTargeted(magic.effectsFor(PlayerSide.PLAYER_ONE)));
                        value += expectedOpponentLoss(magic);
                    }
                    value += ownPower(engine, fighter, stance, effects);
                    if (value > bestValue) {
                        best = new CpuDuelDecision(fighter, stance, magic);
                        bestValue = value;
                    }
                }
            }
        }
        return best;
    }

    private static double draftValue(CharacterDefinition character) {
        CharacterStats stats = character.getStats();
        int peak = Math.max(stats.getAttack(), Math.max(stats.getDefense(), stats.getSpeed()));
        return stats.total() + peak / 100.0;
    }

    /** Expected Duel Power the opponent loses, against a uniformly random opposing stance. */
    private static double expectedOpponentLoss(MagicCardDefinition card) {
        double loss = 0;
        for (DuelEffect effect : card.effectsFor(PlayerSide.PLAYER_ONE)) {
            if (effect.target() != PlayerSide.PLAYER_TWO) {
                continue;
            }
            if (effect instanceof StatModifier modifier) {
                loss -= modifier.amount() * (1 + DOUBLED_STAT_CHANCE);
            } else if (effect instanceof DirectPowerModifier modifier) {
                loss -= modifier.amount();
            }
        }
        return loss;
    }

    private double bestPower(DuelEngine engine, CharacterDefinition fighter, List<DuelEffect> effects) {
        double best = Double.NEGATIVE_INFINITY;
        for (Stance stance : Stance.values()) {
            best = Math.max(best, ownPower(engine, fighter, stance, effects));
        }
        return best;
    }

    /** The fighter's own Duel Power: mirror stance against a neutral opponent, so no counter bonus. */
    private double ownPower(DuelEngine engine, CharacterDefinition fighter, Stance stance, List<DuelEffect> effects) {
        return engine.resolve(new DuelSide(fighter, stance), new DuelSide(NEUTRAL, stance), effects,
                PlayerSide.PLAYER_ONE, random).playerOne().finalPower();
    }

    private static List<DuelEffect> eventEffectsOn(BattlefieldEventDefinition event, CharacterDefinition fighter) {
        return ownTargeted(event.effectsFor(fighter, NEUTRAL));
    }

    private static List<DuelEffect> ownTargeted(List<DuelEffect> effects) {
        return effects.stream().filter(effect -> effect.target() == PlayerSide.PLAYER_ONE).toList();
    }
}
