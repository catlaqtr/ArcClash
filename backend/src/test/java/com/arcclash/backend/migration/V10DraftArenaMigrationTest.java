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
 * Migration V10 (E9 Draft Arena): existing matches keep their rows and their statistics, arena
 * encounters never count as ordinary matches, sets or duels, finished development runs never reach
 * the arena statistics, and the database refuses a run, offer, pick or encounter that breaks the
 * arena's rules (a card offered or picked twice, a pick that was not offered, a second open encounter,
 * a CPU deck twice, an impossible record).
 */
@Testcontainers
class V10DraftArenaMigrationTest {

    @Container
    private static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer("postgres:17");

    private static final String CHECK_VIOLATION = "23514";
    private static final String UNIQUE_VIOLATION = "23505";
    private static final String FOREIGN_KEY_VIOLATION = "23503";

    private String url;
    private String devHash;

    @BeforeEach
    void createEmptyDatabase() throws SQLException {
        String database = "v10_" + UUID.randomUUID().toString().replace("-", "");
        try (Connection admin = DriverManager.getConnection(POSTGRES.getJdbcUrl(), POSTGRES.getUsername(), POSTGRES.getPassword());
             Statement statement = admin.createStatement()) {
            statement.execute("CREATE DATABASE " + database);
        }
        url = POSTGRES.getJdbcUrl().replaceFirst("/[^/?]+(\\?|$)", "/" + database + "$1");
    }

    @Test
    void existingMatchesKeepTheirRowsAndStatistics() throws SQLException {
        flyway("9").migrate();
        UUID quickDuel = standardMatch("QUICK_DUEL", "MATCH_COMPLETE", "PLAYER_ONE");
        set(quickDuel, 1, 3, 1, "PLAYER_ONE");
        UUID championship = standardMatch("CHAMPIONSHIP", "AWAITING_DUEL_SUBMISSION", null);
        set(championship, 1, 1, 0, null);
        List<String> before = query("SELECT id || ':' || status FROM statistics_matches ORDER BY id");

        flyway(null).migrate();

        assertThat(Integer.parseInt(flyway(null).info().current().getVersion().getVersion())).isGreaterThanOrEqualTo(10);
        assertThat(query("SELECT id || ':' || status FROM statistics_matches ORDER BY id")).isEqualTo(before);
        assertThat(query("SELECT count(*) FROM matches WHERE arena_run_id IS NULL AND arena_encounter_number IS NULL"))
                .containsExactly("2");
        assertThat(query("SELECT count(*) FROM statistics_sets")).containsExactly("1");
    }

    @Test
    void arenaEncountersAndDevelopmentRunsNeverReachOrdinaryStatistics() throws SQLException {
        flyway(null).migrate();
        UUID standard = standardMatch("QUICK_DUEL", "MATCH_COMPLETE", "PLAYER_ONE");
        set(standard, 1, 3, 0, "PLAYER_ONE");
        // A (hypothetical) non-development run and a development run, each with a finished encounter.
        UUID publishedRun = run("ABANDONED", "release-test", false, 0, 0, null, "ABANDONED");
        UUID developmentRun = run("COMPLETE", "dev-test", true, 7, 1, "{}", "SEVEN_WINS");
        UUID encounter = standardMatch("QUICK_DUEL", "MATCH_COMPLETE", "PLAYER_ONE");
        execute("UPDATE matches SET arena_run_id = '" + publishedRun + "', arena_encounter_number = 1 WHERE id = '"
                + encounter + "'");
        set(encounter, 1, 3, 2, "PLAYER_ONE");

        assertThat(query("SELECT id FROM statistics_matches")).containsExactly(standard.toString());
        assertThat(query("SELECT count(*) FROM statistics_sets")).containsExactly("1");
        assertThat(query("SELECT id FROM statistics_arena_runs")).containsExactly(publishedRun.toString());
        assertThat(query("SELECT count(*) FROM statistics_arena_runs WHERE id = '" + developmentRun + "'"))
                .containsExactly("0");
    }

