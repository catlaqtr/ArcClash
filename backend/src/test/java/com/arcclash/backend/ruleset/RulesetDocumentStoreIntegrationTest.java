package com.arcclash.backend.ruleset;

import com.arcclash.backend.TestcontainersConfiguration;
import com.arcclash.backend.content.data.ContentDocuments;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.match.error.MatchDataCorruptionException;
import com.arcclash.backend.match.snapshot.ContractV3Codec;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.support.TransactionTemplate;

import java.io.IOException;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Stored ruleset documents: written once by content hash, verified on every load from the
 * database (a fresh store has no cache, as after a restart), and refused when corrupted.
 */
@SpringBootTest
@Import(TestcontainersConfiguration.class)
class RulesetDocumentStoreIntegrationTest {
    @Autowired
    private RulesetDocumentStore store;
    @Autowired
    private RulesetDocumentRepository repository;
    @Autowired
    private ContractV3Codec codec;
    @Autowired
    private TransactionTemplate transactions;
    @Autowired
    private JdbcTemplate jdbc;

    private static ContentRuleset lab() throws IOException {
        return ContentDocuments.read(RulesetPublicationTest.resource("/content/development/dev-e4-lab/ruleset.json"));
    }

    /** A copy of the lab pack under its own development version, so tests stay independent of each other. */
    private static ContentRuleset labAs(String version) throws IOException {
        return ContentDocuments.read(RulesetPublicationTest.resource("/content/development/dev-e4-lab/ruleset.json")
                .replace("\"version\": \"dev-e4-lab\"", "\"version\": \"" + version + "\""));
    }

    @Test
    void storingIsIdempotentByContentHashAndAFreshStoreVerifiesTheDocument() throws IOException {
        ContentRuleset ruleset = lab();
        var first = transactions.execute(s -> store.store(ruleset, RulesetPublication.DEVELOPMENT));
        var second = transactions.execute(s -> store.store(ruleset, RulesetPublication.DEVELOPMENT));

        assertThat(second).isEqualTo(first);
        assertThat(first.contentHash()).isEqualTo(ContentDocuments.hash(ruleset));
        assertThat(jdbc.queryForObject("SELECT COUNT(*) FROM ruleset_documents WHERE content_hash = ?", Integer.class,
                first.contentHash())).isOne();
        RulesetDocumentStore afterRestart = new RulesetDocumentStore(repository, codec);
        assertThat(afterRestart.load(first.contentHash())).isEqualTo(ruleset);
        assertThat(afterRestart.isDevelopment(first.contentHash())).isTrue();
    }

    @Test
    void anEditedDevelopmentPackIsStoredUnderANewHashAndTheEarlierDocumentStaysAsItWas() throws IOException {
        String version = "dev-edit-" + UUID.randomUUID().toString().substring(0, 8);
        ContentRuleset original = labAs(version);
        ContentRuleset edited = ContentDocuments.read(RulesetPublicationTest
                .resource("/content/development/dev-e4-lab/ruleset.json")
                .replace("\"version\": \"dev-e4-lab\"", "\"version\": \"" + version + "\"")
                .replace("\"counterBonus\": 4", "\"counterBonus\": 5"));

        var before = transactions.execute(s -> store.store(original, RulesetPublication.DEVELOPMENT));
        var after = transactions.execute(s -> store.store(edited, RulesetPublication.DEVELOPMENT));

        // A development wave may have many documents under one version; a match pins one of them.
        assertThat(after.contentHash()).isNotEqualTo(before.contentHash());
        assertThat(jdbc.queryForObject("SELECT COUNT(*) FROM ruleset_documents WHERE ruleset_version = ?", Integer.class,
                version)).isEqualTo(2);
        RulesetDocumentStore afterRestart = new RulesetDocumentStore(repository, codec);
        assertThat(afterRestart.load(before.contentHash())).isEqualTo(original);
        assertThat(afterRestart.load(before.contentHash()).counterBonus()).isEqualTo(4);
        assertThat(afterRestart.load(after.contentHash()).counterBonus()).isEqualTo(5);
    }

