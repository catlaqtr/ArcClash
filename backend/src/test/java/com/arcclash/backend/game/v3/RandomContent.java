package com.arcclash.backend.game.v3;

import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.v3.content.AbilityStrength;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.engine.DuelSetupV3;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.model.Amount;
import com.arcclash.backend.game.v3.model.Checkpoint;
import com.arcclash.backend.game.v3.model.Clause;
import com.arcclash.backend.game.v3.model.Comparison;
import com.arcclash.backend.game.v3.model.Condition;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.InterceptKind;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SourceKind;
import com.arcclash.backend.game.v3.model.StatBasis;
import com.arcclash.backend.game.v3.model.Subject;
import com.arcclash.backend.game.v3.model.Target;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/**
 * Seeded generator of valid, synthetic contract-v3 content and duels for invariant tests: every
 * condition and effect kind, every checkpoint, conditions only at or after their earliest
 * checkpoint, source control only at the reveal checkpoint, event targets for events, controlled
 * targets otherwise. Never game content.
 */
public final class RandomContent {

    public static final List<String> FACTIONS = List.of("Ninja", "Pirate", "Knight", "Mage");

    private final Random random;
    private int sequence;

    public RandomContent(long seed) {
        this.random = new Random(seed);
    }

    public DuelSetupV3 duel() {
        int duelNumber = 1 + random.nextInt(5);
        SideSetup one = side(duelNumber);
        SideSetup two = side(duelNumber);
        return new DuelSetupV3(random.nextInt(6), source(SourceKind.EVENT), one, two, duelNumber,
                random.nextBoolean() ? PlayerSide.PLAYER_ONE : PlayerSide.PLAYER_TWO);
    }

    private SideSetup side(int duelNumber) {
        String faction = pick(FACTIONS);
        SourceDefinition ability = random.nextInt(4) == 0 ? null : source(SourceKind.CHARACTER_ABILITY);
        CharacterCard fighter = new CharacterCard("f" + (++sequence), "Fighter", faction,
                new CharacterStats(1 + random.nextInt(10), 1 + random.nextInt(10), 1 + random.nextInt(10)),
                AbilityStrength.MODERATE, ability);
        SourceDefinition magic = random.nextInt(3) == 0 ? null : magic(faction);
        List<SourceDefinition> synergies = new ArrayList<>();
        if (random.nextBoolean()) {
            synergies.add(source(SourceKind.ROSTER_SYNERGY));
        }
        if (random.nextBoolean()) {
            synergies.add(source(SourceKind.BATTLE_ORDER_SYNERGY));
        }
        List<String> roster = new ArrayList<>();
        roster.add(faction);
        for (int i = 0; i < 4; i++) {
            roster.add(pick(FACTIONS));
        }
        List<HistoryEntry> history = new ArrayList<>();
        int wins = 0;
        for (int i = 1; i < duelNumber; i++) {
            DuelResult result = random.nextBoolean() ? DuelResult.WON : DuelResult.LOST;
            wins += result == DuelResult.WON ? 1 : 0;
            history.add(new HistoryEntry(pick(FACTIONS), pick(List.of(Stance.values())), result));
        }
        return new SideSetup(fighter, pick(List.of(Stance.values())), magic, synergies, roster, history, Math.min(wins, 2));
    }

    private SourceDefinition magic(String fighterFaction) {
        SourceDefinition base = source(SourceKind.MAGIC);
        String faction = random.nextInt(5) == 0 ? fighterFaction : null;
        return new SourceDefinition(base.id(), base.name(), SourceKind.MAGIC, faction,
                random.nextBoolean() ? "curse" : null, Set.of(), random.nextInt(8) == 0, base.clauses());
    }

    public SourceDefinition source(SourceKind kind) {
        int clauses = kind == SourceKind.CHARACTER_ABILITY ? 1 + random.nextInt(2) : 1 + random.nextInt(3);
        int budget = kind == SourceKind.CHARACTER_ABILITY ? 2 : 3;
        List<Clause> list = new ArrayList<>();
        for (int i = 0; i < clauses && budget > 0; i++) {
            int effects = kind == SourceKind.CHARACTER_ABILITY ? 1 + random.nextInt(Math.min(budget, 2))
                    : 1 + random.nextInt(2);
            budget -= effects;
            list.add(clause(kind, effects));
        }
        String id = kind.name().toLowerCase() + "-" + (++sequence);
        boolean unsuppressible = kind != SourceKind.CHARACTER_ABILITY && random.nextInt(10) == 0;
        return new SourceDefinition(id, id, kind, null, kind == SourceKind.EVENT ? pick(List.of("weather", "faction")) : null,
                kind == SourceKind.EVENT ? Set.of(pick(List.of("storm", "calm"))) : Set.of(), unsuppressible, list);
    }

