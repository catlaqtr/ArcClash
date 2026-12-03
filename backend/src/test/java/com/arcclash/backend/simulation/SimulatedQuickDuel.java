package com.arcclash.backend.simulation;

import com.arcclash.backend.game.character.AbilityContext;
import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.character.DraftSystem;
import com.arcclash.backend.game.cpu.CpuDuelDecision;
import com.arcclash.backend.game.cpu.CpuStrategy;
import com.arcclash.backend.game.cpu.RevealedAction;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.DuelChoice;
import com.arcclash.backend.game.duel.DuelEngine;
import com.arcclash.backend.game.duel.DuelResolution;
import com.arcclash.backend.game.duel.DuelSide;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.SourceType;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.event.EventRules;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.magic.MagicHand;
import com.arcclash.backend.game.magic.MagicSelection;
import com.arcclash.backend.game.match.DuelCommitment;
import com.arcclash.backend.game.match.GameMatch;
import com.arcclash.backend.game.match.MatchDuelCoordinator;
import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.ruleset.Ruleset;
import com.arcclash.backend.game.ruleset.StarterContent;
import com.arcclash.backend.simulation.MatchRecord.BySide;
import com.arcclash.backend.simulation.MatchRecord.BySideNullable;
import com.arcclash.backend.simulation.MatchRecord.Commitment;
import com.arcclash.backend.simulation.MatchRecord.Counterfactuals;
import com.arcclash.backend.simulation.MatchRecord.DuelRecord;
import com.arcclash.backend.simulation.MatchRecord.SeatRecord;
import com.arcclash.backend.simulation.SeedWorld.World;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Plays one CPU-versus-CPU Quick Duel in memory, in the order of the server's
 * {@code MatchProgression}: both seats draft, both select magic, the first event is random, then
 * duels alternate with the loser choosing the next event until a seat has three wins.
 *
 * <p>Every rule is executed by the real domain classes ({@link DraftSystem}, {@link MagicSelection},
 * {@link EventRules}, {@link GameMatch}, {@link MatchDuelCoordinator}); this class only sequences
 * them and records the transcript. Decision contexts come from {@link SeatContexts}, so a seat never
 * sees the other seat's private state.
 */
final class SimulatedQuickDuel {

    /**
     * Who plays which seat with which world, and the seed's shared streams.
     */
    record GameSetup(BySide<SimulationStrategy> strategies, BySide<World> worlds, long eventsSeed, long prioritySeed,
                     long engineSeed) {
    }

    private final StarterContent content;
    private final MatchDuelCoordinator coordinator = new MatchDuelCoordinator();

    SimulatedQuickDuel(StarterContent content) {
        this.content = Objects.requireNonNull(content, "content");
    }

