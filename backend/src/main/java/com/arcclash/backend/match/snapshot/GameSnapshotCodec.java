package com.arcclash.backend.match.snapshot;

import com.arcclash.backend.game.character.AbilityCondition;
import com.arcclash.backend.game.character.AbilityDefinition;
import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.DuelResolution;
import com.arcclash.backend.game.duel.DuelRules;
import com.arcclash.backend.game.duel.DuelStep;
import com.arcclash.backend.game.duel.FighterResolution;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.effect.CounterBonusCancel;
import com.arcclash.backend.game.effect.DirectPowerModifier;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.EffectSource;
import com.arcclash.backend.game.effect.EffectTarget;
import com.arcclash.backend.game.effect.ForcedStance;
import com.arcclash.backend.game.effect.PrintedEffect;
import com.arcclash.backend.game.effect.Protection;
import com.arcclash.backend.game.effect.RandomStanceChange;
import com.arcclash.backend.game.effect.StatModifier;
import com.arcclash.backend.game.effect.StatSwap;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.event.EventEffect;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.ruleset.Ruleset;
import com.arcclash.backend.game.synergy.BattleOrderSynergy;
import com.arcclash.backend.game.synergy.RosterSynergy;
import com.arcclash.backend.game.synergy.SynergyRules;
import com.arcclash.backend.match.error.MatchDataCorruptionException;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.AbilityDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.BattleOrderSynergyDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.CharacterDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.ConditionDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.DeckDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.EffectDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.EventDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.FighterDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.MagicDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.ResolutionDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.RosterSynergyDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.RulesetDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.StatsDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.TierDocument;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Converts pinned decks and rulesets to and from their JSONB snapshots, and writes the immutable
 * duel resolution document. Snapshots are written once at match creation and are the only source
 * of card and rule values for that match afterwards.
 *
 * <p><b>Format versions</b> (owner decision D10, see {@link SnapshotDocuments}). The format version
 * of every document of a match (its ruleset snapshot, both deck snapshots and every duel
 * resolution) is decided by the match's pinned ruleset alone, see {@link #formatVersionFor}:
 * prototype-1 matches write version 1, byte-identical to the documents written before Phase 3;
 * prototype-2 matches write version 2. A ruleset without an assigned version cannot be stored, and
 * content a version cannot express (for example Phase 3 effects in a prototype-1 match) is refused
 * as a programming error rather than silently written in another version. Readers accept versions
 * 1 and 2, reject version-2 content inside a version-1 document, and reject unknown versions as
 * unreadable.
 *
 * <p>The codec owns its JSON mapper. Persisted formats must not change when the HTTP API's JSON
 * configuration changes. Unknown fields are ignored and missing numbers read as 0.
 */
@Component
public class GameSnapshotCodec {

    public static final int FORMAT_VERSION_1 = 1;
    public static final int FORMAT_VERSION_2 = 2;
    /** The newest format version this code reads and writes. */
    public static final int LATEST_FORMAT_VERSION = FORMAT_VERSION_2;

    private static final Set<String> VERSION_1_STEP_TYPES = Set.of("FIGHTER_REVEALED", "STAT_MODIFIED",
            "STAT_FLOORED", "BASE_POWER_CALCULATED", "COUNTER_BONUS_APPLIED", "POWER_MODIFIED", "FINAL_POWER",
            "TIE_BROKEN", "WINNER_DECLARED");
    private static final Set<String> VERSION_2_EFFECT_KINDS =
            Set.of("SWAP", "SHIELD", "FORCE_STANCE", "RANDOMIZE_STANCE", "CANCEL_COUNTER_BONUS", "SWAP_ALL");

    private final ObjectMapper objectMapper = JsonMapper.builder()
            .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
            .disable(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES)
            .build();

    // --- format version policy ------------------------------------------------------------------

