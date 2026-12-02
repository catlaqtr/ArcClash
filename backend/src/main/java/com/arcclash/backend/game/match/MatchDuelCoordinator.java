package com.arcclash.backend.game.match;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.character.AbilityContext;
import com.arcclash.backend.game.duel.DuelEngine;
import com.arcclash.backend.game.duel.DuelResolution;
import com.arcclash.backend.game.duel.DuelSetEngine;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.ruleset.Ruleset;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Plays one duel of a match: validates both commitments, collects every effect that applies
 * (the public battlefield event, both players' roster and battle-order synergies, the committed
 * fighters' abilities and committed magic), resolves the duel, consumes both fighters and any
 * committed magic (consumed on resolution even if its effect is negated, decision 2026-11-28), and
 * completes the set at three wins. Nothing changes if validation fails.
 *
 * <p>The ruleset (duel rules and synergies) is passed in on every call: it is the one pinned by
 * the match, never a global default, so balance changes never alter a match that is already
 * running. Randomness for random effects comes from the injected random source.
 */
public class MatchDuelCoordinator {

    public DuelResolution playDuel(GameMatch match, Ruleset ruleset, RandomSource random, DuelCommitment playerOne,
                                   DuelCommitment playerTwo, BattlefieldEventDefinition activeEvent) {
        Objects.requireNonNull(match, "match");
        Objects.requireNonNull(ruleset, "ruleset");
        Objects.requireNonNull(random, "random");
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

        // The engine orders effects itself; this collection order carries no meaning.
        List<DuelEffect> effects = new ArrayList<>(activeEvent.effectsFor(fighterOne, fighterTwo));
        effects.addAll(passiveEffects(ruleset, PlayerSide.PLAYER_ONE, playerOne, fighterOne, fighterTwo, activeEvent));
        effects.addAll(passiveEffects(ruleset, PlayerSide.PLAYER_TWO, playerTwo, fighterTwo, fighterOne, activeEvent));
        if (magicOne != null) {
            effects.addAll(magicOne.effectsFor(PlayerSide.PLAYER_ONE));
        }
        if (magicTwo != null) {
            effects.addAll(magicTwo.effectsFor(PlayerSide.PLAYER_TWO));
        }

        DuelResolution resolution = new DuelSetEngine(new DuelEngine(ruleset.duelRules())).playDuel(match.getCurrentSet(),
                playerOne.roster(), playerOne.choice(), playerTwo.roster(), playerTwo.choice(), effects, random);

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

    /**
     * Synergy and ability effects for one side: roster synergies from all five drafted fighters
     * (consumed ones included), battle-order synergies from the side's own previous fighter this
     * set, and the committed fighter's abilities (seeing the revealed opposing fighter).
     */
    private static List<DuelEffect> passiveEffects(Ruleset ruleset, PlayerSide side, DuelCommitment commitment,
                                                   CharacterDefinition fighter, CharacterDefinition opponent,
                                                   BattlefieldEventDefinition activeEvent) {
        List<DuelEffect> effects = new ArrayList<>(ruleset.synergies().effectsFor(side,
                commitment.roster().getCharacters(), fighter, commitment.roster().lastPlayed().orElse(null)));
        AbilityContext context = new AbilityContext(commitment.choice().getStance(), activeEvent.getId(), opponent);
        fighter.getAbilities().forEach(ability -> effects.addAll(ability.effectsFor(side, context)));
        return effects;
    }
}
