package com.arcclash.backend.game.v3.content;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.v3.model.Amount;
import com.arcclash.backend.game.v3.model.Clause;
import com.arcclash.backend.game.v3.model.Comparison;
import com.arcclash.backend.game.v3.model.Condition;
import com.arcclash.backend.game.v3.model.ConditionInput;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.InterceptKind;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SourceKind;
import com.arcclash.backend.game.v3.model.StatBasis;
import com.arcclash.backend.game.v3.model.Subject;
import com.arcclash.backend.game.v3.model.SynergyShape;
import com.arcclash.backend.game.v3.model.Target;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Generates the rules text of contract-v3 content from its structure (specification 6.1, TD-2), so
 * that the text and the behaviour cannot disagree. Pure and deterministic: the same definition always
 * gives the same text. Flavour text is separate content and never generated.
 *
 * <p>One sentence per clause: an optional timing ("After stats are set" for {@code AFTER_STATS},
 * "After stances are final" for {@code AFTER_STANCES}), an optional condition and the effects joined
 * by semicolons. A card speaks to its player ("you", "your fighter", "the opposing fighter"). An
 * event speaks of the fighters; an event clause whose condition can differ between the fighters is
 * evaluated for each fighter, and so is a random choice of an event (one draw per fighter), so such a
 * clause reads "For each fighter, if its player …: it …".
 */
public final class RulesText {

    private RulesText() {
    }

    /** The rules text of a source: one sentence per clause, then the faction and suppression notes. */
    public static String of(SourceDefinition source) {
        List<String> sentences = new ArrayList<>();
        for (Clause clause : source.clauses()) {
            sentences.add(clause(clause, source.kind() == SourceKind.EVENT));
        }
        if (source.faction() != null) {
            sentences.add("Only " + source.faction() + " fighters can use this card.");
        }
        if (source.unsuppressible()) {
            sentences.add("Cannot be suppressed.");
        }
        return String.join(" ", sentences);
    }

    /**
     * The rules text of a synergy of a ruleset: when the synergy rules select it (specification 9 and
     * 10), then the text of its clauses. A chain names the pair it replaces only if the ruleset has
     * that pair; otherwise nothing is replaced and the chain simply applies, as the synergy rules
     * select it. A synergy without structure gets the text of its clauses only.
     */
    public static String of(ContentRuleset ruleset, SourceDefinition synergy) {
        SynergyShape shape = ruleset.shapeOf(synergy.id()).orElse(null);
        if (shape == null) {
            return of(synergy);
        }
        String when = switch (shape) {
            case SynergyShape.FactionTier t -> t.faction() + " tier " + t.tier() + ": with "
                    + (t.tier().minimumCount() == t.tier().maximumCount() ? (t.tier() == SynergyShape.Tier.I ? "exactly " : "")
                    + t.tier().minimumCount() : t.tier().minimumCount() + " or " + t.tier().maximumCount())
                    + " " + t.faction() + " fighters drafted this set (played ones included), for your " + t.faction()
                    + " fighter.";
            case SynergyShape.Partnership p -> p.first() + " and " + p.second()
                    + " partnership: with at least two of each drafted this set (played ones included), for your "
                    + p.beneficiary() + " fighter.";
            case SynergyShape.Pair p -> "Battle order " + p.from() + " → " + p.to() + ": when your fighter of the"
                    + " previous duel of this set was " + article(p.from()) + " and this one is "
                    + article(p.to()) + ", whatever the result.";
            case SynergyShape.Chain c -> "Chain " + c.first() + " → " + c.second() + " → " + c.third()
                    + ": when your fighters of the two previous duels of this set and this one follow this order,"
                    + " whatever the results."
                    + (ruleset.synergyShapes().containsValue(c.replacedPair())
                    ? " Replaces the " + c.second() + " → " + c.third() + " pair." : "");
        };
        return when + " " + of(synergy);
    }