    /**
     * The stored format version of every document of a match, by its pinned ruleset (D10). Every
     * new ruleset must be assigned a version here before matches can pin it.
     */
    private static final Map<String, Integer> FORMAT_VERSION_BY_RULESET =
            Map.of("prototype-1", FORMAT_VERSION_1, "prototype-2", FORMAT_VERSION_2);

    /** The format version all documents of a match pinned to {@code ruleset} are written in. */
    public static int formatVersionFor(Ruleset ruleset) {
        Integer version = FORMAT_VERSION_BY_RULESET.get(ruleset.version());
        if (version == null) {
            throw new IllegalStateException("no stored format version is assigned to ruleset " + ruleset.version());
        }
        return version;
    }

    /** Whether the deck needs version-2 content (abilities or Phase 3 effect kinds). */
    private static boolean needsVersion2(Deck deck) {
        return deck.characters().stream().anyMatch(c -> !c.getAbilities().isEmpty())
                || deck.magic().stream().flatMap(m -> m.getEffects().stream()).anyMatch(GameSnapshotCodec::isVersion2);
    }

    /** Whether the ruleset needs version-2 content (synergies or swap events). */
    private static boolean needsVersion2(Ruleset ruleset) {
        return !ruleset.synergies().isEmpty() || ruleset.events().stream()
                .flatMap(e -> e.getEffects().stream()).anyMatch(effect -> effect instanceof EventEffect.SwapAllFighters);
    }

    /** Whether the resolution records Phase 3 steps or a cancelled counter bonus. */
    private static boolean needsVersion2(DuelResolution resolution) {
        return resolution.steps().stream().anyMatch(GameSnapshotCodec::isVersion2)
                || resolution.playerOne().counterBonusCancelled() || resolution.playerTwo().counterBonusCancelled();
    }

    /** The match's format version, after checking that it can express the content. */
    private static int versionFor(Ruleset ruleset, boolean needsVersion2, String document) {
        int version = formatVersionFor(ruleset);
        if (needsVersion2 && version < FORMAT_VERSION_2) {
            throw new IllegalStateException(document + " of a " + ruleset.version()
                    + " match contains content that format version " + version + " cannot store");
        }
        return version;
    }

    private static boolean isVersion2(PrintedEffect effect) {
        return !(effect instanceof PrintedEffect.StatChange || effect instanceof PrintedEffect.PowerChange);
    }

    private static boolean isVersion2(DuelStep step) {
        return switch (step) {
            case DuelStep.ProtectionGranted ignored -> true;
            case DuelStep.EffectNegated ignored -> true;
            case DuelStep.StatsSwapped ignored -> true;
            case DuelStep.StanceChanged ignored -> true;
            case DuelStep.CounterBonusCancelled ignored -> true;
            case DuelStep.CounterBonusWithheld ignored -> true;
            default -> false;
        };
    }

    // --- deck -----------------------------------------------------------------------------------

    /** The deck snapshot of a participant of a match pinned to {@code ruleset}. */
    public String writeDeck(Deck deck, Ruleset ruleset) {
        int version = versionFor(ruleset, needsVersion2(deck), "deck");
        List<CharacterDocument> characters = deck.characters().stream()
                .map(c -> new CharacterDocument(c.getId(), c.getName(), c.getStats().getAttack(),
                        c.getStats().getDefense(), c.getStats().getSpeed(), c.getFactions().stream().sorted().toList(),
                        version == FORMAT_VERSION_1 ? null
                                : c.getAbilities().stream().map(GameSnapshotCodec::abilityDocument).toList()))
                .toList();
        List<MagicDocument> magic = deck.magic().stream()
                .map(m -> new MagicDocument(m.getId(), m.getName(), m.getDescription(),
                        m.getEffects().stream().map(GameSnapshotCodec::printedEffectDocument).toList()))
                .toList();
        return write(new DeckDocument(version, characters, magic));
    }

