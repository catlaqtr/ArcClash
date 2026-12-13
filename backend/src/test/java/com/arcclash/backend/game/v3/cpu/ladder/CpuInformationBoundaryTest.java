package com.arcclash.backend.game.v3.cpu.ladder;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.RecordComponent;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The information boundary of the E7 CPU (ADR-0003, ADR-0005, ADR-0010), checked structurally: the
 * decision views hold exactly the CPU's own state and public information, nothing in the ladder can
 * reach a match, a repository or a random generator of its own, and only {@code CpuTurns} builds views
 * from match state.
 */
class CpuInformationBoundaryTest {

    private static List<String> components(Class<?> record) {
        return Arrays.stream(record.getRecordComponents()).map(RecordComponent::getName).toList();
    }

    @Test
    void theViewsHoldOnlyOwnAndPublicInformation() {
        assertThat(components(CpuDraftView.class)).containsExactly("knowledge", "setNumber", "ownDeckCharacters",
                "ownDeckMagic", "offer", "ownPicks", "ownOfferedThisSet", "revealed");
        assertThat(components(CpuMagicView.class)).containsExactly("knowledge", "setNumber", "ownDeckMagic",
                "ownRoster", "revealed");
        assertThat(components(CpuDuelView.class)).containsExactly("knowledge", "state", "event");
        assertThat(components(CpuEventView.class)).containsExactly("knowledge", "state", "offered");
        assertThat(components(CpuSetState.class)).containsExactly("seat", "setNumber", "duelNumber", "ownWins",
                "opponentWins", "priorityHolder", "ownRoster", "ownRemaining", "ownUnusedMagic", "ownHistory",
                "previousEventId", "revealed");
        // A revealed duel is what both players saw at the reveal: fighter, stances, magic, result.
        assertThat(components(RevealedDuel.class)).containsExactly("setNumber", "duelNumber", "eventId",
                "opponentFighter", "opponentSubmittedStance", "opponentFinalStance", "opponentMagicId", "opponentWon");
        assertThat(components(PublicKnowledge.class)).containsExactly("ruleset", "catalog");
    }

    @Test
    void theCpuPlayerSeesOnlyTheViewsAndItsRandomSource() {
        for (Method method : CpuPlayer.class.getDeclaredMethods()) {
            if (Modifier.isStatic(method.getModifiers()) || method.getName().equals("id")) {
                continue;
            }
            assertThat(method.getParameterTypes()).as(method.getName()).hasSize(2);
            assertThat(method.getParameterTypes()[0].getSimpleName()).matches("Cpu(Draft|Magic|Event|Duel)View");
            assertThat(method.getParameterTypes()[1].getSimpleName()).isEqualTo("RandomSource");
        }
    }

    private static Stream<Path> sources(String root) throws IOException {
        return Files.walk(Path.of(root)).filter(p -> p.toString().endsWith(".java"));
    }

    @Test
    void theLadderImportsNeitherMatchStateNorFrameworksNorItsOwnRandomness() throws IOException {
        try (Stream<Path> files = sources("src/main/java/com/arcclash/backend/game/v3/cpu/ladder")) {
            for (Path file : files.toList()) {
                String text = Files.readString(file);
                assertThat(text).as(file.toString())
                        .doesNotContain("import com.arcclash.backend.match")
                        .doesNotContain("import com.arcclash.backend.persistence")
                        .doesNotContain("import org.springframework")
                        .doesNotContain("import jakarta")
                        .doesNotContain("new Random(")
                        .doesNotContain("Math.random")
                        .doesNotContain("System.nanoTime")
                        .doesNotContain("System.currentTimeMillis")
                        .doesNotContain("System.getProperty")
                        .doesNotContain("Boolean.getBoolean");
            }
        }
    }

    @Test
    void onlyCpuTurnsBuildsDecisionViewsInProductionCode() throws IOException {
        List<String> constructors = List.of("new CpuDuelView(", "new CpuSetState(", "new CpuDraftView(",
                "new CpuMagicView(", "new CpuEventView(", "new RevealedDuel(");
        try (Stream<Path> files = sources("src/main/java")) {
            for (Path file : files.toList()) {
                String name = file.toString().replace('\\', '/');
                if (name.endsWith("match/service/CpuTurns.java")
                        || name.contains("game/v3/cpu/ladder/")) {
                    continue;
                }
                String text = Files.readString(file);
                for (String constructor : constructors) {
                    assertThat(text).as(name).doesNotContain(constructor);
                }
            }
        }
        // Inside the ladder, a view is only ever re-wrapped from another view (an event planner asks
        // the duel planner about each offered event): never assembled from anything else.
        try (Stream<Path> files = sources("src/main/java/com/arcclash/backend/game/v3/cpu/ladder")) {
            for (Path file : files.toList()) {
                String text = Files.readString(file);
                assertThat(text).as(file.toString()).doesNotContain("new CpuSetState(").doesNotContain("new RevealedDuel(");
            }
        }
    }
}
