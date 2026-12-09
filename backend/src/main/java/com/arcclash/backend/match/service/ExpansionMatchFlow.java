package com.arcclash.backend.match.service;

import com.arcclash.backend.game.duel.DuelSet;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.match.GameMatch;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.rules.GameRuleException;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.cpu.DevelopmentCpu;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.DuelSetupV3;
import com.arcclash.backend.game.v3.engine.ResolutionV3;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.match.QuickDuelRulesV3;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.match.entity.MatchDraftOfferEntity;
import com.arcclash.backend.match.entity.MatchDraftPickEntity;
import com.arcclash.backend.match.entity.MatchDuelEntity;
import com.arcclash.backend.match.entity.MatchDuelSubmissionEntity;
import com.arcclash.backend.match.entity.MatchEventOfferEntity;
import com.arcclash.backend.match.entity.MatchSetEntity;
import com.arcclash.backend.match.error.MatchDataCorruptionException;
import com.arcclash.backend.match.model.MatchStatus;
import com.arcclash.backend.match.snapshot.ContractV3Codec;
import org.springframework.stereotype.Component;

import java.time.Clock;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * The match flow of contract-v3 matches (E4): the same server-authoritative state machine as
 * {@link MatchProgression} (LOCKED Quick Duel rules, every random outcome persisted before it is
 * shown), with the expansion's content, synergy selection ({@code SynergyEngine}), submission checks
 * and resolution ({@code DuelEngineV3}). Contract-v2 matches never reach this class.
 *
 * <p><b>CPU information boundary</b> (ADR-0003, ADR-0005): the development CPU's inputs are built
 * here from its own offer, roster, magic and remaining fighters and the public event only.
 */
@Component
public class ExpansionMatchFlow {
    private final MatchStateStore store;
    private final RandomSource random;
    private final Clock clock;
    private final ContractV3Codec codec;
    private final DuelEngineV3 engine = new DuelEngineV3();

    public ExpansionMatchFlow(MatchStateStore store, RandomSource random, Clock clock, ContractV3Codec codec) {
        this.store = store;
        this.random = random;
        this.clock = clock;
        this.codec = codec;
    }

    private OffsetDateTime now() {
        return OffsetDateTime.now(clock);
    }

    private DevelopmentCpu cpu(MatchState state) {
        String strategy = state.participant(state.cpuSeat()).getCpuStrategy();
        if (!DevelopmentCpu.ID.equals(strategy)) {
            throw new MatchDataCorruptionException("unknown CPU strategy " + strategy + " for a contract-v3 match");
        }
        return new DevelopmentCpu(random);
    }

    // ================================================================ progression

    /** Starts a set: random initial priority holder, full CPU draft, the human's first offer. */
    public void startSet(MatchState state, int setNumber) {
        PlayerSide initialHolder = DuelSet.withRandomPriority(random).getPriorityHolder();
        store.addSet(state, new MatchSetEntity(state.matchId(), setNumber, initialHolder));
        if (setNumber > 1) {
            state.match().startSet(setNumber, now());
        }
        PlayerSide cpuSeat = state.cpuSeat();
        ExpansionContent content = state.expansion();
        for (int pick = 1; pick <= QuickDuelRulesV3.PICKS_PER_SET; pick++) {
            List<String> offer = createOffer(state, cpuSeat, setNumber, pick);
            CharacterCard chosen = cpu(state).draftPick(offer.stream().map(content::character).toList());
            store.addPick(state, new MatchDraftPickEntity(state.matchId(), cpuSeat, setNumber, pick, chosen.id()));
        }
        createOffer(state, cpuSeat.opponent(), setNumber, 1);
    }

    /** After a human pick: the next offer, or (after the fifth) the CPU's magic and the magic phase. */
    public void afterHumanDraftPick(MatchState state, PlayerSide human) {
        int set = state.currentSetNumber();
        int picks = state.picks(human, set).size();
        if (picks < QuickDuelRulesV3.PICKS_PER_SET) {
            createOffer(state, human, set, picks + 1);
            state.match().touch(now());
            return;
        }
        PlayerSide cpuSeat = state.cpuSeat();
        ExpansionContent content = state.expansion();
        List<String> magic = cpu(state).magic(content.deck(cpuSeat).magicIds().stream().map(content::magic).toList(),
                roster(state, cpuSeat, set));
        store.addMagicSelection(state, set, cpuSeat, magic);
        state.match().moveTo(MatchStatus.MAGIC_SELECTION, now());
    }

