package com.arcclash.backend.match.snapshot;

import com.arcclash.backend.content.data.ContentDocuments;
import com.arcclash.backend.content.data.ContentFormatException;
import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.duel.TieBreak;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.engine.EffectOutcome;
import com.arcclash.backend.game.v3.engine.EffectRecord;
import com.arcclash.backend.game.v3.engine.FighterResultV3;
import com.arcclash.backend.game.v3.engine.ResolutionV3;
import com.arcclash.backend.game.v3.engine.SourceRef;
import com.arcclash.backend.game.v3.engine.StepV3;
import com.arcclash.backend.game.v3.model.Checkpoint;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.InterceptKind;
import com.arcclash.backend.game.v3.model.SourceKind;
import com.arcclash.backend.match.error.MatchDataCorruptionException;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ArrayNode;
import tools.jackson.databind.node.JsonNodeFactory;
import tools.jackson.databind.node.ObjectNode;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

/**
 * Stored format version 3 (ADR-0004, ADR-0006, TD-5): the ruleset, deck and duel-resolution
 * documents of matches that resolve under contract v3. Versions 1 and 2 stay with
 * {@link GameSnapshotCodec}; each codec reads only its own versions and rejects the others, so a
 * reader never guesses. No playable ruleset uses format 3 yet: the codec exists so that every random
 * outcome and the provenance of every effect can be stored before the first match uses contract v3.
 *
 * <ul>
 *     <li><b>Ruleset:</b> the canonical content document with its contract and content hash. The
 *         hash is checked on reading: a document whose content does not match it is corrupt. (The
 *         content-addressed ruleset table of TD-3 arrives with milestone E4; this document is what
 *         it will store.)</li>
 *     <li><b>Deck:</b> card ids only, with the version and content hash of the ruleset they refer to
 *         (a deck means nothing without its pinned definitions).</li>
 *     <li><b>Resolution:</b> the result of one duel: winner, tie-break, both fighters' numbers, the
 *         complete ordered log including every random draw, and the effect ledger with provenance.
 *         Reading it never re-rolls anything.</li>
 * </ul>
 *
 * <p>The documents are written field by field, separate from the domain types, so that a domain
 * refactoring never silently changes the stored format (see {@link SnapshotDocuments}).
 */
@Component
public class ContractV3Codec {

    public static final int FORMAT_VERSION_3 = 3;
    private static final String CONTRACT = "V3";

    private static final ObjectMapper MAPPER = JsonMapper.builder().build();
    private static final JsonNodeFactory NODES = JsonNodeFactory.instance;

    /** The {@code formatVersion} of a stored document, to choose the codec that reads it. */
    public static int formatVersionOf(String json) {
        JsonNode node = parse(json, "document");
        JsonNode version = node.get("formatVersion");
        if (version == null || !version.isInt()) {
            throw new MatchDataCorruptionException("stored document has no format version");
        }
        return version.intValue();
    }

    // ================================================================ ruleset

    public String writeRuleset(ContentRuleset ruleset) {
        ObjectNode root = header();
        root.put("contract", CONTRACT);
        root.put("rulesetVersion", ruleset.version());
        root.put("contentHash", ContentDocuments.hash(ruleset));
        root.set("content", parse(ContentDocuments.write(ruleset), "content"));
        return MAPPER.writeValueAsString(root);
    }

    public ContentRuleset readRuleset(String json) {
        In root = document(json, "ruleset");
        root.requireContract();
        ContentRuleset ruleset;
        try {
            ruleset = ContentDocuments.read(MAPPER.writeValueAsString(root.json.get("content")));
        } catch (ContentFormatException e) {
            throw new MatchDataCorruptionException("stored format-3 ruleset content is unreadable", e);
        }
        if (!ruleset.version().equals(root.text("rulesetVersion"))
                || !ContentDocuments.hash(ruleset).equals(root.text("contentHash"))) {
            throw new MatchDataCorruptionException("stored format-3 ruleset does not match its version and content hash");
        }
        return ruleset;
    }

    // ================================================================ deck

    /** A stored format-3 deck: card ids and the ruleset they were validated against. */
    public record StoredDeck(String rulesetVersion, String rulesetHash, ContentDeck deck) {
    }

