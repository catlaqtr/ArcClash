package com.arcclash.backend.game.v3.content;

import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.v3.content.ValidationProblem.Severity;
import com.arcclash.backend.game.v3.model.Amount;
import com.arcclash.backend.game.v3.model.Checkpoint;
import com.arcclash.backend.game.v3.model.Clause;
import com.arcclash.backend.game.v3.model.Condition;
import com.arcclash.backend.game.v3.model.ConditionInput;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.PartnershipMap;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SourceKind;
import com.arcclash.backend.game.v3.model.SynergyShape;
import com.arcclash.backend.game.v3.model.Target;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Pattern;

/**
 * The content validator of contract v3 (specification 4.2, 5.2, 6, 7.4–7.8; TD-2): pure, without
 * side effects, and complete, so that a ruleset that passes it never makes the engine reject a duel.
 * It checks identities and references, ranges and the stat budget, the ability component limit
 * (Q-20), checkpoint and phase consistency (7.8 rule 2), the effects and targets each source kind may
 * use, source control and amplification, random choices, and decks (4.2).
 *
 * <p>Conditions that read the opponent's private information or a random outcome cannot be
 * expressed in the model at all; the content loader rejects their names with a specific message.
 *
 * <p>Synergy structure (specification 9 and 10) is checked in two modes. {@link #validate} is for any
 * ruleset, including intentionally incomplete development content: every structured synergy must fit
 * its kind and name known factions, no two synergies may claim the same place (a tier of a faction,
 * a side of a partnership, a pair, a chain), and departures from the approved partnership map are
 * warnings. {@link #validateComplete} adds what a complete expansion needs: the twelve factions of the
 * map, all 36 tiers, exactly the 24 approved partnerships with both sides (four reciprocal partners
 * per faction), the 12 same-faction and 48 directed cross-faction pairs, exactly 24 chains, and no
 * unstructured synergy; departures from the map become errors. Chain warnings (a chain not worth more
 * than the pair it replaces, or repeating it) are authoring heuristics on printed amounts; they prove
 * nothing about balance, which is measured by simulation (specification 17).
 */
public final class ContentValidator {

    /** Ids follow the existing conventions: lower case letters and digits, joined by {@code -} or {@code _}. */
    private static final Pattern ID = Pattern.compile("[a-z0-9]+([_-][a-z0-9]+)*");
    private static final int MINIMUM_STAT = 1;
    private static final int MAXIMUM_STAT = 10;
    private static final int MINIMUM_TOTAL = 15;
    private static final int MAXIMUM_TOTAL = 22;
    private static final int ABILITY_COMPONENTS = 2;
    /** The loser chooses between two events other than the one just active (specification 11). */
    private static final int MINIMUM_EVENTS = 3;
    /** Inputs a duel-wide event rule may read: the same for both fighters. */
    private static final Set<ConditionInput> NEUTRAL = EnumSet.of(ConditionInput.NOTHING, ConditionInput.EVENT,
            ConditionInput.DUEL);
    /** Cards offered per set and cards in a deck (rules 1 and 2): for the chance in a deck warning. */
    private static final int OFFERED = 15;
    /** Chains of a complete expansion (Q-8). */
    public static final int CHAINS = 24;

    private ContentValidator() {
    }

    // ---------------------------------------------------------------- ruleset

    /**
     * Validates a ruleset, complete or intentionally incomplete (development content); references are
     * resolved against the ruleset itself, synergy structure is compared with the approved map of
     * specification 9.3 (departures are warnings).
     */
    public static ValidationReport validate(ContentRuleset ruleset) {
        return validate(ruleset, PartnershipMap.EXPANSION_1, false);
    }

    /**
     * Validates a ruleset that claims to be a complete expansion against its partnership map: in
     * addition to {@link #validate}, the synergy structure must be complete and match the map exactly.
     */
    public static ValidationReport validateComplete(ContentRuleset ruleset, PartnershipMap map) {
        return validate(ruleset, map, true);
    }

