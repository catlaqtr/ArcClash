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
 * Migration V6 on a fresh database and on representative pre-V6 data, plus the database-level
 * invariants it introduces (each constraint rejects its violation).
 */
@Testcontainers
class V6PersistedMatchStateMigrationTest {

    @Container
    private static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer("postgres:17");

    private static final String UNIQUE_VIOLATION = "23505";
    private static final String CHECK_VIOLATION = "23514";
    private static final String FOREIGN_KEY_VIOLATION = "23503";

    private String url;

    @BeforeEach
    void createEmptyDatabase() throws SQLException {
        String database = "v6_" + UUID.randomUUID().toString().replace("-", "");
        try (Connection admin = DriverManager.getConnection(POSTGRES.getJdbcUrl(), POSTGRES.getUsername(), POSTGRES.getPassword());
             Statement statement = admin.createStatement()) {
            statement.execute("CREATE DATABASE " + database);
        }
        url = POSTGRES.getJdbcUrl().replaceFirst("/[^/?]+(\\?|$)", "/" + database + "$1");
    }

    @Test
    void freshDatabaseMigratesToTheLatestVersion() throws SQLException {
        flyway(null).migrate();

        assertThat(flyway(null).info().current().getVersion().getVersion()).isEqualTo("6");
        assertThat(query("SELECT COUNT(*) FROM matches")).containsExactly("0");
    }

    @Test
    void existingMatchesBecomeLegacyAndKeepAllTheirData() throws SQLException {
        flyway("5").migrate();
        UUID created = legacyMatch("QUICK_DUEL", "CREATED", false, 0, 0);
        UUID drafting = legacyMatch("CHAMPIONSHIP", "DRAFTING", false, 0, 0);
        UUID inProgress = legacyMatch("QUICK_DUEL", "IN_PROGRESS", false, 0, 0);
        UUID finished = legacyMatch("CHAMPIONSHIP", "FINISHED", true, 1, 2);
        execute("INSERT INTO match_draft_offers VALUES ('" + UUID.randomUUID() + "','" + drafting
                + "','PLAYER_ONE',1,1,'ninja_moon_veil',1)");
        execute("INSERT INTO match_draft_picks VALUES ('" + UUID.randomUUID() + "','" + drafting
                + "','PLAYER_ONE',1,1,'ninja_moon_veil')");

        flyway(null).migrate();

        assertThat(query("SELECT id || ':' || status FROM matches ORDER BY created_at, id"))
                .containsExactlyInAnyOrder(created + ":LEGACY", drafting + ":LEGACY", inProgress + ":LEGACY",
                        finished + ":LEGACY");
        assertThat(query("SELECT finished || ':' || player_one_set_wins || ':' || player_two_set_wins || ':' || mode"
                + " FROM matches WHERE id = '" + finished + "'")).containsExactly("true:1:2:CHAMPIONSHIP");
        assertThat(query("SELECT COUNT(*) FROM match_draft_offers")).containsExactly("1");
        assertThat(query("SELECT COUNT(*) FROM match_draft_picks")).containsExactly("1");
        assertThat(query("SELECT COUNT(*) FROM match_participants")).as("legacy matches get no participants")
                .containsExactly("0");
    }

    /** The optional manual cleanup in docs/upgrades/V6-legacy-matches.md, executed as documented. */
    @Test
    void documentedLegacyCleanupRemovesOnlyLegacyMatches() throws Exception {
        flyway("5").migrate();
        UUID legacy = legacyMatch("QUICK_DUEL", "DRAFTING", false, 0, 0);
        execute("INSERT INTO match_draft_offers VALUES ('" + UUID.randomUUID() + "','" + legacy
                + "','PLAYER_ONE',1,1,'ninja_moon_veil',1)");
        execute("INSERT INTO match_draft_picks VALUES ('" + UUID.randomUUID() + "','" + legacy
                + "','PLAYER_ONE',1,1,'ninja_moon_veil')");
        flyway(null).migrate();
        UUID active = activeMatch();
        execute("INSERT INTO match_draft_offers VALUES ('" + UUID.randomUUID() + "','" + active
                + "','PLAYER_ONE',1,1,'ninja_mist_runner',1)");

        assertThat(query(script("v6-list-legacy-matches.sql"))).containsExactly(legacy.toString());

        execute(script("v6-delete-legacy-matches.sql"));

        assertThat(query(script("v6-list-legacy-matches.sql"))).isEmpty();
        assertThat(query("SELECT id FROM matches")).containsExactly(active.toString());
        assertThat(query("SELECT match_id FROM match_draft_offers")).containsExactly(active.toString());
        assertThat(query("SELECT COUNT(*) FROM match_draft_picks")).containsExactly("0");
    }