    /** After the human's magic selection: the random public event of duel 1, then the duel. */
    public void afterHumanMagicSelection(MatchState state) {
        String first = QuickDuelRulesV3.firstEvent(state.expansion().eventIds(), random);
        store.addEventOffers(state, List.of(
                new MatchEventOfferEntity(state.matchId(), state.currentSetNumber(), 1, null, 1, first)));
        startDuel(state, 1, first);
    }

    /** Opens a duel with its public event; the CPU commits its secret choice immediately. */
    public void startDuel(MatchState state, int duelNumber, String eventId) {
        DuelSet set = state.currentSet().toDomain();
        MatchDuelEntity duel = new MatchDuelEntity(state.matchId(), state.currentSetNumber(), duelNumber, eventId,
                set.getPriorityHolder());
        store.addDuel(state, duel);
        PlayerSide cpuSeat = state.cpuSeat();
        ExpansionContent content = state.expansion();
        QuickDuelRulesV3.OwnSet own = ownSet(state, cpuSeat);
        List<CharacterCard> remaining = own.roster().stream().filter(id -> !own.played().contains(id))
                .map(content::character).toList();
        List<SourceDefinition> unusedMagic = own.selectedMagic().stream().filter(id -> !own.usedMagic().contains(id))
                .map(content::magic).toList();
        DevelopmentCpu.Decision decision = cpu(state).duel(content.event(eventId), remaining, unusedMagic);
        store.addSubmission(state, new MatchDuelSubmissionEntity(duel, cpuSeat, decision.fighterId(), decision.stance(),
                decision.magicId(), now()));
        state.match().moveTo(MatchStatus.AWAITING_DUEL_SUBMISSION, now());
    }

    /** After a resolved duel whose score is recorded: complete the set or match, or offer events. */
    public void afterDuelResolved(MatchState state, MatchDuelEntity duel, GameMatch game) {
        MatchSetEntity set = state.currentSet();
        if (set.getWinnerSide() != null) {
            if (game.isFinished()) {
                state.match().complete(game.getWinner(), now());
            } else {
                startSet(state, set.getSetNumber() + 1);
            }
            return;
        }
        PlayerSide loser = duel.getWinnerSide().opponent();
        int nextDuel = duel.getDuelNumber() + 1;
        List<String> options = QuickDuelRulesV3.eventOffer(state.expansion().eventIds(), duel.getEventId(), random);
        List<MatchEventOfferEntity> rows = new ArrayList<>();
        for (int i = 0; i < options.size(); i++) {
            rows.add(new MatchEventOfferEntity(state.matchId(), set.getSetNumber(), nextDuel, loser, i + 1, options.get(i)));
        }
        store.addEventOffers(state, rows);
        if (loser == state.cpuSeat()) {
            startDuel(state, nextDuel, cpu(state).chooseEvent(options));
        } else {
            state.match().moveTo(MatchStatus.EVENT_SELECTION, now());
        }
    }

    private List<String> createOffer(MatchState state, PlayerSide side, int setNumber, int pickNumber) {
        List<String> offer = QuickDuelRulesV3.draftOffer(state.deckCharacterIds(side), state.offeredIds(side, setNumber),
                random);
        List<MatchDraftOfferEntity> rows = new ArrayList<>();
        for (int i = 0; i < offer.size(); i++) {
            rows.add(new MatchDraftOfferEntity(state.matchId(), side, setNumber, pickNumber, offer.get(i), i + 1));
        }
        store.addOffers(state, rows);
        return offer;
    }

    // ================================================================ duel resolution