    private static ValidationReport validate(ContentRuleset ruleset, PartnershipMap map, boolean complete) {
        Problems problems = new Problems();
        Set<String> factions = new HashSet<>();
        ruleset.characters().forEach(card -> factions.add(card.faction()));
        Set<String> eventIds = new HashSet<>();
        ruleset.events().forEach(event -> eventIds.add(event.id()));
        References references = new References(factions, eventIds);

        if (ruleset.counterBonus() < 0) {
            problems.error("COUNTER_BONUS", "counterBonus", "the counter bonus must not be negative");
        }
        if (ruleset.events().size() < MINIMUM_EVENTS) {
            problems.error("TOO_FEW_EVENTS", "events", "a ruleset needs at least " + MINIMUM_EVENTS
                    + " events: the previous loser chooses between two events other than the one just active");
        }
        if (ruleset.characters().size() < ContentDeck.CHARACTERS) {
            problems.warning("TOO_FEW_CARDS", "characters", "fewer than " + ContentDeck.CHARACTERS
                    + " characters: no deck can be built from this ruleset");
        }
        if (ruleset.magic().size() < ContentDeck.MAGIC) {
            problems.warning("TOO_FEW_CARDS", "magic", "fewer than " + ContentDeck.MAGIC
                    + " magic cards: no deck can be built from this ruleset");
        }

        Map<String, String> characterIds = new HashMap<>();
        for (int i = 0; i < ruleset.characters().size(); i++) {
            CharacterCard card = ruleset.characters().get(i);
            String path = "characters[" + i + "]";
            unique(problems, characterIds, card.id(), path);
            character(problems, card, path, references);
        }
        Map<String, String> sourceIds = new HashMap<>();
        List<String> unsuppressible = new ArrayList<>();
        sources(problems, "magic", ruleset.magic(), EnumSet.of(SourceKind.MAGIC), references, sourceIds, unsuppressible);
        sources(problems, "events", ruleset.events(), EnumSet.of(SourceKind.EVENT), references, sourceIds, unsuppressible);
        sources(problems, "synergies", ruleset.synergies(),
                EnumSet.of(SourceKind.ROSTER_SYNERGY, SourceKind.BATTLE_ORDER_SYNERGY), references, sourceIds,
                unsuppressible);
        for (CharacterCard card : ruleset.characters()) {
            if (card.ability() != null && card.ability().unsuppressible()) {
                unsuppressible.add(card.ability().id());
            }
        }
        synergyStructure(problems, ruleset, references, map, complete);
        if (complete) {
            completeStructure(problems, ruleset, factions, map);
        }
        return new ValidationReport(problems.list, unsuppressible);
    }

    // ---------------------------------------------------------------- synergy structure

    private static void synergyStructure(Problems problems, ContentRuleset ruleset, References references,
                                         PartnershipMap map, boolean complete) {
        Map<SynergyShape, String> places = new HashMap<>();
        Map<SynergyShape, SourceDefinition> pairs = new HashMap<>();
        for (SourceDefinition synergy : ruleset.synergies()) {
            ruleset.shapeOf(synergy.id()).filter(SynergyShape.Pair.class::isInstance)
                    .ifPresent(shape -> pairs.putIfAbsent(shape, synergy));
        }
        for (int i = 0; i < ruleset.synergies().size(); i++) {
            SourceDefinition synergy = ruleset.synergies().get(i);
            String path = "synergies[" + i + "]";
            SynergyShape shape = ruleset.shapeOf(synergy.id()).orElse(null);
            if (shape == null) {
                structure(problems, complete, "SYNERGY_UNSTRUCTURED", path, "the synergy has no 'synergy' structure,"
                        + " so the synergy rules never select it");
                continue;
            }
            String shapePath = path + ".synergy";
            if (synergy.kind() != shape.sourceKind()) {
                problems.error("SYNERGY_KIND", path + ".kind", "a " + shape.type() + " synergy is a "
                        + shape.sourceKind() + ", not a " + synergy.kind());
            }
            shape.factions().stream().distinct().forEach(faction -> references.faction(problems, faction, shapePath));
            String first = places.putIfAbsent(shape, path);
            if (first != null) {
                problems.error("SYNERGY_PLACE", shapePath, describe(shape) + " is already defined at " + first
                        + "; only one synergy can hold a place");
            }
            switch (shape) {
                case SynergyShape.Partnership partnership -> {
                    if (!map.arePartners(partnership.first(), partnership.second())) {
                        structure(problems, complete, "PARTNERSHIP_NOT_APPROVED", shapePath, partnership.first() + " and "
                                + partnership.second() + " are not partners in the approved partnership map");
                    }
                }
                case SynergyShape.Pair pair -> {
                    if (!pair.sameFaction() && !map.arePartners(pair.from(), pair.to())) {
                        structure(problems, complete, "PAIR_NOT_PARTNERS", shapePath, "a cross-faction pair follows a"
                                + " partnership of the approved map; " + pair.from() + " and " + pair.to() + " are not partners");
                    }
                }
                case SynergyShape.Chain chain -> {
                    SourceDefinition pair = pairs.get(chain.replacedPair());
                    if (pair != null) {
                        chainAgainstPair(problems, synergy, pair, shapePath, chain);
                    }
                }
                case SynergyShape.FactionTier ignored -> {
                }
            }
        }
    }

