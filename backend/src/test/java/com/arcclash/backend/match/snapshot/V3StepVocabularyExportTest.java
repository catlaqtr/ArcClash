package com.arcclash.backend.match.snapshot;

import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.RandomContent;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.DuelSetupV3;
import com.arcclash.backend.game.v3.engine.StepV3;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ArrayNode;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The contract-v3 step vocabulary exactly as the server serializes it, shared with the frontend
 * (E4 review): one real example of every step type and of every combination of optional fields,
 * produced by {@link DuelEngineV3} and {@link ContractV3Codec} on synthetic test content. The
 * frontend checks that its schema knows every field of every example
 * ({@code frontend/src/api/serverV3Contract.test.ts}); this test fails when the codec's output
 * changes without the shared fixture being regenerated with
 * {@code -Darcclash.v3steps.write=true}. Synthetic ids only: this is not game content.
 */
class V3StepVocabularyExportTest {
    static final Path FIXTURE = Path.of("..", "frontend", "src", "test", "fixtures", "v3-steps-backend.json");
    private static final ObjectMapper JSON = JsonMapper.builder().enable(SerializationFeature.INDENT_OUTPUT).build();

    /** First example of each step type and set of present fields, in a stable order. */
    static ArrayNode examples() {
        DuelEngineV3 engine = new DuelEngineV3();
        ContractV3Codec codec = new ContractV3Codec();
        RandomContent content = new RandomContent(77L);
        Map<String, JsonNode> byShape = new TreeMap<>();
        for (int i = 0; i < 5_000; i++) {
            DuelSetupV3 setup = content.duel();
            String stored = codec.writeResolution(setup.event().id(), setup.duelNumber(),
                    engine.resolve(setup, new SeededRandomSource(i)));
            for (JsonNode step : JSON.readTree(stored).get("steps")) {
                TreeSet<String> fields = new TreeSet<>();
                step.propertyNames().forEach(fields::add);
                step.values().forEach(value -> {
                    if (value.isObject() && value.has("kind")) { // a source: is its controller present?
                        fields.add(value.has("controller") ? "~controlled" : "~uncontrolled");
                    }
                });
                byShape.putIfAbsent(step.get("type").asString() + " " + fields, step);
            }
        }
        ArrayNode all = JSON.createArrayNode();
        byShape.values().forEach(all::add);
        return all;
    }

    @Test
    void everyStepTypeIsCoveredAndTheSharedFixtureMatchesTheCodec() throws IOException {
        ArrayNode examples = examples();
        TreeSet<String> types = new TreeSet<>();
        examples.forEach(step -> types.add(step.get("type").asString()));
        assertThat(types).hasSize(StepV3.class.getPermittedSubclasses().length);

        String rendered = JSON.writeValueAsString(examples) + "\n";
        if (Boolean.getBoolean("arcclash.v3steps.write")) {
            Files.writeString(FIXTURE, rendered, StandardCharsets.UTF_8);
        }
        assertThat(Files.exists(FIXTURE)).as("run with -Darcclash.v3steps.write=true to create " + FIXTURE).isTrue();
        assertThat(JSON.readTree(Files.readString(FIXTURE, StandardCharsets.UTF_8)))
                .as("regenerate %s with -Darcclash.v3steps.write=true", FIXTURE).isEqualTo(examples);
        assertThat(Arrays.stream(StepV3.class.getPermittedSubclasses()).count()).isEqualTo(35);
    }
}
