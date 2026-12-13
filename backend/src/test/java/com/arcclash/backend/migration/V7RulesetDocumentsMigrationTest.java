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
 * Migration V7 (E4): stored ruleset documents and development matches. Existing matches, their
 * inline snapshots and every row keep their data; the new invariants reject their violations.
 */
@Testcontainers
class V7RulesetDocumentsMigrationTest {

    @Container
    private static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer("postgres:17");

    private static final String UNIQUE_VIOLATION = "23505";
    private static final String CHECK_VIOLATION = "23514";
    private static final String FOREIGN_KEY_VIOLATION = "23503";
    private static final String INTEGRITY_VIOLATION = "23000";
    private static final String HASH_A = "a".repeat(64);
    private static final String HASH_B = "b".repeat(64);
    private static final String HASH_C = "c".repeat(64);

    private String url;

    @BeforeEach
    void createEmptyDatabase() throws SQLException {
        String database = "v7_" + UUID.randomUUID().toString().replace("-", "");
        try (Connection admin = DriverManager.getConnection(POSTGRES.getJdbcUrl(), POSTGRES.getUsername(), POSTGRES.getPassword());
             Statement statement = admin.createStatement()) {
            statement.execute("CREATE DATABASE " + database);
        }
        url = POSTGRES.getJdbcUrl().replaceFirst("/[^/?]+(\\?|$)", "/" + database + "$1");
    }

    @Test
    void freshDatabaseMigratesToTheLatestVersion() throws SQLException {
        flyway(null).migrate();

        assertThat(Integer.parseInt(flyway(null).info().current().getVersion().getVersion())).isGreaterThanOrEqualTo(7);
        assertThat(query("SELECT COUNT(*) FROM ruleset_documents")).containsExactly("0");
        assertThat(query("SELECT COUNT(*) FROM statistics_matches")).containsExactly("0");
    }

    @Test
    void existingMatchesKeepTheirSnapshotsAndAreOrdinaryMatches() throws SQLException {
        flyway("6").migrate();
        UUID legacy = UUID.randomUUID();
        execute("INSERT INTO matches (id, mode, status, finished, player_one_set_wins, player_two_set_wins) VALUES ('"
                + legacy + "','QUICK_DUEL','LEGACY',false,0,0)");
        UUID prototypeOne = inlineMatch("prototype-1", "{\"formatVersion\":1}");
        UUID prototypeTwo = inlineMatch("prototype-2", "{\"formatVersion\":2,\"x\":1}");
        String before = String.join("|", query("SELECT id || ':' || status || ':' || ruleset_version || ':' || "
                + "COALESCE(ruleset_snapshot::text, '-') || ':' || version FROM matches ORDER BY id"));

        flyway(null).migrate();

        assertThat(String.join("|", query("SELECT id || ':' || status || ':' || ruleset_version || ':' || "
                + "COALESCE(ruleset_snapshot::text, '-') || ':' || version FROM matches ORDER BY id"))).isEqualTo(before);
        assertThat(query("SELECT COUNT(*) FROM matches WHERE ruleset_hash IS NULL AND NOT development"))
                .containsExactly("3");
        assertThat(query("SELECT id FROM statistics_matches"))
                .containsExactlyInAnyOrder(prototypeOne.toString(), prototypeTwo.toString());
    }