    /** An error for a complete expansion, a warning for development content. */
    private static void structure(Problems problems, boolean complete, String code, String path, String message) {
        if (complete) {
            problems.error(code, path, message);
        } else {
            problems.warning(code, path, message);
        }
    }

    /**
     * Authoring warnings for a chain that replaces a pair (specification 10: a chain should be worth
     * more than the pair it replaces). Heuristic: the sum of the printed amounts that help the
     * controller, conditions ignored; not a balance measurement.
     */
    private static void chainAgainstPair(Problems problems, SourceDefinition chain, SourceDefinition pair, String path,
                                         SynergyShape.Chain shape) {
        if (chain.clauses().equals(pair.clauses())) {
            problems.warning("CHAIN_REPEATS_PAIR", path, "the chain " + describe(shape) + " has exactly the effects of"
                    + " the pair it replaces (" + pair.id() + "), so completing it adds nothing");
            return;
        }
        Integer chainValue = nominalValue(chain);
        Integer pairValue = nominalValue(pair);
        if (chainValue != null && pairValue != null && chainValue <= pairValue) {
            problems.warning("CHAIN_NOT_STRONGER", path, "the chain " + describe(shape) + " prints " + chainValue
                    + " in helpful amounts against " + pairValue + " for the pair it replaces (" + pair.id()
                    + "); a chain should be worth more (a heuristic on printed amounts, not a balance result)");
        }
    }

    /** The printed amounts that help the controller, minus drawbacks; {@code null} without any amount. */
    static Integer nominalValue(SourceDefinition source) {
        int value = 0;
        boolean any = false;
        for (Clause clause : source.clauses()) {
            for (EffectSpec effect : clause.effects()) {
                Integer amount = nominalValue(effect);
                if (amount != null) {
                    value += amount;
                    any = true;
                }
            }
        }
        return any ? value : null;
    }

    private static Integer nominalValue(EffectSpec effect) {
        return switch (effect) {
            case EffectSpec.StatChange e -> helpful(e.target(), nominal(e.amount()));
            case EffectSpec.PowerChange e -> helpful(e.target(), nominal(e.amount()));
            case EffectSpec.CounterBonusChange e -> helpful(e.target(), nominal(e.amount()));
            case EffectSpec.MultiStatChange e -> e.amounts().values().stream()
                    .mapToInt(amount -> helpful(e.target(), nominal(amount))).sum();
            case EffectSpec.Steal e -> nominal(e.amount());
            default -> null;
        };
    }

    private static int nominal(Amount amount) {
        return amount.base() + amount.perUnit();
    }

    private static int helpful(Target target, int amount) {
        return target.kind() == Target.Kind.OPPONENT ? -amount : amount;
    }

    private static String describe(SynergyShape shape) {
        return switch (shape) {
            case SynergyShape.FactionTier t -> t.faction() + " tier " + t.tier();
            case SynergyShape.Partnership p -> "the " + p.first() + "–" + p.second() + " partnership for "
                    + p.beneficiary();
            case SynergyShape.Pair p -> "the pair " + p.from() + " → " + p.to();
            case SynergyShape.Chain c -> c.first() + " → " + c.second() + " → " + c.third();
        };
    }

