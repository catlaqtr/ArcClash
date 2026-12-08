package com.arcclash.backend.game.v3.engine;

import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.duel.TieBreak;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.model.Checkpoint;
import com.arcclash.backend.game.v3.model.Clause;
import com.arcclash.backend.game.v3.model.ConditionView;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.EffectSpec.Phase;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.InterceptKind;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SourceKind;
import com.arcclash.backend.game.v3.model.Subject;
import com.arcclash.backend.game.v3.model.Target;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/**
 * Pure, deterministic engine of resolution contract v3 (expansion specification section 7,
 * ADR-0007). Used only by rulesets that declare contract v3; the contract-v2 {@code DuelEngine} of
 * {@code prototype-1} and {@code prototype-2} is a separate class and is never changed.
 *
 * <p><b>Phases.</b> R0 reveal; R2 source control (all suppressions at once); R3 amplification;
 * duel-wide event rules; R4 reveal clauses (protection, redirection and lock set up); R5 additive
 * changes, summed and floored once; R6 single-fighter transformations, then simultaneous
 * cross-fighter transformations; CP1 after-stats clauses; R7 stances; CP2 after-stances clauses; R8
 * counter rules; R9 power; R10 comparison.
 *
 * <p><b>Order without a seat advantage.</b> Effects on one fighter apply in the order neutral
 * (event), the fighter's own controller, the opposing controller; then source kind, source id,
 * clause and printed order. Fighters are independent within a phase, and cross-fighter
 * transformations are computed from the values before their step, so the seat never decides an
 * outcome. Only the order of random draws follows the seats (neutral, player one, player two
 * within a stage); every draw is recorded as a {@link StepV3.RandomOutcome}.
 *
 * <p><b>Interception</b> (7.6), per phase: a stance lock negates opposing stance changes; then the
 * target's protection charges, consumed in application order; then redirection of eligible effects
 * that were not negated. A redirected effect counts from then on as controlled by the redirecting
 * side, can be negated by the new target's lock or protection, and is never redirected again.
 *
 * <p><b>Termination</b> (7.8): a fixed sequence of phases; each clause is evaluated once per subject;
 * a clause may only produce effects of phases after its checkpoint (otherwise the content is
 * invalid and resolution fails); no effect creates clauses or reruns a phase.
 */
public final class DuelEngineV3 {

    private static final RandomSource NO_RANDOMNESS = bound -> {
        throw new IllegalStateException("this resolution has a random effect but no random source");
    };

    /** Resolves a duel whose effects involve no randomness. */
    public ResolutionV3 resolve(DuelSetupV3 setup) {
        return resolve(setup, NO_RANDOMNESS);
    }

    public ResolutionV3 resolve(DuelSetupV3 setup, RandomSource random) {
        Objects.requireNonNull(setup, "setup");
        Objects.requireNonNull(random, "random");
        return new Resolution(setup, random).run();
    }

    /** Whether a magic card may be used by a fighter: faction magic only by fighters of its faction (8.2). */
    public static boolean magicUsableBy(SourceDefinition magic, String fighterFaction) {
        return magic.faction() == null || magic.faction().equals(fighterFaction);
    }

    // =====================================================================================
    // One resolution: mutable working state that never escapes.
    // =====================================================================================

    private static final class Resolution {
        private final DuelSetupV3 setup;
        private final RandomSource random;
        private final Map<PlayerSide, Side> sides = new EnumMap<>(PlayerSide.class);
        private final List<Candidate> candidates = new ArrayList<>();
        private final List<StepV3> steps = new ArrayList<>();
        private final List<Pending> ledger = new ArrayList<>();
        private final Map<String, Boolean> evaluated = new HashMap<>();
        private final List<Pending> pending = new ArrayList<>();
        private final EnumSet<Phase> resolvedPhases = EnumSet.noneOf(Phase.class);
        private boolean statsFinal;
        private boolean stancesFinal;
        private boolean cycleReversed;
        private TieBreak tieBreak = TieBreak.NONE;

        Resolution(DuelSetupV3 setup, RandomSource random) {
            this.setup = setup;
            this.random = random;
            for (PlayerSide side : PlayerSide.values()) {
                sides.put(side, new Side(side, setup.side(side)));
            }
        }

        ResolutionV3 run() {
            for (Side side : sides.values()) {
                if (side.setup.magic() != null && !magicUsableBy(side.setup.magic(), side.faction())) {
                    throw new IllegalArgumentException("faction magic " + side.setup.magic().id()
                            + " cannot be used by a " + side.faction() + " fighter");
                }
                steps.add(new StepV3.FighterRevealed(side.side, side.setup.fighter().id(), side.faction(),
                        side.base, side.setup.stance()));
            }
            collectCandidates();
            sourceControl();
            amplification();
            duelWideEventRules();
            triggerClauses(Checkpoint.REVEAL, StepV3.RandomStage.REVEAL_CLAUSES);

            runPhase(Phase.ADDITIVE);
            for (Side side : sides.values()) {
                side.floor(steps);
            }
            runPhase(Phase.TRANSFORMATION);
            runPhase(Phase.CROSS_TRANSFORMATION);
            statsFinal = true;

            triggerClauses(Checkpoint.AFTER_STATS, StepV3.RandomStage.AFTER_STATS_CLAUSES);
            runPhase(Phase.STANCE);
            stancesFinal = true;

            triggerClauses(Checkpoint.AFTER_STANCES, StepV3.RandomStage.AFTER_STANCES_CLAUSES);
            runPhase(Phase.COUNTER);
            powerAndCounters();
            runPhase(Phase.POWER);
            for (Side side : sides.values()) {
                steps.add(new StepV3.FinalPower(side.side, side.power));
            }
            PlayerSide winner = compare();
            for (Candidate candidate : candidates) {
                if (candidate.suppressed && candidate.definition.kind() == SourceKind.MAGIC) {
                    steps.add(new StepV3.SuppressedMagicConsumed(candidate.controller, candidate.ref));
                }
            }
            for (Pending effect : ledger) {
                if (effect.outcome == null) {
                    throw new IllegalStateException("effect " + effect.id + " was never resolved");
                }
            }
            return new ResolutionV3(winner, tieBreak, cycleReversed, sides.get(PlayerSide.PLAYER_ONE).result(),
                    sides.get(PlayerSide.PLAYER_TWO).result(), steps,
                    ledger.stream().map(Pending::record).toList());
        }

