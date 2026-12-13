package com.arcclash.backend.match.service;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.cpu.RevealedAction;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.match.GameMatch;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.magic.MagicHand;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.ruleset.Ruleset;
import com.arcclash.backend.match.entity.MatchDraftOfferEntity;
import com.arcclash.backend.match.entity.MatchDraftPickEntity;
import com.arcclash.backend.match.entity.MatchDuelEntity;
import com.arcclash.backend.match.entity.MatchDuelSubmissionEntity;
import com.arcclash.backend.match.entity.MatchEntity;
import com.arcclash.backend.match.entity.MatchEventOfferEntity;
import com.arcclash.backend.match.entity.MatchMagicSelectionEntity;
import com.arcclash.backend.match.entity.MatchParticipantEntity;
import com.arcclash.backend.match.entity.MatchSetEntity;
import com.arcclash.backend.match.error.MatchDataCorruptionException;
import com.arcclash.backend.match.model.ParticipantKind;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * All persisted rows of one match, loaded for a single command or view, plus the domain objects
 * rebuilt from them. It is never cached between requests: the database stays the only
 * authoritative model. Writes made during a command go through {@link MatchStateStore}, which
 * saves the entity and records it here so later steps of the same command see it.
 */
public final class MatchState {
    private final MatchEntity match;
    private final Ruleset ruleset;
    private final Map<PlayerSide, MatchParticipantEntity> participants;
    private final Map<PlayerSide, Deck> decks;
    private final ExpansionContent expansion;
    final List<MatchSetEntity> sets;
    final List<MatchDraftOfferEntity> offers;
    final List<MatchDraftPickEntity> picks;
    final List<MatchMagicSelectionEntity> magicSelections;
    final List<MatchEventOfferEntity> eventOffers;
    final List<MatchDuelEntity> duels;
    final List<MatchDuelSubmissionEntity> submissions;

    MatchState(MatchEntity match, Ruleset ruleset, Map<PlayerSide, MatchParticipantEntity> participants,
               Map<PlayerSide, Deck> decks, List<MatchSetEntity> sets, List<MatchDraftOfferEntity> offers,
               List<MatchDraftPickEntity> picks, List<MatchMagicSelectionEntity> magicSelections,
               List<MatchEventOfferEntity> eventOffers, List<MatchDuelEntity> duels,
               List<MatchDuelSubmissionEntity> submissions) {
        this(match, ruleset, null, participants, decks, sets, offers, picks, magicSelections, eventOffers, duels,
                submissions);
    }

    MatchState(MatchEntity match, Ruleset ruleset, ExpansionContent expansion,
               Map<PlayerSide, MatchParticipantEntity> participants, Map<PlayerSide, Deck> decks,
               List<MatchSetEntity> sets, List<MatchDraftOfferEntity> offers, List<MatchDraftPickEntity> picks,
               List<MatchMagicSelectionEntity> magicSelections, List<MatchEventOfferEntity> eventOffers,
               List<MatchDuelEntity> duels, List<MatchDuelSubmissionEntity> submissions) {
        if ((ruleset == null) == (expansion == null)) {
            throw new IllegalArgumentException("a match has either an inline ruleset or pinned expansion content");
        }
        this.expansion = expansion;
        this.match = match;
        this.ruleset = ruleset;
        this.participants = new EnumMap<>(participants);
        this.decks = new EnumMap<>(decks);
        this.sets = new ArrayList<>(sets);
        this.offers = new ArrayList<>(offers);
        this.picks = new ArrayList<>(picks);
        this.magicSelections = new ArrayList<>(magicSelections);
        this.eventOffers = new ArrayList<>(eventOffers);
        this.duels = new ArrayList<>(duels);
        this.submissions = new ArrayList<>(submissions);
        if (this.participants.size() != PlayerSide.values().length) {
            throw new MatchDataCorruptionException("match " + match.getId() + " does not have two participants");
        }
    }

    // --- match and participants --------------------------------------------------------------

