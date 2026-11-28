package com.arcclash.backend.migration;

import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.FlywayException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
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
 * Upgrading databases created before migration V5 (set-scoped draft uniqueness), and the manual
 * recovery documented in docs/upgrades/V5-draft-uniqueness.md. The documented SQL files are
 * executed as-is, so the instructions stay verified.
 */
@Testcontainers
class V5DraftUniquenessMigrationTest {

    private static final Path UPGRADE_DOCS = Path.of("..", "docs", "upgrades");

    @Container
    private static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer("postgres:17");

    private String url;

    @BeforeEach
    void createEmptyDatabase() throws SQLException {
        String database = "v5_" + UUID.randomUUID().toString().replace("-", "");
        try (Connection admin = connect(POSTGRES.getJdbcUrl()); Statement statement = admin.createStatement()) {
            statement.execute("CREATE DATABASE " + database);
        }
        url = POSTGRES.getJdbcUrl().replaceFirst("/[^/?]+(\\?|$)", "/" + database + "$1");
    }

    @Test
    void validLegacyDraftDataUpgradesUnchanged() throws SQLException {
        migrateTo("4");
        UUID match = insertMatch();
        insertOffers(match, "PLAYER_ONE", 1, 1, "a", "b", "c");
        insertPick(match, "PLAYER_ONE", 1, 1, "a");
        insertOffers(match, "PLAYER_ONE", 1, 2, "d", "e", "f");

        flyway(null).migrate();

        assertThat(currentVersion()).isEqualTo("5");
        assertThat(count("match_draft_offers")).isEqualTo(6);
        assertThat(count("match_draft_picks")).isEqualTo(1);
    }

    @Test
    void repeatedOfferWithinASetMakesV5FailWithoutChangingTheDatabase() throws SQLException {
        migrateTo("4");
        UUID match = insertMatch();
        insertOffers(match, "PLAYER_ONE", 1, 1, "a", "b", "c");
        insertPick(match, "PLAYER_ONE", 1, 1, "a");
        insertOffers(match, "PLAYER_ONE", 1, 2, "b", "d", "e"); // "b" offered again: pre-fix bug

        assertThatThrownBy(() -> flyway(null).migrate()).isInstanceOf(FlywayException.class);

        // PostgreSQL runs the migration in a transaction: nothing applied, nothing recorded.
        assertThat(currentVersion()).isEqualTo("4");
        assertThat(query("SELECT COUNT(*) FROM flyway_schema_history WHERE NOT success")).containsExactly("0");
        assertThat(constraintNames("match_draft_offers"))
                .contains("match_draft_offers_match_id_player_side_character_id_set_nu_key")
                .doesNotContain("uq_draft_offers_set_character");
        assertThat(count("match_draft_offers")).isEqualTo(6);
    }

    @Test
    void documentedFindAndResetScriptsRemoveOnlyConflictingDraftsThenV5Succeeds() throws Exception {
        migrateTo("4");
        UUID broken = insertMatch();
        UUID healthy = insertMatch();
        // broken match, player one: "b" offered twice in set 1
        insertOffers(broken, "PLAYER_ONE", 1, 1, "a", "b", "c");
        insertPick(broken, "PLAYER_ONE", 1, 1, "a");
        insertOffers(broken, "PLAYER_ONE", 1, 2, "b", "d", "e");
        // same match, player two: valid
        insertOffers(broken, "PLAYER_TWO", 1, 1, "a", "b", "c");
        insertPick(broken, "PLAYER_TWO", 1, 1, "c");
        // another match: valid
        insertOffers(healthy, "PLAYER_ONE", 1, 1, "x", "y", "z");
        insertPick(healthy, "PLAYER_ONE", 1, 1, "y");

        List<String> conflicts = query(readScript("v5-find-conflicting-draft-sets.sql"));
        assertThat(conflicts).containsExactly(broken + "|PLAYER_ONE|1|b");

        execute(readScript("v5-reset-conflicting-draft-sets.sql"));

        assertThat(query(readScript("v5-find-conflicting-draft-sets.sql"))).isEmpty();
        assertThat(query("SELECT COUNT(*) FROM match_draft_offers WHERE match_id = '" + broken
                + "' AND player_side = 'PLAYER_ONE'")).containsExactly("0");
        assertThat(query("SELECT COUNT(*) FROM match_draft_picks WHERE match_id = '" + broken
                + "' AND player_side = 'PLAYER_ONE'")).containsExactly("0");
        assertThat(count("match_draft_offers")).as("other drafts kept").isEqualTo(6);
        assertThat(count("match_draft_picks")).as("other picks kept").isEqualTo(2);
        assertThat(count("matches")).as("matches kept").isEqualTo(2);

        flyway(null).migrate();
        assertThat(currentVersion()).isEqualTo("5");
    }

    private void migrateTo(String version) {
        flyway(version).migrate();
        assertThat(currentVersion()).isEqualTo(version);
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

    private String currentVersion() {
        return flyway(null).info().current().getVersion().getVersion();
    }

    private UUID insertMatch() throws SQLException {
        UUID id = UUID.randomUUID();
        execute("INSERT INTO matches (id, mode, status) VALUES ('" + id + "', 'CHAMPIONSHIP', 'DRAFTING')");
        return id;
    }

    private void insertOffers(UUID match, String side, int set, int pick, String... characters) throws SQLException {
        for (int option = 1; option <= characters.length; option++) {
            execute("INSERT INTO match_draft_offers (id, match_id, player_side, set_number, pick_number, character_id,"
                    + " option_number) VALUES ('" + UUID.randomUUID() + "', '" + match + "', '" + side + "', " + set
                    + ", " + pick + ", '" + characters[option - 1] + "', " + option + ")");
        }
    }

    private void insertPick(UUID match, String side, int set, int pick, String character) throws SQLException {
        execute("INSERT INTO match_draft_picks (id, match_id, player_side, set_number, pick_number, character_id)"
                + " VALUES ('" + UUID.randomUUID() + "', '" + match + "', '" + side + "', " + set + ", " + pick
                + ", '" + character + "')");
    }

    private long count(String table) throws SQLException {
        return Long.parseLong(query("SELECT COUNT(*) FROM " + table).getFirst());
    }

    private List<String> constraintNames(String table) throws SQLException {
        return query("SELECT conname FROM pg_constraint WHERE conrelid = '" + table + "'::regclass");
    }

    private void execute(String sql) throws SQLException {
        try (Connection connection = connect(url); Statement statement = connection.createStatement()) {
            statement.execute(sql);
        }
    }

    /** Rows rendered as column values joined with '|'. */
    private List<String> query(String sql) throws SQLException {
        try (Connection connection = connect(url); Statement statement = connection.createStatement();
             ResultSet rows = statement.executeQuery(sql)) {
            List<String> result = new ArrayList<>();
            int columns = rows.getMetaData().getColumnCount();
            while (rows.next()) {
                List<String> values = new ArrayList<>();
                for (int column = 1; column <= columns; column++) {
                    values.add(rows.getString(column));
                }
                result.add(String.join("|", values));
            }
            return result;
        }
    }

    private static Connection connect(String jdbcUrl) throws SQLException {
        return DriverManager.getConnection(jdbcUrl, POSTGRES.getUsername(), POSTGRES.getPassword());
    }

    private static String readScript(String name) throws IOException {
        return Files.readString(UPGRADE_DOCS.resolve(name));
    }
}