    public Deck readDeck(String json) {
        DeckDocument document = read(json, DeckDocument.class);
        int version = requireSupported(document.formatVersion(), "deck");
        try {
            return toDeck(document, version);
        } catch (RuntimeException invalid) {
            throw new MatchDataCorruptionException("stored deck snapshot is invalid", invalid);
        }
    }

    private static Deck toDeck(DeckDocument document, int version) {
        List<CharacterDefinition> characters = document.characters().stream()
                .map(c -> new CharacterDefinition(c.id(), c.name(), new CharacterStats(c.attack(), c.defense(), c.speed()),
                        new LinkedHashSet<>(c.factions()), abilities(c.abilities(), version)))
                .toList();
        List<MagicCardDefinition> magic = document.magic().stream()
                .map(m -> new MagicCardDefinition(m.id(), m.name(), m.description(),
                        m.effects().stream().map(e -> printedEffect(e, version)).toList()))
                .toList();
        return new Deck(characters, magic);
    }

    private static List<AbilityDefinition> abilities(List<AbilityDocument> documents, int version) {
        if (documents == null) {
            return List.of();
        }
        requireVersion2(version, "character abilities");
        return documents.stream().map(a -> new AbilityDefinition(a.id(), a.name(), a.description(),
                condition(a.condition()), a.effects().stream().map(e -> printedEffect(e, version)).toList())).toList();
    }

    private static AbilityDocument abilityDocument(AbilityDefinition ability) {
        ConditionDocument condition = switch (ability.condition()) {
            case AbilityCondition.Always ignored -> new ConditionDocument("ALWAYS", null, null, null);
            case AbilityCondition.WhenSubmittedStance c ->
                    new ConditionDocument("WHEN_SUBMITTED_STANCE", c.stance().name(), null, null);
            case AbilityCondition.WhenEvent c -> new ConditionDocument("WHEN_EVENT", null, c.eventId(), null);
            case AbilityCondition.WhenOpponentFaction c ->
                    new ConditionDocument("WHEN_OPPONENT_FACTION", null, null, c.faction());
        };
        return new AbilityDocument(ability.id(), ability.name(), ability.description(), condition,
                ability.effects().stream().map(GameSnapshotCodec::printedEffectDocument).toList());
    }

    private static AbilityCondition condition(ConditionDocument document) {
        return switch (document.kind()) {
            case "ALWAYS" -> new AbilityCondition.Always();
            case "WHEN_SUBMITTED_STANCE" -> new AbilityCondition.WhenSubmittedStance(Stance.valueOf(document.stance()));
            case "WHEN_EVENT" -> new AbilityCondition.WhenEvent(document.eventId());
            case "WHEN_OPPONENT_FACTION" -> new AbilityCondition.WhenOpponentFaction(document.faction());
            default -> throw new IllegalArgumentException("unknown ability condition " + document.kind());
        };
    }

    // --- ruleset --------------------------------------------------------------------------------

    public String writeRuleset(Ruleset ruleset) {
        int version = versionFor(ruleset, needsVersion2(ruleset), "ruleset");
        List<EventDocument> events = ruleset.events().stream()
                .map(e -> new EventDocument(e.getId(), e.getName(), e.getDescription(),
                        e.getEffects().stream().map(GameSnapshotCodec::eventEffectDocument).toList()))
                .toList();
        SynergyRules synergies = ruleset.synergies();
        List<RosterSynergyDocument> roster = version == FORMAT_VERSION_1 ? null : synergies.rosterSynergies().stream()
                .map(s -> new RosterSynergyDocument(s.id(), s.faction(), s.tiers().stream()
                        .map(t -> new TierDocument(t.minimumCount(), t.name(),
                                t.effects().stream().map(GameSnapshotCodec::printedEffectDocument).toList()))
                        .toList()))
                .toList();
        List<BattleOrderSynergyDocument> battleOrder = version == FORMAT_VERSION_1 ? null
                : synergies.battleOrderSynergies().stream()
                .map(s -> new BattleOrderSynergyDocument(s.id(), s.name(), s.fromFaction(), s.toFaction(),
                        s.effects().stream().map(GameSnapshotCodec::printedEffectDocument).toList()))
                .toList();
        return write(new RulesetDocument(version, ruleset.version(), ruleset.duelRules().counterBonus(), events,
                roster, battleOrder));
    }

