package com.arcclash.backend.game.cpu;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.DuelRules;
import com.arcclash.backend.game.synergy.RosterSynergy;
import com.arcclash.backend.game.synergy.SynergyRules;
import com.arcclash.backend.game.effect.EffectTarget;
import com.arcclash.backend.game.effect.PrintedEffect;
import com.arcclash.backend.game.duel.Stat;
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
    private static final List<BattlefieldEventDefinition> EVENTS = new BattlefieldEventCatalog().getPrototype1Events();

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
            BattlefieldEventDefinition event = cpu.chooseEvent(new CpuEventContext(PlayerSide.PLAYER_TWO, DuelRules.PROTOTYPE,
                    eventOptions, available, randomSubset(DECK.characters(), 1 + scenario.nextInt(21), scenario)));
            assertThat(eventOptions).contains(event);

            List<MagicCardDefinition> availableMagic = magic.subList(0, scenario.nextInt(3));
            List<RevealedAction> history = new ArrayList<>();
            for (int i = 0; i < scenario.nextInt(5); i++) {
                history.add(new RevealedAction(DECK.characters().get(i), Stance.values()[scenario.nextInt(3)], null));
            }
            CpuDuelDecision decision = cpu.chooseDuel(new CpuDuelContext(PlayerSide.PLAYER_TWO, DuelRules.PROTOTYPE,
                    SynergyRules.NONE, EVENTS.get(scenario.nextInt(4)), roster, available, null, availableMagic, history, scenario.nextInt(3),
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
        CpuDuelContext context = new CpuDuelContext(PlayerSide.PLAYER_TWO, DuelRules.PROTOTYPE, SynergyRules.NONE,
                EVENTS.getFirst(), roster, roster, null, DECK.magic().subList(0, 2), List.of(), 0, 0);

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
        CpuDuelContext context = new CpuDuelContext(PlayerSide.PLAYER_TWO, DuelRules.PROTOTYPE, SynergyRules.NONE,
                EVENTS.get(3) /* wind festival: no effect on a Mage */, List.of(balanced), List.of(balanced), null,
                List.of(), alwaysAttack, 2, 2);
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
        CpuDuelContext context = new CpuDuelContext(PlayerSide.PLAYER_TWO, DuelRules.PROTOTYPE, SynergyRules.NONE,
                EVENTS.getFirst(), roster, roster, null, DECK.magic().subList(0, 2), List.of(), 0, 0);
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
            if (cpu.chooseEvent(new CpuEventContext(PlayerSide.PLAYER_TWO, DuelRules.PROTOTYPE, List.of(heavyFog, knightsKingdom), knights,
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

    @Test
    void duelChoicesUseTheContextsPinnedCounterBonus() {
        CharacterDefinition balanced = fighter("balanced", 6, 6, 6, "Mage");
        List<RevealedAction> alwaysAttack = List.of(
                new RevealedAction(DECK.characters().get(0), Stance.ATTACK, null),
                new RevealedAction(DECK.characters().get(1), Stance.ATTACK, null));
        Map<Integer, Integer> defenseCounts = new java.util.HashMap<>();
        for (int bonus : List.of(0, 12)) {
            CpuDuelContext context = new CpuDuelContext(PlayerSide.PLAYER_TWO, new DuelRules(bonus), SynergyRules.NONE,
                    EVENTS.get(3), List.of(balanced), List.of(balanced), null, List.of(), alwaysAttack, 0, 0);
            WeightedCpuStrategy cpu = new WeightedCpuStrategy(new SeededRandomSource(11));
            int defense = 0;
            for (int i = 0; i < 600; i++) {
                if (cpu.chooseDuel(context).stance() == Stance.DEFENSE) {
                    defense++;
                }
            }
            defenseCounts.put(bonus, defense);
        }
        // Without a counter bonus every stance is worth the same; a large pinned bonus makes countering Attack dominant.
        assertThat(defenseCounts.get(12)).isGreaterThan(500);
        assertThat(defenseCounts.get(0)).isLessThan(300);
    }

    @Test
    void duelChoicesCountTheCpusOwnSynergies() {
        CharacterDefinition ninja = fighter("ninja", 5, 5, 5, "Ninja");
        CharacterDefinition mage = fighter("mage", 5, 5, 5, "Mage");
        List<CharacterDefinition> drafted = List.of(ninja, fighter("n2", 5, 5, 5, "Ninja"), fighter("n3", 5, 5, 5, "Ninja"),
                mage, fighter("m2", 5, 5, 5, "Mage"));
        SynergyRules ninjaPack = new SynergyRules(List.of(new RosterSynergy("ninja-pack", "Ninja", List.of(
                new RosterSynergy.Tier(3, "Ninja Pack II",
                        List.of(new PrintedEffect.StatChange(EffectTarget.SELF, Stat.SPEED, 3)))))), List.of());
        Map<SynergyRules, Integer> ninjaPicks = new java.util.HashMap<>();
        for (SynergyRules synergies : List.of(SynergyRules.NONE, ninjaPack)) {
            CpuDuelContext context = new CpuDuelContext(PlayerSide.PLAYER_TWO, DuelRules.PROTOTYPE, synergies,
                    EVENTS.get(0), drafted, List.of(ninja, mage), null, List.of(), List.of(), 0, 0);
            WeightedCpuStrategy cpu = new WeightedCpuStrategy(new SeededRandomSource(12));
            int picks = 0;
            for (int i = 0; i < 600; i++) {
                if (cpu.chooseDuel(context).fighter() == ninja) {
                    picks++;
                }
            }
            ninjaPicks.put(synergies, picks);
        }
        assertThat(ninjaPicks.get(SynergyRules.NONE)).isBetween(200, 400);
        assertThat(ninjaPicks.get(ninjaPack)).isGreaterThan(450);
    }

    @Test
    void decksWithShieldAndSwapMagicStayLegalAndTheShieldGetsUsed() {
        List<MagicCardDefinition> deck = new ArrayList<>(DECK.magic().subList(0, 6));
        deck.add(new MagicCardDefinition("mirror-curse", "Mirror Curse", "Swap the opposing fighter's ATK and DEF.",
                List.of(new PrintedEffect.Swap(EffectTarget.OPPONENT, Stat.ATTACK, Stat.DEFENSE))));
        deck.add(new MagicCardDefinition("spell-shield", "Spell Shield", "Negate one harmful opposing effect.",
                List.of(new PrintedEffect.Shield())));
        WeightedCpuStrategy cpu = new WeightedCpuStrategy(new SeededRandomSource(13));
        Random scenario = new Random(14);
        Set<String> used = new HashSet<>();
        for (int run = 0; run < 500; run++) {
            List<CharacterDefinition> roster = randomSubset(DECK.characters(), 5, scenario);
            List<MagicCardDefinition> magic = cpu.chooseMagic(new CpuMagicContext(deck, roster));
            assertThat(deck).containsAll(magic);
            CpuDuelDecision decision = cpu.chooseDuel(new CpuDuelContext(PlayerSide.PLAYER_TWO, DuelRules.PROTOTYPE,
                    SynergyRules.NONE, EVENTS.get(scenario.nextInt(4)), roster, roster, null, magic, List.of(), 0, 0));
            assertThat(roster).contains(decision.fighter());
            if (decision.magic() != null) {
                assertThat(magic).contains(decision.magic());
                used.add(decision.magic().getId());
            }
        }
        assertThat(used).contains("spell-shield", "mirror-curse");
    }

    /** Every printed effect kind, on both targets, is scored and played legally. */
    @Test
    void everyPrintedEffectKindIsHandledLegally() {
        List<MagicCardDefinition> deck = List.of(
                card("self-swap", new PrintedEffect.Swap(EffectTarget.SELF, Stat.ATTACK, Stat.SPEED)),
                card("force-self", new PrintedEffect.ForceStance(EffectTarget.SELF, Stance.DEFENSE)),
                card("force-opponent", new PrintedEffect.ForceStance(EffectTarget.OPPONENT, Stance.SPEED)),
                card("randomize-self", new PrintedEffect.RandomizeStance(EffectTarget.SELF)),
                card("randomize-opponent", new PrintedEffect.RandomizeStance(EffectTarget.OPPONENT)),
                card("cancel-self", new PrintedEffect.CancelCounterBonus(EffectTarget.SELF)),
                card("cancel-opponent", new PrintedEffect.CancelCounterBonus(EffectTarget.OPPONENT)),
                card("power-down", new PrintedEffect.PowerChange(EffectTarget.OPPONENT, -2)));
        WeightedCpuStrategy cpu = new WeightedCpuStrategy(new SeededRandomSource(15));
        Random scenario = new Random(16);
        Set<String> used = new HashSet<>();
        for (int run = 0; run < 400; run++) {
            List<CharacterDefinition> roster = randomSubset(DECK.characters(), 5, scenario);
            List<MagicCardDefinition> magic = cpu.chooseMagic(new CpuMagicContext(deck, roster));
            List<MagicCardDefinition> hand = List.of(deck.get(scenario.nextInt(8)), deck.get(scenario.nextInt(8)))
                    .stream().distinct().toList();
            CpuDuelDecision decision = cpu.chooseDuel(new CpuDuelContext(PlayerSide.PLAYER_TWO, DuelRules.PROTOTYPE,
                    SynergyRules.NONE, EVENTS.get(scenario.nextInt(4)), roster, roster, null, hand, List.of(), 0, 0));
            assertThat(deck).containsAll(magic);
            if (decision.magic() != null) {
                assertThat(hand).contains(decision.magic());
                used.add(decision.magic().getId());
            }
        }
        assertThat(used).hasSizeGreaterThan(4);
    }

    private static MagicCardDefinition card(String id, PrintedEffect effect) {
        return new MagicCardDefinition(id, id, "Test card " + id + ".", List.of(effect));
    }
}
