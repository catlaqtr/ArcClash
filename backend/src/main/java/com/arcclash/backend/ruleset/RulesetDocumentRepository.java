package com.arcclash.backend.ruleset;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RulesetDocumentRepository extends JpaRepository<RulesetDocumentEntity, String> {

    /**
     * Stores a document unless one with the same hash exists. Same hash means same content, so an
     * existing row is never replaced; concurrent inserts of one document both succeed.
     *
     * @return 1 if this call stored the document, 0 if it was already stored
     */
    @Modifying
    @Query(value = """
            INSERT INTO ruleset_documents (content_hash, ruleset_version, contract, format_version, development, document)
            VALUES (:hash, :version, 'V3', 3, :development, :document)
            ON CONFLICT (content_hash) DO NOTHING""", nativeQuery = true)
    int insertIfAbsent(@Param("hash") String contentHash, @Param("version") String rulesetVersion,
                       @Param("development") boolean development, @Param("document") String document);
}