    private static String article(String faction) {
        return ("AEIOU".indexOf(faction.charAt(0)) >= 0 ? "an " : "a ") + faction;
    }

    /** The rules text of a character: its ability's name and text. */
    public static String of(CharacterCard card) {
        if (card.ability() == null) {
            return "No ability.";
        }
        return card.ability().name() + ": " + of(card.ability());
    }

    static String clause(Clause clause, boolean event) {
        boolean conditional = !(clause.condition() instanceof Condition.Always);
        boolean perFighter = perFighter(clause.condition())
                || clause.effects().stream().anyMatch(EffectSpec.RandomOneOf.class::isInstance);
        Voice voice = !event ? Voice.PLAYER : perFighter ? Voice.EACH_FIGHTER : Voice.EVENT;
        List<String> lead = new ArrayList<>();
        switch (clause.checkpoint()) {
            case REVEAL -> {
            }
            case AFTER_STATS -> lead.add("after stats are set");
            case AFTER_STANCES -> lead.add("after stances are final");
        }
        if (voice == Voice.EACH_FIGHTER) {
            lead.add("for each fighter");
        }
        if (conditional) {
            lead.add(clause.condition() instanceof Condition.Not not ? "unless " + condition(not.condition(), voice)
                    : "if " + condition(clause.condition(), voice));
        }
        String effects = clause.effects().stream().map(effect -> effect(effect, voice)).collect(Collectors.joining("; "));
        String text = lead.isEmpty() ? effects : String.join(", ", lead) + ": " + effects;
        return capitalize(text) + ".";
    }

    /** Whether an event condition can differ between the two fighters (it reads more than the event and the duel number). */
    private static boolean perFighter(Condition condition) {
        return !EnumSet.of(ConditionInput.NOTHING, ConditionInput.EVENT, ConditionInput.DUEL).containsAll(condition.inputs());
    }

    /** Who a clause speaks to or about. */
    enum Voice {
        /** A card of a player: "you", "your fighter", "the opposing fighter". */
        PLAYER,
        /** An event clause whose condition is the same for both fighters: "each fighter". */
        EVENT,
        /** An event clause whose condition can differ per fighter, evaluated for each: "it", "its player". */
        EACH_FIGHTER;

        boolean isEvent() {
            return this != PLAYER;
        }
    }

    // ---------------------------------------------------------------- effects

