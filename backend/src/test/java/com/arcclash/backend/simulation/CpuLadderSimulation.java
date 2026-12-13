package com.arcclash.backend.simulation;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.cpu.ladder.CpuDifficulty;
import com.arcclash.backend.game.v3.cpu.ladder.CpuPersonality;
import com.arcclash.backend.game.v3.cpu.ladder.LadderStrategyId;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SynergyShape;
import com.arcclash.backend.ruleset.development.CpuDeck;
import com.arcclash.backend.ruleset.development.DevelopmentPack;
import com.arcclash.backend.simulation.V3QuickDuel.DeckChoice;
import com.arcclash.backend.simulation.V3QuickDuel.DuelRecord;
import com.arcclash.backend.simulation.V3QuickDuel.Game;
import com.arcclash.backend.simulation.V3SimulationRunner.DeckPlan;
import com.arcclash.backend.simulation.V3SimulationRunner.Pairing;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Predicate;
import java.util.stream.LongStream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The E7 CPU evaluation suite (opt-in, measurement only; expansion specification 12, plan
 * {@code docs/plans/expansion-e7-advanced-cpu.md}). Plays complete Quick Duel sets on the complete
 * development collection with both seats drawing one of the 24 CPU decks, in the mirrored rotation of
 * harness v2 (each seed: both draft worlds and both seats for each strategy, so seat, marker, deck and
 * draft luck cancel out), and reports cluster-robust 95% intervals (a seed is a cluster).
 *
 * <pre>
 * ./mvnw test -Dtest=CpuLadderSimulation -Dsimulation.cpu.seeds=500 -Djacoco.skip=true [-Dsimulation.masterSeed=2026121207]
 * </pre>
 * {@code -Dsimulation.cpu.only=<regex>} runs only the matches whose label matches (no report).
 * Writes {@code target/simulation/cpu/report.md}. Never a reason to change content (CLAUDE.md).
 */
@EnabledIfSystemProperty(named = "simulation.cpu.seeds", matches = "[1-9][0-9]*")
class CpuLadderSimulation {
    static final long DEFAULT_MASTER_SEED = 2026121207L;
    static final String BASE = "/content/development/dev-e5-wave4/";

    // ------------------------------------------------------------ statistics

    /** Ratio sums per seed (cluster) for a cluster-robust standard error. */
    static final class Ratio {
        final List<double[]> clusters = new ArrayList<>();

        void add(double num, double den) {
            clusters.add(new double[]{num, den});
        }

        double num() {
            return clusters.stream().mapToDouble(c -> c[0]).sum();
        }

        double den() {
            return clusters.stream().mapToDouble(c -> c[1]).sum();
        }

        double estimate() {
            return den() == 0 ? Double.NaN : num() / den();
        }

        double halfWidth() {
            int k = clusters.size();
            double den = den();
            if (k < 2 || den == 0) {
                return Double.NaN;
            }
            double r = estimate();
            double s = clusters.stream().mapToDouble(c -> (c[0] - r * c[1]) * (c[0] - r * c[1])).sum();
            double meanDen = den / k;
            return 1.96 * Math.sqrt(s / ((double) k * (k - 1))) / meanDen;
        }

        String percent() {
            return den() == 0 ? "—" : String.format(Locale.ROOT, "%.1f%% ± %.1f", 100 * estimate(), 100 * halfWidth());
        }

        String mean() {
            return den() == 0 ? "—" : String.format(Locale.ROOT, "%.2f ± %.2f", estimate(), halfWidth());
        }
    }

    /** One seed's observations, merged into {@link Tally} keyed ratios. */
    static final class SeedTally {
        final Map<String, double[]> values = new HashMap<>();

        void add(String key, double num, double den) {
            double[] v = values.computeIfAbsent(key, k -> new double[2]);
            v[0] += num;
            v[1] += den;
        }

        void yes(String key, boolean hit) {
            add(key, hit ? 1 : 0, 1);
        }
    }

    static final class Tally {
        final Map<String, Ratio> ratios = new TreeMap<>();
        long games;