    private Clause clause(SourceKind kind, int effects) {
        boolean event = kind == SourceKind.EVENT;
        int roll = random.nextInt(10);
        if (roll == 0) {
            return new Clause(Checkpoint.REVEAL, condition(event, Checkpoint.REVEAL, 1),
                    List.of(!event && random.nextInt(3) == 0 ? eventSuppression()
                            : new EffectSpec.Suppress(suppressScope(event), null)));
        }
        if (roll == 1 && event) {
            return new Clause(Checkpoint.REVEAL, new Condition.DuelNumber(Comparison.AT_LEAST, 1 + random.nextInt(3)),
                    List.of(new EffectSpec.CounterCycleReverse()));
        }
        if (roll == 1) {
            return new Clause(Checkpoint.REVEAL, condition(false, Checkpoint.REVEAL, 1),
                    List.of(new EffectSpec.Amplify(pick(List.of(EffectSpec.AmplifyScope.values())), 1 + random.nextInt(2))));
        }
        Checkpoint checkpoint = roll < 7 ? Checkpoint.REVEAL : roll < 9 ? Checkpoint.AFTER_STATS : Checkpoint.AFTER_STANCES;
        List<EffectSpec> list = new ArrayList<>();
        for (int i = 0; i < effects; i++) {
            list.add(effect(event, checkpoint, true));
        }
        return new Clause(checkpoint, condition(event, checkpoint, 2), list);
    }

    private EffectSpec.SuppressScope suppressScope(boolean event) {
        if (event) {
            return pick(List.of(EffectSpec.SuppressScope.ALL_MAGIC, EffectSpec.SuppressScope.ALL_ABILITIES,
                    EffectSpec.SuppressScope.ALL_SYNERGIES));
        }
        return pick(List.of(EffectSpec.SuppressScope.OPPONENT_MAGIC, EffectSpec.SuppressScope.OPPONENT_ABILITY,
                EffectSpec.SuppressScope.OPPONENT_ROSTER_SYNERGIES, EffectSpec.SuppressScope.OPPONENT_BATTLE_ORDER_SYNERGY));
    }

    /** Event-scope suppression is generated separately so the reach is always present. */
    public EffectSpec eventSuppression() {
        return new EffectSpec.Suppress(EffectSpec.SuppressScope.EVENT,
                pick(List.of(EffectSpec.SuppressReach.values())));
    }

    private EffectSpec effect(boolean event, Checkpoint checkpoint, boolean allowRandom) {
        Target target = event ? (random.nextBoolean() ? Target.ALL_FIGHTERS : Target.factionFighters(pick(FACTIONS)))
                : (random.nextBoolean() ? Target.SELF : Target.OPPONENT);
        List<EffectSpec> options = new ArrayList<>();
        options.add(new EffectSpec.PowerChange(target, amount()));
        options.add(new EffectSpec.CounterBonusChange(target, amount()));
        options.add(new EffectSpec.CancelCounterBonus(target));
        if (checkpoint != Checkpoint.AFTER_STANCES) {
            options.add(new EffectSpec.ForceStance(target, pick(List.of(Stance.values()))));
            options.add(new EffectSpec.RandomizeStance(target));
        }
        if (checkpoint == Checkpoint.REVEAL) {
            Stat stat = pick(List.of(Stat.values()));
            Stat other = Stat.values()[(stat.ordinal() + 1 + random.nextInt(2)) % 3];
            options.add(new EffectSpec.StatChange(target, stat, amount()));
            Map<Stat, Amount> amounts = new EnumMap<>(Stat.class);
            amounts.put(stat, amount());
            amounts.put(other, amount());
            options.add(new EffectSpec.MultiStatChange(target, amounts));
            options.add(new EffectSpec.Swap(target, stat, other));
            options.add(new EffectSpec.Convert(target, stat, other, random.nextBoolean() ? null : Amount.of(1 + random.nextInt(4))));
            options.add(new EffectSpec.Multiply(target, stat, pick(List.of(EffectSpec.Factor.values()))));
            options.add(new EffectSpec.Shield(1 + random.nextInt(2), random.nextBoolean() ? null
                    : EnumSet.of(pick(List.of(InterceptKind.values())))));
            if (!event) {
                options.add(new EffectSpec.Steal(stat, Amount.of(1 + random.nextInt(4))));
                options.add(new EffectSpec.Equalize(stat, pick(List.of(EffectSpec.EqualizeMode.values()))));
                options.add(new EffectSpec.StanceLock());
                options.add(new EffectSpec.Redirect(1, random.nextBoolean() ? null : EnumSet.of(pick(List.of(InterceptKind.values())))));
            }
        }
        if (allowRandom && random.nextInt(8) == 0) {
            return new EffectSpec.RandomOneOf(List.of(effect(event, checkpoint, false), effect(event, checkpoint, false)));
        }
        return pick(options);
    }