    @Test
    void rulesetDocumentsAreImmutableAndPublishedVersionsUnique() throws SQLException {
        flyway(null).migrate();
        execute(document(HASH_A, "dev-lab", true));
        execute(document(HASH_B, "dev-lab", true)); // edited development content: a new document, same version

        expect(UNIQUE_VIOLATION, document(HASH_A, "dev-lab", true));
        expect(INTEGRITY_VIOLATION, "UPDATE ruleset_documents SET document = '{}' WHERE content_hash = '" + HASH_A + "'");
        expect(INTEGRITY_VIOLATION, "DELETE FROM ruleset_documents WHERE content_hash = '" + HASH_A + "'");
        expect(CHECK_VIOLATION, document(HASH_C, "expansion-9", true));   // development needs the dev- prefix
        expect(CHECK_VIOLATION, document(HASH_C, "dev-other", false));    // published never has it
        expect(CHECK_VIOLATION, document("not-a-hash", "dev-lab", true));
        expect(CHECK_VIOLATION, "INSERT INTO ruleset_documents (content_hash, ruleset_version, contract, format_version,"
                + " development, document) VALUES ('" + HASH_C + "','dev-x','V2',3,true,'{}')");

        execute(document(HASH_C, "expansion-9", false));
        // a published version is never overwritten: another document under the same version is refused
        expect(UNIQUE_VIOLATION, document("d".repeat(64), "expansion-9", false));
        assertThat(query("SELECT document FROM ruleset_documents WHERE content_hash = '" + HASH_A + "'"))
                .containsExactly("{\"v\":\"dev-lab\"}");
    }

    @Test
    void matchesPinExactlyOneKindOfRulesetAndDevelopmentMatchesAreExcludedFromStatistics() throws SQLException {
        flyway(null).migrate();
        execute(document(HASH_A, "dev-lab", true));
        UUID development = UUID.randomUUID();
        execute("INSERT INTO matches (id, mode, status, current_set_number, ruleset_version, ruleset_hash, development)"
                + " VALUES ('" + development + "','QUICK_DUEL','DRAFTING',1,'dev-lab','" + HASH_A + "',true)");
        UUID ordinary = inlineMatch("prototype-2", "{}");

        assertThat(query("SELECT id FROM statistics_matches")).containsExactly(ordinary.toString());
        // neither or both pins
        expect(CHECK_VIOLATION, "INSERT INTO matches (id, mode, status, current_set_number, ruleset_version) VALUES ('"
                + UUID.randomUUID() + "','QUICK_DUEL','DRAFTING',1,'dev-lab')");
        expect(CHECK_VIOLATION, "INSERT INTO matches (id, mode, status, current_set_number, ruleset_version,"
                + " ruleset_snapshot, ruleset_hash) VALUES ('" + UUID.randomUUID() + "','QUICK_DUEL','DRAFTING',1,"
                + "'dev-lab','{}','" + HASH_A + "')");
        // an unknown document, and a development match with an inline snapshot
        expect(FOREIGN_KEY_VIOLATION, "INSERT INTO matches (id, mode, status, current_set_number, ruleset_version,"
                + " ruleset_hash) VALUES ('" + UUID.randomUUID() + "','QUICK_DUEL','DRAFTING',1,'dev-lab','" + HASH_B + "')");
        expect(CHECK_VIOLATION, "INSERT INTO matches (id, mode, status, current_set_number, ruleset_version,"
                + " ruleset_snapshot, development) VALUES ('" + UUID.randomUUID() + "','QUICK_DUEL','DRAFTING',1,"
                + "'prototype-2','{}',true)");
        // a document that a match pins cannot be removed either (trigger and foreign key)
        expect(INTEGRITY_VIOLATION, "DELETE FROM ruleset_documents WHERE content_hash = '" + HASH_A + "'");
    }

    private UUID inlineMatch(String version, String snapshot) throws SQLException {
        UUID id = UUID.randomUUID();
        execute("INSERT INTO matches (id, mode, status, current_set_number, ruleset_version, ruleset_snapshot) VALUES ('"
                + id + "','QUICK_DUEL','DRAFTING',1,'" + version + "','" + snapshot + "')");
        return id;
    }

    private static String document(String hash, String version, boolean development) {
        return "INSERT INTO ruleset_documents (content_hash, ruleset_version, contract, format_version, development,"
                + " document) VALUES ('" + hash + "','" + version + "','V3',3," + development + ",'{\"v\":\"" + version
                + "\"}')";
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
