package com.arcclash.backend.game.cpu;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.DuelRules;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.event.BattlefieldEventCatalog;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.random.SeededRandomSource;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class WeightedCpuStrategyTest {

    private static final Deck DECK = Deck.starter();
    private static final List<BattlefieldEventDefinition> EVENTS = new BattlefieldEventCatalog().getEvents();

    private static List<CharacterDefinition> randomSubset(List<CharacterDefinition> source, int size, Random random) {
        List<CharacterDefinition> copy = new ArrayList<>(source);
        Collections.shuffle(copy, random);
        return List.copyOf(copy.subList(0, size));
    }

    private static CharacterDefinition fighter(String id, int atk, int def, int spd, String faction) {
        return new CharacterDefinition(id, id, new CharacterStats(atk, def, spd), Set.of(faction));
    }

    /** Every decision is legal for its context, across thousands of random contexts. */
    @Test
    void decisionsAreAlwaysLegal() {
        Random scenario = new Random(2026);
        WeightedCpuStrategy cpu = new WeightedCpuStrategy(new SeededRandomSource(7));
        for (int run = 0; run < 2_000; run++) {
            List<CharacterDefinition> offer = randomSubset(DECK.characters(), 3, scenario);
            assertThat(offer).contains(cpu.chooseDraftPick(new CpuDraftContext(offer, List.of())));

            List<CharacterDefinition> roster = randomSubset(DECK.characters(), 5, scenario);
            List<MagicCardDefinition> magic = cpu.chooseMagic(new CpuMagicContext(DECK.magic(), roster));
            assertThat(magic).hasSize(2).doesNotHaveDuplicates();
            assertThat(DECK.magic()).containsAll(magic);

            List<CharacterDefinition> available = roster.subList(0, 1 + scenario.nextInt(5));
            List<BattlefieldEventDefinition> eventOptions = List.of(EVENTS.get(run % 4), EVENTS.get((run + 1) % 4));
            BattlefieldEventDefinition event = cpu.chooseEvent(new CpuEventContext(PlayerSide.PLAYER_TWO,
                    eventOptions, available, randomSubset(DECK.characters(), 1 + scenario.nextInt(21), scenario)));
            assertThat(eventOptions).contains(event);

            List<MagicCardDefinition> availableMagic = magic.subList(0, scenario.nextInt(3));
            List<RevealedAction> history = new ArrayList<>();
            for (int i = 0; i < scenario.nextInt(5); i++) {
                history.add(new RevealedAction(DECK.characters().get(i), Stance.values()[scenario.nextInt(3)], null));
            }
            CpuDuelDecision decision = cpu.chooseDuel(new CpuDuelContext(PlayerSide.PLAYER_TWO, DuelRules.PROTOTYPE,
                    EVENTS.get(scenario.nextInt(4)), available, availableMagic, history, scenario.nextInt(3),
                    scenario.nextInt(3)));
            assertThat(available).contains(decision.fighter());
            assertThat(decision.stance()).isNotNull();
            if (decision.magic() != null) {
                assertThat(availableMagic).contains(decision.magic());
            }
        }
    }

    @Test
    void sameSeedAndContextGiveTheSameDecisions() {
        List<CharacterDefinition> roster = DECK.characters().subList(0, 5);
        CpuDuelContext context = new CpuDuelContext(PlayerSide.PLAYER_TWO, DuelRules.PROTOTYPE, EVENTS.getFirst(),
                roster, DECK.magic().subList(0, 2), List.of(), 0, 0);

        List<CpuDuelDecision> first = new ArrayList<>();
        List<CpuDuelDecision> second = new ArrayList<>();
        WeightedCpuStrategy a = new WeightedCpuStrategy(new SeededRandomSource(99));
        WeightedCpuStrategy b = new WeightedCpuStrategy(new SeededRandomSource(99));
        for (int i = 0; i < 50; i++) {
            first.add(a.chooseDuel(context));
            second.add(b.chooseDuel(context));
        }
        assertThat(second).isEqualTo(first);
    }

    @Test
    void draftPrefersStrongerCardsWithoutBeingDeterministic() {
        CharacterDefinition weak = fighter("weak", 3, 3, 3, "Mage");
        CharacterDefinition strong = fighter("strong", 8, 8, 8, "Mage");
        CharacterDefinition medium = fighter("medium", 7, 7, 7, "Mage");
        WeightedCpuStrategy cpu = new WeightedCpuStrategy(new SeededRandomSource(1));
        Map<String, Integer> counts = new java.util.HashMap<>();
        for (int i = 0; i < 1_000; i++) {
            counts.merge(cpu.chooseDraftPick(new CpuDraftContext(List.of(weak, strong, medium), List.of())).getId(), 1, Integer::sum);
        }
        assertThat(counts.get("strong")).isGreaterThan(counts.get("medium"));
        assertThat(counts.getOrDefault("medium", 0)).isGreaterThan(counts.getOrDefault("weak", 0));
        assertThat(counts.get("strong")).isLessThan(1_000);
    }

    @Test
    void duelStanceExploitsTheOpponentsRevealedTendency() {
        CharacterDefinition balanced = fighter("balanced", 6, 6, 6, "Mage");
        List<RevealedAction> alwaysAttack = List.of(
                new RevealedAction(DECK.characters().get(0), Stance.ATTACK, null),
                new RevealedAction(DECK.characters().get(1), Stance.ATTACK, null),
                new RevealedAction(DECK.characters().get(2), Stance.ATTACK, null),
                new RevealedAction(DECK.characters().get(3), Stance.ATTACK, null));
        CpuDuelContext context = new CpuDuelContext(PlayerSide.PLAYER_TWO, DuelRules.PROTOTYPE,
                EVENTS.get(3) /* wind festival: no effect on a Mage */, List.of(balanced), List.of(), alwaysAttack, 2, 2);
        WeightedCpuStrategy cpu = new WeightedCpuStrategy(new SeededRandomSource(3));
        Map<Stance, Integer> counts = new EnumMap<>(Stance.class);
        for (int i = 0; i < 1_000; i++) {
            counts.merge(cpu.chooseDuel(context).stance(), 1, Integer::sum);
        }
        // Defense counters Attack, Speed is countered by Attack.
        assertThat(counts.get(Stance.DEFENSE)).isGreaterThan(counts.getOrDefault(Stance.ATTACK, 0));
        assertThat(counts.getOrDefault(Stance.ATTACK, 0)).isGreaterThan(counts.getOrDefault(Stance.SPEED, 0));
    }

    @Test
    void magicIsSometimesSavedAndSometimesUsed() {
        List<CharacterDefinition> roster = DECK.characters().subList(0, 5);
        CpuDuelContext context = new CpuDuelContext(PlayerSide.PLAYER_TWO, DuelRules.PROTOTYPE, EVENTS.getFirst(),
                roster, DECK.magic().subList(0, 2), List.of(), 0, 0);
        WeightedCpuStrategy cpu = new WeightedCpuStrategy(new SeededRandomSource(5));
        int used = 0;
        for (int i = 0; i < 1_000; i++) {
            if (cpu.chooseDuel(context).magic() != null) {
                used++;
            }
        }
        assertThat(used).isBetween(1, 999);
    }

    @Test
    void eventChoiceFavoursEventsThatHelpItsOwnFighters() {
        List<CharacterDefinition> knights = DECK.characters().stream()
                .filter(c -> c.getFactions().contains("Knight")).toList();
        List<CharacterDefinition> pirates = DECK.characters().stream()
                .filter(c -> c.getFactions().contains("Pirate")).toList();
        BattlefieldEventDefinition knightsKingdom = EVENTS.get(2);
        BattlefieldEventDefinition heavyFog = EVENTS.get(1);
        WeightedCpuStrategy cpu = new WeightedCpuStrategy(new SeededRandomSource(8));
        int kingdom = 0;
        for (int i = 0; i < 1_000; i++) {
            if (cpu.chooseEvent(new CpuEventContext(PlayerSide.PLAYER_TWO, List.of(heavyFog, knightsKingdom), knights,
                    pirates)) == knightsKingdom) {
                kingdom++;
            }
        }
        assertThat(kingdom).isGreaterThan(900);
    }

    @Test
    void magicSelectionNeverRepeatsACard() {
        WeightedCpuStrategy cpu = new WeightedCpuStrategy(new SeededRandomSource(4));
        Set<String> seenPairs = new HashSet<>();
        for (int i = 0; i < 500; i++) {
            List<MagicCardDefinition> pick = cpu.chooseMagic(new CpuMagicContext(DECK.magic(), DECK.characters().subList(0, 5)));
            assertThat(pick.get(0)).isNotEqualTo(pick.get(1));
            seenPairs.add(pick.get(0).getId() + "+" + pick.get(1).getId());
        }
        assertThat(seenPairs.size()).as("weighted, not fixed").isGreaterThan(3);
    }
}