    /** Counts and consistency of a complete expansion (specification 9.1–9.3 and 10). */
    private static void completeStructure(Problems problems, ContentRuleset ruleset, Set<String> factions,
                                          PartnershipMap map) {
        Set<String> expected = new TreeSet<>(map.factions());
        if (!expected.equals(new TreeSet<>(factions))) {
            Set<String> missing = new TreeSet<>(expected);
            missing.removeAll(factions);
            Set<String> extra = new TreeSet<>(factions);
            extra.removeAll(expected);
            problems.error("COMPLETE_FACTIONS", "characters", "a complete expansion has the " + expected.size()
                    + " factions of its map; missing " + missing + ", not in the map " + extra);
        }
        Set<SynergyShape> shapes = new HashSet<>();
        ruleset.synergies().forEach(s -> ruleset.shapeOf(s.id()).ifPresent(shapes::add));

        List<String> missingTiers = new ArrayList<>();
        for (String faction : map.factions()) {
            for (SynergyShape.Tier tier : SynergyShape.Tier.values()) {
                if (!shapes.contains(new SynergyShape.FactionTier(faction, tier))) {
                    missingTiers.add(faction + " " + tier);
                }
            }
        }
        if (!missingTiers.isEmpty()) {
            problems.error("MISSING_TIER", "synergies", "every faction has tiers I, II and III ("
                    + map.factions().size() * SynergyShape.Tier.values().length + " in all); missing " + missingTiers);
        }

        Set<String> partnerships = new TreeSet<>();
        Map<String, Set<String>> partners = new TreeMap<>();
        List<String> missingSides = new ArrayList<>();
        for (SynergyShape shape : shapes) {
            if (shape instanceof SynergyShape.Partnership p) {
                partnerships.add(p.key());
                partners.computeIfAbsent(p.first(), f -> new TreeSet<>()).add(p.second());
                partners.computeIfAbsent(p.second(), f -> new TreeSet<>()).add(p.first());
            }
        }
        for (List<String> pair : map.partnerships()) {
            for (String beneficiary : pair) {
                if (!shapes.contains(new SynergyShape.Partnership(pair.get(0), pair.get(1), beneficiary))) {
                    missingSides.add(pair.get(0) + "–" + pair.get(1) + " for " + beneficiary);
                }
            }
        }
        if (partnerships.size() != map.partnerships().size()) {
            problems.error("PARTNERSHIP_COUNT", "synergies", "a complete expansion has exactly "
                    + map.partnerships().size() + " partnerships, not " + partnerships.size());
        }
        if (!missingSides.isEmpty()) {
            problems.error("MISSING_PARTNERSHIP", "synergies", "each partnership of the map gives effects to both of its"
                    + " factions; missing " + missingSides);
        }
        for (String faction : map.factions()) {
            int count = partners.getOrDefault(faction, Set.of()).size();
            if (count != PartnershipMap.PARTNERS_PER_FACTION) {
                problems.error("PARTNER_COUNT", "synergies", faction + " has " + count + " partners, not "
                        + PartnershipMap.PARTNERS_PER_FACTION);
            }
        }

        List<String> missingPairs = new ArrayList<>();
        int same = 0;
        int cross = 0;
        for (SynergyShape shape : shapes) {
            if (shape instanceof SynergyShape.Pair p) {
                if (p.sameFaction()) {
                    same++;
                } else {
                    cross++;
                }
            }
        }
        for (String faction : map.factions()) {
            if (!shapes.contains(new SynergyShape.Pair(faction, faction))) {
                missingPairs.add(faction + " → " + faction);
            }
        }
        for (List<String> pair : map.partnerships()) {
            for (int direction = 0; direction < 2; direction++) {
                String from = pair.get(direction);
                String to = pair.get(1 - direction);
                if (!shapes.contains(new SynergyShape.Pair(from, to))) {
                    missingPairs.add(from + " → " + to);
                }
            }
        }
        int expectedSame = map.factions().size();
        int expectedCross = 2 * map.partnerships().size();
        if (same != expectedSame || cross != expectedCross || !missingPairs.isEmpty()) {
            problems.error("PAIR_COUNT", "synergies", "a complete expansion has " + expectedSame + " same-faction and "
                    + expectedCross + " directed cross-faction pairs, not " + same + " and " + cross
                    + (missingPairs.isEmpty() ? "" : "; missing " + missingPairs));
        }

        Map<String, Integer> chainsPerFaction = new TreeMap<>();
        map.factions().forEach(faction -> chainsPerFaction.put(faction, 0));
        int chains = 0;
        for (SynergyShape shape : shapes) {
            if (shape instanceof SynergyShape.Chain c) {
                chains++;
                c.factions().stream().distinct().forEach(f -> chainsPerFaction.merge(f, 1, Integer::sum));
            }
        }
        if (chains != CHAINS) {
            problems.error("CHAIN_COUNT", "synergies", "a complete expansion has exactly " + CHAINS + " chains, not "
                    + chains);
        }
        chainsPerFaction.forEach((faction, count) -> {
            if (count < 2 && expected.contains(faction)) {
                problems.warning("CHAIN_COVERAGE", "synergies", faction + " takes part in " + count + " chain"
                        + (count == 1 ? "" : "s") + "; the chains of a complete expansion aim at every faction taking"
                        + " part in several (specification 10)");
            }
        });
    }

