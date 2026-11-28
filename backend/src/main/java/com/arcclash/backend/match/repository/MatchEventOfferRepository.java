package com.arcclash.backend.match.repository;

import com.arcclash.backend.match.entity.MatchEventOfferEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MatchEventOfferRepository extends JpaRepository<MatchEventOfferEntity, UUID> {

    List<MatchEventOfferEntity> findAllByMatchIdAndSetNumberAndDuelNumberOrderByOptionNumberAsc(
            UUID matchId, int setNumber, int duelNumber);

    List<MatchEventOfferEntity> findAllByMatchIdOrderBySetNumberAscDuelNumberAscOptionNumberAsc(UUID matchId);
}
