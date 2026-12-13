package com.arcclash.backend.arena;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.arena.ArenaRules;
import com.arcclash.backend.game.v3.arena.ArenaRules.ArenaRecord;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.cpu.ladder.CpuDifficulty;
import com.arcclash.backend.game.v3.cpu.ladder.CpuPersonality;
import com.arcclash.backend.game.v3.cpu.ladder.LadderStrategyId;
import com.arcclash.backend.match.access.ParticipantTokens;
import com.arcclash.backend.match.access.ParticipantTokens.IssuedToken;
import com.arcclash.backend.match.entity.MatchParticipantEntity;
import com.arcclash.backend.match.error.MatchDataCorruptionException;
import com.arcclash.backend.match.error.MatchProblem;
import com.arcclash.backend.match.error.MatchProblemException;
import com.arcclash.backend.match.repository.MatchParticipantRepository;
import com.arcclash.backend.match.service.MatchCreationService;
import com.arcclash.backend.match.service.MatchCreationService.CreatedMatch;
import com.arcclash.backend.match.snapshot.ContractV3Codec;
import com.arcclash.backend.ruleset.RulesetDocumentStore;
import com.arcclash.backend.ruleset.RulesetPublication;
import com.arcclash.backend.ruleset.development.CpuDeck;
import com.arcclash.backend.ruleset.development.DevelopmentContent;
import com.arcclash.backend.ruleset.development.DevelopmentPack;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.Clock;
import java.time.Duration;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.function.BiFunction;

/**
 * The Draft Arena's commands (E9, specification 13.4). Every run-specific command authorizes the run
 * token first ({@link ArenaAccessService}), then, in one transaction, locks the run row, checks
 * idempotent replay, phase and position, and applies. Random outcomes (offers, opponents) are drawn in
 * the transaction that makes them due and stored, so they are never redrawn.
 *
 * <p><b>Locks.</b> A command locks only its run row; it never locks a match row. The match that
 * completes an encounter locks its own row first and then the run ({@link ArenaEncounterResults}), so
 * the two orders never cross.
 */
@Service
public class ArenaService {
    public static final Duration CREATION_REPLAY_WINDOW = MatchCreationService.CREATION_REPLAY_WINDOW;

    private final ArenaAccessService access;
    private final ArenaRunRepository runs;
    private final ArenaOfferRepository offers;
    private final ArenaPickRepository picks;
    private final ArenaEncounterRepository encounters;
    private final MatchCreationService matchCreation;
    private final MatchParticipantRepository participants;
    private final ParticipantTokens tokens;
    private final DevelopmentContent development;
    private final RulesetDocumentStore rulesets;
    private final ContractV3Codec codec;
    private final RandomSource random;
    private final Clock clock;
    private final TransactionTemplate transactions;

    public ArenaService(ArenaAccessService access, ArenaRunRepository runs, ArenaOfferRepository offers,
                        ArenaPickRepository picks, ArenaEncounterRepository encounters,
                        MatchCreationService matchCreation, MatchParticipantRepository participants,
                        ParticipantTokens tokens, DevelopmentContent development, RulesetDocumentStore rulesets,
                        ContractV3Codec codec, RandomSource random, Clock clock, TransactionTemplate transactions) {
        this.access = access;
        this.runs = runs;
        this.offers = offers;
        this.picks = picks;
        this.encounters = encounters;
        this.matchCreation = matchCreation;
        this.participants = participants;
        this.tokens = tokens;
        this.development = development;
        this.rulesets = rulesets;
        this.codec = codec;
        this.random = random;
        this.clock = clock;
        this.transactions = transactions;
    }

    /** A new (or replayed) run and the plain token for it. */
    public record CreatedRun(UUID runId, String participantToken, boolean replayed) {
        @Override
        public String toString() {
            return "CreatedRun[runId=" + runId + ", participantToken=<redacted>, replayed=" + replayed + "]";
        }
    }

    /** An opened encounter: its match and the plain participant token for the player's seat. */
    public record OpenedEncounter(UUID runId, int encounterNumber, UUID matchId, String participantToken) {
        @Override
        public String toString() {
            return "OpenedEncounter[runId=" + runId + ", encounterNumber=" + encounterNumber + ", matchId=" + matchId
                    + ", participantToken=<redacted>]";
        }
    }

    // ================================================================ creation