    MatchRecord play(GameSetup setup) {
        Ruleset ruleset = content.ruleset();
        Deck deck = content.deck();
        EventRules eventRules = ruleset.eventRules();
        RandomSource events = new SeededRandomSource(setup.eventsSeed());
        RecordingRandomSource engineRandom = new RecordingRandomSource(new SeededRandomSource(setup.engineSeed()));
        GameMatch match = new GameMatch(MatchMode.QUICK_DUEL, new SeededRandomSource(setup.prioritySeed()));
        PlayerSide initialHolder = match.getCurrentSet().getPriorityHolder();

        Seat one = new Seat(PlayerSide.PLAYER_ONE, setup.strategies().playerOne(), setup.worlds().playerOne(), deck);
        Seat two = new Seat(PlayerSide.PLAYER_TWO, setup.strategies().playerTwo(), setup.worlds().playerTwo(), deck);
        BySide<Seat> seats = new BySide<>(one, two);

        for (Seat seat : List.of(one, two)) {
            seat.draft();
            seat.selectMagic();
        }

        List<DuelRecord> duels = new ArrayList<>();
        BattlefieldEventDefinition event = eventRules.firstEvent(events);
        PlayerSide chooser = null;
        int duelNumber = 1;
        while (true) {
            PlayerSide holder = match.getCurrentSet().getPriorityHolder();
            BySide<Integer> winsBefore = new BySide<>(match.getCurrentSet().getPlayerOneWins(),
                    match.getCurrentSet().getPlayerTwoWins());
            CpuDuelDecision decisionOne = one.decide(ruleset, event, two.revealed, winsBefore.playerOne(),
                    winsBefore.playerTwo());
            CpuDuelDecision decisionTwo = two.decide(ruleset, event, one.revealed, winsBefore.playerTwo(),
                    winsBefore.playerOne());

            // Collected before the coordinator consumes the fighters (battle order needs the previous one).
            List<DuelEffect> effects = collectEffects(ruleset, event, one, decisionOne, two, decisionTwo);
            DuelResolution resolution = coordinator.playDuel(match, ruleset, engineRandom,
                    one.commitment(decisionOne), two.commitment(decisionTwo), event);
            List<int[]> draws = engineRandom.takeDraws();

            DuelSide sideOne = new DuelSide(decisionOne.fighter(), decisionOne.stance());
            DuelSide sideTwo = new DuelSide(decisionTwo.fighter(), decisionTwo.stance());
            DuelEngine engine = new DuelEngine(ruleset.duelRules());
            DuelResolution rebuilt = engine.resolve(sideOne, sideTwo, effects, holder, RecordingRandomSource.replay(draws));
            if (!rebuilt.equals(resolution)) {
                throw new IllegalStateException("the harness's effect list does not reproduce the coordinator's duel");
            }
            Counterfactuals counterfactuals = counterfactuals(engine, sideOne, sideTwo, effects, holder, draws);

            duels.add(new DuelRecord(duelNumber, event, chooser, holder,
                    new BySide<>(commitmentRecord(decisionOne), commitmentRecord(decisionTwo)), winsBefore,
                    resolution, counterfactuals));
            one.revealed.add(new RevealedAction(decisionOne.fighter(), decisionOne.stance(), decisionOne.magicId()));
            two.revealed.add(new RevealedAction(decisionTwo.fighter(), decisionTwo.stance(), decisionTwo.magicId()));

            if (match.isFinished()) {
                break;
            }
            PlayerSide loser = resolution.loser();
            Seat loserSeat = seats.get(loser);
            List<BattlefieldEventDefinition> options = eventRules.offerAfterDuel(event.getId(), events);
            BattlefieldEventDefinition chosen = loserSeat.strategy.chooseEvent(SeatContexts.event(loser, ruleset,
                    options, loserSeat.roster, deck, seats.get(loser.opponent()).revealed));
            event = eventRules.choose(options.stream().map(BattlefieldEventDefinition::getId).toList(), chosen.getId());
            chooser = loser;
            duelNumber++;
        }

        return new MatchRecord(new BySide<>(setup.strategies().playerOne().id(), setup.strategies().playerTwo().id()),
                new BySide<>(setup.worlds().playerOne().name(), setup.worlds().playerTwo().name()), initialHolder,
                new BySide<>(one.record(), two.record()), duels, match.getWinner());
    }

    /** The same effects the coordinator collects: event, both sides' synergies and abilities, magic. */
    private static List<DuelEffect> collectEffects(Ruleset ruleset, BattlefieldEventDefinition event, Seat one,
                                                   CpuDuelDecision decisionOne, Seat two, CpuDuelDecision decisionTwo) {
        List<DuelEffect> effects = new ArrayList<>(event.effectsFor(decisionOne.fighter(), decisionTwo.fighter()));
        effects.addAll(one.passiveEffects(ruleset, decisionOne, decisionTwo.fighter(), event));
        effects.addAll(two.passiveEffects(ruleset, decisionTwo, decisionOne.fighter(), event));
        if (decisionOne.magic() != null) {
            effects.addAll(decisionOne.magic().effectsFor(PlayerSide.PLAYER_ONE));
        }
        if (decisionTwo.magic() != null) {
            effects.addAll(decisionTwo.magic().effectsFor(PlayerSide.PLAYER_TWO));
        }
        return effects;
    }