    public Ruleset readRuleset(String json) {
        RulesetDocument document = read(json, RulesetDocument.class);
        int version = requireSupported(document.formatVersion(), "ruleset");
        try {
            return toRuleset(document, version);
        } catch (RuntimeException invalid) {
            throw new MatchDataCorruptionException("stored ruleset snapshot is invalid", invalid);
        }
    }

    private static Ruleset toRuleset(RulesetDocument document, int version) {
        List<BattlefieldEventDefinition> events = document.events().stream()
                .map(e -> new BattlefieldEventDefinition(e.id(), e.name(), e.description(),
                        e.effects().stream().map(effect -> eventEffect(effect, version)).toList()))
                .toList();
        if (document.rosterSynergies() == null && document.battleOrderSynergies() == null) {
            return new Ruleset(document.version(), new DuelRules(document.counterBonus()), events);
        }
        requireVersion2(version, "synergies");
        List<RosterSynergy> roster = document.rosterSynergies() == null ? List.of() : document.rosterSynergies().stream()
                .map(s -> new RosterSynergy(s.id(), s.faction(), s.tiers().stream()
                        .map(t -> new RosterSynergy.Tier(t.minimumCount(), t.name(),
                                t.effects().stream().map(e -> printedEffect(e, version)).toList()))
                        .toList()))
                .toList();
        List<BattleOrderSynergy> battleOrder = document.battleOrderSynergies() == null ? List.of()
                : document.battleOrderSynergies().stream()
                .map(s -> new BattleOrderSynergy(s.id(), s.name(), s.fromFaction(), s.toFaction(),
                        s.effects().stream().map(e -> printedEffect(e, version)).toList()))
                .toList();
        return new Ruleset(document.version(), new DuelRules(document.counterBonus()), events,
                new SynergyRules(roster, battleOrder));
    }

    // --- duel resolution --------------------------------------------------------------------------

    /** The immutable resolution document of a duel of a match pinned to {@code ruleset}. */
    public String writeResolution(Ruleset ruleset, String eventId, DuelResolution resolution,
                                  String playerOneMagicId, String playerTwoMagicId) {
        int version = versionFor(ruleset, needsVersion2(resolution), "resolution");
        List<Map<String, Object>> steps = resolution.steps().stream().map(GameSnapshotCodec::stepDocument).toList();
        return write(new ResolutionDocument(version, ruleset.version(), eventId, resolution.winner().name(),
                resolution.tieBreak().name(), fighterDocument(resolution.playerOne(), playerOneMagicId, version),
                fighterDocument(resolution.playerTwo(), playerTwoMagicId, version), steps));
    }

    public ResolutionDocument readResolution(String json) {
        ResolutionDocument document = read(json, ResolutionDocument.class);
        int version = requireSupported(document.formatVersion(), "resolution");
        if (version == FORMAT_VERSION_1 && (document.playerOne().counterBonusCancelled() != null
                || document.playerTwo().counterBonusCancelled() != null
                || document.steps().stream().anyMatch(step -> !VERSION_1_STEP_TYPES.contains(step.get("type"))))) {
            throw new MatchDataCorruptionException("stored resolution has version-2 content in a version-1 document");
        }
        return document;
    }

    public JsonNode readTree(String json) {
        try {
            return objectMapper.readTree(json);
        } catch (JacksonException e) {
            throw new MatchDataCorruptionException("stored JSON document cannot be read", e);
        }
    }

    // --- helpers ------------------------------------------------------------------------------

