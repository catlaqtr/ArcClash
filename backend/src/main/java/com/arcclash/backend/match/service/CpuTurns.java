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
import com.arcclash.backend.game.v3.match.QuickDuelRulesV3;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.match.entity.MatchSetEntity;
import com.arcclash.backend.match.error.MatchDataCorruptionException;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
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
 */
@Component
public class CpuTurns {
    private final CpuStrategies strategies;

    public CpuTurns(CpuStrategies strategies) {
        this.strategies = strategies;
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

    // ================================================================ contract v3 (E4)

    private static DevelopmentCpu developmentCpu(MatchState state, RandomSource random) {
        String strategy = state.participant(state.cpuSeat()).getCpuStrategy();
        if (!DevelopmentCpu.ID.equals(strategy)) {
            throw new MatchDataCorruptionException("unknown CPU strategy " + strategy + " for a contract-v3 match");
        }
        return new DevelopmentCpu(random);
    }

    /** The CPU's pick from its own offer. */
    public String chooseExpansionDraftPick(MatchState state, List<String> ownOffer, RandomSource random) {
        ExpansionContent content = state.expansion();
        return developmentCpu(state, random).draftPick(ownOffer.stream().map(content::character).toList()).id();
    }

    /** The CPU's two magic cards of a set, from its own magic deck and its own drafted roster. */
    public List<String> chooseExpansionMagic(MatchState state, int setNumber, RandomSource random) {
        PlayerSide cpu = state.cpuSeat();
        ExpansionContent content = state.expansion();
        return developmentCpu(state, random).magic(content.deck(cpu).magicIds().stream().map(content::magic).toList(),
                ExpansionMatchFlow.roster(state, cpu, setNumber));
    }

    /** The CPU's choice between two publicly offered events. */
    public String chooseExpansionEvent(MatchState state, List<String> publicOptions, RandomSource random) {
        return developmentCpu(state, random).chooseEvent(publicOptions);
    }

    /** The CPU's secret commitment: its own remaining fighters and unused magic under the public event. */
    public DevelopmentCpu.Decision chooseExpansionDuel(MatchState state, String publicEventId, RandomSource random) {
        PlayerSide cpu = state.cpuSeat();
        ExpansionContent content = state.expansion();
        QuickDuelRulesV3.OwnSet own = ExpansionMatchFlow.ownSet(state, cpu);
        List<CharacterCard> remaining = own.roster().stream().filter(id -> !own.played().contains(id))
                .map(content::character).toList();
        List<SourceDefinition> unusedMagic = own.selectedMagic().stream().filter(id -> !own.usedMagic().contains(id))
                .map(content::magic).toList();
        return developmentCpu(state, random).duel(content.event(publicEventId), remaining, unusedMagic);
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