        // ------------------------------------------------------------------ R1: candidates

        /** Triggering order: the event, then player one's sources, then player two's (kind, id). */
        private void collectCandidates() {
            candidates.add(new Candidate(setup.event(), null));
            for (PlayerSide side : PlayerSide.values()) {
                SideSetup sideSetup = setup.side(side);
                List<SourceDefinition> own = new ArrayList<>(sideSetup.synergies());
                if (sideSetup.fighter().ability() != null) {
                    own.add(sideSetup.fighter().ability());
                }
                if (sideSetup.magic() != null) {
                    own.add(sideSetup.magic());
                }
                own.sort(Comparator.comparing(SourceDefinition::kind).thenComparing(SourceDefinition::id));
                for (int i = 1; i < own.size(); i++) {
                    if (own.get(i).id().equals(own.get(i - 1).id()) && own.get(i).kind() == own.get(i - 1).kind()) {
                        throw new IllegalArgumentException("source " + own.get(i).id() + " appears twice for " + side);
                    }
                }
                own.forEach(definition -> candidates.add(new Candidate(definition, side)));
            }
        }

        private static List<PlayerSide> subjects(Candidate candidate) {
            return candidate.controller == null ? List.of(PlayerSide.PLAYER_ONE, PlayerSide.PLAYER_TWO)
                    : List.of(candidate.controller);
        }

        private boolean holds(Candidate candidate, int clauseIndex, PlayerSide subject) {
            String key = candidates.indexOf(candidate) + "/" + clauseIndex + "/" + subject;
            Boolean cached = evaluated.get(key);
            if (cached == null) {
                cached = candidate.definition.clauses().get(clauseIndex).condition().holds(new View(subject));
                evaluated.put(key, cached);
            }
            return cached;
        }

        // ------------------------------------------------------------------ R2: source control

        private void sourceControl() {
            Map<Candidate, List<SourceRef>> suppressedBy = new LinkedHashMap<>();
            List<StepV3> ignored = new ArrayList<>();
            Map<PlayerSide, SourceRef> eventRemovedBy = new EnumMap<>(PlayerSide.class);
            Candidate event = candidates.getFirst();
            for (Candidate candidate : candidates) {
                List<Clause> clauses = candidate.definition.clauses();
                for (int ci = 0; ci < clauses.size(); ci++) {
                    Clause clause = clauses.get(ci);
                    if (clause.effects().stream().noneMatch(EffectSpec.Suppress.class::isInstance)) {
                        continue;
                    }
                    requireReveal(candidate, clause);
                    for (PlayerSide subject : subjects(candidate)) {
                        if (!holds(candidate, ci, subject)) {
                            continue;
                        }
                        for (EffectSpec effect : clause.effects()) {
                            if (!(effect instanceof EffectSpec.Suppress suppress)) {
                                continue;
                            }
                            steps.add(new StepV3.SuppressionActivated(candidate.ref, ci, subject, suppress.scope(),
                                    suppress.reach()));
                            if (suppress.scope() == EffectSpec.SuppressScope.EVENT
                                    && suppress.reach() == EffectSpec.SuppressReach.OWN_FIGHTER) {
                                if (event.definition.unsuppressible()) {
                                    ignored.add(new StepV3.SuppressionIgnored(event.ref, candidate.ref));
                                } else {
                                    eventRemovedBy.putIfAbsent(subject, candidate.ref);
                                }
                                continue;
                            }
                            for (Candidate target : targetsOf(suppress.scope(), subject)) {
                                if (target.definition.unsuppressible()) {
                                    ignored.add(new StepV3.SuppressionIgnored(target.ref, candidate.ref));
                                } else {
                                    suppressedBy.computeIfAbsent(target, t -> new ArrayList<>()).add(candidate.ref);
                                }
                            }
                        }
                    }
                }
            }
            for (Candidate candidate : candidates) {
                List<SourceRef> by = suppressedBy.get(candidate);
                if (by != null) {
                    candidate.suppressed = true;
                    steps.add(new StepV3.SourceSuppressed(candidate.ref, List.copyOf(by)));
                }
            }
            steps.addAll(ignored);
            if (!event.suppressed) {
                eventRemovedBy.forEach((side, by) -> {
                    sides.get(side).eventRemoved = true;
                    steps.add(new StepV3.EventEffectsRemoved(side, event.ref, by));
                });
            }
        }

        private List<Candidate> targetsOf(EffectSpec.SuppressScope scope, PlayerSide subject) {
            PlayerSide opponent = subject.opponent();
            return candidates.stream().filter(candidate -> switch (scope) {
                case OPPONENT_MAGIC -> isOf(candidate, opponent, SourceKind.MAGIC);
                case OPPONENT_ABILITY -> isOf(candidate, opponent, SourceKind.CHARACTER_ABILITY);
                case OPPONENT_ROSTER_SYNERGIES -> isOf(candidate, opponent, SourceKind.ROSTER_SYNERGY);
                case OPPONENT_BATTLE_ORDER_SYNERGY -> isOf(candidate, opponent, SourceKind.BATTLE_ORDER_SYNERGY);
                case EVENT -> candidate.controller == null;
                case ALL_MAGIC -> isOf(candidate, subject, SourceKind.MAGIC);
                case ALL_ABILITIES -> isOf(candidate, subject, SourceKind.CHARACTER_ABILITY);
                case ALL_SYNERGIES -> isOf(candidate, subject, SourceKind.ROSTER_SYNERGY)
                        || isOf(candidate, subject, SourceKind.BATTLE_ORDER_SYNERGY);
            }).toList();
        }