    public String writeDeck(ContentDeck deck, ContentRuleset ruleset) {
        ObjectNode root = header();
        root.put("rulesetVersion", ruleset.version());
        root.put("rulesetHash", ContentDocuments.hash(ruleset));
        ArrayNode characters = root.putArray("characterIds");
        deck.characterIds().forEach(characters::add);
        ArrayNode magic = root.putArray("magicIds");
        deck.magicIds().forEach(magic::add);
        return MAPPER.writeValueAsString(root);
    }

    public StoredDeck readDeck(String json) {
        In root = document(json, "deck");
        return new StoredDeck(root.text("rulesetVersion"), root.text("rulesetHash"),
                new ContentDeck(root.texts("characterIds"), root.texts("magicIds")));
    }

    // ================================================================ resolution

    /** A stored format-3 duel resolution and the event that was active. */
    public record StoredResolution(String eventId, int duelNumber, ResolutionV3 resolution) {
    }

    public String writeResolution(String eventId, int duelNumber, ResolutionV3 resolution) {
        ObjectNode root = header();
        root.put("contract", CONTRACT);
        root.put("eventId", eventId);
        root.put("duelNumber", duelNumber);
        root.put("winner", resolution.winner().name());
        root.put("tieBreak", resolution.tieBreak().name());
        root.put("counterCycleReversed", resolution.counterCycleReversed());
        root.set("playerOne", fighter(resolution.playerOne()));
        root.set("playerTwo", fighter(resolution.playerTwo()));
        ArrayNode steps = root.putArray("steps");
        resolution.steps().forEach(step -> steps.add(step(step)));
        ArrayNode effects = root.putArray("effects");
        resolution.effects().forEach(record -> effects.add(record(record)));
        return MAPPER.writeValueAsString(root);
    }

    public StoredResolution readResolution(String json) {
        In root = document(json, "resolution");
        root.requireContract();
        try {
            List<StepV3> steps = new ArrayList<>();
            for (In step : root.array("steps")) {
                steps.add(step(step));
            }
            List<EffectRecord> effects = new ArrayList<>();
            for (In record : root.array("effects")) {
                effects.add(record(record));
            }
            ResolutionV3 resolution = new ResolutionV3(root.side("winner"), root.enumeration("tieBreak", TieBreak.class),
                    root.bool("counterCycleReversed"), fighter(root.object("playerOne")), fighter(root.object("playerTwo")),
                    steps, effects);
            return new StoredResolution(root.text("eventId"), root.integer("duelNumber"), resolution);
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new MatchDataCorruptionException("stored format-3 resolution violates the model: " + e.getMessage(), e);
        }
    }

    // ---------------------------------------------------------------- fighters and ledger

    private static ObjectNode fighter(FighterResultV3 f) {
        ObjectNode node = NODES.objectNode();
        node.put("side", f.side().name());
        node.put("characterId", f.characterId());
        node.set("baseStats", stats(f.baseStats()));
        node.set("finalStats", stats(f.finalStats()));
        node.put("submittedStance", f.submittedStance().name());
        node.put("finalStance", f.finalStance().name());
        node.put("baseTotal", f.baseTotal());
        node.put("stanceStatValue", f.stanceStatValue());
        node.put("countered", f.countered());
        node.put("counterBonus", f.counterBonus());
        node.put("counterBonusCancelled", f.counterBonusCancelled());
        node.put("directPowerModifier", f.directPowerModifier());
        node.put("power", f.power());
        return node;
    }

    private static FighterResultV3 fighter(In n) {
        return new FighterResultV3(n.side("side"), n.text("characterId"), n.stats("baseStats"), n.stats("finalStats"),
                n.stance("submittedStance"), n.stance("finalStance"), n.integer("baseTotal"), n.integer("stanceStatValue"),
                n.bool("countered"), n.integer("counterBonus"), n.bool("counterBonusCancelled"),
                n.integer("directPowerModifier"), n.integer("power"));
    }

