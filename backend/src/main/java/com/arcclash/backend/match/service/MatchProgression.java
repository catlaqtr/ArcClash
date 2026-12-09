package com.arcclash.backend.match.service;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.character.DraftSystem;
import com.arcclash.backend.game.cpu.CpuDuelDecision;
import com.arcclash.backend.game.duel.DuelSet;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.event.EventRules;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.match.GameMatch;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.match.entity.MatchDraftOfferEntity;
import com.arcclash.backend.match.entity.MatchDraftPickEntity;
import com.arcclash.backend.match.entity.MatchDuelEntity;
import com.arcclash.backend.match.entity.MatchDuelSubmissionEntity;
import com.arcclash.backend.match.entity.MatchEventOfferEntity;
import com.arcclash.backend.match.entity.MatchSetEntity;
import com.arcclash.backend.match.model.MatchStatus;
import org.springframework.stereotype.Component;

import java.time.Clock;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * The server-authoritative match state machine. Each method runs inside the transaction of the
 * human command (or match creation) that makes the step due, performs every CPU action that
 * becomes due, and stops at the next point where the human must act. Every random outcome is
 * persisted before it is shown, so retries and reloads never re-roll anything.
 *
 * <pre>
 * create → [set start: CPU drafts 5, human offer 1] DRAFTING
 * DRAFTING --5th pick--> [CPU selects magic] MAGIC_SELECTION
 * MAGIC_SELECTION --select--> [random duel-1 event, CPU commits] AWAITING_DUEL_SUBMISSION
 * AWAITING_DUEL_SUBMISSION --submit--> [resolve, score]
 *     set won, match won        → MATCH_COMPLETE
 *     set won, match continues  → [next set start] DRAFTING   (multi-set; Championship not offered yet)
 *     otherwise: loser gets 2 events (never the previous one)
 *         CPU lost   → [CPU chooses, CPU commits] AWAITING_DUEL_SUBMISSION
 *         human lost → EVENT_SELECTION --choose--> [CPU commits] AWAITING_DUEL_SUBMISSION
 * </pre>
 */
@Component
public class MatchProgression {
    private final MatchStateStore store;
    private final CpuTurns cpu;
    private final RandomSource random;
    private final Clock clock;
    private final ExpansionMatchFlow expansion;

    public MatchProgression(MatchStateStore store, CpuTurns cpu, RandomSource random, Clock clock,
                            ExpansionMatchFlow expansion) {
        this.store = store;
        this.cpu = cpu;
        this.random = random;
        this.clock = clock;
        this.expansion = expansion;
    }

    private OffsetDateTime now() {
        return OffsetDateTime.now(clock);
    }

    /** Starts a set: random initial priority holder, full CPU draft, the human's first offer. */
    public void startSet(MatchState state, int setNumber) {
        if (state.isExpansion()) { // contract v3: same states, expansion content (E4)
            expansion.startSet(state, setNumber);
            return;
        }
        PlayerSide initialHolder = DuelSet.withRandomPriority(random).getPriorityHolder();
        store.addSet(state, new MatchSetEntity(state.matchId(), setNumber, initialHolder));
        if (setNumber > 1) {
            state.match().startSet(setNumber, now());
        }
        PlayerSide cpuSeat = state.cpuSeat();
        for (int pick = 1; pick <= DraftSystem.PICKS_PER_SET; pick++) {
            List<CharacterDefinition> offer = createOffer(state, cpuSeat, setNumber, pick);
            CharacterDefinition chosen = cpu.chooseDraftPick(state, setNumber, offer);
            store.addPick(state, new MatchDraftPickEntity(state.matchId(), cpuSeat, setNumber, pick, chosen.getId()));
        }
        createOffer(state, cpuSeat.opponent(), setNumber, 1);
    }

