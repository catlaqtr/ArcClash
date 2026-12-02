package com.arcclash.backend.match.entity;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.match.model.MatchStatus;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class MatchEntityTest {

    private static final OffsetDateTime NOW = OffsetDateTime.parse("2026-11-28T12:00:00Z");

    /** The optimistic version only increases when the entity is dirty, so every change must move updatedAt. */
    @Test
    void everyChangeMovesUpdatedAtForwardEvenWhenTheClockHasNotAdvanced() {
        MatchEntity match = MatchEntity.create(UUID.randomUUID(), MatchMode.QUICK_DUEL, "prototype-1", "{}", null, NOW);
        OffsetDateTime previous = match.getUpdatedAt();

        match.touch(NOW);
        assertThat(match.getUpdatedAt()).isAfter(previous);
        previous = match.getUpdatedAt();

        match.moveTo(MatchStatus.AWAITING_DUEL_SUBMISSION, NOW);
        match.moveTo(MatchStatus.AWAITING_DUEL_SUBMISSION, NOW.minusSeconds(5)); // same phase, clock behind
        assertThat(match.getUpdatedAt()).isAfter(previous);
        previous = match.getUpdatedAt();

        match.complete(PlayerSide.PLAYER_ONE, NOW);
        assertThat(match.getUpdatedAt()).isAfter(previous);

        OffsetDateTime later = NOW.plusMinutes(1);
        MatchEntity other = MatchEntity.create(UUID.randomUUID(), MatchMode.QUICK_DUEL, "prototype-1", "{}", null, NOW);
        other.touch(later);
        assertThat(other.getUpdatedAt()).as("a later clock is used as is").isEqualTo(later);
    }
}