    /**
     * Validates the human's secret commitment (nothing is stored or drawn before), resolves the duel
     * once with both sides' synergies, stores the submission and the format-3 resolution with every
     * random outcome, records the score and moves on. A rule violation rolls everything back.
     */
    public void resolveDuel(MatchState state, MatchDuelEntity duel, PlayerSide human, String characterId, Stance stance,
                            String magicId, MatchDuelSubmissionEntity cpuSubmission) {
        ExpansionContent content = state.expansion();
        PlayerSide cpuSeat = state.cpuSeat();
        SourceDefinition event = content.event(duel.getEventId());
        QuickDuelRulesV3.Commitment humanCommitment = QuickDuelRulesV3.validate(content.ruleset(), ownSet(state, human),
                event, characterId, stance, magicId);
        QuickDuelRulesV3.Commitment cpuCommitment;
        try {
            cpuCommitment = QuickDuelRulesV3.validate(content.ruleset(), ownSet(state, cpuSeat), event,
                    cpuSubmission.getCharacterId(), cpuSubmission.getStance(), cpuSubmission.getMagicId());
        } catch (GameRuleException e) {
            throw new MatchDataCorruptionException("the stored CPU commitment of match " + state.matchId() + " is illegal", e);
        }

        GameMatch game = state.gameMatch(random);
        // Keep the set object: completing a set in a multi-set format replaces game.getCurrentSet().
        DuelSet setScore = game.getCurrentSet();
        int set = state.currentSetNumber();
        SideSetup humanSide = side(state, human, set, humanCommitment, setScore);
        SideSetup cpuSide = side(state, cpuSeat, set, cpuCommitment, setScore);
        DuelSetupV3 setup = new DuelSetupV3(content.ruleset().counterBonus(), event,
                human == PlayerSide.PLAYER_ONE ? humanSide : cpuSide,
                human == PlayerSide.PLAYER_ONE ? cpuSide : humanSide,
                duel.getDuelNumber(), setScore.getPriorityHolder());
        if (setScore.getPriorityHolder() != duel.getPriorityHolder()) {
            throw new MatchDataCorruptionException("priority marker of match " + state.matchId() + " is inconsistent");
        }
        ResolutionV3 resolution = engine.resolve(setup, random);
        setScore.recordWin(resolution.winner());
        if (setScore.isFinished()) {
            game.completeSet();
        }

        OffsetDateTime now = now();
        store.addSubmission(state, new MatchDuelSubmissionEntity(duel, human, characterId, stance, magicId, now));
        duel.resolve(resolution.winner(), resolution.tieBreak(),
                codec.writeResolution(duel.getEventId(), duel.getDuelNumber(), resolution), now);
        state.currentSet().recordScore(setScore);
        afterDuelResolved(state, duel, game);
    }

    private SideSetup side(MatchState state, PlayerSide side, int set, QuickDuelRulesV3.Commitment commitment,
                           DuelSet score) {
        int wins = side == PlayerSide.PLAYER_ONE ? score.getPlayerOneWins() : score.getPlayerTwoWins();
        return QuickDuelRulesV3.side(state.expansion().synergies(), commitment, roster(state, side, set),
                history(state, side, set), wins);
    }

    // ================================================================ one side's own data

    /** The side's own state in the current set. */
    public QuickDuelRulesV3.OwnSet ownSet(MatchState state, PlayerSide side) {
        int set = state.currentSetNumber();
        List<MatchDuelSubmissionEntity> resolved = state.resolvedSubmissions(side, set);
        return new QuickDuelRulesV3.OwnSet(
                state.picks(side, set).stream().map(MatchDraftPickEntity::getCharacterId).toList(),
                resolved.stream().map(MatchDuelSubmissionEntity::getCharacterId).toList(),
                state.magicSelection(side, set),
                resolved.stream().map(MatchDuelSubmissionEntity::getMagicId).filter(Objects::nonNull).toList());
    }

    /** The side's drafted characters in a set, in pick order (consumed ones included). */
    public List<CharacterCard> roster(MatchState state, PlayerSide side, int set) {
        ExpansionContent content = state.expansion();
        return state.picks(side, set).stream().map(p -> content.character(p.getCharacterId())).toList();
    }

    /**
     * The side's own resolved duels of a set, oldest first: its fighter's faction, its final stance
     * (from the stored resolution) and its result. All of it was revealed when each duel resolved.
     */
    public List<HistoryEntry> history(MatchState state, PlayerSide side, int set) {
        ExpansionContent content = state.expansion();
        List<HistoryEntry> history = new ArrayList<>();
        List<MatchDuelEntity> inPlayOrder = new ArrayList<>(state.duels(set));
        inPlayOrder.sort(java.util.Comparator.comparingInt(MatchDuelEntity::getDuelNumber));
        for (MatchDuelEntity duel : inPlayOrder) {
            if (!duel.isResolved()) {
                continue;
            }
            MatchDuelSubmissionEntity own = state.submission(duel, side)
                    .orElseThrow(() -> new MatchDataCorruptionException("resolved duel without a submission"));
            ResolutionV3 resolution = codec.readResolution(duel.getResolution()).resolution();
            history.add(new HistoryEntry(content.character(own.getCharacterId()).faction(),
                    resolution.side(side).finalStance(), duel.getWinnerSide() == side ? DuelResult.WON : DuelResult.LOST));
        }
        return history;
    }
}