    private static ObjectNode record(EffectRecord r) {
        ObjectNode node = NODES.objectNode();
        node.put("effectId", r.effectId());
        node.set("source", source(r.source()));
        node.put("clauseIndex", r.clauseIndex());
        node.put("printedIndex", r.printedIndex());
        node.put("kind", r.kind());
        putSide(node, "controller", r.controller());
        putSide(node, "target", r.target());
        node.put("outcome", r.outcome().name());
        if (r.redirectedTo() != null) {
            node.put("redirectedTo", r.redirectedTo());
        }
        if (r.redirectedFrom() != null) {
            node.put("redirectedFrom", r.redirectedFrom());
        }
        return node;
    }

    private static EffectRecord record(In n) {
        return new EffectRecord(n.integer("effectId"), n.source("source"), n.integer("clauseIndex"),
                n.integer("printedIndex"), n.text("kind"), n.optionalSide("controller"), n.optionalSide("target"),
                n.enumeration("outcome", EffectOutcome.class), n.optionalInteger("redirectedTo"),
                n.optionalInteger("redirectedFrom"));
    }

    // ---------------------------------------------------------------- steps

    private static ObjectNode step(StepV3 step) {
        ObjectNode n = NODES.objectNode();
        switch (step) {
            case StepV3.FighterRevealed s -> {
                n.put("type", "FIGHTER_REVEALED");
                n.put("side", s.side().name());
                n.put("characterId", s.characterId());
                n.put("faction", s.faction());
                n.set("baseStats", stats(s.baseStats()));
                n.put("stance", s.stance().name());
            }
            case StepV3.SuppressionActivated s -> {
                n.put("type", "SUPPRESSION_ACTIVATED");
                n.set("suppressor", source(s.suppressor()));
                n.put("clauseIndex", s.clauseIndex());
                putSide(n, "subject", s.subject());
                n.put("scope", s.scope().name());
                if (s.reach() != null) {
                    n.put("reach", s.reach().name());
                }
            }
            case StepV3.SourceSuppressed s -> {
                n.put("type", "SOURCE_SUPPRESSED");
                n.set("target", source(s.target()));
                ArrayNode by = n.putArray("by");
                s.by().forEach(ref -> by.add(source(ref)));
            }
            case StepV3.SuppressionIgnored s -> {
                n.put("type", "SUPPRESSION_IGNORED");
                n.set("target", source(s.target()));
                n.set("by", source(s.by()));
            }
            case StepV3.EventEffectsRemoved s -> {
                n.put("type", "EVENT_EFFECTS_REMOVED");
                n.put("side", s.side().name());
                n.set("event", source(s.event()));
                n.set("by", source(s.by()));
            }
            case StepV3.SourceAmplified s -> {
                n.put("type", "SOURCE_AMPLIFIED");
                n.set("target", source(s.target()));
                n.set("by", source(s.by()));
                n.put("amount", s.amount());
            }
            case StepV3.ClauseTriggered s -> {
                n.put("type", "CLAUSE_TRIGGERED");
                n.set("source", source(s.source()));
                n.put("clauseIndex", s.clauseIndex());
                n.put("checkpoint", s.checkpoint().name());
                putSide(n, "subject", s.subject());
            }
            case StepV3.RandomOutcome s -> {
                n.put("type", "RANDOM_OUTCOME");
                n.set("source", source(s.source()));
                n.put("stage", s.stage().name());
                putSide(n, "side", s.side());
                n.put("bound", s.bound());
                n.put("value", s.value());
                n.put("outcome", s.outcome());
            }
            case StepV3.ProtectionGranted s -> {
                n.put("type", "PROTECTION_GRANTED");
                n.put("side", s.side().name());
                n.set("source", source(s.source()));
                n.put("charges", s.charges());
                n.set("kinds", kinds(s.kinds()));
            }
            case StepV3.RedirectGranted s -> {
                n.put("type", "REDIRECT_GRANTED");
                n.put("side", s.side().name());
                n.set("source", source(s.source()));
                n.put("charges", s.charges());
                n.set("kinds", kinds(s.kinds()));
            }
            case StepV3.StanceLockGranted s -> {
                n.put("type", "STANCE_LOCK_GRANTED");
                n.put("side", s.side().name());
                n.set("source", source(s.source()));
            }
            case StepV3.CounterCycleReversed s -> {
                n.put("type", "COUNTER_CYCLE_REVERSED");
                n.set("source", source(s.source()));
            }
            case StepV3.EffectNegated s -> {
                n.put("type", "EFFECT_NEGATED");
                n.put("effectId", s.effectId());
                n.put("side", s.side().name());
                n.set("source", source(s.source()));
                n.put("kind", s.kind());
                n.set("protection", source(s.protection()));
            }
            case StepV3.StanceChangeBlocked s -> {
                n.put("type", "STANCE_CHANGE_BLOCKED");
                n.put("effectId", s.effectId());
                n.put("side", s.side().name());
                n.set("source", source(s.source()));
                n.set("lock", source(s.lock()));
            }
            case StepV3.EffectRedirected s -> {
                n.put("type", "EFFECT_REDIRECTED");
                n.put("effectId", s.effectId());
                n.put("newEffectId", s.newEffectId());
                n.set("source", source(s.source()));
                n.put("kind", s.kind());
                n.put("from", s.from().name());
                n.put("to", s.to().name());
                n.set("redirect", source(s.redirect()));
            }
            case StepV3.EffectWithoutEffect s -> {
                n.put("type", "EFFECT_WITHOUT_EFFECT");
                n.put("effectId", s.effectId());
                n.put("side", s.side().name());
                n.set("source", source(s.source()));
                n.put("kind", s.kind());
                n.put("reason", s.reason());
            }
            case StepV3.StatModified s -> {
                n.put("type", "STAT_MODIFIED");
                n.put("effectId", s.effectId());
                n.put("side", s.side().name());
                n.set("source", source(s.source()));
                n.put("stat", s.stat().name());
                n.put("amount", s.amount());
                n.put("before", s.before());
                n.put("after", s.after());
            }
            case StepV3.StatFloored s -> {
                n.put("type", "STAT_FLOORED");
                n.put("side", s.side().name());
                n.put("stat", s.stat().name());
                n.put("summedValue", s.summedValue());
            }
            case StepV3.StatsSwapped s -> {
                n.put("type", "STATS_SWAPPED");
                n.put("effectId", s.effectId());
                n.put("side", s.side().name());
                n.set("source", source(s.source()));
                n.put("first", s.first().name());
                n.put("second", s.second().name());
                n.set("before", stats(s.before()));
                n.set("after", stats(s.after()));
            }
            case StepV3.StatConverted s -> {
                n.put("type", "STAT_CONVERTED");
                n.put("effectId", s.effectId());
                n.put("side", s.side().name());
                n.set("source", source(s.source()));
                n.put("from", s.from().name());
                n.put("to", s.to().name());
                n.put("moved", s.moved());
                n.set("before", stats(s.before()));
                n.set("after", stats(s.after()));
            }
            case StepV3.StatMultiplied s -> {
                n.put("type", "STAT_MULTIPLIED");
                n.put("effectId", s.effectId());
                n.put("side", s.side().name());
                n.set("source", source(s.source()));
                n.put("stat", s.stat().name());
                n.put("factor", s.factor().name());
                n.put("before", s.before());
                n.put("after", s.after());
            }
            case StepV3.StatStolen s -> {
                n.put("type", "STAT_STOLEN");
                n.put("effectId", s.effectId());
                n.put("from", s.from().name());
                n.put("to", s.to().name());
                n.set("source", source(s.source()));
                n.put("stat", s.stat().name());
                n.put("requested", s.requested());
                n.put("moved", s.moved());
            }
            case StepV3.StatsEqualized s -> {
                n.put("type", "STATS_EQUALIZED");
                n.put("effectId", s.effectId());
                n.set("source", source(s.source()));
                n.put("stat", s.stat().name());
                n.put("mode", s.mode().name());
                n.put("playerOneDelta", s.playerOneDelta());
                n.put("playerTwoDelta", s.playerTwoDelta());
            }
            case StepV3.CrossTransformationApplied s -> {
                n.put("type", "CROSS_TRANSFORMATION_APPLIED");
                n.put("side", s.side().name());
                n.put("stat", s.stat().name());
                n.put("before", s.before());
                n.put("after", s.after());
                n.put("capped", s.capped());
            }
            case StepV3.StanceChanged s -> {
                n.put("type", "STANCE_CHANGED");
                n.put("effectId", s.effectId());
                n.put("side", s.side().name());
                n.set("source", source(s.source()));
                n.put("from", s.from().name());
                n.put("to", s.to().name());
                n.put("random", s.random());
            }
            case StepV3.CounterBonusCancelled s -> {
                n.put("type", "COUNTER_BONUS_CANCELLED");
                n.put("effectId", s.effectId());
                n.put("side", s.side().name());
                n.set("source", source(s.source()));
            }
            case StepV3.CounterBonusChanged s -> {
                n.put("type", "COUNTER_BONUS_CHANGED");
                n.put("effectId", s.effectId());
                n.put("side", s.side().name());
                n.set("source", source(s.source()));
                n.put("amount", s.amount());
            }
            case StepV3.BasePowerCalculated s -> {
                n.put("type", "BASE_POWER_CALCULATED");
                n.put("side", s.side().name());
                n.set("finalStats", stats(s.finalStats()));
                n.put("finalStance", s.finalStance().name());
                n.put("baseTotal", s.baseTotal());
                n.put("stanceStatValue", s.stanceStatValue());
                n.put("power", s.power());
            }
            case StepV3.CounterBonusApplied s -> {
                n.put("type", "COUNTER_BONUS_APPLIED");
                n.put("side", s.side().name());
                n.put("stance", s.stance().name());
                n.put("opponentStance", s.opponentStance().name());
                n.put("reversedCycle", s.reversedCycle());
                n.put("bonus", s.bonus());
                n.put("before", s.before());
                n.put("after", s.after());
            }
            case StepV3.CounterBonusWithheld s -> {
                n.put("type", "COUNTER_BONUS_WITHHELD");
                n.put("side", s.side().name());
                n.put("stance", s.stance().name());
                n.put("opponentStance", s.opponentStance().name());
                n.put("reversedCycle", s.reversedCycle());
            }
            case StepV3.PowerModified s -> {
                n.put("type", "POWER_MODIFIED");
                n.put("effectId", s.effectId());
                n.put("side", s.side().name());
                n.set("source", source(s.source()));
                n.put("amount", s.amount());
                n.put("before", s.before());
                n.put("after", s.after());
            }
            case StepV3.FinalPower s -> {
                n.put("type", "FINAL_POWER");
                n.put("side", s.side().name());
                n.put("power", s.power());
            }
            case StepV3.TieBroken s -> {
                n.put("type", "TIE_BROKEN");
                n.put("rule", s.rule().name());
                n.put("winner", s.winner().name());
                n.put("playerOneFinalSpeed", s.playerOneFinalSpeed());
                n.put("playerTwoFinalSpeed", s.playerTwoFinalSpeed());
                putSide(n, "priorityHolder", s.priorityHolder());
            }
            case StepV3.WinnerDeclared s -> {
                n.put("type", "WINNER_DECLARED");
                n.put("winner", s.winner().name());
                n.put("winnerPower", s.winnerPower());
                n.put("loserPower", s.loserPower());
            }
            case StepV3.SuppressedMagicConsumed s -> {
                n.put("type", "SUPPRESSED_MAGIC_CONSUMED");
                n.put("side", s.side().name());
                n.set("magic", source(s.magic()));
            }
        }
        return n;
    }