        synchronized void merge(SeedTally seed, int games) {
            this.games += games;
            seed.values.forEach((key, v) -> ratios.computeIfAbsent(key, k -> new Ratio()).add(v[0], v[1]));
        }

        Ratio get(String key) {
            return ratios.getOrDefault(key, new Ratio());
        }
    }

    // ------------------------------------------------------------ setup

    record Match(String section, V3Strategy focal, V3Strategy other) {
        Pairing pairing() {
            return new Pairing(focal, other);
        }

        String label() {
            return focal.id() + " vs " + other.id();
        }
    }

    static V3Strategy ladder(CpuDifficulty difficulty, CpuPersonality personality) {
        return LadderV3Strategy.of(new LadderStrategyId(difficulty, personality));
    }

    static DevelopmentPack pack() throws IOException {
        return DevelopmentPack.read(Wave1Simulation.resource(BASE + "ruleset.json"),
                Wave1Simulation.resource(BASE + "pack.json"), Wave1Simulation.resource(BASE + "cpu-decks.json"));
    }

    /** Each seat world draws one of the CPU decks from its own deck stream; the label is the deck id. */
    static DeckPlan cpuDecks(DevelopmentPack pack) {
        List<CpuDeck> decks = pack.cpuDecks();
        return DeckPlan.choosing("the 24 E7 CPU decks, one per seat world", random -> {
            CpuDeck deck = decks.get(random.nextInt(decks.size()));
            return new DeckChoice(deck.id(), deck.deck());
        });
    }

    static List<Match> matches() {
        List<Match> matches = new ArrayList<>();
        CpuDifficulty[] d = CpuDifficulty.values();
        CpuPersonality adaptive = CpuPersonality.ADAPTIVE;
        for (int i = 1; i < d.length; i++) {
            matches.add(new Match("ladder", ladder(d[i], adaptive), ladder(d[i - 1], adaptive)));
        }
        matches.add(new Match("ladder", ladder(CpuDifficulty.EXPERT, adaptive), ladder(CpuDifficulty.NORMAL, adaptive)));
        matches.add(new Match("ladder", ladder(CpuDifficulty.HARD, adaptive), ladder(CpuDifficulty.EASY, adaptive)));
        for (CpuDifficulty difficulty : d) {
            for (V3Strategy reference : List.of(DevelopmentCpuV3Strategy.INSTANCE, V3Strategies.RANDOM,
                    V3Strategies.GREEDY, V3Strategies.SYNERGY, GreedyPowerV3.INSTANCE)) {
                matches.add(new Match("reference", ladder(difficulty, adaptive), reference));
            }
        }
        for (CpuPersonality personality : CpuPersonality.values()) {
            if (personality == adaptive) {
                continue;
            }
            for (int i = 1; i < d.length; i++) {
                matches.add(new Match("personality", ladder(d[i], personality), ladder(d[i - 1], personality)));
            }
        }
        for (CpuPersonality personality : CpuPersonality.values()) {
            matches.add(new Match("behaviour", ladder(CpuDifficulty.HARD, personality), GreedyPowerV3.INSTANCE));
        }
        matches.add(new Match("self-play", ladder(CpuDifficulty.HARD, adaptive), ladder(CpuDifficulty.HARD, adaptive)));
        return matches;
    }

    // ------------------------------------------------------------ observation