    private static void sources(Problems problems, String section, List<SourceDefinition> sources, Set<SourceKind> kinds,
                                References references, Map<String, String> ids, List<String> unsuppressible) {
        for (int i = 0; i < sources.size(); i++) {
            SourceDefinition source = sources.get(i);
            String path = section + "[" + i + "]";
            unique(problems, ids, source.id(), path);
            if (!kinds.contains(source.kind())) {
                problems.error("SOURCE_KIND", path, "a " + source.kind() + " source does not belong in " + section);
                continue;
            }
            source(problems, source, path, references);
            if (source.unsuppressible()) {
                unsuppressible.add(source.id());
            }
        }
    }

    private static void unique(Problems problems, Map<String, String> seen, String id, String path) {
        if (!ID.matcher(id).matches()) {
            problems.error("ID_FORMAT", path + ".id", "id '" + id
                    + "' must use lower-case letters and digits joined by '-' or '_'");
        }
        String first = seen.putIfAbsent(id, path);
        if (first != null) {
            problems.error("DUPLICATE_ID", path + ".id", "id '" + id + "' is already used at " + first);
        }
    }

    // ---------------------------------------------------------------- characters

    private static void character(Problems problems, CharacterCard card, String path, References references) {
        CharacterStats stats = card.stats();
        for (Stat stat : Stat.values()) {
            int value = stats.get(stat);
            if (value < MINIMUM_STAT || value > MAXIMUM_STAT) {
                problems.error("STAT_RANGE", path + ".stats", stat + " " + value + " is outside " + MINIMUM_STAT + "–"
                        + MAXIMUM_STAT);
            }
        }
        int total = stats.total();
        if (total < MINIMUM_TOTAL || total > MAXIMUM_TOTAL) {
            problems.error("STAT_TOTAL", path + ".stats", "the stat total " + total + " is outside " + MINIMUM_TOTAL
                    + "–" + MAXIMUM_TOTAL);
        } else if (!card.strength().matches(total)) {
            problems.warning("STRENGTH_MISMATCH", path + ".stats", "a " + card.strength() + " ability goes with a total of "
                    + card.strength().minimumTotal() + "–" + card.strength().maximumTotal() + ", not " + total);
        }
        SourceDefinition ability = card.ability();
        if (ability == null) {
            problems.error("MISSING_ABILITY", path + ".ability", "every character has exactly one ability");
            return;
        }
        String abilityPath = path + ".ability";
        if (ability.kind() != SourceKind.CHARACTER_ABILITY) {
            problems.error("SOURCE_KIND", abilityPath, "an ability must be a CHARACTER_ABILITY source");
            return;
        }
        if (!ability.id().equals(card.id())) {
            problems.error("ABILITY_ID", abilityPath + ".id", "an ability has the id of its character, '" + card.id() + "'");
        }
        if (ability.componentCount() > ABILITY_COMPONENTS) {
            problems.error("ABILITY_COMPONENTS", abilityPath, "an ability has at most " + ABILITY_COMPONENTS
                    + " effect components, this one has " + ability.componentCount());
        }
        source(problems, ability, abilityPath, references);
    }

    // ---------------------------------------------------------------- sources

    /** Validates one source on its own; factions and event ids are resolved against {@code references}. */
    public static List<ValidationProblem> validateSource(SourceDefinition source, Set<String> factions,
                                                         Set<String> eventIds) {
        Problems problems = new Problems();
        source(problems, source, "source", new References(factions, eventIds));
        return List.copyOf(problems.list);
    }

    private static void source(Problems problems, SourceDefinition source, String path, References references) {
        boolean event = source.kind() == SourceKind.EVENT;
        if (source.faction() != null) {
            if (source.kind() != SourceKind.MAGIC) {
                problems.error("FACTION_ONLY_MAGIC", path + ".faction", "only magic cards are limited to a faction");
            } else {
                references.faction(problems, source.faction(), path + ".faction");
            }
        }
        for (int ci = 0; ci < source.clauses().size(); ci++) {
            Clause clause = source.clauses().get(ci);
            String clausePath = path + ".clauses[" + ci + "]";
            condition(problems, clause.condition(), clausePath + ".condition", references);
            if (clause.condition().earliest().compareTo(clause.checkpoint()) > 0) {
                problems.error("CONDITION_CHECKPOINT", clausePath + ".condition", "the condition can be evaluated only from "
                        + clause.condition().earliest() + " on, but the clause uses " + clause.checkpoint());
            }
            for (int pi = 0; pi < clause.effects().size(); pi++) {
                effect(problems, source, clause, clause.effects().get(pi), clausePath + ".effects[" + pi + "]", references,
                        event, false);
            }
        }
    }

