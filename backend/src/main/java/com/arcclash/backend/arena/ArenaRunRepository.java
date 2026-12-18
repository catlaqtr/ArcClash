package com.arcclash.backend.arena;

import jakarta.persistence.LockModeType;
import jakarta.persistence.QueryHint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.query.Param;

import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.UUID;

public interface ArenaRunRepository extends JpaRepository<ArenaRunEntity, UUID> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @QueryHints(@QueryHint(name = "jakarta.persistence.lock.timeout", value = "5000"))
    @Query("select r from ArenaRunEntity r where r.id = :id")
    Optional<ArenaRunEntity> findByIdForUpdate(@Param("id") UUID id);

    /** Only the id, so a following {@link #findByIdForUpdate} is the first load of the entity. */
    @Query("select r.id from ArenaRunEntity r where r.creationKeyHash = :hash")
    Optional<UUID> findIdByCreationKeyHash(@Param("hash") String creationKeyHash);

    @Query("select count(r) > 0 from ArenaRunEntity r where r.id = :id and r.accessTokenHash = :tokenHash")
    boolean holdsToken(@Param("id") UUID runId, @Param("tokenHash") String tokenHash);

    /** Records the first use of the current token; conditional, like the match participants' (ADR-0002). */
    @Modifying(flushAutomatically = true)
    @Query("""
            update ArenaRunEntity r set r.accessTokenUsedAt = :now
            where r.id = :id and r.accessTokenHash = :tokenHash and r.accessTokenUsedAt is null""")
    int markTokenUsed(@Param("id") UUID runId, @Param("tokenHash") String tokenHash, @Param("now") OffsetDateTime now);

    /** Replaces the token only while it has never been used (creation replay). */
    @Modifying(flushAutomatically = true)
    @Query("""
            update ArenaRunEntity r set r.accessTokenHash = :newHash
            where r.id = :id and r.accessTokenUsedAt is null""")
    int replaceUnusedToken(@Param("id") UUID runId, @Param("newHash") String newTokenHash);
}
