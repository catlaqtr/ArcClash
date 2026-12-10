package com.arcclash.backend.ruleset.development;

import com.arcclash.backend.ruleset.RulesetRejectedException;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DevelopmentPackTest {
    static String resource(String path) throws IOException {
        try (InputStream in = DevelopmentPackTest.class.getResourceAsStream(path)) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    static DevelopmentPack labPack() throws IOException {
        return DevelopmentPack.read(resource("/content/development/dev-e4-lab/ruleset.json"),
                resource("/content/development/dev-e4-lab/pack.json"));
    }

    @Test
    void theE4LabFixtureIsAStructurallyValidDevelopmentPackWithAReadyDeck() throws IOException {
        DevelopmentPack pack = labPack();

        assertThat(pack.id()).isEqualTo("dev-e4-lab");
        assertThat(pack.report().errors()).isEmpty();
        assertThat(pack.deck().characterIds()).hasSize(21).doesNotHaveDuplicates();
        assertThat(pack.deck().magicIds()).hasSize(8).doesNotHaveDuplicates();
        assertThat(pack.contentHash()).matches("[0-9a-f]{64}");
        assertThat(pack.label()).contains("development");
    }

    @Test
    void aPackWhoseVersionLacksTheDevelopmentPrefixIsRejected() throws IOException {
        String ruleset = resource("/content/development/dev-e4-lab/ruleset.json")
                .replace("\"version\": \"dev-e4-lab\"", "\"version\": \"expansion-1\"");

        assertThatThrownBy(() -> DevelopmentPack.read(ruleset, resource("/content/development/dev-e4-lab/pack.json")))
                .isInstanceOf(RulesetRejectedException.class);
    }
}
