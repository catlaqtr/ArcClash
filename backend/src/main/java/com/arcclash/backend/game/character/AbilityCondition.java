package com.arcclash.backend.game.character;

import com.arcclash.backend.game.duel.Stance;

import java.util.Objects;

/**
 * When a character ability applies. Deliberately a small closed set of typed conditions, not a
 * scripting language (decision D5). Conditions are checked when the duel's effects are collected,
 * before any effect applies, so they see the <em>submitted</em> stance.
 */
public sealed interface AbilityCondition {

    boolean holds(AbilityContext context);

    /** Applies in every duel the character fights. */
    record Always() implements AbilityCondition {
        @Override
        public boolean holds(AbilityContext context) {
            return true;
        }
    }

    /** Applies when the character was committed in the given stance. */
    record WhenSubmittedStance(Stance stance) implements AbilityCondition {
        public WhenSubmittedStance {
            Objects.requireNonNull(stance, "stance");
        }

        @Override
        public boolean holds(AbilityContext context) {
            return context.submittedStance() == stance;
        }
    }

    /** Applies when the given battlefield event is active. */
    record WhenEvent(String eventId) implements AbilityCondition {
        public WhenEvent {
            if (eventId == null || eventId.isBlank()) {
                throw new IllegalArgumentException("event id must not be blank");
            }
        }

        @Override
        public boolean holds(AbilityContext context) {
            return eventId.equals(context.activeEventId());
        }
    }

    /** Applies when the revealed opposing fighter belongs to the given faction. */
    record WhenOpponentFaction(String faction) implements AbilityCondition {
        public WhenOpponentFaction {
            if (faction == null || faction.isBlank()) {
                throw new IllegalArgumentException("faction must not be blank");
            }
        }

        @Override
        public boolean holds(AbilityContext context) {
            return context.opponentFighter() != null && context.opponentFighter().getFactions().contains(faction);
        }
    }
}
