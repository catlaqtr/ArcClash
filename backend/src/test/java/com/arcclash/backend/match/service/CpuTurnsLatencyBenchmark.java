package com.arcclash.backend.match.service;

import com.arcclash.backend.game.cpu.WeightedCpuStrategy;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.cpu.ladder.CpuDifficulty;
import com.arcclash.backend.game.v3.cpu.ladder.LadderStrategyId;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.match.entity.MatchDraftOfferEntity;
import com.arcclash.backend.match.entity.MatchDraftPickEntity;
import com.arcclash.backend.match.entity.MatchDuelEntity;
import com.arcclash.backend.match.entity.MatchEntity;
import com.arcclash.backend.match.entity.MatchMagicSelectionEntity;
import com.arcclash.backend.match.entity.MatchParticipantEntity;
import com.arcclash.backend.match.entity.MatchSetEntity;
import com.arcclash.backend.ruleset.development.CpuDeck;
import com.arcclash.backend.ruleset.development.DevelopmentPack;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;

/**
 * E7 latency of the application path (opt-in): {@link CpuTurns} building the CPU's views from stored
 * match rows and deciding, for every ladder strategy, at the first duel of a set on the complete
 * development collection (the largest decision: five fighters, two magic, no evidence). The database
 * round trips of the surrounding command are not part of it; the CPU decides inside the command's
 * transaction after the rows are loaded.
 *
 * <pre>
 * ./mvnw test -Dtest=CpuTurnsLatencyBenchmark -Dsimulation.cpu.latency=40 -Djacoco.skip=true
 * </pre>
 * Writes {@code target/simulation/cpu/latency-cputurns.md}.
 */
@EnabledIfSystemProperty(named = "simulation.cpu.latency", matches = "[1-9][0-9]*")
class CpuTurnsLatencyBenchmark {
    private static final PlayerSide HUMAN = PlayerSide.PLAYER_ONE;
    private static final PlayerSide CPU = PlayerSide.PLAYER_TWO;
    private static final UUID ID = UUID.fromString("00000000-0000-0000-0000-0000000000e7");

