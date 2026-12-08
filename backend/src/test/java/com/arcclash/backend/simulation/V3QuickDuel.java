package com.arcclash.backend.simulation;

import com.arcclash.backend.game.duel.DuelSet;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.DuelSetupV3;
import com.arcclash.backend.game.v3.engine.ResolutionV3;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.game.v3.synergy.SynergyEngine;
import com.arcclash.backend.game.v3.synergy.SynergySelection;
import com.arcclash.backend.simulation.MatchRecord.BySide;
import com.arcclash.backend.simulation.MatchRecord.BySideNullable;
import com.arcclash.backend.simulation.SeedWorld.World;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Plays one contract-v3 Quick Duel (one set) in memory for simulation harness v2, in the locked
 * order of the game: both seats draft five fighters from three-card offers of their own 21-card deck,
 * select two of their eight magic cards, the first event is random, then each duel both seats
 * commit secretly, the synergy rules ({@link SynergyEngine}) select each side's synergies from its
 * own roster and history, {@link DuelEngineV3} resolves, and the loser chooses the next event from
 * two offered, until a seat has three wins ({@link DuelSet}).
 *
 * <p>This class only sequences the real rules and checks every submission; it never computes a duel
 * itself. Strategies see only their own seat's state and public information. Every random outcome
 * comes from the game's seed streams, so the same setup always plays the same match.
 */
final class V3QuickDuel {

    static final int PICKS = 5;
    static final int OFFER_SIZE = 3;
    static final int MAGIC_SELECTED = 2;
    static final int EVENT_OFFER_SIZE = 2;

    /** A seat's deck and the name of the deck configuration it came from. */
    record DeckChoice(String archetype, ContentDeck deck) {
        DeckChoice {
            Objects.requireNonNull(archetype, "archetype");
            Objects.requireNonNull(deck, "deck");
        }
    }

    /** Who plays which seat with which world and deck, and the seed's shared streams. */
    record GameSetup(BySide<V3Strategy> strategies, BySide<World> worlds, BySide<DeckChoice> decks, long eventsSeed,
                     long prioritySeed, long engineSeed) {
    }

    /** One seat's private draft and selection. */
    record SeatRecord(List<List<CharacterCard>> offers, List<CharacterCard> roster, List<SourceDefinition> magic) {
    }

    /**
     * One resolved duel.
     *
     * @param chooser                 the previous loser who chose the event, {@code null} for the first duel
     * @param offered                 the two offered events ({@code null} for the first duel)
     * @param sides                   both sides as resolved, their selected synergies included
     * @param selections              the synergy selection of each side
     * @param withoutSynergiesWinner  per side: the winner had that side's synergies been absent, or
     *                                {@code null} if it selected none or the duel could not be replayed
     * @param withoutMagicWinner      per side: the winner without that side's committed magic, or
     *                                {@code null} likewise
     */
    record DuelRecord(int number, SourceDefinition event, PlayerSide chooser, List<SourceDefinition> offered,
                      PlayerSide priorityHolder, BySide<Integer> winsBefore, BySide<SideSetup> sides,
                      BySide<SynergySelection> selections, ResolutionV3 resolution,
                      BySideNullable<PlayerSide> withoutSynergiesWinner,
                      BySideNullable<PlayerSide> withoutMagicWinner) {
    }

    /** One complete simulated set. */
    record Game(BySide<String> strategies, BySide<String> worlds, BySide<DeckChoice> decks,
                PlayerSide initialPriorityHolder, BySide<SeatRecord> seats, List<DuelRecord> duels, PlayerSide winner) {

        <T> T seat(BySide<T> values, PlayerSide side) {
            return side == PlayerSide.PLAYER_ONE ? values.playerOne() : values.playerTwo();
        }
    }

    private final ContentRuleset ruleset;
    private final SynergyCatalog catalog;
    private final DuelEngineV3 engine = new DuelEngineV3();

