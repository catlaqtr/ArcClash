package com.arcclash.backend.match.view;

import com.arcclash.backend.content.ContentView.BattleOrderSynergyView;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.arcclash.backend.content.ContentView.EffectView;
import com.arcclash.backend.content.ContentView.TierView;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.TieBreak;
import com.arcclash.backend.game.effect.SourceType;
import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.match.model.MatchStatus;
import tools.jackson.databind.JsonNode;

import java.util.List;
import java.util.UUID;

/**
 * The match as one participant may see it. Privacy is structural: no field can carry the
 * opponent's draft offers or picks, unplayed roster, magic selection or unrevealed submission.
 * The opponent section and duel results contain only information revealed by resolved duels.
 *
 * @param you         the caller's seat
 * @param awaiting    what the server waits for from the caller
 * @param duelNumber  current or most recent duel of the current set, {@code null} before duel 1
 * @param draft       the caller's current draft offer, only while drafting
 * @param roster      the caller's own roster for the current set
 * @param magic       the caller's own magic (the deck is listed only during magic selection)
 * @param yourSynergies synergy information computed from the caller's own roster and own previous
 *                    fighter only (owner decision B4)
 * @param eventChoice options offered to the caller, only while the caller must choose
 * @param duels       revealed results of every resolved duel, oldest first
 * @param sets        E8: every set started so far, in order: its duel score and its winner once
 *                    decided (a Quick Duel has one, a Championship two or three)
 * @param winner      match winner once complete
 * @param version     increases on every change; useful to detect stale views
 * @param contract    resolution contract of the pinned ruleset: {@code V2} or {@code V3}
 * @param development played with local development content (never counted in statistics)
 * @param rulesetHash content hash of the pinned ruleset document (contract v3), else {@code null}
 * @param arena     E9: the Draft Arena run and encounter number when this match is an arena encounter,
 *                  otherwise {@code null}
 * @param synergyPreview contract v3: the caller's own synergy preview, from the caller's own roster
 *                    and own history only; {@code null} for contract v2 (see {@code yourSynergies})
 * @param magicChecks contract v3, while the caller must submit: for each own unused magic card, own
 *                    remaining fighter and stance, whether the submission rules would refuse it
 */
