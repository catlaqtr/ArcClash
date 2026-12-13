package com.arcclash.backend.simulation;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.cpu.ladder.LadderStrategyId;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.ruleset.development.DevelopmentPack;
import com.arcclash.backend.simulation.V3QuickDuel.DuelRecord;
import com.arcclash.backend.simulation.V3QuickDuel.Game;
import com.arcclash.backend.simulation.V3SimulationRunner.DeckPlan;
import com.arcclash.backend.simulation.V3SimulationRunner.Pairing;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Matches pin their CPU strategy (ADR-0010), so the decisions of every {@code cpu2-*} strategy must
 * never change: a new behaviour is a new strategy generation. The committed file holds the complete
 * sets each of the 30 strategies played against {@code v3-greedy} on {@code dev-e5-wave4} with the
 * CPU decks (two seeds, the mirrored rotation): every pick, magic selection, chosen event and duel
 * commitment, and the winner. It was recorded once when E7 was implemented and is never regenerated;
 * {@code -Darcclash.cpu2golden.write=true} only creates it when it does not exist.
 */
class LadderGoldenDecisionsTest {
    static final String FILE = "golden/cpu2-dev-e5-wave4-decisions.txt";

    static List<String> record() throws IOException {
        DevelopmentPack pack = CpuLadderSimulation.pack();
        V3QuickDuel simulator = new V3QuickDuel(pack.ruleset());
        DeckPlan decks = CpuLadderSimulation.cpuDecks(pack);
        List<String> lines = new ArrayList<>();
        for (LadderStrategyId id : LadderStrategyId.all()) {
            V3Strategy cpu = LadderV3Strategy.of(id);
            for (long seed = 0; seed < 2; seed++) {
                int index = 0;
                for (V3QuickDuel.GameSetup setup : V3SimulationRunner.rotation(new Pairing(cpu, V3Strategies.GREEDY),
                        SeedWorld.of(20261212L, seed), decks)) {
                    Game game = simulator.play(setup);
                    PlayerSide side = game.strategies().playerOne().equals(id.id())
                            ? PlayerSide.PLAYER_ONE : PlayerSide.PLAYER_TWO;
                    lines.add(line(id, seed, index++, game, side));
                }
            }
        }
        return lines;
    }

    private static String line(LadderStrategyId id, long seed, int index, Game game, PlayerSide side) {
        V3QuickDuel.SeatRecord seat = game.seat(game.seats(), side);
        StringBuilder line = new StringBuilder(id.id()).append(';').append(seed).append(';').append(index).append(';')
                .append(game.seat(game.decks(), side).archetype()).append(';')
                .append(seat.roster().stream().map(CharacterCard::id).collect(Collectors.joining(","))).append(';')
                .append(seat.magic().stream().map(SourceDefinition::id).collect(Collectors.joining(","))).append(';');
        List<String> duels = new ArrayList<>();
        for (DuelRecord duel : game.duels()) {
            SideSetup own = duel.sides().get(side);
            duels.add((duel.chooser() == side ? duel.event().id() + ">" : "") + own.fighter().id() + ","
                    + own.stance() + "," + (own.magic() == null ? "-" : own.magic().id()));
        }
        return line.append(String.join("|", duels)).append(';').append(game.winner() == side ? "won" : "lost")
                .toString();
    }

    @Test
    void everyLadderStrategyDecidesExactlyAsRecorded() throws IOException {
        List<String> actual = record();
        List<String> expected;
        try (InputStream in = LadderGoldenDecisionsTest.class.getResourceAsStream("/" + FILE)) {
            if (in == null) {
                Path target = Path.of("src", "test", "resources", FILE);
                if (Boolean.getBoolean("arcclash.cpu2golden.write") && !Files.exists(target)) {
                    Files.writeString(target, String.join("\n", actual) + "\n", StandardCharsets.UTF_8);
                    System.out.println("Recorded " + actual.size() + " games to " + target.toAbsolutePath());
                    return;
                }
                throw new IOException("missing golden decisions " + FILE);
            }
            expected = new String(in.readAllBytes(), StandardCharsets.UTF_8).lines().toList();
        }
        assertThat(actual).hasSameSizeAs(expected);
        for (int i = 0; i < expected.size(); i++) {
            assertThat(actual.get(i)).as("game %d", i).isEqualTo(expected.get(i));
        }
    }
}
