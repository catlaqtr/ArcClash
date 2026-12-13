package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.v3.content.CharacterCard;

import java.util.Objects;

/**
 * One resolved duel of this match as both players saw it at the reveal (ADR-0005): the event, the
 * opponent's fighter, its submitted and final stance, its committed magic and the result. Nothing in
 * it was private once the duel resolved.
 *
 * @param opponentMagicId the opponent's committed magic card, or {@code null} for none
 */
public record RevealedDuel(int setNumber, int duelNumber, String eventId, CharacterCard opponentFighter,
                           Stance opponentSubmittedStance, Stance opponentFinalStance, String opponentMagicId,
                           boolean opponentWon) {
    public RevealedDuel {
        Objects.requireNonNull(eventId, "eventId");
        Objects.requireNonNull(opponentFighter, "opponentFighter");
        Objects.requireNonNull(opponentSubmittedStance, "opponentSubmittedStance");
        Objects.requireNonNull(opponentFinalStance, "opponentFinalStance");
    }
}
