package com.arcclash.backend.match.repository;

import com.arcclash.backend.match.entity.MatchEntity;
import jakarta.persistence.LockModeType;
import jakarta.persistence.QueryHint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface MatchRepository extends JpaRepository<MatchEntity, UUID> {

    /**
     * Loads the match with a row lock ({@code SELECT ... FOR UPDATE}). Every gameplay command takes
     * this lock first, so commands on one match are serialized across all application instances.
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @QueryHints(@QueryHint(name = "jakarta.persistence.lock.timeout", value = "5000"))
    @Query("select m from MatchEntity m where m.id = :id")
    Optional<MatchEntity> findByIdForUpdate(@Param("id") UUID id);

    /**
     * Only the id, so that a following {@link #findByIdForUpdate} is the first load of the entity in
     * the persistence context (locking an already loaded, stale versioned entity would fail).
     */
    @Query("select m.id from MatchEntity m where m.creationKeyHash = :hash")
    Optional<UUID> findIdByCreationKeyHash(@Param("hash") String creationKeyHash);
}