    static void observe(Game game, PlayerSide side, Match match, DevelopmentPack pack, SeedTally t) {
        PlayerSide opponent = side.opponent();
        boolean won = game.winner() == side;
        t.yes("set win", won);
        t.yes("seat 1 wins the set", game.winner() == PlayerSide.PLAYER_ONE);
        String deckId = game.seat(game.decks(), side).archetype();
        CpuDeck deck = pack.cpuDeck(deckId).orElseThrow();
        t.yes("deck win: " + deckId, won);
        deck.primaryFactions().forEach(f -> t.yes("faction deck win: " + f, won));
        t.yes("archetype win: " + deck.archetype(), won);
        List<CharacterCard> roster = game.seat(game.seats(), side).roster();
        Map<String, Long> factions = new TreeMap<>();
        roster.forEach(c -> factions.merge(c.faction(), 1L, Long::sum));
        long largest = factions.values().stream().mapToLong(Long::longValue).max().orElse(0);
        t.add("draft: roster stat total", roster.stream().mapToInt(V3Strategies::total).sum() / 5.0, 1);
        t.add("draft: largest faction", largest, 1);
        t.yes("draft: a faction with 3+ fighters (tier II)", largest >= 3);
        t.yes(largest >= 4 ? "roster: same-faction (4-5) wins" : largest <= 2 ? "roster: mixed (max 2) wins"
                : "roster: three of a faction wins", won);
        int magicUsed = 0;
        for (DuelRecord duel : game.duels()) {
            SideSetup own = duel.sides().get(side);
            SideSetup theirs = duel.sides().get(opponent);
            boolean duelWon = duel.resolution().winner() == side;
            Stance ownFinal = duel.resolution().side(side).finalStance();
            Stance theirFinal = duel.resolution().side(opponent).finalStance();
            t.yes("duel win", duelWon);
            t.yes("counter: own stance counters", ownFinal.counters(theirFinal));
            t.yes("counter: countered", theirFinal.counters(ownFinal));
            for (Stance s : Stance.values()) {
                t.yes("stance submitted: " + s, own.stance() == s);
                t.yes("final stance: " + s, ownFinal == s);
            }
            t.yes("final stance wins: " + ownFinal, duelWon);
            t.yes("stance: the fighter's peak-stat stance", own.stance() == V3Strategies.strongestStance(own.fighter()));
            boolean magic = own.magic() != null;
            if (magic) {
                magicUsed++;
                t.yes("magic: win when committed", duelWon);
                t.yes("magic category wins: " + own.magic().category(), duelWon);
                if (own.magic().id().equals("beast-pack-call")) {
                    t.yes("Pack Call: committing side wins", duelWon);
                }
            }
            t.yes("magic: committed in duel " + duel.number(), magic);
            var selection = duel.selections().get(side);
            boolean pair = selection.battleOrder().map(s -> s.shape() instanceof SynergyShape.Pair).orElse(false);
            boolean chain = selection.battleOrder().map(s -> s.shape() instanceof SynergyShape.Chain).orElse(false);
            if (duel.number() > 1) {
                t.yes("order: pair active (duels 2+)", pair);
            }
            if (duel.number() > 2) {
                t.yes("order: chain active (duels 3+)", chain);
            }
            selection.battleOrder().filter(s -> s.shape() instanceof SynergyShape.Chain c && c.distinctFactions() > 1)
                    .ifPresent(s -> t.add("chain (cross-faction) active: " + s.source().id(), 1, 0));
            if (duel.chooser() == side) {
                t.yes("event: chooser wins", duelWon);
                t.yes("event: chose a high-risk event", "high-risk".equals(duel.event().category()));
                t.yes("event chooser wins, category " + duel.event().category(), duelWon);
                if (duel.event().id().equals("titans-forge")) {
                    t.yes("Titan's Forge: chooser wins", duelWon);
                }
            }
            String favouredFaction = V3Collector.favouredFaction(duel.event());
            if (favouredFaction != null) {
                boolean favoured = own.fighter().faction().equals(favouredFaction);
                boolean theirsFavoured = theirs.fighter().faction().equals(favouredFaction);
                if (favoured != theirsFavoured) {
                    t.yes("faction event: favoured fighter wins", favoured == duelWon);
                }
            }
            int bonus = duel.resolution().side(side).counterBonus();
            if (bonus > 0) {
                t.add("counter bonus when countering (mean)", bonus, 1);
            }
        }
        t.add("magic: cards used per set", magicUsed, 1);
        t.add("magic: unused at set end", 2 - magicUsed, 1);
        if (!game.duels().isEmpty() && game.duels().getFirst().resolution().winner() != side) {
            t.yes("lost duel 1: set win", won);
        }
    }

