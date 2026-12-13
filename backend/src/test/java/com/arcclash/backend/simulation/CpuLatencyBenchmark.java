package com.arcclash.backend.simulation;

import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.cpu.ladder.CpuDifficulty;
import com.arcclash.backend.game.v3.cpu.ladder.CpuPersonality;
import com.arcclash.backend.game.v3.cpu.ladder.LadderStrategyId;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.ruleset.development.DevelopmentPack;
import com.arcclash.backend.simulation.V3SimulationRunner.DeckPlan;
import com.arcclash.backend.simulation.V3SimulationRunner.Pairing;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;

/**
 * E7 latency measurement (opt-in; expansion specification 12.4, plan section 8). Times every decision
 * of every difficulty over complete Quick Duel sets on the complete development collection (CPU decks,
 * all six personalities), single-threaded after a warm-up, from the CPU's input views to its answer:
 * view construction, the opponent model, every hypothetical duel on the real engine and the choice.
 * Budgets are counts, so the times are a property of this machine; the decisions are not.
 *
 * <pre>
 * ./mvnw test -Dtest=CpuLatencyBenchmark -Dsimulation.cpu.latency=40 -Djacoco.skip=true
 * </pre>
 * Writes {@code target/simulation/cpu/latency.md}. {@code CpuTurnsLatencyBenchmark} times the
 * application path (CpuTurns building the views from stored match rows).
 */
@EnabledIfSystemProperty(named = "simulation.cpu.latency", matches = "[1-9][0-9]*")
class CpuLatencyBenchmark {
    static final Map<CpuDifficulty, Double> TARGET_P95_MS = Map.of(CpuDifficulty.BEGINNER, 20.0,
            CpuDifficulty.EASY, 20.0, CpuDifficulty.NORMAL, 20.0, CpuDifficulty.HARD, 100.0, CpuDifficulty.EXPERT, 300.0);

    /** Times each call of the wrapped strategy into the named series. */
    static final class Timed implements V3Strategy {
        final V3Strategy inner;
        final Map<String, List<Long>> series;
        boolean recording;

        Timed(V3Strategy inner, Map<String, List<Long>> series) {
            this.inner = inner;
            this.series = series;
        }

        private <T> T time(String kind, Supplier<T> call) {
            long started = System.nanoTime();
            T result = call.get();
            if (recording) {
                long elapsed = System.nanoTime() - started;
                series.computeIfAbsent(kind, k -> new ArrayList<>()).add(elapsed);
                series.computeIfAbsent("all decisions", k -> new ArrayList<>()).add(elapsed);
            }
            return result;
        }

        @Override
        public String id() {
            return inner.id();
        }

        @Override
        public CharacterCard draftPick(List<CharacterCard> offer, List<CharacterCard> ownRosterSoFar,
                                       ContentRuleset ruleset, SynergyCatalog catalog, RandomSource random) {
            return time("draft pick", () -> inner.draftPick(offer, ownRosterSoFar, ruleset, catalog, random));
        }

        @Override
        public CharacterCard draftPick(DraftInput input, RandomSource random) {
            return time("draft pick", () -> inner.draftPick(input, random));
        }

        @Override
        public List<SourceDefinition> selectMagic(List<SourceDefinition> deckMagic, List<CharacterCard> ownRoster,
                                                  RandomSource random) {
            return time("magic selection", () -> inner.selectMagic(deckMagic, ownRoster, random));
        }

        @Override
        public List<SourceDefinition> selectMagic(MagicInput input, RandomSource random) {
            return time("magic selection", () -> inner.selectMagic(input, random));
        }

        @Override
        public Commitment commit(SeatView view, RandomSource random) {
            return time("duel " + view.duelNumber(), () -> time("duel commitment", () -> inner.commit(view, random)));
        }

        @Override
        public SourceDefinition chooseEvent(List<SourceDefinition> offered, SeatView view, RandomSource random) {
            return time("event choice", () -> inner.chooseEvent(offered, view, random));
        }
    }