    static String effect(EffectSpec effect, Voice voice) {
        String fighter = fighter(voice);
        return switch (effect) {
            case EffectSpec.StatChange e -> target(e.target(), voice) + " gets " + stat(e.stat()) + " "
                    + signed(e.amount(), voice);
            case EffectSpec.MultiStatChange e -> target(e.target(), voice) + " gets " + e.amounts().entrySet().stream()
                    .map(entry -> stat(entry.getKey()) + " " + signed(entry.getValue(), voice))
                    .collect(Collectors.joining(", "));
            case EffectSpec.PowerChange e -> target(e.target(), voice) + " gets Duel Power " + signed(e.amount(), voice);
            case EffectSpec.Swap e -> target(e.target(), voice) + " swaps " + stat(e.first()) + " and " + stat(e.second());
            case EffectSpec.Convert e -> target(e.target(), voice) + " converts "
                    + (e.amount() == null ? "all" : "up to " + unsigned(e.amount(), voice)) + " " + stat(e.from())
                    + " into " + stat(e.to());
            case EffectSpec.Multiply e -> target(e.target(), voice) + " gets " + stat(e.stat()) + " "
                    + e.factor().label() + " (rounded down)";
            case EffectSpec.Steal e -> "your fighter steals up to " + unsigned(e.amount(), voice) + " " + stat(e.stat())
                    + " from the opposing fighter";
            case EffectSpec.Equalize e -> switch (e.mode()) {
                case OWN_TO_OPPONENT -> "your fighter's " + stat(e.stat()) + " becomes the opposing fighter's";
                case BOTH_TO_LOWER -> "both fighters' " + stat(e.stat()) + " become the lower of the two";
                case BOTH_TO_AVERAGE -> "both fighters' " + stat(e.stat()) + " become their average (rounded down)";
            };
            case EffectSpec.ForceStance e -> target(e.target(), voice) + " changes to " + stance(e.stance()) + " stance";
            case EffectSpec.RandomizeStance e -> target(e.target(), voice)
                    + " changes to one of the two other stances at random" + chance(2, voice);
            case EffectSpec.StanceLock e -> "opposing effects cannot change your fighter's stance";
            case EffectSpec.CancelCounterBonus e -> target(e.target(), voice) + " gets no counter bonus";
            case EffectSpec.CounterBonusChange e -> target(e.target(), voice) + " gets counter bonus "
                    + signed(e.amount(), voice) + " (never below 0)";
            case EffectSpec.CounterCycleReverse e -> "the counter cycle is reversed for this duel "
                    + "(Attack beats Defense, Defense beats Speed, Speed beats Attack)";
            case EffectSpec.Shield e -> fighter + " is protected from the next "
                    + charges(e.charges()) + kinds(e.kinds());
            case EffectSpec.Redirect e -> "the next " + charges(e.charges()) + kinds(e.kinds()) + " on your fighter "
                    + (e.charges() == 1 ? "is" : "are") + " turned on the opposing fighter";
            case EffectSpec.Suppress e -> suppress(e);
            case EffectSpec.Amplify e -> "the beneficial amounts of " + switch (e.scope()) {
                case OWN_MAGIC -> "your magic card";
                case OWN_ABILITY -> "your fighter's ability";
                case OWN_SYNERGIES -> "your synergies";
            } + " get +" + e.amount();
            case EffectSpec.RandomOneOf e -> "one at random" + chance(e.outcomes().size(), voice) + " of: "
                    + e.outcomes().stream()
                    .map(outcome -> effect(outcome, voice)).collect(Collectors.joining(" / "));
        };
    }

    /**
     * The chance of each equally likely random outcome, printed for events only: an event's possible
     * outcomes and their chances are public before commitment (specification 11, Q-13). Cards keep
     * their approved text.
     */
    private static String chance(int outcomes, Voice voice) {
        return voice == Voice.PLAYER ? "" : " (each 1 in " + outcomes + ")";
    }

    private static String suppress(EffectSpec.Suppress e) {
        return switch (e.scope()) {
            case OPPONENT_MAGIC -> "the opposing magic card is suppressed";
            case OPPONENT_ABILITY -> "the opposing fighter's ability is suppressed";
            case OPPONENT_ROSTER_SYNERGIES -> "the opposing roster synergies are suppressed";
            case OPPONENT_BATTLE_ORDER_SYNERGY -> "the opposing battle-order synergy is suppressed";
            case EVENT -> e.reach() == EffectSpec.SuppressReach.DUEL ? "the event has no effect in this duel"
                    : "the event's effects on your fighter are removed";
            case ALL_MAGIC -> "all magic cards are suppressed";
            case ALL_ABILITIES -> "all abilities are suppressed";
            case ALL_SYNERGIES -> "all synergies are suppressed";
        };
    }

    private static String charges(int charges) {
        return charges == 1 ? "harmful opposing effect" : charges + " harmful opposing effects";
    }

    private static String kinds(Set<InterceptKind> kinds) {
        if (kinds.equals(EnumSet.allOf(InterceptKind.class))) {
            return "";
        }
        return " of kind " + kinds.stream().map(kind -> kind.name().toLowerCase(Locale.ROOT))
                .collect(Collectors.joining(" or "));
    }

    private static String fighter(Voice voice) {
        return switch (voice) {
            case PLAYER -> "your fighter";
            case EVENT -> "each fighter";
            case EACH_FIGHTER -> "it";
        };
    }