        private static boolean isOf(Candidate candidate, PlayerSide side, SourceKind kind) {
            return candidate.controller == side && candidate.definition.kind() == kind;
        }

        // ------------------------------------------------------------------ R3: amplification

        private void amplification() {
            for (Candidate candidate : candidates) {
                if (candidate.suppressed || candidate.controller == null) {
                    continue;
                }
                List<Clause> clauses = candidate.definition.clauses();
                for (int ci = 0; ci < clauses.size(); ci++) {
                    Clause clause = clauses.get(ci);
                    if (clause.effects().stream().noneMatch(EffectSpec.Amplify.class::isInstance)) {
                        continue;
                    }
                    requireReveal(candidate, clause);
                    if (!holds(candidate, ci, candidate.controller)) {
                        continue;
                    }
                    for (EffectSpec effect : clause.effects()) {
                        if (effect instanceof EffectSpec.Amplify amplify) {
                            for (Candidate target : candidates) {
                                if (target != candidate && !target.suppressed
                                        && target.controller == candidate.controller
                                        && amplifies(amplify.scope(), target.definition.kind())) {
                                    target.amplification += amplify.amount();
                                    steps.add(new StepV3.SourceAmplified(target.ref, candidate.ref, amplify.amount()));
                                }
                            }
                        }
                    }
                }
            }
        }

        private static boolean amplifies(EffectSpec.AmplifyScope scope, SourceKind kind) {
            return switch (scope) {
                case OWN_MAGIC -> kind == SourceKind.MAGIC;
                case OWN_ABILITY -> kind == SourceKind.CHARACTER_ABILITY;
                case OWN_SYNERGIES -> kind == SourceKind.ROSTER_SYNERGY || kind == SourceKind.BATTLE_ORDER_SYNERGY;
            };
        }

        // ------------------------------------------------------------------ duel-wide event rules

        /**
         * Counter-cycle reversal is a duel-wide rule of the event: it applies when its clause holds
         * for either fighter (its condition is neutral in valid content), once, and it stays when the
         * event's effects on one fighter are removed (reach {@code OWN_FIGHTER}).
         */
        private void duelWideEventRules() {
            Candidate event = candidates.getFirst();
            if (event.suppressed) {
                return;
            }
            List<Clause> clauses = event.definition.clauses();
            for (int ci = 0; ci < clauses.size(); ci++) {
                Clause clause = clauses.get(ci);
                if (clause.checkpoint() != Checkpoint.REVEAL) {
                    continue;
                }
                boolean holds = false;
                for (PlayerSide subject : PlayerSide.values()) {
                    holds |= holds(event, ci, subject);
                }
                if (!holds) {
                    continue;
                }
                for (int pi = 0; pi < clause.effects().size(); pi++) {
                    if (clause.effects().get(pi) instanceof EffectSpec.CounterCycleReverse reverse) {
                        Pending record = newPending(event, ci, pi, reverse, null, null);
                        record.outcome = EffectOutcome.APPLIED;
                        cycleReversed = true;
                        steps.add(new StepV3.CounterCycleReversed(event.ref));
                    }
                }
            }
        }

        // ------------------------------------------------------------------ R4, CP1, CP2: clauses

        /**
         * Evaluates the clauses of one checkpoint: sources in triggering order, each subject in turn
         * (the event: player one's fighter, then player two's), clauses in printed order.
         */
        private void triggerClauses(Checkpoint checkpoint, StepV3.RandomStage stage) {
            for (Candidate candidate : candidates) {
                if (candidate.suppressed) {
                    continue;
                }
                List<Clause> clauses = candidate.definition.clauses();
                for (PlayerSide subject : subjects(candidate)) {
                    if (candidate.controller == null && sides.get(subject).eventRemoved) {
                        continue;
                    }
                    for (int ci = 0; ci < clauses.size(); ci++) {
                        Clause clause = clauses.get(ci);
                        if (clause.checkpoint() != checkpoint
                                || clause.effects().stream().allMatch(Resolution::isControl)) {
                            continue;
                        }
                        if (!holds(candidate, ci, subject)) {
                            continue;
                        }
                        steps.add(new StepV3.ClauseTriggered(candidate.ref, ci, checkpoint, subject));
                        for (int pi = 0; pi < clause.effects().size(); pi++) {
                            EffectSpec effect = clause.effects().get(pi);
                            if (!isControl(effect)) {
                                instantiate(candidate, ci, pi, effect, subject, checkpoint, stage);
                            }
                        }
                    }
                }
            }
        }

        /** Suppression, amplification and event-wide rules act in their own steps, not as clause effects. */
        private static boolean isControl(EffectSpec effect) {
            return effect instanceof EffectSpec.Suppress || effect instanceof EffectSpec.Amplify
                    || effect instanceof EffectSpec.CounterCycleReverse;
        }