    private static StepV3 step(In n) {
        String type = n.text("type");
        return switch (type) {
            case "FIGHTER_REVEALED" -> new StepV3.FighterRevealed(n.side("side"), n.text("characterId"), n.text("faction"),
                    n.stats("baseStats"), n.stance("stance"));
            case "SUPPRESSION_ACTIVATED" -> new StepV3.SuppressionActivated(n.source("suppressor"), n.integer("clauseIndex"),
                    n.optionalSide("subject"), n.enumeration("scope", EffectSpec.SuppressScope.class),
                    n.has("reach") ? n.enumeration("reach", EffectSpec.SuppressReach.class) : null);
            case "SOURCE_SUPPRESSED" -> {
                List<SourceRef> by = new ArrayList<>();
                for (In ref : n.array("by")) {
                    by.add(source(ref));
                }
                yield new StepV3.SourceSuppressed(n.source("target"), List.copyOf(by));
            }
            case "SUPPRESSION_IGNORED" -> new StepV3.SuppressionIgnored(n.source("target"), n.source("by"));
            case "EVENT_EFFECTS_REMOVED" -> new StepV3.EventEffectsRemoved(n.side("side"), n.source("event"), n.source("by"));
            case "SOURCE_AMPLIFIED" -> new StepV3.SourceAmplified(n.source("target"), n.source("by"), n.integer("amount"));
            case "CLAUSE_TRIGGERED" -> new StepV3.ClauseTriggered(n.source("source"), n.integer("clauseIndex"),
                    n.enumeration("checkpoint", Checkpoint.class), n.optionalSide("subject"));
            case "RANDOM_OUTCOME" -> new StepV3.RandomOutcome(n.source("source"),
                    n.enumeration("stage", StepV3.RandomStage.class), n.optionalSide("side"), n.integer("bound"),
                    n.integer("value"), n.text("outcome"));
            case "PROTECTION_GRANTED" -> new StepV3.ProtectionGranted(n.side("side"), n.source("source"),
                    n.integer("charges"), n.kinds("kinds"));
            case "REDIRECT_GRANTED" -> new StepV3.RedirectGranted(n.side("side"), n.source("source"), n.integer("charges"),
                    n.kinds("kinds"));
            case "STANCE_LOCK_GRANTED" -> new StepV3.StanceLockGranted(n.side("side"), n.source("source"));
            case "COUNTER_CYCLE_REVERSED" -> new StepV3.CounterCycleReversed(n.source("source"));
            case "EFFECT_NEGATED" -> new StepV3.EffectNegated(n.integer("effectId"), n.side("side"), n.source("source"),
                    n.text("kind"), n.source("protection"));
            case "STANCE_CHANGE_BLOCKED" -> new StepV3.StanceChangeBlocked(n.integer("effectId"), n.side("side"),
                    n.source("source"), n.source("lock"));
            case "EFFECT_REDIRECTED" -> new StepV3.EffectRedirected(n.integer("effectId"), n.integer("newEffectId"),
                    n.source("source"), n.text("kind"), n.side("from"), n.side("to"), n.source("redirect"));
            case "EFFECT_WITHOUT_EFFECT" -> new StepV3.EffectWithoutEffect(n.integer("effectId"), n.side("side"),
                    n.source("source"), n.text("kind"), n.text("reason"));
            case "STAT_MODIFIED" -> new StepV3.StatModified(n.integer("effectId"), n.side("side"), n.source("source"),
                    n.stat("stat"), n.integer("amount"), n.integer("before"), n.integer("after"));
            case "STAT_FLOORED" -> new StepV3.StatFloored(n.side("side"), n.stat("stat"), n.integer("summedValue"));
            case "STATS_SWAPPED" -> new StepV3.StatsSwapped(n.integer("effectId"), n.side("side"), n.source("source"),
                    n.stat("first"), n.stat("second"), n.stats("before"), n.stats("after"));
            case "STAT_CONVERTED" -> new StepV3.StatConverted(n.integer("effectId"), n.side("side"), n.source("source"),
                    n.stat("from"), n.stat("to"), n.integer("moved"), n.stats("before"), n.stats("after"));
            case "STAT_MULTIPLIED" -> new StepV3.StatMultiplied(n.integer("effectId"), n.side("side"), n.source("source"),
                    n.stat("stat"), n.enumeration("factor", EffectSpec.Factor.class), n.integer("before"),
                    n.integer("after"));
            case "STAT_STOLEN" -> new StepV3.StatStolen(n.integer("effectId"), n.side("from"), n.side("to"),
                    n.source("source"), n.stat("stat"), n.integer("requested"), n.integer("moved"));
            case "STATS_EQUALIZED" -> new StepV3.StatsEqualized(n.integer("effectId"), n.source("source"), n.stat("stat"),
                    n.enumeration("mode", EffectSpec.EqualizeMode.class), n.integer("playerOneDelta"),
                    n.integer("playerTwoDelta"));
            case "CROSS_TRANSFORMATION_APPLIED" -> new StepV3.CrossTransformationApplied(n.side("side"), n.stat("stat"),
                    n.integer("before"), n.integer("after"), n.bool("capped"));
            case "STANCE_CHANGED" -> new StepV3.StanceChanged(n.integer("effectId"), n.side("side"), n.source("source"),
                    n.stance("from"), n.stance("to"), n.bool("random"));
            case "COUNTER_BONUS_CANCELLED" -> new StepV3.CounterBonusCancelled(n.integer("effectId"), n.side("side"),
                    n.source("source"));
            case "COUNTER_BONUS_CHANGED" -> new StepV3.CounterBonusChanged(n.integer("effectId"), n.side("side"),
                    n.source("source"), n.integer("amount"));
            case "BASE_POWER_CALCULATED" -> new StepV3.BasePowerCalculated(n.side("side"), n.stats("finalStats"),
                    n.stance("finalStance"), n.integer("baseTotal"), n.integer("stanceStatValue"), n.integer("power"));
            case "COUNTER_BONUS_APPLIED" -> new StepV3.CounterBonusApplied(n.side("side"), n.stance("stance"),
                    n.stance("opponentStance"), n.bool("reversedCycle"), n.integer("bonus"), n.integer("before"),
                    n.integer("after"));
            case "COUNTER_BONUS_WITHHELD" -> new StepV3.CounterBonusWithheld(n.side("side"), n.stance("stance"),
                    n.stance("opponentStance"), n.bool("reversedCycle"));
            case "POWER_MODIFIED" -> new StepV3.PowerModified(n.integer("effectId"), n.side("side"), n.source("source"),
                    n.integer("amount"), n.integer("before"), n.integer("after"));
            case "FINAL_POWER" -> new StepV3.FinalPower(n.side("side"), n.integer("power"));
            case "TIE_BROKEN" -> new StepV3.TieBroken(n.enumeration("rule", TieBreak.class), n.side("winner"),
                    n.integer("playerOneFinalSpeed"), n.integer("playerTwoFinalSpeed"), n.optionalSide("priorityHolder"));
            case "WINNER_DECLARED" -> new StepV3.WinnerDeclared(n.side("winner"), n.integer("winnerPower"),
                    n.integer("loserPower"));
            case "SUPPRESSED_MAGIC_CONSUMED" -> new StepV3.SuppressedMagicConsumed(n.side("side"), n.source("magic"));
            default -> throw new MatchDataCorruptionException("unknown format-3 resolution step type " + type);
        };
    }

