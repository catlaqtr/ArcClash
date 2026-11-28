package com.arcclash.backend.game.match;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.duel.DuelResolution;
import com.arcclash.backend.game.duel.DuelSetEngine;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Plays one duel of a match: validates both commitments, applies the public battlefield event
 * and committed magic, resolves the duel, consumes both fighters and any committed magic
 * (consumed on resolution, decision 2026-11-28), and completes the set at three wins.
 * Nothing changes if validation fails.
 */
public class MatchDuelCoordinator {
    private final DuelSetEngine duelSetEngine;

    public MatchDuelCoordinator(DuelSetEngine duelSetEngine) {
        this.duelSetEngine = Objects.requireNonNull(duelSetEngine, "duelSetEngine");
    }

    public DuelResolution playDuel(GameMatch match, DuelCommitment playerOne, DuelCommitment playerTwo,
                                   BattlefieldEventDefinition activeEvent) {
        Objects.requireNonNull(match, "match");
        Objects.requireNonNull(playerOne, "playerOne");
        Objects.requireNonNull(playerTwo, "playerTwo");
        Objects.requireNonNull(activeEvent, "activeEvent");
        if (playerOne.hand() == playerTwo.hand()) {
            throw new IllegalArgumentException("each player must use their own magic hand");
        }
        if (match.isFinished()) {
            throw new IllegalStateException("match is already finished");
        }

        // Validate both commitments before any state changes.
        CharacterDefinition fighterOne = playerOne.roster().getAvailableCharacter(playerOne.choice().getCharacterId());
        CharacterDefinition fighterTwo = playerTwo.roster().getAvailableCharacter(playerTwo.choice().getCharacterId());
        MagicCardDefinition magicOne = playerOne.magicId() == null ? null : playerOne.hand().getAvailableMagic(playerOne.magicId());
        MagicCardDefinition magicTwo = playerTwo.magicId() == null ? null : playerTwo.hand().getAvailableMagic(playerTwo.magicId());

        List<DuelEffect> effects = new ArrayList<>(activeEvent.effectsFor(fighterOne, fighterTwo));
        if (magicOne != null) {
            effects.addAll(magicOne.effectsFor(PlayerSide.PLAYER_ONE));
        }
        if (magicTwo != null) {
            effects.addAll(magicTwo.effectsFor(PlayerSide.PLAYER_TWO));
        }

        DuelResolution resolution = duelSetEngine.playDuel(match.getCurrentSet(),
                playerOne.roster(), playerOne.choice(), playerTwo.roster(), playerTwo.choice(), effects);

        if (magicOne != null) {
            playerOne.hand().playMagic(magicOne.getId());
        }
        if (magicTwo != null) {
            playerTwo.hand().playMagic(magicTwo.getId());
        }
        if (match.getCurrentSet().isFinished()) {
            match.completeSet();
        }
        return resolution;
    }
}