    @Test
    void theDatabaseRefusesRunsThatBreakTheArenaRules() throws SQLException {
        flyway(null).migrate();
        expectState(CHECK_VIOLATION, () -> run("ENCOUNTERS", "dev-test", true, 7, 3, "{}", null));
        expectState(CHECK_VIOLATION, () -> run("ENCOUNTERS", "dev-test", true, 7, 0, "{}", null));
        expectState(CHECK_VIOLATION, () -> run("ENCOUNTERS", "dev-test", true, 0, 0, null, null));
        expectState(CHECK_VIOLATION, () -> run("CHARACTER_DRAFT", "dev-test", true, 1, 0, null, null));
        expectState(CHECK_VIOLATION, () -> run("COMPLETE", "dev-test", true, 6, 2, "{}", "SEVEN_WINS"));
        expectState(CHECK_VIOLATION, () -> run("COMPLETE", "dev-test", true, 6, 3, "{}", "SEVEN_WINS"));
        expectState(CHECK_VIOLATION, () -> run("ABANDONED", "dev-test", true, 0, 0, null, "THREE_LOSSES"));
        expectState(CHECK_VIOLATION, () -> run("CHARACTER_DRAFT", "dev-test", true, 0, 0, null, "ABANDONED"));
        expectState(CHECK_VIOLATION, () -> run("CHARACTER_DRAFT", "dev-test", false, 0, 0, null, null));
        expectState(CHECK_VIOLATION, () -> run("CHARACTER_DRAFT", "release-test", true, 0, 0, null, null));
        run("COMPLETE", "dev-test", true, 6, 3, "{}", "THREE_LOSSES");
        run("COMPLETE", "dev-test", true, 7, 2, "{}", "SEVEN_WINS");
    }

    @Test
    void theDatabaseRefusesRepeatedOffersUnofferedPicksAndSecondOpenEncounters() throws SQLException {
        flyway(null).migrate();
        UUID run = run("ENCOUNTERS", "dev-test", true, 0, 0, "{}", null);
        offer(run, "CHARACTER", 1, 1, "a");
        offer(run, "CHARACTER", 1, 2, "b");
        offer(run, "CHARACTER", 1, 3, "c");
        expectState(UNIQUE_VIOLATION, () -> offer(run, "CHARACTER", 2, 1, "a"));
        expectState(CHECK_VIOLATION, () -> offer(run, "CHARACTER", 22, 1, "z"));
        expectState(CHECK_VIOLATION, () -> offer(run, "MAGIC", 9, 1, "z"));
        offer(run, "MAGIC", 1, 1, "a"); // characters and magic are separate pools
        expectState(FOREIGN_KEY_VIOLATION, () -> pick(run, "CHARACTER", 1, "z"));
        pick(run, "CHARACTER", 1, "b");
        expectState(UNIQUE_VIOLATION, () -> pick(run, "CHARACTER", 1, "c"));

        UUID first = standardMatch("QUICK_DUEL", "MATCH_COMPLETE", "PLAYER_ONE");
        UUID second = standardMatch("QUICK_DUEL", "DRAFTING", null);
        UUID third = standardMatch("QUICK_DUEL", "DRAFTING", null);
        encounter(run, 1, first, 0, 0, "deck-a", "WIN");
        encounter(run, 2, second, 1, 0, "deck-b", null);
        expectState(UNIQUE_VIOLATION, () -> encounter(run, 3, third, 1, 1, "deck-c", null));
        expectState(UNIQUE_VIOLATION, () -> encounter(run, 3, third, 1, 1, "deck-a", "WIN"));
        expectState(CHECK_VIOLATION, () -> encounter(run, 3, third, 0, 0, "deck-c", "WIN"));
        expectState(CHECK_VIOLATION, () -> execute("UPDATE matches SET arena_run_id = '" + run + "' WHERE id = '"
                + third + "'"));
        UUID championship = standardMatch("CHAMPIONSHIP", "DRAFTING", null);
        expectState(CHECK_VIOLATION, () -> execute("UPDATE matches SET arena_run_id = '" + run
                + "', arena_encounter_number = 3 WHERE id = '" + championship + "'"));
    }