    // ---------------------------------------------------------------- values

    private static ObjectNode source(SourceRef ref) {
        ObjectNode node = NODES.objectNode();
        node.put("id", ref.id());
        node.put("name", ref.name());
        node.put("kind", ref.kind().name());
        putSide(node, "controller", ref.controller());
        return node;
    }

    private static SourceRef source(In n) {
        return new SourceRef(n.text("id"), n.text("name"), n.enumeration("kind", SourceKind.class),
                n.optionalSide("controller"));
    }

    private static ObjectNode stats(CharacterStats stats) {
        ObjectNode node = NODES.objectNode();
        node.put("attack", stats.getAttack());
        node.put("defense", stats.getDefense());
        node.put("speed", stats.getSpeed());
        return node;
    }

    private static ArrayNode kinds(Set<InterceptKind> kinds) {
        ArrayNode array = NODES.arrayNode();
        EnumSet.copyOf(kinds).forEach(kind -> array.add(kind.name()));
        return array;
    }

    private static void putSide(ObjectNode node, String field, PlayerSide side) {
        if (side != null) {
            node.put(field, side.name());
        }
    }

    private static ObjectNode header() {
        ObjectNode root = NODES.objectNode();
        root.put("formatVersion", FORMAT_VERSION_3);
        return root;
    }

