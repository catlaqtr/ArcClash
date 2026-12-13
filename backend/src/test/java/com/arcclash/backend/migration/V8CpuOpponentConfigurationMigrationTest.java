package com.arcclash.backend.migration;

import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Migration V8 (E7, ADR-0010): the CPU opponent configuration. Existing participants keep their
 * meaning (no CPU deck, nothing randomized); the new columns accept only CPU configurations.
 */
@Testcontainers
class V8CpuOpponentConfigurationMigrationTest {

    @Container
    private static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer("postgres:17");

    private static final String CHECK_VIOLATION = "23514";

    private String url;

    @BeforeEach
    void createEmptyDatabase() throws SQLException {
        String database = "v8_" + UUID.randomUUID().toString().replace("-", "");
        try (Connection admin = DriverManager.getConnection(POSTGRES.getJdbcUrl(), POSTGRES.getUsername(), POSTGRES.getPassword());
             Statement statement = admin.createStatement()) {
            statement.execute("CREATE DATABASE " + database);
        }
        url = POSTGRES.getJdbcUrl().replaceFirst("/[^/?]+(\\?|$)", "/" + database + "$1");
    }

    @Test
    void existingParticipantsKeepTheirMeaning() throws SQLException {
        flyway("7").migrate();
        UUID match = match();
        execute(participant(match, "PLAYER_ONE", "HUMAN", "'" + "h".repeat(64) + "'", "NULL"));
        execute(participant(match, "PLAYER_TWO", "CPU", "NULL", "'dev-basic-v3'"));

        flyway(null).migrate();

        assertThat(Integer.parseInt(flyway(null).info().current().getVersion().getVersion())).isGreaterThanOrEqualTo(8);
        assertThat(query("SELECT kind || ':' || coalesce(cpu_deck_id, '-') || ':' || cpu_deck_randomized || ':'"
                + " || cpu_personality_randomized FROM match_participants ORDER BY seat"))
                .containsExactly("HUMAN:-:false:false", "CPU:-:false:false");
    }

    @Test
    void onlyACpuHasAConfigurationAndARandomDeckNamesTheDeckDrawn() throws SQLException {
        flyway(null).migrate();
        UUID chosen = match();
        execute(participant(chosen, "PLAYER_TWO", "CPU", "NULL", "'cpu2-hard-tactical'")
                .replace(") VALUES", ", cpu_deck_id, cpu_personality_randomized) VALUES")
                .replace("'{}')", "'{}', 'cpu-ninja-pirate', true)"));
        UUID random = match();
        execute(participant(random, "PLAYER_TWO", "CPU", "NULL", "'cpu2-easy-adaptive'")
                .replace(") VALUES", ", cpu_deck_id, cpu_deck_randomized) VALUES")
                .replace("'{}')", "'{}', 'cpu-beast-mech', true)"));

        UUID human = match();
        expect(participant(human, "PLAYER_ONE", "HUMAN", "'" + "a".repeat(64) + "'", "NULL")
                .replace(") VALUES", ", cpu_deck_id) VALUES").replace("'{}')", "'{}', 'cpu-ninja-pirate')"));
        expect(participant(human, "PLAYER_ONE", "HUMAN", "'" + "b".repeat(64) + "'", "NULL")
                .replace(") VALUES", ", cpu_personality_randomized) VALUES").replace("'{}')", "'{}', true)"));
        expect(participant(match(), "PLAYER_TWO", "CPU", "NULL", "'cpu2-hard-tactical'")
                .replace(") VALUES", ", cpu_deck_randomized) VALUES").replace("'{}')", "'{}', true)"));
        assertThat(query("SELECT count(*) FROM match_participants WHERE cpu_deck_id IS NOT NULL")).containsExactly("2");
    }

    private UUID match() throws SQLException {
        UUID id = UUID.randomUUID();
        execute("INSERT INTO matches (id, mode, status, current_set_number, ruleset_version, ruleset_snapshot) VALUES ('"
                + id + "','QUICK_DUEL','DRAFTING',1,'prototype-2','{}')");
        return id;
    }

    private static String participant(UUID match, String seat, String kind, String tokenHash, String strategy) {
        return "INSERT INTO match_participants (id, match_id, seat, kind, access_token_hash, cpu_strategy,"
                + " deck_snapshot) VALUES ('" + UUID.randomUUID() + "','" + match + "','" + seat + "','" + kind + "'," + tokenHash + "," + strategy + ",'{}')";
    }

    private void expect(String sql) {
        assertThatThrownBy(() -> execute(sql)).as(sql).isInstanceOfSatisfying(SQLException.class,
                e -> assertThat(e.getSQLState()).as(e.getMessage()).isEqualTo(CHECK_VIOLATION));
    }

    private Flyway flyway(String target) {
        var configuration = Flyway.configure()
                .dataSource(url, POSTGRES.getUsername(), POSTGRES.getPassword())
                .locations("classpath:db/migration");
        if (target != null) {
            configuration.target(target);
        }
        return configuration.load();
    }

    private void execute(String sql) throws SQLException {
        try (Connection connection = DriverManager.getConnection(url, POSTGRES.getUsername(), POSTGRES.getPassword());
             Statement statement = connection.createStatement()) {
            statement.execute(sql);
        }
    }

    private List<String> query(String sql) throws SQLException {
        try (Connection connection = DriverManager.getConnection(url, POSTGRES.getUsername(), POSTGRES.getPassword());
             Statement statement = connection.createStatement(); ResultSet rows = statement.executeQuery(sql)) {
            List<String> result = new ArrayList<>();
            while (rows.next()) {
                result.add(rows.getString(1));
            }
            return result;
        }
    }
}
