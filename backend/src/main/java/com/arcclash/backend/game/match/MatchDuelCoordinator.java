package com.arcclash.backend.game.match;

import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.duel.DuelChoice;
import com.arcclash.backend.game.duel.DuelResolution;
import com.arcclash.backend.game.duel.DuelSetEngine;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.MagicEffectResolver;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.magic.MagicHand;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Plays one duel of a match: validates optional magic, resolves the duel, consumes committed
 * magic and fighters, and completes the set when a player reaches three wins.
 */
public class MatchDuelCoordinator {
    private final DuelSetEngine duelSetEngine;
    private final MagicEffectResolver magicEffects;

    public MatchDuelCoordinator(DuelSetEngine duelSetEngine, MagicEffectResolver magicEffects) {
        this.duelSetEngine = Objects.requireNonNull(duelSetEngine, "duelSetEngine");
        this.magicEffects = Objects.requireNonNull(magicEffects, "magicEffects");
    }

    /**
     * @param firstMagicCardId  magic committed by player one, or {@code null} for none
     * @param secondMagicCardId magic committed by player two, or {@code null} for none
     */
    public DuelResolution playDuel(GameMatch match,
                                   CharacterRoster roster1, CharacterRoster roster2,
                                   DuelChoice choice1, DuelChoice choice2,
                                   MagicHand hand1, MagicHand hand2,
                                   String firstMagicCardId, String secondMagicCardId) {
        Objects.requireNonNull(match, "match");
        Objects.requireNonNull(hand1, "hand1");
        Objects.requireNonNull(hand2, "hand2");
        if (hand1 == hand2) {
            throw new IllegalArgumentException("each player must use their own magic hand");
        }
        if (match.isFinished()) {
            throw new IllegalStateException("match is already finished");
        }

        // Validate committed magic before any state changes.
        MagicCardDefinition firstMagic = firstMagicCardId == null ? null : hand1.getAvailableMagic(firstMagicCardId);
        MagicCardDefinition secondMagic = secondMagicCardId == null ? null : hand2.getAvailableMagic(secondMagicCardId);

        List<DuelEffect> effects = new ArrayList<>();
        if (firstMagic != null) {
            effects.addAll(magicEffects.effectsOf(firstMagic, PlayerSide.PLAYER_ONE));
        }
        if (secondMagic != null) {
            effects.addAll(magicEffects.effectsOf(secondMagic, PlayerSide.PLAYER_TWO));
        }

        DuelResolution resolution =
                duelSetEngine.playDuel(match.getCurrentSet(), roster1, choice1, roster2, choice2, effects);

        if (firstMagic != null) {
            hand1.playMagic(firstMagic.getId());
        }
        if (secondMagic != null) {
            hand2.playMagic(secondMagic.getId());
        }
        if (match.getCurrentSet().isFinished()) {
            match.completeSet();
        }
        return resolution;
    }
}