    private static int requireSupported(int formatVersion, String document) {
        if (formatVersion != FORMAT_VERSION_1 && formatVersion != FORMAT_VERSION_2) {
            throw new MatchDataCorruptionException("stored " + document + " snapshot has unsupported format version "
                    + formatVersion);
        }
        return formatVersion;
    }

    private static void requireVersion2(int version, String content) {
        if (version < FORMAT_VERSION_2) {
            throw new IllegalArgumentException(content + " need format version 2");
        }
    }

    private String write(Object document) {
        try {
            return objectMapper.writeValueAsString(document);
        } catch (JacksonException e) {
            throw new IllegalStateException("snapshot could not be serialized", e);
        }
    }

    private <T> T read(String json, Class<T> type) {
        try {
            return objectMapper.readValue(json, type);
        } catch (JacksonException e) {
            throw new MatchDataCorruptionException("stored snapshot cannot be read as " + type.getSimpleName(), e);
        }
    }

    private static EffectDocument printedEffectDocument(PrintedEffect effect) {
        return switch (effect) {
            case PrintedEffect.StatChange change ->
                    new EffectDocument("STAT_CHANGE", change.target().name(), null, change.stat().name(), change.amount());
            case PrintedEffect.PowerChange change ->
                    new EffectDocument("POWER_CHANGE", change.target().name(), null, null, change.amount());
            case PrintedEffect.Swap swap -> new EffectDocument("SWAP", swap.target().name(), null, swap.first().name(), 0,
                    swap.second().name(), null);
            case PrintedEffect.Shield ignored -> new EffectDocument("SHIELD", EffectTarget.SELF.name(), null, null, 0);
            case PrintedEffect.ForceStance force -> new EffectDocument("FORCE_STANCE", force.target().name(), null,
                    null, 0, null, force.stance().name());
            case PrintedEffect.RandomizeStance randomize ->
                    new EffectDocument("RANDOMIZE_STANCE", randomize.target().name(), null, null, 0);
            case PrintedEffect.CancelCounterBonus cancel ->
                    new EffectDocument("CANCEL_COUNTER_BONUS", cancel.target().name(), null, null, 0);
        };
    }

    private static PrintedEffect printedEffect(EffectDocument document, int version) {
        if (VERSION_2_EFFECT_KINDS.contains(document.kind())) {
            requireVersion2(version, "effect kind " + document.kind());
        }
        return switch (document.kind()) {
            case "STAT_CHANGE" -> new PrintedEffect.StatChange(EffectTarget.valueOf(document.target()),
                    Stat.valueOf(document.stat()), document.amount());
            case "POWER_CHANGE" -> new PrintedEffect.PowerChange(EffectTarget.valueOf(document.target()), document.amount());
            case "SWAP" -> new PrintedEffect.Swap(EffectTarget.valueOf(document.target()), Stat.valueOf(document.stat()),
                    Stat.valueOf(document.secondStat()));
            case "SHIELD" -> new PrintedEffect.Shield();
            case "FORCE_STANCE" -> new PrintedEffect.ForceStance(EffectTarget.valueOf(document.target()),
                    Stance.valueOf(document.stance()));
            case "RANDOMIZE_STANCE" -> new PrintedEffect.RandomizeStance(EffectTarget.valueOf(document.target()));
            case "CANCEL_COUNTER_BONUS" -> new PrintedEffect.CancelCounterBonus(EffectTarget.valueOf(document.target()));
            default -> throw new IllegalArgumentException("unknown printed effect kind " + document.kind());
        };
    }

    private static EffectDocument eventEffectDocument(EventEffect effect) {
        return switch (effect) {
            case EventEffect.AllFighters all ->
                    new EffectDocument("ALL_FIGHTERS", null, null, all.stat().name(), all.amount());
            case EventEffect.FactionFighters faction ->
                    new EffectDocument("FACTION", null, faction.faction(), faction.stat().name(), faction.amount());
            case EventEffect.SwapAllFighters swap ->
                    new EffectDocument("SWAP_ALL", null, null, swap.first().name(), 0, swap.second().name(), null);
        };
    }