    V3QuickDuel(ContentRuleset ruleset) {
        this.ruleset = Objects.requireNonNull(ruleset, "ruleset");
        this.catalog = SynergyCatalog.from(ruleset);
        if (ruleset.events().size() < EVENT_OFFER_SIZE + 1) {
            throw new IllegalArgumentException("at least three events are needed for event offers");
        }
    }

    Game play(GameSetup setup) {
        RandomSource events = new SeededRandomSource(setup.eventsSeed());
        RecordingRandomSource engineRandom = new RecordingRandomSource(new SeededRandomSource(setup.engineSeed()));
        DuelSet set = DuelSet.withRandomPriority(new SeededRandomSource(setup.prioritySeed()));
        PlayerSide initialHolder = set.getPriorityHolder();

        Seat one = new Seat(PlayerSide.PLAYER_ONE, setup.strategies().playerOne(), setup.worlds().playerOne(),
                setup.decks().playerOne().deck());
        Seat two = new Seat(PlayerSide.PLAYER_TWO, setup.strategies().playerTwo(), setup.worlds().playerTwo(),
                setup.decks().playerTwo().deck());
        for (Seat seat : List.of(one, two)) {
            seat.draft();
            seat.selectMagic();
        }

        List<DuelRecord> duels = new ArrayList<>();
        List<SourceDefinition> pool = ruleset.events();
        SourceDefinition event = pool.get(events.nextInt(pool.size()));
        PlayerSide chooser = null;
        List<SourceDefinition> offered = null;
        int number = 1;
        while (true) {
            PlayerSide holder = set.getPriorityHolder();
            BySide<Integer> winsBefore = new BySide<>(set.getPlayerOneWins(), set.getPlayerTwoWins());
            V3Strategy.Commitment commitOne = one.commit(event, number, winsBefore.playerOne(), winsBefore.playerTwo(),
                    holder == PlayerSide.PLAYER_ONE);
            V3Strategy.Commitment commitTwo = two.commit(event, number, winsBefore.playerTwo(), winsBefore.playerOne(),
                    holder == PlayerSide.PLAYER_TWO);

            SideSetup bareOne = one.side(commitOne, winsBefore.playerOne());
            SideSetup bareTwo = two.side(commitTwo, winsBefore.playerTwo());
            SynergySelection selectionOne = SynergyEngine.select(catalog, bareOne);
            SynergySelection selectionTwo = SynergyEngine.select(catalog, bareTwo);
            DuelSetupV3 duel = new DuelSetupV3(ruleset.counterBonus(), event,
                    SynergyEngine.withSynergies(catalog, bareOne), SynergyEngine.withSynergies(catalog, bareTwo), number,
                    holder);
            ResolutionV3 resolution = engine.resolve(duel, engineRandom);
            List<int[]> draws = engineRandom.takeDraws();
            if (!engine.resolve(duel, RecordingRandomSource.replay(draws)).equals(resolution)) {
                throw new IllegalStateException("a duel did not resolve identically from the same inputs");
            }

            duels.add(new DuelRecord(number, event, chooser, offered, holder, winsBefore,
                    new BySide<>(duel.playerOne(), duel.playerTwo()), new BySide<>(selectionOne, selectionTwo),
                    resolution,
                    new BySideNullable<>(without(duel, PlayerSide.PLAYER_ONE, true, draws),
                            without(duel, PlayerSide.PLAYER_TWO, true, draws)),
                    new BySideNullable<>(without(duel, PlayerSide.PLAYER_ONE, false, draws),
                            without(duel, PlayerSide.PLAYER_TWO, false, draws))));

            set.recordWin(resolution.winner());
            one.resolved(commitOne, resolution, two, commitTwo, number, event);
            two.resolved(commitTwo, resolution, one, commitOne, number, event);
            if (set.isFinished()) {
                break;
            }

            PlayerSide loser = resolution.loser();
            Seat loserSeat = loser == PlayerSide.PLAYER_ONE ? one : two;
            String previous = event.id();
            List<SourceDefinition> eligible = new ArrayList<>(pool.stream().filter(e -> !e.id().equals(previous))
                    .toList());
            List<SourceDefinition> offer = new ArrayList<>();
            for (int i = 0; i < EVENT_OFFER_SIZE; i++) {
                offer.add(eligible.remove(events.nextInt(eligible.size())));
            }
            BySide<Integer> winsNow = new BySide<>(set.getPlayerOneWins(), set.getPlayerTwoWins());
            SourceDefinition chosen = loserSeat.chooseEvent(List.copyOf(offer), number + 1,
                    loser == PlayerSide.PLAYER_ONE ? winsNow.playerOne() : winsNow.playerTwo(),
                    loser == PlayerSide.PLAYER_ONE ? winsNow.playerTwo() : winsNow.playerOne(),
                    set.getPriorityHolder() == loser);
            if (!offer.contains(chosen)) {
                throw new IllegalStateException(loserSeat.strategy.id() + " chose an event that was not offered");
            }
            event = chosen;
            chooser = loser;
            offered = List.copyOf(offer);
            number++;
        }

        return new Game(new BySide<>(one.strategy.id(), two.strategy.id()),
                new BySide<>(setup.worlds().playerOne().name(), setup.worlds().playerTwo().name()), setup.decks(),
                initialHolder, new BySide<>(one.record(), two.record()), duels, set.getWinner());
    }