        private void instantiate(Candidate candidate, int ci, int pi, EffectSpec effect, PlayerSide subject,
                                 Checkpoint checkpoint, StepV3.RandomStage stage) {
            if (effect instanceof EffectSpec.RandomOneOf choice) {
                int value = random.nextInt(choice.outcomes().size());
                EffectSpec outcome = choice.outcomes().get(value);
                steps.add(new StepV3.RandomOutcome(candidate.ref, stage, subject, choice.outcomes().size(), value,
                        outcome.kind()));
                if (outcome instanceof EffectSpec.RandomOneOf || isControl(outcome)) {
                    throw new IllegalArgumentException("a random outcome must be a plain effect");
                }
                instantiate(candidate, ci, pi, outcome, subject, checkpoint, stage);
                return;
            }
            if (!effect.phase().allowedAt(checkpoint)) {
                throw new IllegalArgumentException(effect.kind() + " cannot be produced at checkpoint " + checkpoint);
            }
            if (effect.phase() != Phase.SETUP && resolvedPhases.contains(effect.phase())) {
                throw new IllegalStateException("phase " + effect.phase() + " has already resolved");
            }
            if (candidate.controller == null && (effect instanceof EffectSpec.Steal
                    || effect instanceof EffectSpec.Equalize || effect instanceof EffectSpec.StanceLock)) {
                throw new IllegalArgumentException(effect.kind() + " needs a controller and cannot be an event effect");
            }
            View view = new View(subject);
            switch (effect) {
                case EffectSpec.Shield shield -> {
                    Pending record = newPending(candidate, ci, pi, effect, candidate.controller, subject);
                    record.outcome = EffectOutcome.APPLIED;
                    sides.get(subject).shields.add(new Charge(candidate.ref, shield.charges(), shield.kinds()));
                    steps.add(new StepV3.ProtectionGranted(subject, candidate.ref, shield.charges(), shield.kinds()));
                }
                case EffectSpec.Redirect redirect -> {
                    Pending record = newPending(candidate, ci, pi, effect, candidate.controller, subject);
                    record.outcome = EffectOutcome.APPLIED;
                    sides.get(subject).redirects.add(new Charge(candidate.ref, redirect.charges(), redirect.kinds()));
                    steps.add(new StepV3.RedirectGranted(subject, candidate.ref, redirect.charges(), redirect.kinds()));
                }
                case EffectSpec.StanceLock ignored -> {
                    Pending record = newPending(candidate, ci, pi, effect, candidate.controller, subject);
                    record.outcome = EffectOutcome.APPLIED;
                    Side side = sides.get(subject);
                    if (side.lock == null) {
                        side.lock = candidate.ref;
                    }
                    steps.add(new StepV3.StanceLockGranted(subject, candidate.ref));
                }
                case EffectSpec.Steal steal -> {
                    Pending p = newPending(candidate, ci, pi, effect, candidate.controller, subject.opponent());
                    p.amount = amplified(candidate, true, steal.amount().evaluate(view));
                    pending.add(p);
                }
                case EffectSpec.Equalize equalize -> {
                    PlayerSide target = equalize.canLowerOpponent() ? subject.opponent() : subject;
                    pending.add(newPending(candidate, ci, pi, effect, candidate.controller, target));
                }
                default -> {
                    PlayerSide target = resolveTarget(targetOf(effect), subject);
                    if (target == null) {
                        return;
                    }
                    Pending p = newPending(candidate, ci, pi, effect, candidate.controller, target);
                    boolean own = candidate.controller == target;
                    switch (effect) {
                        case EffectSpec.StatChange change ->
                                p.amount = amplified(candidate, own, change.amount().evaluate(view));
                        case EffectSpec.PowerChange change ->
                                p.amount = amplified(candidate, own, change.amount().evaluate(view));
                        case EffectSpec.CounterBonusChange change ->
                                p.amount = amplified(candidate, own, change.amount().evaluate(view));
                        case EffectSpec.Convert convert -> p.amount = convert.amount() == null ? Integer.MAX_VALUE
                                : amplified(candidate, true, convert.amount().evaluate(view));
                        case EffectSpec.MultiStatChange change -> {
                            p.amounts = new EnumMap<>(Stat.class);
                            change.amounts().forEach((stat, amount) ->
                                    p.amounts.put(stat, amplified(candidate, own, amount.evaluate(view))));
                        }
                        default -> {
                        }
                    }
                    pending.add(p);
                }
            }
        }

        /**
         * Amplification raises only amounts that benefit the controller: positive on its own fighter,
         * negative on the opponent (7.5). Events are never amplified.
         */
        private static int amplified(Candidate candidate, boolean ownFighter, int value) {
            int bonus = candidate.amplification;
            if (bonus == 0 || candidate.controller == null) {
                return value;
            }
            if (ownFighter && value > 0) {
                return value + bonus;
            }
            if (!ownFighter && value < 0) {
                return value - bonus;
            }
            return value;
        }

        private static Target targetOf(EffectSpec effect) {
            return switch (effect) {
                case EffectSpec.StatChange e -> e.target();
                case EffectSpec.MultiStatChange e -> e.target();
                case EffectSpec.PowerChange e -> e.target();
                case EffectSpec.Swap e -> e.target();
                case EffectSpec.Convert e -> e.target();
                case EffectSpec.Multiply e -> e.target();
                case EffectSpec.ForceStance e -> e.target();
                case EffectSpec.RandomizeStance e -> e.target();
                case EffectSpec.CancelCounterBonus e -> e.target();
                case EffectSpec.CounterBonusChange e -> e.target();
                default -> throw new IllegalArgumentException("no target: " + effect.kind());
            };
        }

        private PlayerSide resolveTarget(Target target, PlayerSide subject) {
            return switch (target.kind()) {
                case SELF, ALL_FIGHTERS -> subject;
                case OPPONENT -> subject.opponent();
                case FACTION_FIGHTERS -> target.faction().equals(sides.get(subject).faction()) ? subject : null;
            };
        }