    private static Counterfactuals counterfactuals(DuelEngine engine, DuelSide one, DuelSide two, List<DuelEffect> effects,
                                                   PlayerSide holder, List<int[]> draws) {
        Without without = removed -> {
            List<DuelEffect> kept = effects.stream().filter(removed.negate()).toList();
            return kept.size() == effects.size() ? null
                    : engine.resolve(one, two, kept, holder, RecordingRandomSource.replay(draws));
        };
        Function<PlayerSide, Map<String, DuelResolution>> eachSynergy = side -> {
            Map<String, DuelResolution> each = new TreeMap<>();
            effects.stream().filter(effect -> isSynergy(effect) && effect.source().controller() == side)
                    .map(DuelEffect::source).distinct()
                    .forEach(source -> each.put(source.name(), without.resolve(effect -> effect.source().equals(source))));
            return Map.copyOf(each);
        };
        return new Counterfactuals(
                without.resolve(effect -> effect.source().type() == SourceType.BATTLEFIELD_EVENT),
                bySide(side -> without.resolve(effect -> effect.source().type() == SourceType.MAGIC
                        && effect.source().controller() == side)),
                bySide(side -> without.resolve(effect -> isSynergy(effect) && effect.source().controller() == side)),
                bySide(side -> without.resolve(effect -> effect.source().controller() == side)),
                new BySide<>(eachSynergy.apply(PlayerSide.PLAYER_ONE), eachSynergy.apply(PlayerSide.PLAYER_TWO)));
    }

    private static boolean isSynergy(DuelEffect effect) {
        return effect.source().type() == SourceType.ROSTER_SYNERGY
                || effect.source().type() == SourceType.BATTLE_ORDER_SYNERGY;
    }

    private static BySideNullable<DuelResolution> bySide(Function<PlayerSide, DuelResolution> f) {
        return new BySideNullable<>(f.apply(PlayerSide.PLAYER_ONE), f.apply(PlayerSide.PLAYER_TWO));
    }

    @FunctionalInterface
    private interface Without {
        DuelResolution resolve(Predicate<DuelEffect> removed);
    }

    private static Commitment commitmentRecord(CpuDuelDecision decision) {
        return new Commitment(decision.fighter(), decision.stance(), decision.magic());
    }

    /** One seat's private state. Only this seat's decisions ever read it. */
    private static final class Seat {
        private final PlayerSide side;
        private final CpuStrategy strategy;
        private final RandomSource draftRandom;
        private final Deck deck;
        private final CharacterRoster roster = new CharacterRoster();
        private final List<List<CharacterDefinition>> offers = new ArrayList<>();
        private final List<RevealedAction> revealed = new ArrayList<>();
        private MagicHand hand;

        Seat(PlayerSide side, SimulationStrategy strategy, World world, Deck deck) {
            this.side = side;
            this.strategy = strategy.create(new SeededRandomSource(world.decisionSeed()));
            this.draftRandom = new SeededRandomSource(world.draftSeed());
            this.deck = deck;
        }

        void draft() {
            DraftSystem draft = new DraftSystem(deck.characters(), roster, draftRandom);
            for (int pick = 1; pick <= DraftSystem.PICKS_PER_SET; pick++) {
                List<CharacterDefinition> offer = draft.draft();
                offers.add(offer);
                draft.choice(strategy.chooseDraftPick(SeatContexts.draft(offer, roster)).getId());
            }
        }

        void selectMagic() {
            List<MagicCardDefinition> chosen = strategy.chooseMagic(SeatContexts.magic(deck, roster));
            hand = new MagicSelection(deck.magic()).select(chosen.stream().map(MagicCardDefinition::getId).toList());
        }

        CpuDuelDecision decide(Ruleset ruleset, BattlefieldEventDefinition event, List<RevealedAction> opponentRevealed,
                               int ownWins, int opponentWins) {
            return strategy.chooseDuel(SeatContexts.duel(side, ruleset, event, roster, hand, opponentRevealed, ownWins,
                    opponentWins));
        }

        DuelCommitment commitment(CpuDuelDecision decision) {
            return new DuelCommitment(roster, hand, new DuelChoice(decision.fighter().getId(), decision.stance()),
                    decision.magicId());
        }

        List<DuelEffect> passiveEffects(Ruleset ruleset, CpuDuelDecision decision, CharacterDefinition opponent,
                                        BattlefieldEventDefinition event) {
            List<DuelEffect> effects = new ArrayList<>(ruleset.synergies().effectsFor(side, roster.getCharacters(),
                    decision.fighter(), roster.lastPlayed().orElse(null)));
            AbilityContext context = new AbilityContext(decision.stance(), event.getId(), opponent);
            decision.fighter().getAbilities().forEach(ability -> effects.addAll(ability.effectsFor(side, context)));
            return effects;
        }

        SeatRecord record() {
            return new SeatRecord(offers, roster.getCharacters(), hand.getMagicCards());
        }
    }
}
