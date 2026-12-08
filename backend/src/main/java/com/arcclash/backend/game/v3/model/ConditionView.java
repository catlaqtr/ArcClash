package com.arcclash.backend.game.v3.model;

import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.Stance;

import java.util.List;
import java.util.Optional;

/**
 * The duel as one side (the clause's subject) may see it when a condition is evaluated. For an
 * ability, magic or synergy the subject is its controller; an event clause is evaluated once for
 * each fighter as subject. Only revealed and own information is offered.
 */
public interface ConditionView {

    String ownFaction();

    String opponentFaction();

    CharacterStats baseStats(Subject subject);

    /** Current values; only from checkpoint AFTER_STATS on. */
    CharacterStats currentStats(Subject subject);

    Stance submittedStance(Subject subject);

    /** Final stance; only from checkpoint AFTER_STANCES on. */
    Stance finalStance(Subject subject);

    /** Whether the subject's final stance counters the other's under the duel's active cycle. */
    boolean counters(Subject subject);

    String eventId();

    String eventCategory();

    java.util.Set<String> eventTags();

    /** Factions of the own drafted roster (all five fighters, consumed ones included). */
    List<String> ownRosterFactions();

    /** Own resolved duels of this set, oldest first. */
    List<HistoryEntry> ownHistory();

    /** The opponent's resolved duels of this set, oldest first (all revealed). */
    List<HistoryEntry> opponentHistory();

    int ownWins();

    int opponentWins();

    /** The duel number in the set, starting at 1. */
    int duelNumber();

    /** The category of the committed magic, if any ({@code ""} when the card has no category). */
    Optional<String> magicCategory(Subject subject);
}