        private Pending newPending(Candidate candidate, int ci, int pi, EffectSpec effect, PlayerSide controller,
                                   PlayerSide target) {
            Pending p = new Pending(ledger.size() + 1, candidate, ci, pi, effect, controller, target);
            ledger.add(p);
            return p;
        }

        private static void requireReveal(Candidate candidate, Clause clause) {
            if (clause.checkpoint() != Checkpoint.REVEAL) {
                throw new IllegalArgumentException("source control in " + candidate.definition.id()
                        + " must use the reveal checkpoint");
            }
        }

        // ------------------------------------------------------------------ phases and interception

        private void runPhase(Phase phase) {
            resolvedPhases.add(phase);
            List<Pending> effects = pending.stream().filter(p -> p.effect.phase() == phase).toList();
            List<Pending> survivors = new ArrayList<>();
            List<Pending> redirected = new ArrayList<>();
            for (PlayerSide fighter : PlayerSide.values()) {
                for (Pending p : ordered(effects, fighter)) {
                    if (blockedByLock(p) || negated(p)) {
                        continue;
                    }
                    Charge redirect = eligible(p) && p.redirectedFrom == null
                            ? sides.get(p.target).redirects.stream().filter(c -> c.covers(p)).findFirst().orElse(null)
                            : null;
                    if (redirect != null) {
                        redirect.remaining--;
                        Pending turned = new Pending(ledger.size() + 1, p.candidate, p.clauseIndex, p.printedIndex,
                                p.effect, p.target, p.controller);
                        turned.amount = p.amount;
                        turned.amounts = p.amounts;
                        turned.redirectedFrom = p.id;
                        ledger.add(turned);
                        p.outcome = EffectOutcome.REDIRECTED;
                        p.redirectedTo = turned.id;
                        steps.add(new StepV3.EffectRedirected(p.id, turned.id, p.candidate.ref, p.effect.kind(),
                                p.target, turned.target, redirect.source));
                        redirected.add(turned);
                        continue;
                    }
                    survivors.add(p);
                }
            }
            for (PlayerSide fighter : PlayerSide.values()) {
                for (Pending p : ordered(redirected, fighter)) {
                    if (!blockedByLock(p) && !negated(p)) {
                        survivors.add(p);
                    }
                }
            }
            if (phase == Phase.CROSS_TRANSFORMATION) {
                applyCrossTransformations(survivors);
                return;
            }
            for (PlayerSide fighter : PlayerSide.values()) {
                for (Pending p : ordered(survivors, fighter)) {
                    apply(p);
                }
            }
        }

        /** Per-fighter order: neutral, own controller, opposing controller; kind, id, clause, printed order. */
        private static List<Pending> ordered(List<Pending> effects, PlayerSide fighter) {
            return effects.stream().filter(p -> p.target == fighter).sorted(Comparator
                    .comparingInt((Pending p) -> p.controller == null ? 0 : p.controller == fighter ? 1 : 2)
                    .thenComparing(p -> p.candidate.definition.kind())
                    .thenComparing(p -> p.candidate.definition.id())
                    .thenComparingInt(p -> p.clauseIndex)
                    .thenComparingInt(p -> p.printedIndex)
                    .thenComparing(p -> p.redirectedFrom != null)
                    .thenComparingInt(p -> p.id)).toList();
        }

        private boolean blockedByLock(Pending p) {
            Side target = sides.get(p.target);
            boolean stanceChange = p.effect instanceof EffectSpec.ForceStance
                    || p.effect instanceof EffectSpec.RandomizeStance;
            if (stanceChange && target.lock != null && p.controller == p.target.opponent()) {
                p.outcome = EffectOutcome.BLOCKED_BY_LOCK;
                steps.add(new StepV3.StanceChangeBlocked(p.id, p.target, p.candidate.ref, target.lock));
                return true;
            }
            return false;
        }

        private boolean negated(Pending p) {
            if (!eligible(p)) {
                return false;
            }
            Charge shield = sides.get(p.target).shields.stream().filter(c -> c.covers(p)).findFirst().orElse(null);
            if (shield == null) {
                return false;
            }
            shield.remaining--;
            p.outcome = EffectOutcome.NEGATED;
            steps.add(new StepV3.EffectNegated(p.id, p.target, p.candidate.ref, p.effect.kind(), shield.source));
            return true;
        }

        /** Eligible for interception: harmful, and controlled by the target's opponent (never an event, D6). */
        private static boolean eligible(Pending p) {
            return p.controller != null && p.controller == p.target.opponent() && harmful(p);
        }

        private static boolean harmful(Pending p) {
            return switch (p.effect) {
                case EffectSpec.StatChange ignored -> p.amount < 0;
                case EffectSpec.PowerChange ignored -> p.amount < 0;
                case EffectSpec.CounterBonusChange ignored -> p.amount < 0;
                case EffectSpec.MultiStatChange ignored -> p.amounts.values().stream().anyMatch(a -> a < 0);
                case EffectSpec.Equalize equalize -> equalize.canLowerOpponent();
                default -> true;
            };
        }

