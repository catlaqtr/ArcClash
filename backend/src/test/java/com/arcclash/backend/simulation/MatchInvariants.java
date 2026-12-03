package com.arcclash.backend.simulation;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.DuelSet;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.ruleset.StarterContent;
import com.arcclash.backend.simulation.MatchRecord.DuelRecord;
import com.arcclash.backend.simulation.MatchRecord.SeatRecord;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Checks the LOCKED rules on every simulated match, so a harness bug can never silently produce
 * statistics about a game that the server would not play.
 */
final class MatchInvariants {

    private MatchInvariants() {
    }

    static void check(MatchRecord record, StarterContent content) {
        Deck deck = content.deck();
        for (PlayerSide side : PlayerSide.values()) {
            checkDraftAndMagic(record.seats().get(side), deck, side);
        }
        List<DuelRecord> duels = record.duels();
        require(duels.size() >= DuelSet.WINS_TO_WIN_SET && duels.size() <= 2 * DuelSet.WINS_TO_WIN_SET - 1,
                "a Quick Duel set lasts 3 to 5 duels");
        int[] wins = new int[2];
        PlayerSide holder = record.initialPriorityHolder();
        Set<String> pool = new HashSet<>();
        content.ruleset().events().forEach(event -> pool.add(event.getId()));
        for (PlayerSide side : PlayerSide.values()) {
            Set<String> fighters = new HashSet<>();
            Set<String> magic = new HashSet<>();
            SeatRecord seat = record.seats().get(side);
            for (DuelRecord duel : duels) {
                MatchRecord.Commitment commitment = duel.commitments().get(side);
                require(seat.picks().contains(commitment.fighter()), "fighter must be from the own roster");
                require(fighters.add(commitment.fighter().getId()), "a fighter plays at most once per set");
                require(commitment.fighter().getId().equals(duel.resolution().fighter(side).characterId()),
                        "the resolution must use the committed fighter");
                if (commitment.magic() != null) {
                    require(seat.magic().contains(commitment.magic()), "magic must be selected for the set");
                    require(magic.add(commitment.magic().getId()), "each selected magic is used at most once");
                }
            }
        }
        BattlefieldEventDefinition previous = null;
        PlayerSide previousLoser = null;
        for (DuelRecord duel : duels) {
            require(pool.contains(duel.event().getId()), "event must be in the pinned pool");
            if (previous == null) {
                require(duel.eventChooser() == null, "the first event is random");
            } else {
                require(duel.eventChooser() == previousLoser, "the previous duel's loser chooses the event");
                require(!duel.event().getId().equals(previous.getId()), "the previous event is never offered");
            }
            require(duel.priorityHolder() == holder, "the priority marker alternates every duel");
            require(duel.winsBefore().playerOne() == wins[0] && duel.winsBefore().playerTwo() == wins[1],
                    "score before the duel");
            PlayerSide winner = duel.resolution().winner();
            wins[winner.ordinal()]++;
            previous = duel.event();
            previousLoser = winner.opponent();
            holder = holder.opponent();
        }
        require(Math.max(wins[0], wins[1]) == DuelSet.WINS_TO_WIN_SET && Math.min(wins[0], wins[1]) < DuelSet.WINS_TO_WIN_SET,
                "first to three duel wins");
        require(record.winner() == (wins[0] > wins[1] ? PlayerSide.PLAYER_ONE : PlayerSide.PLAYER_TWO),
                "match winner is the set winner");
    }

    private static void checkDraftAndMagic(SeatRecord seat, Deck deck, PlayerSide side) {
        require(seat.offers().size() == 5 && seat.picks().size() == 5, side + ": five offers and five picks");
        Set<String> offered = new HashSet<>();
        for (int i = 0; i < seat.offers().size(); i++) {
            List<CharacterDefinition> offer = seat.offers().get(i);
            require(offer.size() == 3, side + ": three cards per offer");
            offer.forEach(card -> {
                require(deck.characters().contains(card), side + ": offered card from the own deck");
                require(offered.add(card.getId()), side + ": never re-offered within the set");
            });
            require(offer.contains(seat.picks().get(i)), side + ": the pick comes from its offer");
        }
        require(offered.size() == 15 && deck.characters().size() - offered.size() == 6,
                side + ": 15 offered, 5 selected, 10 rejected, 6 never offered");
        require(seat.magic().size() == 2 && seat.magic().stream().map(MagicCardDefinition::getId).distinct().count() == 2
                && deck.magic().containsAll(seat.magic()), side + ": two distinct magic cards of the own deck");
    }

    private static void require(boolean condition, String rule) {
        if (!condition) {
            throw new IllegalStateException("simulated match broke a rule: " + rule);
        }
    }
}
