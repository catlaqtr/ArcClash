package com.arcclash.backend.match.service;

import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.PlayerSide;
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
import com.arcclash.backend.match.repository.MatchDraftOfferRepository;
import com.arcclash.backend.match.repository.MatchDraftPickRepository;
import com.arcclash.backend.match.repository.MatchDuelRepository;
import com.arcclash.backend.match.repository.MatchDuelSubmissionRepository;
import com.arcclash.backend.match.repository.MatchEventOfferRepository;
import com.arcclash.backend.match.repository.MatchMagicSelectionRepository;
import com.arcclash.backend.match.repository.MatchParticipantRepository;
import com.arcclash.backend.match.repository.MatchRepository;
import com.arcclash.backend.match.repository.MatchSetRepository;
import com.arcclash.backend.match.snapshot.ContractV3Codec;
import com.arcclash.backend.match.snapshot.GameSnapshotCodec;
import com.arcclash.backend.ruleset.RulesetDocumentStore;
import com.arcclash.backend.game.ruleset.Ruleset;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.content.ContentValidator;
import com.arcclash.backend.match.error.MatchProblem;
import com.arcclash.backend.match.error.MatchProblemException;
import com.arcclash.backend.ruleset.development.DevelopmentContent;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/** Loads a {@link MatchState} and persists the rows a command adds to it. */
@Component
public class MatchStateStore {
    private final MatchRepository matches;
    private final MatchParticipantRepository participants;
    private final MatchSetRepository sets;
    private final MatchDraftOfferRepository offers;
    private final MatchDraftPickRepository picks;
    private final MatchMagicSelectionRepository magic;
    private final MatchEventOfferRepository eventOffers;
    private final MatchDuelRepository duels;
    private final MatchDuelSubmissionRepository submissions;
    private final GameSnapshotCodec codec;
    private final ContractV3Codec v3Codec;
    private final RulesetDocumentStore rulesets;

    private final DevelopmentContent developmentContent;

    public MatchStateStore(MatchRepository matches, MatchParticipantRepository participants, MatchSetRepository sets,
                           MatchDraftOfferRepository offers, MatchDraftPickRepository picks,
                           MatchMagicSelectionRepository magic, MatchEventOfferRepository eventOffers,
                           MatchDuelRepository duels, MatchDuelSubmissionRepository submissions,
                           GameSnapshotCodec codec, ContractV3Codec v3Codec, RulesetDocumentStore rulesets,
                           DevelopmentContent developmentContent) {
        this.developmentContent = developmentContent;
        this.matches = matches;
        this.participants = participants;
        this.sets = sets;
        this.offers = offers;
        this.picks = picks;
        this.magic = magic;
        this.eventOffers = eventOffers;
        this.duels = duels;
        this.submissions = submissions;
        this.codec = codec;
        this.v3Codec = v3Codec;
        this.rulesets = rulesets;
    }

    /** Loads every row of the match. The caller already holds the match row (locked for commands). */
    public MatchState load(MatchEntity match) {
        if (match.isDevelopment() && !developmentContent.allowsExistingDevelopmentMatches()) {
            // Fixed, client-safe problem; nothing of the match is read.
            throw new MatchProblemException(MatchProblem.DEVELOPMENT_CONTENT_UNAVAILABLE);
        }
        Map<PlayerSide, MatchParticipantEntity> bySeat = new EnumMap<>(PlayerSide.class);
        for (MatchParticipantEntity participant : participants.findAllByMatchId(match.getId())) {
            if (bySeat.put(participant.getSeat(), participant) != null) {
                throw new MatchDataCorruptionException("duplicate seat in match " + match.getId());
            }
        }
        Ruleset ruleset = null;
        ExpansionContent expansion = null;
        Map<PlayerSide, Deck> decks = new EnumMap<>(PlayerSide.class);
        if (match.getRulesetHash() == null) {
            ruleset = codec.readRuleset(match.getRulesetSnapshot());
            bySeat.forEach((seat, participant) -> decks.put(seat, codec.readDeck(participant.getDeckSnapshot())));
        } else {
            expansion = expansionContent(match, bySeat);
        }
        return new MatchState(match, ruleset, expansion, bySeat, decks,
                sets.findAllByMatchIdOrderBySetNumberAsc(match.getId()),
                offers.findAllByMatchIdOrderBySetNumberAscPickNumberAscOptionNumberAsc(match.getId()),
                picks.findAllByMatchIdOrderBySetNumberAscPickNumberAsc(match.getId()),
                magic.findAllByMatchIdOrderBySetNumberAscSlotAsc(match.getId()),
                eventOffers.findAllByMatchIdOrderBySetNumberAscDuelNumberAscOptionNumberAsc(match.getId()),
                duels.findAllByMatchIdOrderBySetNumberAscDuelNumberAsc(match.getId()),
                submissions.findAllByMatchId(match.getId()));
    }