    static Tally play(V3QuickDuel simulator, DevelopmentPack pack, DeckPlan decks, Match match, long master, long seeds) {
        Tally tally = new Tally();
        boolean self = match.pairing().selfPlay();
        LongStream.range(0, seeds).parallel().forEach(index -> {
            SeedTally seed = new SeedTally();
            int games = 0;
            for (V3QuickDuel.GameSetup setup : V3SimulationRunner.rotation(match.pairing(), SeedWorld.of(master, index),
                    decks)) {
                Game game = simulator.play(setup);
                games++;
                for (PlayerSide side : PlayerSide.values()) {
                    if (self || game.seat(game.strategies(), side).equals(match.focal().id())) {
                        observe(game, side, match, pack, seed);
                    }
                }
            }
            tally.merge(seed, games);
        });
        return tally;
    }

    // ------------------------------------------------------------ run

    @Test
    void evaluate() throws IOException {
        long seeds = Long.parseLong(System.getProperty("simulation.cpu.seeds"));
        long master = Long.parseLong(System.getProperty("simulation.masterSeed", String.valueOf(DEFAULT_MASTER_SEED)));
        DevelopmentPack pack = pack();
        V3QuickDuel simulator = new V3QuickDuel(pack.ruleset());
        DeckPlan decks = cpuDecks(pack);
        Map<Match, Tally> results = new LinkedHashMap<>();
        Map<Match, Double> seconds = new LinkedHashMap<>();
        String only = System.getProperty("simulation.cpu.only", "");
        for (Match match : matches()) {
            if (!only.isEmpty() && !match.label().matches(only)) {
                continue;
            }
            long started = System.nanoTime();
            Tally tally = play(simulator, pack, decks, match, master, seeds);
            results.put(match, tally);
            seconds.put(match, (System.nanoTime() - started) / 1e9);
            System.out.printf(Locale.ROOT, "%-11s %-48s %s (%d games, %.1f s)%n", match.section(), match.label(),
                    tally.get("set win").percent(), tally.games, seconds.get(match));
        }
        // Reproducibility: the first match again gives exactly the same sums.
        Match first = matches().getFirst();
        Tally again = play(simulator, pack, decks, first, master, Math.min(seeds, 50));
        Tally once = play(simulator, pack, decks, first, master, Math.min(seeds, 50));
        boolean reproducible = again.ratios.keySet().equals(once.ratios.keySet())
                && again.ratios.keySet().stream().allMatch(k -> again.get(k).num() == once.get(k).num()
                && again.get(k).den() == once.get(k).den());
        assertThat(reproducible).isTrue();

        Path dir = Path.of("target", "simulation", "cpu");
        Files.createDirectories(dir);
        if (!only.isEmpty()) {
            return;
        }
        Files.writeString(dir.resolve("report.md"), report(pack, seeds, master, results, seconds, reproducible),
                StandardCharsets.UTF_8);
        System.out.println("Report written to " + dir.toAbsolutePath().resolve("report.md"));
    }

    // ------------------------------------------------------------ report

