package com.arcclash.backend.match.repository;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.match.entity.MatchDraftPickEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MatchDraftPickRepository extends JpaRepository<MatchDraftPickEntity, UUID> {

    List<MatchDraftPickEntity> findAllByMatchIdAndPlayerSideAndSetNumberOrderByPickNumberAsc(
            UUID matchId, PlayerSide playerSide, int setNumber);
}
