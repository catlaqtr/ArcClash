package com.arcclash.backend.game.event;

import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.rules.GameRuleException;
import com.arcclash.backend.game.rules.RuleViolation;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Battlefield event selection (LOCKED flow; offer rules decided 2026-11-28):
 * <ul>
 *     <li>The first duel of every set gets a random public event from the whole pool.</li>
 *     <li>After every non-final duel, the previous duel's loser chooses one of
 *         {@value #OFFER_SIZE} distinct random events. The event that was just active is never
 *         offered; earlier events may return.</li>
 * </ul>
 * Stateless: callers persist every random outcome so a retry can never re-roll it.
 */
public final class EventRules {
    public static final int OFFER_SIZE = 2;

    private final List<BattlefieldEventDefinition> events;

    public EventRules(List<BattlefieldEventDefinition> events) {
        if (events == null || events.size() < OFFER_SIZE + 1) {
            throw new IllegalArgumentException("at least " + (OFFER_SIZE + 1) + " events are required");
        }
        Set<String> ids = new HashSet<>();
        for (BattlefieldEventDefinition event : events) {
            if (event == null || !ids.add(event.getId())) {
                throw new IllegalArgumentException("event pool contains a missing or duplicate event");
            }
        }
        this.events = List.copyOf(events);
    }

    public List<BattlefieldEventDefinition> events() {
        return events;
    }

    /** The random public event for the first duel of a set. */
    public BattlefieldEventDefinition firstEvent(RandomSource random) {
        Objects.requireNonNull(random, "random");
        return events.get(random.nextInt(events.size()));
    }

    /** Two distinct random events for the previous duel's loser, never including the previous event. */
    public List<BattlefieldEventDefinition> offerAfterDuel(String previousEventId, RandomSource random) {
        find(previousEventId);
        Objects.requireNonNull(random, "random");
        List<BattlefieldEventDefinition> eligible = new ArrayList<>();
        for (BattlefieldEventDefinition event : events) {
            if (!event.getId().equals(previousEventId)) {
                eligible.add(event);
            }
        }
        List<BattlefieldEventDefinition> offer = new ArrayList<>();
        for (int i = 0; i < OFFER_SIZE; i++) {
            offer.add(eligible.remove(random.nextInt(eligible.size())));
        }
        return List.copyOf(offer);
    }

    /** Validates the chooser's selection against the stored offer. */
    public BattlefieldEventDefinition choose(List<String> offeredEventIds, String chosenEventId) {
        Objects.requireNonNull(offeredEventIds, "offeredEventIds");
        if (chosenEventId == null || !offeredEventIds.contains(chosenEventId)) {
            throw new GameRuleException(RuleViolation.EVENT_NOT_OFFERED);
        }
        return find(chosenEventId);
    }

    public BattlefieldEventDefinition find(String eventId) {
        return events.stream()
                .filter(event -> event.getId().equals(eventId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("unknown event id"));
    }
}