    private static String script(String name) throws java.io.IOException {
        return java.nio.file.Files.readString(java.nio.file.Path.of("..", "docs", "upgrades", name));
    }

    @Test
    void schemaEnforcesMatchIntegrity() throws SQLException {
        flyway(null).migrate();
        UUID match = activeMatch();
        String deck = "'{\"characters\":[],\"magic\":[]}'";

        // participants
        execute("INSERT INTO match_participants VALUES ('" + UUID.randomUUID() + "','" + match
                + "','PLAYER_ONE','HUMAN','" + "a".repeat(64) + "',NULL," + deck + ")");
        expect(UNIQUE_VIOLATION, "INSERT INTO match_participants VALUES ('" + UUID.randomUUID() + "','" + match
                + "','PLAYER_ONE','CPU',NULL,'weighted-v1'," + deck + ")");
        expect(CHECK_VIOLATION, "INSERT INTO match_participants VALUES ('" + UUID.randomUUID() + "','" + match
                + "','PLAYER_TWO','HUMAN',NULL,NULL," + deck + ")");
        expect(CHECK_VIOLATION, "INSERT INTO match_participants VALUES ('" + UUID.randomUUID() + "','" + match
                + "','PLAYER_TWO','CPU','" + "b".repeat(64) + "','weighted-v1'," + deck + ")");

        // sets: score and winner must agree
        execute("INSERT INTO match_sets VALUES ('" + UUID.randomUUID() + "','" + match + "',1,'PLAYER_ONE',2,1,NULL)");
        expect(UNIQUE_VIOLATION, "INSERT INTO match_sets VALUES ('" + UUID.randomUUID() + "','" + match + "',1,'PLAYER_ONE',0,0,NULL)");
        expect(CHECK_VIOLATION, "INSERT INTO match_sets VALUES ('" + UUID.randomUUID() + "','" + match + "',2,'PLAYER_ONE',3,1,NULL)");
        expect(CHECK_VIOLATION, "INSERT INTO match_sets VALUES ('" + UUID.randomUUID() + "','" + match + "',2,'PLAYER_ONE',4,0,'PLAYER_ONE')");

        // duels: number range and all-or-nothing resolution
        UUID duel = UUID.randomUUID();
        execute("INSERT INTO match_duels (id, match_id, set_number, duel_number, event_id, priority_holder) VALUES ('"
                + duel + "','" + match + "',1,1,'blood-moon','PLAYER_ONE')");
        expect(UNIQUE_VIOLATION, "INSERT INTO match_duels (id, match_id, set_number, duel_number, event_id, priority_holder)"
                + " VALUES ('" + UUID.randomUUID() + "','" + match + "',1,1,'heavy-fog','PLAYER_ONE')");
        expect(CHECK_VIOLATION, "INSERT INTO match_duels (id, match_id, set_number, duel_number, event_id, priority_holder)"
                + " VALUES ('" + UUID.randomUUID() + "','" + match + "',1,6,'heavy-fog','PLAYER_ONE')");
        expect(CHECK_VIOLATION, "UPDATE match_duels SET winner_side = 'PLAYER_ONE' WHERE id = '" + duel + "'");

        // submissions: one per side per duel, fighter and magic once per set, duel scope must match
        submission(duel, match, 1, "PLAYER_ONE", "ninja_moon_veil", "flame-blade");
        expect(UNIQUE_VIOLATION, submissionSql(duel, match, 1, "PLAYER_ONE", "ninja_mist_runner", null));
        UUID duelTwo = UUID.randomUUID();
        execute("INSERT INTO match_duels (id, match_id, set_number, duel_number, event_id, priority_holder) VALUES ('"
                + duelTwo + "','" + match + "',1,2,'heavy-fog','PLAYER_TWO')");
        expect(UNIQUE_VIOLATION, submissionSql(duelTwo, match, 1, "PLAYER_ONE", "ninja_moon_veil", null));
        expect(UNIQUE_VIOLATION, submissionSql(duelTwo, match, 1, "PLAYER_ONE", "ninja_mist_runner", "flame-blade"));
        submission(duelTwo, match, 1, "PLAYER_ONE", "ninja_mist_runner", null);
        expect(FOREIGN_KEY_VIOLATION, submissionSql(duelTwo, match, 2, "PLAYER_TWO", "ninja_mist_runner", null));

        // event offers: duel 1 is one server-random event; later duels name the chooser
        execute("INSERT INTO match_event_offers VALUES ('" + UUID.randomUUID() + "','" + match + "',1,1,NULL,1,'blood-moon')");
        expect(CHECK_VIOLATION, "INSERT INTO match_event_offers VALUES ('" + UUID.randomUUID() + "','" + match
                + "',1,1,NULL,2,'heavy-fog')");
        expect(CHECK_VIOLATION, "INSERT INTO match_event_offers VALUES ('" + UUID.randomUUID() + "','" + match
                + "',1,2,NULL,1,'heavy-fog')");
        execute("INSERT INTO match_event_offers VALUES ('" + UUID.randomUUID() + "','" + match + "',1,2,'PLAYER_TWO',1,'heavy-fog')");
        expect(UNIQUE_VIOLATION, "INSERT INTO match_event_offers VALUES ('" + UUID.randomUUID() + "','" + match
                + "',1,2,'PLAYER_TWO',2,'heavy-fog')");

        // matches: completion fields travel together; legacy rows are the only rows without a ruleset
        expect(CHECK_VIOLATION, "UPDATE matches SET status = 'MATCH_COMPLETE' WHERE id = '" + match + "'");
        expect(CHECK_VIOLATION, "INSERT INTO matches (id, mode, status) VALUES ('" + UUID.randomUUID() + "','QUICK_DUEL','DRAFTING')");
        expect(CHECK_VIOLATION, "UPDATE matches SET status = 'FINISHED' WHERE id = '" + match + "'");
        expect(CHECK_VIOLATION, "INSERT INTO matches (id, mode, status, ruleset_version, ruleset_snapshot) VALUES ('"
                + UUID.randomUUID() + "','QUICK_DUEL','DRAFTING','prototype-1','{}')"); // NULL set number
    }

