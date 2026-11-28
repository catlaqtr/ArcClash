package com.arcclash.backend.game.event;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.random.RandomSource;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Battlefield event selection (LOCKED flow): the first duel of a set gets a random public
 * event; after every duel the loser chooses one of two distinct random events for the next duel.
 *
 * <p>Event effects are not implemented yet. Callers must persist each offer and choice so a
 * repeated request cannot re-roll them.
 */
public class BattlefieldEventSystem {
    private final List<BattlefieldEventDefinition> eventList;
    private final RandomSource random;
    private final List<BattlefieldEventDefinition> offer = new ArrayList<>();
    private BattlefieldEventDefinition currentEvent;
    private PlayerSide expectedChooser;

    public BattlefieldEventSystem(List<BattlefieldEventDefinition> eventList, RandomSource random) {
        if (eventList == null) {
            throw new IllegalArgumentException("event list is required");
        }
        this.random = Objects.requireNonNull(random, "random");
        Set<String> ids = new HashSet<>();
        for (BattlefieldEventDefinition event : eventList) {
            if (event == null || !ids.add(event.getId())) {
                throw new IllegalArgumentException("event list contains a missing or duplicate event");
            }
        }
        if (eventList.size() < 2) {
            throw new IllegalArgumentException("at least 2 events are required");
        }
        this.eventList = List.copyOf(eventList);
    }

    public BattlefieldEventDefinition getCurrentEvent() {
        return currentEvent;
    }

    /** Starts a set: picks the first duel's event at random. */
    public void startSet() {
        offer.clear();
        expectedChooser = null;
        currentEvent = eventList.get(random.nextInt(eventList.size()));
    }

    /** Offers two distinct random events to the previous duel's loser. */
    public List<BattlefieldEventDefinition> afterDuel(PlayerSide loser) {
        if (loser == null) {
            throw new IllegalArgumentException("loser is required");
        }
        if (currentEvent == null) {
            throw new IllegalStateException("set has not started");
        }
        if (!offer.isEmpty()) {
            throw new IllegalStateException("an event offer is already pending");
        }
        expectedChooser = loser;
        List<BattlefieldEventDefinition> pool = new ArrayList<>(eventList);
        offer.add(pool.remove(random.nextInt(pool.size())));
        offer.add(pool.remove(random.nextInt(pool.size())));
        return List.copyOf(offer);
    }

    /** The previous duel's loser chooses one of the two offered events. */
    public void choose(String eventId, PlayerSide chooser) {
        if (offer.isEmpty()) {
            throw new IllegalStateException("no event offer is pending");
        }
        if (chooser != expectedChooser) {
            throw new IllegalArgumentException("only the previous duel's loser may choose the event");
        }
        for (BattlefieldEventDefinition event : offer) {
            if (event.getId().equals(eventId)) {
                currentEvent = event;
                offer.clear();
                expectedChooser = null;
                return;
            }
        }
        throw new IllegalArgumentException("event was not offered");
    }
}
