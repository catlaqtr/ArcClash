package com.arcclash.backend.match.snapshot;

import java.util.List;
import java.util.Map;

/**
 * Stable JSON documents stored in JSONB columns. They are deliberately separate from the domain
 * types so that domain refactorings never silently change persisted formats.
 */
public final class SnapshotDocuments {

    private SnapshotDocuments() {
    }

    public record DeckDocument(List<CharacterDocument> characters, List<MagicDocument> magic) {
    }

    public record CharacterDocument(String id, String name, int attack, int defense, int speed, List<String> factions) {
    }

    public record MagicDocument(String id, String name, String description, List<EffectDocument> effects) {
    }

    /**
     * One printed effect.
     *
     * @param kind    {@code STAT_CHANGE} or {@code POWER_CHANGE} (magic); {@code ALL_FIGHTERS} or
     *                {@code FACTION} (events)
     * @param target  {@code SELF}/{@code OPPONENT} for magic, {@code null} for events
     * @param faction faction for {@code FACTION} event effects, otherwise {@code null}
     * @param stat    affected stat, {@code null} for power changes
     */
    public record EffectDocument(String kind, String target, String faction, String stat, int amount) {
    }

    public record RulesetDocument(String version, int counterBonus, List<EventDocument> events) {
    }

    public record EventDocument(String id, String name, String description, List<EffectDocument> effects) {
    }

    /** Immutable resolution of one duel: final numbers for both fighters and the ordered steps. */
    public record ResolutionDocument(String rulesetVersion, String eventId, String winner, String tieBreak,
                                     FighterDocument playerOne, FighterDocument playerTwo,
                                     List<Map<String, Object>> steps) {
    }

    public record FighterDocument(String characterId, String magicId, StatsDocument baseStats, StatsDocument finalStats,
                                  String submittedStance, String finalStance, int baseTotal, int stanceStatValue,
                                  int counterBonus, int directPowerModifier, int finalPower) {
    }

    public record StatsDocument(int attack, int defense, int speed) {
    }
}