    private UUID legacyMatch(String mode, String status, boolean finished, int oneSets, int twoSets) throws SQLException {
        UUID id = UUID.randomUUID();
        execute("INSERT INTO matches (id, mode, status, finished, player_one_set_wins, player_two_set_wins) VALUES ('"
                + id + "','" + mode + "','" + status + "'," + finished + "," + oneSets + "," + twoSets + ")");
        return id;
    }

    private UUID activeMatch() throws SQLException {
        UUID id = UUID.randomUUID();
        execute("INSERT INTO matches (id, mode, status, current_set_number, ruleset_version, ruleset_snapshot) VALUES ('"
                + id + "','QUICK_DUEL','DRAFTING',1,'prototype-1','{}')");
        return id;
    }

    private void submission(UUID duel, UUID match, int set, String side, String character, String magic) throws SQLException {
        execute(submissionSql(duel, match, set, side, character, magic));
    }

    private static String submissionSql(UUID duel, UUID match, int set, String side, String character, String magic) {
        return "INSERT INTO match_duel_submissions (id, duel_id, match_id, set_number, player_side, character_id, stance,"
                + " magic_id) VALUES ('" + UUID.randomUUID() + "','" + duel + "','" + match + "'," + set + ",'" + side
                + "','" + character + "','ATTACK'," + (magic == null ? "NULL" : "'" + magic + "'") + ")";
    }

    private void expect(String sqlState, String sql) {
        assertThatThrownBy(() -> execute(sql)).as(sql).isInstanceOfSatisfying(SQLException.class,
                e -> assertThat(e.getSQLState()).as(e.getMessage()).isEqualTo(sqlState));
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