    public MatchEntity match() {
        return match;
    }

    public UUID matchId() {
        return match.getId();
    }

    /** The inline ruleset of a contract-v2 match ({@code prototype-1}, {@code prototype-2}). */
    public Ruleset ruleset() {
        if (ruleset == null) {
            throw new IllegalStateException("match " + matchId() + " resolves under contract v3");
        }
        return ruleset;
    }

    /** True for a match of contract v3, pinned by content hash. */
    public boolean isExpansion() {
        return expansion != null;
    }

    /** The pinned content of a contract-v3 match. */
    public ExpansionContent expansion() {
        if (expansion == null) {
            throw new IllegalStateException("match " + matchId() + " resolves under contract v2");
        }
        return expansion;
    }

    /** The character ids of the side's deck, for either contract. */
    public List<String> deckCharacterIds(PlayerSide side) {
        return isExpansion() ? expansion.deck(side).characterIds()
                : deck(side).characters().stream().map(CharacterDefinition::getId).toList();
    }

    /** The magic ids of the side's deck, for either contract. */
    public List<String> deckMagicIds(PlayerSide side) {
        return isExpansion() ? expansion.deck(side).magicIds()
                : deck(side).magic().stream().map(MagicCardDefinition::getId).toList();
    }

    public MatchParticipantEntity participant(PlayerSide side) {
        return participants.get(side);
    }

    public Deck deck(PlayerSide side) {
        if (expansion != null) {
            throw new IllegalStateException("match " + matchId() + " resolves under contract v3");
        }
        return decks.get(side);
    }

    public PlayerSide cpuSeat() {
        return participants.values().stream().filter(p -> p.getKind() == ParticipantKind.CPU)
                .map(MatchParticipantEntity::getSeat).findFirst()
                .orElseThrow(() -> new MatchDataCorruptionException("PvE match " + matchId() + " has no CPU"));
    }

    public int currentSetNumber() {
        return Objects.requireNonNull(match.getCurrentSetNumber(), "current set number");
    }

    // --- sets ----------------------------------------------------------------------------------

    public MatchSetEntity currentSet() {
        int number = currentSetNumber();
        return sets.stream().filter(s -> s.getSetNumber() == number).findFirst()
                .orElseThrow(() -> new MatchDataCorruptionException("current set of " + matchId() + " is missing"));
    }

    /** Every set started so far, in set order (E8: one for a Quick Duel, two or three for a Championship). */
    public List<MatchSetEntity> sets() {
        return sets.stream().sorted(java.util.Comparator.comparingInt(MatchSetEntity::getSetNumber)).toList();
    }

    public int setWins(PlayerSide side) {
        return (int) sets.stream().filter(s -> s.getWinnerSide() == side).count();
    }

    public GameMatch gameMatch(RandomSource random) {
        return GameMatch.restore(match.getMode(), random, setWins(PlayerSide.PLAYER_ONE), setWins(PlayerSide.PLAYER_TWO),
                currentSet().toDomain());
    }

    // --- draft ---------------------------------------------------------------------------------

    public List<MatchDraftPickEntity> picks(PlayerSide side, int setNumber) {
        return picks.stream().filter(p -> p.getPlayerSide() == side && p.getSetNumber() == setNumber).toList();
    }

    public Optional<MatchDraftPickEntity> pick(PlayerSide side, int setNumber, int pickNumber) {
        return picks(side, setNumber).stream().filter(p -> p.getPickNumber() == pickNumber).findFirst();
    }

    /** Every character offered to the player in a set, in pick and option order. */
    public List<String> offeredIds(PlayerSide side, int setNumber) {
        return offers.stream().filter(o -> o.getPlayerSide() == side && o.getSetNumber() == setNumber)
                .map(MatchDraftOfferEntity::getCharacterId).toList();
    }

    public List<String> offerIds(PlayerSide side, int setNumber, int pickNumber) {
        return offers.stream().filter(o -> o.getPlayerSide() == side && o.getSetNumber() == setNumber
                        && o.getPickNumber() == pickNumber)
                .map(MatchDraftOfferEntity::getCharacterId).toList();
    }

