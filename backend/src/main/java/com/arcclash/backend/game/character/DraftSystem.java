package com.arcclash.backend.game.character;

import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.rules.GameRuleException;
import com.arcclash.backend.game.rules.RuleViolation;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Character draft for one player (LOCKED, design section 3.3).
 *
 * <p>Each set: five picks; every pick offers {@value #OFFER_SIZE} distinct random cards that
 * have not been offered earlier in the same set, and the player selects one. Across a set
 * exactly 15 distinct cards are offered: 5 selected, 10 rejected, 6 never offered. Every new
 * set (Championship) is a fresh draft from the full 21-card deck.
 */
public class DraftSystem {
    public static final int DECK_SIZE = 21;
    public static final int OFFER_SIZE = 3;
    public static final int PICKS_PER_SET = CharacterRoster.ROSTER_SIZE;

    private final List<CharacterDefinition> deck;
    private final RandomSource random;
    private final Set<String> offeredThisSet = new LinkedHashSet<>();
    private final List<CharacterDefinition> currentOffer = new ArrayList<>();
    private CharacterRoster roster;

    public DraftSystem(List<CharacterDefinition> deck, CharacterRoster roster, RandomSource random) {
        if (deck == null || roster == null) {
            throw new IllegalArgumentException("deck and roster are required");
        }
        this.random = Objects.requireNonNull(random, "random");
        if (deck.size() != DECK_SIZE) {
            throw new IllegalArgumentException("a deck must contain exactly " + DECK_SIZE + " characters");
        }
        Set<String> ids = new HashSet<>();
        for (CharacterDefinition character : deck) {
            if (character == null || !ids.add(character.getId())) {
                throw new IllegalArgumentException("deck contains a missing or duplicate character");
            }
        }
        this.deck = List.copyOf(deck);
        this.roster = roster;
    }

    /**
     * Rebuilds a set's draft from persisted state between picks (no offer pending).
     *
     * @param roster             the characters already picked this set, in pick order
     * @param offeredThisSetIds  every character offered so far this set (3 per completed pick)
     */
    public static DraftSystem resume(List<CharacterDefinition> deck, CharacterRoster roster,
                                     Collection<String> offeredThisSetIds, RandomSource random) {
        DraftSystem draft = new DraftSystem(deck, roster, random);
        if (offeredThisSetIds == null) {
            throw new IllegalArgumentException("offered character ids are required");
        }
        Set<String> deckIds = new HashSet<>();
        draft.deck.forEach(character -> deckIds.add(character.getId()));
        for (String id : offeredThisSetIds) {
            if (!deckIds.contains(id)) {
                throw new IllegalArgumentException("offered character is not in the deck");
            }
            if (!draft.offeredThisSet.add(id)) {
                throw new IllegalArgumentException("a character was offered twice in one set");
            }
        }
        if (draft.offeredThisSet.size() != roster.getCharacters().size() * OFFER_SIZE) {
            throw new IllegalArgumentException("offered characters do not match the number of picks");
        }
        for (CharacterDefinition picked : roster.getCharacters()) {
            if (!draft.offeredThisSet.contains(picked.getId())) {
                throw new IllegalArgumentException("a picked character was never offered");
            }
        }
        return draft;
    }

    /**
     * Rebuilds a set's draft from persisted state while an offer is pending (the next pick has
     * been offered but not yet made).
     *
     * @param offeredBeforePending every character offered for the completed picks of this set
     * @param pendingOfferIds      the stored, not yet answered offer
     */
    public static DraftSystem resumeWithPendingOffer(List<CharacterDefinition> deck, CharacterRoster roster,
                                                     Collection<String> offeredBeforePending,
                                                     List<String> pendingOfferIds, RandomSource random) {
        DraftSystem draft = resume(deck, roster, offeredBeforePending, random);
        if (pendingOfferIds == null || pendingOfferIds.size() != OFFER_SIZE) {
            throw new IllegalArgumentException("a pending offer must contain " + OFFER_SIZE + " characters");
        }
        if (roster.isComplete()) {
            throw new IllegalArgumentException("no offer can be pending for a complete roster");
        }
        for (String id : pendingOfferIds) {
            CharacterDefinition offered = draft.deck.stream().filter(c -> c.getId().equals(id)).findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("offered character is not in the deck"));
            if (!draft.offeredThisSet.add(id)) {
                throw new IllegalArgumentException("a character was offered twice in one set");
            }
            draft.currentOffer.add(offered);
        }
        return draft;
    }

    /** Creates the next offer of three cards never offered before in this set. */
    public List<CharacterDefinition> draft() {
        if (!currentOffer.isEmpty()) {
            throw new IllegalStateException("an offer is already pending");
        }
        if (roster.isComplete()) {
            throw new IllegalStateException("the roster for this set is already complete");
        }
        List<CharacterDefinition> pool = new ArrayList<>();
        for (CharacterDefinition character : deck) {
            if (!offeredThisSet.contains(character.getId())) {
                pool.add(character);
            }
        }
        for (int i = 0; i < OFFER_SIZE; i++) {
            CharacterDefinition offered = pool.remove(random.nextInt(pool.size()));
            currentOffer.add(offered);
            offeredThisSet.add(offered.getId());
        }
        return List.copyOf(currentOffer);
    }

    /** Selects one card from the pending offer; the other two are rejected for the rest of the set. */
    public void choice(String characterId) {
        if (currentOffer.isEmpty()) {
            throw new IllegalStateException("no offer is pending");
        }
        for (CharacterDefinition offered : currentOffer) {
            if (offered.getId().equals(characterId)) {
                roster.addCharacter(offered);
                currentOffer.clear();
                return;
            }
        }
        throw new GameRuleException(RuleViolation.CHARACTER_NOT_OFFERED);
    }

    /** Starts a fresh draft for the next set from the full deck. */
    public void startNewSet(CharacterRoster newRoster) {
        if (!currentOffer.isEmpty()) {
            throw new IllegalStateException("an offer is still pending");
        }
        if (!roster.isComplete()) {
            throw new IllegalStateException("the current set's roster is not complete");
        }
        if (newRoster == null || !newRoster.getCharacters().isEmpty()) {
            throw new IllegalArgumentException("new roster must be empty and not null");
        }
        roster = newRoster;
        offeredThisSet.clear();
    }

    /** Every character offered so far in the current set, in offer order. */
    public Set<String> getOfferedThisSet() {
        return Set.copyOf(offeredThisSet);
    }

    public List<CharacterDefinition> getCurrentOffer() {
        return List.copyOf(currentOffer);
    }
}
