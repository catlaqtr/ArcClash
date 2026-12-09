-- V7: content-addressed ruleset documents (expansion TD-3, TD-10, ADR-0006) and development matches
-- (specification 13.5). Additive only: no existing row or column changes meaning; every existing
-- match keeps its inline ruleset snapshot (formats 1 and 2).

-- 1. ruleset documents -----------------------------------------------------------------------

CREATE TABLE ruleset_documents (
    content_hash    VARCHAR(64) PRIMARY KEY CHECK (content_hash ~ '^[0-9a-f]{64}$'),
    ruleset_version VARCHAR(40) NOT NULL,
    contract        VARCHAR(10) NOT NULL CHECK (contract IN ('V3')),
    format_version  INTEGER     NOT NULL CHECK (format_version = 3),
    development     BOOLEAN     NOT NULL,
    document        TEXT        NOT NULL,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    -- Development rulesets are named dev-*, and only they (a published version is never dev-*).
    CONSTRAINT chk_ruleset_documents_development_version CHECK (development = (ruleset_version LIKE 'dev-%'))
);

-- A published ruleset version has exactly one content; a development wave may have many.
CREATE UNIQUE INDEX uq_ruleset_documents_published_version
    ON ruleset_documents (ruleset_version) WHERE NOT development;

COMMENT ON TABLE ruleset_documents IS
    'Immutable format-3 ruleset documents, stored once and keyed by the SHA-256 of their canonical content.';
COMMENT ON COLUMN ruleset_documents.document IS
    'The format-3 ruleset document (ContractV3Codec); its content hash must equal content_hash.';

-- A stored ruleset never changes and is never removed: matches pin it by its hash.
CREATE FUNCTION refuse_ruleset_document_change() RETURNS trigger AS $$
BEGIN
    RAISE EXCEPTION 'ruleset documents are immutable' USING ERRCODE = 'integrity_constraint_violation';
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_ruleset_documents_immutable
    BEFORE UPDATE OR DELETE ON ruleset_documents
    FOR EACH ROW EXECUTE FUNCTION refuse_ruleset_document_change();

-- 2. matches ---------------------------------------------------------------------------------

ALTER TABLE matches
    ADD COLUMN ruleset_hash VARCHAR(64) REFERENCES ruleset_documents (content_hash),
    ADD COLUMN development  BOOLEAN NOT NULL DEFAULT FALSE;

-- Widened: an active match pins its ruleset either inline (formats 1 and 2) or by hash (format 3),
-- never both. Every existing row has an inline snapshot and no hash.
ALTER TABLE matches DROP CONSTRAINT chk_matches_active_state;
ALTER TABLE matches
    ADD CONSTRAINT chk_matches_active_state CHECK (status = 'LEGACY' OR (current_set_number IS NOT NULL
        AND current_set_number >= 1 AND ruleset_version IS NOT NULL
        AND ((ruleset_snapshot IS NOT NULL) <> (ruleset_hash IS NOT NULL)))),
    -- Development content is only ever pinned by hash.
    ADD CONSTRAINT chk_matches_development_pinned CHECK (NOT development OR ruleset_hash IS NOT NULL);

COMMENT ON COLUMN matches.ruleset_hash IS 'Content hash of the pinned format-3 ruleset document (contract v3).';
COMMENT ON COLUMN matches.development IS
    'Played with local development content; never counted in any statistic (see statistics_matches).';

-- 3. statistics ------------------------------------------------------------------------------

-- The only source for match statistics, now and later: legacy and development matches never count.
CREATE VIEW statistics_matches AS
    SELECT * FROM matches WHERE status <> 'LEGACY' AND NOT development;
