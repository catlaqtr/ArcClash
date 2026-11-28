package com.arcclash.backend.e2e;

import com.arcclash.backend.BackendApplication;
import com.arcclash.backend.e2e.HttpApiClient.Command;
import com.arcclash.backend.e2e.HttpApiClient.Player;
import org.junit.jupiter.api.Test;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import tools.jackson.databind.JsonNode;

import java.util.Random;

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
        // Command-line arguments outrank application.properties (builder properties would not).
        return new SpringApplicationBuilder(BackendApplication.class).run(
                "--server.port=0",
                "--spring.datasource.url=" + POSTGRES.getJdbcUrl(),
                "--spring.datasource.username=" + POSTGRES.getUsername(),
                "--spring.datasource.password=" + POSTGRES.getPassword());
    }

    private static HttpApiClient client(ConfigurableApplicationContext application) {
        return new HttpApiClient(application.getEnvironment().getRequiredProperty("local.server.port", Integer.class));
    }

    @Test
    void aMatchSurvivesAnApplicationRestart() {
        Random random = new Random(11);
        Player player;
        JsonNode beforeRestart;
        try (ConfigurableApplicationContext first = startApplication()) {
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
        }
    }
}