    /**
     * The winner had one side's synergies (or committed magic) been absent, all else equal and with
     * the duel's own random draws; {@code null} if there was nothing to remove or the counterfactual
     * would need a draw the duel did not make.
     */
    private PlayerSide without(DuelSetupV3 duel, PlayerSide side, boolean synergies, List<int[]> draws) {
        SideSetup s = duel.side(side);
        if (synergies ? s.synergies().isEmpty() : s.magic() == null) {
            return null;
        }
        SideSetup reduced = synergies
                ? new SideSetup(s.fighter(), s.stance(), s.magic(), List.of(), s.rosterFactions(), s.history(), s.wins())
                : new SideSetup(s.fighter(), s.stance(), null, s.synergies(), s.rosterFactions(), s.history(), s.wins());
        DuelSetupV3 counterfactual = side == PlayerSide.PLAYER_ONE
                ? new DuelSetupV3(duel.counterBonus(), duel.event(), reduced, duel.playerTwo(), duel.duelNumber(),
                duel.priorityHolder())
                : new DuelSetupV3(duel.counterBonus(), duel.event(), duel.playerOne(), reduced, duel.duelNumber(),
                duel.priorityHolder());
        try {
            return engine.resolve(counterfactual, RecordingRandomSource.replay(draws)).winner();
        } catch (IllegalStateException notReplayable) {
            return null;
        }
    }

    /** One seat's private state. Only this seat's decisions ever read it. */
    private final class Seat {
        private final PlayerSide side;
        private final V3Strategy strategy;
        private final RandomSource draftRandom;
        private final RandomSource decisions;
        private final List<CharacterCard> deckCharacters;
        private final List<SourceDefinition> deckMagic;
        private final List<List<CharacterCard>> offers = new ArrayList<>();
        private final List<CharacterCard> roster = new ArrayList<>();
        private final List<CharacterCard> remaining = new ArrayList<>();
        private final List<SourceDefinition> selectedMagic = new ArrayList<>();
        private final List<SourceDefinition> unusedMagic = new ArrayList<>();
        private final List<HistoryEntry> history = new ArrayList<>();
        private final List<V3Strategy.RevealedDuel> revealed = new ArrayList<>();

        Seat(PlayerSide side, V3Strategy strategy, World world, ContentDeck deck) {
            this.side = side;
            this.strategy = strategy;
            this.draftRandom = new SeededRandomSource(world.draftSeed());
            this.decisions = new SeededRandomSource(world.decisionSeed());
            this.deckCharacters = deck.characterIds().stream().map(id -> ruleset.character(id).orElseThrow(
                    () -> new IllegalArgumentException("deck names unknown character " + id))).toList();
            this.deckMagic = deck.magicIds().stream().map(id -> ruleset.magicCard(id).orElseThrow(
                    () -> new IllegalArgumentException("deck names unknown magic " + id))).toList();
            if (deckCharacters.size() != ContentDeck.CHARACTERS || deckMagic.size() != ContentDeck.MAGIC) {
                throw new IllegalArgumentException("a deck has 21 characters and 8 magic cards");
            }
        }

