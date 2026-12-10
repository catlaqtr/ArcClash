package com.arcclash.backend.ruleset;

import com.arcclash.backend.content.data.ContentDocuments;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** The publication guard: development and synthetic content can never be stored as a published ruleset. */
class RulesetPublicationTest {

    static String resource(String path) throws IOException {
        try (InputStream in = RulesetPublicationTest.class.getResourceAsStream(path)) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private static ContentRuleset renamed(String path, String from, String to) throws IOException {
        return ContentDocuments.read(resource(path).replace("\"version\": \"" + from + "\"", "\"version\": \"" + to + "\""));
    }

    @Test
    void theLabPackIsADevelopmentRuleset() throws IOException {
        ContentRuleset lab = ContentDocuments.read(resource("/content/development/dev-e4-lab/ruleset.json"));

        assertThatCode(() -> RulesetPublication.DEVELOPMENT.check(lab)).doesNotThrowAnyException();
        assertThatThrownBy(() -> RulesetPublication.PUBLISHED.check(lab)).isInstanceOf(RulesetRejectedException.class)
                .hasMessageContaining("expansion-");
    }

    @Test
    void developmentContentRenamedAsAnExpansionFailsCompleteValidation() throws IOException {
        ContentRuleset disguised = renamed("/content/development/dev-e4-lab/ruleset.json", "dev-e4-lab", "expansion-1");

        assertThatThrownBy(() -> RulesetPublication.PUBLISHED.check(disguised)).isInstanceOf(RulesetRejectedException.class)
                .hasMessageContaining("validation error");
        assertThatThrownBy(() -> RulesetPublication.DEVELOPMENT.check(disguised))
                .isInstanceOf(RulesetRejectedException.class).hasMessageContaining("dev-");
    }

    @Test
    void syntheticTestContentIsNeverPublishable() throws IOException {
        ContentRuleset synthetic = ContentDocuments.read(resource("/content/synthetic-v3.json"));
        ContentRuleset disguised = renamed("/content/synthetic-v3.json", "test-v3-synthetic", "expansion-2");

        assertThatThrownBy(() -> RulesetPublication.PUBLISHED.check(synthetic)).isInstanceOf(RulesetRejectedException.class);
        assertThatThrownBy(() -> RulesetPublication.DEVELOPMENT.check(synthetic)).isInstanceOf(RulesetRejectedException.class);
        assertThatThrownBy(() -> RulesetPublication.PUBLISHED.check(disguised)).isInstanceOf(RulesetRejectedException.class);
    }

    @Test
    void developmentPacksShipOnlyFromTheDevelopmentFolderAndNoTestContentShipsInMain() throws IOException {
        // Synthetic test content lives only in test resources: the application jar never contains it.
        assertThatCode(() -> resource("/content/synthetic-v3.json")).doesNotThrowAnyException();
        java.nio.file.Path main = java.nio.file.Path.of("src", "main", "resources");
        try (var files = java.nio.file.Files.walk(main)) {
            files.filter(java.nio.file.Files::isRegularFile).forEach(file -> {
                String text;
                try {
                    text = java.nio.file.Files.readString(file);
                } catch (IOException | java.io.UncheckedIOException e) {
                    return; // binary files
                }
                org.assertj.core.api.Assertions.assertThat(text).as(file.toString()).doesNotContain("test-v3-synthetic");
                if (text.contains("\"contentFormat\"")) {
                    org.assertj.core.api.Assertions.assertThat(main.relativize(file).toString().replace(java.io.File.separatorChar, '/'))
                            .as("content documents in main resources are development packs").startsWith("content/development/");
                }
            });
        }
    }
}