        private void apply(Pending p) {
            Side side = sides.get(p.target);
            SourceRef source = p.candidate.ref;
            p.outcome = EffectOutcome.APPLIED;
            switch (p.effect) {
                case EffectSpec.StatChange change -> side.add(p.id, source, change.stat(), p.amount, steps);
                case EffectSpec.MultiStatChange ignored ->
                        p.amounts.forEach((stat, amount) -> side.add(p.id, source, stat, amount, steps));
                case EffectSpec.Swap swap -> {
                    CharacterStats before = side.current();
                    int first = side.get(swap.first());
                    side.set(swap.first(), side.get(swap.second()));
                    side.set(swap.second(), first);
                    steps.add(new StepV3.StatsSwapped(p.id, side.side, source, swap.first(), swap.second(), before,
                            side.current()));
                }
                case EffectSpec.Convert convert -> {
                    CharacterStats before = side.current();
                    int moved = Math.max(0, Math.min(p.amount, side.get(convert.from())));
                    side.set(convert.from(), side.get(convert.from()) - moved);
                    side.set(convert.to(), side.get(convert.to()) + moved);
                    steps.add(new StepV3.StatConverted(p.id, side.side, source, convert.from(), convert.to(), moved,
                            before, side.current()));
                }
                case EffectSpec.Multiply multiply -> {
                    if (!side.multiplied.add(multiply.stat())) {
                        p.outcome = EffectOutcome.WITHOUT_EFFECT;
                        steps.add(new StepV3.EffectWithoutEffect(p.id, side.side, source, multiply.kind(),
                                "this fighter's " + multiply.stat() + " was already multiplied in this duel"));
                        return;
                    }
                    int before = side.get(multiply.stat());
                    side.set(multiply.stat(), multiply.factor().apply(before));
                    steps.add(new StepV3.StatMultiplied(p.id, side.side, source, multiply.stat(), multiply.factor(),
                            before, side.get(multiply.stat())));
                }
                case EffectSpec.ForceStance force -> {
                    Stance from = side.finalStance;
                    side.finalStance = force.stance();
                    steps.add(new StepV3.StanceChanged(p.id, side.side, source, from, force.stance(), false));
                }
                case EffectSpec.RandomizeStance ignored -> {
                    Stance from = side.finalStance;
                    List<Stance> others = new ArrayList<>(2);
                    for (Stance stance : Stance.values()) {
                        if (stance != from) {
                            others.add(stance);
                        }
                    }
                    int value = random.nextInt(others.size());
                    side.finalStance = others.get(value);
                    steps.add(new StepV3.RandomOutcome(source, StepV3.RandomStage.STANCE_PHASE, side.side,
                            others.size(), value, side.finalStance.name()));
                    steps.add(new StepV3.StanceChanged(p.id, side.side, source, from, side.finalStance, true));
                }
                case EffectSpec.CancelCounterBonus ignored -> {
                    side.counterCancelled = true;
                    steps.add(new StepV3.CounterBonusCancelled(p.id, side.side, source));
                }
                case EffectSpec.CounterBonusChange ignored -> {
                    side.counterChange += p.amount;
                    steps.add(new StepV3.CounterBonusChanged(p.id, side.side, source, p.amount));
                }
                case EffectSpec.PowerChange ignored -> {
                    int before = side.power;
                    side.power += p.amount;
                    side.directPower += p.amount;
                    steps.add(new StepV3.PowerModified(p.id, side.side, source, p.amount, before, side.power));
                }
                default -> throw new IllegalStateException("not an applicable effect: " + p.effect.kind());
            }
        }

        /**
         * Steal and equalize, simultaneously (7.3): computed from the values before this step; each
         * controller's effects draw on a running budget so a fighter never gives up more than it held;
         * both controllers' deltas are added, and a stat's total loss is capped at its value before
         * the step.
         */
        private void applyCrossTransformations(List<Pending> survivors) {
            Map<PlayerSide, CharacterStats> before = new EnumMap<>(PlayerSide.class);
            Map<PlayerSide, Map<Stat, Integer>> delta = new EnumMap<>(PlayerSide.class);
            for (Side side : sides.values()) {
                before.put(side.side, side.current());
                delta.put(side.side, new EnumMap<>(Stat.class));
            }
            for (PlayerSide controller : PlayerSide.values()) {
                Map<PlayerSide, Map<Stat, Integer>> budget = new EnumMap<>(PlayerSide.class);
                for (PlayerSide side : PlayerSide.values()) {
                    Map<Stat, Integer> values = new EnumMap<>(Stat.class);
                    for (Stat stat : Stat.values()) {
                        values.put(stat, before.get(side).get(stat));
                    }
                    budget.put(side, values);
                }
                List<Pending> own = survivors.stream().filter(p -> p.controller == controller).sorted(Comparator
                        .comparing((Pending p) -> p.candidate.definition.kind())
                        .thenComparing(p -> p.candidate.definition.id())
                        .thenComparingInt(p -> p.clauseIndex).thenComparingInt(p -> p.printedIndex)
                        .thenComparing(p -> p.redirectedFrom != null).thenComparingInt(p -> p.id)).toList();
                for (Pending p : own) {
                    p.outcome = EffectOutcome.APPLIED;
                    PlayerSide other = controller.opponent();
                    switch (p.effect) {
                        case EffectSpec.Steal steal -> {
                            int requested = Math.max(0, p.amount);
                            int moved = take(budget, other, steal.stat(), requested);
                            add(delta, other, steal.stat(), -moved);
                            add(delta, controller, steal.stat(), moved);
                            steps.add(new StepV3.StatStolen(p.id, other, controller, p.candidate.ref, steal.stat(),
                                    requested, moved));
                        }
                        case EffectSpec.Equalize equalize -> {
                            Stat stat = equalize.stat();
                            int own1 = before.get(controller).get(stat);
                            int opp1 = before.get(other).get(stat);
                            int ownTarget;
                            int oppTarget;
                            switch (equalize.mode()) {
                                case OWN_TO_OPPONENT -> {
                                    ownTarget = opp1;
                                    oppTarget = opp1;
                                }
                                case BOTH_TO_LOWER -> {
                                    ownTarget = Math.min(own1, opp1);
                                    oppTarget = ownTarget;
                                }
                                default -> {
                                    ownTarget = Math.floorDiv(own1 + opp1, 2);
                                    oppTarget = ownTarget;
                                }
                            }
                            int ownDelta = change(budget, controller, stat, ownTarget - own1);
                            int oppDelta = change(budget, other, stat, oppTarget - opp1);
                            add(delta, controller, stat, ownDelta);
                            add(delta, other, stat, oppDelta);
                            int deltaOne = controller == PlayerSide.PLAYER_ONE ? ownDelta : oppDelta;
                            int deltaTwo = controller == PlayerSide.PLAYER_ONE ? oppDelta : ownDelta;
                            steps.add(new StepV3.StatsEqualized(p.id, p.candidate.ref, stat, equalize.mode(), deltaOne,
                                    deltaTwo));
                        }
                        default -> throw new IllegalStateException("not cross-fighter: " + p.effect.kind());
                    }
                }
            }
            for (Side side : sides.values()) {
                for (Stat stat : Stat.values()) {
                    int change = delta.get(side.side).getOrDefault(stat, 0);
                    if (change == 0) {
                        continue;
                    }
                    int old = before.get(side.side).get(stat);
                    int after = old + change;
                    boolean capped = after < 0;
                    side.set(stat, Math.max(0, after));
                    steps.add(new StepV3.CrossTransformationApplied(side.side, stat, old, side.get(stat), capped));
                }
            }
        }

