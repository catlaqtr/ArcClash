package com.arcclash.backend.arena;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ArenaPickRepository extends JpaRepository<ArenaPickEntity, UUID> {
    List<ArenaPickEntity> findAllByRunId(UUID runId);
}