    /** The player's drafted characters in a set, in pick order. */
    public List<CharacterDefinition> draftedCharacters(PlayerSide side, int setNumber) {
        return picks(side, setNumber).stream().map(p -> deck(side).character(p.getCharacterId())).toList();
    }

    // --- magic ---------------------------------------------------------------------------------

    public List<String> magicSelection(PlayerSide side, int setNumber) {
        return magicSelections.stream().filter(m -> m.getPlayerSide() == side && m.getSetNumber() == setNumber)
                .map(MatchMagicSelectionEntity::getMagicId).toList();
    }

    // --- events and duels --------------------------------------------------------------------

    public List<MatchEventOfferEntity> eventOffers(int setNumber, int duelNumber) {
        return eventOffers.stream().filter(o -> o.getSetNumber() == setNumber && o.getDuelNumber() == duelNumber).toList();
    }

    public List<MatchDuelEntity> duels() {
        return List.copyOf(duels);
    }

    public List<MatchDuelEntity> duels(int setNumber) {
        return duels.stream().filter(d -> d.getSetNumber() == setNumber).toList();
    }

    public Optional<MatchDuelEntity> duel(int setNumber, int duelNumber) {
        return duels(setNumber).stream().filter(d -> d.getDuelNumber() == duelNumber).findFirst();
    }

    /** The newest duel of the current set, if any. */
    public Optional<MatchDuelEntity> latestDuel() {
        List<MatchDuelEntity> current = duels(currentSetNumber());
        return current.isEmpty() ? Optional.empty() : Optional.of(current.getLast());
    }

    public Optional<MatchDuelSubmissionEntity> submission(MatchDuelEntity duel, PlayerSide side) {
        return submissions.stream().filter(s -> s.getDuelId().equals(duel.getId()) && s.getPlayerSide() == side)
                .findFirst();
    }

    /**
     * Submissions of resolved duels in a set for one side, in duel order (public once resolved).
     * Sorted explicitly: the play order decides battle-order synergies and must never depend on
     * the order rows were retrieved in.
     */
    public List<MatchDuelSubmissionEntity> resolvedSubmissions(PlayerSide side, int setNumber) {
        List<MatchDuelSubmissionEntity> result = new ArrayList<>();
        List<MatchDuelEntity> inPlayOrder = new ArrayList<>(duels(setNumber));
        inPlayOrder.sort(java.util.Comparator.comparingInt(MatchDuelEntity::getDuelNumber));
        for (MatchDuelEntity duel : inPlayOrder) {
            if (duel.isResolved()) {
                submission(duel, side).ifPresent(result::add);
            }
        }
        return result;
    }

    /** What the side openly played in resolved duels of a set. Public information. */
    public List<RevealedAction> revealedActions(PlayerSide side, int setNumber) {
        return resolvedSubmissions(side, setNumber).stream()
                .map(s -> new RevealedAction(deck(side).character(s.getCharacterId()), s.getStance(), s.getMagicId()))
                .toList();
    }

    // --- rebuilt domain objects ------------------------------------------------------------------

    /** The side's roster in the current set with fighters played in resolved duels marked used. */
    public CharacterRoster roster(PlayerSide side) {
        int set = currentSetNumber();
        return CharacterRoster.restore(draftedCharacters(side, set),
                resolvedSubmissions(side, set).stream().map(MatchDuelSubmissionEntity::getCharacterId).toList());
    }

    /** The side's magic hand in the current set with magic consumed in resolved duels marked used. */
    public MagicHand hand(PlayerSide side) {
        int set = currentSetNumber();
        return MagicHand.restore(
                magicSelection(side, set).stream().map(id -> deck(side).magicCard(id)).toList(),
                resolvedSubmissions(side, set).stream().map(MatchDuelSubmissionEntity::getMagicId)
                        .filter(Objects::nonNull).toList());
    }
}