    private static String target(Target target, Voice voice) {
        return switch (target.kind()) {
            case SELF -> "your fighter";
            case OPPONENT -> "the opposing fighter";
            case ALL_FIGHTERS -> voice == Voice.EACH_FIGHTER ? "it" : "each fighter";
            case FACTION_FIGHTERS -> voice == Voice.EACH_FIGHTER ? "it, if a " + target.faction() + ","
                    : "each " + target.faction() + " fighter";
        };
    }

    // ---------------------------------------------------------------- amounts

    /** A signed amount such as {@code +2}, {@code -1 per duel you won this set} or {@code +1 and +1 per …}. */
    static String signed(Amount amount, Voice voice) {
        if (!amount.isScaled()) {
            return sign(amount.base());
        }
        String scaled = sign(amount.perUnit()) + " per " + unit(amount, voice);
        return amount.base() == 0 ? scaled : sign(amount.base()) + " and " + scaled;
    }

    private static String unsigned(Amount amount, Voice voice) {
        if (!amount.isScaled()) {
            return Integer.toString(amount.base());
        }
        String scaled = amount.perUnit() + " per " + unit(amount, voice);
        return amount.base() == 0 ? scaled : amount.base() + " plus " + scaled;
    }

    private static String unit(Amount amount, Voice voice) {
        boolean event = voice.isEvent();
        String player = event ? "its player" : "you";
        return switch (amount.scale()) {
            case NONE -> throw new IllegalStateException("unscaled");
            case OWN_WINS -> "duel " + player + " won this set";
            case OWN_DEFEATS -> "duel " + player + " lost this set";
            case OPPONENT_WINS -> "duel " + (event ? "the other player" : "the opponent") + " won this set";
            case DUELS_PLAYED -> "duel already played this set";
            case OWN_ROSTER_FACTION_COUNT -> (amount.faction() == null ? "fighter of "
                    + (event ? "its" : "your fighter's") + " faction" : amount.faction() + " fighter") + " " + player
                    + " drafted";
            case OWN_DISTINCT_FACTIONS -> "faction among the fighters " + player + " drafted";
        };
    }

    private static String sign(int value) {
        return value >= 0 ? "+" + value : Integer.toString(value);
    }

    // ---------------------------------------------------------------- conditions

