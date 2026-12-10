package com.arcclash.backend.e2e;

import com.arcclash.backend.BackendApplication;
import com.arcclash.backend.e2e.HttpApiClient.Command;
import com.arcclash.backend.e2e.HttpApiClient.Player;
import org.junit.jupiter.api.Test;
import com.arcclash.backend.game.ruleset.StarterContent;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import tools.jackson.databind.JsonNode;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Match state lives only in PostgreSQL: an application instance can be stopped mid-match and a
 * fresh instance continues the same match from the database.
 */
@Testcontainers
class RestartRecoveryAcceptanceTest {

    @Container
    private static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer("postgres:17");

    private static ConfigurableApplicationContext startApplication() {
        return startApplication(null);
    }

    /**
     * @param newMatchContent content for newly created matches, or {@code null} for the default.
     *                        Test-only: replaces the {@code newMatchContent} bean definition, so no
     *                        property or runtime flag is involved.
     */
    private static ConfigurableApplicationContext startApplication(StarterContent newMatchContent, String... arguments) {
        SpringApplicationBuilder builder = new SpringApplicationBuilder(BackendApplication.class);
        if (newMatchContent != null) {
            builder.initializers(context -> context.addBeanFactoryPostProcessor(beanFactory -> {
                BeanDefinitionRegistry registry = (BeanDefinitionRegistry) beanFactory;
                registry.removeBeanDefinition("newMatchContent");
                registry.registerBeanDefinition("newMatchContent",
                        new RootBeanDefinition(StarterContent.class, () -> newMatchContent));
            }));
        }
        // Command-line arguments outrank application.properties (builder properties would not).
        List<String> all = new ArrayList<>(List.of(
                "--server.port=0",
                "--spring.datasource.url=" + POSTGRES.getJdbcUrl(),
                "--spring.datasource.username=" + POSTGRES.getUsername(),
                "--spring.datasource.password=" + POSTGRES.getPassword()));
        all.addAll(List.of(arguments));
        return builder.run(all.toArray(String[]::new));
    }

    private static HttpApiClient client(ConfigurableApplicationContext application) {
        return new HttpApiClient(application.getEnvironment().getRequiredProperty("local.server.port", Integer.class));
    }

    @Test
    void aMatchSurvivesAnApplicationRestart() {
        Player player = playAcrossARestart(null, new Random(11));
        assertStoredFormat(player, 2);
    }

    /**
     * A match created under prototype-1 keeps its pinned rules, cards and version-1 documents after
     * the application restarts with prototype-2 as the default for new matches (D11).
     */
    @Test
    void aPrototypeOneMatchKeepsItsRulesAcrossARestartToTheNewDefault() {
        Player player = playAcrossARestart(StarterContent.PROTOTYPE_1, new Random(12));

        assertStoredFormat(player, 1);
        assertThat(query("SELECT DISTINCT ruleset_version FROM matches WHERE id = ?", player.matchId()))
                .containsExactly("prototype-1");
        assertThat(query("SELECT DISTINCT event_id FROM match_duels WHERE match_id = ?", player.matchId()))
                .isSubsetOf("blood-moon", "heavy-fog", "knights-kingdom", "wind-festival");
        assertThat(query("SELECT magic_id FROM match_magic_selections WHERE match_id = ?", player.matchId()))
                .isSubsetOf("flame-blade", "iron-fortress", "lightning-dash", "dual-momentum", "weakening-curse",
                        "armor-shatter", "time-snare", "winters-grasp");
        assertThat(query("SELECT resolution::text FROM match_duels WHERE match_id = ?", player.matchId()))
                .noneMatch(json -> json.contains("SYNERGY"));
    }

