package com.arcclash.backend.match.snapshot;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.DuelResolution;
import com.arcclash.backend.game.duel.DuelRules;
import com.arcclash.backend.game.duel.DuelStep;
import com.arcclash.backend.game.duel.FighterResolution;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.effect.EffectSource;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.event.EventEffect;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.effect.PrintedEffect;
import com.arcclash.backend.game.effect.EffectTarget;
import com.arcclash.backend.game.ruleset.Ruleset;
import com.arcclash.backend.match.error.MatchDataCorruptionException;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.CharacterDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.DeckDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.EffectDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.EventDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.FighterDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.MagicDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.ResolutionDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.RulesetDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.StatsDocument;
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

/**
 * Converts pinned decks and rulesets to and from their JSONB snapshots, and writes the immutable
 * duel resolution document. Snapshots are written once at match creation and are the only source
 * of card and rule values for that match afterwards.
 *
 * <p>The codec owns its JSON mapper. Persisted formats must not change when the HTTP API's JSON
 * configuration changes. Unknown fields are ignored and missing numbers read as 0, so that
 * documents stay readable under the compatibility rules in {@link SnapshotDocuments}; the
 * {@code formatVersion} decides whether a document can be read at all.
 */
@Component
public class GameSnapshotCodec {

    /** The format version this code writes. */
    public static final int FORMAT_VERSION = 1;

    private final ObjectMapper objectMapper = JsonMapper.builder()
            .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
            .disable(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES)
            .build();

    // --- deck -----------------------------------------------------------------------------------

    public String writeDeck(Deck deck) {
        deck.characters().stream().filter(c -> !c.getAbilities().isEmpty()).findFirst().ifPresent(c -> {
            throw notPersistedYet(c.getAbilities().getFirst());
        });
        List<CharacterDocument> characters = deck.characters().stream()
                .map(c -> new CharacterDocument(c.getId(), c.getName(), c.getStats().getAttack(),
                        c.getStats().getDefense(), c.getStats().getSpeed(), c.getFactions().stream().sorted().toList()))
                .toList();
        List<MagicDocument> magic = deck.magic().stream()
                .map(m -> new MagicDocument(m.getId(), m.getName(), m.getDescription(),
                        m.getEffects().stream().map(GameSnapshotCodec::magicEffectDocument).toList()))
                .toList();
        return write(new DeckDocument(FORMAT_VERSION, characters, magic));
    }

    public Deck readDeck(String json) {
        DeckDocument document = read(json, DeckDocument.class);
        requireSupported(document.formatVersion(), "deck");
        try {
            return toDeck(document);
        } catch (RuntimeException invalid) {
            throw new MatchDataCorruptionException("stored deck snapshot is invalid", invalid);
        }
    }

    private static Deck toDeck(DeckDocument document) {
        List<CharacterDefinition> characters = document.characters().stream()
                .map(c -> new CharacterDefinition(c.id(), c.name(), new CharacterStats(c.attack(), c.defense(), c.speed()),
                        new LinkedHashSet<>(c.factions())))
                .toList();
        List<MagicCardDefinition> magic = document.magic().stream()
                .map(m -> new MagicCardDefinition(m.id(), m.name(), m.description(),
                        m.effects().stream().map(GameSnapshotCodec::magicEffect).toList()))
                .toList();
        return new Deck(characters, magic);
    }

    // --- ruleset --------------------------------------------------------------------------------

    public String writeRuleset(Ruleset ruleset) {
        if (!ruleset.synergies().isEmpty()) {
            throw notPersistedYet(ruleset.synergies());
        }
        List<EventDocument> events = ruleset.events().stream()
                .map(e -> new EventDocument(e.getId(), e.getName(), e.getDescription(),
                        e.getEffects().stream().map(GameSnapshotCodec::eventEffectDocument).toList()))
                .toList();
        return write(new RulesetDocument(FORMAT_VERSION, ruleset.version(), ruleset.duelRules().counterBonus(), events));
    }

    public Ruleset readRuleset(String json) {
        RulesetDocument document = read(json, RulesetDocument.class);
        requireSupported(document.formatVersion(), "ruleset");
        try {
            return toRuleset(document);
        } catch (RuntimeException invalid) {
            throw new MatchDataCorruptionException("stored ruleset snapshot is invalid", invalid);
        }
    }

    private static Ruleset toRuleset(RulesetDocument document) {
        List<BattlefieldEventDefinition> events = document.events().stream()
                .map(e -> new BattlefieldEventDefinition(e.id(), e.name(), e.description(),
                        e.effects().stream().map(GameSnapshotCodec::eventEffect).toList()))
                .toList();
        return new Ruleset(document.version(), new DuelRules(document.counterBonus()), events);
    }

