package com.arcclash.backend.game.v3.match;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.rules.GameRuleException;
import com.arcclash.backend.game.rules.RuleViolation;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.MagicSuppressionCheck;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.game.v3.synergy.SynergyEngine;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/**
 * The Quick Duel rules of a contract-v3 match, on card ids: the same LOCKED rules as the
 * {@code prototype} classes (draft of 5 picks from offers of 3 never offered before in the set, 2 of
 * 8 magic per set, the first event at random and later events chosen by the previous loser from 2),
 * plus the submission checks of the expansion (8.2 and 7.4, Q-25). Pure; every random draw comes
 * from the given source, so the caller persists each outcome before it is shown.
 */
public final class QuickDuelRulesV3 {
    public static final int OFFER_SIZE = 3;
    public static final int PICKS_PER_SET = 5;
    public static final int MAGIC_DECK_SIZE = 8;
    public static final int MAGIC_PER_SET = 2;
    public static final int EVENT_OFFER_SIZE = 2;

    private QuickDuelRulesV3() {
    }

    // ----------------------------------------------------------------------------- draft

    /** The next private offer: three distinct random characters of the deck not yet offered this set. */
    public static List<String> draftOffer(List<String> deckCharacterIds, Collection<String> offeredThisSet,
                                          RandomSource random) {
        Objects.requireNonNull(random, "random");
        Set<String> offered = new HashSet<>(offeredThisSet);
        List<String> pool = new ArrayList<>();
        for (String id : deckCharacterIds) {
            if (!offered.contains(id)) {
                pool.add(id);
            }
        }
        if (offered.size() / OFFER_SIZE >= PICKS_PER_SET || pool.size() < OFFER_SIZE) {
            throw new IllegalStateException("no further offer in this set");
        }
        List<String> offer = new ArrayList<>();
        for (int i = 0; i < OFFER_SIZE; i++) {
            offer.add(pool.remove(random.nextInt(pool.size())));
        }
        return List.copyOf(offer);
    }

    /** A pick must be one of the pending offer. */
    public static void requireOffered(List<String> pendingOffer, String characterId) {
        if (characterId == null || !pendingOffer.contains(characterId)) {
            throw new GameRuleException(RuleViolation.CHARACTER_NOT_OFFERED);
        }
    }

    // ----------------------------------------------------------------------------- magic

    /** Exactly two different cards of the player's eight (LOCKED); selection never depends on the roster (Q-6). */
    public static List<String> selectMagic(List<String> deckMagicIds, List<String> requested) {
        if (requested == null || requested.size() != MAGIC_PER_SET || new HashSet<>(requested).size() != MAGIC_PER_SET
                || !deckMagicIds.containsAll(requested)) {
            throw new GameRuleException(RuleViolation.INVALID_MAGIC_SELECTION);
        }
        return List.copyOf(requested);
    }

    // ----------------------------------------------------------------------------- events

    /** The random public event of the first duel of a set. */
    public static String firstEvent(List<String> eventIds, RandomSource random) {
        requireEnoughEvents(eventIds);
        return eventIds.get(random.nextInt(eventIds.size()));
    }

    /** Two distinct random events for the previous duel's loser, never the previous event. */
    public static List<String> eventOffer(List<String> eventIds, String previousEventId, RandomSource random) {
        requireEnoughEvents(eventIds);
        if (!eventIds.contains(previousEventId)) {
            throw new IllegalArgumentException("unknown previous event");
        }
        List<String> eligible = new ArrayList<>(eventIds);
        eligible.remove(previousEventId);
        List<String> offer = new ArrayList<>();
        for (int i = 0; i < EVENT_OFFER_SIZE; i++) {
            offer.add(eligible.remove(random.nextInt(eligible.size())));
        }
        return List.copyOf(offer);
    }

    public static String chooseEvent(List<String> offeredEventIds, String chosenEventId) {
        if (chosenEventId == null || !offeredEventIds.contains(chosenEventId)) {
            throw new GameRuleException(RuleViolation.EVENT_NOT_OFFERED);
        }
        return chosenEventId;
    }

    private static void requireEnoughEvents(List<String> eventIds) {
        if (eventIds.size() < EVENT_OFFER_SIZE + 1 || new HashSet<>(eventIds).size() != eventIds.size()) {
            throw new IllegalArgumentException("at least " + (EVENT_OFFER_SIZE + 1) + " distinct events are required");
        }
    }

