package com.arcclash.backend.simulation;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.v3.SyntheticExpansion;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.simulation.MatchRecord.BySide;
import com.arcclash.backend.simulation.V3SimulationRunner.Config;
import com.arcclash.backend.simulation.V3SimulationRunner.DeckPlan;
import com.arcclash.backend.simulation.V3SimulationRunner.Pairing;
import org.junit.jupiter.api.Test;

import java.lang.reflect.RecordComponent;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Simulation harness v2 inside the normal build: a small run of every pairing with all rule and
 * synergy invariants active ({@link V3Invariants}), reproducibility, seat and world rotation, deck
 * configuration and the information boundary of the strategies. It never asserts balance numbers:
 * the content is synthetic.
 */
class V3SimulationTest {

    private static final Config CONFIG = new Config("smoke", SyntheticExpansion.ruleset(), 7L, 10,
            V3SimulationRunner.allPairings(V3Strategies.ALL), DeckPlan.ARCHETYPES);

    @Test
    void everyPairingPlaysLegalSetsAndProducesAReport() throws Exception {
        Map<Pairing, Metrics> results = V3SimulationRunner.run(CONFIG, true, message -> { });

        assertThat(results).hasSize(6);
        results.forEach((pairing, metrics) -> {
            assertThat(metrics.clusters).isEqualTo(10);
            assertThat(metrics.games).isEqualTo(10L * pairing.gamesPerSeed());
        });
        // 10 seeds x (3 self-play pairings x 2 games + 3 cross pairings x 4 games)
        assertThat(results.values().stream().mapToLong(m -> m.games).sum()).isEqualTo(180);

        Path output = Path.of("target", "simulation", "v3-smoke");
        new V3SimulationReport(CONFIG, results).write(output);
        String markdown = Files.readString(output.resolve("report.md"));
        assertThat(markdown).contains("# Contract-v3 simulation report: smoke", "Synthetic content",
                "## Strategy head-to-head", "## Self-play: v3-synergy", "### Synergy activation", "### Stacking",
                "### Counters", "### Magic", "### Events", "### Duel Power", "### Factions", "### Rosters and decks",
                "Two-fighter pairs versus three-fighter chains", "Initial marker holder wins the set");
        String json = Files.readString(output.resolve("metrics.json"));
        assertThat(json).contains("\"rulesetVersion\" : \"synthetic-expansion\"", "\"harness\" : \"v2 (contract v3)\"");
    }

    @Test
    void everySynergyStructureIsExercised() {
        Map<Pairing, Metrics> results = V3SimulationRunner.run(CONFIG, true, message -> { });
        Metrics synergy = results.get(new Pairing(V3Strategies.SYNERGY, V3Strategies.SYNERGY));
        Metrics all = new Metrics();
        results.values().forEach(all::merge);

        Map<String, Long> selected = all.counts.get(V3Collector.SYNERGY_SELECTED);
        assertThat(selected.keySet()).as("tiers, partnerships, pairs and chains all occur")
                .contains("tier I", "tier II", "partnership", "pair same-faction", "pair cross-faction",
                        "chain 1-faction");
        assertThat(all.counts.get(V3Collector.SYNERGY_APPLIED)).isNotEmpty();
        assertThat(all.counts.get(V3Collector.SYNERGY_SUPPRESSED)).as("the silence event suppresses synergies")
                .isNotEmpty();
        assertThat(all.counts.get(V3Collector.CHAIN_REPLACED_PAIR)).as("chains replace authored pairs").isNotEmpty();
        // The synergy-seeking drafter reaches tiers more often than random drafting.
        Metrics random = results.get(new Pairing(V3Strategies.RANDOM, V3Strategies.RANDOM));
        assertThat(tiers(synergy) * random.games).isGreaterThan(tiers(random) * synergy.games);
    }

    private static long tiers(Metrics metrics) {
        Map<String, Long> selected = metrics.counts.get(V3Collector.SYNERGY_SELECTED);
        return selected.entrySet().stream().filter(e -> e.getKey().startsWith("tier")).mapToLong(Map.Entry::getValue)
                .sum();
    }

