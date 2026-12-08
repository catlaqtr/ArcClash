package com.arcclash.backend.game.v3.engine;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.duel.TieBreak;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.RandomContent;
import com.arcclash.backend.game.v3.model.SourceKind;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Acceptance criterion 8 of the E2 plan: seeded, randomized content and choices (thousands of
 * duels with every condition and effect kind) against the invariants of contract v3:
 * <ul>
 *     <li>termination and determinism: the same inputs and random stream give the same resolution;</li>
 *     <li>stats are never negative, the counter bonus never below 0, exactly one winner;</li>
 *     <li>every collected effect is accounted for: each ledger record has one outcome and the log has
 *         the matching step;</li>
 *     <li>seat symmetry: exchanging the seats, with the equivalent random draws (the same draws
 *         reordered as the swapped seats consume them), mirrors the outcome. With the priority
 *         marker following its player the mirror is exact; with the marker left on the same seat
 *         only a full tie (decided by the marker) may differ, and then the marker holder wins.</li>
 * </ul>
 */
public class DuelEngineV3InvariantTest {

    private static final int DUELS = 5_000;
    private final DuelEngineV3 engine = new DuelEngineV3();

    @Test
    void randomizedDuelsSatisfyEveryInvariant() {
        RandomContent content = new RandomContent(20261206L);
        Map<String, Integer> outcomes = new HashMap<>();
        int ties = 0;
        int randomDraws = 0;
        for (int i = 0; i < DUELS; i++) {
            DuelSetupV3 setup = content.duel();
            long seed = 1_000L + i;
            ResolutionV3 result = engine.resolve(setup, new SeededRandomSource(seed));

            assertThat(engine.resolve(setup, new SeededRandomSource(seed))).as("deterministic, duel %d", i)
                    .isEqualTo(result);
            assertBounded(result);
            assertAccounted(result);
            assertMirrored(engine, setup, result, i);

            result.effects().forEach(record -> outcomes.merge(record.outcome().name(), 1, Integer::sum));
            ties += result.tieBreak() == TieBreak.NONE ? 0 : 1;
            randomDraws += result.randomOutcomes().size();
        }
        // The generator reaches every outcome, ties and random draws: the invariants were exercised.
        assertThat(outcomes.keySet()).containsExactlyInAnyOrder("APPLIED", "NEGATED", "BLOCKED_BY_LOCK", "REDIRECTED",
                "WITHOUT_EFFECT");
        assertThat(ties).isPositive();
        assertThat(randomDraws).isPositive();
    }

    public static void assertBounded(ResolutionV3 result) {
        for (FighterResultV3 fighter : List.of(result.playerOne(), result.playerTwo())) {
            for (Stat stat : Stat.values()) {
                assertThat(fighter.finalStats().get(stat)).isNotNegative();
            }
            assertThat(fighter.counterBonus()).isNotNegative();
            assertThat(fighter.power()).isEqualTo(fighter.baseTotal() + fighter.stanceStatValue() + fighter.counterBonus()
                    + fighter.directPowerModifier());
        }
        assertThat(result.steps().stream().filter(StepV3.WinnerDeclared.class::isInstance)).hasSize(1);
        int winner = result.side(result.winner()).power();
        int loser = result.side(result.loser()).power();
        assertThat(winner).isGreaterThanOrEqualTo(loser);
        assertThat(result.tieBreak() == TieBreak.NONE).isEqualTo(winner != loser);
    }

    /** Every effect has exactly one outcome, and the log has the step for it. */
    public static void assertAccounted(ResolutionV3 result) {
        Map<Integer, EffectRecord> byId = result.effects().stream()
                .collect(Collectors.toMap(EffectRecord::effectId, record -> record));
        assertThat(byId).hasSameSizeAs(result.effects());
        Map<EffectOutcome, Long> counted = result.effects().stream()
                .collect(Collectors.groupingBy(EffectRecord::outcome, Collectors.counting()));
        assertThat(count(result, StepV3.EffectNegated.class)).isEqualTo(counted.getOrDefault(EffectOutcome.NEGATED, 0L));
        assertThat(count(result, StepV3.StanceChangeBlocked.class))
                .isEqualTo(counted.getOrDefault(EffectOutcome.BLOCKED_BY_LOCK, 0L));
        assertThat(count(result, StepV3.EffectRedirected.class)).isEqualTo(counted.getOrDefault(EffectOutcome.REDIRECTED, 0L));
        assertThat(count(result, StepV3.EffectWithoutEffect.class))
                .isEqualTo(counted.getOrDefault(EffectOutcome.WITHOUT_EFFECT, 0L));
        Set<Integer> stepIds = result.steps().stream().map(DuelEngineV3InvariantTest::effectId)
                .filter(id -> id != null).collect(Collectors.toSet());
        for (EffectRecord record : result.effects()) {
            if (record.redirectedTo() != null) {
                assertThat(byId.get(record.redirectedTo()).redirectedFrom()).isEqualTo(record.effectId());
                assertThat(byId.get(record.redirectedTo()).redirectedTo()).as("never redirected twice").isNull();
            }
            boolean setup = Set.of("SHIELD", "REDIRECT", "STANCE_LOCK", "COUNTER_CYCLE_REVERSE").contains(record.kind());
            if (!setup) {
                assertThat(stepIds).as("a step for effect %d", record.effectId()).contains(record.effectId());
            }
        }
    }