    @Test
    void storingNeedsTheCallersTransactionAndTheGuardRunsFirst() throws IOException {
        ContentRuleset ruleset = labAs("dev-guard-" + UUID.randomUUID().toString().substring(0, 8));

        assertThatThrownBy(() -> store.store(ruleset, RulesetPublication.DEVELOPMENT))
                .as("no transaction").isInstanceOf(org.springframework.transaction.IllegalTransactionStateException.class);
        assertThatThrownBy(() -> transactions.execute(s -> store.store(ruleset, RulesetPublication.PUBLISHED)))
                .isInstanceOf(RulesetRejectedException.class);
        assertThat(jdbc.queryForObject("SELECT COUNT(*) FROM ruleset_documents WHERE ruleset_version = ?", Integer.class,
                ruleset.version())).isZero();
    }

    @Test
    void aDocumentWhoseContentDoesNotMatchItsHashIsRefusedOnLoad() throws IOException {
        ContentRuleset ruleset = labAs("dev-tamper-" + UUID.randomUUID().toString().substring(0, 8));
        String forged = UUID.randomUUID().toString().replace("-", "") + UUID.randomUUID().toString().replace("-", "");
        jdbc.update("INSERT INTO ruleset_documents (content_hash, ruleset_version, contract, format_version, development,"
                + " document) VALUES (?, ?, 'V3', 3, true, ?)", forged, ruleset.version(), codec.writeRuleset(ruleset));

        RulesetDocumentStore fresh = new RulesetDocumentStore(repository, codec);
        assertThatThrownBy(() -> fresh.load(forged)).isInstanceOf(MatchDataCorruptionException.class)
                .hasMessageContaining("does not match");
    }

    @Test
    void aDocumentWithAnEditedBodyIsRefusedByItsEmbeddedHash() throws IOException {
        ContentRuleset ruleset = labAs("dev-edit-" + UUID.randomUUID().toString().substring(0, 8));
        String hash = ContentDocuments.hash(ruleset);
        String edited = codec.writeRuleset(ruleset).replace("\"counterBonus\":4", "\"counterBonus\":9");
        assertThat(edited).isNotEqualTo(codec.writeRuleset(ruleset));
        jdbc.update("INSERT INTO ruleset_documents (content_hash, ruleset_version, contract, format_version, development,"
                + " document) VALUES (?, ?, 'V3', 3, true, ?)", hash, ruleset.version(), edited);

        RulesetDocumentStore fresh = new RulesetDocumentStore(repository, codec);
        assertThatThrownBy(() -> fresh.load(hash)).isInstanceOf(MatchDataCorruptionException.class);
    }

    @Test
    void aDocumentWhoseContentFailsValidationIsRefusedOnLoad() throws IOException {
        // Readable and correctly hashed, but invalid content: written past the store, as a broken
        // migration or manual edit could.
        String version = "dev-invalid-" + UUID.randomUUID().toString().substring(0, 8);
        ContentRuleset invalid = ContentDocuments.read(RulesetPublicationTest
                .resource("/content/development/dev-e4-lab/ruleset.json")
                .replace("\"version\": \"dev-e4-lab\"", "\"version\": \"" + version + "\"")
                .replaceFirst("\"FACTION_TIER\",\\s*\"faction\":\\s*\"Ninja\"",
                        "\"FACTION_TIER\", \"faction\": \"Nobody\""));
        assertThat(com.arcclash.backend.game.v3.content.ContentValidator.validate(invalid).errors()).isNotEmpty();
        String hash = ContentDocuments.hash(invalid);
        jdbc.update("INSERT INTO ruleset_documents (content_hash, ruleset_version, contract, format_version, development,"
                + " document) VALUES (?, ?, 'V3', 3, true, ?)", hash, version, codec.writeRuleset(invalid));

        assertThatThrownBy(() -> new RulesetDocumentStore(repository, codec).load(hash))
                .isInstanceOf(MatchDataCorruptionException.class).hasMessageContaining("fails content validation");
    }

    @Test
    void aMissingDocumentIsCorruption() {
        assertThatThrownBy(() -> store.load("0".repeat(64))).isInstanceOf(MatchDataCorruptionException.class);
    }
}