    // ----------------------------------------------------------------------------- commitments

    /**
     * One side's own state in the current set: its drafted roster (pick order), the fighters it
     * played in resolved duels, its two selected magic cards and the cards it consumed.
     */
    public record OwnSet(List<String> roster, List<String> played, List<String> selectedMagic, List<String> usedMagic) {
        public OwnSet {
            roster = List.copyOf(roster);
            played = List.copyOf(played);
            selectedMagic = List.copyOf(selectedMagic);
            usedMagic = List.copyOf(usedMagic);
        }
    }

    /** A validated commitment: the fighter and the magic card (or {@code null}). */
    public record Commitment(CharacterCard fighter, Stance stance, SourceDefinition magic) {
    }

    /**
     * Validates a secret commitment before anything is stored or drawn, in the order of the
     * prototype rules (fighter, then magic), then the expansion checks: a faction card needs a
     * fighter of its faction (8.2), and a card the public event certainly suppresses for this
     * fighter and stance is refused (Q-25; an unsuppressible card never is). Reads only the public
     * event and the side's own state.
     */
    public static Commitment validate(ContentRuleset ruleset, OwnSet own, SourceDefinition event, String fighterId,
                                      Stance stance, String magicId) {
        Objects.requireNonNull(stance, "stance");
        if (own.roster().size() != PICKS_PER_SET) {
            throw new IllegalStateException("roster is not complete");
        }
        if (fighterId == null || !own.roster().contains(fighterId)) {
            throw new GameRuleException(RuleViolation.CHARACTER_NOT_IN_ROSTER);
        }
        if (own.played().contains(fighterId)) {
            throw new GameRuleException(RuleViolation.CHARACTER_ALREADY_PLAYED);
        }
        CharacterCard fighter = ruleset.character(fighterId)
                .orElseThrow(() -> new IllegalStateException("roster character is not in the ruleset"));
        if (magicId == null) {
            return new Commitment(fighter, stance, null);
        }
        if (own.selectedMagic().size() != MAGIC_PER_SET) {
            throw new IllegalStateException("magic selection is not complete");
        }
        if (!own.selectedMagic().contains(magicId)) {
            throw new GameRuleException(RuleViolation.MAGIC_NOT_SELECTED);
        }
        if (own.usedMagic().contains(magicId)) {
            throw new GameRuleException(RuleViolation.MAGIC_ALREADY_USED);
        }
        SourceDefinition magic = ruleset.magicCard(magicId)
                .orElseThrow(() -> new IllegalStateException("selected magic is not in the ruleset"));
        magicRefusal(event, magic, fighter, stance).ifPresent(violation -> {
            throw new GameRuleException(violation);
        });
        return new Commitment(fighter, stance, magic);
    }

    /**
     * Why a selected, unused magic card would be refused with this fighter and stance under the
     * public event, if it would: {@code MAGIC_FACTION_MISMATCH} or {@code MAGIC_SUPPRESSED_BY_EVENT}.
     */
    public static Optional<RuleViolation> magicRefusal(SourceDefinition event, SourceDefinition magic,
                                                       CharacterCard fighter, Stance stance) {
        if (!DuelEngineV3.magicUsableBy(magic, fighter.faction())) {
            return Optional.of(RuleViolation.MAGIC_FACTION_MISMATCH);
        }
        if (MagicSuppressionCheck.certainlySuppressed(event, magic, fighter, stance)) {
            return Optional.of(RuleViolation.MAGIC_SUPPRESSED_BY_EVENT);
        }
        return Optional.empty();
    }

    /**
     * One side of a duel with its synergies selected by the synergy rules from that side's own
     * drafted roster and own history of the current set only (ADR-0008).
     *
     * @param roster  the side's five drafted characters, consumed ones included
     * @param history the side's resolved duels of this set, oldest first
     * @param wins    the side's duel wins in this set
     */
    public static SideSetup side(SynergyCatalog synergies, Commitment commitment, List<CharacterCard> roster,
                                 List<HistoryEntry> history, int wins) {
        List<String> factions = roster.stream().map(CharacterCard::faction).toList();
        SideSetup side = new SideSetup(commitment.fighter(), commitment.stance(), commitment.magic(), List.of(),
                factions, history, wins);
        return SynergyEngine.withSynergies(synergies, side);
    }
}
