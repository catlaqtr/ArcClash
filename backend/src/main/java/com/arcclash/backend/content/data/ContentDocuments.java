package com.arcclash.backend.content.data;

import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.v3.content.AbilityStrength;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.model.Amount;
import com.arcclash.backend.game.v3.model.Checkpoint;
import com.arcclash.backend.game.v3.model.Clause;
import com.arcclash.backend.game.v3.model.Comparison;
import com.arcclash.backend.game.v3.model.Condition;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.InterceptKind;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SourceKind;
import com.arcclash.backend.game.v3.model.SynergyShape;
import com.arcclash.backend.game.v3.model.StatBasis;
import com.arcclash.backend.game.v3.model.Subject;
import com.arcclash.backend.game.v3.model.Target;
import tools.jackson.core.JacksonException;
import tools.jackson.core.StreamReadFeature;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ArrayNode;
import tools.jackson.databind.node.JsonNodeFactory;
import tools.jackson.databind.node.ObjectNode;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/**
 * The JSON content format of contract-v3 rulesets (ADR-0006, TD-1): reads a content document into
 * the immutable model, writes the canonical document back, and computes the content hash.
 *
 * <p><b>Reading is strict.</b> Every field is known and typed; unknown fields, duplicate keys,
 * fractions and wrong types are errors with the path of the offending value. Kinds are the names in
 * the specification (section 6). Conditions that would read the opponent's private information
 * (unrevealed roster, draft, magic selection, deck) or a random outcome are refused with a specific
 * message: the model has no way to express them. Reading checks the format; the
 * {@link com.arcclash.backend.game.v3.content.ContentValidator} checks the content.
 *
 * <p><b>Canonical form.</b> {@link #write} gives one compact document per ruleset: fixed field order,
 * every default written out (checkpoint, condition, shield charges and kinds), absent optional values
 * (faction, category, empty tags, {@code unsuppressible} false) left out, tags and protection kinds
 * in sorted order. {@code write(read(x))} is the canonical form of {@code x}, and the content hash is
 * the SHA-256 of its UTF-8 bytes, so two documents that mean the same have the same hash.
 */
public final class ContentDocuments {

    /** The version of this document format, written as {@code contentFormat}. */
    public static final int CONTENT_FORMAT = 1;
    /** The value of {@code ROSTER_FACTION_COUNT.faction} that means the own fighter's faction. */
    public static final String OWN_FACTION = "OWN_FACTION";

    private static final ObjectMapper MAPPER = JsonMapper.builder()
            .enable(StreamReadFeature.STRICT_DUPLICATE_DETECTION)
            .build();
    private static final JsonNodeFactory NODES = JsonNodeFactory.instance;

    private ContentDocuments() {
    }

    // ================================================================ hash

    /** The content hash: lower-case hex SHA-256 of the canonical document. */
    public static String hash(ContentRuleset ruleset) {
        return sha256(write(ruleset));
    }

    static String sha256(String canonical) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            return HexFormat.of().formatHex(digest.digest(canonical.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is always available", e);
        }
    }

    // ================================================================ reading

    public static ContentRuleset read(String json) {
        JsonNode root;
        try {
            root = MAPPER.readTree(json);
        } catch (JacksonException e) {
            throw new ContentFormatException("$", "not a valid JSON document: " + e.getOriginalMessage(), e);
        }
        Node document = new Node(root, "$");
        document.fields("contentFormat", "version", "counterBonus", "characters", "magic", "events", "synergies");
        int format = document.integer("contentFormat");
        if (format != CONTENT_FORMAT) {
            throw new ContentFormatException("$.contentFormat", "unsupported content format " + format
                    + " (this build reads " + CONTENT_FORMAT + ")");
        }
        List<CharacterCard> characters = document.list("characters", ContentDocuments::character);
        List<SourceDefinition> magic = document.list("magic", node -> source(node, SourceKind.MAGIC));
        List<SourceDefinition> events = document.list("events", node -> source(node, SourceKind.EVENT));
        List<SynergyEntry> entries = document.list("synergies", ContentDocuments::synergy);
        List<SourceDefinition> synergies = new ArrayList<>();
        Map<String, SynergyShape> shapes = new LinkedHashMap<>();
        for (SynergyEntry entry : entries) {
            synergies.add(entry.source());
            if (entry.shape() != null) {
                shapes.put(entry.source().id(), entry.shape());
            }
        }
        return document.build(() -> new ContentRuleset(document.text("version"), document.integer("counterBonus"),
                characters, magic, events, synergies, shapes));
    }

    private record SynergyEntry(SourceDefinition source, SynergyShape shape) {
    }

