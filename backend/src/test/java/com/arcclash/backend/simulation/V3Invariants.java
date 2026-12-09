package com.arcclash.backend.simulation;

import com.arcclash.backend.game.duel.DuelSet;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.engine.EffectRecord;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.engine.StepV3;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SourceKind;
import com.arcclash.backend.game.v3.model.SynergyShape;
import com.arcclash.backend.game.v3.synergy.ShapedSynergy;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.game.v3.synergy.SynergyEngine;
import com.arcclash.backend.game.v3.synergy.SynergySelection;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * The rule invariants every simulated contract-v3 set must satisfy; a violation fails the run. They
 * restate the locked game rules and the E3 synergy rules independently of the code under test.
 */
final class V3Invariants {

    private V3Invariants() {
    }

    static void check(V3QuickDuel.Game game, SynergyCatalog catalog) {
        for (PlayerSide side : PlayerSide.values()) {
            seat(game, side);
        }
        int[] wins = new int[2];
        Set<String> eventsSeen = new HashSet<>();
        V3QuickDuel.DuelRecord previous = null;
        for (V3QuickDuel.DuelRecord duel : game.duels()) {
            require(duel.number() == (previous == null ? 1 : previous.number() + 1), "duels are numbered in order");
            if (previous == null) {
                require(duel.chooser() == null && duel.offered() == null, "the first event is random");
            } else {
                require(duel.chooser() == previous.resolution().loser(), "the previous loser chooses the event");
                require(duel.offered().size() == 2 && !duel.offered().get(0).equals(duel.offered().get(1)),
                        "two distinct events are offered");
                require(duel.offered().contains(duel.event()), "the chosen event was offered");
                String previousEvent = previous.event().id();
                require(duel.offered().stream().noneMatch(e -> e.id().equals(previousEvent)),
                        "the event just active is never offered");
            }
            require(duel.winsBefore().playerOne() == wins[0] && duel.winsBefore().playerTwo() == wins[1],
                    "the score before a duel is the running score");
            for (PlayerSide side : PlayerSide.values()) {
                synergies(game, duel, side, catalog);
            }
            wins[duel.resolution().winner().ordinal()]++;
            eventsSeen.add(duel.event().id());
            previous = duel;
        }
        require(Math.max(wins[0], wins[1]) == DuelSet.WINS_TO_WIN_SET && Math.min(wins[0], wins[1]) < 3,
                "exactly one seat reaches three wins");
        require(game.duels().size() >= 3 && game.duels().size() <= 5, "a set has three to five duels");
        require(game.winner() == (wins[0] == 3 ? PlayerSide.PLAYER_ONE : PlayerSide.PLAYER_TWO), "the set winner");
        require(!eventsSeen.isEmpty(), "events were active");
    }

    private static void seat(V3QuickDuel.Game game, PlayerSide side) {
        V3QuickDuel.SeatRecord seat = game.seat(game.seats(), side);
        ContentDeck deck = game.seat(game.decks(), side).deck();
        Set<String> offered = new HashSet<>();
        require(seat.offers().size() == 5 && seat.roster().size() == 5, "five offers and five picks");
        for (int i = 0; i < 5; i++) {
            List<CharacterCard> offer = seat.offers().get(i);
            require(offer.size() == 3, "an offer has three cards");
            offer.forEach(card -> require(offered.add(card.id()), "a card is offered at most once per set"));
            offer.forEach(card -> require(deck.characterIds().contains(card.id()), "offers come from the own deck"));
            require(offer.contains(seat.roster().get(i)), "each pick comes from its offer");
        }
        require(offered.size() == 15, "fifteen distinct cards offered");
        require(seat.magic().size() == 2 && seat.magic().stream().distinct().count() == 2, "two distinct magic");
        seat.magic().forEach(magic -> require(deck.magicIds().contains(magic.id()), "magic from the own deck"));

        Set<String> fighters = new HashSet<>();
        Set<String> magic = new HashSet<>();
        List<HistoryEntry> history = new ArrayList<>();
        for (V3QuickDuel.DuelRecord duel : game.duels()) {
            SideSetup setup = game.seat(duel.sides(), side);
            require(seat.roster().contains(setup.fighter()), "the fighter is drafted");
            require(fighters.add(setup.fighter().id()), "each fighter plays at most once per set, win or lose");
            if (setup.magic() != null) {
                require(seat.magic().contains(setup.magic()), "committed magic was selected");
                require(magic.add(setup.magic().id()), "each selected magic is used at most once");
            }
            require(setup.history().equals(history), "the history is this set's own revealed duels, oldest first");
            require(setup.rosterFactions().equals(seat.roster().stream().map(CharacterCard::faction).toList()),
                    "the roster counts every drafted fighter, consumed ones included");
            require(setup.wins() == game.seat(duel.winsBefore(), side), "the own wins are the running score");
            history.add(new HistoryEntry(setup.fighter().faction(), duel.resolution().side(side).finalStance(),
                    duel.resolution().winner() == side ? DuelResult.WON
                            : DuelResult.LOST));
        }
    }

    private static void synergies(V3QuickDuel.Game game, V3QuickDuel.DuelRecord duel, PlayerSide side,
                                  SynergyCatalog catalog) {
        SideSetup setup = game.seat(duel.sides(), side);
        SynergySelection selection = game.seat(duel.selections(), side);
        require(selection.equals(SynergyEngine.select(catalog, setup.rosterFactions(), setup.history(),
                setup.fighter().faction())), "the selection follows from the side's own roster and history only");
        require(setup.synergies().equals(selection.sources()), "the engine gets exactly the selected synergies");

        long partnerships = selection.active().stream().filter(s -> s.shape() instanceof SynergyShape.Partnership)
                .count();
        long tiers = selection.active().stream().filter(s -> s.shape() instanceof SynergyShape.FactionTier).count();
        long battleOrder = selection.active().stream().filter(s -> s.shape().sourceKind()
                == SourceKind.BATTLE_ORDER_SYNERGY).count();
        require(partnerships <= 1 && tiers <= 1 && battleOrder <= 1, "at most one tier, partnership and battle order");
        selection.tier().ifPresent(t -> require(((SynergyShape.FactionTier) t.shape()).faction()
                .equals(setup.fighter().faction()), "a tier only benefits its own faction"));
        selection.partnership().ifPresent(p -> require(((SynergyShape.Partnership) p.shape()).beneficiary()
                .equals(setup.fighter().faction()), "a partnership only benefits its participating faction"));
        if (setup.history().isEmpty()) {
            require(selection.battleOrder().isEmpty(), "the first duel of a set has no battle-order synergy");
        }
        if (selection.chainApplies()) {
            ShapedSynergy replaced = selection.replacedPair().orElse(null);
            require(replaced == null || !setup.synergies().contains(replaced.source()),
                    "a chain replaces its two-fighter pair");
        }

        // Every given synergy is resolved: it produced effect records or its suppression was logged.
        for (SourceDefinition synergy : setup.synergies()) {
            boolean effects = duel.resolution().effects().stream().map(EffectRecord::source)
                    .anyMatch(ref -> ref.id().equals(synergy.id()) && ref.controller() == side);
            boolean suppressed = duel.resolution().steps().stream()
                    .anyMatch(step -> step instanceof StepV3.SourceSuppressed s && s.target().id().equals(synergy.id())
                            && s.target().controller() == side);
            require(effects || suppressed, "every selected (unconditional synthetic) synergy is accounted for in the log");
        }
    }

    private static void require(boolean condition, String rule) {
        if (!condition) {
            throw new IllegalStateException("simulation invariant violated: " + rule);
        }
    }
}