    /** After a human pick: next offer, or (after the 5th) CPU magic selection and magic phase. */
    public void afterHumanDraftPick(MatchState state, PlayerSide human) {
        if (state.isExpansion()) { // contract v3: same states, expansion content (E4)
            expansion.afterHumanDraftPick(state, human);
            return;
        }
        int set = state.currentSetNumber();
        int picks = state.picks(human, set).size();
        if (picks < DraftSystem.PICKS_PER_SET) {
            createOffer(state, human, set, picks + 1);
            state.match().touch(now());
            return;
        }
        List<MagicCardDefinition> cpuMagic = cpu.chooseMagic(state);
        store.addMagicSelection(state, set, state.cpuSeat(), cpuMagic.stream().map(MagicCardDefinition::getId).toList());
        state.match().moveTo(MatchStatus.MAGIC_SELECTION, now());
    }

    /** After the human's magic selection: the random public event for duel 1, then the duel. */
    public void afterHumanMagicSelection(MatchState state) {
        if (state.isExpansion()) { // contract v3: same states, expansion content (E4)
            expansion.afterHumanMagicSelection(state);
            return;
        }
        BattlefieldEventDefinition first = state.ruleset().eventRules().firstEvent(random);
        store.addEventOffers(state, List.of(
                new MatchEventOfferEntity(state.matchId(), state.currentSetNumber(), 1, null, 1, first.getId())));
        startDuel(state, 1, first);
    }

    /** Opens a duel with its public event; the CPU commits its secret choice immediately. */
    public void startDuel(MatchState state, int duelNumber, BattlefieldEventDefinition event) {
        DuelSet set = state.currentSet().toDomain();
        MatchDuelEntity duel = new MatchDuelEntity(state.matchId(), state.currentSetNumber(), duelNumber,
                event.getId(), set.getPriorityHolder());
        store.addDuel(state, duel);
        CpuDuelDecision decision = cpu.chooseDuel(state, event);
        store.addSubmission(state, new MatchDuelSubmissionEntity(duel, state.cpuSeat(), decision.fighter().getId(),
                decision.stance(), decision.magicId(), now()));
        state.match().moveTo(MatchStatus.AWAITING_DUEL_SUBMISSION, now());
    }

    /** After a resolved duel whose score is already recorded: complete set/match or offer events. */
    public void afterDuelResolved(MatchState state, MatchDuelEntity duel, GameMatch game) {
        if (state.isExpansion()) { // contract v3: same states, expansion content (E4)
            expansion.afterDuelResolved(state, duel, game);
            return;
        }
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
        EventRules eventRules = state.ruleset().eventRules();
        List<BattlefieldEventDefinition> options = eventRules.offerAfterDuel(duel.getEventId(), random);
        List<MatchEventOfferEntity> rows = new ArrayList<>();
        for (int i = 0; i < options.size(); i++) {
            rows.add(new MatchEventOfferEntity(state.matchId(), set.getSetNumber(), nextDuel, loser, i + 1,
                    options.get(i).getId()));
        }
        store.addEventOffers(state, rows);
        if (loser == state.cpuSeat()) {
            startDuel(state, nextDuel, cpu.chooseEvent(state, options));
        } else {
            state.match().moveTo(MatchStatus.EVENT_SELECTION, now());
        }
    }

    /** Generates and stores the next private draft offer for a player (never re-offering in a set). */
    private List<CharacterDefinition> createOffer(MatchState state, PlayerSide side, int setNumber, int pickNumber) {
        CharacterRoster roster = CharacterRoster.restore(state.draftedCharacters(side, setNumber), List.of());
        DraftSystem draft = DraftSystem.resume(state.deck(side).characters(), roster,
                state.offeredIds(side, setNumber), random);
        List<CharacterDefinition> offer = draft.draft();
        List<MatchDraftOfferEntity> rows = new ArrayList<>();
        for (int i = 0; i < offer.size(); i++) {
            rows.add(new MatchDraftOfferEntity(state.matchId(), side, setNumber, pickNumber, offer.get(i).getId(), i + 1));
        }
        store.addOffers(state, rows);
        return offer;
    }
}