    private static void effect(Problems problems, SourceDefinition source, Clause clause, EffectSpec effect, String path,
                               References references, boolean event, boolean randomOutcome) {
        Checkpoint checkpoint = clause.checkpoint();
        if (effect instanceof EffectSpec.RandomOneOf choice) {
            if (randomOutcome) {
                problems.error("RANDOM_OUTCOME", path, "a random outcome cannot be another random choice");
                return;
            }
            for (int i = 0; i < choice.outcomes().size(); i++) {
                effect(problems, source, clause, choice.outcomes().get(i), path + ".outcomes[" + i + "]", references,
                        event, true);
            }
            return;
        }
        if (!effect.phase().allowedAt(checkpoint)) {
            problems.error("EFFECT_CHECKPOINT", path, effect.kind() + " applies in phase " + effect.phase()
                    + ", which has already resolved at checkpoint " + checkpoint);
        }
        boolean control = effect instanceof EffectSpec.Suppress || effect instanceof EffectSpec.Amplify
                || effect instanceof EffectSpec.CounterCycleReverse;
        if (control && randomOutcome) {
            problems.error("RANDOM_OUTCOME", path, effect.kind() + " cannot be a random outcome");
            return;
        }
        Target target = targetOf(effect);
        if (target != null) {
            if (target.isEventTarget() != event) {
                problems.error("TARGET", path + ".target", event
                        ? "an event targets ALL_FIGHTERS or FACTION_FIGHTERS, not " + target.kind()
                        : "a " + source.kind() + " targets SELF or OPPONENT, not " + target.kind());
            }
            if (target.faction() != null) {
                references.faction(problems, target.faction(), path + ".target");
            }
        }
        switch (effect) {
            case EffectSpec.StatChange e -> nonZero(problems, e.amount(), path + ".amount", references);
            case EffectSpec.MultiStatChange e -> e.amounts().forEach((stat, amount) ->
                    nonZero(problems, amount, path + ".amounts." + stat, references));
            case EffectSpec.PowerChange e -> nonZero(problems, e.amount(), path + ".amount", references);
            case EffectSpec.CounterBonusChange e -> nonZero(problems, e.amount(), path + ".amount", references);
            case EffectSpec.Swap e -> distinct(problems, e.first(), e.second(), path);
            case EffectSpec.Convert e -> {
                distinct(problems, e.from(), e.to(), path);
                if (e.amount() != null) {
                    positive(problems, e.amount(), path + ".amount", references);
                }
            }
            case EffectSpec.Steal e -> {
                controlledOnly(problems, effect, path, event);
                positive(problems, e.amount(), path + ".amount", references);
            }
            case EffectSpec.Equalize e -> controlledOnly(problems, effect, path, event);
            case EffectSpec.StanceLock e -> controlledOnly(problems, effect, path, event);
            case EffectSpec.Shield e -> charges(problems, e.charges(), path);
            case EffectSpec.Redirect e -> {
                controlledOnly(problems, effect, path, event);
                charges(problems, e.charges(), path);
            }
            case EffectSpec.CounterCycleReverse e -> {
                if (!event) {
                    problems.error("EVENT_ONLY", path, "only an event can reverse the counter cycle (Q-1)");
                } else if (!NEUTRAL.containsAll(clause.condition().inputs())) {
                    problems.error("CYCLE_CONDITION", path, "a counter-cycle reversal applies to the whole duel: its "
                            + "condition may read only the event and the duel number, the same for both fighters");
                }
            }
            case EffectSpec.Suppress e -> {
                if (event != e.scope().forEvents()) {
                    problems.error("SUPPRESS_SCOPE", path + ".scope", event
                            ? "an event suppresses ALL_MAGIC, ALL_ABILITIES or ALL_SYNERGIES, for both sides alike"
                            : "scope " + e.scope() + " is for events only");
                }
            }
            case EffectSpec.Amplify e -> {
                if (event) {
                    problems.error("AMPLIFY_EVENT", path, "an event has no own sources to amplify");
                } else if (e.amount() <= 0) {
                    problems.error("AMPLIFY_AMOUNT", path + ".amount", "an amplification adds a positive amount");
                } else if (amplifiesOnlyItself(source.kind(), e.scope())) {
                    problems.error("AMPLIFY_SELF", path + ".scope", "a " + source.kind() + " amplifying " + e.scope()
                            + " can only reach itself, and a source never amplifies itself");
                }
            }
            default -> {
                // FORCE_STANCE, RANDOMIZE_STANCE, CANCEL_COUNTER_BONUS, STAT_MULTIPLY: their constructors check them.
            }
        }
    }