    // --- duel resolution --------------------------------------------------------------------------

    public String writeResolution(String rulesetVersion, String eventId, DuelResolution resolution,
                                  String playerOneMagicId, String playerTwoMagicId) {
        List<Map<String, Object>> steps = resolution.steps().stream().map(GameSnapshotCodec::stepDocument).toList();
        return write(new ResolutionDocument(FORMAT_VERSION, rulesetVersion, eventId, resolution.winner().name(),
                resolution.tieBreak().name(), fighterDocument(resolution.playerOne(), playerOneMagicId),
                fighterDocument(resolution.playerTwo(), playerTwoMagicId), steps));
    }

    public ResolutionDocument readResolution(String json) {
        ResolutionDocument document = read(json, ResolutionDocument.class);
        requireSupported(document.formatVersion(), "resolution");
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

    /**
     * Phase 3 content (protection, swaps, stance changes, counter cancellation, synergies and
     * abilities) has no persisted format yet: that is pending the owner's storage decision (D10).
     * No pinned content contains it, so reaching this is a programming error, never a silent loss
     * of information.
     */
    private static IllegalStateException notPersistedYet(Object element) {
        return new IllegalStateException("no persisted format yet for " + element.getClass().getSimpleName()
                + " (pending storage decision D10)");
    }

    private static void requireSupported(int formatVersion, String document) {
        if (formatVersion != FORMAT_VERSION) {
            throw new MatchDataCorruptionException("stored " + document + " snapshot has unsupported format version "
                    + formatVersion);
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

    private static EffectDocument magicEffectDocument(PrintedEffect effect) {
        return switch (effect) {
            case PrintedEffect.StatChange change ->
                    new EffectDocument("STAT_CHANGE", change.target().name(), null, change.stat().name(), change.amount());
            case PrintedEffect.PowerChange change ->
                    new EffectDocument("POWER_CHANGE", change.target().name(), null, null, change.amount());
            case PrintedEffect.Swap swap -> throw notPersistedYet(swap);
            case PrintedEffect.Shield shield -> throw notPersistedYet(shield);
            case PrintedEffect.ForceStance force -> throw notPersistedYet(force);
            case PrintedEffect.RandomizeStance randomize -> throw notPersistedYet(randomize);
            case PrintedEffect.CancelCounterBonus cancel -> throw notPersistedYet(cancel);
        };
    }

    private static PrintedEffect magicEffect(EffectDocument document) {
        return switch (document.kind()) {
            case "STAT_CHANGE" -> new PrintedEffect.StatChange(EffectTarget.valueOf(document.target()),
                    Stat.valueOf(document.stat()), document.amount());
            case "POWER_CHANGE" -> new PrintedEffect.PowerChange(EffectTarget.valueOf(document.target()), document.amount());
            default -> throw new IllegalArgumentException("unknown magic effect kind " + document.kind());
        };
    }

    private static EffectDocument eventEffectDocument(EventEffect effect) {
        return switch (effect) {
            case EventEffect.AllFighters all ->
                    new EffectDocument("ALL_FIGHTERS", null, null, all.stat().name(), all.amount());
            case EventEffect.FactionFighters faction ->
                    new EffectDocument("FACTION", null, faction.faction(), faction.stat().name(), faction.amount());
            case EventEffect.SwapAllFighters swap -> throw notPersistedYet(swap);
        };
    }

    private static EventEffect eventEffect(EffectDocument document) {
        return switch (document.kind()) {
            case "ALL_FIGHTERS" -> new EventEffect.AllFighters(Stat.valueOf(document.stat()), document.amount());
            case "FACTION" -> new EventEffect.FactionFighters(document.faction(), Stat.valueOf(document.stat()),
                    document.amount());
            default -> throw new IllegalArgumentException("unknown event effect kind " + document.kind());
        };
    }

    private static FighterDocument fighterDocument(FighterResolution fighter, String magicId) {
        return new FighterDocument(fighter.characterId(), magicId, stats(fighter.baseStats()), stats(fighter.finalStats()),
                fighter.submittedStance().name(), fighter.finalStance().name(), fighter.baseTotal(),
                fighter.stanceStatValue(), fighter.counterBonus(), fighter.directPowerModifier(), fighter.finalPower());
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
            case DuelStep.ProtectionGranted s -> throw notPersistedYet(s);
            case DuelStep.EffectNegated s -> throw notPersistedYet(s);
            case DuelStep.StatsSwapped s -> throw notPersistedYet(s);
            case DuelStep.StanceChanged s -> throw notPersistedYet(s);
            case DuelStep.CounterBonusCancelled s -> throw notPersistedYet(s);
            case DuelStep.CounterBonusWithheld s -> throw notPersistedYet(s);
        }
        return map;
    }
}
