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
 * Migration V9 (E8 Championship): a fourth set is refused, existing sets keep their rows, and set and
 * duel statistics read only through {@code statistics_matches} (never legacy or development matches),
 * counting one row per decided set and per resolved duel, never a set as a match.
 */
@Testcontainers
class V9ChampionshipStatisticsMigrationTest {

    @Container
    private static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer("postgres:17");

    private static final String CHECK_VIOLATION = "23514";

    private String url;

    @BeforeEach
    void createEmptyDatabase() throws SQLException {
        String database = "v9_" + UUID.randomUUID().toString().replace("-", "");
        try (Connection admin = DriverManager.getConnection(POSTGRES.getJdbcUrl(), POSTGRES.getUsername(), POSTGRES.getPassword());
             Statement statement = admin.createStatement()) {
            statement.execute("CREATE DATABASE " + database);
        }
        url = POSTGRES.getJdbcUrl().replaceFirst("/[^/?]+(\\?|$)", "/" + database + "$1");
    }

    @Test
    void existingSetsStayAndAFourthSetIsRefused() throws SQLException {
        flyway("8").migrate();
        UUID quickDuel = match("QUICK_DUEL", "DRAFTING", false, null);
        set(quickDuel, 1, 0, 0, null);

        flyway(null).migrate();

        assertThat(Integer.parseInt(flyway(null).info().current().getVersion().getVersion())).isGreaterThanOrEqualTo(9);
        assertThat(query("SELECT count(*) FROM match_sets")).containsExactly("1");
        UUID championship = match("CHAMPIONSHIP", "DRAFTING", false, null);
        set(championship, 1, 3, 1, "PLAYER_ONE");
        set(championship, 2, 2, 3, "PLAYER_TWO");
        set(championship, 3, 0, 0, null);
        assertThatThrownBy(() -> set(championship, 4, 0, 0, null)).isInstanceOfSatisfying(SQLException.class,
                e -> assertThat(e.getSQLState()).as(e.getMessage()).isEqualTo(CHECK_VIOLATION));
    }

    @Test
    void setAndDuelStatisticsCountOnlyCountableMatchesAndKeepMatchesSetsAndDuelsApart() throws SQLException {
        flyway(null).migrate();
        // A complete 2-1 Championship: one match, three sets, twelve duels (8 won by PLAYER_ONE, 4 by PLAYER_TWO).
        UUID championship = match("CHAMPIONSHIP", "MATCH_COMPLETE", false, "PLAYER_ONE");
        set(championship, 1, 3, 1, "PLAYER_ONE");
        set(championship, 2, 2, 3, "PLAYER_TWO");
        set(championship, 3, 3, 0, "PLAYER_ONE");
        duels(championship, 1, "PLAYER_ONE", "PLAYER_ONE", "PLAYER_TWO", "PLAYER_ONE");
        duels(championship, 2, "PLAYER_TWO", "PLAYER_ONE", "PLAYER_ONE", "PLAYER_TWO", "PLAYER_TWO");
        duels(championship, 3, "PLAYER_ONE", "PLAYER_ONE", "PLAYER_ONE");
        // A development Championship and a set still being played never count.
        UUID development = match("CHAMPIONSHIP", "MATCH_COMPLETE", true, "PLAYER_TWO");
        set(development, 1, 0, 3, "PLAYER_TWO");
        duels(development, 1, "PLAYER_TWO", "PLAYER_TWO", "PLAYER_TWO");
        UUID ongoing = match("QUICK_DUEL", "AWAITING_DUEL_SUBMISSION", false, null);
        set(ongoing, 1, 1, 0, null);
        duels(ongoing, 1, "PLAYER_ONE");

        assertThat(query("SELECT count(*) FROM statistics_matches WHERE mode = 'CHAMPIONSHIP'")).containsExactly("1");
        assertThat(query("SELECT count(*) FROM statistics_matches WHERE status = 'MATCH_COMPLETE'")).containsExactly("1");
        assertThat(query("SELECT mode || ':' || set_number || ':' || winner_side FROM statistics_sets ORDER BY set_number"))
                .containsExactly("CHAMPIONSHIP:1:PLAYER_ONE", "CHAMPIONSHIP:2:PLAYER_TWO", "CHAMPIONSHIP:3:PLAYER_ONE");
        assertThat(query("SELECT winner_side || ':' || count(*) FROM statistics_duels WHERE match_id = '" + championship
                + "' GROUP BY winner_side ORDER BY winner_side")).containsExactly("PLAYER_ONE:8", "PLAYER_TWO:4");
        assertThat(query("SELECT count(*) FROM statistics_duels")).as("12 + the ongoing match's resolved duel")
                .containsExactly("13");
        assertThat(query("SELECT count(*) FROM statistics_duels WHERE match_id = '" + development + "'"))
                .containsExactly("0");
    }

    private UUID match(String mode, String status, boolean development, String winner) throws SQLException {
        UUID id = UUID.randomUUID();
        boolean complete = winner != null;
        String completion = "," + (complete ? "'" + winner + "'" : "NULL") + "," + (complete ? "now()" : "NULL") + ")";
        if (development) { // a development match pins a development ruleset document (V7)
            String hash = "%064x".formatted(new java.math.BigInteger(1, id.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8)))
                    .substring(0, 64);
            execute("INSERT INTO ruleset_documents (content_hash, ruleset_version, contract, format_version, development,"
                    + " document) VALUES ('" + hash + "','dev-test','V3',3,true,'{}')");
            execute("INSERT INTO matches (id, mode, status, current_set_number, ruleset_version, ruleset_hash,"
                    + " development, winner_side, completed_at) VALUES ('" + id + "','" + mode + "','" + status
                    + "',1,'dev-test','" + hash + "',true" + completion);
        } else {
            execute("INSERT INTO matches (id, mode, status, current_set_number, ruleset_version, ruleset_snapshot,"
                    + " development, winner_side, completed_at) VALUES ('" + id + "','" + mode + "','" + status
                    + "',1,'prototype-2','{}',false" + completion);
        }
        return id;
    }

    private void set(UUID match, int number, int one, int two, String winner) throws SQLException {
        execute("INSERT INTO match_sets (id, match_id, set_number, initial_priority_holder, player_one_wins,"
                + " player_two_wins, winner_side) VALUES ('" + UUID.randomUUID() + "','" + match + "'," + number
                + ",'PLAYER_ONE'," + one + "," + two + "," + (winner == null ? "NULL" : "'" + winner + "'") + ")");
    }

    private void duels(UUID match, int set, String... winners) throws SQLException {
        for (int i = 0; i < winners.length; i++) {
            int duel = i + 1;
            execute("INSERT INTO match_event_offers (id, match_id, set_number, duel_number, chooser_side, option_number,"
                    + " event_id) VALUES ('" + UUID.randomUUID() + "','" + match + "'," + set + "," + duel + ","
                    + (duel == 1 ? "NULL" : "'PLAYER_TWO'") + ",1,'clear-skies')");
            execute("INSERT INTO match_duels (id, match_id, set_number, duel_number, event_id, priority_holder,"
                    + " winner_side, tie_break, resolution, resolved_at) VALUES ('" + UUID.randomUUID() + "','" + match
                    + "'," + set + "," + duel + ",'clear-skies','PLAYER_ONE','" + winners[i] + "','NONE','{}',now())");
        }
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
