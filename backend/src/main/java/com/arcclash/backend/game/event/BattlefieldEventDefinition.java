package com.arcclash.backend.game.event;


public class BattlefieldEventDefinition {
    private final String id;
    private final String name;

    public BattlefieldEventDefinition(String id, String name) {
        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("id cant be null or blank");
        }
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("name cant be null or blank");
        }
        this.id = id;
        this.name = name;

    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

}
