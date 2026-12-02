package com.arcclash.backend.match.repository;

import com.arcclash.backend.match.entity.MatchDuelSubmissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MatchDuelSubmissionRepository extends JpaRepository<MatchDuelSubmissionEntity, UUID> {

    List<MatchDuelSubmissionEntity> findAllByMatchId(UUID matchId);
}