    private static EventEffect eventEffect(EffectDocument document, int version) {
        if (VERSION_2_EFFECT_KINDS.contains(document.kind())) {
            requireVersion2(version, "effect kind " + document.kind());
        }
        return switch (document.kind()) {
            case "ALL_FIGHTERS" -> new EventEffect.AllFighters(Stat.valueOf(document.stat()), document.amount());
            case "FACTION" -> new EventEffect.FactionFighters(document.faction(), Stat.valueOf(document.stat()),
                    document.amount());
            case "SWAP_ALL" -> new EventEffect.SwapAllFighters(Stat.valueOf(document.stat()),
                    Stat.valueOf(document.secondStat()));
            default -> throw new IllegalArgumentException("unknown event effect kind " + document.kind());
        };
    }

    private static FighterDocument fighterDocument(FighterResolution fighter, String magicId, int version) {
        return new FighterDocument(fighter.characterId(), magicId, stats(fighter.baseStats()), stats(fighter.finalStats()),
                fighter.submittedStance().name(), fighter.finalStance().name(), fighter.baseTotal(),
                fighter.stanceStatValue(), fighter.counterBonus(), fighter.directPowerModifier(), fighter.finalPower(),
                version == FORMAT_VERSION_1 ? null : fighter.counterBonusCancelled());
    }

    private static StatsDocument stats(CharacterStats stats) {
        return new StatsDocument(stats.getAttack(), stats.getDefense(), stats.getSpeed());
    }

