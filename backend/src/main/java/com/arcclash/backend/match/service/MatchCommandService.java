package com.arcclash.backend.match.service;

import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.character.DraftSystem;
import com.arcclash.backend.game.duel.DuelChoice;
import com.arcclash.backend.game.duel.DuelResolution;
import com.arcclash.backend.game.duel.DuelSet;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.magic.MagicHand;
import com.arcclash.backend.game.magic.MagicSelection;
import com.arcclash.backend.game.match.DuelCommitment;
import com.arcclash.backend.game.match.GameMatch;
import com.arcclash.backend.game.match.MatchDuelCoordinator;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.ruleset.Ruleset;
import com.arcclash.backend.game.v3.match.QuickDuelRulesV3;
import com.arcclash.backend.match.access.MatchAccessService;
import com.arcclash.backend.match.access.ParticipantAccess;
import com.arcclash.backend.match.entity.MatchDraftPickEntity;
import com.arcclash.backend.match.entity.MatchDuelEntity;
import com.arcclash.backend.match.entity.MatchDuelSubmissionEntity;
import com.arcclash.backend.match.entity.MatchEntity;
import com.arcclash.backend.match.entity.MatchEventOfferEntity;
import com.arcclash.backend.match.error.MatchDataCorruptionException;
import com.arcclash.backend.match.error.MatchProblem;
import com.arcclash.backend.match.error.MatchProblemException;
import com.arcclash.backend.match.model.MatchStatus;
import com.arcclash.backend.match.repository.MatchRepository;
import com.arcclash.backend.match.snapshot.GameSnapshotCodec;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.Clock;
import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

/**
 * The human participant's gameplay commands. Each command:
 * <ol>
 *     <li>authorizes the participant token before anything else, including replays, in its own
 *         short transaction that records the token's first use (see {@link MatchAccessService});</li>
 * </ol>
 * and then, in one transaction:
 * <ol>
 *     <li>locks the match row, serializing all commands on this match across instances;</li>
 *     <li>rejects legacy matches;</li>
 *     <li>if the named position was already filled with the same content, it is an idempotent
 *         replay and nothing changes; with different content it is {@code already-submitted};</li>
 *     <li>checks the phase and that the position is the current one ({@code stale-position});</li>
 *     <li>validates through the domain rules and applies; CPU turns that become due run in the
 *         same transaction.</li>
 * </ol>
 * A rule violation rolls the transaction back, so rejected commands consume nothing. A token that
 * has authorized a request can never be replaced afterwards, so the authorization cannot become
 * stale while the command waits for the lock.
 */
@Service
public class MatchCommandService {
    private final MatchAccessService access;
    private final MatchRepository matches;
    private final MatchStateStore store;
    private final MatchProgression progression;
    private final MatchDuelCoordinator coordinator;
    private final GameSnapshotCodec codec;
    private final RandomSource random;
    private final Clock clock;
    private final TransactionTemplate transactions;
    private final ExpansionMatchFlow expansion;
    private final ObjectProvider<MatchCompletionListener> completionListeners;

    public MatchCommandService(MatchAccessService access, MatchRepository matches, MatchStateStore store,
                               MatchProgression progression, MatchDuelCoordinator coordinator, GameSnapshotCodec codec,
                               RandomSource random, Clock clock, TransactionTemplate transactions,
                               ExpansionMatchFlow expansion, ObjectProvider<MatchCompletionListener> completionListeners) {
        this.expansion = expansion;
        this.completionListeners = completionListeners;
        this.access = access;
        this.matches = matches;
        this.store = store;
        this.progression = progression;
        this.coordinator = coordinator;
        this.codec = codec;
        this.random = random;
        this.clock = clock;
        this.transactions = transactions;
    }

    public record DraftPick(int setNumber, int pickNumber, String characterId) {
    }

    public record MagicSelectionCommand(int setNumber, List<String> magicIds) {
    }

    public record EventChoice(int setNumber, int duelNumber, String eventId) {
    }

    public record DuelSubmission(int setNumber, int duelNumber, String characterId, Stance stance, String magicId) {
    }

    public ParticipantAccess draftPick(UUID matchId, String authorization, DraftPick command) {
        return execute(matchId, authorization, (caller, state) -> draftPick(caller, state, command));
    }

