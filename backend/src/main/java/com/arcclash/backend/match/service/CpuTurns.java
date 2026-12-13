package com.arcclash.backend.match.service;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.cpu.CpuDraftContext;
import com.arcclash.backend.game.cpu.CpuDuelContext;
import com.arcclash.backend.game.cpu.CpuDuelDecision;
import com.arcclash.backend.game.cpu.CpuEventContext;
import com.arcclash.backend.game.cpu.CpuMagicContext;
import com.arcclash.backend.game.cpu.CpuStrategy;
import com.arcclash.backend.game.cpu.RevealedAction;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.magic.MagicHand;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.cpu.DevelopmentCpu;
import com.arcclash.backend.game.v3.cpu.ladder.CpuCommitment;
import com.arcclash.backend.game.v3.cpu.ladder.CpuDraftView;
import com.arcclash.backend.game.v3.cpu.ladder.CpuDuelView;
import com.arcclash.backend.game.v3.cpu.ladder.CpuEventView;
import com.arcclash.backend.game.v3.cpu.ladder.CpuMagicView;
import com.arcclash.backend.game.v3.cpu.ladder.CpuPlayer;
import com.arcclash.backend.game.v3.cpu.ladder.CpuSetState;
import com.arcclash.backend.game.v3.cpu.ladder.LadderCpu;
import com.arcclash.backend.game.v3.cpu.ladder.PublicKnowledge;
import com.arcclash.backend.game.v3.cpu.ladder.RevealedDuel;
import com.arcclash.backend.game.v3.engine.ResolutionV3;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.match.QuickDuelRulesV3;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.match.entity.MatchDuelEntity;
import com.arcclash.backend.match.entity.MatchDuelSubmissionEntity;
import com.arcclash.backend.match.entity.MatchSetEntity;
import com.arcclash.backend.match.error.MatchDataCorruptionException;
import com.arcclash.backend.match.snapshot.ContractV3Codec;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Builds the CPU's decision contexts and asks its strategy.
 *
 * <p><b>Information hiding.</b> This is the only place CPU contexts are built. It reads only:
 * the CPU's own picks, offers, magic selection, remaining fighters and previously played fighter;
 * the match's pinned rules and synergies; the public event offer and active event; the score;
 * the opponent's <em>revealed</em> actions (submissions of resolved duels); and the opponent's
 * publicly known deck list. It never reads the opponent's
 * draft offers or picks, magic selection or a pending submission. In PvE the CPU commits before
 * the human can submit, so the human's choice for that duel does not exist yet.
 *
 * <p>Contract-v3 development matches (E4) use the same boundary for the development CPU
 * ({@link DevelopmentCpu}): its own offer, roster, magic deck and selection, its remaining
 * fighters and unused magic, and the public event or event offer.
 *
 * <p><b>E7 ladder CPUs</b> ({@link LadderCpu}, ADR-0010) receive views built only here, from: the
 * CPU's own deck, offers, picks, magic selection, remaining fighters, unused magic and history; the
 * pinned public collection and synergy rules; the public event or event offer, the score and the
 * priority marker; and the human's <em>resolved</em> duels (fighter, submitted and final stance,
 * magic, result), all of which both players saw at each reveal. The views have no field for the
 * human's deck, offers, picks, magic selection or pending submission, and none of those rows is read
 * here. The CPU still commits before the human can submit.
 */
@Component
public class CpuTurns {
    private final CpuStrategies strategies;
    private final ContractV3Codec codec;

    @Autowired
    public CpuTurns(CpuStrategies strategies, ContractV3Codec codec) {
        this.strategies = strategies;
        this.codec = codec;
    }

    /** For tests of contract-v2 and development-CPU decisions. */
    public CpuTurns(CpuStrategies strategies) {
        this(strategies, new ContractV3Codec());
    }

    private CpuStrategy strategy(MatchState state) {
        return strategies.get(state.participant(state.cpuSeat()).getCpuStrategy());
    }

    public CharacterDefinition chooseDraftPick(MatchState state, int setNumber, List<CharacterDefinition> ownOffer) {
        PlayerSide cpu = state.cpuSeat();
        return strategy(state).chooseDraftPick(new CpuDraftContext(ownOffer, state.draftedCharacters(cpu, setNumber)));
    }

    public List<MagicCardDefinition> chooseMagic(MatchState state) {
        PlayerSide cpu = state.cpuSeat();
        return strategy(state).chooseMagic(new CpuMagicContext(state.deck(cpu).magic(),
                state.draftedCharacters(cpu, state.currentSetNumber())));
    }

    public BattlefieldEventDefinition chooseEvent(MatchState state, List<BattlefieldEventDefinition> publicOptions) {
        PlayerSide cpu = state.cpuSeat();
        return strategy(state).chooseEvent(new CpuEventContext(cpu, state.ruleset().duelRules(), publicOptions,
                availableFighters(state, cpu), opponentCandidateFighters(state, cpu.opponent())));
    }