        /** Five picks, each from three distinct cards never offered before in this set. */
        void draft() {
            List<CharacterCard> neverOffered = new ArrayList<>(deckCharacters);
            for (int pick = 0; pick < PICKS; pick++) {
                List<CharacterCard> offer = new ArrayList<>();
                for (int i = 0; i < OFFER_SIZE; i++) {
                    offer.add(neverOffered.remove(draftRandom.nextInt(neverOffered.size())));
                }
                CharacterCard chosen = strategy.draftPick(List.copyOf(offer), List.copyOf(roster), ruleset, catalog,
                        decisions);
                if (!offer.contains(chosen)) {
                    throw new IllegalStateException(strategy.id() + " drafted a card that was not offered");
                }
                offers.add(List.copyOf(offer));
                roster.add(chosen);
            }
            remaining.addAll(roster);
        }

        void selectMagic() {
            List<SourceDefinition> chosen = strategy.selectMagic(deckMagic, List.copyOf(roster), decisions);
            if (chosen.size() != MAGIC_SELECTED || chosen.stream().distinct().count() != MAGIC_SELECTED
                    || !deckMagic.containsAll(chosen)) {
                throw new IllegalStateException(strategy.id() + " selected illegal magic");
            }
            selectedMagic.addAll(chosen);
            unusedMagic.addAll(chosen);
        }

        V3Strategy.SeatView view(SourceDefinition event, int number, int ownWins, int opponentWins, boolean priority) {
            return new V3Strategy.SeatView(side, ruleset, catalog, roster, remaining, unusedMagic, history, revealed,
                    ownWins, opponentWins, number, event, priority);
        }

        V3Strategy.Commitment commit(SourceDefinition event, int number, int ownWins, int opponentWins,
                                     boolean priority) {
            V3Strategy.SeatView view = view(event, number, ownWins, opponentWins, priority);
            V3Strategy.Commitment commitment = strategy.commit(view, decisions);
            if (!remaining.contains(commitment.fighter())) {
                throw new IllegalStateException(strategy.id() + " committed an unavailable fighter");
            }
            if (commitment.magic() != null && !V3Strategies.usableMagic(view, commitment.fighter(), commitment.stance())
                    .contains(commitment.magic())) {
                throw new IllegalStateException(strategy.id() + " committed magic it may not use");
            }
            return commitment;
        }

        SourceDefinition chooseEvent(List<SourceDefinition> offer, int number, int ownWins, int opponentWins,
                                     boolean priority) {
            return strategy.chooseEvent(offer, view(null, number, ownWins, opponentWins, priority), decisions);
        }

        SideSetup side(V3Strategy.Commitment commitment, int wins) {
            return new SideSetup(commitment.fighter(), commitment.stance(), commitment.magic(), List.of(),
                    roster.stream().map(CharacterCard::faction).toList(), history, wins);
        }

        /** Consumes the fighter and magic (even after a loss) and records the revealed duel. */
        void resolved(V3Strategy.Commitment own, ResolutionV3 resolution, Seat opponent,
                      V3Strategy.Commitment opposing, int number, SourceDefinition event) {
            remaining.remove(own.fighter());
            if (own.magic() != null) {
                unusedMagic.remove(own.magic());
            }
            boolean won = resolution.winner() == side;
            history.add(new HistoryEntry(own.fighter().faction(), resolution.side(side).finalStance(),
                    won ? DuelResult.WON : DuelResult.LOST));
            revealed.add(new V3Strategy.RevealedDuel(number, event.id(), opposing.fighter().id(),
                    opposing.fighter().faction(), resolution.side(opponent.side).finalStance(),
                    opposing.magic() == null ? null : opposing.magic().id(), won));
        }

        SeatRecord record() {
            return new SeatRecord(List.copyOf(offers), List.copyOf(roster), List.copyOf(selectedMagic));
        }
    }
}