    private static JsonNode parse(String json, String what) {
        try {
            return MAPPER.readTree(json);
        } catch (JacksonException e) {
            throw new MatchDataCorruptionException("stored " + what + " is not valid JSON", e);
        }
    }

    private static In document(String json, String what) {
        JsonNode node = parse(json, what);
        if (!node.isObject()) {
            throw new MatchDataCorruptionException("stored " + what + " is not a JSON object");
        }
        In root = new In(node, what);
        int version = root.integer("formatVersion");
        if (version != FORMAT_VERSION_3) {
            throw new MatchDataCorruptionException("stored " + what + " has format version " + version
                    + "; this codec reads only format " + FORMAT_VERSION_3);
        }
        return root;
    }

    /** Strict access to a stored node: a missing or mistyped value means corrupt data. */
    private record In(JsonNode json, String path) {

        boolean has(String field) {
            return json.has(field) && !json.get(field).isNull();
        }

        private JsonNode get(String field) {
            if (!has(field)) {
                throw new MatchDataCorruptionException("stored " + path + " lacks " + field);
            }
            return json.get(field);
        }

        String text(String field) {
            JsonNode value = get(field);
            if (!value.isString()) {
                throw new MatchDataCorruptionException("stored " + path + "." + field + " is not a string");
            }
            return value.stringValue();
        }

