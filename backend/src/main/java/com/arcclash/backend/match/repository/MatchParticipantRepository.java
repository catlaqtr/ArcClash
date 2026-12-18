package com.arcclash.backend.match.repository;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.match.entity.MatchParticipantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MatchParticipantRepository extends JpaRepository<MatchParticipantEntity, UUID> {

    Optional<MatchParticipantEntity> findByMatchIdAndAccessTokenHash(UUID matchId, String accessTokenHash);

    Optional<MatchParticipantEntity> findByMatchIdAndSeat(UUID matchId, PlayerSide seat);

    List<MatchParticipantEntity> findAllByMatchId(UUID matchId);

    /**
     * Records the first use of the participant's current token. Conditional on the token still being
     * current, so it cannot race with {@link #replaceUnusedToken}: PostgreSQL re-checks the condition
     * after a concurrent update of the row commits.
     *
     * @return 1 if this call recorded the first use, otherwise 0
     */
    @Modifying(flushAutomatically = true)
    @Query("""
            update MatchParticipantEntity p set p.accessTokenUsedAt = :now
            where p.id = :id and p.accessTokenHash = :tokenHash and p.accessTokenUsedAt is null""")
    int markTokenUsed(@Param("id") UUID participantId, @Param("tokenHash") String tokenHash,
                      @Param("now") OffsetDateTime now);

    /** Whether the token is the participant's current token, read from the database (not the session cache). */
    @Query("select count(p) > 0 from MatchParticipantEntity p where p.id = :id and p.accessTokenHash = :tokenHash")
    boolean holdsToken(@Param("id") UUID participantId, @Param("tokenHash") String tokenHash);

    /**
     * Replaces a human's token only while the current token has never been used.
     *
     * @return 1 if the token was replaced, 0 if the current token was already used
     */
    @Modifying(flushAutomatically = true)
    @Query("""
            update MatchParticipantEntity p set p.accessTokenHash = :newHash
            where p.id = :id and p.accessTokenHash is not null and p.accessTokenUsedAt is null""")
    int replaceUnusedToken(@Param("id") UUID participantId, @Param("newHash") String newTokenHash);

    /**
     * E9: replaces a human's token unconditionally with the hash of a token nobody holds, so no client
     * can act for the participant any more (the open encounter of an abandoned Draft Arena run).
     */
    @Modifying(flushAutomatically = true)
    @Query("""
            update MatchParticipantEntity p set p.accessTokenHash = :newHash
            where p.id = :id and p.accessTokenHash is not null""")
    int revokeToken(@Param("id") UUID participantId, @Param("newHash") String newTokenHash);
}