    private static long count(ResolutionV3 result, Class<? extends StepV3> type) {
        return result.steps().stream().filter(type::isInstance).count();
    }

    private static Integer effectId(StepV3 step) {
        return switch (step) {
            case StepV3.StatModified s -> s.effectId();
            case StepV3.StatsSwapped s -> s.effectId();
            case StepV3.StatConverted s -> s.effectId();
            case StepV3.StatMultiplied s -> s.effectId();
            case StepV3.StatStolen s -> s.effectId();
            case StepV3.StatsEqualized s -> s.effectId();
            case StepV3.StanceChanged s -> s.effectId();
            case StepV3.CounterBonusCancelled s -> s.effectId();
            case StepV3.CounterBonusChanged s -> s.effectId();
            case StepV3.PowerModified s -> s.effectId();
            case StepV3.EffectNegated s -> s.effectId();
            case StepV3.StanceChangeBlocked s -> s.effectId();
            case StepV3.EffectRedirected s -> s.effectId();
            case StepV3.EffectWithoutEffect s -> s.effectId();
            default -> null;
        };
    }

    // ---------------------------------------------------------------- seat symmetry

    public static void assertMirrored(DuelEngineV3 engine, DuelSetupV3 setup, ResolutionV3 result, int index) {
        // The marker follows its player: an exact mirror.
        ResolutionV3 swapped = engine.resolve(setup.seatsSwapped(), mirroredDraws(result));
        assertMirror(result, swapped, index);
        assertThat(swapped.winner()).as("duel %d", index).isEqualTo(result.winner().opponent());

        // The marker stays on its seat: only a full tie may go the other way, to the marker's seat.
        DuelSetupV3 seatBound = new DuelSetupV3(setup.counterBonus(), setup.event(), setup.playerTwo(), setup.playerOne(),
                setup.duelNumber(), setup.priorityHolder());
        ResolutionV3 bound = engine.resolve(seatBound, mirroredDraws(result));
        assertMirror(result, bound, index);
        if (result.tieBreak() == TieBreak.PRIORITY_MARKER) {
            assertThat(bound.winner()).isEqualTo(setup.priorityHolder());
        } else {
            assertThat(bound.winner()).isEqualTo(result.winner().opponent());
        }
    }

    private static void assertMirror(ResolutionV3 result, ResolutionV3 swapped, int index) {
        assertThat(swapped.tieBreak()).as("duel %d", index).isEqualTo(result.tieBreak());
        assertThat(swapped.counterCycleReversed()).isEqualTo(result.counterCycleReversed());
        for (PlayerSide side : PlayerSide.values()) {
            FighterResultV3 original = result.side(side);
            FighterResultV3 mirror = swapped.side(side.opponent());
            assertThat(mirror.finalStats()).as("duel %d %s", index, side).isEqualTo(original.finalStats());
            assertThat(mirror.finalStance()).isEqualTo(original.finalStance());
            assertThat(mirror.power()).isEqualTo(original.power());
            assertThat(mirror.counterBonus()).isEqualTo(original.counterBonus());
            assertThat(mirror.counterBonusCancelled()).isEqualTo(original.counterBonusCancelled());
        }
        assertThat(outcomes(swapped)).isEqualTo(outcomes(result));
    }

    private static Map<String, Long> outcomes(ResolutionV3 result) {
        return result.effects().stream().collect(Collectors.groupingBy(record -> record.source().id() + ":" + record.kind()
                + ":" + record.outcome(), Collectors.counting()));
    }

    /**
     * The original draws in the order the swapped duel consumes them. Clause stages draw the event's
     * choices first (by subject fighter), then each controller's; the stance phase draws fighter by
     * fighter. The seats are exchanged, so the other side's draws come first; within a side the
     * order is the same (it never depends on the seat).
     */
    static RandomSource mirroredDraws(ResolutionV3 original) {
        List<StepV3.RandomOutcome> ordered = new ArrayList<>();
        for (StepV3.RandomStage stage : StepV3.RandomStage.values()) {
            Comparator<StepV3.RandomOutcome> order = stage == StepV3.RandomStage.STANCE_PHASE
                    ? Comparator.comparingInt(draw -> 0)
                    : Comparator.comparingInt(draw -> draw.source().kind() == SourceKind.EVENT ? 0 : 1);
            original.randomOutcomes().stream().filter(draw -> draw.stage() == stage)
                    .sorted(order.thenComparingInt(draw -> draw.side() == PlayerSide.PLAYER_TWO ? 0 : 1))
                    .forEach(ordered::add);
        }
        int[] next = {0};
        return bound -> {
            StepV3.RandomOutcome draw = ordered.get(next[0]++);
            assertThat(draw.bound()).as("equivalent draw").isEqualTo(bound);
            return draw.value();
        };
    }
}
