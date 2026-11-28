package com.arcclash.backend.game.match;

import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.duel.DuelChoice;
import com.arcclash.backend.game.magic.MagicHand;

import java.util.Objects;

/**
 * One side's secret commitment for a duel together with the resources it is validated against.
 *
 * @param roster  the side's roster for the current set
 * @param hand    the side's magic hand for the current set
 * @param choice  committed fighter and stance
 * @param magicId committed magic card, or {@code null} for none (at most one per duel, LOCKED)
 */
public record DuelCommitment(CharacterRoster roster, MagicHand hand, DuelChoice choice, String magicId) {

    public DuelCommitment {
        Objects.requireNonNull(roster, "roster");
        Objects.requireNonNull(hand, "hand");
        Objects.requireNonNull(choice, "choice");
    }
}