    private static boolean amplifiesOnlyItself(SourceKind kind, EffectSpec.AmplifyScope scope) {
        return (kind == SourceKind.MAGIC && scope == EffectSpec.AmplifyScope.OWN_MAGIC)
                || (kind == SourceKind.CHARACTER_ABILITY && scope == EffectSpec.AmplifyScope.OWN_ABILITY);
    }

    private static Target targetOf(EffectSpec effect) {
        return switch (effect) {
            case EffectSpec.StatChange e -> e.target();
            case EffectSpec.MultiStatChange e -> e.target();
            case EffectSpec.PowerChange e -> e.target();
            case EffectSpec.Swap e -> e.target();
            case EffectSpec.Convert e -> e.target();
            case EffectSpec.Multiply e -> e.target();
            case EffectSpec.ForceStance e -> e.target();
            case EffectSpec.RandomizeStance e -> e.target();
            case EffectSpec.CancelCounterBonus e -> e.target();
            case EffectSpec.CounterBonusChange e -> e.target();
            default -> null;
        };
    }

    private static void controlledOnly(Problems problems, EffectSpec effect, String path, boolean event) {
        if (event) {
            problems.error("NOT_FOR_EVENTS", path, effect.kind() + " needs a controlling side and cannot be an event effect");
        }
    }

    private static void distinct(Problems problems, Stat first, Stat second, String path) {
        if (first == second) {
            problems.error("SAME_STAT", path, "the two stats must differ");
        }
    }

    private static void charges(Problems problems, int charges, String path) {
        if (charges < 1) {
            problems.error("CHARGES", path + ".charges", "at least one charge");
        }
    }

    private static void nonZero(Problems problems, Amount amount, String path, References references) {
        scaled(problems, amount, path, references);
        if (amount.base() == 0 && amount.perUnit() == 0) {
            problems.error("AMOUNT_ZERO", path, "the amount is always 0");
        }
    }

    private static void positive(Problems problems, Amount amount, String path, References references) {
        scaled(problems, amount, path, references);
        if (amount.base() < 0 || amount.perUnit() < 0 || amount.base() + amount.perUnit() <= 0) {
            problems.error("AMOUNT_NOT_POSITIVE", path, "the amount moved must be positive");
        }
    }

    private static void scaled(Problems problems, Amount amount, String path, References references) {
        if (amount.faction() != null) {
            references.faction(problems, amount.faction(), path + ".faction");
        }
        if (amount.isScaled() && amount.perUnit() == 0) {
            problems.error("AMOUNT_SCALE", path, "a scaled amount needs a per-unit value");
        }
    }

    // ---------------------------------------------------------------- conditions

    private static void condition(Problems problems, Condition condition, String path, References references) {
        switch (condition) {
            case Condition.AllOf all -> children(problems, all.conditions(), path, references);
            case Condition.AnyOf any -> children(problems, any.conditions(), path, references);
            case Condition.Not not -> condition(problems, not.condition(), path + ".condition", references);
            case Condition.EventIs e -> {
                if (!references.eventIds.contains(e.eventId())) {
                    problems.error("UNKNOWN_EVENT", path, "no event '" + e.eventId() + "' in this ruleset");
                }
            }
            case Condition.FighterFaction f -> references.faction(problems, f.faction(), path);
            case Condition.PreviousFighterFaction f -> references.faction(problems, f.faction(), path);
            case Condition.RosterFactionCount r -> {
                if (r.faction() != null) {
                    references.faction(problems, r.faction(), path);
                }
                count(problems, r.count(), path);
            }
            case Condition.RosterDistinctFactions r -> count(problems, r.count(), path);
            case Condition.OwnConsecutiveResults r -> count(problems, r.count(), path);
            case Condition.OwnConsecutiveStances r -> count(problems, r.count(), path);
            case Condition.Wins w -> count(problems, w.count(), path);
            case Condition.DuelNumber d -> count(problems, d.number(), path);
            default -> {
                // the remaining leaves have no references or counts
            }
        }
    }

    private static void children(Problems problems, List<Condition> conditions, String path, References references) {
        for (int i = 0; i < conditions.size(); i++) {
            condition(problems, conditions.get(i), path + ".conditions[" + i + "]", references);
        }
    }

    private static void count(Problems problems, int count, String path) {
        if (count < 0) {
            problems.error("NEGATIVE_COUNT", path, "a count is never negative");
        }
    }

