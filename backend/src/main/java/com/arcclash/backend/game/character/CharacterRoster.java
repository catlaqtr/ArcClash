package com.arcclash.backend.game.character;

import com.arcclash.backend.game.rules.GameRuleException;
import com.arcclash.backend.game.rules.RuleViolation;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/** A player's private five-character roster for one set, and which fighters have been played. */
public class CharacterRoster {
    public static final int ROSTER_SIZE = 5;

    /**
     * Rebuilds a roster from persisted state.
     *
     * @param characters      the drafted characters in pick order
     * @param playedCharacterIds characters already played this set, in play order
     */
    public static CharacterRoster restore(List<CharacterDefinition> characters, Collection<String> playedCharacterIds) {
        CharacterRoster roster = new CharacterRoster();
        characters.forEach(roster::addCharacter);
        for (String played : playedCharacterIds) {
            roster.playCharacter(played);
        }
        return roster;
    }

    private final List<CharacterDefinition> characters = new ArrayList<>();
    private final List<String> playedCharacterIds = new ArrayList<>();



    public void addCharacter(CharacterDefinition character) {
        if (character == null) {
            throw new IllegalArgumentException("character cant be null");
        }
        for (CharacterDefinition ext : characters) {
            if (ext.getId().equals(character.getId())) {
                throw new IllegalArgumentException("character is already in the roster");
            }

        }
        if (characters.size() == ROSTER_SIZE) {
            throw new IllegalStateException("roster already has " + ROSTER_SIZE + " characters");
        }
        characters.add(character);
    }

    public List<CharacterDefinition> getCharacters() {
        return List.copyOf(characters);
    }

    public boolean isComplete() {
        return characters.size() == ROSTER_SIZE;
    }

    public void playCharacter(String characterId) {
        if (isComplete() == false) {
            throw new IllegalStateException("roster is not complete");
        }
        boolean found = false;
        for (CharacterDefinition ext : characters) {
            if (ext.getId().equals(characterId)) {
                found = true;
            }
        }
            if(found == false){
                throw new GameRuleException(RuleViolation.CHARACTER_NOT_IN_ROSTER);
            }
            if(playedCharacterIds.contains(characterId)){
                throw new GameRuleException(RuleViolation.CHARACTER_ALREADY_PLAYED);
            }
            playedCharacterIds.add(characterId);

    }

        public List<String> getPlayedCharacterIds () {
            return List.copyOf(playedCharacterIds);
        }

    /**
     * The fighter this player played in the previous duel of this set, whether it won or lost, or
     * empty before the first duel. Rosters are per set, so this resets with every set (decision D4).
     */
    public java.util.Optional<CharacterDefinition> lastPlayed() {
        if (playedCharacterIds.isEmpty()) {
            return java.util.Optional.empty();
        }
        String last = playedCharacterIds.getLast();
        return characters.stream().filter(c -> c.getId().equals(last)).findFirst();
    }


    public CharacterDefinition getAvailableCharacter(String characterId){
        if(!isComplete()){
            throw new IllegalStateException("roster is not complete");
        }
        if(playedCharacterIds.contains(characterId)){
            throw new GameRuleException(RuleViolation.CHARACTER_ALREADY_PLAYED);
        }
        for (CharacterDefinition character : characters) {
            if (character.getId().equals(characterId)) {
                return character;
            }
        }
        throw new GameRuleException(RuleViolation.CHARACTER_NOT_IN_ROSTER);
    }


    }