    /**
     * Starts a run on a development pack with CPU decks. With an {@code Idempotency-Key}, a retry with
     * the same key and pack returns the same run with a newly issued token while the previous token has
     * never been used, within {@link #CREATION_REPLAY_WINDOW} and before the first pick, exactly as
     * match creation does (ADR-0002).
     */
    public CreatedRun create(String developmentPack, String idempotencyKey) {
        if (idempotencyKey != null && !tokens.isWellFormedIdempotencyKey(idempotencyKey)) {
            throw new MatchProblemException(MatchProblem.IDEMPOTENCY_KEY_MALFORMED);
        }
        DevelopmentPack pack = development.pack(developmentPack)
                .orElseThrow(() -> new MatchProblemException(MatchProblem.DEVELOPMENT_CONTENT_UNAVAILABLE));
        if (!ArenaRules.supports(pack.ruleset().characters(), pack.ruleset().magic(), pack.cpuDecks().size())) {
            throw new MatchProblemException(MatchProblem.ARENA_UNSUPPORTED);
        }
        String keyHash = idempotencyKey == null ? null : tokens.hash(idempotencyKey);
        try {
            return transactions.execute(status -> createOrReplay(pack, keyHash));
        } catch (DataIntegrityViolationException concurrentFirstAttempt) {
            if (keyHash == null) {
                throw concurrentFirstAttempt;
            }
            return transactions.execute(status -> createOrReplay(pack, keyHash));
        }
    }

    private CreatedRun createOrReplay(DevelopmentPack pack, String keyHash) {
        if (keyHash != null) {
            var existing = runs.findIdByCreationKeyHash(keyHash);
            if (existing.isPresent()) {
                return replay(existing.get(), pack);
            }
        }
        OffsetDateTime now = OffsetDateTime.now(clock);
        RulesetDocumentStore.StoredRuleset stored = rulesets.store(pack.ruleset(), RulesetPublication.DEVELOPMENT);
        IssuedToken token = tokens.issue();
        ArenaRunEntity run = ArenaRunEntity.create(UUID.randomUUID(), stored.version(), stored.contentHash(),
                stored.development(), token.hash(), keyHash, now);
        runs.saveAndFlush(run); // a concurrent attempt with the same key fails here
        ArenaState state = new ArenaState(run, List.of(), List.of(), List.of());
        drawOffer(state, ArenaCardKind.CHARACTER, 1, pack.ruleset(), now);
        return new CreatedRun(run.getId(), token.token(), false);
    }

    private CreatedRun replay(UUID runId, DevelopmentPack pack) {
        ArenaState state = lockAndLoad(runId);
        ArenaRunEntity run = state.run();
        if (!run.getRulesetVersion().equals(pack.id())) {
            throw new MatchProblemException(MatchProblem.IDEMPOTENCY_KEY_REUSED);
        }
        boolean withinWindow = OffsetDateTime.now(clock).isBefore(run.getCreatedAt().plus(CREATION_REPLAY_WINDOW));
        boolean untouched = run.getStatus() == ArenaStatus.CHARACTER_DRAFT && state.picks().isEmpty()
                && run.getAccessTokenUsedAt() == null;
        if (!withinWindow || !untouched) {
            throw new MatchProblemException(MatchProblem.CREATION_REPLAY_EXPIRED);
        }
        IssuedToken token = tokens.issue();
        if (runs.replaceUnusedToken(runId, token.hash()) != 1) {
            throw new MatchProblemException(MatchProblem.CREATION_REPLAY_EXPIRED);
        }
        return new CreatedRun(runId, token.token(), true);
    }

    // ================================================================ deck draft

    /** Picks one of the three offered characters for the given pick (1–21). */
    public void pickCharacter(UUID runId, String authorization, int pickNumber, String characterId) {
        execute(runId, authorization, (state, pack) -> pick(state, pack, ArenaCardKind.CHARACTER, pickNumber,
                characterId));
    }

    /** Picks one of the three offered magic cards for the given pick (1–8). */
    public void pickMagic(UUID runId, String authorization, int pickNumber, String magicId) {
        execute(runId, authorization, (state, pack) -> pick(state, pack, ArenaCardKind.MAGIC, pickNumber, magicId));
    }