    @Test
    void theSameSeedsGiveTheSameReportWhateverTheScheduling() {
        Config config = new Config("determinism", SyntheticExpansion.ruleset(), 99L, 6,
                V3SimulationRunner.allPairings(V3Strategies.ALL), DeckPlan.ARCHETYPES);

        String sequential = new V3SimulationReport(config, V3SimulationRunner.run(config, false, m -> { })).json();
        String parallel = new V3SimulationReport(config, V3SimulationRunner.run(config, true, m -> { })).json();
        String again = new V3SimulationReport(config, V3SimulationRunner.run(config, true, m -> { })).json();

        assertThat(parallel).isEqualTo(sequential).isEqualTo(again);
        assertThat(new V3SimulationReport(config, V3SimulationRunner.run(config, true, m -> { })).markdown())
                .isEqualTo(new V3SimulationReport(config, V3SimulationRunner.run(config, false, m -> { })).markdown());
    }

    @Test
    void aDifferentMasterSeedPlaysDifferentSets() {
        Config other = new Config("other", SyntheticExpansion.ruleset(), 8L, 6,
                V3SimulationRunner.allPairings(V3Strategies.ALL), DeckPlan.ARCHETYPES);
        Config same = new Config("other", SyntheticExpansion.ruleset(), 7L, 6,
                V3SimulationRunner.allPairings(V3Strategies.ALL), DeckPlan.ARCHETYPES);

        assertThat(new V3SimulationReport(other, V3SimulationRunner.run(other, true, m -> { })).json()
                .replace("\"masterSeed\" : 8", ""))
                .isNotEqualTo(new V3SimulationReport(same, V3SimulationRunner.run(same, true, m -> { })).json()
                        .replace("\"masterSeed\" : 7", ""));
    }

    @Test
    void swappingTheWorldsSwapsTheSeatsPrivateDraws() {
        V3QuickDuel simulator = new V3QuickDuel(SyntheticExpansion.ruleset());
        SeedWorld seed = SeedWorld.of(5L, 3);
        Pairing self = new Pairing(V3Strategies.GREEDY, V3Strategies.GREEDY);
        List<V3QuickDuel.GameSetup> games = V3SimulationRunner.rotation(self, seed, DeckPlan.ARCHETYPES);

        V3QuickDuel.Game first = simulator.play(games.get(0));
        V3QuickDuel.Game swapped = simulator.play(games.get(1));

        assertThat(first.decks().playerOne()).isEqualTo(swapped.decks().playerTwo());
        assertThat(first.decks().playerTwo()).isEqualTo(swapped.decks().playerOne());
        // Drafting depends only on the world's draw stream and the strategy, never on the seat.
        assertThat(first.seats().playerOne().offers()).isEqualTo(swapped.seats().playerTwo().offers());
        assertThat(first.seats().playerOne().roster()).isEqualTo(swapped.seats().playerTwo().roster());
        assertThat(first.seats().playerTwo().roster()).isEqualTo(swapped.seats().playerOne().roster());
    }

    @Test
    void cross_playRotatesEveryStrategyThroughEverySeatAndWorld() {
        SeedWorld seed = SeedWorld.of(1L, 0);
        List<V3QuickDuel.GameSetup> games = V3SimulationRunner.rotation(
                new Pairing(V3Strategies.RANDOM, V3Strategies.SYNERGY), seed, DeckPlan.ARCHETYPES);

        assertThat(games).hasSize(4);
        assertThat(games.stream().map(g -> g.strategies().playerOne().id() + "@" + g.worlds().playerOne().name()))
                .containsExactlyInAnyOrder("v3-random@X", "v3-random@Y", "v3-synergy@X", "v3-synergy@Y");
    }

    @Test
    void aFixedDeckPlanGivesEverySeatTheSameDeck() {
        DeckPlan plan = DeckPlan.fixed("ninja-pirate", List.of("Ninja", "Pirate"), 0);
        Config config = new Config("fixed", SyntheticExpansion.ruleset(), 3L, 3,
                List.of(new Pairing(V3Strategies.SYNERGY, V3Strategies.GREEDY)), plan);
        V3QuickDuel.Game game = new V3QuickDuel(config.ruleset()).play(
                V3SimulationRunner.rotation(config.pairings().getFirst(), SeedWorld.of(3L, 0), plan).getFirst());

        assertThat(game.decks().playerOne()).isEqualTo(game.decks().playerTwo());
        assertThat(game.seats().playerOne().roster()).extracting(CharacterCard::faction)
                .allMatch(faction -> faction.equals("Ninja") || faction.equals("Pirate"));
        V3Invariants.check(game, SynergyCatalog.from(config.ruleset()));
        assertThat(V3SimulationRunner.run(config, false, m -> { }).values().iterator().next().games).isEqualTo(12);
    }

