package com.arcclash.backend.migration;

import com.arcclash.backend.match.entity.MatchEntity;
import com.arcclash.backend.match.model.MatchStatus;
import com.arcclash.backend.match.repository.MatchRepository;
import com.arcclash.backend.match.service.MatchState;
import com.arcclash.backend.match.service.MatchStateStore;
import com.arcclash.backend.match.view.MatchView;
import com.arcclash.backend.match.view.MatchViewAssembler;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.Map;
import java.util.TreeMap;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Opt-in, read-only check of a real local database after an upgrade (E4 review): every match that
 * is not legacy loads through the production {@link MatchStateStore} (pinned ruleset and decks,
 * hashes and content verified) and assembles into its human player's view, as a request would.
 * Nothing is written: the connection pool is read-only, Flyway is off and every transaction rolls
 * back. Run it against the Docker database, never in CI:
 *
 * <pre>POSTGRES_PASSWORD=... ./mvnw test -Dtest=LocalDatabaseRecoveryCheck -Darcclash.local-db.check=true -Djacoco.skip=true</pre>
 */
@EnabledIfSystemProperty(named = "arcclash.local-db.check", matches = "true")
@SpringBootTest(properties = {
        "spring.flyway.enabled=false",
        "spring.datasource.hikari.read-only=true",
        "spring.datasource.hikari.data-source-properties.readOnlyMode=always",
        "arcclash.development-content.enabled=false"
})
class LocalDatabaseRecoveryCheck {
    @Autowired
    private MatchRepository matches;
    @Autowired
    private MatchStateStore store;
    @Autowired
    private MatchViewAssembler assembler;
    @Autowired
    private JdbcTemplate jdbc;
    @Autowired
    private PlatformTransactionManager transactions;

    @Test
    void everyStoredMatchLoadsAndAssemblesWithoutWriting() {
        assertThat(jdbc.queryForObject("SHOW transaction_read_only", String.class)).isEqualTo("on");
        TransactionTemplate readOnly = new TransactionTemplate(transactions);
        readOnly.setReadOnly(true);
        Map<String, Integer> loaded = new TreeMap<>();
        int legacy = 0;
        for (MatchEntity listed : matches.findAll()) {
            if (listed.getStatus() == MatchStatus.LEGACY) {
                legacy++;
                continue;
            }
            readOnly.executeWithoutResult(tx -> {
                MatchEntity match = matches.findById(listed.getId()).orElseThrow();
                MatchState state = store.load(match);
                MatchView view = assembler.assemble(state, state.cpuSeat().opponent());
                assertThat(view.matchId()).isEqualTo(match.getId());
                assertThat(view.rulesetVersion()).isEqualTo(match.getRulesetVersion());
                loaded.merge(match.getRulesetVersion() + (match.isDevelopment() ? " (development)" : "") + " "
                        + match.getStatus(), 1, Integer::sum);
                tx.setRollbackOnly();
            });
        }
        System.out.println("[local-db-check] loaded and assembled: " + loaded + "; legacy (not resumable by design): "
                + legacy);
        assertThat(loaded).isNotEmpty();
    }
}
