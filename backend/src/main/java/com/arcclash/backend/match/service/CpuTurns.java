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
import com.arcclash.backend.match.entity.MatchSetEntity;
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
