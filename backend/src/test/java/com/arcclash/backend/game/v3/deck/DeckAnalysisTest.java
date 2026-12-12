package com.arcclash.backend.game.v3.deck;

import com.arcclash.backend.content.data.ContentDocuments;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.SyntheticExpansion;
import com.arcclash.backend.game.v3.content.ContentValidator;
import com.arcclash.backend.game.v3.match.QuickDuelRulesV3;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.deck.DeckAnalysis.MagicCompatibility;
import com.arcclash.backend.game.v3.deck.DeckAnalysis.Result;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.synergy.ShapedSynergy;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.game.v3.synergy.SynergyEngine;
import com.arcclash.backend.game.v3.synergy.SynergySelection;
import org.assertj.core.data.Offset;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Deck analysis (expansion specification 14) on the approved Wave 1 development content: composition,
 * stats and magic compatibility, and potential synergies that the real synergy engine confirms.
 */
class DeckAnalysisTest {
    static final ContentRuleset WAVE_1 = ContentDocuments.read(resource("/content/development/dev-e5-wave1/ruleset.json"));

    static String resource(String path) {
        try (InputStream in = DeckAnalysisTest.class.getResourceAsStream(path)) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    private static List<String> of(String faction, int count) {
        return WAVE_1.characters().stream().filter(c -> c.faction().equals(faction)).limit(count)
                .map(CharacterCard::id).toList();
    }

    private static List<String> concat(List<String> first, List<String> second) {
        return Stream.concat(first.stream(), second.stream()).toList();
    }

    private static Set<String> ids(Result result) {
        Set<String> ids = new HashSet<>();
        result.tiers().forEach(t -> ids.add(t.synergyId()));
        result.partnerships().forEach(p -> ids.add(p.synergyId()));
        result.pairs().forEach(p -> ids.add(p.synergyId()));
        result.chains().forEach(c -> ids.add(c.synergyId()));
        return ids;
    }

    @Test
    void composesTheReadyMadeDeckFromThePrintedCards() {
        List<String> deck = WAVE_1.characters().stream().filter(c -> c.faction().equals("Ninja")).limit(6)
                .map(CharacterCard::id).toList();
        List<String> characters = concat(concat(deck, of("Pirate", 5)), concat(of("Knight", 5), of("Mage", 5)));
        Result result = DeckAnalysis.analyse(WAVE_1, new ContentDeck(characters, List.of()));

        assertThat(result.characterCount()).isEqualTo(21);
        assertThat(result.factions()).extracting(DeckAnalysis.FactionCount::faction)
                .containsExactly("Ninja", "Knight", "Mage", "Pirate");
        assertThat(result.factions().getFirst().characters()).isEqualTo(6);
        List<CharacterCard> cards = characters.stream().map(id -> WAVE_1.character(id).orElseThrow()).toList();
        double attack = cards.stream().mapToInt(c -> c.stats().getAttack()).average().orElseThrow();
        assertThat(result.stats().averageAttack()).isEqualTo(Math.round(attack * 10) / 10.0);
        assertThat(result.stats().distribution()).extracting(DeckAnalysis.StatDistribution::stat)
                .containsExactly("ATTACK", "DEFENSE", "SPEED", "TOTAL");
        assertThat(result.stats().distribution()).allSatisfy(d -> assertThat(
                d.values().stream().mapToInt(DeckAnalysis.ValueCount::count).sum()).isEqualTo(21));
        int tags = cards.stream().filter(c -> c.ability() != null).mapToInt(c -> c.ability().tags().size()).sum();
        assertThat(result.abilityCategories().stream().mapToInt(DeckAnalysis.CategoryCount::count).sum())
                .isEqualTo(tags);
    }

    @Test
    void aFiveFighterFactionReachesOnlyItsHighestTierAndItsOwnOrder() {
        // Five Ninja: every roster is five Ninja, so tier III only; tiers I and II need other cards.
        Result result = DeckAnalysis.analyse(WAVE_1, new ContentDeck(of("Ninja", 5), List.of()));

        assertThat(result.tiers()).extracting(DeckAnalysis.PotentialTier::tier).containsExactly("III");
        assertThat(result.partnerships()).isEmpty();
        assertThat(result.pairs()).allSatisfy(p -> assertThat(p.from() + p.to()).isEqualTo("NinjaNinja"));
        assertThat(result.chains()).allSatisfy(c -> assertThat(List.of(c.first(), c.second(), c.third()))
                .containsOnly("Ninja"));
    }

    @Test
    void twoFactionsReachEveryTierTheirCountsAllowAndTheirPartnership() {
        Result result = DeckAnalysis.analyse(WAVE_1, new ContentDeck(concat(of("Ninja", 15), of("Pirate", 6)), List.of()));

        assertThat(result.tiers()).extracting(t -> t.faction() + " " + t.tier())
                .containsExactly("Ninja I", "Ninja II", "Ninja III", "Pirate I", "Pirate II", "Pirate III");
        assertThat(result.partnerships()).allSatisfy(p -> assertThat(List.of(p.first(), p.second()))
                .containsExactly("Ninja", "Pirate"));
        assertThat(result.pairs()).allSatisfy(p -> assertThat(List.of(p.from(), p.to())).isSubsetOf("Ninja", "Pirate"));
        assertThat(ids(result)).allSatisfy(id -> assertThat(id).doesNotContain("knight").doesNotContain("mage"));
    }

    @Test
    void lessThanAFullRosterHasNoPotentialSynergy() {
        Result result = DeckAnalysis.analyse(WAVE_1, new ContentDeck(of("Knight", 4), List.of()));

        assertThat(result.characterCount()).isEqualTo(4);
        assertThat(ids(result)).isEmpty();
    }

    @Test
    void unknownAndRepeatedIdsAreLeftToTheValidation() {
        List<String> knights = of("Knight", 3);
        Result result = DeckAnalysis.analyse(WAVE_1, new ContentDeck(
                List.of(knights.get(0), knights.get(0), knights.get(1), "no_such_card", knights.get(2)),
                List.of("no-such-magic")));

        assertThat(result.characterCount()).isEqualTo(3);
        assertThat(result.magicCount()).isZero();
    }

    @Test
    void factionMagicReportsItsEligibleFightersAndTheChanceOfBeingOffered() {
        SourceDefinition ninjaMagic = WAVE_1.magic().stream().filter(m -> "Ninja".equals(m.faction())).findFirst()
                .orElseThrow();
        SourceDefinition universal = WAVE_1.magic().stream().filter(m -> m.faction() == null).findFirst().orElseThrow();
        List<String> magic = List.of(ninjaMagic.id(), universal.id());

        assertThat(compatibility(List.of(), magic)).containsExactly(
                new MagicCompatibility(ninjaMagic.id(), "Ninja", 0, 0.0, "UNUSABLE"),
                new MagicCompatibility(universal.id(), null, 0, null, "UNIVERSAL"));
        assertThat(compatibility(of("Ninja", 1), magic).getFirst())
                .isEqualTo(new MagicCompatibility(ninjaMagic.id(), "Ninja", 1, 0.714, "RARE"));
        assertThat(compatibility(of("Ninja", 2), magic).getFirst().offeredChance()).isEqualTo(0.929);
        assertThat(compatibility(of("Ninja", 3), magic).getFirst())
                .isEqualTo(new MagicCompatibility(ninjaMagic.id(), "Ninja", 3, 0.985, "USABLE"));
    }

    private static List<MagicCompatibility> compatibility(List<String> characters, List<String> magic) {
        return DeckAnalysis.analyse(WAVE_1, new ContentDeck(characters, magic)).magic();
    }

    /**
     * Independent check of the composition shortcut: for small random decks, enumerate every actual
     * five-card roster and every order of up to three of its fighters, ask the engine, and compare.
     */
    @Test
    void potentialSynergiesAreExactlyThoseSomeRosterAndOrderOfTheDeckActivates() {
        Random random = new Random(6);
        for (int round = 0; round < 40; round++) {
            List<CharacterCard> pool = new ArrayList<>(WAVE_1.characters());
            Collections.shuffle(pool, random);
            assertMatchesEveryRealRoster(WAVE_1, pool.subList(0, 5 + random.nextInt(4)));
        }
    }

    /** Full 21-card decks: every one of the C(21,5) real rosters and every order, on Wave 1. */
    @Test
    void fullWave1DecksMatchEveryRealRosterAndOrder() {
        Random random = new Random(21);
        for (int round = 0; round < 3; round++) {
            List<CharacterCard> pool = new ArrayList<>(WAVE_1.characters());
            Collections.shuffle(pool, random);
            assertMatchesEveryRealRoster(WAVE_1, pool.subList(0, ContentDeck.CHARACTERS));
        }
    }

    /**
     * The future collection's size: twelve factions with the approved partnership map, 15 characters
     * each (synthetic, not game content). Full decks spread over many factions still match the engine.
     */
    @Test
    void fullTwelveFactionDecksMatchEveryRealRosterAndOrder() {
        ContentRuleset expansion = SyntheticExpansion.ruleset();
        Random random = new Random(12);
        for (int round = 0; round < 3; round++) {
            List<CharacterCard> pool = new ArrayList<>(expansion.characters());
            Collections.shuffle(pool, random);
            assertMatchesEveryRealRoster(expansion, pool.subList(0, ContentDeck.CHARACTERS));
        }
    }

    @Test
    void anOversizedDeckReportsNoPotentialSynergyAndStaysCheap() {
        ContentRuleset expansion = SyntheticExpansion.ruleset();
        List<String> characters = expansion.characters().stream().limit(64).map(CharacterCard::id).toList();
        Result result = DeckAnalysis.analyse(expansion, new ContentDeck(characters, List.of()));

        assertThat(result.characterCount()).isEqualTo(64);
        assertThat(ids(result)).isEmpty();
    }

    /**
     * Latency at the future collection's size (twelve factions) for legal decks of diverse faction
     * shapes; measured at 1–16 ms on a developer machine, bounded generously here.
     */
    @Test
    void legalDecksOfTwelveFactionsAreAnalysedQuickly() {
        ContentRuleset expansion = SyntheticExpansion.ruleset();
        List<String> factions = SyntheticExpansion.FACTIONS;
        int[][] shapes = {{2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 1, 1}, {3, 3, 3, 3, 3, 3, 3}, {5, 5, 5, 5, 1},
                {4, 4, 4, 3, 3, 3}, {3, 3, 3, 3, 3, 1, 1, 1, 1, 1, 1}};
        for (int[] shape : shapes) {
            List<String> ids = new ArrayList<>();
            for (int f = 0; f < shape.length; f++) {
                for (int k = 0; k < shape[f]; k++) {
                    ids.add(SyntheticExpansion.characterId(factions.get(f), k));
                }
            }
            ContentDeck deck = new ContentDeck(ids, List.of());
            DeckAnalysis.analyse(expansion, deck);
            long started = System.nanoTime();
            DeckAnalysis.analyse(expansion, deck);
            assertThat((System.nanoTime() - started) / 1_000_000).as("ms for %s", ids).isLessThan(500);
        }
    }

    /**
     * The offered chance (specification 8.3) against the real draft: five offers of three distinct
     * never-offered characters from a 21-card deck, drawn by {@link QuickDuelRulesV3#draftOffer}.
     */
    @Test
    void theOfferedChanceMatchesTheRealDraftOffers() {
        List<String> deck = new ArrayList<>();
        for (int i = 0; i < ContentDeck.CHARACTERS; i++) {
            deck.add("c" + i);
        }
        SeededRandomSource random = new SeededRandomSource(8_3L);
        int sets = 20_000;
        int[] hits = new int[7];
        for (int set = 0; set < sets; set++) {
            Set<String> offered = new LinkedHashSet<>();
            for (int pick = 0; pick < 5; pick++) {
                offered.addAll(QuickDuelRulesV3.draftOffer(deck, offered, random));
            }
            for (int k = 1; k <= 6; k++) {
                // The first k characters stand for the eligible ones.
                if (deck.subList(0, k).stream().anyMatch(offered::contains)) {
                    hits[k]++;
                }
            }
        }
        for (int k = 1; k <= 6; k++) {
            double expected = ContentValidator.offeredChance(k, ContentDeck.CHARACTERS);
            double tolerance = 4 * Math.sqrt(expected * (1 - expected) / sets) + 1e-9;
            assertThat((double) hits[k] / sets).as("k=%d", k).isCloseTo(expected, Offset.offset(tolerance));
        }
    }

    private static void assertMatchesEveryRealRoster(ContentRuleset ruleset, List<CharacterCard> deck) {
        SynergyCatalog catalog = SynergyCatalog.from(ruleset);
        Set<String> expected = new HashSet<>();
        for (List<CharacterCard> roster : subsets(deck, SynergyEngine.ROSTER_SIZE)) {
            List<String> factions = roster.stream().map(CharacterCard::faction).toList();
            for (CharacterCard fighter : roster) {
                collect(expected, SynergyEngine.select(catalog, factions, List.of(), fighter.faction()), true);
                for (CharacterCard first : roster) {
                    if (first == fighter) {
                        continue;
                    }
                    collect(expected, SynergyEngine.select(catalog, factions, List.of(played(first)),
                            fighter.faction()), false);
                    for (CharacterCard second : roster) {
                        if (second != first && second != fighter) {
                            collect(expected, SynergyEngine.select(catalog, factions,
                                    List.of(played(first), played(second)), fighter.faction()), false);
                        }
                    }
                }
            }
        }
        Result result = DeckAnalysis.analyse(ruleset, new ContentDeck(deck.stream().map(CharacterCard::id).toList(),
                List.of()));
        assertThat(ids(result)).as("deck %s", deck.stream().map(CharacterCard::id).toList())
                .containsExactlyInAnyOrderElementsOf(expected);
    }

    private static void collect(Set<String> ids, SynergySelection selection, boolean roster) {
        if (roster) {
            selection.tier().map(ShapedSynergy::id).ifPresent(ids::add);
            selection.partnership().map(ShapedSynergy::id).ifPresent(ids::add);
        } else {
            selection.battleOrder().map(ShapedSynergy::id).ifPresent(ids::add);
        }
    }

    private static HistoryEntry played(CharacterCard card) {
        return new HistoryEntry(card.faction(), Stance.DEFENSE, DuelResult.LOST);
    }

    private static <T> List<List<T>> subsets(List<T> items, int size) {
        List<List<T>> result = new ArrayList<>();
        subsets(items, size, 0, new ArrayList<>(), result);
        return result;
    }

    private static <T> void subsets(List<T> items, int size, int from, List<T> chosen, List<List<T>> result) {
        if (chosen.size() == size) {
            result.add(List.copyOf(chosen));
            return;
        }
        for (int i = from; i < items.size(); i++) {
            chosen.add(items.get(i));
            subsets(items, size, i + 1, chosen, result);
            chosen.removeLast();
        }
    }
}
