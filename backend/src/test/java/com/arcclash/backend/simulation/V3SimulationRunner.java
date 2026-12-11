package com.arcclash.backend.simulation;

import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.SyntheticExpansion;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.model.PartnershipMap;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.simulation.MatchRecord.BySide;
import com.arcclash.backend.simulation.Metrics.ClusterTally;
import com.arcclash.backend.simulation.SeedWorld.World;
import com.arcclash.backend.simulation.V3QuickDuel.DeckChoice;
import com.arcclash.backend.simulation.V3QuickDuel.GameSetup;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.LongStream;

/**
 * Runs simulated contract-v3 Quick Duels (simulation harness v2) for every strategy pairing over a
 * range of seeds, with the rotation of the prototype harness ({@link SimulationRunner}): self-play
 * plays a seed twice with the seat worlds swapped, cross-play four times (each strategy in each seat
 * with each world). A seat world carries its deck, so a deck changes seat with its world and seat
 * effects can be separated from deck effects. One seed is one cluster ({@link Estimate}).
 *
 * <p>Results do not depend on thread scheduling: each game's randomness comes only from its seed and
 * {@link Metrics} sums integers only.
 */
final class V3SimulationRunner {

    /** Two strategies meeting; equal strategies mean self-play. */
    record Pairing(V3Strategy first, V3Strategy second) {
        Pairing {
            Objects.requireNonNull(first, "first");
            Objects.requireNonNull(second, "second");
        }

        boolean selfPlay() {
            return first.id().equals(second.id());
        }

        String label() {
            return first.id() + " vs " + second.id();
        }

        int gamesPerSeed() {
            return selfPlay() ? 2 : 4;
        }
    }

    /**
     * Which deck a seat world plays. A plan is a pure function of the world, so a seed always gets the
     * same decks.
     */
    interface DeckPlan {
        String name();

        DeckChoice deckFor(World world);

        /** Every world plays the same deck of these factions (taken in turn). */
        static DeckPlan fixed(String name, List<String> factions, int universalOffset) {
            DeckChoice choice = new DeckChoice(name, SyntheticExpansion.deck(factions, universalOffset));
            return new DeckPlan() {
                @Override
                public String name() {
                    return "fixed: " + name + " " + factions;
                }

                @Override
                public DeckChoice deckFor(World world) {
                    return choice;
                }
            };
        }

        /**
         * A deck per world from the world's own deck stream, chosen by {@code choose} (E5 wave runs on
         * real content). The same world always gets the same deck.
         */
        static DeckPlan choosing(String name, java.util.function.Function<RandomSource, DeckChoice> choose) {
            return new DeckPlan() {
                @Override
                public String name() {
                    return name;
                }

                @Override
                public DeckChoice deckFor(World world) {
                    return choose.apply(new SeededRandomSource(SeedWorld.mix(world.draftSeed() + 0x0DEC_0DECL)));
                }
            };
        }

        /**
         * A random archetype per world, from the world's own deck stream:
         * <ul>
         *     <li>{@code duo}: a faction and one of its partners (11 + 10 cards);</li>
         *     <li>{@code trio}: a faction, one partner and a partner of either (7 each);</li>
         *     <li>{@code quad}: four random factions (6 + 5 + 5 + 5);</li>
         *     <li>{@code spread}: seven random factions (3 each).</li>
         * </ul>
         * Faction magic of the first two factions and six universal cards from a random offset.
         */
        DeckPlan ARCHETYPES = new DeckPlan() {
            @Override
            public String name() {
                return "archetypes (duo, trio, quad, spread)";
            }

            @Override
            public DeckChoice deckFor(World world) {
                RandomSource random = new SeededRandomSource(SeedWorld.mix(world.draftSeed() + 0x0DEC_0DECL));
                PartnershipMap map = SyntheticExpansion.MAP;
                List<String> all = new ArrayList<>(SyntheticExpansion.FACTIONS);
                String archetype = List.of("duo", "trio", "quad", "spread").get(random.nextInt(4));
                List<String> factions = new ArrayList<>();
                String first = all.remove(random.nextInt(all.size()));
                factions.add(first);
                switch (archetype) {
                    case "duo" -> factions.add(pick(map.partnersOf(first), random));
                    case "trio" -> {
                        String second = pick(map.partnersOf(first), random);
                        factions.add(second);
                        List<String> third = new ArrayList<>(map.partnersOf(first));
                        third.addAll(map.partnersOf(second));
                        third.removeAll(factions);
                        factions.add(pick(third.stream().distinct().sorted().toList(), random));
                    }
                    default -> {
                        int count = archetype.equals("quad") ? 4 : 7;
                        while (factions.size() < count) {
                            factions.add(all.remove(random.nextInt(all.size())));
                        }
                    }
                }
                return new DeckChoice(archetype, SyntheticExpansion.deck(factions, random.nextInt(24)));
            }

            private static String pick(List<String> values, RandomSource random) {
                return values.get(random.nextInt(values.size()));
            }
        };
    }

