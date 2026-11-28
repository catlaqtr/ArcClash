package com.arcclash.backend.match.repository;

import com.arcclash.backend.match.entity.MatchMagicSelectionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MatchMagicSelectionRepository extends JpaRepository<MatchMagicSelectionEntity, UUID> {

    List<MatchMagicSelectionEntity> findAllByMatchIdOrderBySetNumberAscMagicIdAsc(UUID matchId);
}
