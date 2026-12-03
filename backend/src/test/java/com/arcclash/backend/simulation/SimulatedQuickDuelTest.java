package com.arcclash.backend.simulation;

import com.arcclash.backend.game.cpu.RevealedAction;
import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.cpu.CpuDuelContext;
import com.arcclash.backend.game.cpu.CpuEventContext;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.TieBreak;
import com.arcclash.backend.game.magic.MagicSelection;
import com.arcclash.backend.game.ruleset.StarterContent;
import com.arcclash.backend.simulation.MatchRecord.BySide;
import com.arcclash.backend.simulation.MatchRecord.DuelRecord;
import com.arcclash.backend.simulation.SimulatedQuickDuel.GameSetup;
import com.arcclash.backend.simulation.SimulationRunner.Pairing;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;
import java.util.stream.LongStream;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class SimulatedQuickDuelTest {

    private static final StarterContent CONTENT = StarterContent.PROTOTYPE_2;
    private static final SimulatedQuickDuel SIMULATOR = new SimulatedQuickDuel(CONTENT);

    private static GameSetup setup(SimulationStrategy one, SimulationStrategy two, long seedIndex) {
        SeedWorld seed = SeedWorld.of(1234L, seedIndex);
        return new GameSetup(new BySide<>(one, two), new BySide<>(seed.x(), seed.y()), seed.eventsSeed(),
                seed.prioritySeed(), seed.engineSeed());
    }

    @Test
    void theSameSetupAlwaysPlaysTheSameMatch() {
        for (long seed = 0; seed < 20; seed++) {
            GameSetup setup = setup(SimulationStrategy.WEIGHTED_V1, SimulationStrategy.RANDOM_LEGAL, seed);
            assertThat(SIMULATOR.play(setup)).isEqualTo(SIMULATOR.play(setup));
        }
    }

    @Test
    void simulatedMatchesFollowTheLockedRules() {
        for (Pairing pairing : SimulationRunner.allPairings(SimulationStrategy.BASELINE)) {
            for (long index = 0; index < 15; index++) {
                for (GameSetup game : SimulationRunner.rotation(pairing, SeedWorld.of(5L, index))) {
                    MatchInvariants.check(SIMULATOR.play(game), CONTENT); // throws on any broken rule
                }
            }
        }
    }

    /**
     * A seat's private decisions before any reveal (draft, magic and first duel commitment) depend only
     * on its own world, never on who or what sits in the other seat.
     */
    @Test
    void aSeatsPrivateDecisionsDoNotDependOnTheOpponent() {
        for (long seed = 0; seed < 20; seed++) {
            MatchRecord againstRandom = SIMULATOR.play(setup(SimulationStrategy.WEIGHTED_V1, SimulationStrategy.RANDOM_LEGAL, seed));
            MatchRecord againstGreedy = SIMULATOR.play(setup(SimulationStrategy.WEIGHTED_V1, SimulationStrategy.GREEDY_POWER, seed));

            assertThat(againstGreedy.seats().playerOne()).isEqualTo(againstRandom.seats().playerOne());
            assertThat(againstGreedy.duels().getFirst().commitments().playerOne())
                    .isEqualTo(againstRandom.duels().getFirst().commitments().playerOne());
        }
    }

    /** The context builders accept only own state and public information (ADR-0003 boundary). */
    @Test
    void decisionContextsContainOnlyOwnAndPublicInformation() {
        Deck deck = CONTENT.deck();
        CharacterRoster own = CharacterRoster.restore(deck.characters().subList(0, 5), List.of(deck.characters().get(0).getId()));
        List<RevealedAction> opponentRevealed = List.of(new RevealedAction(deck.characters().get(10), Stance.SPEED, null));

        CpuDuelContext duel = SeatContexts.duel(PlayerSide.PLAYER_TWO, CONTENT.ruleset(),
                CONTENT.ruleset().events().getFirst(), own,
                new MagicSelection(deck.magic()).select(List.of(deck.magic().get(0).getId(), deck.magic().get(1).getId())),
                opponentRevealed, 0, 1);
        assertThat(duel.ownAvailableFighters()).hasSize(4).doesNotContain(deck.characters().get(0));
        assertThat(duel.ownPreviousFighter()).isEqualTo(deck.characters().get(0));
        assertThat(duel.opponentRevealedActions()).isEqualTo(opponentRevealed);

        CpuEventContext event = SeatContexts.event(PlayerSide.PLAYER_TWO, CONTENT.ruleset(),
                CONTENT.ruleset().events().subList(0, 2), own, deck, opponentRevealed);
        // The opponent estimate is the public deck list minus what it revealed, never its roster.
        assertThat(event.opponentCandidateFighters()).hasSize(20).doesNotContain(deck.characters().get(10));
    }

    /**
     * Seat symmetry: the seats differ only in who starts with the priority marker. In a mirrored
     * self-play pair without any tie-break, both games are mirror images, so the same world wins both.
     */
    @Test
    void mirroredGamesWithoutTieBreaksAreMirrorImages() {
        for (SimulationStrategy strategy : SimulationStrategy.BASELINE) {
            int compared = 0;
            for (long index = 0; index < 60; index++) {
                List<GameSetup> pair = SimulationRunner.rotation(new Pairing(strategy, strategy), SeedWorld.of(3L, index));
                MatchRecord a = SIMULATOR.play(pair.get(0));
                MatchRecord b = SIMULATOR.play(pair.get(1));
                boolean tieBreak = Stream.of(a, b).flatMap(r -> r.duels().stream())
                        .anyMatch(d -> d.resolution().tieBreak() != TieBreak.NONE);
                if (!tieBreak) {
                    compared++;
                    assertThat(b.winner()).isEqualTo(a.winner().opponent());
                    assertThat(b.duels()).hasSameSizeAs(a.duels());
                    for (int k = 0; k < a.duels().size(); k++) {
                        assertThat(b.duels().get(k).commitments().playerTwo())
                                .isEqualTo(a.duels().get(k).commitments().playerOne());
                        assertThat(b.duels().get(k).event()).isEqualTo(a.duels().get(k).event());
                    }
                }
            }
            assertThat(compared).as(strategy.id()).isGreaterThan(5);
        }
    }

    @Test
    void theRotationPutsEveryStrategyAndWorldInEverySeat() {
        SeedWorld seed = SeedWorld.of(1L, 3);
        List<GameSetup> self = SimulationRunner.rotation(new Pairing(SimulationStrategy.WEIGHTED_V1,
                SimulationStrategy.WEIGHTED_V1), seed);
        assertThat(self).extracting(g -> g.worlds().playerOne().name() + g.worlds().playerTwo().name())
                .containsExactly("XY", "YX");

        List<GameSetup> cross = SimulationRunner.rotation(new Pairing(SimulationStrategy.WEIGHTED_V1,
                SimulationStrategy.GREEDY_POWER), seed);
        assertThat(cross).extracting(g -> g.strategies().playerOne().id() + "@" + g.worlds().playerOne().name()
                        + "," + g.strategies().playerTwo().id() + "@" + g.worlds().playerTwo().name())
                .containsExactly("weighted-v1@X,greedy-power@Y", "weighted-v1@Y,greedy-power@X",
                        "greedy-power@X,weighted-v1@Y", "greedy-power@Y,weighted-v1@X");
        assertThat(cross).allSatisfy(g -> assertThat(g.eventsSeed()).isEqualTo(seed.eventsSeed()));
    }

    @Test
    void streamSeedsAreDistinctAndDecorrelated() {
        SeedWorld a = SeedWorld.of(7L, 0);
        SeedWorld b = SeedWorld.of(7L, 1);
        assertThat(List.of(a.x().draftSeed(), a.x().decisionSeed(), a.y().draftSeed(), a.y().decisionSeed(),
                a.eventsSeed(), a.prioritySeed(), a.engineSeed(), b.x().draftSeed())).doesNotHaveDuplicates();
        // Neighbouring raw java.util.Random seeds share their first coin flip; derived seeds do not.
        long sameFirstFlip = LongStream.range(0, 200)
                .filter(i -> new Random(SeedWorld.of(7L, i).prioritySeed()).nextInt(2) == 0).count();
        assertThat(sameFirstFlip).isBetween(70L, 130L);
    }

    /** Counterfactuals remove exactly one group of effects and are absent when that group is empty. */
    @Test
    void counterfactualsMatchTheEffectsThatApplied() {
        for (long seed = 0; seed < 20; seed++) {
            MatchRecord record = SIMULATOR.play(setup(SimulationStrategy.GREEDY_POWER, SimulationStrategy.WEIGHTED_V1, seed));
            for (DuelRecord duel : record.duels()) {
                for (PlayerSide side : PlayerSide.values()) {
                    boolean usedMagic = duel.commitments().get(side).magic() != null;
                    assertThat(duel.counterfactuals().withoutMagic().get(side) != null).isEqualTo(usedMagic);
                    if (usedMagic) {
                        assertThat(duel.counterfactuals().withoutOwn().get(side)).isNotNull();
                    }
                }
                if (duel.counterfactuals().withoutEvent() == null) {
                    assertThat(duel.resolution().steps()).noneMatch(step -> step.toString().contains("BATTLEFIELD_EVENT"));
                }
            }
        }
    }
}
