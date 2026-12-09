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

        assertThat(Integer.parseInt(flyway(null).info().current().getVersion().getVersion())).isGreaterThanOrEqualTo(6);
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
        // A Phase 1 Championship in its second set: a fresh draft may repeat set-1 cards (allowed since V5),
        // and the CPU side was written by clients with 20-character ids.
        execute("INSERT INTO match_draft_offers VALUES ('" + UUID.randomUUID() + "','" + drafting
                + "','PLAYER_ONE',2,1,'ninja_moon_veil',1)");
        execute("INSERT INTO match_draft_picks VALUES ('" + UUID.randomUUID() + "','" + drafting
                + "','PLAYER_ONE',2,1,'ninja_moon_veil')");
        execute("INSERT INTO match_draft_picks VALUES ('" + UUID.randomUUID() + "','" + drafting
                + "','PLAYER_TWO',2,1,'pirate_storm_captain')");

        flyway(null).migrate();

        assertThat(query("SELECT id || ':' || status FROM matches ORDER BY created_at, id"))
                .containsExactlyInAnyOrder(created + ":LEGACY", drafting + ":LEGACY", inProgress + ":LEGACY",
                        finished + ":LEGACY");
        assertThat(query("SELECT finished || ':' || player_one_set_wins || ':' || player_two_set_wins || ':' || mode"
                + " FROM matches WHERE id = '" + finished + "'")).containsExactly("true:1:2:CHAMPIONSHIP");
        assertThat(query("SELECT COUNT(*) FROM match_draft_offers")).containsExactly("2");
        assertThat(query("SELECT set_number || ':' || player_side || ':' || character_id FROM match_draft_picks"))
                .containsExactlyInAnyOrder("1:PLAYER_ONE:ninja_moon_veil", "2:PLAYER_ONE:ninja_moon_veil",
                        "2:PLAYER_TWO:pirate_storm_captain");
        assertThat(query("SELECT COUNT(*) FROM match_participants")).as("legacy matches get no participants")
                .containsExactly("0");

        // New matches work next to the legacy rows, under every new constraint.
        UUID active = activeMatch();
        execute("INSERT INTO match_draft_picks VALUES ('" + UUID.randomUUID() + "','" + active
                + "','PLAYER_ONE',1,1,'" + "x".repeat(40) + "')");
        assertThat(query("SELECT status FROM matches WHERE id = '" + active + "'")).containsExactly("DRAFTING");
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

        // participants: only a human holds a token (and a token-use time); only the CPU has a strategy
        participant(match, "PLAYER_ONE", "HUMAN", "'" + "a".repeat(64) + "'", "NULL", "NULL");
        expect(UNIQUE_VIOLATION, participantSql(match, "PLAYER_ONE", "CPU", "NULL", "NULL", "'weighted-v1'"));
        expect(CHECK_VIOLATION, participantSql(match, "PLAYER_TWO", "HUMAN", "NULL", "NULL", "NULL"));
        expect(CHECK_VIOLATION, participantSql(match, "PLAYER_TWO", "CPU", "'" + "b".repeat(64) + "'", "NULL", "'weighted-v1'"));
        expect(CHECK_VIOLATION, participantSql(match, "PLAYER_TWO", "CPU", "NULL", "now()", "'weighted-v1'"));
        expect(UNIQUE_VIOLATION, participantSql(activeMatch(), "PLAYER_ONE", "HUMAN",
                "'" + "a".repeat(64) + "'", "NULL", "NULL"));

        // sets: score and winner must agree
        execute("INSERT INTO match_sets VALUES ('" + UUID.randomUUID() + "','" + match + "',1,'PLAYER_ONE',2,1,NULL)");
        expect(UNIQUE_VIOLATION, "INSERT INTO match_sets VALUES ('" + UUID.randomUUID() + "','" + match + "',1,'PLAYER_ONE',0,0,NULL)");
        expect(CHECK_VIOLATION, "INSERT INTO match_sets VALUES ('" + UUID.randomUUID() + "','" + match + "',2,'PLAYER_ONE',3,1,NULL)");
        expect(CHECK_VIOLATION, "INSERT INTO match_sets VALUES ('" + UUID.randomUUID() + "','" + match + "',2,'PLAYER_ONE',4,0,'PLAYER_ONE')");

        // magic selections: two different cards per player and set, in slots 1 and 2
        magicSelection(match, 1, "PLAYER_ONE", 1, "flame-blade");
        expect(UNIQUE_VIOLATION, magicSelectionSql(match, 1, "PLAYER_ONE", 2, "flame-blade"));
        magicSelection(match, 1, "PLAYER_ONE", 2, "time-snare");
        expect(UNIQUE_VIOLATION, magicSelectionSql(match, 1, "PLAYER_ONE", 1, "iron-fortress"));
        expect(CHECK_VIOLATION, magicSelectionSql(match, 1, "PLAYER_ONE", 3, "iron-fortress"));

        // event offers: duel 1 is one server-random event; later duels name the chooser
        eventOffer(match, 1, 1, null, 1, "blood-moon");
        expect(CHECK_VIOLATION, eventOfferSql(match, 1, 1, null, 2, "heavy-fog"));
        expect(CHECK_VIOLATION, eventOfferSql(match, 1, 2, null, 1, "heavy-fog"));
        eventOffer(match, 1, 2, "PLAYER_TWO", 1, "heavy-fog");
        expect(UNIQUE_VIOLATION, eventOfferSql(match, 1, 2, "PLAYER_TWO", 2, "heavy-fog"));

        // duels: number range, all-or-nothing resolution, and the event must have been offered
        UUID duel = UUID.randomUUID();
        execute(duelSql(duel, match, 1, 1, "blood-moon"));
        expect(UNIQUE_VIOLATION, duelSql(UUID.randomUUID(), match, 1, 1, "blood-moon"));
        expect(CHECK_VIOLATION, duelSql(UUID.randomUUID(), match, 1, 6, "heavy-fog"));
        expect(FOREIGN_KEY_VIOLATION, duelSql(UUID.randomUUID(), match, 1, 2, "wind-festival"));
        expect(CHECK_VIOLATION, "UPDATE match_duels SET winner_side = 'PLAYER_ONE' WHERE id = '" + duel + "'");
        UUID duelTwo = UUID.randomUUID();
        execute(duelSql(duelTwo, match, 1, 2, "heavy-fog"));

        // submissions: one per side per duel; drafted fighter, once per set; selected magic, once per set
        draftPick(match, "PLAYER_ONE", 1, 1, "ninja_moon_veil");
        draftPick(match, "PLAYER_ONE", 1, 2, "ninja_mist_runner");
        submission(duel, match, 1, "PLAYER_ONE", "ninja_moon_veil", "flame-blade");
        expect(UNIQUE_VIOLATION, submissionSql(duel, match, 1, "PLAYER_ONE", "ninja_mist_runner", null));
        expect(UNIQUE_VIOLATION, submissionSql(duelTwo, match, 1, "PLAYER_ONE", "ninja_moon_veil", null));
        expect(UNIQUE_VIOLATION, submissionSql(duelTwo, match, 1, "PLAYER_ONE", "ninja_mist_runner", "flame-blade"));
        expect(FOREIGN_KEY_VIOLATION, submissionSql(duelTwo, match, 1, "PLAYER_ONE", "knight_iron_guard", null));
        expect(FOREIGN_KEY_VIOLATION, submissionSql(duelTwo, match, 1, "PLAYER_ONE", "ninja_mist_runner", "iron-fortress"));
        submission(duelTwo, match, 1, "PLAYER_ONE", "ninja_mist_runner", "time-snare");
        expect(FOREIGN_KEY_VIOLATION, submissionSql(duelTwo, match, 2, "PLAYER_TWO", "ninja_mist_runner", null));

        // matches: completion fields travel together; legacy rows are the only rows without a ruleset
        expect(CHECK_VIOLATION, "UPDATE matches SET status = 'MATCH_COMPLETE' WHERE id = '" + match + "'");
        expect(CHECK_VIOLATION, "INSERT INTO matches (id, mode, status) VALUES ('" + UUID.randomUUID() + "','QUICK_DUEL','DRAFTING')");
        expect(CHECK_VIOLATION, "UPDATE matches SET status = 'FINISHED' WHERE id = '" + match + "'");
        expect(CHECK_VIOLATION, "INSERT INTO matches (id, mode, status, ruleset_version, ruleset_snapshot) VALUES ('"
                + UUID.randomUUID() + "','QUICK_DUEL','DRAFTING','prototype-1','{}')"); // NULL set number
    }

    private void participant(UUID match, String seat, String kind, String tokenHash, String tokenUsedAt,
                             String strategy) throws SQLException {
        execute(participantSql(match, seat, kind, tokenHash, tokenUsedAt, strategy));
    }

    private static String participantSql(UUID match, String seat, String kind, String tokenHash, String tokenUsedAt,
                                         String strategy) {
        return "INSERT INTO match_participants (id, match_id, seat, kind, access_token_hash, access_token_used_at,"
                + " cpu_strategy, deck_snapshot) VALUES ('" + UUID.randomUUID() + "','" + match + "','" + seat + "','"
                + kind + "'," + tokenHash + "," + tokenUsedAt + "," + strategy + ",'{\"characters\":[],\"magic\":[]}')";
    }

    private void magicSelection(UUID match, int set, String side, int slot, String magic) throws SQLException {
        execute(magicSelectionSql(match, set, side, slot, magic));
    }

    private static String magicSelectionSql(UUID match, int set, String side, int slot, String magic) {
        return "INSERT INTO match_magic_selections (id, match_id, set_number, player_side, slot, magic_id) VALUES ('"
                + UUID.randomUUID() + "','" + match + "'," + set + ",'" + side + "'," + slot + ",'" + magic + "')";
    }

    private void eventOffer(UUID match, int set, int duel, String chooser, int option, String event) throws SQLException {
        execute(eventOfferSql(match, set, duel, chooser, option, event));
    }

    private static String eventOfferSql(UUID match, int set, int duel, String chooser, int option, String event) {
        return "INSERT INTO match_event_offers (id, match_id, set_number, duel_number, chooser_side, option_number,"
                + " event_id) VALUES ('" + UUID.randomUUID() + "','" + match + "'," + set + "," + duel + ","
                + (chooser == null ? "NULL" : "'" + chooser + "'") + "," + option + ",'" + event + "')";
    }

    private static String duelSql(UUID duel, UUID match, int set, int number, String event) {
        return "INSERT INTO match_duels (id, match_id, set_number, duel_number, event_id, priority_holder) VALUES ('"
                + duel + "','" + match + "'," + set + "," + number + ",'" + event + "','PLAYER_ONE')";
    }

    private void draftPick(UUID match, String side, int set, int pick, String character) throws SQLException {
        execute("INSERT INTO match_draft_picks (id, match_id, player_side, set_number, pick_number, character_id)"
                + " VALUES ('" + UUID.randomUUID() + "','" + match + "','" + side + "'," + set + "," + pick + ",'"
                + character + "')");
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