    static String report(DevelopmentPack pack, long seeds, long master, Map<Match, Tally> results,
                         Map<Match, Double> seconds, boolean reproducible) {
        StringBuilder md = new StringBuilder("# E7 CPU evaluation\n\n");
        md.append("> Measurement only (CLAUDE.md): no content is changed because of these numbers. Development pack `")
                .append(pack.id()).append("` (").append(pack.contentHash(), 0, 12).append("), both seats playing one of the ")
                .append(pack.cpuDecks().size()).append(" CPU decks drawn per draft world. ").append(seeds)
                .append(" seeds per match, master seed ").append(master).append("; each seed plays both draft worlds")
                .append(" with both seat assignments (4 sets; 2 in self-play). Intervals are cluster-robust 95%")
                .append(" intervals with the seed as the cluster. Reproducible: ").append(reproducible ? "yes" : "NO")
                .append(" (the first match replayed with the same seeds gave identical sums).\n\n");
        section(md, "Difficulty ladder (Adaptive personality)", results, "ladder", seconds);
        section(md, "Every difficulty against the existing development strategies (dev-basic-v3 is the E4 development CPU)", results, "reference", seconds);
        section(md, "Progression in every personality", results, "personality", seconds);

        md.append("## Decision quality by difficulty (against v3-greedy-power)\n\n")
                .append("| Difficulty | Set win | Duel win | Own stance counters | Countered | Pair active (duels 2+) |")
                .append(" Chain active (duels 3+) | Magic used per set | Win when magic committed | Event chooser wins |")
                .append(" Roster stat total | Largest faction |\n|---|---|---|---|---|---|---|---|---|---|---|---|\n");
        results.forEach((match, tally) -> {
            if (match.section().equals("reference") && match.other().id().equals("v3-greedy-power")) {
                md.append("| ").append(match.focal().id()).append(" | ").append(tally.get("set win").percent())
                        .append(" | ").append(tally.get("duel win").percent())
                        .append(" | ").append(tally.get("counter: own stance counters").percent())
                        .append(" | ").append(tally.get("counter: countered").percent())
                        .append(" | ").append(tally.get("order: pair active (duels 2+)").percent())
                        .append(" | ").append(tally.get("order: chain active (duels 3+)").percent())
                        .append(" | ").append(tally.get("magic: cards used per set").mean())
                        .append(" | ").append(tally.get("magic: win when committed").percent())
                        .append(" | ").append(tally.get("event: chooser wins").percent())
                        .append(" | ").append(tally.get("draft: roster stat total").mean())
                        .append(" | ").append(tally.get("draft: largest faction").mean()).append(" |\n");
            }
        });

        md.append("\n## Personality distinctness (Hard, against v3-greedy-power)\n\n")
                .append("| Personality | Set win | Attack | Defense | Speed (submitted stance) | Magic per set |")
                .append(" Magic in duel 1 | High-risk event when choosing | Pair active (duels 2+) |")
                .append(" Chain active (duels 3+) | Peak-stat stance | Largest faction |\n")
                .append("|---|---|---|---|---|---|---|---|---|---|---|---|\n");
        Map<String, double[]> stanceMix = new LinkedHashMap<>();
        results.forEach((match, tally) -> {
            if (match.section().equals("behaviour")) {
                stanceMix.put(match.focal().id(), new double[]{tally.get("stance submitted: ATTACK").estimate(),
                        tally.get("stance submitted: DEFENSE").estimate(), tally.get("stance submitted: SPEED").estimate()});
                md.append("| ").append(match.focal().id()).append(" | ").append(tally.get("set win").percent())
                        .append(" | ").append(tally.get("stance submitted: ATTACK").percent())
                        .append(" | ").append(tally.get("stance submitted: DEFENSE").percent())
                        .append(" | ").append(tally.get("stance submitted: SPEED").percent())
                        .append(" | ").append(tally.get("magic: cards used per set").mean())
                        .append(" | ").append(tally.get("magic: committed in duel 1").percent())
                        .append(" | ").append(tally.get("event: chose a high-risk event").percent())
                        .append(" | ").append(tally.get("order: pair active (duels 2+)").percent())
                        .append(" | ").append(tally.get("order: chain active (duels 3+)").percent())
                        .append(" | ").append(tally.get("stance: the fighter's peak-stat stance").percent())
                        .append(" | ").append(tally.get("draft: largest faction").mean()).append(" |\n");
            }
        });
        md.append("\nTotal-variation distance between the submitted-stance mixes (0 = identical, 1 = disjoint):\n\n| |");
        stanceMix.keySet().forEach(k -> md.append(" ").append(k.replace("cpu2-hard-", "")).append(" |"));
        md.append("\n|---|").append("---|".repeat(stanceMix.size())).append("\n");
        stanceMix.forEach((a, pa) -> {
            md.append("| ").append(a.replace("cpu2-hard-", "")).append(" |");
            stanceMix.values().forEach(pb -> md.append(String.format(Locale.ROOT, " %.3f |",
                    0.5 * (Math.abs(pa[0] - pb[0]) + Math.abs(pa[1] - pb[1]) + Math.abs(pa[2] - pb[2])))));
            md.append("\n");
        });

        Tally self = results.entrySet().stream().filter(e -> e.getKey().section().equals("self-play")).findFirst()
                .orElseThrow().getValue();
        md.append("\n## Decks, factions and fairness (Hard Adaptive self-play)\n\n")
                .append("Seat 1 wins the set: ").append(self.get("seat 1 wins the set").percent())
                .append(" (fair seats: about 50%).\n\n| Deck | Set win of the seat playing it |\n|---|---|\n");
        keys(self.ratios.keySet(), "deck win: ").forEach(k -> md.append("| ").append(k.substring(10)).append(" | ")
                .append(self.get(k).percent()).append(" |\n"));
        md.append("\n| Primary faction | Set win of its four decks |\n|---|---|\n");
        keys(self.ratios.keySet(), "faction deck win: ").forEach(k -> md.append("| ").append(k.substring(18))
                .append(" | ").append(self.get(k).percent()).append(" |\n"));
        md.append("\n| Archetype | Set win |\n|---|---|\n");
        keys(self.ratios.keySet(), "archetype win: ").forEach(k -> md.append("| ").append(k.substring(15))
                .append(" | ").append(self.get(k).percent()).append(" |\n"));

        md.append("\n## E7 and E10 concerns, measured (Hard Adaptive self-play; record only, no rebalancing)\n\n")
                .append("| Concern | Measurement | Value |\n|---|---|---|\n");
        concern(md, self, "Same-faction dominance", "roster: same-faction (4-5) wins");
        concern(md, self, "Same-faction dominance", "roster: three of a faction wins");
        concern(md, self, "Weak mixed rosters", "roster: mixed (max 2) wins");
        for (Stance s : Stance.values()) {
            concern(md, self, "Defense bias", "final stance: " + s);
            concern(md, self, "Defense bias", "final stance wins: " + s);
        }
        concern(md, self, "Rare cross-faction chains", "order: chain active (duels 3+)");
        keys(self.ratios.keySet(), "chain (cross-faction) active: ").forEach(k -> md.append("| Rare cross-faction")
                .append(" chains | activations of ").append(k.substring(30)).append(" | ")
                .append((long) self.get(k).num()).append(" |\n"));
        keys(self.ratios.keySet(), "magic category wins: ").forEach(k -> concern(md, self,
                "Tactical answer cards", k));
        concern(md, self, "Pack Call", "Pack Call: committing side wins");
        concern(md, self, "Titan's Forge", "Titan's Forge: chooser wins");
        concern(md, self, "Counter stacking", "counter bonus when countering (mean)");
        concern(md, self, "Faction event advantages", "faction event: favoured fighter wins");
        keys(self.ratios.keySet(), "event chooser wins, category ").forEach(k -> concern(md, self,
                "Event-dependent abilities, event choice", k));
        concern(md, self, "Deliberate loss", "event: chooser wins");
        concern(md, self, "Deliberate loss", "lost duel 1: set win");
        return md.toString();
    }