    private UUID run(String status, String version, boolean development, int wins, int losses, String deck,
                     String endReason) throws SQLException {
        UUID id = UUID.randomUUID();
        String hash = rulesetHash(version, development);
        boolean finished = endReason != null;
        execute("INSERT INTO arena_runs (id, status, ruleset_version, ruleset_hash, development, wins, losses,"
                + " deck_snapshot, end_reason, access_token_hash, created_at, updated_at, completed_at) VALUES ('"
                + id + "','" + status + "','" + version + "','" + hash + "'," + development + "," + wins + ","
                + losses + "," + (deck == null ? "NULL" : "'" + deck + "'") + ","
                + (finished ? "'" + endReason + "'" : "NULL") + ",'" + UUID.randomUUID().toString().replace("-", "")
                + "',now(),now()," + (finished ? "now()" : "NULL") + ")");
        return id;
    }

    private String rulesetHash(String version, boolean development) throws SQLException {
        String hash = "%064x".formatted(new java.math.BigInteger(1, (version + development)
                .getBytes(java.nio.charset.StandardCharsets.UTF_8))).substring(0, 64);
        execute("INSERT INTO ruleset_documents (content_hash, ruleset_version, contract, format_version, development,"
                + " document) VALUES ('" + hash + "','" + version + "','V3',3," + development + ",'{}')"
                + " ON CONFLICT DO NOTHING");
        return hash;
    }

    private void offer(UUID run, String kind, int pick, int slot, String card) throws SQLException {
        execute("INSERT INTO arena_offers (id, run_id, kind, pick_number, slot, card_id, created_at) VALUES ('"
                + UUID.randomUUID() + "','" + run + "','" + kind + "'," + pick + "," + slot + ",'" + card + "',now())");
    }

    private void pick(UUID run, String kind, int pick, String card) throws SQLException {
        execute("INSERT INTO arena_picks (id, run_id, kind, pick_number, card_id, picked_at) VALUES ('"
                + UUID.randomUUID() + "','" + run + "','" + kind + "'," + pick + ",'" + card + "',now())");
    }

    private void encounter(UUID run, int number, UUID match, int winsBefore, int lossesBefore, String deck,
                           String outcome) throws SQLException {
        execute("INSERT INTO arena_encounters (id, run_id, encounter_number, match_id, wins_before, losses_before,"
                + " difficulty, personality, strategy, cpu_deck_id, outcome, started_at, finished_at) VALUES ('"
                + UUID.randomUUID() + "','" + run + "'," + number + ",'" + match + "'," + winsBefore + ","
                + lossesBefore + ",'easy','combo','cpu2-easy-combo','" + deck + "',"
                + (outcome == null ? "NULL,now(),NULL" : "'" + outcome + "',now(),now()") + ")");
    }

    private UUID standardMatch(String mode, String status, String winner) throws SQLException {
        UUID id = UUID.randomUUID();
        boolean complete = winner != null;
        execute("INSERT INTO matches (id, mode, status, current_set_number, ruleset_version, ruleset_snapshot,"
                + " development, winner_side, completed_at) VALUES ('" + id + "','" + mode + "','" + status
                + "',1,'prototype-2','{}',false," + (complete ? "'" + winner + "'" : "NULL") + ","
                + (complete ? "now()" : "NULL") + ")");
        return id;
    }

    private void set(UUID match, int number, int one, int two, String winner) throws SQLException {
        execute("INSERT INTO match_sets (id, match_id, set_number, initial_priority_holder, player_one_wins,"
                + " player_two_wins, winner_side) VALUES ('" + UUID.randomUUID() + "','" + match + "'," + number
                + ",'PLAYER_ONE'," + one + "," + two + "," + (winner == null ? "NULL" : "'" + winner + "'") + ")");
    }

    private interface Sql {
        void run() throws SQLException;
    }

    private void expectState(String state, Sql sql) {
        assertThatThrownBy(sql::run).isInstanceOfSatisfying(SQLException.class,
                e -> assertThat(e.getSQLState()).as(e.getMessage()).isEqualTo(state));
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