    private Amount amount() {
        int base = random.nextInt(9) - 4;
        if (random.nextInt(5) == 0) {
            Amount.Scale scale = pick(List.of(Amount.Scale.OWN_WINS, Amount.Scale.OWN_DEFEATS, Amount.Scale.OPPONENT_WINS,
                    Amount.Scale.DUELS_PLAYED, Amount.Scale.OWN_ROSTER_FACTION_COUNT, Amount.Scale.OWN_DISTINCT_FACTIONS));
            return new Amount(base, random.nextInt(5) - 2, scale,
                    scale == Amount.Scale.OWN_ROSTER_FACTION_COUNT && random.nextBoolean() ? pick(FACTIONS) : null);
        }
        return Amount.of(base);
    }

    private Condition condition(boolean event, Checkpoint checkpoint, int depth) {
        if (depth > 0 && random.nextInt(5) == 0) {
            int kind = random.nextInt(3);
            return switch (kind) {
                case 0 -> new Condition.AllOf(List.of(condition(event, checkpoint, depth - 1), condition(event, checkpoint, depth - 1)));
                case 1 -> new Condition.AnyOf(List.of(condition(event, checkpoint, depth - 1), condition(event, checkpoint, depth - 1)));
                default -> new Condition.Not(condition(event, checkpoint, depth - 1));
            };
        }
        List<Condition> leaves = new ArrayList<>(List.of(Condition.ALWAYS, Condition.ALWAYS,
                new Condition.OwnSubmittedStance(pick(List.of(Stance.values()))),
                new Condition.OpponentSubmittedStance(pick(List.of(Stance.values()))),
                new Condition.EventCategory(pick(List.of("weather", "faction"))),
                new Condition.EventTag(pick(List.of("storm", "calm"))),
                new Condition.FighterFaction(random.nextBoolean() ? Subject.OWN : Subject.OPPONENT, pick(FACTIONS)),
                new Condition.StatCompare(random.nextBoolean() ? Subject.OWN : Subject.OPPONENT, pick(List.of(Stat.values())),
                        StatBasis.BASE, pick(List.of(Comparison.values())), random.nextInt(10), random.nextBoolean()),
                new Condition.RosterFactionCount(random.nextBoolean() ? null : pick(FACTIONS), Comparison.AT_LEAST, random.nextInt(4)),
                new Condition.RosterDistinctFactions(Comparison.AT_LEAST, 1 + random.nextInt(3)),
                new Condition.PreviousFighterFaction(random.nextBoolean() ? Subject.OWN : Subject.OPPONENT, pick(FACTIONS)),
                new Condition.PreviousOwnStance(pick(List.of(Stance.values()))),
                new Condition.PreviousOwnResult(pick(List.of(DuelResult.values()))),
                new Condition.OwnConsecutiveResults(pick(List.of(DuelResult.values())), Comparison.AT_LEAST, 1 + random.nextInt(2)),
                new Condition.OwnConsecutiveStances(pick(List.of(Stance.values())), Comparison.AT_LEAST, 1 + random.nextInt(2)),
                new Condition.ScoreState(pick(List.of(Condition.ScoreState.Standing.values()))),
                new Condition.Wins(random.nextBoolean() ? Subject.OWN : Subject.OPPONENT, Comparison.AT_LEAST, random.nextInt(3)),
                new Condition.DuelNumber(Comparison.AT_MOST, 1 + random.nextInt(5)),
                new Condition.MagicCommitted(random.nextBoolean() ? Subject.OWN : Subject.OPPONENT,
                        random.nextBoolean() ? null : "curse")));
        if (checkpoint != Checkpoint.REVEAL) {
            leaves.add(new Condition.StatCompare(random.nextBoolean() ? Subject.OWN : Subject.OPPONENT,
                    pick(List.of(Stat.values())), StatBasis.CURRENT, pick(List.of(Comparison.values())), random.nextInt(12),
                    random.nextBoolean()));
        }
        if (checkpoint == Checkpoint.AFTER_STANCES) {
            leaves.add(new Condition.FinalStance(random.nextBoolean() ? Subject.OWN : Subject.OPPONENT,
                    pick(List.of(Stance.values()))));
            leaves.add(new Condition.Counters(random.nextBoolean() ? Subject.OWN : Subject.OPPONENT));
        }
        return pick(leaves);
    }

    private <T> T pick(List<T> values) {
        return values.get(random.nextInt(values.size()));
    }
}
