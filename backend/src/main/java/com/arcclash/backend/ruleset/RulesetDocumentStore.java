package com.arcclash.backend.ruleset;

import com.arcclash.backend.content.data.ContentDocuments;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.content.ContentValidator;
import com.arcclash.backend.match.error.MatchDataCorruptionException;
import com.arcclash.backend.match.snapshot.ContractV3Codec;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Content-addressed storage of contract-v3 ruleset documents (ADR-0006, TD-3).
 *
 * <ul>
 *     <li>A document is stored once, keyed by the SHA-256 of its canonical content; storing the same
 *         content again is a no-op, and an existing row is never replaced (the database also refuses
 *         every update and delete).</li>
 *     <li>A published version has exactly one content: storing different content under a published
 *         version fails (unique index), it never overwrites.</li>
 *     <li>Loading reads the document, recomputes its content hash and requires it to equal the key,
 *         and requires the content to pass {@link ContentValidator#validate}; a missing, edited,
 *         unreadable or invalid document is {@link MatchDataCorruptionException}.</li>
 * </ul>
 * Verified rulesets are kept in memory by hash: they are immutable content, not match state.
 */
@Component
public class RulesetDocumentStore {
    private final RulesetDocumentRepository documents;
    private final ContractV3Codec codec;
    private final Map<String, ContentRuleset> verified = new ConcurrentHashMap<>();

    public RulesetDocumentStore(RulesetDocumentRepository documents, ContractV3Codec codec) {
        this.documents = documents;
        this.codec = codec;
    }

    /** A stored ruleset: its content hash and whether it is development content. */
    public record StoredRuleset(String contentHash, String version, boolean development) {
    }

    /**
     * Stores the ruleset if it is not stored yet (inside the caller's transaction, so a match and the
     * document it pins commit together) and returns its hash. The publication guard runs first.
     */
    @Transactional(propagation = Propagation.MANDATORY)
    public StoredRuleset store(ContentRuleset ruleset, RulesetPublication publication) {
        Objects.requireNonNull(ruleset, "ruleset");
        publication.check(ruleset);
        boolean development = publication == RulesetPublication.DEVELOPMENT;
        String hash = ContentDocuments.hash(ruleset);
        documents.insertIfAbsent(hash, ruleset.version(), development, codec.writeRuleset(ruleset));
        RulesetDocumentEntity stored = documents.findById(hash)
                .orElseThrow(() -> new IllegalStateException("ruleset document vanished after insert"));
        if (!stored.getRulesetVersion().equals(ruleset.version()) || stored.isDevelopment() != development) {
            throw new RulesetRejectedException("the content of " + ruleset.version()
                    + " is already stored under another version or publication");
        }
        verified.putIfAbsent(hash, verify(stored));
        return new StoredRuleset(hash, ruleset.version(), development);
    }

    /** The verified ruleset of a stored document. */
    @Transactional(readOnly = true, propagation = Propagation.SUPPORTS)
    public ContentRuleset load(String contentHash) {
        Objects.requireNonNull(contentHash, "contentHash");
        ContentRuleset cached = verified.get(contentHash);
        if (cached != null) {
            return cached;
        }
        RulesetDocumentEntity stored = documents.findById(contentHash)
                .orElseThrow(() -> new MatchDataCorruptionException("pinned ruleset document " + contentHash + " is missing"));
        ContentRuleset ruleset = verify(stored);
        verified.putIfAbsent(contentHash, ruleset);
        return ruleset;
    }

    /** Whether a ruleset document is stored as development content. */
    @Transactional(readOnly = true, propagation = Propagation.SUPPORTS)
    public boolean isDevelopment(String contentHash) {
        return documents.findById(contentHash).map(RulesetDocumentEntity::isDevelopment)
                .orElseThrow(() -> new MatchDataCorruptionException("pinned ruleset document " + contentHash + " is missing"));
    }

    private ContentRuleset verify(RulesetDocumentEntity stored) {
        if (!"V3".equals(stored.getContract()) || stored.getFormatVersion() != ContractV3Codec.FORMAT_VERSION_3) {
            throw new MatchDataCorruptionException("ruleset document " + stored.getContentHash() + " has an unsupported format");
        }
        if (ContractV3Codec.formatVersionOf(stored.getDocument()) != ContractV3Codec.FORMAT_VERSION_3) {
            throw new MatchDataCorruptionException("ruleset document " + stored.getContentHash() + " is not format 3");
        }
        ContentRuleset ruleset = codec.readRuleset(stored.getDocument()); // checks the embedded hash and version
        if (!ContentDocuments.hash(ruleset).equals(stored.getContentHash())
                || !ruleset.version().equals(stored.getRulesetVersion())) {
            throw new MatchDataCorruptionException("ruleset document " + stored.getContentHash()
                    + " does not match its key");
        }
        // The content must still be usable by this build (development checks: errors only, gaps allowed).
        if (!ContentValidator.validate(ruleset).errors().isEmpty()) {
            throw new MatchDataCorruptionException("ruleset document " + stored.getContentHash()
                    + " fails content validation");
        }
        return ruleset;
    }
}