    static String condition(Condition condition, Voice voice) {
        boolean event = voice.isEvent();
        String you = event ? "its player" : "you";
        String your = event ? "its player's" : "your";
        String opponent = event ? "the other player" : "the opponent";
        String ownFighter = event ? "it" : "your fighter";
        String otherFighter = event ? "the other fighter" : "the opposing fighter";
        return switch (condition) {
            case Condition.AllOf all -> all.conditions().stream().map(c -> nested(c, voice)).collect(Collectors.joining(" and "));
            case Condition.AnyOf any -> any.conditions().stream().map(c -> nested(c, voice)).collect(Collectors.joining(" or "));
            case Condition.Not not -> "not " + nested(not.condition(), voice);
            case Condition.Always a -> "always";
            case Condition.OwnSubmittedStance c -> you + " chose " + stance(c.stance()) + " stance";
            case Condition.OpponentSubmittedStance c -> opponent + " chose " + stance(c.stance()) + " stance";
            case Condition.FinalStance c -> (c.subject() == Subject.OWN ? possessive(ownFighter) : possessive(otherFighter))
                    + " final stance is " + stance(c.stance());
            case Condition.Counters c -> c.who() == Subject.OWN ? ownFighter + " counters " + otherFighter
                    : otherFighter + " counters " + ownFighter;
            case Condition.EventIs c -> "the event is " + c.eventId();
            case Condition.EventCategory c -> "the event is a " + c.category() + " event";
            case Condition.EventTag c -> "the event is tagged " + c.tag();
            case Condition.FighterFaction c -> (c.subject() == Subject.OWN ? ownFighter : otherFighter) + " is "
                    + article(c.faction());
            case Condition.StatCompare c -> possessive(c.subject() == Subject.OWN ? ownFighter : otherFighter) + " "
                    + (c.basis() == StatBasis.BASE ? "printed " : "current ") + stat(c.stat()) + " is "
                    + comparison(c.comparison()) + " " + (c.otherFighter()
                    ? possessive(c.subject() == Subject.OWN ? otherFighter : ownFighter) : Integer.toString(c.value()));
            case Condition.RosterFactionCount c -> you + " drafted " + comparison(c.comparison()) + " "
                    + count(c.count(), c.faction() == null ? "fighter" : c.faction() + " fighter")
                    + (c.faction() == null ? " of " + possessive(ownFighter) + " faction" : "");
            case Condition.RosterDistinctFactions c -> you + " drafted fighters of " + comparison(c.comparison()) + " "
                    + count(c.count(), "faction");
            case Condition.PreviousFighterFaction c -> (c.subject() == Subject.OWN ? your : possessive(opponent))
                    + " previous fighter this set was " + article(c.faction());
            case Condition.PreviousOwnStance c -> your + " previous final stance this set was " + stance(c.stance());
            case Condition.PreviousOwnResult c -> you + " " + (c.result() == DuelResult.WON ? "won" : "lost")
                    + " the previous duel this set";
            case Condition.OwnConsecutiveResults c -> you + " " + (c.result() == DuelResult.WON ? "won" : "lost") + " "
                    + comparison(c.comparison()) + " " + count(c.count(), "duel") + " in a row just before this one";
            case Condition.OwnConsecutiveStances c -> your + " final stance was " + stance(c.stance()) + " in "
                    + comparison(c.comparison()) + " " + count(c.count(), "duel") + " in a row just before this one";
            case Condition.ScoreState c -> switch (c.standing()) {
                case BEHIND -> you + (event ? " is" : " are") + " behind in the set";
                case LEVEL -> "the set score is level";
                case AHEAD -> you + (event ? " is" : " are") + " ahead in the set";
            };
            case Condition.Wins c -> (c.whose() == Subject.OWN ? you : opponent) + (c.whose() == Subject.OWN && !event
                    ? " have " : " has ") + comparison(c.comparison()) + " " + count(c.count(), "duel win") + " this set";
            case Condition.DuelNumber c -> "the duel number is " + comparison(c.comparison()) + " " + c.number();
            case Condition.MagicCommitted c -> (c.whose() == Subject.OWN ? you : opponent) + " played "
                    + (c.category() == null ? "a magic card" : "a " + c.category() + " magic card");
        };
    }

    private static String nested(Condition condition, Voice voice) {
        boolean composite = condition instanceof Condition.AllOf || condition instanceof Condition.AnyOf;
        return composite ? "(" + condition(condition, voice) + ")" : condition(condition, voice);
    }

    private static String possessive(String noun) {
        return noun.equals("it") ? "its" : noun + "'s";
    }

    private static String count(int count, String noun) {
        return count + " " + noun + (count == 1 ? "" : "s");
    }

    private static String comparison(Comparison comparison) {
        return switch (comparison) {
            case AT_LEAST -> "at least";
            case AT_MOST -> "at most";
            case EXACTLY -> "exactly";
            case MORE_THAN -> "more than";
            case LESS_THAN -> "less than";
        };
    }

    private static String stat(Stat stat) {
        return switch (stat) {
            case ATTACK -> "ATK";
            case DEFENSE -> "DEF";
            case SPEED -> "SPD";
        };
    }

    private static String stance(Stance stance) {
        return switch (stance) {
            case ATTACK -> "Attack";
            case DEFENSE -> "Defense";
            case SPEED -> "Speed";
        };
    }

    private static String capitalize(String text) {
        return text.isEmpty() ? text : Character.toUpperCase(text.charAt(0)) + text.substring(1);
    }
}