    /**
     * A development match (contract v3) continues from its stored, hash-verified ruleset document
     * after a restart, even when the restarted instance has development content switched off: the
     * pack on disk only matters when a match is created.
     */
    @Test
    void aDevelopmentMatchContinuesFromItsStoredDocumentAfterARestart() {
        Random random = new Random(13);
        Player player;
        JsonNode beforeRestart;
        try (ConfigurableApplicationContext first = startApplication(null, "--arcclash.development-content.enabled=true")) {
            HttpApiClient api = client(first);
            var created = api.send("POST", "/api/matches", null,
                    java.util.Map.of("mode", "QUICK_DUEL", "developmentPack", "dev-e4-lab"), java.util.Map.of());
            assertThat(created.status()).as(created.raw()).isEqualTo(201);
            player = new Player(UUID.fromString(created.body().get("matchId").asString()),
                    created.body().get("participantToken").asString());
            JsonNode view = api.view(player).body();
            while (view.get("duels").isEmpty() || view.get("awaiting").asString().equals("YOUR_DRAFT_PICK")) {
                Command command = ExpansionDevelopmentAcceptanceTest.nextCommand(view, random);
                view = api.command(player, command.action(), command.body()).body();
            }
            beforeRestart = api.view(player).body();
        }

        try (ConfigurableApplicationContext second = startApplication()) {
            HttpApiClient api = client(second);
            assertThat(api.send("GET", "/api/development/content", null, null, java.util.Map.of()).status())
                    .as("development content is off on this instance").isEqualTo(404);
            JsonNode view = api.view(player).body();
            assertThat(view).as("identical state after restart").isEqualTo(beforeRestart);
            while (!view.get("awaiting").asString().equals("NOTHING")) {
                Command command = ExpansionDevelopmentAcceptanceTest.nextCommand(view, random);
                var response = api.command(player, command.action(), command.body());
                assertThat(response.status()).as(response.raw()).isEqualTo(200);
                view = response.body();
            }
            assertThat(view.get("status").asString()).isEqualTo("MATCH_COMPLETE");
            assertThat(view.get("contract").asString()).isEqualTo("V3");
            var refused = api.send("POST", "/api/matches", null,
                    java.util.Map.of("mode", "QUICK_DUEL", "developmentPack", "dev-e4-lab"), java.util.Map.of());
            assertThat(refused.status()).as("no new development match while it is off").isEqualTo(404);
            assertThat(refused.body().get("code").asString()).isEqualTo("development-content-unavailable");
        }

        // Under the production profile a development match is never served, even from a copied database.
        try (ConfigurableApplicationContext production = startApplication(null, "--spring.profiles.active=production")) {
            HttpApiClient api = client(production);
            var view = api.view(player);
            assertThat(view.status()).isEqualTo(404);
            assertThat(view.body().get("code").asString()).isEqualTo("development-content-unavailable");
            assertThat(view.raw()).as("nothing of the match is served").doesNotContain("lab-").doesNotContain("roster");
            var standard = api.send("POST", "/api/matches", null, java.util.Map.of("mode", "QUICK_DUEL"),
                    java.util.Map.of());
            assertThat(standard.status()).as("standard matches are unaffected").isEqualTo(201);
        }
        List<String> versions = new ArrayList<>();
        versions.addAll(query("SELECT deck_snapshot ->> 'formatVersion' FROM match_participants WHERE match_id = ?",
                player.matchId()));
        versions.addAll(query("SELECT resolution ->> 'formatVersion' FROM match_duels WHERE match_id = ?",
                player.matchId()));
        assertThat(versions).hasSizeGreaterThan(4).containsOnly("3");
        assertThat(query("SELECT ruleset_snapshot::text FROM matches WHERE id = ?", player.matchId()))
                .containsExactly((String) null);
    }

    /** Every stored document of the match (ruleset, both decks, every resolution) has this format version. */
    private static void assertStoredFormat(Player player, int version) {
        List<String> versions = new ArrayList<>();
        versions.addAll(query("SELECT ruleset_snapshot ->> 'formatVersion' FROM matches WHERE id = ?", player.matchId()));
        versions.addAll(query("SELECT deck_snapshot ->> 'formatVersion' FROM match_participants WHERE match_id = ?",
                player.matchId()));
        versions.addAll(query("SELECT resolution ->> 'formatVersion' FROM match_duels WHERE match_id = ?",
                player.matchId()));
        assertThat(versions).hasSizeGreaterThan(5).containsOnly(String.valueOf(version));
    }

    private static List<String> query(String sql, UUID matchId) {
        try (Connection connection = DriverManager.getConnection(POSTGRES.getJdbcUrl(), POSTGRES.getUsername(),
                POSTGRES.getPassword()); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setObject(1, matchId);
            List<String> values = new ArrayList<>();
            try (ResultSet rows = statement.executeQuery()) {
                while (rows.next()) {
                    values.add(rows.getString(1));
                }
            }
            return values;
        } catch (SQLException e) {
            throw new IllegalStateException(e);
        }
    }

    /** Plays part of a match on one instance, stops it, and finishes the match on a fresh default instance. */
    private static Player playAcrossARestart(StarterContent contentBeforeRestart, Random random) {
        Player player;
        JsonNode beforeRestart;
        try (ConfigurableApplicationContext first = startApplication(contentBeforeRestart)) {
            HttpApiClient api = client(first);
            player = api.createQuickDuel();
            JsonNode view = api.view(player).body();
            // Draft, select magic and resolve at least one duel before stopping.
            while (view.get("duels").isEmpty() || view.get("awaiting").asString().equals("YOUR_DRAFT_PICK")) {
                Command command = HttpApiClient.nextCommand(view, random);
                view = api.command(player, command.action(), command.body()).body();
            }
            beforeRestart = api.view(player).body();
        }

        try (ConfigurableApplicationContext second = startApplication()) {
            HttpApiClient api = client(second);
            JsonNode afterRestart = api.view(player).body();

            assertThat(afterRestart).as("identical state after restart").isEqualTo(beforeRestart);

            JsonNode view = afterRestart;
            while (!view.get("awaiting").asString().equals("NOTHING")) {
                Command command = HttpApiClient.nextCommand(view, random);
                var response = api.command(player, command.action(), command.body());
                assertThat(response.status()).as(response.raw()).isEqualTo(200);
                view = response.body();
            }
            assertThat(view.get("status").asString()).isEqualTo("MATCH_COMPLETE");
            assertThat(view.get("duels").size()).isGreaterThanOrEqualTo(beforeRestart.get("duels").size());
            assertThat(view.get("rulesetVersion").asString()).isEqualTo(beforeRestart.get("rulesetVersion").asString());
        }
        return player;
    }
}
