package com.arcclash.backend.simulation;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.cpu.CpuDraftContext;
import com.arcclash.backend.game.cpu.CpuDuelContext;
import com.arcclash.backend.game.cpu.CpuDuelDecision;
import com.arcclash.backend.game.cpu.CpuEventContext;
import com.arcclash.backend.game.cpu.CpuMagicContext;
import com.arcclash.backend.game.cpu.CpuStrategy;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.ruleset.Ruleset;
import com.arcclash.backend.game.ruleset.StarterContent;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import static org.assertj.core.api.Assertions.assertThat;

class SimulationStrategiesTest {

    private static final Deck DECK = StarterContent.PROTOTYPE_2.deck();
    private static final Ruleset RULESET = StarterContent.PROTOTYPE_2.ruleset();

    private static <T> List<T> randomSubset(List<T> source, int size, Random random) {
        List<T> copy = new ArrayList<>(source);
        Collections.shuffle(copy, random);
        return List.copyOf(copy.subList(0, size));
    }

    private static void assertLegal(CpuStrategy cpu, Random scenario) {
        List<CharacterDefinition> offer = randomSubset(DECK.characters(), 3, scenario);
        assertThat(offer).contains(cpu.chooseDraftPick(new CpuDraftContext(offer, List.of())));

        List<CharacterDefinition> roster = randomSubset(DECK.characters(), 5, scenario);
        List<MagicCardDefinition> magic = cpu.chooseMagic(new CpuMagicContext(DECK.magic(), roster));
        assertThat(magic).hasSize(2).doesNotHaveDuplicates();
        assertThat(DECK.magic()).containsAll(magic);

        List<CharacterDefinition> available = roster.subList(0, 1 + scenario.nextInt(5));
        List<BattlefieldEventDefinition> options = randomSubset(RULESET.events(), 2, scenario);
        assertThat(options).contains(cpu.chooseEvent(new CpuEventContext(PlayerSide.PLAYER_TWO, RULESET.duelRules(),
                options, available, DECK.characters())));

        List<MagicCardDefinition> availableMagic = magic.subList(0, scenario.nextInt(3));
        CpuDuelDecision decision = cpu.chooseDuel(new CpuDuelContext(PlayerSide.PLAYER_ONE, RULESET.duelRules(),
                RULESET.synergies(), options.getFirst(), roster, available,
                roster.size() > available.size() ? roster.getLast() : null, availableMagic, List.of(), 0, 0));
        assertThat(available).contains(decision.fighter());
        assertThat(decision.stance()).isNotNull();
        if (decision.magic() != null) {
            assertThat(availableMagic).contains(decision.magic());
        }
    }

    @Test
    void randomLegalDecisionsAreAlwaysLegal() {
        Random scenario = new Random(11);
        RandomLegalStrategy cpu = new RandomLegalStrategy(new SeededRandomSource(3));
        for (int run = 0; run < 1_000; run++) {
            assertLegal(cpu, scenario);
        }
    }

    @Test
    void greedyPowerDecisionsAreAlwaysLegal() {
        Random scenario = new Random(12);
        GreedyPowerStrategy cpu = new GreedyPowerStrategy(new SeededRandomSource(3));
        for (int run = 0; run < 1_000; run++) {
            assertLegal(cpu, scenario);
        }
    }

    @Test
    void randomLegalSometimesHoldsAndSometimesSpendsMagic() {
        RandomLegalStrategy cpu = new RandomLegalStrategy(new SeededRandomSource(5));
        List<CharacterDefinition> roster = DECK.characters().subList(0, 5);
        int spent = 0;
        for (int i = 0; i < 300; i++) {
            CpuDuelDecision decision = cpu.chooseDuel(new CpuDuelContext(PlayerSide.PLAYER_ONE, RULESET.duelRules(),
                    RULESET.synergies(), RULESET.events().getFirst(), roster, roster, null, DECK.magic().subList(0, 2),
                    List.of(), 0, 0));
            spent += decision.magic() == null ? 0 : 1;
        }
        assertThat(spent).isBetween(170, 230); // two cards and "none": about two thirds spend magic
    }

    /** Greedy ignores its random source: identical contexts give identical decisions. */
    @Test
    void greedyPowerIsDeterministic() {
        Random scenario = new Random(21);
        for (int run = 0; run < 200; run++) {
            List<CharacterDefinition> roster = randomSubset(DECK.characters(), 5, scenario);
            CpuDuelContext context = new CpuDuelContext(PlayerSide.PLAYER_TWO, RULESET.duelRules(), RULESET.synergies(),
                    RULESET.events().get(scenario.nextInt(RULESET.events().size())), roster, roster, null,
                    randomSubset(DECK.magic(), 2, scenario), List.of(), 0, 0);
            assertThat(new GreedyPowerStrategy(new SeededRandomSource(1)).chooseDuel(context))
                    .isEqualTo(new GreedyPowerStrategy(new SeededRandomSource(2)).chooseDuel(context));
        }
    }

    @Test
    void greedyPowerDraftsTheHighestStatTotal() {
        List<CharacterDefinition> offer = List.of(DECK.character("knight_stone_wall"), DECK.character("ninja_steel_leaf"),
                DECK.character("mage_flame_weaver"));
        assertThat(new GreedyPowerStrategy(new SeededRandomSource(1)).chooseDraftPick(new CpuDraftContext(offer, List.of())))
                .isEqualTo(DECK.character("ninja_steel_leaf"));
    }

    /**
     * Greedy fields the fighter and stance with the highest own Duel Power. Under Blood Moon (+2 ATK),
     * Mist Runner in Speed has 8+5+10+10 = 33. The next best options are Flame Weaver in Attack, 11+3+6+11 = 31,
     * and Stone Wall or Iron Guard in Defense with Knight Guard I, 32.
     */
    @Test
    void greedyPowerFieldsItsStrongestFighterInItsBestStance() {
        List<CharacterDefinition> roster = List.of(DECK.character("knight_stone_wall"), DECK.character("ninja_mist_runner"),
                DECK.character("mage_flame_weaver"), DECK.character("pirate_reef_warden"), DECK.character("knight_iron_guard"));
        BattlefieldEventDefinition bloodMoon = RULESET.eventRules().find("blood-moon");
        CpuDuelDecision decision = new GreedyPowerStrategy(new SeededRandomSource(1)).chooseDuel(new CpuDuelContext(
                PlayerSide.PLAYER_ONE, RULESET.duelRules(), RULESET.synergies(), bloodMoon, roster, roster, null, List.of(),
                List.of(), 0, 0));
        assertThat(decision.fighter().getId()).isEqualTo("ninja_mist_runner");
        assertThat(decision.stance().name()).isEqualTo("SPEED");
    }
}
