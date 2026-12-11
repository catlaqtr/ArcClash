package com.arcclash.backend.simulation;

import com.arcclash.backend.ruleset.development.DevelopmentPack;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The local comparison packs of the Wave 1 balance review: development packs generated from the
 * frozen baseline {@code wave1-baseline-1} and named {@link Wave1Variants}, so the baseline and the
 * R3 experiments can be played beside {@code dev-e5-wave1} in development matches and the Duel Lab.
 * They are experiments, not proposals; regenerate with {@code -Darcclash.wave1.write=true}.
 */
class Wave1ExperimentPacksTest {

    static final Path DEVELOPMENT = Path.of("src", "main", "resources", "content", "development");
    private static final JsonMapper JSON = JsonMapper.builder().build();
    private static final String NOTE = " Experimental comparison pack generated from the frozen baseline wave1-baseline-1"
            + " by Wave1ExperimentPacksTest: not a proposal, not balanced; every value is provisional.";

    record ExperimentPack(String id, String label, String description, List<String> variants) {
    }

    static final List<ExperimentPack> PACKS = List.of(
            new ExperimentPack("dev-e5-wave1-baseline-1", "E5 Wave 1, frozen baseline 1 (comparison)",
                    "The first Wave 1 proposal exactly as reviewed, before balance iteration 1.", List.of()),
            new ExperimentPack("dev-e5-wave1-r3b", "E5 Wave 1, R3 experiment B (tier III reshaped)",
                    "Balance iteration 1 plus T3b: each tier III keeps one point over tier II, moved off the"
                            + " faction's main attacking stat.", List.of("I1", "T3b", "GG")),
            new ExperimentPack("dev-e5-wave1-r3c", "E5 Wave 1, R3 experiment C (tier III reshaped, cross pairs +1)",
                    "Balance iteration 1 plus T3b and CP: cross-faction pairs one point higher; partnerships"
                            + " unchanged; three cross chains one point higher only to stay above their pairs.",
                    List.of("I1", "T3b", "CP", "GG")),
            new ExperimentPack("dev-e5-wave1-held", "E5 Wave 1, held candidates (Void Oracle, R5b, R8)",
                    "Balance iteration 1 plus the held candidates: Void Oracle 5/7/5 reclassified STRONG (its"
                            + " double negation unchanged), R5b without its Kage Master change (Flame Weaver,"
                            + " Vow Keeper, Powder Monkey) and R8 (Aegis one charge and DEF +2).",
                    List.of("HC", "GG")));

    @Test
    void theComparisonPacksMatchTheBaselineWithTheirVariants() throws IOException {
        String baseline = Wave1Simulation.resource(Wave1Simulation.BASELINE + "ruleset.json");
        ObjectNode basePack = (ObjectNode) JSON.readTree(Wave1Simulation.resource(Wave1Simulation.BASELINE + "pack.json"));
        boolean write = Boolean.getBoolean("arcclash.wave1.write");
        for (ExperimentPack experiment : PACKS) {
            ObjectNode ruleset = (ObjectNode) JSON.readTree(experiment.variants().isEmpty() ? baseline
                    : Wave1Variants.apply(baseline, experiment.variants()));
            ruleset.put("version", experiment.id());
            ObjectNode pack = JSON.createObjectNode();
            pack.put("label", experiment.label());
            pack.put("description", experiment.description() + NOTE);
            pack.set("deck", basePack.get("deck"));
            String rulesetJson = JSON.writerWithDefaultPrettyPrinter().writeValueAsString(ruleset) + "\n";
            String packJson = JSON.writerWithDefaultPrettyPrinter().writeValueAsString(pack) + "\n";
            DevelopmentPack expected = DevelopmentPack.read(rulesetJson, packJson);
            assertThat(expected.report().errors()).as(experiment.id()).isEmpty();

            Path dir = DEVELOPMENT.resolve(experiment.id());
            if (write) {
                Files.createDirectories(dir);
                Files.writeString(dir.resolve("ruleset.json"), rulesetJson, StandardCharsets.UTF_8);
                Files.writeString(dir.resolve("pack.json"), packJson, StandardCharsets.UTF_8);
            }
            assertThat(dir.resolve("ruleset.json")).as("regenerate with -Darcclash.wave1.write=true").exists();
            DevelopmentPack committed = DevelopmentPack.read(Files.readString(dir.resolve("ruleset.json")),
                    Files.readString(dir.resolve("pack.json")));
            assertThat(committed.contentHash()).as("regenerate %s with -Darcclash.wave1.write=true", experiment.id())
                    .isEqualTo(expected.contentHash());
            assertThat(committed.label()).isEqualTo(experiment.label());
            assertThat(committed.deck()).isEqualTo(expected.deck());
        }
    }
}
