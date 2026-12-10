package com.arcclash.backend.simulation;

import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.ruleset.development.DevelopmentPack;
import com.arcclash.backend.simulation.V3QuickDuel.DeckChoice;
import com.arcclash.backend.simulation.V3SimulationRunner.Config;
import com.arcclash.backend.simulation.V3SimulationRunner.DeckPlan;
import com.arcclash.backend.simulation.V3SimulationRunner.Pairing;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The opt-in simulation of the proposed E5 Wave 1 content (development pack {@code dev-e5-wave1},
 * simulation harness v2, docs/simulation.md). It runs only when {@code simulation.wave1.seeds} is set:
 *
 * <pre>
 * ./mvnw test -Dtest=Wave1Simulation -Dsimulation.wave1.seeds=2000 -Djacoco.skip=true
 *     [-Dsimulation.masterSeed=20261209]
 * </pre>
 *
 * <p>Each seat world gets one deck archetype from its own deck stream: the pack's {@code ready} deck,
 * a partnership {@code duo} (Ninja–Pirate or Knight–Mage, 11 + 10), a non-partner {@code pair-duo}, a
 * {@code quad} (6 + 5 + 5 + 5) or {@code random} (21 of the 60). Output:
 * {@code target/simulation/wave1/report.md} and {@code metrics.json}. Bots play; the numbers flag
 * candidates for human playtesting and never decide content (CLAUDE.md, docs/simulation.md).
 */
@EnabledIfSystemProperty(named = "simulation.wave1.seeds", matches = "[1-9][0-9]*")
class Wave1Simulation {

    static final long DEFAULT_MASTER_SEED = 20_261_209L;
    static final String DISCLAIMER = "Proposed Wave 1 content (provisional, not approved). Bot strategies play"
            + " complete Quick Duels; the numbers point at candidates for human playtesting and are not balance"
            + " decisions.";
    static final List<String> FACTIONS = List.of("Ninja", "Pirate", "Knight", "Mage");
    static final List<String> UNIVERSAL = List.of("flame-blade", "iron-fortress", "lightning-dash", "mirror-curse",
            "weakening-curse", "armor-shatter", "time-snare", "spell-shield");

    static DevelopmentPack pack() throws IOException {
        return DevelopmentPack.read(resource("ruleset.json"), resource("pack.json"));
    }

    private static String resource(String name) throws IOException {
        try (InputStream in = Wave1Simulation.class.getResourceAsStream("/content/development/dev-e5-wave1/" + name)) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    /** The deck archetypes of the wave run; every deck they build is a legal deck of the pack. */
    static DeckPlan decks(DevelopmentPack pack) {
        ContentRuleset ruleset = pack.ruleset();
        return DeckPlan.choosing("wave 1 archetypes (ready, duo, pair-duo, quad, random)", random -> {
            String archetype = List.of("ready", "duo", "pair-duo", "quad", "random").get(random.nextInt(5));
            List<String> factions = new ArrayList<>(FACTIONS);
            return switch (archetype) {
                case "ready" -> new DeckChoice(archetype, pack.deck());
                case "duo" -> {
                    List<String> pair = random.nextInt(2) == 0 ? List.of("Ninja", "Pirate") : List.of("Knight", "Mage");
                    int first = random.nextInt(2);
                    yield new DeckChoice(archetype, deck(ruleset, List.of(pair.get(first), pair.get(1 - first)),
                            new int[]{11, 10}, random));
                }
                case "pair-duo" -> {
                    // Two factions that are not partners: Ninja or Pirate with Knight or Mage.
                    String a = random.nextInt(2) == 0 ? "Ninja" : "Pirate";
                    String b = random.nextInt(2) == 0 ? "Knight" : "Mage";
                    yield new DeckChoice(archetype, random.nextInt(2) == 0
                            ? deck(ruleset, List.of(a, b), new int[]{11, 10}, random)
                            : deck(ruleset, List.of(b, a), new int[]{11, 10}, random));
                }
                case "quad" -> {
                    shuffle(factions, random);
                    yield new DeckChoice(archetype, deck(ruleset, factions, new int[]{6, 5, 5, 5}, random));
                }
                default -> new DeckChoice(archetype, randomDeck(ruleset, random));
            };
        });
    }

    /**
     * {@code counts[i]} random characters of {@code factions[i]}; two faction magic of each of the first
     * two factions (one each with four factions) and random universal cards to eight.
     */
    static ContentDeck deck(ContentRuleset ruleset, List<String> factions, int[] counts, RandomSource random) {
        List<String> characters = new ArrayList<>();
        List<String> magic = new ArrayList<>();
        for (int i = 0; i < factions.size(); i++) {
            String faction = factions.get(i);
            List<String> pool = new ArrayList<>(ruleset.characters().stream().filter(c -> c.faction().equals(faction))
                    .map(CharacterCard::id).toList());
            shuffle(pool, random);
            characters.addAll(pool.subList(0, counts[i]));
            List<String> factionMagic = new ArrayList<>(ruleset.magic().stream()
                    .filter(m -> faction.equals(m.faction())).map(SourceDefinition::id).toList());
            shuffle(factionMagic, random);
            int take = factions.size() == 2 ? 2 : 1;
            magic.addAll(factionMagic.subList(0, take));
        }
        fillUniversal(magic, random);
        return new ContentDeck(characters, magic);
    }

    /** 21 random characters of the 60, one faction card of each faction and four universal cards. */
    static ContentDeck randomDeck(ContentRuleset ruleset, RandomSource random) {
        List<String> characters = new ArrayList<>(ruleset.characters().stream().map(CharacterCard::id).toList());
        shuffle(characters, random);
        List<String> magic = new ArrayList<>();
        for (String faction : FACTIONS) {
            List<String> factionMagic = ruleset.magic().stream().filter(m -> faction.equals(m.faction()))
                    .map(SourceDefinition::id).toList();
            magic.add(factionMagic.get(random.nextInt(factionMagic.size())));
        }
        fillUniversal(magic, random);
        return new ContentDeck(characters.subList(0, ContentDeck.CHARACTERS), magic);
    }

    private static void fillUniversal(List<String> magic, RandomSource random) {
        List<String> universal = new ArrayList<>(UNIVERSAL);
        shuffle(universal, random);
        magic.addAll(universal.subList(0, ContentDeck.MAGIC - magic.size()));
    }

    private static <T> void shuffle(List<T> values, RandomSource random) {
        for (int i = values.size() - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            T swap = values.get(i);
            values.set(i, values.get(j));
            values.set(j, swap);
        }
    }

    @Test
    void runWaveOne() throws Exception {
        long seeds = Long.parseLong(System.getProperty("simulation.wave1.seeds"));
        long masterSeed = Long.parseLong(System.getProperty("simulation.masterSeed", String.valueOf(DEFAULT_MASTER_SEED)));
        DevelopmentPack pack = pack();
        DeckPlan decks = decks(pack);
        Config config = new Config("E5 Wave 1 proposal (dev-e5-wave1)", pack.ruleset(), masterSeed, seeds,
                V3SimulationRunner.allPairings(V3Strategies.ALL), decks, DISCLAIMER);

        Map<Pairing, Metrics> results = V3SimulationRunner.run(config, true, System.out::println);
        Path output = Path.of("target", "simulation", "wave1");
        new V3SimulationReport(config, results).write(output);
        System.out.println("Report written to " + output.toAbsolutePath().resolve("report.md"));

        results.values().forEach(metrics -> assertThat(metrics.clusters).isEqualTo(seeds));
    }
}