    private Void pick(ArenaState state, DevelopmentPack pack, ArenaCardKind kind, int pickNumber, String cardId) {
        var existing = state.pick(kind, pickNumber);
        if (existing.isPresent()) {
            if (!existing.get().getCardId().equals(cardId)) {
                throw new MatchProblemException(MatchProblem.ALREADY_SUBMITTED);
            }
            return null; // idempotent replay
        }
        ArenaRunEntity run = state.run();
        requireActive(run);
        ArenaStatus phase = kind == ArenaCardKind.CHARACTER ? ArenaStatus.CHARACTER_DRAFT : ArenaStatus.MAGIC_DRAFT;
        if (run.getStatus() != phase) {
            throw new MatchProblemException(MatchProblem.WRONG_PHASE);
        }
        int next = state.picked(kind).size() + 1;
        if (pickNumber != next) {
            throw new MatchProblemException(MatchProblem.STALE_POSITION);
        }
        List<String> offer = state.offer(kind, next);
        if (offer.size() != ArenaRules.OFFER_SIZE) {
            throw new MatchDataCorruptionException("arena run " + run.getId() + " has no stored offer for its pick");
        }
        if (!offer.contains(cardId)) {
            throw new MatchProblemException(MatchProblem.ARENA_CARD_NOT_OFFERED);
        }
        OffsetDateTime now = OffsetDateTime.now(clock);
        ArenaPickEntity pick = picks.save(new ArenaPickEntity(run.getId(), kind, next, cardId, now));
        ArenaState after = withPick(state, pick);
        ContentRuleset ruleset = ruleset(run);
        if (kind == ArenaCardKind.CHARACTER && next < ArenaRules.CHARACTER_PICKS) {
            drawOffer(after, kind, next + 1, ruleset, now);
            run.touch(now);
        } else if (kind == ArenaCardKind.CHARACTER) {
            run.startMagicDraft(now);
            drawOffer(after, ArenaCardKind.MAGIC, 1, ruleset, now);
        } else if (next < ArenaRules.MAGIC_PICKS) {
            drawOffer(after, kind, next + 1, ruleset, now);
            run.touch(now);
        } else {
            ContentDeck deck = new ContentDeck(after.picked(ArenaCardKind.CHARACTER), after.picked(ArenaCardKind.MAGIC));
            run.completeDeck(codec.writeDeck(deck, ruleset), now);
        }
        return null;
    }

    private static ArenaState withPick(ArenaState state, ArenaPickEntity pick) {
        List<ArenaPickEntity> all = new ArrayList<>(state.picks());
        all.add(pick);
        return new ArenaState(state.run(), state.offers(), all, state.encounters());
    }

    /** Draws and stores the offer of one pick: three distinct cards never offered before in the run. */
    private void drawOffer(ArenaState state, ArenaCardKind kind, int pickNumber, ContentRuleset ruleset,
                           OffsetDateTime now) {
        List<String> offered = state.offered(kind);
        List<String> drawn;
        if (kind == ArenaCardKind.CHARACTER) {
            drawn = ArenaRules.characterOffer(ruleset.characters(), offered, random);
        } else {
            Set<String> factions = new HashSet<>();
            for (String id : state.picked(ArenaCardKind.CHARACTER)) {
                factions.add(ruleset.character(id).map(CharacterCard::faction)
                        .orElseThrow(() -> new MatchDataCorruptionException("arena pick " + id + " is not in the ruleset")));
            }
            drawn = ArenaRules.magicOffer(ruleset.magic(), factions, offered, random);
        }
        for (int slot = 1; slot <= drawn.size(); slot++) {
            offers.save(new ArenaOfferEntity(state.run().getId(), kind, pickNumber, slot, drawn.get(slot - 1), now));
        }
        offers.flush();
    }

    // ================================================================ encounters

    /**
     * Opens encounter {@code encounterNumber}: the next one is created (difficulty from the record, an
     * unused CPU deck and a personality other than the previous one drawn and stored, its match
     * created); an open one whose token has never been used gets a newly issued token (a lost
     * response). An open encounter whose token was used is {@code encounter-in-progress}.
     */
    public OpenedEncounter openEncounter(UUID runId, String authorization, int encounterNumber) {
        return execute(runId, authorization, (state, pack) -> open(state, pack, encounterNumber));
    }

