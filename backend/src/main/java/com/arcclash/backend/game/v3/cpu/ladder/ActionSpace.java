package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.MagicSuppressionCheck;
import com.arcclash.backend.game.v3.model.SourceDefinition;

import java.util.ArrayList;
import java.util.List;

/**
 * Every legal own commitment, in a fixed order (remaining fighters, stances, no magic before each
 * usable card): the faction rule of 8.2 and the refusal of certainly suppressed magic (Q-25) are the
 * same checks the server applies to a submission.
 */
final class ActionSpace {

    private ActionSpace() {
    }

    static List<OwnAction> legal(CpuDuelView view) {
        List<OwnAction> actions = new ArrayList<>();
        for (CharacterCard fighter : view.state().ownRemaining()) {
            for (Stance stance : Stance.values()) {
                actions.add(new OwnAction(fighter, stance, null));
                for (SourceDefinition magic : usableMagic(view, fighter, stance)) {
                    actions.add(new OwnAction(fighter, stance, magic));
                }
            }
        }
        return actions;
    }

    static List<SourceDefinition> usableMagic(CpuDuelView view, CharacterCard fighter, Stance stance) {
        return view.state().ownUnusedMagic().stream()
                .filter(magic -> DuelEngineV3.magicUsableBy(magic, fighter.faction()))
                .filter(magic -> !MagicSuppressionCheck.certainlySuppressed(view.event(), magic, fighter, stance))
                .toList();
    }

    static boolean isLegal(CpuDuelView view, CpuCommitment commitment) {
        if (!view.state().ownRemaining().contains(commitment.fighter())) {
            return false;
        }
        return commitment.magic() == null
                || usableMagic(view, commitment.fighter(), commitment.stance()).contains(commitment.magic());
    }
}