    /**
     * The verified ruleset document a contract-v3 match pins and both format-3 decks, each of which
     * must name exactly that ruleset version and content hash.
     */
    private ExpansionContent expansionContent(MatchEntity match, Map<PlayerSide, MatchParticipantEntity> bySeat) {
        String hash = match.getRulesetHash();
        ContentRuleset ruleset = rulesets.load(hash);
        if (!ruleset.version().equals(match.getRulesetVersion())) {
            throw new MatchDataCorruptionException("match " + match.getId() + " names another ruleset version than its document");
        }
        Map<PlayerSide, ContentDeck> decks = new EnumMap<>(PlayerSide.class);
        bySeat.forEach((seat, participant) -> {
            if (ContractV3Codec.formatVersionOf(participant.getDeckSnapshot()) != ContractV3Codec.FORMAT_VERSION_3) {
                throw new MatchDataCorruptionException("match " + match.getId() + " has a deck of another format");
            }
            ContractV3Codec.StoredDeck deck = v3Codec.readDeck(participant.getDeckSnapshot());
            if (!deck.rulesetHash().equals(hash) || !deck.rulesetVersion().equals(ruleset.version())) {
                throw new MatchDataCorruptionException("a deck of match " + match.getId() + " names another ruleset");
            }
            if (!ContentValidator.validateDeck(ruleset, deck.deck()).errors().isEmpty()) {
                throw new MatchDataCorruptionException("a deck of match " + match.getId() + " is not valid for its ruleset");
            }
            decks.put(seat, deck.deck());
        });
        return new ExpansionContent(hash, ruleset, SynergyCatalog.from(ruleset), decks);
    }

    public void addSet(MatchState state, MatchSetEntity set) {
        state.sets.add(sets.save(set));
    }

    public void addOffers(MatchState state, List<MatchDraftOfferEntity> newOffers) {
        state.offers.addAll(offers.saveAll(newOffers));
    }

    public void addPick(MatchState state, MatchDraftPickEntity pick) {
        state.picks.add(picks.save(pick));
    }

    /** Stores a player's selected magic for a set in slots 1 and 2, in the given order. */
    public void addMagicSelection(MatchState state, int setNumber, PlayerSide side, List<String> magicIds) {
        List<MatchMagicSelectionEntity> rows = new ArrayList<>();
        for (int i = 0; i < magicIds.size(); i++) {
            rows.add(new MatchMagicSelectionEntity(state.matchId(), setNumber, side, i + 1, magicIds.get(i)));
        }
        state.magicSelections.addAll(magic.saveAll(rows));
    }

    public void addEventOffers(MatchState state, List<MatchEventOfferEntity> newOffers) {
        state.eventOffers.addAll(eventOffers.saveAll(newOffers));
    }

    public void addDuel(MatchState state, MatchDuelEntity duel) {
        state.duels.add(duels.save(duel));
    }

    public void addSubmission(MatchState state, MatchDuelSubmissionEntity submission) {
        state.submissions.add(submissions.save(submission));
    }

    /** New matches only: persists the root rows before the first set starts. */
    public void saveNewMatch(MatchEntity match, List<MatchParticipantEntity> seats) {
        matches.save(match);
        participants.saveAll(seats);
    }
}
