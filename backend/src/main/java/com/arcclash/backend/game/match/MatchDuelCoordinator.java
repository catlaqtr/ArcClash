package com.arcclash.backend.game.match;

import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.duel.DuelChoice;
import com.arcclash.backend.game.duel.DuelSetEngine;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.effect.MagicEffectResolver;
import com.arcclash.backend.game.effect.MagicEffectResult;
import com.arcclash.backend.game.magic.MagicHand;

public class MatchDuelCoordinator {
    private final DuelSetEngine duelSet;
    private final MagicEffectResolver magicEffect;
    public MatchDuelCoordinator(DuelSetEngine duelSet, MagicEffectResolver magicEffect){
    this.duelSet = duelSet;
    this.magicEffect = magicEffect;
    }

    public PlayerSide playDuel(GameMatch match, CharacterRoster roster1, CharacterRoster roster2, DuelChoice choice1, DuelChoice choice2, MagicHand hand1, MagicHand hand2, PlayerSide tiePriority, String firstMagicCardId, String secondMagicCardId){
        if (firstMagicCardId != null) {
            hand1.getAvailableMagic(firstMagicCardId);
        }
        if (secondMagicCardId != null) {
            hand2.getAvailableMagic(secondMagicCardId);
        }
        MagicEffectResult effects =
                magicEffect.resolve(firstMagicCardId, secondMagicCardId);
        PlayerSide winner = duelSet.playDuel(match.getCurrentSet(),roster1,choice1,roster2,choice2, tiePriority ,effects.first(),effects.second());

        if (firstMagicCardId != null) {
            hand1.playMagic(firstMagicCardId);
        }

        if (secondMagicCardId != null) {
            hand2.playMagic(secondMagicCardId);
        }

        if(match.getCurrentSet().isFinished()){
            match.completeSet();
        }
        return winner;
    }
}