    private static String resource(String file) {
        try (InputStream in = CpuTurnsLatencyBenchmark.class
                .getResourceAsStream("/content/development/dev-e5-wave4/" + file)) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    private static MatchState state(DevelopmentPack pack, String strategy, CpuDeck cpuDeck) {
        MatchEntity match = MatchEntity.createPinned(ID, MatchMode.QUICK_DUEL, pack.id(), pack.contentHash(), true, null,
                OffsetDateTime.parse("2026-12-12T12:00:00Z"));
        Map<PlayerSide, MatchParticipantEntity> participants = new EnumMap<>(PlayerSide.class);
        participants.put(HUMAN, MatchParticipantEntity.human(ID, HUMAN, "h".repeat(64), "{}"));
        participants.put(CPU, MatchParticipantEntity.configuredCpu(ID, CPU, strategy, "{}", cpuDeck.id(), false, false));
        ContentDeck human = pack.deck();
        ContentDeck cpu = cpuDeck.deck();
        Map<PlayerSide, ContentDeck> decks = new EnumMap<>(PlayerSide.class);
        decks.put(HUMAN, human);
        decks.put(CPU, cpu);
        ExpansionContent content = new ExpansionContent(pack.contentHash(), pack.ruleset(),
                SynergyCatalog.from(pack.ruleset()), decks);
        List<MatchDraftOfferEntity> offers = new ArrayList<>();
        List<MatchDraftPickEntity> picks = new ArrayList<>();
        for (int pick = 1; pick <= 5; pick++) {
            for (int option = 1; option <= 3; option++) {
                offers.add(new MatchDraftOfferEntity(ID, CPU, 1, pick, cpu.characterIds().get((pick - 1) * 3 + option - 1),
                        option));
            }
            picks.add(new MatchDraftPickEntity(ID, CPU, 1, pick, cpu.characterIds().get((pick - 1) * 3)));
            offers.add(new MatchDraftOfferEntity(ID, HUMAN, 1, pick, human.characterIds().get(pick), 1));
            picks.add(new MatchDraftPickEntity(ID, HUMAN, 1, pick, human.characterIds().get(pick)));
        }
        List<MatchMagicSelectionEntity> magic = List.of(
                new MatchMagicSelectionEntity(ID, 1, CPU, 1, cpu.magicIds().get(0)),
                new MatchMagicSelectionEntity(ID, 1, CPU, 2, cpu.magicIds().get(1)),
                new MatchMagicSelectionEntity(ID, 1, HUMAN, 1, human.magicIds().get(0)),
                new MatchMagicSelectionEntity(ID, 1, HUMAN, 2, human.magicIds().get(1)));
        MatchDuelEntity duelOne = new MatchDuelEntity(ID, 1, 1, pack.ruleset().events().getFirst().id(), CPU);
        return new MatchState(match, null, content, participants, new EnumMap<>(PlayerSide.class),
                List.of(new MatchSetEntity(ID, 1, CPU)), offers, picks, magic, List.of(),
                new ArrayList<>(List.of(duelOne)), List.of());
    }

    private static <T> long time(Supplier<T> call) {
        long started = System.nanoTime();
        call.get();
        return System.nanoTime() - started;
    }

    private static double percentile(long[] sorted, double p) {
        int index = (int) Math.ceil(p * sorted.length) - 1;
        return sorted[Math.max(0, Math.min(sorted.length - 1, index))] / 1e6;
    }

    @Test
    void measure() throws IOException {
        int repetitions = Integer.parseInt(System.getProperty("simulation.cpu.latency"));
        DevelopmentPack pack = DevelopmentPack.read(resource("ruleset.json"), resource("pack.json"),
                resource("cpu-decks.json"));
        CpuTurns turns = new CpuTurns(new CpuStrategies(List.of(new WeightedCpuStrategy(new SeededRandomSource(1)))));
        List<String> events = pack.ruleset().events().stream().limit(2).map(SourceDefinition::id).toList();
        StringBuilder md = new StringBuilder("# E7 CpuTurns latency (application path, duel 1)\n\n")
                .append("> ").append(repetitions).append(" repetitions per decision, strategy and CPU deck sample")
                .append(" (every 6th deck), after a warm-up; Java ").append(System.getProperty("java.version"))
                .append(".\n\n| Difficulty | Decision | Count | p50 ms | p95 ms | max ms |\n|---|---|---|---|---|---|\n");
        for (int pass = 0; pass < 2; pass++) {
            for (CpuDifficulty difficulty : CpuDifficulty.values()) {
                Map<String, List<Long>> series = new java.util.LinkedHashMap<>();
                for (LadderStrategyId id : LadderStrategyId.all()) {
                    if (id.difficulty() != difficulty) {
                        continue;
                    }
                    for (int d = 0; d < pack.cpuDecks().size(); d += 6) {
                        CpuDeck deck = pack.cpuDecks().get(d);
                        MatchState state = state(pack, id.id(), deck);
                        List<String> offer = deck.deck().characterIds().subList(15, 18);
                        for (int r = 0; r < (pass == 0 ? 3 : repetitions); r++) {
                            SeededRandomSource random = new SeededRandomSource(r);
                            series.computeIfAbsent("draft pick", k -> new ArrayList<>())
                                    .add(time(() -> turns.chooseExpansionDraftPick(state, offer, random)));
                            series.computeIfAbsent("magic selection", k -> new ArrayList<>())
                                    .add(time(() -> turns.chooseExpansionMagic(state, 1, random)));
                            series.computeIfAbsent("event choice", k -> new ArrayList<>())
                                    .add(time(() -> turns.chooseExpansionEvent(state, events, random)));
                            series.computeIfAbsent("duel commitment (duel 1)", k -> new ArrayList<>())
                                    .add(time(() -> turns.chooseExpansionDuel(state, events.getFirst(), random)));
                        }
                    }
                }
                if (pass == 1) {
                    series.forEach((kind, values) -> {
                        long[] s = values.stream().mapToLong(Long::longValue).toArray();
                        Arrays.sort(s);
                        md.append(String.format(Locale.ROOT, "| %s | %s | %d | %.2f | %.2f | %.2f |%n",
                                difficulty.id(), kind, s.length, percentile(s, 0.5), percentile(s, 0.95),
                                percentile(s, 1.0)));
                    });
                }
            }
        }
        Path dir = Path.of("target", "simulation", "cpu");
        Files.createDirectories(dir);
        Files.writeString(dir.resolve("latency-cputurns.md"), md.toString(), StandardCharsets.UTF_8);
        System.out.print(md);
    }
}
