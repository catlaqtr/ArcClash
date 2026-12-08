package com.arcclash.backend.game.v3.engine;

import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.model.Checkpoint;
import com.arcclash.backend.game.v3.model.Clause;
import com.arcclash.backend.game.v3.model.ConditionInput;
import com.arcclash.backend.game.v3.model.ConditionView;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SourceKind;
import com.arcclash.backend.game.v3.model.Subject;

import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/**
 * The Q-25 check (expansion specification 7.4): whether a magic card is <em>certain</em> to be
 * entirely suppressed, decided from the public active event and the player's own submission only
 * (fighter, stance, the card itself). Then the server refuses the submission and consumes nothing.
 *
 * <p>It never reads the opponent's choices or any private data: its inputs cannot carry them, and a
 * condition that reads anything else (the opponent, the score, the roster, the history, later
 * duel state) never counts as certain. An unsuppressible card is never refused.
 */
public final class MagicSuppressionCheck {

    private static final Set<ConditionInput> DECIDABLE =
            EnumSet.of(ConditionInput.NOTHING, ConditionInput.EVENT, ConditionInput.OWN_SUBMISSION);

    private MagicSuppressionCheck() {
    }

    /** Whether the event certainly suppresses {@code magic} for this fighter and stance. */
    public static boolean certainlySuppressed(SourceDefinition event, SourceDefinition magic, CharacterCard ownFighter,
                                              Stance ownStance) {
        Objects.requireNonNull(event, "event");
        Objects.requireNonNull(magic, "magic");
        Objects.requireNonNull(ownFighter, "ownFighter");
        Objects.requireNonNull(ownStance, "ownStance");
        if (event.kind() != SourceKind.EVENT || magic.kind() != SourceKind.MAGIC) {
            throw new IllegalArgumentException("expects an event and a magic card");
        }
        if (magic.unsuppressible()) {
            return false;
        }
        ConditionView view = new SubmissionView(event, magic, ownFighter, ownStance);
        for (Clause clause : event.clauses()) {
            boolean suppressesMagic = clause.effects().stream().anyMatch(effect -> effect instanceof EffectSpec.Suppress s
                    && s.scope() == EffectSpec.SuppressScope.ALL_MAGIC);
            if (suppressesMagic && clause.checkpoint() == Checkpoint.REVEAL
                    && DECIDABLE.containsAll(clause.condition().inputs()) && clause.condition().holds(view)) {
                return true;
            }
        }
        return false;
    }

    /** The public event and the player's own submission; nothing else can be read. */
    private record SubmissionView(SourceDefinition event, SourceDefinition magic, CharacterCard fighter, Stance stance)
            implements ConditionView {

        private static IllegalStateException unavailable() {
            return new IllegalStateException("not decidable from the public event and the own submission");
        }

        private void own(Subject subject) {
            if (subject != Subject.OWN) {
                throw unavailable();
            }
        }

        @Override
        public String ownFaction() {
            return fighter.faction();
        }

        @Override
        public String opponentFaction() {
            throw unavailable();
        }

        @Override
        public CharacterStats baseStats(Subject subject) {
            own(subject);
            return fighter.stats();
        }

        @Override
        public CharacterStats currentStats(Subject subject) {
            throw unavailable();
        }

        @Override
        public Stance submittedStance(Subject subject) {
            own(subject);
            return stance;
        }

        @Override
        public Stance finalStance(Subject subject) {
            throw unavailable();
        }

        @Override
        public boolean counters(Subject subject) {
            throw unavailable();
        }

        @Override
        public String eventId() {
            return event.id();
        }

        @Override
        public String eventCategory() {
            return event.category();
        }

        @Override
        public Set<String> eventTags() {
            return event.tags();
        }

        @Override
        public List<String> ownRosterFactions() {
            throw unavailable();
        }

        @Override
        public List<HistoryEntry> ownHistory() {
            throw unavailable();
        }

        @Override
        public List<HistoryEntry> opponentHistory() {
            throw unavailable();
        }

        @Override
        public int ownWins() {
            throw unavailable();
        }

        @Override
        public int opponentWins() {
            throw unavailable();
        }

        @Override
        public int duelNumber() {
            throw unavailable();
        }

        @Override
        public Optional<String> magicCategory(Subject subject) {
            own(subject);
            return Optional.of(magic.category() == null ? "" : magic.category());
        }
    }
}