    private OpenedEncounter open(ArenaState state, DevelopmentPack pack, int encounterNumber) {
        ArenaRunEntity run = state.run();
        var existing = state.encounter(encounterNumber);
        if (existing.isPresent()) {
            ArenaEncounterEntity encounter = existing.get();
            if (!encounter.isOpen()) {
                throw new MatchProblemException(run.getStatus().isFinished() ? MatchProblem.ARENA_FINISHED
                        : MatchProblem.STALE_POSITION);
            }
            MatchParticipantEntity human = participants.findByMatchIdAndSeat(encounter.getMatchId(), PlayerSide.PLAYER_ONE)
                    .orElseThrow(() -> new MatchDataCorruptionException("encounter match without its player"));
            IssuedToken token = tokens.issue();
            if (participants.replaceUnusedToken(human.getId(), token.hash()) != 1) {
                throw new MatchProblemException(MatchProblem.ENCOUNTER_IN_PROGRESS);
            }
            return new OpenedEncounter(run.getId(), encounterNumber, encounter.getMatchId(), token.token());
        }
        requireActive(run);
        if (run.getStatus() != ArenaStatus.ENCOUNTERS) {
            throw new MatchProblemException(MatchProblem.WRONG_PHASE);
        }
        if (state.openEncounter().isPresent() || encounterNumber != state.encounters().size() + 1) {
            throw new MatchProblemException(MatchProblem.STALE_POSITION);
        }
        ArenaRecord record = run.record();
        CpuDifficulty difficulty = record.nextDifficulty();
        List<String> used = state.encounters().stream().map(ArenaEncounterEntity::getCpuDeckId).toList();
        CpuPersonality previous = state.encounters().isEmpty() ? null
                : CpuPersonality.fromId(state.encounters().getLast().getPersonality())
                .orElseThrow(() -> new MatchDataCorruptionException("unknown stored arena personality"));
        ArenaRules.Opponent opponent = ArenaRules.drawOpponent(pack.cpuDecks().stream().map(CpuDeck::id).toList(),
                used, previous, random);
        CpuDeck cpuDeck = pack.cpuDeck(opponent.cpuDeckId()).orElseThrow();
        LadderStrategyId strategy = new LadderStrategyId(difficulty, opponent.personality());
        ContentDeck deck = codec.readDeck(run.getDeckSnapshot()).deck();
        CreatedMatch match = matchCreation.createArenaEncounter(pack, deck, strategy, cpuDeck, run.getId(),
                encounterNumber);
        OffsetDateTime now = OffsetDateTime.now(clock);
        encounters.saveAndFlush(new ArenaEncounterEntity(run.getId(), encounterNumber, match.matchId(), record.wins(),
                record.losses(), difficulty.id(), opponent.personality().id(), strategy.id(), cpuDeck.id(), now));
        run.touch(now);
        return new OpenedEncounter(run.getId(), encounterNumber, match.matchId(), match.participantToken());
    }

    // ================================================================ abandonment

    /**
     * Ends the run at the player's explicit request ({@code confirm} must be true). Its history is kept;
     * an open encounter ends as {@code ABANDONED} (never a loss) and its match token is revoked, so the
     * run can never play on. Repeating it is an idempotent replay.
     */
    public void abandon(UUID runId, String authorization, boolean confirm) {
        execute(runId, authorization, (state, pack) -> {
            ArenaRunEntity run = state.run();
            if (run.getStatus() == ArenaStatus.ABANDONED) {
                return null;
            }
            requireActive(run);
            if (!confirm) {
                throw new MatchProblemException(MatchProblem.ARENA_ABANDON_UNCONFIRMED);
            }
            OffsetDateTime now = OffsetDateTime.now(clock);
            state.openEncounter().ifPresent(encounter -> {
                encounter.finish(EncounterOutcome.ABANDONED, now);
                participants.findByMatchIdAndSeat(encounter.getMatchId(), PlayerSide.PLAYER_ONE)
                        .ifPresent(human -> participants.revokeToken(human.getId(), tokens.issue().hash()));
            });
            run.abandon(now);
            return null;
        });
    }

    // ================================================================ plumbing

    private <T> T execute(UUID runId, String authorization, BiFunction<ArenaState, DevelopmentPack, T> step) {
        access.authorize(runId, authorization);
        return transactions.execute(status -> {
            ArenaState state = lockAndLoad(runId);
            return step.apply(state, pack(state.run()));
        });
    }

    ArenaState lockAndLoad(UUID runId) {
        ArenaRunEntity run = runs.findByIdForUpdate(runId)
                .orElseThrow(() -> new MatchProblemException(MatchProblem.ARENA_RUN_NOT_FOUND));
        return load(run);
    }

    ArenaState load(ArenaRunEntity run) {
        return new ArenaState(run, offers.findAllByRunId(run.getId()), picks.findAllByRunId(run.getId()),
                encounters.findAllByRunId(run.getId()));
    }

    /** The run's pack: development content must be enabled, and the pack must still be the pinned content. */
    DevelopmentPack pack(ArenaRunEntity run) {
        DevelopmentPack pack = development.pack(run.getRulesetVersion())
                .orElseThrow(() -> new MatchProblemException(MatchProblem.DEVELOPMENT_CONTENT_UNAVAILABLE));
        if (!pack.contentHash().equals(run.getRulesetHash())) {
            throw new MatchDataCorruptionException("the pack of arena run " + run.getId() + " no longer matches its pinned ruleset");
        }
        return pack;
    }

    private ContentRuleset ruleset(ArenaRunEntity run) {
        return rulesets.load(run.getRulesetHash());
    }

    private static void requireActive(ArenaRunEntity run) {
        if (run.getStatus().isFinished()) {
            throw new MatchProblemException(MatchProblem.ARENA_FINISHED);
        }
    }
}