    private static CharacterCard character(Node node) {
        node.fields("id", "name", "faction", "stats", "strength", "ability");
        Node stats = node.object("stats");
        stats.fields("attack", "defense", "speed");
        String id = node.text("id");
        SourceDefinition ability = node.has("ability") ? ability(node.object("ability"), id) : null;
        return node.build(() -> new CharacterCard(id, node.text("name"), node.text("faction"),
                stats.build(() -> new CharacterStats(stats.integer("attack"), stats.integer("defense"),
                        stats.integer("speed"))),
                node.enumeration("strength", AbilityStrength.class), ability));
    }

    /** An ability has no id or kind of its own: it is the character's ability. */
    private static SourceDefinition ability(Node node, String characterId) {
        node.fields("name", "category", "tags", "unsuppressible", "clauses");
        return sourceBody(node, characterId, SourceKind.CHARACTER_ABILITY, null);
    }

    private static SynergyEntry synergy(Node node) {
        node.fields("id", "name", "kind", "synergy", "category", "tags", "unsuppressible", "clauses");
        SourceKind kind = node.enumeration("kind", SourceKind.class);
        if (kind != SourceKind.ROSTER_SYNERGY && kind != SourceKind.BATTLE_ORDER_SYNERGY) {
            throw new ContentFormatException(node.path + ".kind", "a synergy is ROSTER_SYNERGY or BATTLE_ORDER_SYNERGY");
        }
        SynergyShape shape = node.has("synergy") ? shape(node.object("synergy")) : null;
        return new SynergyEntry(sourceBody(node, node.text("id"), kind, null), shape);
    }

    /** The optional structure of a synergy (specification 9 and 10). */
    private static SynergyShape shape(Node node) {
        String type = node.text("type");
        return switch (type) {
            case "FACTION_TIER" -> {
                node.fields("type", "faction", "tier");
                yield node.build(() -> new SynergyShape.FactionTier(node.text("faction"),
                        node.enumeration("tier", SynergyShape.Tier.class)));
            }
            case "PARTNERSHIP" -> {
                node.fields("type", "factions", "beneficiary");
                List<String> factions = factions(node, 2);
                yield node.build(() -> new SynergyShape.Partnership(factions.get(0), factions.get(1),
                        node.text("beneficiary")));
            }
            case "PAIR" -> {
                node.fields("type", "order");
                List<String> order = order(node, 2);
                yield node.build(() -> new SynergyShape.Pair(order.get(0), order.get(1)));
            }
            case "CHAIN" -> {
                node.fields("type", "order");
                List<String> order = order(node, 3);
                yield node.build(() -> new SynergyShape.Chain(order.get(0), order.get(1), order.get(2)));
            }
            default -> throw new ContentFormatException(node.path + ".type", "'" + type
                    + "' is not one of [FACTION_TIER, PARTNERSHIP, PAIR, CHAIN]");
        };
    }

    private static List<String> factions(Node node, int size) {
        return names(node, "factions", size);
    }

    private static List<String> order(Node node, int size) {
        return names(node, "order", size);
    }

