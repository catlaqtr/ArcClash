package com.arcclash.backend.match.repository;

import com.arcclash.backend.match.entity.MatchSetEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MatchSetRepository extends JpaRepository<MatchSetEntity, UUID> {

    List<MatchSetEntity> findAllByMatchIdOrderBySetNumberAsc(UUID matchId);
}