    record Config(String label, ContentRuleset ruleset, long masterSeed, long seeds, List<Pairing> pairings,
                  DeckPlan decks, String disclaimer) {
        /** A run on the synthetic expansion, with its disclaimer. */
        Config(String label, ContentRuleset ruleset, long masterSeed, long seeds, List<Pairing> pairings, DeckPlan decks) {
            this(label, ruleset, masterSeed, seeds, pairings, decks, V3SimulationReport.DISCLAIMER);
        }

        Config {
            Objects.requireNonNull(label, "label");
            Objects.requireNonNull(disclaimer, "disclaimer");
            Objects.requireNonNull(ruleset, "ruleset");
            Objects.requireNonNull(decks, "decks");
            if (seeds < 2) {
                throw new IllegalArgumentException("at least two seeds are needed for an interval");
            }
            pairings = List.copyOf(pairings);
        }
    }

    private V3SimulationRunner() {
    }

    /** Every strategy against itself, then every distinct cross pairing. */
    static List<Pairing> allPairings(List<V3Strategy> strategies) {
        List<Pairing> pairings = new ArrayList<>();
        strategies.forEach(strategy -> pairings.add(new Pairing(strategy, strategy)));
        for (int i = 0; i < strategies.size(); i++) {
            for (int j = i + 1; j < strategies.size(); j++) {
                pairings.add(new Pairing(strategies.get(i), strategies.get(j)));
            }
        }
        return pairings;
    }

    static List<GameSetup> rotation(Pairing pairing, SeedWorld seed, DeckPlan decks) {
        World x = seed.x();
        World y = seed.y();
        V3Strategy a = pairing.first();
        V3Strategy b = pairing.second();
        List<GameSetup> games = new ArrayList<>();
        games.add(setup(a, x, b, y, seed, decks));
        games.add(setup(a, y, b, x, seed, decks));
        if (!pairing.selfPlay()) {
            games.add(setup(b, x, a, y, seed, decks));
            games.add(setup(b, y, a, x, seed, decks));
        }
        return games;
    }

    private static GameSetup setup(V3Strategy playerOne, World playerOneWorld, V3Strategy playerTwo,
                                   World playerTwoWorld, SeedWorld seed, DeckPlan decks) {
        return new GameSetup(new BySide<>(playerOne, playerTwo), new BySide<>(playerOneWorld, playerTwoWorld),
                new BySide<>(decks.deckFor(playerOneWorld), decks.deckFor(playerTwoWorld)), seed.eventsSeed(),
                seed.prioritySeed(), seed.engineSeed());
    }

    /**
     * Runs every pairing; the map keeps the configured pairing order.
     *
     * @param parallel whether seeds run on all cores (results are identical either way)
     */
    static Map<Pairing, Metrics> run(Config config, boolean parallel, Consumer<String> progress) {
        V3QuickDuel simulator = new V3QuickDuel(config.ruleset());
        SynergyCatalog catalog = SynergyCatalog.from(config.ruleset());
        Map<Pairing, Metrics> results = new LinkedHashMap<>();
        for (Pairing pairing : config.pairings()) {
            long started = System.nanoTime();
            LongStream seeds = LongStream.range(0, config.seeds());
            Metrics metrics = (parallel ? seeds.parallel() : seeds)
                    .mapToObj(index -> playSeed(simulator, catalog, config, pairing, index))
                    .collect(Metrics::new, Metrics::addCluster, Metrics::merge);
            results.put(pairing, metrics);
            progress.accept(String.format("%s: %d seeds, %d games in %.1f s", pairing.label(), metrics.clusters,
                    metrics.games, (System.nanoTime() - started) / 1e9));
        }
        return results;
    }

    private static ClusterTally playSeed(V3QuickDuel simulator, SynergyCatalog catalog, Config config,
                                         Pairing pairing, long index) {
        SeedWorld seed = SeedWorld.of(config.masterSeed(), index);
        ClusterTally tally = new ClusterTally();
        for (GameSetup setup : rotation(pairing, seed, config.decks())) {
            V3QuickDuel.Game game = simulator.play(setup);
            V3Invariants.check(game, catalog);
            V3Collector.collect(game, pairing, tally);
        }
        return tally;
    }
}