        int integer(String field) {
            JsonNode value = get(field);
            if (!value.isInt()) {
                throw new MatchDataCorruptionException("stored " + path + "." + field + " is not a whole number");
            }
            return value.intValue();
        }

        Integer optionalInteger(String field) {
            return has(field) ? integer(field) : null;
        }

        boolean bool(String field) {
            JsonNode value = get(field);
            if (!value.isBoolean()) {
                throw new MatchDataCorruptionException("stored " + path + "." + field + " is not a boolean");
            }
            return value.booleanValue();
        }

        <E extends Enum<E>> E enumeration(String field, Class<E> type) {
            String value = text(field);
            try {
                return Enum.valueOf(type, value);
            } catch (IllegalArgumentException e) {
                throw new MatchDataCorruptionException("stored " + path + "." + field + " has unknown value " + value, e);
            }
        }

        PlayerSide side(String field) {
            return enumeration(field, PlayerSide.class);
        }

        PlayerSide optionalSide(String field) {
            return has(field) ? side(field) : null;
        }

        Stance stance(String field) {
            return enumeration(field, Stance.class);
        }

        Stat stat(String field) {
            return enumeration(field, Stat.class);
        }

        In object(String field) {
            JsonNode value = get(field);
            if (!value.isObject()) {
                throw new MatchDataCorruptionException("stored " + path + "." + field + " is not an object");
            }
            return new In(value, path + "." + field);
        }

