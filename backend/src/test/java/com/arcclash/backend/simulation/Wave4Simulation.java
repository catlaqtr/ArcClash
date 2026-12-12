package com.arcclash.backend.simulation;

import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.model.PartnershipMap;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.ruleset.development.DevelopmentPack;
import com.arcclash.backend.simulation.V3QuickDuel.DeckChoice;
import com.arcclash.backend.simulation.V3SimulationRunner.Config;
import com.arcclash.backend.simulation.V3SimulationRunner.DeckPlan;
import com.arcclash.backend.simulation.V3SimulationRunner.Pairing;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The opt-in simulation of the proposed E5 Wave 4 content (the complete development pack
 * {@code dev-e5-wave4}: 180 characters, 60 magic, 36 events, 24 chains; simulation harness v2,
 * docs/simulation.md). It runs only when {@code simulation.wave4.seeds} is set:
 *
 * <pre>
 * ./mvnw test -Dtest=Wave4Simulation -Dsimulation.wave4.seeds=1000 -Djacoco.skip=true [-Dsimulation.masterSeed=20261211]
 * </pre>
 *
 * <p>Each seat world gets one deck archetype from its own deck stream, as in Wave 3 but with every
 * deck's universal cards drawn from all 24: the pack's {@code ready} deck, a partnership {@code duo}
 * (one of the 24 partnerships, 11 + 10), a non-partner {@code pair-duo}, a {@code quad} of four random factions (6 + 5 + 5 + 5) or
 * {@code random} (21 of the 180). Output: {@code target/simulation/wave4/report.md} and
 * {@code metrics.json}. Bots play; the numbers flag candidates for human playtesting and never decide
 * content on their own (CLAUDE.md, docs/simulation.md).
 */
@EnabledIfSystemProperty(named = "simulation.wave4.seeds", matches = "[1-9][0-9]*")
class Wave4Simulation {

    static final long DEFAULT_MASTER_SEED = 20_261_211L;
    static final String DISCLAIMER = "Approved Wave 4 development content (2026-12-12: universal magic, events, the last"
            + " two chains) on the approved Wave 1 to 3 development content, all subject to comprehensive balancing. Bot strategies play"
            + " complete Quick Duels with a limited CPU; the numbers point at candidates for human playtesting and are"
            + " not balance decisions.";
    static final List<String> FACTIONS = List.of("Ninja", "Pirate", "Knight", "Mage", "Samurai", "Demon", "Undead",
            "Beast", "Celestial", "Mech", "Dragon", "Spirit");
    static final String PACK = "/content/development/dev-e5-wave4/";

    static DevelopmentPack pack() throws IOException {
        return DevelopmentPack.read(Wave1Simulation.resource(PACK + "ruleset.json"),
                Wave1Simulation.resource(PACK + "pack.json"));
    }

    /** All 24 partnerships of the approved map. */
    static List<List<String>> partnerships() {
        return PartnershipMap.EXPANSION_1.partnerships().stream().filter(FACTIONS::containsAll).toList();
    }

    /** The deck archetypes of the wave run; every deck they build is a legal deck of the pack. */
    static DeckPlan decks(DevelopmentPack pack) {
        ContentRuleset ruleset = pack.ruleset();
        List<List<String>> partnerships = partnerships();
        return DeckPlan.choosing("wave 4 archetypes (ready, duo, pair-duo, quad, random; 24 universal cards)", random -> {
            String archetype = List.of("ready", "duo", "pair-duo", "quad", "random").get(random.nextInt(5));
            return switch (archetype) {
                case "ready" -> new DeckChoice(archetype, pack.deck());
                case "duo" -> {
                    List<String> pair = partnerships.get(random.nextInt(partnerships.size()));
                    int first = random.nextInt(2);
                    yield new DeckChoice(archetype, Wave1Simulation.deck(ruleset, List.of(pair.get(first),
                            pair.get(1 - first)), new int[]{11, 10}, random, universal(ruleset)));
                }
                case "pair-duo" -> {
                    String a;
                    String b;
                    do {
                        a = FACTIONS.get(random.nextInt(FACTIONS.size()));
                        b = FACTIONS.get(random.nextInt(FACTIONS.size()));
                    } while (a.equals(b) || PartnershipMap.EXPANSION_1.arePartners(a, b));
                    yield new DeckChoice(archetype, Wave1Simulation.deck(ruleset, List.of(a, b), new int[]{11, 10},
                            random, universal(ruleset)));
                }
                case "quad" -> {
                    List<String> factions = new ArrayList<>(FACTIONS);
                    shuffle(factions, random);
                    yield new DeckChoice(archetype, Wave1Simulation.deck(ruleset, factions.subList(0, 4),
                            new int[]{6, 5, 5, 5}, random, universal(ruleset)));
                }
                default -> new DeckChoice(archetype, randomDeck(ruleset, random));
            };
        });
    }

    /** Every universal card of the pack, in pack order. */
    static List<String> universal(ContentRuleset ruleset) {
        return ruleset.magic().stream().filter(m -> m.faction() == null).map(SourceDefinition::id).toList();
    }

    /** 21 random characters of the 180, one faction card of four random factions and four universal cards. */
    static ContentDeck randomDeck(ContentRuleset ruleset, RandomSource random) {
        List<String> characters = new ArrayList<>(ruleset.characters().stream().map(CharacterCard::id).toList());
        shuffle(characters, random);
        List<String> factions = new ArrayList<>(FACTIONS);
        shuffle(factions, random);
        List<String> magic = new ArrayList<>();
        for (String faction : factions.subList(0, 4)) {
            List<String> factionMagic = ruleset.magic().stream().filter(m -> faction.equals(m.faction()))
                    .map(SourceDefinition::id).toList();
            magic.add(factionMagic.get(random.nextInt(factionMagic.size())));
        }
        Wave1Simulation.fillUniversal(magic, random, universal(ruleset));
        return new ContentDeck(characters.subList(0, ContentDeck.CHARACTERS), magic);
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
    void runWaveFour() throws Exception {
        long seeds = Long.parseLong(System.getProperty("simulation.wave4.seeds"));
        long masterSeed = Long.parseLong(System.getProperty("simulation.masterSeed", String.valueOf(DEFAULT_MASTER_SEED)));
        DevelopmentPack pack = pack();
        assertThat(pack.report().errors()).isEmpty();
        String label = "E5 Wave 4 (" + pack.id() + ", " + pack.contentHash().substring(0, 12) + ")";
        Config config = new Config(label, pack.ruleset(), masterSeed, seeds,
                V3SimulationRunner.allPairings(V3Strategies.ALL), decks(pack), DISCLAIMER);
        Map<Pairing, Metrics> results = V3SimulationRunner.run(config, true, System.out::println);
        results.values().forEach(metrics -> assertThat(metrics.clusters).isEqualTo(seeds));
        Path output = Path.of("target", "simulation", "wave4");
        new V3SimulationReport(config, results).write(output);
        System.out.println("Report written to " + output.toAbsolutePath().resolve("report.md"));
    }
}
