package com.arcclash.backend.match.repository;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.match.entity.MatchParticipantEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MatchParticipantRepository extends JpaRepository<MatchParticipantEntity, UUID> {

    Optional<MatchParticipantEntity> findByMatchIdAndAccessTokenHash(UUID matchId, String accessTokenHash);

    Optional<MatchParticipantEntity> findByMatchIdAndSeat(UUID matchId, PlayerSide seat);

    List<MatchParticipantEntity> findAllByMatchId(UUID matchId);
}
