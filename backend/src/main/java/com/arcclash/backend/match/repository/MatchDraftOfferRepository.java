package com.arcclash.backend.match.repository;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.match.entity.MatchDraftOfferEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MatchDraftOfferRepository extends JpaRepository<MatchDraftOfferEntity, UUID> {

    List<MatchDraftOfferEntity> findAllByMatchIdAndPlayerSideAndSetNumberAndPickNumber(
            UUID matchId, PlayerSide playerSide, int setNumber, int pickNumber);

    List<MatchDraftOfferEntity> findAllByMatchIdAndPlayerSideAndSetNumber(
            UUID matchId, PlayerSide playerSide, int setNumber);
}
