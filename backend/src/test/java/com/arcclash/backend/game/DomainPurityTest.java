package com.arcclash.backend.game;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Guards the architecture rule that the rules engine is framework-independent: production code
 * under {@code com.arcclash.backend.game} may only import other game packages and the JDK.
 */
class DomainPurityTest {

    private static final Path GAME_SOURCES = Path.of("src", "main", "java", "com", "arcclash", "backend", "game");

    @Test
    void gameDomainImportsOnlyGamePackagesAndTheJdk() throws IOException {
        List<String> violations = new ArrayList<>();
        try (Stream<Path> files = Files.walk(GAME_SOURCES)) {
            for (Path file : files.filter(f -> f.toString().endsWith(".java")).toList()) {
                for (String line : Files.readAllLines(file)) {
                    String trimmed = line.trim();
                    if (!trimmed.startsWith("import ")) {
                        continue;
                    }
                    String imported = trimmed.replaceFirst("^import (static )?", "");
                    if (!imported.startsWith("com.arcclash.backend.game.") && !imported.startsWith("java.")) {
                        violations.add(file.getFileName() + ": " + trimmed);
                    }
                }
            }
        }
        assertThat(violations).isEmpty();
    }
}