    static double percentile(long[] sorted, double p) {
        if (sorted.length == 0) {
            return Double.NaN;
        }
        int index = (int) Math.ceil(p * sorted.length) - 1;
        return sorted[Math.max(0, Math.min(sorted.length - 1, index))] / 1e6;
    }

    @Test
    void measure() throws IOException {
        int seeds = Integer.parseInt(System.getProperty("simulation.cpu.latency"));
        DevelopmentPack pack = CpuLadderSimulation.pack();
        V3QuickDuel simulator = new V3QuickDuel(pack.ruleset());
        DeckPlan decks = CpuLadderSimulation.cpuDecks(pack);
        V3Strategy opponent = CpuLadderSimulation.ladder(CpuDifficulty.HARD, CpuPersonality.ADAPTIVE);
        Map<CpuDifficulty, Map<String, List<Long>>> results = new LinkedHashMap<>();
        for (CpuDifficulty difficulty : CpuDifficulty.values()) {
            Map<String, List<Long>> series = new LinkedHashMap<>();
            for (CpuPersonality personality : CpuPersonality.values()) {
                Timed timed = new Timed(LadderV3Strategy.of(new LadderStrategyId(difficulty, personality)), series);
                for (int index = 0; index < seeds + 3; index++) {
                    timed.recording = index >= 3; // the first seeds warm the JIT up
                    for (V3QuickDuel.GameSetup setup : V3SimulationRunner.rotation(new Pairing(timed, opponent),
                            SeedWorld.of(CpuLadderSimulation.DEFAULT_MASTER_SEED + 99, index), decks)) {
                        simulator.play(setup);
                    }
                }
            }
            results.put(difficulty, series);
            long[] all = sorted(series.get("all decisions"));
            System.out.printf(Locale.ROOT, "%-8s decisions %6d  p50 %7.2f ms  p95 %7.2f ms  max %7.2f ms%n",
                    difficulty.id(), all.length, percentile(all, 0.5), percentile(all, 0.95), percentile(all, 1.0));
        }
        StringBuilder md = new StringBuilder("# E7 CPU decision latency\n\n");
        md.append("> Measured on the development machine, single-threaded after a warm-up: `").append(seeds)
                .append("` seeds × 4 sets × 6 personalities per difficulty against cpu2-hard-adaptive, both seats on")
                .append(" the 24 CPU decks of `").append(pack.id()).append("`. Each time runs from the CPU's input")
                .append(" views to its answer (view construction, opponent model, every hypothetical duel on the")
                .append(" real engine). Java ").append(System.getProperty("java.version")).append(", ")
                .append(Runtime.getRuntime().availableProcessors()).append(" processors.\n\n")
                .append("| Difficulty | Decision | Count | p50 ms | p95 ms | p99 ms | max ms | Target p95 | Met |\n")
                .append("|---|---|---|---|---|---|---|---|---|\n");
        results.forEach((difficulty, series) -> series.forEach((kind, values) -> {
            long[] s = sorted(values);
            double target = TARGET_P95_MS.get(difficulty);
            double p95 = percentile(s, 0.95);
            md.append(String.format(Locale.ROOT, "| %s | %s | %d | %.2f | %.2f | %.2f | %.2f | %s | %s |%n",
                    difficulty.id(), kind, s.length, percentile(s, 0.5), p95, percentile(s, 0.99),
                    percentile(s, 1.0), kind.equals("all decisions") || kind.equals("duel commitment")
                            ? String.format(Locale.ROOT, "≤ %.0f", target) : "", kind.equals("all decisions")
                            || kind.equals("duel commitment") ? (p95 <= target ? "yes" : "**no**") : ""));
        }));
        Path dir = Path.of("target", "simulation", "cpu");
        Files.createDirectories(dir);
        Files.writeString(dir.resolve("latency.md"), md.toString(), StandardCharsets.UTF_8);
        System.out.println("Report written to " + dir.toAbsolutePath().resolve("latency.md"));
    }

    private static long[] sorted(List<Long> values) {
        long[] s = values.stream().mapToLong(Long::longValue).toArray();
        Arrays.sort(s);
        return s;
    }
}