    private ParticipantAccess draftPick(ParticipantAccess caller, MatchState state, DraftPick command) {
        UUID matchId = state.matchId();
        PlayerSide human = caller.seat();

        var existing = state.pick(human, command.setNumber(), command.pickNumber());
        if (existing.isPresent()) {
            return replayOrConflict(caller, existing.get().getCharacterId().equals(command.characterId()));
        }
        requirePhase(state, MatchStatus.DRAFTING);
        int set = state.currentSetNumber();
        int nextPick = state.picks(human, set).size() + 1;
        if (command.setNumber() != set || command.pickNumber() != nextPick) {
            throw new MatchProblemException(MatchProblem.STALE_POSITION);
        }
        List<String> offered = state.offeredIds(human, set);
        List<String> pending = state.offerIds(human, set, nextPick);
        if (pending.size() != DraftSystem.OFFER_SIZE) {
            throw new MatchDataCorruptionException("match " + matchId + " has no stored offer for the current pick");
        }
        if (state.isExpansion()) {
            QuickDuelRulesV3.requireOffered(pending, command.characterId()); // throws character-not-offered
        } else {
            CharacterRoster roster = CharacterRoster.restore(state.draftedCharacters(human, set), List.of());
            DraftSystem draft = DraftSystem.resumeWithPendingOffer(state.deck(human).characters(), roster,
                    offered.subList(0, offered.size() - pending.size()), pending, random);
            draft.choice(command.characterId()); // throws character-not-offered
        }
        store.addPick(state, new MatchDraftPickEntity(matchId, human, set, nextPick, command.characterId()));
        progression.afterHumanDraftPick(state, human);
        return caller;
    }

    public ParticipantAccess selectMagic(UUID matchId, String authorization, MagicSelectionCommand command) {
        return execute(matchId, authorization, (caller, state) -> selectMagic(caller, state, command));
    }

    private ParticipantAccess selectMagic(ParticipantAccess caller, MatchState state, MagicSelectionCommand command) {
        PlayerSide human = caller.seat();
        List<String> requested = command.magicIds() == null ? List.of() : command.magicIds();

        List<String> existing = state.magicSelection(human, command.setNumber());
        if (!existing.isEmpty()) {
            return replayOrConflict(caller, requested.size() == existing.size()
                    && new HashSet<>(requested).equals(new HashSet<>(existing)));
        }
        requirePhase(state, MatchStatus.MAGIC_SELECTION);
        int set = state.currentSetNumber();
        if (command.setNumber() != set) {
            throw new MatchProblemException(MatchProblem.STALE_POSITION);
        }
        List<String> selected;
        if (state.isExpansion()) {
            selected = QuickDuelRulesV3.selectMagic(state.deckMagicIds(human), requested); // invalid-magic-selection
        } else {
            MagicHand hand = new MagicSelection(state.deck(human).magic()).select(requested); // invalid-magic-selection
            selected = hand.getMagicCards().stream().map(MagicCardDefinition::getId).toList();
        }
        store.addMagicSelection(state, set, human, selected);
        progression.afterHumanMagicSelection(state);
        return caller;
    }

    public ParticipantAccess chooseEvent(UUID matchId, String authorization, EventChoice command) {
        return execute(matchId, authorization, (caller, state) -> chooseEvent(caller, state, command));
    }

    private ParticipantAccess chooseEvent(ParticipantAccess caller, MatchState state, EventChoice command) {
        UUID matchId = state.matchId();
        PlayerSide human = caller.seat();

        List<MatchEventOfferEntity> offer = state.eventOffers(command.setNumber(), command.duelNumber());
        var decided = state.duel(command.setNumber(), command.duelNumber());
        if (decided.isPresent() && !offer.isEmpty() && offer.getFirst().getChooserSide() == human) {
            return replayOrConflict(caller, decided.get().getEventId().equals(command.eventId()));
        }
        requirePhase(state, MatchStatus.EVENT_SELECTION);
        int set = state.currentSetNumber();
        int nextDuel = state.duels(set).size() + 1;
        if (command.setNumber() != set || command.duelNumber() != nextDuel) {
            throw new MatchProblemException(MatchProblem.STALE_POSITION);
        }
        List<MatchEventOfferEntity> pending = state.eventOffers(set, nextDuel);
        if (pending.isEmpty() || pending.getFirst().getChooserSide() != human) {
            throw new MatchDataCorruptionException("match " + matchId + " awaits an event choice without an offer");
        }
        List<String> offeredEvents = pending.stream().map(MatchEventOfferEntity::getEventId).toList();
        if (state.isExpansion()) {
            expansion.startDuel(state, nextDuel, QuickDuelRulesV3.chooseEvent(offeredEvents, command.eventId()));
            return caller;
        }
        BattlefieldEventDefinition event = state.ruleset().eventRules().choose(
                offeredEvents, command.eventId()); // event-not-offered
        progression.startDuel(state, nextDuel, event);
        return caller;
    }

    public ParticipantAccess submitDuel(UUID matchId, String authorization, DuelSubmission command) {
        return execute(matchId, authorization, (caller, state) -> submitDuel(caller, state, command));
    }

