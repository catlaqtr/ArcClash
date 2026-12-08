package com.arcclash.backend.game.v3.model;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * A typed activation condition (expansion specification 6.3): a tree of {@code ALL_OF},
 * {@code ANY_OF} and {@code NOT} over leaf conditions. No scripting and no free arithmetic.
 *
 * <p>Each condition declares what it reads ({@link #inputs()}) and the earliest checkpoint at
 * which it can be evaluated ({@link #earliest()}); the validator rejects a clause whose checkpoint
 * comes before its condition's. Battle-history conditions describe momentum, victories, defeats and
 * consecutive attacks; they read the resolved duels of the current set and never store anything
 * between duels.
 */
public sealed interface Condition {

    /** The name used in content documents and the rules text. */
    String kind();

    boolean holds(ConditionView view);

    /** The inputs of this condition and of all its children. */
    Set<ConditionInput> inputs();

    /** The earliest checkpoint at which this condition can be evaluated. */
    default Checkpoint earliest() {
        Set<ConditionInput> inputs = inputs();
        if (inputs.contains(ConditionInput.FINAL_STANCES)) {
            return Checkpoint.AFTER_STANCES;
        }
        if (inputs.contains(ConditionInput.CURRENT_STATS)) {
            return Checkpoint.AFTER_STATS;
        }
        return Checkpoint.REVEAL;
    }

    /** The leaf conditions of this tree, depth first. */
    default List<Condition> leaves() {
        return List.of(this);
    }

    Condition ALWAYS = new Always();

    // ---------------------------------------------------------------- composition

    record AllOf(List<Condition> conditions) implements Condition {
        public AllOf {
            conditions = children(conditions);
        }

        @Override
        public String kind() {
            return "ALL_OF";
        }

        @Override
        public boolean holds(ConditionView view) {
            return conditions.stream().allMatch(condition -> condition.holds(view));
        }

        @Override
        public Set<ConditionInput> inputs() {
            return union(conditions);
        }

        @Override
        public List<Condition> leaves() {
            return leavesOf(conditions);
        }
    }

    record AnyOf(List<Condition> conditions) implements Condition {
        public AnyOf {
            conditions = children(conditions);
        }

        @Override
        public String kind() {
            return "ANY_OF";
        }

        @Override
        public boolean holds(ConditionView view) {
            return conditions.stream().anyMatch(condition -> condition.holds(view));
        }

        @Override
        public Set<ConditionInput> inputs() {
            return union(conditions);
        }

        @Override
        public List<Condition> leaves() {
            return leavesOf(conditions);
        }
    }

    record Not(Condition condition) implements Condition {
        public Not {
            Objects.requireNonNull(condition, "condition");
        }

        @Override
        public String kind() {
            return "NOT";
        }

        @Override
        public boolean holds(ConditionView view) {
            return !condition.holds(view);
        }

        @Override
        public Set<ConditionInput> inputs() {
            return condition.inputs();
        }

        @Override
        public List<Condition> leaves() {
            return condition.leaves();
        }
    }

    // ---------------------------------------------------------------- leaves

    record Always() implements Condition {
        @Override
        public String kind() {
            return "ALWAYS";
        }

        @Override
        public boolean holds(ConditionView view) {
            return true;
        }

        @Override
        public Set<ConditionInput> inputs() {
            return EnumSet.of(ConditionInput.NOTHING);
        }
    }

    /** The subject's own submitted stance. */
    record OwnSubmittedStance(Stance stance) implements Condition {
        public OwnSubmittedStance {
            Objects.requireNonNull(stance, "stance");
        }

        @Override
        public String kind() {
            return "OWN_SUBMITTED_STANCE";
        }

        @Override
        public boolean holds(ConditionView view) {
            return view.submittedStance(Subject.OWN) == stance;
        }

        @Override
        public Set<ConditionInput> inputs() {
            return EnumSet.of(ConditionInput.OWN_SUBMISSION);
        }
    }

    /** The opponent's revealed submitted stance. */
    record OpponentSubmittedStance(Stance stance) implements Condition {
        public OpponentSubmittedStance {
            Objects.requireNonNull(stance, "stance");
        }

        @Override
        public String kind() {
            return "OPPONENT_SUBMITTED_STANCE";
        }

        @Override
        public boolean holds(ConditionView view) {
            return view.submittedStance(Subject.OPPONENT) == stance;
        }

        @Override
        public Set<ConditionInput> inputs() {
            return EnumSet.of(ConditionInput.OPPONENT_REVEALED);
        }
    }

    /** A final stance (after the stance phase). */
    record FinalStance(Subject subject, Stance stance) implements Condition {
        public FinalStance {
            Objects.requireNonNull(subject, "subject");
            Objects.requireNonNull(stance, "stance");
        }

        @Override
        public String kind() {
            return subject == Subject.OWN ? "OWN_FINAL_STANCE" : "OPPONENT_FINAL_STANCE";
        }

        @Override
        public boolean holds(ConditionView view) {
            return view.finalStance(subject) == stance;
        }

        @Override
        public Set<ConditionInput> inputs() {
            return EnumSet.of(ConditionInput.FINAL_STANCES);
        }
    }

    /** {@code OWN}: the subject counters the opponent; {@code OPPONENT}: the subject is countered. */
    record Counters(Subject who) implements Condition {
        public Counters {
            Objects.requireNonNull(who, "who");
        }

        @Override
        public String kind() {
            return who == Subject.OWN ? "COUNTERS_OPPONENT" : "COUNTERED_BY_OPPONENT";
        }

        @Override
        public boolean holds(ConditionView view) {
            return view.counters(who);
        }

        @Override
        public Set<ConditionInput> inputs() {
            return EnumSet.of(ConditionInput.FINAL_STANCES);
        }
    }

    record EventIs(String eventId) implements Condition {
        public EventIs {
            requireText(eventId, "event id");
        }

        @Override
        public String kind() {
            return "EVENT_IS";
        }

        @Override
        public boolean holds(ConditionView view) {
            return eventId.equals(view.eventId());
        }

        @Override
        public Set<ConditionInput> inputs() {
            return EnumSet.of(ConditionInput.EVENT);
        }
    }

    record EventCategory(String category) implements Condition {
        public EventCategory {
            requireText(category, "event category");
        }

        @Override
        public String kind() {
            return "EVENT_CATEGORY";
        }

        @Override
        public boolean holds(ConditionView view) {
            return category.equals(view.eventCategory());
        }

        @Override
        public Set<ConditionInput> inputs() {
            return EnumSet.of(ConditionInput.EVENT);
        }
    }

    record EventTag(String tag) implements Condition {
        public EventTag {
            requireText(tag, "event tag");
        }

        @Override
        public String kind() {
            return "EVENT_TAG";
        }

        @Override
        public boolean holds(ConditionView view) {
            return view.eventTags().contains(tag);
        }

        @Override
        public Set<ConditionInput> inputs() {
            return EnumSet.of(ConditionInput.EVENT);
        }
    }

    /** The faction of a committed fighter (own: for magic and event clauses; opponent: revealed). */
    record FighterFaction(Subject subject, String faction) implements Condition {
        public FighterFaction {
            Objects.requireNonNull(subject, "subject");
            requireText(faction, "faction");
        }

        @Override
        public String kind() {
            return subject == Subject.OWN ? "OWN_FIGHTER_FACTION" : "OPPONENT_FACTION";
        }

        @Override
        public boolean holds(ConditionView view) {
            return faction.equals(subject == Subject.OWN ? view.ownFaction() : view.opponentFaction());
        }

        @Override
        public Set<ConditionInput> inputs() {
            return EnumSet.of(subject == Subject.OWN ? ConditionInput.OWN_SUBMISSION : ConditionInput.OPPONENT_REVEALED);
        }
    }

    /**
     * Compares a stat of the subject's or the opponent's fighter with a number, or with the same stat
     * of the other fighter ({@code otherFighter}), on printed ({@code BASE}) or current values.
     */
    record StatCompare(Subject subject, Stat stat, StatBasis basis, Comparison comparison, int value,
                       boolean otherFighter) implements Condition {
        public StatCompare {
            Objects.requireNonNull(subject, "subject");
            Objects.requireNonNull(stat, "stat");
            Objects.requireNonNull(basis, "basis");
            Objects.requireNonNull(comparison, "comparison");
        }

        @Override
        public String kind() {
            return "STAT_COMPARE";
        }

        @Override
        public boolean holds(ConditionView view) {
            Subject other = subject == Subject.OWN ? Subject.OPPONENT : Subject.OWN;
            int left = read(view, subject);
            int right = otherFighter ? read(view, other) : value;
            return comparison.test(left, right);
        }

        private int read(ConditionView view, Subject whose) {
            return (basis == StatBasis.BASE ? view.baseStats(whose) : view.currentStats(whose)).get(stat);
        }

        @Override
        public Set<ConditionInput> inputs() {
            EnumSet<ConditionInput> inputs = EnumSet.noneOf(ConditionInput.class);
            if (basis == StatBasis.CURRENT) {
                inputs.add(ConditionInput.CURRENT_STATS);
            }
            if (subject == Subject.OWN || otherFighter) {
                inputs.add(ConditionInput.OWN_SUBMISSION);
            }
            if (subject == Subject.OPPONENT || otherFighter) {
                inputs.add(ConditionInput.OPPONENT_REVEALED);
            }
            return inputs;
        }
    }

    /**
     * How many fighters of a faction the own drafted roster holds; {@code faction} {@code null} means
     * the faction of the own committed fighter.
     */
    record RosterFactionCount(String faction, Comparison comparison, int count) implements Condition {
        public RosterFactionCount {
            if (faction != null && faction.isBlank()) {
                throw new IllegalArgumentException("faction must not be blank");
            }
            Objects.requireNonNull(comparison, "comparison");
        }

        @Override
        public String kind() {
            return "ROSTER_FACTION_COUNT";
        }

        @Override
        public boolean holds(ConditionView view) {
            String wanted = faction == null ? view.ownFaction() : faction;
            int found = (int) view.ownRosterFactions().stream().filter(wanted::equals).count();
            return comparison.test(found, count);
        }

        @Override
        public Set<ConditionInput> inputs() {
            return faction == null ? EnumSet.of(ConditionInput.OWN_ROSTER, ConditionInput.OWN_SUBMISSION)
                    : EnumSet.of(ConditionInput.OWN_ROSTER);
        }
    }

    record RosterDistinctFactions(Comparison comparison, int count) implements Condition {
        public RosterDistinctFactions {
            Objects.requireNonNull(comparison, "comparison");
        }

        @Override
        public String kind() {
            return "ROSTER_DISTINCT_FACTIONS";
        }

        @Override
        public boolean holds(ConditionView view) {
            return comparison.test((int) view.ownRosterFactions().stream().distinct().count(), count);
        }

        @Override
        public Set<ConditionInput> inputs() {
            return EnumSet.of(ConditionInput.OWN_ROSTER);
        }
    }

    /** The faction of the previous fighter of this set (own, or the opponent's revealed one); false in duel 1. */
    record PreviousFighterFaction(Subject subject, String faction) implements Condition {
        public PreviousFighterFaction {
            Objects.requireNonNull(subject, "subject");
            requireText(faction, "faction");
        }

        @Override
        public String kind() {
            return subject == Subject.OWN ? "PREVIOUS_OWN_FIGHTER_FACTION" : "OPPONENT_PREVIOUS_FIGHTER_FACTION";
        }

        @Override
        public boolean holds(ConditionView view) {
            List<HistoryEntry> history = subject == Subject.OWN ? view.ownHistory() : view.opponentHistory();
            return !history.isEmpty() && faction.equals(history.getLast().fighterFaction());
        }

        @Override
        public Set<ConditionInput> inputs() {
            return EnumSet.of(subject == Subject.OWN ? ConditionInput.OWN_HISTORY : ConditionInput.OPPONENT_REVEALED);
        }
    }

    /** The own final stance of the previous duel of this set; false in duel 1. */
    record PreviousOwnStance(Stance stance) implements Condition {
        public PreviousOwnStance {
            Objects.requireNonNull(stance, "stance");
        }

        @Override
        public String kind() {
            return "PREVIOUS_OWN_STANCE";
        }

        @Override
        public boolean holds(ConditionView view) {
            return !view.ownHistory().isEmpty() && view.ownHistory().getLast().finalStance() == stance;
        }

        @Override
        public Set<ConditionInput> inputs() {
            return EnumSet.of(ConditionInput.OWN_HISTORY);
        }
    }

    /** The own result of the previous duel of this set (previous victory or defeat); false in duel 1. */
    record PreviousOwnResult(DuelResult result) implements Condition {
        public PreviousOwnResult {
            Objects.requireNonNull(result, "result");
        }

        @Override
        public String kind() {
            return "PREVIOUS_OWN_RESULT";
        }

        @Override
        public boolean holds(ConditionView view) {
            return !view.ownHistory().isEmpty() && view.ownHistory().getLast().result() == result;
        }

        @Override
        public Set<ConditionInput> inputs() {
            return EnumSet.of(ConditionInput.OWN_HISTORY);
        }
    }

    /**
     * Momentum: how many of the own most recent duels of this set, counted backwards until the first
     * that differs, had the given result.
     */
    record OwnConsecutiveResults(DuelResult result, Comparison comparison, int count) implements Condition {
        public OwnConsecutiveResults {
            Objects.requireNonNull(result, "result");
            Objects.requireNonNull(comparison, "comparison");
        }

        @Override
        public String kind() {
            return "OWN_CONSECUTIVE_RESULTS";
        }

        @Override
        public boolean holds(ConditionView view) {
            int streak = 0;
            List<HistoryEntry> history = view.ownHistory();
            for (int i = history.size() - 1; i >= 0 && history.get(i).result() == result; i--) {
                streak++;
            }
            return comparison.test(streak, count);
        }

        @Override
        public Set<ConditionInput> inputs() {
            return EnumSet.of(ConditionInput.OWN_HISTORY);
        }
    }

    /**
     * Consecutive stances (for example consecutive attacks): how many of the own most recent duels of
     * this set, counted backwards until the first that differs, ended in the given final stance.
     */
    record OwnConsecutiveStances(Stance stance, Comparison comparison, int count) implements Condition {
        public OwnConsecutiveStances {
            Objects.requireNonNull(stance, "stance");
            Objects.requireNonNull(comparison, "comparison");
        }

        @Override
        public String kind() {
            return "OWN_CONSECUTIVE_STANCES";
        }

        @Override
        public boolean holds(ConditionView view) {
            int streak = 0;
            List<HistoryEntry> history = view.ownHistory();
            for (int i = history.size() - 1; i >= 0 && history.get(i).finalStance() == stance; i--) {
                streak++;
            }
            return comparison.test(streak, count);
        }

        @Override
        public Set<ConditionInput> inputs() {
            return EnumSet.of(ConditionInput.OWN_HISTORY);
        }
    }

    /** The current set score from the subject's point of view. */
    record ScoreState(Standing standing) implements Condition {
        public enum Standing {
            BEHIND, LEVEL, AHEAD
        }

        public ScoreState {
            Objects.requireNonNull(standing, "standing");
        }

        @Override
        public String kind() {
            return "SCORE_STATE";
        }

        @Override
        public boolean holds(ConditionView view) {
            int difference = view.ownWins() - view.opponentWins();
            return switch (standing) {
                case BEHIND -> difference < 0;
                case LEVEL -> difference == 0;
                case AHEAD -> difference > 0;
            };
        }

        @Override
        public Set<ConditionInput> inputs() {
            return EnumSet.of(ConditionInput.SCORE);
        }
    }

    /** Own or opponent duel wins in the current set (Q-9: the duel score, not the set score). */
    record Wins(Subject whose, Comparison comparison, int count) implements Condition {
        public Wins {
            Objects.requireNonNull(whose, "whose");
            Objects.requireNonNull(comparison, "comparison");
        }

        @Override
        public String kind() {
            return whose == Subject.OWN ? "OWN_WINS" : "OPPONENT_WINS";
        }

        @Override
        public boolean holds(ConditionView view) {
            return comparison.test(whose == Subject.OWN ? view.ownWins() : view.opponentWins(), count);
        }

        @Override
        public Set<ConditionInput> inputs() {
            return EnumSet.of(ConditionInput.SCORE);
        }
    }

    record DuelNumber(Comparison comparison, int number) implements Condition {
        public DuelNumber {
            Objects.requireNonNull(comparison, "comparison");
        }

        @Override
        public String kind() {
            return "DUEL_NUMBER";
        }

        @Override
        public boolean holds(ConditionView view) {
            return comparison.test(view.duelNumber(), number);
        }

        @Override
        public Set<ConditionInput> inputs() {
            return EnumSet.of(ConditionInput.DUEL);
        }
    }

    /** Whether own or opposing (revealed) magic is committed, optionally of a category ({@code null}: any). */
    record MagicCommitted(Subject whose, String category) implements Condition {
        public MagicCommitted {
            Objects.requireNonNull(whose, "whose");
            if (category != null && category.isBlank()) {
                throw new IllegalArgumentException("category must not be blank");
            }
        }

        @Override
        public String kind() {
            return whose == Subject.OWN ? "OWN_MAGIC_COMMITTED" : "OPPONENT_MAGIC_COMMITTED";
        }

        @Override
        public boolean holds(ConditionView view) {
            return view.magicCategory(whose).filter(found -> category == null || category.equals(found)).isPresent();
        }

        @Override
        public Set<ConditionInput> inputs() {
            return EnumSet.of(whose == Subject.OWN ? ConditionInput.OWN_SUBMISSION : ConditionInput.OPPONENT_REVEALED);
        }
    }

    // ---------------------------------------------------------------- helpers

    private static List<Condition> children(List<Condition> conditions) {
        if (conditions == null || conditions.size() < 2 || conditions.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("a composite condition needs at least two conditions");
        }
        return List.copyOf(conditions);
    }

    private static Set<ConditionInput> union(List<Condition> conditions) {
        EnumSet<ConditionInput> inputs = EnumSet.noneOf(ConditionInput.class);
        conditions.forEach(condition -> inputs.addAll(condition.inputs()));
        return inputs;
    }

    private static List<Condition> leavesOf(List<Condition> conditions) {
        List<Condition> leaves = new ArrayList<>();
        conditions.forEach(condition -> leaves.addAll(condition.leaves()));
        return List.copyOf(leaves);
    }

    private static void requireText(String value, String what) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(what + " must not be blank");
        }
    }
}
