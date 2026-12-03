package com.arcclash.backend.simulation;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.cpu.CpuDraftContext;
import com.arcclash.backend.game.cpu.CpuDuelContext;
import com.arcclash.backend.game.cpu.CpuEventContext;
import com.arcclash.backend.game.cpu.CpuMagicContext;
import com.arcclash.backend.game.cpu.RevealedAction;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.magic.MagicHand;
import com.arcclash.backend.game.ruleset.Ruleset;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Builds a simulated seat's decision contexts exactly like the server's {@code CpuTurns}
 * (ADR-0003). Every method receives only the seat's own state and public information: the
 * opponent's publicly known deck list and what it revealed in resolved duels. The signatures make
 * it impossible to pass the opponent's offers, roster, magic selection or pending commitment.
 */
final class SeatContexts {

    private SeatContexts() {
    }

    static CpuDraftContext draft(List<CharacterDefinition> ownOffer, CharacterRoster ownRoster) {
        return new CpuDraftContext(ownOffer, ownRoster.getCharacters());
    }

    static CpuMagicContext magic(Deck ownDeck, CharacterRoster ownRoster) {
        return new CpuMagicContext(ownDeck.magic(), ownRoster.getCharacters());
    }

    static CpuEventContext event(PlayerSide own, Ruleset ruleset, List<BattlefieldEventDefinition> publicOptions,
                                 CharacterRoster ownRoster, Deck opponentPublicDeck,
                                 List<RevealedAction> opponentRevealed) {
        Set<String> revealed = new HashSet<>();
        opponentRevealed.forEach(action -> revealed.add(action.fighter().getId()));
        List<CharacterDefinition> candidates = opponentPublicDeck.characters().stream()
                .filter(character -> !revealed.contains(character.getId()))
                .toList();
        return new CpuEventContext(own, ruleset.duelRules(), publicOptions, available(ownRoster), candidates);
    }

    static CpuDuelContext duel(PlayerSide own, Ruleset ruleset, BattlefieldEventDefinition activeEvent,
                               CharacterRoster ownRoster, MagicHand ownHand, List<RevealedAction> opponentRevealed,
                               int ownWins, int opponentWins) {
        List<MagicCardDefinition> availableMagic = ownHand.getMagicCards().stream()
                .filter(card -> !ownHand.getPlayedMagicIds().contains(card.getId()))
                .toList();
        return new CpuDuelContext(own, ruleset.duelRules(), ruleset.synergies(), activeEvent,
                ownRoster.getCharacters(), available(ownRoster), ownRoster.lastPlayed().orElse(null), availableMagic,
                opponentRevealed, ownWins, opponentWins);
    }

    private static List<CharacterDefinition> available(CharacterRoster roster) {
        return roster.getCharacters().stream()
                .filter(character -> !roster.getPlayedCharacterIds().contains(character.getId()))
                .toList();
    }
}