    private ParticipantAccess submitDuel(ParticipantAccess caller, MatchState state, DuelSubmission command) {
        UUID matchId = state.matchId();
        PlayerSide human = caller.seat();
        PlayerSide cpuSeat = state.cpuSeat();

        var targeted = state.duel(command.setNumber(), command.duelNumber());
        if (targeted.isPresent()) {
            var own = state.submission(targeted.get(), human);
            if (own.isPresent()) {
                return replayOrConflict(caller,
                        own.get().matches(command.characterId(), command.stance(), command.magicId()));
            }
        }
        requirePhase(state, MatchStatus.AWAITING_DUEL_SUBMISSION);
        MatchDuelEntity duel = state.latestDuel()
                .filter(d -> !d.isResolved())
                .orElseThrow(() -> new MatchDataCorruptionException("match " + matchId + " has no open duel"));
        if (command.setNumber() != duel.getSetNumber() || command.duelNumber() != duel.getDuelNumber()) {
            throw new MatchProblemException(MatchProblem.STALE_POSITION);
        }
        MatchDuelSubmissionEntity cpuSubmission = state.submission(duel, cpuSeat)
                .orElseThrow(() -> new MatchDataCorruptionException("CPU has not committed in match " + matchId));

        if (state.isExpansion()) { // contract v3 (E4): validated, resolved and stored by the expansion flow
            expansion.resolveDuel(state, duel, human, command.characterId(), command.stance(), command.magicId(),
                    cpuSubmission);
            return caller;
        }

        GameMatch game = state.gameMatch(random);
        // Keep the set object: completing a set in a multi-set format replaces game.getCurrentSet().
        DuelSet setScore = game.getCurrentSet();
        DuelCommitment humanCommitment = new DuelCommitment(state.roster(human), state.hand(human),
                new DuelChoice(command.characterId(), command.stance()), command.magicId());
        DuelCommitment cpuCommitment = new DuelCommitment(state.roster(cpuSeat), state.hand(cpuSeat),
                new DuelChoice(cpuSubmission.getCharacterId(), cpuSubmission.getStance()), cpuSubmission.getMagicId());
        BattlefieldEventDefinition event = state.ruleset().eventRules().find(duel.getEventId());
        Ruleset ruleset = state.ruleset(); // pinned at creation, never the current default
        DuelResolution resolution = human == PlayerSide.PLAYER_ONE
                ? coordinator.playDuel(game, ruleset, random, humanCommitment, cpuCommitment, event)
                : coordinator.playDuel(game, ruleset, random, cpuCommitment, humanCommitment, event); // violations roll back

        OffsetDateTime now = OffsetDateTime.now(clock);
        store.addSubmission(state, new MatchDuelSubmissionEntity(duel, human, command.characterId(), command.stance(),
                command.magicId(), now));
        String playerOneMagic = human == PlayerSide.PLAYER_ONE ? command.magicId() : cpuSubmission.getMagicId();
        String playerTwoMagic = human == PlayerSide.PLAYER_TWO ? command.magicId() : cpuSubmission.getMagicId();
        duel.resolve(resolution.winner(), resolution.tieBreak(), codec.writeResolution(state.ruleset(),
                duel.getEventId(), resolution, playerOneMagic, playerTwoMagic), now);
        state.currentSet().recordScore(setScore);
        progression.afterDuelResolved(state, duel, game);
        return caller;
    }

    /** One command step on the locked, freshly loaded match state of an authorized caller. */
    @FunctionalInterface
    private interface CommandStep {
        ParticipantAccess apply(ParticipantAccess caller, MatchState state);
    }

    private ParticipantAccess execute(UUID matchId, String authorization, CommandStep step) {
        ParticipantAccess caller = access.authorize(matchId, authorization);
        return transactions.execute(status -> {
            MatchState state = lockAndLoad(matchId);
            boolean wasComplete = state.match().getStatus() == MatchStatus.MATCH_COMPLETE;
            ParticipantAccess result = step.apply(caller, state);
            // E9: the completing command's own transaction, so a listener's record is exactly once.
            if (!wasComplete && state.match().getStatus() == MatchStatus.MATCH_COMPLETE) {
                completionListeners.orderedStream().forEach(listener -> listener.matchCompleted(state.match()));
            }
            return result;
        });
    }

    private MatchState lockAndLoad(UUID matchId) {
        MatchEntity match = matches.findByIdForUpdate(matchId)
                .orElseThrow(() -> new MatchProblemException(MatchProblem.MATCH_NOT_FOUND));
        if (match.getStatus() == MatchStatus.LEGACY) {
            throw new MatchProblemException(MatchProblem.LEGACY_MATCH);
        }
        return store.load(match);
    }

    private static void requirePhase(MatchState state, MatchStatus expected) {
        MatchStatus status = state.match().getStatus();
        if (status == MatchStatus.MATCH_COMPLETE) {
            throw new MatchProblemException(MatchProblem.MATCH_FINISHED);
        }
        if (status != expected) {
            throw new MatchProblemException(MatchProblem.WRONG_PHASE);
        }
    }

    private static ParticipantAccess replayOrConflict(ParticipantAccess caller, boolean sameContent) {
        if (!sameContent) {
            throw new MatchProblemException(MatchProblem.ALREADY_SUBMITTED);
        }
        return caller;
    }
}