        SourceRef source(String field) {
            return ContractV3Codec.source(object(field));
        }

        CharacterStats stats(String field) {
            In stats = object(field);
            return new CharacterStats(stats.integer("attack"), stats.integer("defense"), stats.integer("speed"));
        }

        Set<InterceptKind> kinds(String field) {
            Set<InterceptKind> kinds = EnumSet.noneOf(InterceptKind.class);
            for (In kind : array(field)) {
                try {
                    kinds.add(InterceptKind.valueOf(kind.json.stringValue()));
                } catch (IllegalArgumentException | NullPointerException e) {
                    throw new MatchDataCorruptionException("stored " + kind.path + " is not a protection kind", e);
                }
            }
            return kinds;
        }

        List<In> array(String field) {
            JsonNode value = get(field);
            if (!value.isArray()) {
                throw new MatchDataCorruptionException("stored " + path + "." + field + " is not an array");
            }
            List<In> elements = new ArrayList<>();
            for (int i = 0; i < value.size(); i++) {
                elements.add(new In(value.get(i), path + "." + field + "[" + i + "]"));
            }
            return elements;
        }

        List<String> texts(String field) {
            List<String> values = new ArrayList<>();
            for (In element : array(field)) {
                if (!element.json.isString()) {
                    throw new MatchDataCorruptionException("stored " + element.path + " is not a string");
                }
                values.add(element.json.stringValue());
            }
            return values;
        }

        void requireContract() {
            if (!CONTRACT.equals(text("contract"))) {
                throw new MatchDataCorruptionException("stored " + path + " is not a contract-v3 document");
            }
        }
    }
}
