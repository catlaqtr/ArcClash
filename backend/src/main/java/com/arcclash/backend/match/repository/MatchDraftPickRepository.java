package com.arcclash.backend.match.repository;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.match.entity.MatchDraftPickEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MatchDraftPickRepository extends JpaRepository<MatchDraftPickEntity, UUID> {
    List<MatchDraftPickEntity> findAllByMatchIdAndPlayerSide(UUID match, PlayerSide playerSide);
    List<MatchDraftPickEntity> findAllByMatchIdAndPlayerSideAndSetNumberOrderByPickNumberAsc(UUID match, PlayerSide playerSide, int setNumber);
}
