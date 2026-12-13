package com.arcclash.backend.arena;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ArenaOfferRepository extends JpaRepository<ArenaOfferEntity, UUID> {
    List<ArenaOfferEntity> findAllByRunId(UUID runId);
}
