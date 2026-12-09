package com.arcclash.backend.ruleset;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Immutable;

import java.time.OffsetDateTime;

/**
 * A stored format-3 ruleset document (ADR-0006, TD-3), keyed by the SHA-256 of its canonical
 * content. Read-only for the application: rows are written only by the conditional insert of
 * {@link RulesetDocumentRepository#insertIfAbsent}, and the database refuses every update and delete.
 */
@Entity
@Immutable
@Table(name = "ruleset_documents")
public class RulesetDocumentEntity {
    @Id
    @Column(name = "content_hash")
    private String contentHash;

    @Column(name = "ruleset_version", nullable = false)
    private String rulesetVersion;

    @Column(name = "contract", nullable = false)
    private String contract;

    @Column(name = "format_version", nullable = false)
    private int formatVersion;

    @Column(name = "development", nullable = false)
    private boolean development;

    @Column(name = "document", nullable = false)
    private String document;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    protected RulesetDocumentEntity() {
    }

    public String getContentHash() {
        return contentHash;
    }

    public String getRulesetVersion() {
        return rulesetVersion;
    }

    public String getContract() {
        return contract;
    }

    public int getFormatVersion() {
        return formatVersion;
    }

    public boolean isDevelopment() {
        return development;
    }

    public String getDocument() {
        return document;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }
}