public record MatchView(
        UUID matchId,
        MatchMode mode,
        MatchStatus status,
        PlayerSide you,
        String rulesetVersion,
        int setNumber,
        Integer duelNumber,
        AwaitingAction awaiting,
        ScoreView score,
        PlayerSide priorityHolder,
        EventView activeEvent,
        DraftView draft,
        List<RosterEntryView> roster,
        MagicView magic,
        YourSynergiesView yourSynergies,
        List<EventView> eventChoice,
        OpponentView opponent,
        List<DuelResultView> duels,
        List<SetResultView> sets,
        ArenaLinkView arena,
        PlayerSide winner,
        long version,
        String contract,
        boolean development,
        @JsonInclude(JsonInclude.Include.NON_NULL) String rulesetHash,
        @JsonInclude(JsonInclude.Include.NON_NULL) SynergyPreviewView synergyPreview,
        @JsonInclude(JsonInclude.Include.NON_EMPTY) List<MagicCheckView> magicChecks
) {

    /** E9: the Draft Arena run this match is an encounter of (the viewer's own run). */
    public record ArenaLinkView(UUID runId, int encounterNumber) {
    }

    public enum AwaitingAction {
        YOUR_DRAFT_PICK, YOUR_MAGIC_SELECTION, YOUR_EVENT_CHOICE, YOUR_DUEL_SUBMISSION, NOTHING
    }

    /** E8: one set of the match from the caller's side; {@code winner} is {@code null} while it is played. */
    public record SetResultView(int setNumber, int yourDuelWins, int opponentDuelWins, PlayerSide winner) {
    }

    public record ScoreView(int yourDuelWins, int opponentDuelWins, int yourSetWins, int opponentSetWins) {
    }

    /** @param ability contract v3: the character's ability (name and generated rules text), else {@code null} */
    public record CardView(String id, String name, List<String> factions, int attack, int defense, int speed,
                           @JsonInclude(JsonInclude.Include.NON_NULL) AbilityView ability) {
        public CardView(String id, String name, List<String> factions, int attack, int defense, int speed) {
            this(id, name, factions, attack, defense, speed, null);
        }
    }

    public record AbilityView(String name, String rulesText) {
    }

    /**
     * @param faction        contract v3: faction magic only fighters of this faction may use, else {@code null}
     * @param unsuppressible contract v3: the card cannot be suppressed
     */
    public record MagicCardView(String id, String name, String description,
                                @JsonInclude(JsonInclude.Include.NON_NULL) String faction,
                                @JsonInclude(JsonInclude.Include.NON_NULL) Boolean unsuppressible) {
        public MagicCardView(String id, String name, String description) {
            this(id, name, description, null, null);
        }
    }

    public record EventView(String id, String name, String description) {
    }

    public record DraftView(int pickNumber, List<CardView> currentOffer) {
    }

    public record RosterEntryView(CardView character, boolean played) {
    }

    public record MagicEntryView(MagicCardView card, boolean used) {
    }

    /** @param deck the caller's 8 magic cards, listed only while selecting */
    public record MagicView(List<MagicCardView> deck, List<MagicEntryView> selected) {
    }

    /**
     * The caller's own synergies, computed by the server with the match's pinned synergy rules
     * from the caller's own drafted roster and own previous fighter. Never contains opponent data.
     *
     * @param roster            every roster synergy of the pinned ruleset with the caller's progress this set
     * @param previousFighterId the caller's fighter from the latest resolved duel of this set, or
     *                          {@code null} before the caller's first duel of the set
     * @param battleOrder       battle-order synergies the previous fighter triggers: each applies when
     *                          the next fighter belongs to its {@code toFaction}
     * @param fighters          once the roster is complete and the match is not over: each unplayed
     *                          fighter with the synergies that would apply if it were committed in the
     *                          next duel (the same rules the Duel Engine uses)
     */
    public record YourSynergiesView(List<RosterSynergyProgressView> roster, String previousFighterId,
                                    List<BattleOrderSynergyView> battleOrder, List<FighterSynergiesView> fighters) {
    }

    /**
     * @param count      drafted fighters of the faction this set (consumed ones included)
     * @param activeTier the highest tier reached (the only one that applies), or {@code null}
     * @param nextTier   the lowest tier not yet reached, or {@code null}
     */
    public record RosterSynergyProgressView(String id, String faction, int count, TierView activeTier,
                                            TierView nextTier) {
    }

    public record FighterSynergiesView(String characterId, List<AppliedSynergyView> synergies) {
    }

    /** @param name the synergy or tier name, as it would appear in the duel log */
    public record AppliedSynergyView(SourceType type, String id, String name, List<EffectView> effects) {
    }

    /**
     * @param ready              true when the opponent has committed for the current duel (readiness only)
     * @param fightersRemaining  fighters the opponent has not yet revealed this set
     * @param revealedFighters   fighters the opponent played in resolved duels this set
     * @param revealedMagic      magic the opponent committed in resolved duels this set
     */
    /** @param cpu E7: the CPU opponent's configuration (only for ladder CPUs; absent otherwise) */
    public record OpponentView(PlayerSide seat, String kind, boolean ready, int fightersRemaining,
                               List<CardView> revealedFighters, List<MagicCardView> revealedMagic,
                               @JsonInclude(JsonInclude.Include.NON_NULL) CpuOpponentView cpu) {
        public OpponentView(PlayerSide seat, String kind, boolean ready, int fightersRemaining,
                            List<CardView> revealedFighters, List<MagicCardView> revealedMagic) {
            this(seat, kind, ready, fightersRemaining, revealedFighters, revealedMagic, null);
        }
    }

    /**
     * E7: what the player chose (or, after the match, what was drawn at random). Never the CPU's
     * roster, magic or pending choice. A personality or deck the player asked to randomize stays
     * {@code null} until the match is complete.
     */
    public record CpuOpponentView(String strategy, String difficulty, String personality, boolean personalityRandomized,
                                  CpuDeckSummaryView deck, boolean deckRandomized) {
    }

    /** A CPU deck's public description (its card list is never sent). */
    public record CpuDeckSummaryView(String id, String name, String archetype, List<String> primaryFactions) {
    }

    public record StatsView(int attack, int defense, int speed) {
    }

    /**
     * @param stance      the stance the player submitted
     * @param finalStance the stance used for scoring, after stance-changing effects (equal to
     *                    {@code stance} unless an effect changed it)
     */
    public record DuelSideView(CardView fighter, Stance stance, Stance finalStance, MagicCardView magic,
                               StatsView finalStats, int finalPower, int counterBonus, int directPowerModifier) {
    }

    /**
     * @param steps    the ordered explanation log stored at resolution, in the step vocabulary of
     *                 {@code contract} (docs/api.md)
     * @param contract {@code V3}; omitted for contract v2, so v2 results keep their shape
     */
    public record DuelResultView(int setNumber, int duelNumber, EventView event, PlayerSide winner, TieBreak tieBreak,
                                 DuelSideView playerOne, DuelSideView playerTwo, JsonNode steps,
                                 @JsonInclude(JsonInclude.Include.NON_NULL) String contract) {
    }

    // --- contract v3 (E4) -----------------------------------------------------------------------

    /**
     * One synergy of the pinned ruleset as the preview shows it.
     *
     * @param structure {@code FACTION_TIER}, {@code PARTNERSHIP}, {@code PAIR} or {@code CHAIN}
     * @param factions  the factions the structure names, in its order
     * @param tier      tiers only: {@code I}, {@code II} or {@code III}
     * @param beneficiary partnership sides only: the faction that gets this side's effects
     * @param rulesText when it is selected and what it does (generated from the structure)
     */
    public record SynergyInfoView(String id, String name, String kind, String structure, List<String> factions,
                                  String tier, String beneficiary, String rulesText) {
    }

    /**
     * @param count         drafted fighters of the faction this set (played ones included)
     * @param activeTier    the one tier reached ({@code I}, {@code II}, {@code III}) or {@code null}
     * @param nextTierAt    the drafted count of the next tier, or {@code null}
     * @param activeSynergy the ruleset's synergy for the reached tier, if it has one
     */
    public record FactionTierView(String faction, int count, String activeTier, Integer nextTierAt,
                                  SynergyInfoView activeSynergy) {
    }

    /**
     * A partnership side of the ruleset that involves a faction of the caller's roster.
     *
     * @param counts drafted fighters of each of the two factions, in {@code synergy.factions} order
     * @param active the roster holds at least two of each: the side applies to its beneficiary's fighters
     */
    public record PartnershipOptionView(SynergyInfoView synergy, List<Integer> counts, boolean active) {
    }

    /**
     * What one remaining own fighter would get if committed in the next duel (the synergy rules the
     * server resolves with), before conditions, suppression or amplification of that duel.
     */
    public record FighterPreviewView(String characterId, SynergyInfoView tier, SynergyInfoView partnership,
                                     SynergyInfoView battleOrder, SynergyInfoView replacedPair) {
    }

    /**
     * A pair or chain still reachable this set with the caller's remaining fighters.
     *
     * @param matched      how many of its factions the caller's latest duels of this set already
     *                     played, in order (0, 1 or 2)
     * @param replacesPair chains only: the pair it replaces when it applies, if the ruleset has it
     */
    public record BattleOrderOptionView(SynergyInfoView synergy, int matched, SynergyInfoView replacesPair) {
    }

    /**
     * The caller's own synergy preview (expansion specification 9.4 and 10). Built only from the
     * caller's own drafted roster, own history and own remaining fighters; the opponent's synergies
     * appear only in resolved duels, where they applied.
     */
    public record SynergyPreviewView(List<FactionTierView> factions, List<SynergyInfoView> rosterSynergies,
                                     List<PartnershipOptionView> partnerships, List<String> previousFactions,
                                     List<FighterPreviewView> nextDuel, List<BattleOrderOptionView> battleOrder) {
    }

    /**
     * @param refusal the rule violation code the server would answer with
     *                ({@code magic-faction-mismatch}, {@code magic-suppressed-by-event}), or {@code null}
     */
    public record MagicCheckView(String magicId, String characterId, Stance stance, String refusal) {
    }
}
