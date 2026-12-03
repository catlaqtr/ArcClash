package com.arcclash.backend.game.character;

import com.arcclash.backend.game.duel.CharacterStats;

import java.util.List;
import java.util.Set;

public class CharacterDefinition {
    private final String id;
    private final String name;
    private final CharacterStats stats;
    private final Set<String> factions;
    private final List<AbilityDefinition> abilities;

    public CharacterDefinition(String id, String name, CharacterStats stats, Set<String> factions) {
        this(id, name, stats, factions, List.of());
    }

    /**
     * @param abilities the character's abilities in printed order (none for every catalog character
     *                  until abilities are designed, decision D5)
     */
    public CharacterDefinition(String id, String name, CharacterStats stats, Set<String> factions,
                               List<AbilityDefinition> abilities) {
        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("id cant be null or blank");
        }
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("name cant be null or blank");
        }
        if(stats == null){
            throw new IllegalArgumentException("stats cant be null");
        }
        if(factions == null || factions.isEmpty()){
            throw new IllegalArgumentException("factions cant be null or blank");
        }
        this.id = id;
        this.name = name;
        this.stats = stats;
        this.factions = Set.copyOf(factions);
        if (abilities == null || abilities.stream().anyMatch(java.util.Objects::isNull)) {
            throw new IllegalArgumentException("abilities cant be null");
        }
        if (abilities.stream().map(AbilityDefinition::id).distinct().count() != abilities.size()) {
            throw new IllegalArgumentException("ability ids must be unique per character");
        }
        this.abilities = List.copyOf(abilities);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public CharacterStats getStats() {
        return stats;
    }

    public Set<String> getFactions() {
        return factions;
    }

    public List<AbilityDefinition> getAbilities() {
        return abilities;
    }
}