        private static int take(Map<PlayerSide, Map<Stat, Integer>> budget, PlayerSide side, Stat stat, int wanted) {
            int available = budget.get(side).get(stat);
            int moved = Math.min(wanted, available);
            budget.get(side).put(stat, available - moved);
            return moved;
        }

        /** A change within the running budget: a loss never exceeds what the budget still holds. */
        private static int change(Map<PlayerSide, Map<Stat, Integer>> budget, PlayerSide side, Stat stat, int delta) {
            return delta >= 0 ? delta : -take(budget, side, stat, -delta);
        }

        private static void add(Map<PlayerSide, Map<Stat, Integer>> delta, PlayerSide side, Stat stat, int amount) {
            delta.get(side).merge(stat, amount, Integer::sum);
        }

        // ------------------------------------------------------------------ R8–R10

        private boolean countersUnderActiveCycle(Stance stance, Stance opponent) {
            return cycleReversed ? opponent.counters(stance) : stance.counters(opponent);
        }

        private void powerAndCounters() {
            for (Side side : sides.values()) {
                CharacterStats stats = side.current();
                side.baseTotal = stats.total();
                side.stanceStat = stats.get(side.finalStance.matchingStat());
                side.power = side.baseTotal + side.stanceStat;
                steps.add(new StepV3.BasePowerCalculated(side.side, stats, side.finalStance, side.baseTotal,
                        side.stanceStat, side.baseTotal + side.stanceStat));
            }
            for (Side side : sides.values()) {
                Stance opponent = sides.get(side.side.opponent()).finalStance;
                if (!countersUnderActiveCycle(side.finalStance, opponent)) {
                    continue;
                }
                side.countered = true;
                if (side.counterCancelled) {
                    steps.add(new StepV3.CounterBonusWithheld(side.side, side.finalStance, opponent, cycleReversed));
                    continue;
                }
                side.counterBonus = Math.max(0, setup.counterBonus() + side.counterChange);
                int before = side.power;
                side.power += side.counterBonus;
                steps.add(new StepV3.CounterBonusApplied(side.side, side.finalStance, opponent, cycleReversed,
                        side.counterBonus, before, side.power));
            }
        }

        private PlayerSide compare() {
            Side one = sides.get(PlayerSide.PLAYER_ONE);
            Side two = sides.get(PlayerSide.PLAYER_TWO);
            PlayerSide winner;
            if (one.power != two.power) {
                winner = one.power > two.power ? PlayerSide.PLAYER_ONE : PlayerSide.PLAYER_TWO;
            } else {
                int speedOne = one.get(Stat.SPEED);
                int speedTwo = two.get(Stat.SPEED);
                if (speedOne != speedTwo) {
                    winner = speedOne > speedTwo ? PlayerSide.PLAYER_ONE : PlayerSide.PLAYER_TWO;
                    tieBreak = TieBreak.FINAL_SPEED;
                } else {
                    winner = setup.priorityHolder();
                    tieBreak = TieBreak.PRIORITY_MARKER;
                }
                steps.add(new StepV3.TieBroken(tieBreak, winner, speedOne, speedTwo, setup.priorityHolder()));
            }
            steps.add(new StepV3.WinnerDeclared(winner, sides.get(winner).power, sides.get(winner.opponent()).power));
            return winner;
        }

        // ------------------------------------------------------------------ the condition view

        private final class View implements ConditionView {
            private final PlayerSide subject;

            View(PlayerSide subject) {
                this.subject = subject;
            }

            private Side of(Subject whose) {
                return sides.get(whose == Subject.OWN ? subject : subject.opponent());
            }

            @Override
            public String ownFaction() {
                return of(Subject.OWN).faction();
            }

            @Override
            public String opponentFaction() {
                return of(Subject.OPPONENT).faction();
            }

            @Override
            public CharacterStats baseStats(Subject subject) {
                return of(subject).base;
            }

            @Override
            public CharacterStats currentStats(Subject subject) {
                if (!statsFinal) {
                    throw new IllegalStateException("current stats are read only from checkpoint AFTER_STATS on");
                }
                return of(subject).current();
            }

            @Override
            public Stance submittedStance(Subject subject) {
                return of(subject).setup.stance();
            }

            @Override
            public Stance finalStance(Subject subject) {
                if (!stancesFinal) {
                    throw new IllegalStateException("final stances are read only from checkpoint AFTER_STANCES on");
                }
                return of(subject).finalStance;
            }

