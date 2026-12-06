package com.arcclash.backend.match.snapshot;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Map;

/**
 * Stable JSON documents stored in JSONB columns. They are deliberately separate from the domain
 * types so that domain refactorings never silently change persisted formats.
 *
 * <p><b>Compatibility rules.</b> Stored documents are read for the whole life of a match, possibly
 * by later code versions. Each top-level document carries a {@code formatVersion}.
 * <ul>
 *     <li>Adding an optional field that older matches may lack is compatible: readers must treat a
 *         missing field ({@code null}, or 0 for numbers) as "absent", with the meaning the rules
 *         had when the document was written (for example "no abilities").</li>
 *     <li>Renaming or removing a field, or changing what an existing value means, requires a new
 *         format version and a reader that still understands every older version.</li>
 *     <li>A document with a newer format version than the code knows is rejected as unreadable
 *         rather than guessed at.</li>
 * </ul>
 *
 * <p><b>Versions.</b> Version 1 (Phase 2) knows additive stat and direct power effects. Version 2
 * (Phase 3, owner decision D10) adds character abilities, synergies, the effect kinds
 * {@code SWAP}, {@code SHIELD}, {@code FORCE_STANCE}, {@code RANDOMIZE_STANCE},
 * {@code CANCEL_COUNTER_BONUS} and {@code SWAP_ALL}, the resolution steps of the phased engine,
 * and {@code counterBonusCancelled}. Fields added in version 2 are written only in version-2
 * documents ({@code null} fields are omitted), so version-1 documents stay byte-identical. A
 * version-1 document that contains version-2 content is rejected as corrupt.
 * {@code GameSnapshotCodecTest} decodes committed fixtures of every supported version.
 *
 * <p>Version 3 (contract v3, ADR-0006 and ADR-0007) is written and read only by
 * {@link ContractV3Codec}, which rejects versions 1 and 2 as this codec rejects version 3; its
 * fixtures are decoded by {@code ContractV3CodecTest}.
 */
public final class SnapshotDocuments {

    private SnapshotDocuments() {
    }

    public record DeckDocument(int formatVersion, List<CharacterDocument> characters, List<MagicDocument> magic) {
    }

    /** @param abilities version 2 only (an empty list when the character has none) */
    public record CharacterDocument(String id, String name, int attack, int defense, int speed, List<String> factions,
                                    @JsonInclude(JsonInclude.Include.NON_NULL) List<AbilityDocument> abilities) {
    }

    /** Version 2. */
    public record AbilityDocument(String id, String name, String description, ConditionDocument condition,
                                  List<EffectDocument> effects) {
    }

    /**
     * Version 2.
     *
     * @param kind {@code ALWAYS}, {@code WHEN_SUBMITTED_STANCE}, {@code WHEN_EVENT} or
     *             {@code WHEN_OPPONENT_FACTION}
     */
    public record ConditionDocument(String kind,
                                    @JsonInclude(JsonInclude.Include.NON_NULL) String stance,
                                    @JsonInclude(JsonInclude.Include.NON_NULL) String eventId,
                                    @JsonInclude(JsonInclude.Include.NON_NULL) String faction) {
    }

    public record MagicDocument(String id, String name, String description, List<EffectDocument> effects) {
    }

    /**
     * One printed effect.
     *
     * @param kind       version 1: {@code STAT_CHANGE} or {@code POWER_CHANGE} (owner-relative),
     *                   {@code ALL_FIGHTERS} or {@code FACTION} (events); version 2 adds
     *                   {@code SWAP}, {@code SHIELD}, {@code FORCE_STANCE},
     *                   {@code RANDOMIZE_STANCE}, {@code CANCEL_COUNTER_BONUS} and {@code SWAP_ALL}
     * @param target     {@code SELF}/{@code OPPONENT} for owner-relative effects, {@code null} for events
     * @param faction    faction for {@code FACTION} event effects, otherwise {@code null}
     * @param stat       affected stat (the first stat of a swap), {@code null} otherwise
     * @param secondStat version 2: the second stat of a swap
     * @param stance     version 2: the stance of {@code FORCE_STANCE}
     */
    public record EffectDocument(String kind, String target, String faction, String stat, int amount,
                                 @JsonInclude(JsonInclude.Include.NON_NULL) String secondStat,
                                 @JsonInclude(JsonInclude.Include.NON_NULL) String stance) {

        /** A version-1 effect (no version-2 fields). */
        public EffectDocument(String kind, String target, String faction, String stat, int amount) {
            this(kind, target, faction, stat, amount, null, null);
        }
    }

    /**
     * @param rosterSynergies      version 2 only
     * @param battleOrderSynergies version 2 only
     */
    public record RulesetDocument(int formatVersion, String version, int counterBonus, List<EventDocument> events,
                                  @JsonInclude(JsonInclude.Include.NON_NULL) List<RosterSynergyDocument> rosterSynergies,
                                  @JsonInclude(JsonInclude.Include.NON_NULL) List<BattleOrderSynergyDocument> battleOrderSynergies) {
    }

    public record EventDocument(String id, String name, String description, List<EffectDocument> effects) {
    }

    /** Version 2. */
    public record RosterSynergyDocument(String id, String faction, List<TierDocument> tiers) {
    }

    /** Version 2. */
    public record TierDocument(int minimumCount, String name, List<EffectDocument> effects) {
    }

    /** Version 2. */
    public record BattleOrderSynergyDocument(String id, String name, String fromFaction, String toFaction,
                                             List<EffectDocument> effects) {
    }

    /**
     * Immutable resolution of one duel: final numbers for both fighters and the ordered steps.
     * Written once; historical results are always shown as stored, never recalculated.
     */
    public record ResolutionDocument(int formatVersion, String rulesetVersion, String eventId, String winner,
                                     String tieBreak,
                                     FighterDocument playerOne, FighterDocument playerTwo,
                                     List<Map<String, Object>> steps) {
    }

    /** @param counterBonusCancelled version 2 only */
    public record FighterDocument(String characterId, String magicId, StatsDocument baseStats, StatsDocument finalStats,
                                  String submittedStance, String finalStance, int baseTotal, int stanceStatValue,
                                  int counterBonus, int directPowerModifier, int finalPower,
                                  @JsonInclude(JsonInclude.Include.NON_NULL) Boolean counterBonusCancelled) {
    }

    public record StatsDocument(int attack, int defense, int speed) {
    }
}