    public CpuDuelDecision chooseDuel(MatchState state, BattlefieldEventDefinition activeEvent) {
        PlayerSide cpu = state.cpuSeat();
        PlayerSide opponent = cpu.opponent();
        MatchSetEntity set = state.currentSet();
        MagicHand hand = state.hand(cpu);
        List<MagicCardDefinition> availableMagic = hand.getMagicCards().stream()
                .filter(card -> !hand.getPlayedMagicIds().contains(card.getId()))
                .toList();
        List<RevealedAction> revealed = state.revealedActions(opponent, state.currentSetNumber());
        CharacterRoster ownRoster = state.roster(cpu);
        return strategy(state).chooseDuel(new CpuDuelContext(cpu, state.ruleset().duelRules(),
                state.ruleset().synergies(), activeEvent, ownRoster.getCharacters(), availableFighters(state, cpu),
                ownRoster.lastPlayed().orElse(null), availableMagic, revealed, set.wins(cpu), set.wins(opponent)));
    }

    // ================================================================ contract v3 (E4, E7)

    private static String strategyId(MatchState state) {
        return state.participant(state.cpuSeat()).getCpuStrategy();
    }

    /** The E7 ladder CPU of the match, if its pinned strategy is one. */
    private static Optional<CpuPlayer> ladder(MatchState state) {
        return LadderCpu.forId(strategyId(state));
    }

    private static DevelopmentCpu developmentCpu(MatchState state, RandomSource random) {
        String strategy = strategyId(state);
        if (!DevelopmentCpu.ID.equals(strategy)) {
            throw new MatchDataCorruptionException("unknown CPU strategy " + strategy + " for a contract-v3 match");
        }
        return new DevelopmentCpu(random);
    }

    /** The CPU's pick from its own offer, in the current set. */
    public String chooseExpansionDraftPick(MatchState state, List<String> ownOffer, RandomSource random) {
        ExpansionContent content = state.expansion();
        Optional<CpuPlayer> ladder = ladder(state);
        if (ladder.isEmpty()) {
            return developmentCpu(state, random).draftPick(ownOffer.stream().map(content::character).toList()).id();
        }
        PlayerSide cpu = state.cpuSeat();
        int set = state.currentSetNumber();
        Set<String> offered = new LinkedHashSet<>(state.offeredIds(cpu, set));
        offered.addAll(ownOffer);
        CpuDraftView view = new CpuDraftView(knowledge(content), set,
                state.deckCharacterIds(cpu).stream().map(content::character).toList(),
                state.deckMagicIds(cpu).stream().map(content::magic).toList(),
                ownOffer.stream().map(content::character).toList(), ExpansionMatchFlow.roster(state, cpu, set),
                List.copyOf(offered), revealed(state, cpu));
        return ladder.get().draftPick(view, random).id();
    }

    /** The CPU's two magic cards of a set, from its own magic deck and its own drafted roster. */
    public List<String> chooseExpansionMagic(MatchState state, int setNumber, RandomSource random) {
        PlayerSide cpu = state.cpuSeat();
        ExpansionContent content = state.expansion();
        List<SourceDefinition> deckMagic = content.deck(cpu).magicIds().stream().map(content::magic).toList();
        Optional<CpuPlayer> ladder = ladder(state);
        if (ladder.isEmpty()) {
            return developmentCpu(state, random).magic(deckMagic, ExpansionMatchFlow.roster(state, cpu, setNumber));
        }
        return ladder.get().selectMagic(new CpuMagicView(knowledge(content), setNumber, deckMagic,
                ExpansionMatchFlow.roster(state, cpu, setNumber), revealed(state, cpu)), random)
                .stream().map(SourceDefinition::id).toList();
    }

    /** The CPU's choice between two publicly offered events. */
    public String chooseExpansionEvent(MatchState state, List<String> publicOptions, RandomSource random) {
        Optional<CpuPlayer> ladder = ladder(state);
        if (ladder.isEmpty()) {
            return developmentCpu(state, random).chooseEvent(publicOptions);
        }
        ExpansionContent content = state.expansion();
        return ladder.get().chooseEvent(new CpuEventView(knowledge(content), setState(state),
                publicOptions.stream().map(content::event).toList()), random).id();
    }