    // ---------------------------------------------------------------- decks

    /**
     * Validates a deck against the ruleset a match would pin (specification 4.2): exactly 21
     * characters and 8 magic cards, no repeated id, every id in the ruleset (errors); faction magic
     * without, or with only one or two, characters of its faction, and fewer than two universal magic
     * cards (warnings, which never block).
     */
    public static ValidationReport validateDeck(ContentRuleset ruleset, ContentDeck deck) {
        Problems problems = new Problems();
        if (deck.characterIds().size() != ContentDeck.CHARACTERS) {
            problems.error("DECK_SIZE", "characterIds", "a deck has " + ContentDeck.CHARACTERS + " characters, not "
                    + deck.characterIds().size());
        }
        if (deck.magicIds().size() != ContentDeck.MAGIC) {
            problems.error("DECK_SIZE", "magicIds", "a deck has " + ContentDeck.MAGIC + " magic cards, not "
                    + deck.magicIds().size());
        }
        Map<String, Integer> factionCounts = new LinkedHashMap<>();
        Set<String> seen = new HashSet<>();
        for (int i = 0; i < deck.characterIds().size(); i++) {
            String id = deck.characterIds().get(i);
            String path = "characterIds[" + i + "]";
            if (!seen.add("c:" + id)) {
                problems.error("DUPLICATE_CARD", path, "'" + id + "' is already in the deck");
                continue;
            }
            ruleset.character(id).ifPresentOrElse(card -> factionCounts.merge(card.faction(), 1, Integer::sum),
                    () -> problems.error("UNKNOWN_CARD", path, "no character '" + id + "' in ruleset "
                            + ruleset.version()));
        }
        int universal = 0;
        for (int i = 0; i < deck.magicIds().size(); i++) {
            String id = deck.magicIds().get(i);
            String path = "magicIds[" + i + "]";
            if (!seen.add("m:" + id)) {
                problems.error("DUPLICATE_CARD", path, "'" + id + "' is already in the deck");
                continue;
            }
            SourceDefinition card = ruleset.magicCard(id).orElse(null);
            if (card == null) {
                problems.error("UNKNOWN_CARD", path, "no magic card '" + id + "' in ruleset " + ruleset.version());
                continue;
            }
            if (card.faction() == null) {
                universal++;
                continue;
            }
            int count = factionCounts.getOrDefault(card.faction(), 0);
            if (count == 0) {
                problems.warning("FACTION_MAGIC_UNUSABLE", path, "'" + id + "' needs a " + card.faction()
                        + " fighter, and the deck has none");
            } else if (count <= 2) {
                problems.warning("FACTION_MAGIC_RARE", path, "'" + id + "' needs a " + card.faction() + " fighter; with "
                        + count + " in the deck, at least one is offered in a set with a chance of "
                        + percent(offeredChance(count, deck.characterIds().size())));
            }
        }
        if (universal < 2 && deck.magicIds().size() == ContentDeck.MAGIC) {
            problems.warning("FEW_UNIVERSAL_MAGIC", "magicIds", "fewer than two universal magic cards");
        }
        return new ValidationReport(problems.list, List.of());
    }

    /**
     * The chance that at least one of {@code k} characters of a faction is among the 15 cards offered
     * from the deck in a set (specification 8.3): {@code 1 − C(n−k, 15) / C(n, 15)}.
     */
    public static double offeredChance(int k, int deckSize) {
        int n = Math.max(deckSize, OFFERED);
        double none = 1.0;
        for (int i = 0; i < k; i++) {
            none *= (double) (n - OFFERED - i) / (n - i);
        }
        return 1.0 - Math.max(none, 0.0);
    }

    private static String percent(double chance) {
        return String.format(java.util.Locale.ROOT, "%.1f %%", chance * 100);
    }

    // ---------------------------------------------------------------- helpers

    private record References(Set<String> factions, Set<String> eventIds) {
        void faction(Problems problems, String faction, String path) {
            if (!factions.contains(faction)) {
                problems.error("UNKNOWN_FACTION", path, "no character of faction '" + faction + "' in this ruleset");
            }
        }
    }

    private static final class Problems {
        private final List<ValidationProblem> list = new ArrayList<>();

        void error(String code, String path, String message) {
            list.add(new ValidationProblem(Severity.ERROR, code, path, message));
        }

        void warning(String code, String path, String message) {
            list.add(new ValidationProblem(Severity.WARNING, code, path, message));
        }
    }
}