    private static Map<String, Object> source(EffectSource source) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("type", source.type().name());
        map.put("id", source.id());
        map.put("name", source.name());
        map.put("controller", source.controller() == null ? null : source.controller().name());
        return map;
    }

    /** A negated duel effect, as recorded in an {@code EFFECT_NEGATED} step (version 2). */
    private static Map<String, Object> duelEffect(DuelEffect effect) {
        Map<String, Object> map = new LinkedHashMap<>();
        switch (effect) {
            case StatModifier e -> {
                map.put("kind", "STAT_MODIFIER");
                map.put("stat", e.stat().name());
                map.put("amount", e.amount());
            }
            case DirectPowerModifier e -> {
                map.put("kind", "DIRECT_POWER_MODIFIER");
                map.put("amount", e.amount());
            }
            case StatSwap e -> {
                map.put("kind", "STAT_SWAP");
                map.put("first", e.first().name());
                map.put("second", e.second().name());
            }
            case ForcedStance e -> {
                map.put("kind", "FORCED_STANCE");
                map.put("stance", e.stance().name());
            }
            case RandomStanceChange ignored -> map.put("kind", "RANDOM_STANCE_CHANGE");
            case CounterBonusCancel ignored -> map.put("kind", "COUNTER_BONUS_CANCEL");
            case Protection ignored -> map.put("kind", "PROTECTION");
        }
        map.put("target", effect.target().name());
        map.put("source", source(effect.source()));
        return map;
    }

    /** One explanation step as a typed JSON object; the {@code type} names the step kind. */
    static Map<String, Object> stepDocument(DuelStep step) {
        Map<String, Object> map = new LinkedHashMap<>();
        switch (step) {
            case DuelStep.FighterRevealed s -> {
                map.put("type", "FIGHTER_REVEALED");
                map.put("side", s.side().name());
                map.put("characterId", s.characterId());
                map.put("baseStats", stats(s.baseStats()));
                map.put("stance", s.stance().name());
            }
            case DuelStep.ProtectionGranted s -> {
                map.put("type", "PROTECTION_GRANTED");
                map.put("side", s.side().name());
                map.put("source", source(s.source()));
            }
            case DuelStep.EffectNegated s -> {
                map.put("type", "EFFECT_NEGATED");
                map.put("side", s.side().name());
                map.put("protection", source(s.protection()));
                map.put("negated", duelEffect(s.negated()));
                map.put("reason", s.reason().name());
            }
            case DuelStep.StatModified s -> {
                map.put("type", "STAT_MODIFIED");
                map.put("side", s.side().name());
                map.put("source", source(s.source()));
                map.put("stat", s.stat().name());
                map.put("amount", s.amount());
                map.put("before", s.before());
                map.put("after", s.after());
            }
            case DuelStep.StatFloored s -> {
                map.put("type", "STAT_FLOORED");
                map.put("side", s.side().name());
                map.put("stat", s.stat().name());
                map.put("summedValue", s.summedValue());
                map.put("after", 0);
            }
            case DuelStep.StatsSwapped s -> {
                map.put("type", "STATS_SWAPPED");
                map.put("side", s.side().name());
                map.put("source", source(s.source()));
                map.put("first", s.first().name());
                map.put("second", s.second().name());
                map.put("before", stats(s.before()));
                map.put("after", stats(s.after()));
            }
            case DuelStep.StanceChanged s -> {
                map.put("type", "STANCE_CHANGED");
                map.put("side", s.side().name());
                map.put("source", source(s.source()));
                map.put("from", s.from().name());
                map.put("to", s.to().name());
                map.put("random", s.random()); // the actual random outcome is persisted here
            }
            case DuelStep.CounterBonusCancelled s -> {
                map.put("type", "COUNTER_BONUS_CANCELLED");
                map.put("side", s.side().name());
                map.put("source", source(s.source()));
            }
            case DuelStep.BasePowerCalculated s -> {
                map.put("type", "BASE_POWER_CALCULATED");
                map.put("side", s.side().name());
                map.put("finalStats", stats(s.finalStats()));
                map.put("finalStance", s.finalStance().name());
                map.put("baseTotal", s.baseTotal());
                map.put("stanceStatValue", s.stanceStatValue());
                map.put("power", s.power());
            }
            case DuelStep.CounterBonusApplied s -> {
                map.put("type", "COUNTER_BONUS_APPLIED");
                map.put("side", s.side().name());
                map.put("stance", s.stance().name());
                map.put("opponentStance", s.opponentStance().name());
                map.put("bonus", s.bonus());
                map.put("before", s.before());
                map.put("after", s.after());
            }
            case DuelStep.CounterBonusWithheld s -> {
                map.put("type", "COUNTER_BONUS_WITHHELD");
                map.put("side", s.side().name());
                map.put("stance", s.stance().name());
                map.put("opponentStance", s.opponentStance().name());
                map.put("bonus", s.bonus());
            }
            case DuelStep.PowerModified s -> {
                map.put("type", "POWER_MODIFIED");
                map.put("side", s.side().name());
                map.put("source", source(s.source()));
                map.put("amount", s.amount());
                map.put("before", s.before());
                map.put("after", s.after());
            }
            case DuelStep.FinalPower s -> {
                map.put("type", "FINAL_POWER");
                map.put("side", s.side().name());
                map.put("power", s.power());
            }
            case DuelStep.TieBroken s -> {
                map.put("type", "TIE_BROKEN");
                map.put("rule", s.rule().name());
                map.put("winner", s.winner().name());
                map.put("playerOneFinalSpeed", s.playerOneFinalSpeed());
                map.put("playerTwoFinalSpeed", s.playerTwoFinalSpeed());
                map.put("priorityHolder", s.priorityHolder().name());
            }
            case DuelStep.WinnerDeclared s -> {
                map.put("type", "WINNER_DECLARED");
                map.put("winner", s.winner().name());
                map.put("winnerPower", s.winnerPower());
                map.put("loserPower", s.loserPower());
            }
        }
        return map;
    }
}