    @Test
    void archetypeDecksAreLegalAndVaried() {
        var decks = java.util.stream.LongStream.range(0, 200)
                .mapToObj(i -> DeckPlan.ARCHETYPES.deckFor(SeedWorld.of(11L, i).x())).toList();

        assertThat(decks).extracting(V3QuickDuel.DeckChoice::archetype).contains("duo", "trio", "quad", "spread");
        decks.forEach(choice -> {
            assertThat(choice.deck().characterIds()).hasSize(21).doesNotHaveDuplicates();
            assertThat(choice.deck().magicIds()).hasSize(8).doesNotHaveDuplicates();
            choice.deck().characterIds().forEach(id ->
                    assertThat(SyntheticExpansion.ruleset().character(id)).isPresent());
        });
    }

    /**
     * The information boundary (specification 12.3): a strategy's view has no component that could
     * hold the opponent's roster, remaining fighters, magic selection, deck or unrevealed commitment.
     */
    @Test
    void aSeatViewHoldsOnlyOwnAndPublicInformation() {
        List<String> components = Arrays.stream(V3Strategy.SeatView.class.getRecordComponents())
                .map(RecordComponent::getName).toList();

        assertThat(components).containsExactly("seat", "ruleset", "catalog", "ownRoster", "ownRemaining",
                "ownUnusedMagic", "ownHistory", "revealed", "ownWins", "opponentWins", "duelNumber", "event",
                "holdsPriority");
        assertThat(Arrays.stream(V3Strategy.RevealedDuel.class.getRecordComponents()).map(RecordComponent::getName))
                .as("only what the reveal of a resolved duel shows")
                .containsExactly("number", "eventId", "opponentFighterId", "opponentFaction", "opponentFinalStance",
                        "opponentMagicId", "won", "opponentSubmittedStance");
    }

    /** The opponent's unplayed roster never changes what a seat sees, so it cannot change its decisions. */
    @Test
    void decisionsDoNotDependOnTheOpponentsPrivateDraft() {
        V3QuickDuel simulator = new V3QuickDuel(SyntheticExpansion.ruleset());
        SeedWorld seed = SeedWorld.of(21L, 4);
        SeedWorld otherOpponent = SeedWorld.of(22L, 9);
        DeckPlan plan = DeckPlan.fixed("ninja-pirate", List.of("Ninja", "Pirate"), 0);
        V3QuickDuel.GameSetup base = V3SimulationRunner.rotation(new Pairing(V3Strategies.SYNERGY,
                V3Strategies.SYNERGY), seed, plan).getFirst();
        V3QuickDuel.GameSetup changed = new V3QuickDuel.GameSetup(base.strategies(),
                new BySide<>(base.worlds().playerOne(), otherOpponent.y()), base.decks(), base.eventsSeed(),
                base.prioritySeed(), base.engineSeed());

        V3QuickDuel.Game a = simulator.play(base);
        V3QuickDuel.Game b = simulator.play(changed);

        // Seat 1's draft and magic selection happen before anything is revealed: identical.
        assertThat(a.seats().playerOne()).isEqualTo(b.seats().playerOne());
        assertThat(a.seats().playerTwo().roster()).isNotEqualTo(b.seats().playerTwo().roster());
        // Its first commitment sees only the public event: identical too.
        assertThat(a.duels().getFirst().sides().playerOne().fighter())
                .isEqualTo(b.duels().getFirst().sides().playerOne().fighter());
        assertThat(a.duels().getFirst().selections().playerOne())
                .isEqualTo(b.duels().getFirst().selections().playerOne());
        assertThat(a.winner()).isIn(PlayerSide.PLAYER_ONE, PlayerSide.PLAYER_TWO);
    }
}