    private static List<String> keys(Collection<String> all, String prefix) {
        return all.stream().filter(k -> k.startsWith(prefix)).sorted().toList();
    }

    private static void concern(StringBuilder md, Tally tally, String concern, String key) {
        Ratio r = tally.get(key);
        md.append("| ").append(concern).append(" | ").append(key).append(" | ")
                .append(key.contains("(mean)") ? r.mean() : r.percent()).append(" (n = ").append((long) r.den())
                .append(") |\n");
    }

    private static void section(StringBuilder md, String title, Map<Match, Tally> results, String section,
                                Map<Match, Double> seconds) {
        md.append("## ").append(title).append("\n\n| Match | Sets | Set win of the first | Duel win | Verdict |\n")
                .append("|---|---|---|---|---|\n");
        Predicate<Match> in = m -> m.section().equals(section);
        results.forEach((match, tally) -> {
            if (in.test(match)) {
                Ratio win = tally.get("set win");
                String verdict = win.estimate() - win.halfWidth() > 0.5 ? "better (interval above 50%)"
                        : win.estimate() + win.halfWidth() < 0.5 ? "**worse** (interval below 50%)"
                        : "not separated";
                md.append("| ").append(match.label()).append(" | ").append(tally.games).append(" | ")
                        .append(win.percent()).append(" | ").append(tally.get("duel win").percent()).append(" | ")
                        .append(verdict).append(" |\n");
            }
        });
        md.append("\n");
    }
}
