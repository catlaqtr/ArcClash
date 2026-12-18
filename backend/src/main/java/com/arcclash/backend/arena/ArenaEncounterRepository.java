package com.arcclash.backend.arena;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ArenaEncounterRepository extends JpaRepository<ArenaEncounterEntity, UUID> {
    List<ArenaEncounterEntity> findAllByRunId(UUID runId);

    Optional<ArenaEncounterEntity> findByMatchId(UUID matchId);
}
