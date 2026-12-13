package com.arcclash.backend.simulation;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.v3.cpu.ladder.CpuDifficulty;
import com.arcclash.backend.game.v3.cpu.ladder.CpuPersonality;
import com.arcclash.backend.game.v3.cpu.ladder.ExpertVariants;
import com.arcclash.backend.game.v3.cpu.ladder.LadderStrategyId;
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
import java.util.List;
import java.util.Locale;
import java.util.stream.IntStream;

/**
 * The E7 Expert refinement experiment (opt-in, measurement only). Every variant plays the same
 * mirrored rotation (both draft worlds, both seats, the 24 CPU decks) on the same seeds against
 * {@code cpu2-hard-<personality>}, so a variant's difference to the baseline variant is paired by
 * seed. A seed is the unit of the interval: per seed the variant's set wins minus the baseline's over
 * the same 4 sets; the mean difference gets a normal 95% interval from the per-seed differences.
 * Head-to-head games of each variant against the baseline are reported too.
 *
 * <pre>
 * ./mvnw test -Dtest=ExpertRefinementExperiment -Dsimulation.expert.seeds=250 -Dsimulation.expert.master=7001
 *     "-Dsimulation.expert.variants=M,MS,ME" [-Dsimulation.expert.base=initial] [-Dsimulation.expert.personality=adaptive]
 *     -Djacoco.skip=true
 * </pre>
 * The tuning runs used master seed 7001; the final evaluation uses a fresh master seed that no tuning
 * run touched. Writes {@code target/simulation/cpu/expert-<master>.md}.
 */
@EnabledIfSystemProperty(named = "simulation.expert.seeds", matches = "[1-9][0-9]*")
class ExpertRefinementExperiment {

    record Interval(double mean, double half, int n) {
        String percent() {
            return String.format(Locale.ROOT, "%.1f%% ± %.1f", 100 * mean, 100 * half);
        }

        String points() {
            return String.format(Locale.ROOT, "%+.1f ± %.1f points", 100 * mean, 100 * half);
        }
    }

    static Interval interval(double[] values) {
        int n = values.length;
        double mean = 0;
        for (double v : values) {
            mean += v;
        }
        mean /= n;
        double ss = 0;
        for (double v : values) {
            ss += (v - mean) * (v - mean);
        }
        double se = n > 1 ? Math.sqrt(ss / (n - 1) / n) : Double.NaN;
        return new Interval(mean, 1.96 * se, n);
    }

    /** Per seed: the focal strategy's set-win share over the 4 mirrored sets. */
    static double[] perSeed(V3QuickDuel simulator, DeckPlan decks, V3Strategy focal, V3Strategy other, long master,
                            int seeds) {
        double[] result = new double[seeds];
        IntStream.range(0, seeds).parallel().forEach(index -> {
            int wins = 0;
            int games = 0;
            for (V3QuickDuel.GameSetup setup : V3SimulationRunner.rotation(new Pairing(focal, other),
                    SeedWorld.of(master, index), decks)) {
                V3QuickDuel.Game game = simulator.play(setup);
                PlayerSide side = game.strategies().playerOne().equals(focal.id())
                        ? PlayerSide.PLAYER_ONE : PlayerSide.PLAYER_TWO;
                wins += game.winner() == side ? 1 : 0;
                games++;
            }
            result[index] = wins / (double) games;
        });
        return result;
    }

    @Test
    void compare() throws IOException {
        int seeds = Integer.parseInt(System.getProperty("simulation.expert.seeds"));
        long master = Long.parseLong(System.getProperty("simulation.expert.master", "7001"));
        String base = System.getProperty("simulation.expert.base", "initial");
        List<String> variants = List.of(System.getProperty("simulation.expert.variants", "standard").split(","));
        CpuPersonality personality = CpuPersonality.fromId(System.getProperty("simulation.expert.personality",
                "adaptive")).orElseThrow();
        DevelopmentPack pack = CpuLadderSimulation.pack();
        V3QuickDuel simulator = new V3QuickDuel(pack.ruleset());
        DeckPlan decks = CpuLadderSimulation.cpuDecks(pack);
        LadderStrategyId expert = new LadderStrategyId(CpuDifficulty.EXPERT, personality);
        V3Strategy hard = CpuLadderSimulation.ladder(CpuDifficulty.HARD, personality);
        V3Strategy baseline = new LadderV3Strategy(ExpertVariants.of(expert, base, "expert-" + base));

        long started = System.nanoTime();
        double[] baseVsHard = perSeed(simulator, decks, baseline, hard, master, seeds);
        StringBuilder md = new StringBuilder("# Expert refinement experiment, master seed ").append(master)
                .append("\n\n> ").append(seeds).append(" seeds × 4 mirrored sets per row (").append(4 * seeds)
                .append(" sets), ").append(personality.id()).append(" personality, both seats on the 24 CPU decks of `")
                .append(pack.id()).append("`. 95% intervals with the seed as the unit; differences are paired by seed.")
                .append("\n\n| Variant | Against Hard | Difference to `").append(base)
                .append("` against Hard (paired) | Head-to-head against `").append(base).append("` |\n|---|---|---|---|\n")
                .append("| ").append(base).append(" | ").append(interval(baseVsHard).percent()).append(" | — | — |\n");
        System.out.printf(Locale.ROOT, "%-8s vs hard %s%n", base, interval(baseVsHard).percent());
        List<String> rows = new ArrayList<>();
        for (String variant : variants) {
            V3Strategy candidate = new LadderV3Strategy(ExpertVariants.of(expert, variant, "expert-" + variant));
            double[] vsHard = perSeed(simulator, decks, candidate, hard, master, seeds);
            double[] difference = new double[seeds];
            for (int i = 0; i < seeds; i++) {
                difference[i] = vsHard[i] - baseVsHard[i];
            }
            double[] headToHead = perSeed(simulator, decks, candidate, baseline, master + 1, seeds);
            String row = "| " + variant + " | " + interval(vsHard).percent() + " | "
                    + interval(difference).points() + " | " + interval(headToHead).percent() + " |";
            rows.add(row);
            System.out.println(row);
        }
        rows.forEach(r -> md.append(r).append("\n"));
        md.append(String.format(Locale.ROOT, "%nRun time %.0f s.%n", (System.nanoTime() - started) / 1e9));
        Path dir = Path.of("target", "simulation", "cpu");
        Files.createDirectories(dir);
        Files.writeString(dir.resolve("expert-" + master + ".md"), md.toString(), StandardCharsets.UTF_8);
    }
}
