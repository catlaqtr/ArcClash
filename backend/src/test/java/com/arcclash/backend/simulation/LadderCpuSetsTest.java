package com.arcclash.backend.simulation;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.v3.cpu.ladder.LadderStrategyId;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.ruleset.development.DevelopmentPack;
import com.arcclash.backend.simulation.V3QuickDuel.Game;
import com.arcclash.backend.simulation.V3QuickDuel.GameSetup;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Every E7 ladder strategy (5 difficulties x 6 personalities) plays complete, legal Quick Duel sets
 * on the complete development collection, and a seed reproduces a whole set.
 */
class LadderCpuSetsTest {

    private static DevelopmentPack pack;
    private static V3QuickDuel simulator;
    private static SynergyCatalog catalog;

    @BeforeAll
    static void load() throws Exception {
        pack = Wave4Simulation.pack();
        simulator = new V3QuickDuel(pack.ruleset());
        catalog = SynergyCatalog.from(pack.ruleset());
    }

    static Stream<LadderStrategyId> ids() {
        return LadderStrategyId.all().stream();
    }

    @ParameterizedTest
    @MethodSource("ids")
    void playsCompleteLegalSetsAgainstTheDevelopmentStrategies(LadderStrategyId id) {
        V3Strategy ladder = LadderV3Strategy.of(id);
        for (V3Strategy opponent : List.of(V3Strategies.RANDOM, V3Strategies.GREEDY, ladder)) {
            V3SimulationRunner.Pairing pairing = new V3SimulationRunner.Pairing(ladder, opponent);
            for (GameSetup setup : V3SimulationRunner.rotation(pairing, SeedWorld.of(0xE7L, id.id().hashCode()),
                    Wave4Simulation.decks(pack))) {
                Game game = simulator.play(setup);
                V3Invariants.check(game, catalog);
                assertThat(game.winner()).isNotNull();
                assertThat(game.duels()).hasSizeBetween(3, 5);
            }
        }
    }

    @Test
    void aSeedReproducesAWholeSetForEveryDifficulty() {
        for (LadderStrategyId id : LadderStrategyId.all()) {
            if (!id.personality().id().equals("adaptive") && !id.personality().id().equals("gambler")) {
                continue;
            }
            V3SimulationRunner.Pairing pairing = new V3SimulationRunner.Pairing(LadderV3Strategy.of(id),
                    V3Strategies.SYNERGY);
            GameSetup setup = V3SimulationRunner.rotation(pairing, SeedWorld.of(7, 3), Wave4Simulation.decks(pack))
                    .getFirst();
            Game first = simulator.play(setup);
            Game again = simulator.play(setup);
            assertThat(again.toString()).as(id.id()).isEqualTo(first.toString());
            assertThat(first.winner()).isIn(PlayerSide.PLAYER_ONE, PlayerSide.PLAYER_TWO);
        }
    }
}
