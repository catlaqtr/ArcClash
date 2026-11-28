package com.arcclash.backend.game.duel;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.effect.DuelEffect;

import java.util.List;
import java.util.Objects;

/**
 * Plays one duel inside a set: validates both commitments, resolves the duel with the set's
 * current priority holder, records the winner and consumes both fighters regardless of the
 * result (LOCKED).
 */
public class DuelSetEngine {
    private final DuelEngine engine;

    public DuelSetEngine() {
        this(new DuelEngine());
    }

    public DuelSetEngine(DuelEngine engine) {
        this.engine = Objects.requireNonNull(engine, "engine");
    }

    public DuelResolution playDuel(DuelSet set,
                                   CharacterRoster firstRoster,
                                   DuelChoice firstChoice,
                                   CharacterRoster secondRoster,
                                   DuelChoice secondChoice,
                                   List<DuelEffect> effects) {
        Objects.requireNonNull(set, "set");
        Objects.requireNonNull(firstRoster, "firstRoster");
        Objects.requireNonNull(firstChoice, "firstChoice");
        Objects.requireNonNull(secondRoster, "secondRoster");
        Objects.requireNonNull(secondChoice, "secondChoice");
        Objects.requireNonNull(effects, "effects");
        if (firstRoster == secondRoster) {
            throw new IllegalArgumentException("each player must use their own roster");
        }
        if (set.isFinished()) {
            throw new IllegalStateException("set is already finished");
        }

        // Validate both sides before changing any state.
        CharacterDefinition firstFighter = firstRoster.getAvailableCharacter(firstChoice.getCharacterId());
        CharacterDefinition secondFighter = secondRoster.getAvailableCharacter(secondChoice.getCharacterId());

        DuelResolution resolution = engine.resolve(
                new DuelSide(firstFighter, firstChoice.getStance()),
                new DuelSide(secondFighter, secondChoice.getStance()),
                effects,
                set.getPriorityHolder());

        set.recordWin(resolution.winner());
        firstRoster.playCharacter(firstChoice.getCharacterId());
        secondRoster.playCharacter(secondChoice.getCharacterId());
        return resolution;
    }
}