    /** The CPU's secret commitment: its own remaining fighters and unused magic under the public event. */
    public DevelopmentCpu.Decision chooseExpansionDuel(MatchState state, String publicEventId, RandomSource random) {
        PlayerSide cpu = state.cpuSeat();
        ExpansionContent content = state.expansion();
        Optional<CpuPlayer> ladder = ladder(state);
        if (ladder.isPresent()) {
            CpuCommitment commitment = ladder.get().commit(new CpuDuelView(knowledge(content), setState(state),
                    content.event(publicEventId)), random);
            return new DevelopmentCpu.Decision(commitment.fighter().id(), commitment.stance(), commitment.magicId());
        }
        QuickDuelRulesV3.OwnSet own = ExpansionMatchFlow.ownSet(state, cpu);
        List<CharacterCard> remaining = own.roster().stream().filter(id -> !own.played().contains(id))
                .map(content::character).toList();
        List<SourceDefinition> unusedMagic = own.selectedMagic().stream().filter(id -> !own.usedMagic().contains(id))
                .map(content::magic).toList();
        return developmentCpu(state, random).duel(content.event(publicEventId), remaining, unusedMagic);
    }

    private static PublicKnowledge knowledge(ExpansionContent content) {
        return new PublicKnowledge(content.ruleset(), content.synergies());
    }

    /**
     * The CPU's current set: its own roster, remaining fighters, unused magic and history; the score
     * and the marker; the human's resolved duels. Nothing of the human's that is still hidden.
     */
    private CpuSetState setState(MatchState state) {
        PlayerSide cpu = state.cpuSeat();
        ExpansionContent content = state.expansion();
        int set = state.currentSetNumber();
        QuickDuelRulesV3.OwnSet own = ExpansionMatchFlow.ownSet(state, cpu);
        List<CharacterCard> remaining = own.roster().stream().filter(id -> !own.played().contains(id))
                .map(content::character).toList();
        List<SourceDefinition> unusedMagic = own.selectedMagic().stream().filter(id -> !own.usedMagic().contains(id))
                .map(content::magic).toList();
        List<HistoryEntry> history = new ArrayList<>();
        String previousEvent = null;
        for (MatchDuelEntity duel : resolvedInOrder(state)) {
            if (duel.getSetNumber() != set) {
                continue;
            }
            MatchDuelSubmissionEntity mine = submission(state, duel, cpu);
            ResolutionV3 resolution = codec.readResolution(duel.getResolution()).resolution();
            history.add(new HistoryEntry(content.character(mine.getCharacterId()).faction(),
                    resolution.side(cpu).finalStance(), duel.getWinnerSide() == cpu ? DuelResult.WON : DuelResult.LOST));
            previousEvent = duel.getEventId();
        }
        MatchSetEntity score = state.currentSet();
        return new CpuSetState(cpu, set, history.size() + 1, score.wins(cpu), score.wins(cpu.opponent()),
                score.toDomain().getPriorityHolder(), ExpansionMatchFlow.roster(state, cpu, set), remaining,
                unusedMagic, history, previousEvent, revealed(state, cpu));
    }

    /**
     * The human's resolved duels of the whole match, oldest first: what both players saw at each
     * reveal (fighter, submitted stance, final stance from the stored resolution, magic, result).
     */
    private List<RevealedDuel> revealed(MatchState state, PlayerSide cpu) {
        PlayerSide opponent = cpu.opponent();
        ExpansionContent content = state.expansion();
        List<RevealedDuel> revealed = new ArrayList<>();
        for (MatchDuelEntity duel : resolvedInOrder(state)) {
            MatchDuelSubmissionEntity theirs = submission(state, duel, opponent);
            ResolutionV3 resolution = codec.readResolution(duel.getResolution()).resolution();
            revealed.add(new RevealedDuel(duel.getSetNumber(), duel.getDuelNumber(), duel.getEventId(),
                    content.character(theirs.getCharacterId()), theirs.getStance(),
                    resolution.side(opponent).finalStance(), theirs.getMagicId(), duel.getWinnerSide() == opponent));
        }
        return revealed;
    }

    private static List<MatchDuelEntity> resolvedInOrder(MatchState state) {
        return state.duels().stream().filter(MatchDuelEntity::isResolved)
                .sorted(Comparator.comparingInt(MatchDuelEntity::getSetNumber)
                        .thenComparingInt(MatchDuelEntity::getDuelNumber))
                .toList();
    }

    private static MatchDuelSubmissionEntity submission(MatchState state, MatchDuelEntity duel, PlayerSide side) {
        return state.submission(duel, side)
                .orElseThrow(() -> new MatchDataCorruptionException("resolved duel without a submission"));
    }

    private static List<CharacterDefinition> availableFighters(MatchState state, PlayerSide side) {
        CharacterRoster roster = state.roster(side);
        return roster.getCharacters().stream()
                .filter(character -> !roster.getPlayedCharacterIds().contains(character.getId()))
                .toList();
    }

    /** Public estimate: the opponent's deck list minus fighters it has revealed this set. */
    private static List<CharacterDefinition> opponentCandidateFighters(MatchState state, PlayerSide opponent) {
        Set<String> revealed = new HashSet<>();
        state.revealedActions(opponent, state.currentSetNumber()).forEach(a -> revealed.add(a.fighter().getId()));
        return state.deck(opponent).characters().stream().filter(c -> !revealed.contains(c.getId())).toList();
    }
}
