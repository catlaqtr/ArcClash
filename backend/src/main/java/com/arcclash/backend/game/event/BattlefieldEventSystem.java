package com.arcclash.backend.game.event;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;

import java.util.*;

public class BattlefieldEventSystem {
    private final List<BattlefieldEventDefinition> eventList;
    private final List<BattlefieldEventDefinition> offer;
    private final Random random = new Random();
    private BattlefieldEventDefinition currentEvent;
    private PlayerSide expectedChooser;

    public BattlefieldEventSystem(List<BattlefieldEventDefinition> eventList) {
        if (eventList == null) {
            throw new IllegalArgumentException("eventList and hand cannot be null");
        }
        Set<String> ids = new HashSet<>();
        for (BattlefieldEventDefinition magic : eventList) {
            if (magic == null || !ids.add(magic.getId())) {
                throw new IllegalArgumentException("Invalid or duplicate magic");
            }
        }
        if(eventList.size() <2){
            throw new IllegalArgumentException("there has to be at least 2 events");        }
        this.eventList = List.copyOf(eventList);
        offer = new ArrayList<>();
    }

    public BattlefieldEventDefinition getCurrentEvent() {
        return currentEvent;
    }

    public void choice(String characterId, PlayerSide loser){
        if(loser != expectedChooser){
            throw new IllegalArgumentException("loser is wrong");
        }
        for(int i=0;i< offer.size();i++){
            if(offer.get(i).getId().equals(characterId)){
                currentEvent = offer.get(i);
                offer.clear();
                expectedChooser = null;
                return;
            }
        }
        throw new IllegalArgumentException("choice is not in the offer");
    }
    public void startSet(){
        offer.clear();
        expectedChooser = null;
        int index = random.nextInt(eventList.size());
        currentEvent = eventList.get(index);

    }
    public List<BattlefieldEventDefinition> afterDuel(PlayerSide loser){
        if(!offer.isEmpty() || currentEvent == null || loser == null){
            throw new IllegalArgumentException("error");
        }
        expectedChooser = loser;
        List<BattlefieldEventDefinition> temp = new ArrayList<>(eventList);


        int offer1 = random.nextInt(temp.size()) ;
        offer.add(temp.get(offer1));
        temp.remove(offer1);
        int offer2 = random.nextInt(temp.size()) ;
        offer.add(temp.get(offer2));
        temp.remove(offer2);

        return List.copyOf(offer);

    }

}
