package com.arcclash.backend.match.repository;

import com.arcclash.backend.match.entity.MatchSetEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MatchSetRepository extends JpaRepository<MatchSetEntity, UUID> {

    Optional<MatchSetEntity> findByMatchIdAndSetNumber(UUID matchId, int setNumber);

    List<MatchSetEntity> findAllByMatchIdOrderBySetNumberAsc(UUID matchId);
}
