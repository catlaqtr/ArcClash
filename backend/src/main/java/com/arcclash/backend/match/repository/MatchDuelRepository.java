package com.arcclash.backend.match.repository;

import com.arcclash.backend.match.entity.MatchDuelEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MatchDuelRepository extends JpaRepository<MatchDuelEntity, UUID> {

    List<MatchDuelEntity> findAllByMatchIdOrderBySetNumberAscDuelNumberAsc(UUID matchId);
}
