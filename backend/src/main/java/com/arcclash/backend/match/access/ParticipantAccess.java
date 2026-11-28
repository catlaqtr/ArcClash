package com.arcclash.backend.match.access;

import com.arcclash.backend.game.duel.PlayerSide;

import java.util.UUID;

/** An authorized request: the caller holds the token of the participant in {@code seat}. */
public record ParticipantAccess(UUID matchId, PlayerSide seat) {
}