    private static List<String> names(Node node, String field, int size) {
        Node list = node.child(field);
        list.requireArray();
        if (list.json.size() != size) {
            throw new ContentFormatException(list.path, "expected exactly " + size + " factions");
        }
        List<String> names = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            names.add(list.element(i).asText());
        }
        return names;
    }

    private static SourceDefinition source(Node node, SourceKind kind) {
        if (kind == SourceKind.MAGIC) {
            node.fields("id", "name", "faction", "category", "tags", "unsuppressible", "clauses");
            return sourceBody(node, node.text("id"), kind, node.optionalText("faction"));
        }
        node.fields("id", "name", "category", "tags", "unsuppressible", "clauses");
        return sourceBody(node, node.text("id"), kind, null);
    }

    private static SourceDefinition sourceBody(Node node, String id, SourceKind kind, String faction) {
        Set<String> tags = new LinkedHashSet<>();
        if (node.has("tags")) {
            Node list = node.child("tags");
            list.requireArray();
            for (int i = 0; i < list.json.size(); i++) {
                Node tag = list.element(i);
                if (!tags.add(tag.asText())) {
                    throw new ContentFormatException(tag.path, "tag '" + tag.asText() + "' is listed twice");
                }
            }
        }
        boolean unsuppressible = node.has("unsuppressible") && node.bool("unsuppressible");
        List<Clause> clauses = node.list("clauses", ContentDocuments::clause);
        return node.build(() -> new SourceDefinition(id, node.text("name"), kind, faction, node.optionalText("category"),
                tags, unsuppressible, clauses));
    }

    private static Clause clause(Node node) {
        node.fields("checkpoint", "condition", "effects");
        Checkpoint checkpoint = node.has("checkpoint") ? node.enumeration("checkpoint", Checkpoint.class)
                : Checkpoint.REVEAL;
        Condition condition = node.has("condition") ? condition(node.object("condition")) : Condition.ALWAYS;
        List<EffectSpec> effects = node.list("effects", ContentDocuments::effect);
        return node.build(() -> new Clause(checkpoint, condition, effects));
    }

    // ---------------------------------------------------------------- conditions

    private static Condition condition(Node node) {
        String kind = node.text("kind");
        return node.build(() -> switch (kind) {
            case "ALL_OF" -> {
                node.fields("kind", "conditions");
                yield new Condition.AllOf(node.list("conditions", ContentDocuments::condition));
            }
            case "ANY_OF" -> {
                node.fields("kind", "conditions");
                yield new Condition.AnyOf(node.list("conditions", ContentDocuments::condition));
            }
            case "NOT" -> {
                node.fields("kind", "condition");
                yield new Condition.Not(condition(node.object("condition")));
            }
            case "ALWAYS" -> {
                node.fields("kind");
                yield Condition.ALWAYS;
            }
            case "OWN_SUBMITTED_STANCE" -> {
                node.fields("kind", "stance");
                yield new Condition.OwnSubmittedStance(node.enumeration("stance", Stance.class));
            }
            case "OPPONENT_SUBMITTED_STANCE" -> {
                node.fields("kind", "stance");
                yield new Condition.OpponentSubmittedStance(node.enumeration("stance", Stance.class));
            }
            case "OWN_FINAL_STANCE", "OPPONENT_FINAL_STANCE" -> {
                node.fields("kind", "stance");
                yield new Condition.FinalStance(kind.startsWith("OWN") ? Subject.OWN : Subject.OPPONENT,
                        node.enumeration("stance", Stance.class));
            }
            case "COUNTERS_OPPONENT" -> {
                node.fields("kind");
                yield new Condition.Counters(Subject.OWN);
            }
            case "COUNTERED_BY_OPPONENT" -> {
                node.fields("kind");
                yield new Condition.Counters(Subject.OPPONENT);
            }
            case "EVENT_IS" -> {
                node.fields("kind", "event");
                yield new Condition.EventIs(node.text("event"));
            }
            case "EVENT_CATEGORY" -> {
                node.fields("kind", "category");
                yield new Condition.EventCategory(node.text("category"));
            }
            case "EVENT_TAG" -> {
                node.fields("kind", "tag");
                yield new Condition.EventTag(node.text("tag"));
            }
            case "OWN_FIGHTER_FACTION", "OPPONENT_FACTION" -> {
                node.fields("kind", "faction");
                yield new Condition.FighterFaction(kind.startsWith("OWN") ? Subject.OWN : Subject.OPPONENT,
                        node.text("faction"));
            }
            case "STAT_COMPARE" -> {
                node.fields("kind", "subject", "stat", "basis", "comparison", "value", "otherFighter");
                boolean other = node.has("otherFighter") && node.bool("otherFighter");
                if (other == node.has("value")) {
                    throw new ContentFormatException(node.path, "a stat comparison names a value or otherFighter: true");
                }
                yield new Condition.StatCompare(node.enumeration("subject", Subject.class),
                        node.enumeration("stat", Stat.class), node.enumeration("basis", StatBasis.class),
                        node.enumeration("comparison", Comparison.class), other ? 0 : node.integer("value"), other);
            }
            case "ROSTER_FACTION_COUNT" -> {
                node.fields("kind", "faction", "comparison", "count");
                String faction = node.text("faction");
                yield new Condition.RosterFactionCount(OWN_FACTION.equals(faction) ? null : faction,
                        node.enumeration("comparison", Comparison.class), node.integer("count"));
            }
            case "ROSTER_DISTINCT_FACTIONS" -> {
                node.fields("kind", "comparison", "count");
                yield new Condition.RosterDistinctFactions(node.enumeration("comparison", Comparison.class),
                        node.integer("count"));
            }
            case "PREVIOUS_OWN_FIGHTER_FACTION", "OPPONENT_PREVIOUS_FIGHTER_FACTION" -> {
                node.fields("kind", "faction");
                yield new Condition.PreviousFighterFaction(kind.startsWith("PREVIOUS_OWN") ? Subject.OWN
                        : Subject.OPPONENT, node.text("faction"));
            }
            case "PREVIOUS_OWN_STANCE" -> {
                node.fields("kind", "stance");
                yield new Condition.PreviousOwnStance(node.enumeration("stance", Stance.class));
            }
            case "PREVIOUS_OWN_RESULT" -> {
                node.fields("kind", "result");
                yield new Condition.PreviousOwnResult(node.enumeration("result", DuelResult.class));
            }
            case "OWN_CONSECUTIVE_RESULTS" -> {
                node.fields("kind", "result", "comparison", "count");
                yield new Condition.OwnConsecutiveResults(node.enumeration("result", DuelResult.class),
                        node.enumeration("comparison", Comparison.class), node.integer("count"));
            }
            case "OWN_CONSECUTIVE_STANCES" -> {
                node.fields("kind", "stance", "comparison", "count");
                yield new Condition.OwnConsecutiveStances(node.enumeration("stance", Stance.class),
                        node.enumeration("comparison", Comparison.class), node.integer("count"));
            }
            case "SCORE_STATE" -> {
                node.fields("kind", "standing");
                yield new Condition.ScoreState(node.enumeration("standing", Condition.ScoreState.Standing.class));
            }
            case "OWN_WINS", "OPPONENT_WINS" -> {
                node.fields("kind", "comparison", "count");
                yield new Condition.Wins(kind.startsWith("OWN") ? Subject.OWN : Subject.OPPONENT,
                        node.enumeration("comparison", Comparison.class), node.integer("count"));
            }
            case "DUEL_NUMBER" -> {
                node.fields("kind", "comparison", "number");
                yield new Condition.DuelNumber(node.enumeration("comparison", Comparison.class), node.integer("number"));
            }
            case "OWN_MAGIC_COMMITTED", "OPPONENT_MAGIC_COMMITTED" -> {
                node.fields("kind", "category");
                yield new Condition.MagicCommitted(kind.startsWith("OWN") ? Subject.OWN : Subject.OPPONENT,
                        node.optionalText("category"));
            }
            default -> throw new ContentFormatException(node.path + ".kind", unknownCondition(kind));
        });
    }

    /**
     * The message for a condition kind the model does not know. Names that would read hidden
     * information or randomness get the reason they can never exist (specification 6.3).
     */
    static String unknownCondition(String kind) {
        if (kind.startsWith("OPPONENT") && (kind.contains("ROSTER") || kind.contains("DRAFT") || kind.contains("DECK")
                || kind.contains("SELECT") || kind.contains("UNUSED") || kind.contains("HAND")
                || kind.contains("REMAINING") || kind.contains("AVAILABLE") || kind.contains("OFFER"))) {
            return "condition " + kind + " would read the opponent's private information (roster, draft, magic "
                    + "selection or deck), which no condition may read";
        }
        if (kind.contains("RANDOM")) {
            return "condition " + kind + " would depend on a random outcome, which no condition may read";
        }
        return "unknown condition kind " + kind;
    }

    // ---------------------------------------------------------------- effects

    private static EffectSpec effect(Node node) {
        String kind = node.text("kind");
        return node.build(() -> switch (kind) {
            case "STAT_CHANGE" -> {
                node.fields("kind", "target", "stat", "amount");
                yield new EffectSpec.StatChange(target(node), node.enumeration("stat", Stat.class), amount(node, "amount"));
            }
            case "MULTI_STAT_CHANGE" -> {
                node.fields("kind", "target", "amounts");
                Node amounts = node.object("amounts");
                amounts.fields("ATTACK", "DEFENSE", "SPEED");
                Map<Stat, Amount> map = new EnumMap<>(Stat.class);
                for (Stat stat : Stat.values()) {
                    if (amounts.has(stat.name())) {
                        map.put(stat, amount(amounts, stat.name()));
                    }
                }
                yield new EffectSpec.MultiStatChange(target(node), map);
            }
            case "POWER_CHANGE" -> {
                node.fields("kind", "target", "amount");
                yield new EffectSpec.PowerChange(target(node), amount(node, "amount"));
            }
            case "SWAP" -> {
                node.fields("kind", "target", "first", "second");
                yield new EffectSpec.Swap(target(node), node.enumeration("first", Stat.class),
                        node.enumeration("second", Stat.class));
            }
            case "STAT_CONVERT" -> {
                node.fields("kind", "target", "from", "to", "amount");
                Amount amount = node.child("amount").json.isString() && "ALL".equals(node.child("amount").asText())
                        ? null : amount(node, "amount");
                yield new EffectSpec.Convert(target(node), node.enumeration("from", Stat.class),
                        node.enumeration("to", Stat.class), amount);
            }
            case "STAT_MULTIPLY" -> {
                node.fields("kind", "target", "stat", "factor");
                yield new EffectSpec.Multiply(target(node), node.enumeration("stat", Stat.class),
                        node.enumeration("factor", EffectSpec.Factor.class));
            }
            case "STAT_STEAL" -> {
                node.fields("kind", "stat", "amount");
                yield new EffectSpec.Steal(node.enumeration("stat", Stat.class), amount(node, "amount"));
            }
            case "STAT_EQUALIZE" -> {
                node.fields("kind", "stat", "mode");
                yield new EffectSpec.Equalize(node.enumeration("stat", Stat.class),
                        node.enumeration("mode", EffectSpec.EqualizeMode.class));
            }
            case "FORCE_STANCE" -> {
                node.fields("kind", "target", "stance");
                yield new EffectSpec.ForceStance(target(node), node.enumeration("stance", Stance.class));
            }
            case "RANDOMIZE_STANCE" -> {
                node.fields("kind", "target");
                yield new EffectSpec.RandomizeStance(target(node));
            }
            case "STANCE_LOCK" -> {
                node.fields("kind");
                yield new EffectSpec.StanceLock();
            }
            case "CANCEL_COUNTER_BONUS" -> {
                node.fields("kind", "target");
                yield new EffectSpec.CancelCounterBonus(target(node));
            }
            case "COUNTER_BONUS_CHANGE" -> {
                node.fields("kind", "target", "amount");
                yield new EffectSpec.CounterBonusChange(target(node), amount(node, "amount"));
            }
            case "COUNTER_CYCLE_REVERSE" -> {
                node.fields("kind");
                yield new EffectSpec.CounterCycleReverse();
            }
            case "SHIELD" -> {
                node.fields("kind", "charges", "kinds");
                yield new EffectSpec.Shield(node.has("charges") ? node.integer("charges") : 1, interceptKinds(node));
            }
            case "REDIRECT" -> {
                node.fields("kind", "charges", "kinds");
                yield new EffectSpec.Redirect(node.has("charges") ? node.integer("charges") : 1, interceptKinds(node));
            }
            case "SUPPRESS" -> {
                node.fields("kind", "scope", "reach");
                yield new EffectSpec.Suppress(node.enumeration("scope", EffectSpec.SuppressScope.class),
                        node.has("reach") ? node.enumeration("reach", EffectSpec.SuppressReach.class) : null);
            }
            case "AMPLIFY" -> {
                node.fields("kind", "scope", "amount");
                yield new EffectSpec.Amplify(node.enumeration("scope", EffectSpec.AmplifyScope.class),
                        node.integer("amount"));
            }
            case "RANDOM_ONE_OF" -> {
                node.fields("kind", "outcomes");
                yield new EffectSpec.RandomOneOf(node.list("outcomes", ContentDocuments::effect));
            }
            default -> throw new ContentFormatException(node.path + ".kind", "unknown effect kind " + kind);
        });
    }

    private static Set<InterceptKind> interceptKinds(Node node) {
        if (!node.has("kinds")) {
            return null;
        }
        Node list = node.child("kinds");
        list.requireArray();
        if (list.json.isEmpty()) {
            throw new ContentFormatException(list.path, "leave kinds out for all kinds; an empty list protects from nothing");
        }
        Set<InterceptKind> kinds = EnumSet.noneOf(InterceptKind.class);
        for (int i = 0; i < list.json.size(); i++) {
            Node element = list.element(i);
            if (!kinds.add(element.asEnum(InterceptKind.class))) {
                throw new ContentFormatException(element.path, "kind listed twice");
            }
        }
        return kinds;
    }

    private static Target target(Node node) {
        Node target = node.child("target");
        if (target.json.isString()) {
            return switch (target.asText()) {
                case "SELF" -> Target.SELF;
                case "OPPONENT" -> Target.OPPONENT;
                case "ALL_FIGHTERS" -> Target.ALL_FIGHTERS;
                default -> throw new ContentFormatException(target.path, "a target is SELF, OPPONENT, ALL_FIGHTERS or "
                        + "{\"kind\": \"FACTION_FIGHTERS\", \"faction\": …}");
            };
        }
        target.fields("kind", "faction");
        if (!"FACTION_FIGHTERS".equals(target.text("kind"))) {
            throw new ContentFormatException(target.path + ".kind", "only FACTION_FIGHTERS is written as an object");
        }
        return Target.factionFighters(target.text("faction"));
    }

    private static Amount amount(Node parent, String field) {
        Node node = parent.child(field);
        if (node.json.isNumber()) {
            return Amount.of(node.asInteger());
        }
        node.fields("base", "perUnit", "scale", "faction");
        return node.build(() -> new Amount(node.has("base") ? node.integer("base") : 0, node.integer("perUnit"),
                node.enumeration("scale", Amount.Scale.class), node.optionalText("faction")));
    }

    // ================================================================ writing

    /** The canonical, compact document of a ruleset; its SHA-256 is the content hash. */
    public static String write(ContentRuleset ruleset) {
        return MAPPER.writeValueAsString(document(ruleset));
    }

    /** The canonical document, indented for content files and review. */
    public static String writePretty(ContentRuleset ruleset) {
        return MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(document(ruleset));
    }

    private static ObjectNode document(ContentRuleset ruleset) {
        ObjectNode root = NODES.objectNode();
        root.put("contentFormat", CONTENT_FORMAT);
        root.put("version", ruleset.version());
        root.put("counterBonus", ruleset.counterBonus());
        ArrayNode characters = root.putArray("characters");
        for (CharacterCard card : ruleset.characters()) {
            ObjectNode node = characters.addObject();
            node.put("id", card.id());
            node.put("name", card.name());
            node.put("faction", card.faction());
            ObjectNode stats = node.putObject("stats");
            stats.put("attack", card.stats().getAttack());
            stats.put("defense", card.stats().getDefense());
            stats.put("speed", card.stats().getSpeed());
            node.put("strength", card.strength().name());
            if (card.ability() != null) {
                if (!card.ability().id().equals(card.id())) {
                    throw new IllegalArgumentException("an ability has the id of its character: " + card.id());
                }
                writeSource(node.putObject("ability"), card.ability(), false, false);
            }
        }
        writeSources(root.putArray("magic"), ruleset.magic(), false);
        writeSources(root.putArray("events"), ruleset.events(), false);
        ArrayNode synergies = root.putArray("synergies");
        for (SourceDefinition synergy : ruleset.synergies()) {
            writeSource(synergies.addObject(), synergy, true, true, ruleset.shapeOf(synergy.id()).orElse(null));
        }
        return root;
    }

    private static ObjectNode writeShape(SynergyShape shape) {
        ObjectNode node = NODES.objectNode();
        node.put("type", shape.type());
        switch (shape) {
            case SynergyShape.FactionTier tier -> {
                node.put("faction", tier.faction());
                node.put("tier", tier.tier().name());
            }
            case SynergyShape.Partnership partnership -> {
                ArrayNode factions = node.putArray("factions");
                partnership.factions().forEach(factions::add);
                node.put("beneficiary", partnership.beneficiary());
            }
            case SynergyShape.Pair pair -> {
                ArrayNode order = node.putArray("order");
                pair.factions().forEach(order::add);
            }
            case SynergyShape.Chain chain -> {
                ArrayNode order = node.putArray("order");
                chain.factions().forEach(order::add);
            }
        }
        return node;
    }

    private static void writeSources(ArrayNode array, List<SourceDefinition> sources, boolean withKind) {
        for (SourceDefinition source : sources) {
            writeSource(array.addObject(), source, true, withKind);
        }
    }

    private static void writeSource(ObjectNode node, SourceDefinition source, boolean withId, boolean withKind) {
        writeSource(node, source, withId, withKind, null);
    }

    private static void writeSource(ObjectNode node, SourceDefinition source, boolean withId, boolean withKind,
                                    SynergyShape shape) {
        if (withId) {
            node.put("id", source.id());
        }
        node.put("name", source.name());
        if (withKind) {
            node.put("kind", source.kind().name());
        }
        if (shape != null) {
            node.set("synergy", writeShape(shape));
        }
        if (source.faction() != null) {
            node.put("faction", source.faction());
        }
        if (source.category() != null) {
            node.put("category", source.category());
        }
        if (!source.tags().isEmpty()) {
            ArrayNode tags = node.putArray("tags");
            source.tags().forEach(tags::add);
        }
        if (source.unsuppressible()) {
            node.put("unsuppressible", true);
        }
        ArrayNode clauses = node.putArray("clauses");
        for (Clause clause : source.clauses()) {
            ObjectNode c = clauses.addObject();
            c.put("checkpoint", clause.checkpoint().name());
            c.set("condition", writeCondition(clause.condition()));
            ArrayNode effects = c.putArray("effects");
            clause.effects().forEach(effect -> effects.add(writeEffect(effect)));
        }
    }

    private static ObjectNode writeCondition(Condition condition) {
        ObjectNode node = NODES.objectNode();
        node.put("kind", condition.kind());
        switch (condition) {
            case Condition.AllOf c -> writeConditions(node, c.conditions());
            case Condition.AnyOf c -> writeConditions(node, c.conditions());
            case Condition.Not c -> node.set("condition", writeCondition(c.condition()));
            case Condition.Always c -> {
            }
            case Condition.OwnSubmittedStance c -> node.put("stance", c.stance().name());
            case Condition.OpponentSubmittedStance c -> node.put("stance", c.stance().name());
            case Condition.FinalStance c -> node.put("stance", c.stance().name());
            case Condition.Counters c -> {
            }
            case Condition.EventIs c -> node.put("event", c.eventId());
            case Condition.EventCategory c -> node.put("category", c.category());
            case Condition.EventTag c -> node.put("tag", c.tag());
            case Condition.FighterFaction c -> node.put("faction", c.faction());
            case Condition.StatCompare c -> {
                node.put("subject", c.subject().name());
                node.put("stat", c.stat().name());
                node.put("basis", c.basis().name());
                node.put("comparison", c.comparison().name());
                if (c.otherFighter()) {
                    node.put("otherFighter", true);
                } else {
                    node.put("value", c.value());
                }
            }
            case Condition.RosterFactionCount c -> {
                node.put("faction", c.faction() == null ? OWN_FACTION : c.faction());
                node.put("comparison", c.comparison().name());
                node.put("count", c.count());
            }
            case Condition.RosterDistinctFactions c -> {
                node.put("comparison", c.comparison().name());
                node.put("count", c.count());
            }
            case Condition.PreviousFighterFaction c -> node.put("faction", c.faction());
            case Condition.PreviousOwnStance c -> node.put("stance", c.stance().name());
            case Condition.PreviousOwnResult c -> node.put("result", c.result().name());
            case Condition.OwnConsecutiveResults c -> {
                node.put("result", c.result().name());
                node.put("comparison", c.comparison().name());
                node.put("count", c.count());
            }
            case Condition.OwnConsecutiveStances c -> {
                node.put("stance", c.stance().name());
                node.put("comparison", c.comparison().name());
                node.put("count", c.count());
            }
            case Condition.ScoreState c -> node.put("standing", c.standing().name());
            case Condition.Wins c -> {
                node.put("comparison", c.comparison().name());
                node.put("count", c.count());
            }
            case Condition.DuelNumber c -> {
                node.put("comparison", c.comparison().name());
                node.put("number", c.number());
            }
            case Condition.MagicCommitted c -> {
                if (c.category() != null) {
                    node.put("category", c.category());
                }
            }
        }
        return node;
    }

    private static void writeConditions(ObjectNode node, List<Condition> conditions) {
        ArrayNode array = node.putArray("conditions");
        conditions.forEach(condition -> array.add(writeCondition(condition)));
    }

    static ObjectNode writeEffect(EffectSpec effect) {
        ObjectNode node = NODES.objectNode();
        node.put("kind", effect.kind());
        switch (effect) {
            case EffectSpec.StatChange e -> {
                writeTarget(node, e.target());
                node.put("stat", e.stat().name());
                node.set("amount", writeAmount(e.amount()));
            }
            case EffectSpec.MultiStatChange e -> {
                writeTarget(node, e.target());
                ObjectNode amounts = node.putObject("amounts");
                e.amounts().forEach((stat, amount) -> amounts.set(stat.name(), writeAmount(amount)));
            }
            case EffectSpec.PowerChange e -> {
                writeTarget(node, e.target());
                node.set("amount", writeAmount(e.amount()));
            }
            case EffectSpec.Swap e -> {
                writeTarget(node, e.target());
                node.put("first", e.first().name());
                node.put("second", e.second().name());
            }
            case EffectSpec.Convert e -> {
                writeTarget(node, e.target());
                node.put("from", e.from().name());
                node.put("to", e.to().name());
                if (e.amount() == null) {
                    node.put("amount", "ALL");
                } else {
                    node.set("amount", writeAmount(e.amount()));
                }
            }
            case EffectSpec.Multiply e -> {
                writeTarget(node, e.target());
                node.put("stat", e.stat().name());
                node.put("factor", e.factor().name());
            }
            case EffectSpec.Steal e -> {
                node.put("stat", e.stat().name());
                node.set("amount", writeAmount(e.amount()));
            }
            case EffectSpec.Equalize e -> {
                node.put("stat", e.stat().name());
                node.put("mode", e.mode().name());
            }
            case EffectSpec.ForceStance e -> {
                writeTarget(node, e.target());
                node.put("stance", e.stance().name());
            }
            case EffectSpec.RandomizeStance e -> writeTarget(node, e.target());
            case EffectSpec.StanceLock e -> {
            }
            case EffectSpec.CancelCounterBonus e -> writeTarget(node, e.target());
            case EffectSpec.CounterBonusChange e -> {
                writeTarget(node, e.target());
                node.set("amount", writeAmount(e.amount()));
            }
            case EffectSpec.CounterCycleReverse e -> {
            }
            case EffectSpec.Shield e -> writeCharges(node, e.charges(), e.kinds());
            case EffectSpec.Redirect e -> writeCharges(node, e.charges(), e.kinds());
            case EffectSpec.Suppress e -> {
                node.put("scope", e.scope().name());
                if (e.reach() != null) {
                    node.put("reach", e.reach().name());
                }
            }
            case EffectSpec.Amplify e -> {
                node.put("scope", e.scope().name());
                node.put("amount", e.amount());
            }
            case EffectSpec.RandomOneOf e -> {
                ArrayNode outcomes = node.putArray("outcomes");
                e.outcomes().forEach(outcome -> outcomes.add(writeEffect(outcome)));
            }
        }
        return node;
    }

    private static void writeCharges(ObjectNode node, int charges, Set<InterceptKind> kinds) {
        node.put("charges", charges);
        ArrayNode array = node.putArray("kinds");
        EnumSet.copyOf(kinds).forEach(kind -> array.add(kind.name()));
    }

    private static void writeTarget(ObjectNode node, Target target) {
        if (target.kind() == Target.Kind.FACTION_FIGHTERS) {
            ObjectNode object = node.putObject("target");
            object.put("kind", target.kind().name());
            object.put("faction", target.faction());
        } else {
            node.put("target", target.kind().name());
        }
    }

    private static JsonNode writeAmount(Amount amount) {
        if (!amount.isScaled()) {
            return NODES.numberNode(amount.base());
        }
        ObjectNode node = NODES.objectNode();
        node.put("base", amount.base());
        node.put("perUnit", amount.perUnit());
        node.put("scale", amount.scale().name());
        if (amount.faction() != null) {
            node.put("faction", amount.faction());
        }
        return node;
    }

    // ================================================================ strict tree access

    /** A JSON value with its path; every accessor fails with that path. */
    private record Node(JsonNode json, String path) {

        void fields(String... allowed) {
            if (!json.isObject()) {
                throw new ContentFormatException(path, "expected an object");
            }
            Set<String> known = Set.of(allowed);
            for (String name : json.propertyNames()) {
                if (!known.contains(name)) {
                    throw new ContentFormatException(path + "." + name, "unknown field '" + name + "'");
                }
            }
        }

        boolean has(String field) {
            return json.has(field) && !json.get(field).isNull();
        }

        Node child(String field) {
            if (!has(field)) {
                throw new ContentFormatException(path + "." + field, "missing");
            }
            return new Node(json.get(field), path + "." + field);
        }

        Node object(String field) {
            Node child = child(field);
            if (!child.json.isObject()) {
                throw new ContentFormatException(child.path, "expected an object");
            }
            return child;
        }

        Node element(int index) {
            return new Node(json.get(index), path + "[" + index + "]");
        }

        void requireArray() {
            if (!json.isArray()) {
                throw new ContentFormatException(path, "expected an array");
            }
        }

        String text(String field) {
            return child(field).asText();
        }

        String optionalText(String field) {
            return has(field) ? text(field) : null;
        }

        String asText() {
            if (!json.isString()) {
                throw new ContentFormatException(path, "expected a string");
            }
            return json.stringValue();
        }

        int integer(String field) {
            return child(field).asInteger();
        }

        int asInteger() {
            if (!json.isInt()) {
                throw new ContentFormatException(path, "expected a whole number");
            }
            return json.intValue();
        }

        boolean bool(String field) {
            Node child = child(field);
            if (!child.json.isBoolean()) {
                throw new ContentFormatException(child.path, "expected true or false");
            }
            return child.json.booleanValue();
        }

        <E extends Enum<E>> E enumeration(String field, Class<E> type) {
            return child(field).asEnum(type);
        }

        <E extends Enum<E>> E asEnum(Class<E> type) {
            String value = asText();
            for (E constant : type.getEnumConstants()) {
                if (constant.name().equals(value)) {
                    return constant;
                }
            }
            List<String> names = new ArrayList<>();
            for (E constant : type.getEnumConstants()) {
                names.add(constant.name());
            }
            throw new ContentFormatException(path, "'" + value + "' is not one of " + names);
        }

        <T> List<T> list(String field, Function<Node, T> reader) {
            Node array = child(field);
            array.requireArray();
            List<T> values = new ArrayList<>();
            for (int i = 0; i < array.json.size(); i++) {
                values.add(reader.apply(array.element(i)));
            }
            return values;
        }

        /** Runs a model constructor; a refusal of the model becomes a format error at this path. */
        <T> T build(java.util.function.Supplier<T> constructor) {
            try {
                return constructor.get();
            } catch (ContentFormatException e) {
                throw e;
            } catch (IllegalArgumentException | NullPointerException e) {
                throw new ContentFormatException(path, e.getMessage(), e);
            }
        }
    }
}