            @Override
            public boolean counters(Subject subject) {
                Side side = of(subject);
                Side other = sides.get(side.side.opponent());
                return countersUnderActiveCycle(finalStanceOf(side), finalStanceOf(other));
            }

            private Stance finalStanceOf(Side side) {
                if (!stancesFinal) {
                    throw new IllegalStateException("counters are known only from checkpoint AFTER_STANCES on");
                }
                return side.finalStance;
            }

            @Override
            public String eventId() {
                return setup.event().id();
            }

            @Override
            public String eventCategory() {
                return setup.event().category();
            }

            @Override
            public Set<String> eventTags() {
                return setup.event().tags();
            }

            @Override
            public List<String> ownRosterFactions() {
                return of(Subject.OWN).setup.rosterFactions();
            }

            @Override
            public List<HistoryEntry> ownHistory() {
                return of(Subject.OWN).setup.history();
            }

            @Override
            public List<HistoryEntry> opponentHistory() {
                return of(Subject.OPPONENT).setup.history();
            }

            @Override
            public int ownWins() {
                return of(Subject.OWN).setup.wins();
            }

            @Override
            public int opponentWins() {
                return of(Subject.OPPONENT).setup.wins();
            }

            @Override
            public int duelNumber() {
                return setup.duelNumber();
            }

            @Override
            public Optional<String> magicCategory(Subject subject) {
                SourceDefinition magic = of(subject).setup.magic();
                return magic == null ? Optional.empty() : Optional.of(magic.category() == null ? "" : magic.category());
            }
        }
    }

    // =====================================================================================
    // Working records
    // =====================================================================================

    /** A candidate source of this duel (R1). */
    private static final class Candidate {
        private final SourceDefinition definition;
        private final PlayerSide controller;
        private final SourceRef ref;
        private boolean suppressed;
        private int amplification;

        Candidate(SourceDefinition definition, PlayerSide controller) {
            this.definition = definition;
            this.controller = controller;
            this.ref = new SourceRef(definition.id(), definition.name(), definition.kind(), controller);
        }
    }

    /** A protection or redirection with its remaining charges. */
    private static final class Charge {
        private final SourceRef source;
        private final Set<InterceptKind> kinds;
        private int remaining;

        Charge(SourceRef source, int charges, Set<InterceptKind> kinds) {
            this.source = source;
            this.kinds = kinds;
            this.remaining = charges;
        }

        boolean covers(Pending p) {
            return remaining > 0 && kinds.contains(p.effect.interceptKind());
        }
    }

    /** A triggered effect on its way through the phases; its ledger record. */
    private static final class Pending {
        private final int id;
        private final Candidate candidate;
        private final int clauseIndex;
        private final int printedIndex;
        private final EffectSpec effect;
        private final PlayerSide controller;
        private final PlayerSide target;
        private final PlayerSide originalController;
        private int amount;
        private Map<Stat, Integer> amounts;
        private EffectOutcome outcome;
        private Integer redirectedTo;
        private Integer redirectedFrom;

        Pending(int id, Candidate candidate, int clauseIndex, int printedIndex, EffectSpec effect,
                PlayerSide controller, PlayerSide target) {
            this.id = id;
            this.candidate = candidate;
            this.clauseIndex = clauseIndex;
            this.printedIndex = printedIndex;
            this.effect = effect;
            this.controller = controller;
            this.target = target;
            this.originalController = controller;
        }

        EffectRecord record() {
            return new EffectRecord(id, candidate.ref, clauseIndex, printedIndex, effect.kind(), originalController,
                    target, outcome, redirectedTo, redirectedFrom);
        }
    }

    /** One side's working state. */
    private static final class Side {
        private final PlayerSide side;
        private final SideSetup setup;
        private final CharacterStats base;
        private final Map<Stat, Integer> values = new EnumMap<>(Stat.class);
        private final EnumSet<Stat> multiplied = EnumSet.noneOf(Stat.class);
        private final List<Charge> shields = new ArrayList<>();
        private final List<Charge> redirects = new ArrayList<>();
        private SourceRef lock;
        private boolean eventRemoved;
        private Stance finalStance;
        private boolean counterCancelled;
        private int counterChange;
        private boolean countered;
        private int counterBonus;
        private int baseTotal;
        private int stanceStat;
        private int directPower;
        private int power;

        Side(PlayerSide side, SideSetup setup) {
            this.side = side;
            this.setup = setup;
            this.base = setup.fighter().stats();
            for (Stat stat : Stat.values()) {
                values.put(stat, base.get(stat));
            }
            this.finalStance = setup.stance();
        }

        String faction() {
            return setup.fighter().faction();
        }

        int get(Stat stat) {
            return values.get(stat);
        }

        void set(Stat stat, int value) {
            values.put(stat, value);
        }

        void add(int effectId, SourceRef source, Stat stat, int amount, List<StepV3> steps) {
            int before = values.get(stat);
            values.put(stat, before + amount);
            steps.add(new StepV3.StatModified(effectId, side, source, stat, amount, before, before + amount));
        }

        /** The stat floor (LOCKED rule kept): summed additive values are floored at 0 once. */
        void floor(List<StepV3> steps) {
            for (Stat stat : Stat.values()) {
                int value = values.get(stat);
                if (value < 0) {
                    steps.add(new StepV3.StatFloored(side, stat, value));
                    values.put(stat, 0);
                }
            }
        }

        CharacterStats current() {
            return new CharacterStats(values.get(Stat.ATTACK), values.get(Stat.DEFENSE), values.get(Stat.SPEED));
        }

        FighterResultV3 result() {
            return new FighterResultV3(side, setup.fighter().id(), base, current(), setup.stance(), finalStance,
                    baseTotal, stanceStat, countered, counterBonus, counterCancelled, directPower, power);
        }
    }
}
