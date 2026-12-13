package com.arcclash.backend.game.v3.arena;

import com.arcclash.backend.game.v3.content.ContentValidator;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.arena.ArenaRules.ArenaRecord;
import com.arcclash.backend.game.v3.arena.ArenaRules.Opponent;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.cpu.ladder.CpuDifficulty;
import com.arcclash.backend.game.v3.cpu.ladder.CpuPersonality;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.ruleset.development.CpuDeck;
import com.arcclash.backend.ruleset.development.DevelopmentPack;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * The Draft Arena's pure rules (E9, specification 13.4) on the complete development collection
 * ({@code dev-e5-wave4}: 180 characters, 24 CPU decks): offers, the guaranteed completion of the deck,
 * the difficulty table, the opponent draw and the record. Seeded throughout.
 */
class ArenaRulesTest {
    private static final int SEEDS = 400;
    private static DevelopmentPack pack;
    private static ContentRuleset ruleset;
    private static Map<String, String> factionOf;

    @BeforeAll
    static void load() throws IOException {
        String base = "/content/development/dev-e5-wave4/";
        pack = DevelopmentPack.read(resource(base + "ruleset.json"), resource(base + "pack.json"),
                resource(base + "cpu-decks.json"));
        ruleset = pack.ruleset();
        factionOf = new HashMap<>();
        ruleset.characters().forEach(c -> factionOf.put(c.id(), c.faction()));
    }

    private static String resource(String path) throws IOException {
        try (InputStream in = ArenaRulesTest.class.getResourceAsStream(path)) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    /** One complete deck draft with random picks; asserts every offer on the way. */
    private static ContentDeck draftOnce(long seed, ContentRuleset content) {
        SeededRandomSource random = new SeededRandomSource(seed);
        Random picker = new Random(seed ^ 0x5DEECE66DL);
        List<String> offered = new ArrayList<>();
        List<String> characters = new ArrayList<>();
        for (int pick = 1; pick <= ArenaRules.CHARACTER_PICKS; pick++) {
            List<String> offer = ArenaRules.characterOffer(content.characters(), offered, random);
            assertThat(offer).hasSize(3).doesNotHaveDuplicates();
            assertThat(Collections.disjoint(offer, offered)).as("never offered before").isTrue();
            offered.addAll(offer);
            characters.add(offer.get(picker.nextInt(3)));
        }
        assertThat(offered).hasSize(63).doesNotHaveDuplicates();
        Set<String> factions = new HashSet<>();
        characters.forEach(id -> factions.add(content.character(id).orElseThrow().faction()));
        List<String> magicOffered = new ArrayList<>();
        List<String> magic = new ArrayList<>();
        Map<String, SourceDefinition> magicById = new HashMap<>();
        content.magic().forEach(m -> magicById.put(m.id(), m));
        for (int pick = 1; pick <= ArenaRules.MAGIC_PICKS; pick++) {
            List<String> offer = ArenaRules.magicOffer(content.magic(), factions, magicOffered, random);
            assertThat(offer).hasSize(3).doesNotHaveDuplicates();
            assertThat(Collections.disjoint(offer, magicOffered)).as("never offered before").isTrue();
            for (String id : offer) {
                String faction = magicById.get(id).faction();
                assertThat(faction == null || factions.contains(faction))
                        .as("%s (%s) is universal or of a drafted faction %s", id, faction, factions).isTrue();
            }
            magicOffered.addAll(offer);
            magic.add(offer.get(picker.nextInt(3)));
        }
        return new ContentDeck(characters, magic);
    }

    @Test
    void theCompleteCollectionSupportsTheArena() {
        assertThat(ruleset.characters()).hasSize(180);
        assertThat(pack.cpuDecks()).hasSize(24);
        assertThat(ArenaRules.supports(ruleset.characters(), ruleset.magic(), pack.cpuDecks().size())).isTrue();
        assertThat(ArenaRules.supports(ruleset.characters(), ruleset.magic(), 8)).as("nine encounters need nine decks")
                .isFalse();
        assertThat(ArenaRules.supports(ruleset.characters().subList(0, 62), ruleset.magic(), 24)).isFalse();
        assertThat(ArenaRules.supports(ruleset.characters(),
                ruleset.magic().stream().filter(m -> m.faction() != null).toList(), 24))
                .as("without 24 universal magic a magic offer could run dry").isFalse();
    }

    @Test
    void everyDraftOffersThreeDistinctNewCardsAndAlwaysEndsInALegalDeck() {
        for (long seed = 1; seed <= SEEDS; seed++) {
            ContentDeck deck = draftOnce(seed, ruleset);
            assertThat(deck.characterIds()).hasSize(21).doesNotHaveDuplicates();
            assertThat(deck.magicIds()).hasSize(8).doesNotHaveDuplicates();
            assertThat(ContentValidator.validateDeck(ruleset, deck).errors()).as("seed %d", seed).isEmpty();
        }
    }

    @Test
    void theMagicDraftCompletesEvenWhenOnlyUniversalMagicQualifies() {
        List<SourceDefinition> universalOnly = ruleset.magic().stream().filter(m -> m.faction() == null).toList();
        assertThat(universalOnly).hasSizeGreaterThanOrEqualTo(24);
        // A single drafted faction with no faction magic at all: only universal magic remains.
        for (long seed = 1; seed <= SEEDS; seed++) {
            SeededRandomSource random = new SeededRandomSource(seed);
            List<String> offered = new ArrayList<>();
            for (int pick = 1; pick <= ArenaRules.MAGIC_PICKS; pick++) {
                List<String> offer = ArenaRules.magicOffer(ruleset.magic(), Set.of("no-such-faction"), offered, random);
                assertThat(offer).hasSize(3);
                offer.forEach(id -> assertThat(universalOnly.stream().anyMatch(m -> m.id().equals(id))).isTrue());
                offered.addAll(offer);
            }
        }
    }

    @Test
    void factionMagicIsOfferedOnlyForADraftedFaction() {
        Set<String> drafted = new HashSet<>(List.of(ruleset.characters().getFirst().faction()));
        List<String> eligible = ArenaRules.eligibleMagic(ruleset.magic(), drafted, List.of());
        Map<String, SourceDefinition> byId = new HashMap<>();
        ruleset.magic().forEach(m -> byId.put(m.id(), m));
        assertThat(eligible).allSatisfy(id -> assertThat(byId.get(id).faction() == null
                || drafted.contains(byId.get(id).faction())).as(id).isTrue());
        assertThat(eligible).anyMatch(id -> drafted.contains(byId.get(id).faction()));
        long foreign = ruleset.magic().stream().filter(m -> m.faction() != null && !drafted.contains(m.faction())).count();
        assertThat(foreign).isPositive();
        assertThat(eligible).hasSize(ruleset.magic().size() - (int) foreign);
    }

    @Test
    void draftsAreDeterministicAndIndependentOfCollectionOrder() {
        List<CharacterCard> shuffled = new ArrayList<>(ruleset.characters());
        Collections.shuffle(shuffled, new Random(7));
        List<SourceDefinition> shuffledMagic = new ArrayList<>(ruleset.magic());
        Collections.shuffle(shuffledMagic, new Random(7));
        for (long seed = 1; seed <= 20; seed++) {
            assertThat(ArenaRules.characterOffer(shuffled, List.of(), new SeededRandomSource(seed)))
                    .isEqualTo(ArenaRules.characterOffer(ruleset.characters(), List.of(), new SeededRandomSource(seed)));
            assertThat(ArenaRules.magicOffer(shuffledMagic, Set.of("Ninja"), List.of(), new SeededRandomSource(seed)))
                    .isEqualTo(ArenaRules.magicOffer(ruleset.magic(), Set.of("Ninja"), List.of(), new SeededRandomSource(seed)));
        }
    }

    @Test
    void anOfferNeedsThreeCandidates() {
        List<CharacterCard> two = ruleset.characters().subList(0, 2);
        assertThatThrownBy(() -> ArenaRules.characterOffer(two, List.of(), new SeededRandomSource(1)))
                .isInstanceOf(IllegalStateException.class);
        List<CharacterCard> three = ruleset.characters().subList(0, 3);
        assertThat(ArenaRules.characterOffer(three, List.of(), new SeededRandomSource(1)))
                .containsExactlyInAnyOrderElementsOf(three.stream().map(CharacterCard::id).toList());
    }

    @ParameterizedTest
    @CsvSource({"0,easy", "1,easy", "2,normal", "3,normal", "4,hard", "5,hard", "6,expert"})
    void theDifficultyFollowsTheWinsBeforeTheEncounter(int wins, String difficulty) {
        assertThat(ArenaRules.difficultyFor(wins).id()).isEqualTo(difficulty);
        assertThat(new ArenaRecord(wins, 0).nextDifficulty().id()).isEqualTo(difficulty);
        assertThat(new ArenaRecord(wins, 2).nextDifficulty().id()).as("losses never change it").isEqualTo(difficulty);
    }

    @Test
    void noEncounterExistsOutsideTheTable() {
        assertThatThrownBy(() -> ArenaRules.difficultyFor(-1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ArenaRules.difficultyFor(7)).isInstanceOf(IllegalArgumentException.class);
        assertThat(ArenaRules.difficultyFor(6)).isEqualTo(CpuDifficulty.EXPERT);
    }

    @Test
    void opponentsNeverRepeatADeckOrTheSamePersonalityTwiceInARow() {
        List<String> deckIds = pack.cpuDecks().stream().map(CpuDeck::id).toList();
        Map<CpuPersonality, Integer> personalities = new HashMap<>();
        for (long seed = 1; seed <= SEEDS; seed++) {
            SeededRandomSource random = new SeededRandomSource(seed);
            List<String> used = new ArrayList<>();
            CpuPersonality previous = null;
            for (int encounter = 1; encounter <= ArenaRules.MAX_ENCOUNTERS; encounter++) {
                Opponent opponent = ArenaRules.drawOpponent(deckIds, used, previous, random);
                assertThat(deckIds).contains(opponent.cpuDeckId());
                assertThat(used).doesNotContain(opponent.cpuDeckId());
                assertThat(opponent.personality()).isNotEqualTo(previous);
                used.add(opponent.cpuDeckId());
                previous = opponent.personality();
                personalities.merge(opponent.personality(), 1, Integer::sum);
            }
        }
        assertThat(personalities).as("all six personalities are drawn").hasSize(6);
        assertThatThrownBy(() -> ArenaRules.drawOpponent(deckIds, deckIds, null, new SeededRandomSource(1)))
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    void theOpponentDrawIsIndependentOfDeckOrder() {
        List<String> deckIds = new ArrayList<>(pack.cpuDecks().stream().map(CpuDeck::id).toList());
        Opponent sorted = ArenaRules.drawOpponent(deckIds, List.of(), CpuPersonality.COMBO, new SeededRandomSource(3));
        Collections.reverse(deckIds);
        assertThat(ArenaRules.drawOpponent(deckIds, List.of(), CpuPersonality.COMBO, new SeededRandomSource(3)))
                .isEqualTo(sorted);
    }

    @Test
    void everyPossibleRunEndsAtSevenWinsOrThreeLossesWithinNineEncounters() {
        int runs = 0;
        int nine = 0;
        for (int mask = 0; mask < (1 << ArenaRules.MAX_ENCOUNTERS); mask++) {
            ArenaRecord record = ArenaRecord.start();
            int played = 0;
            while (!record.isOver()) {
                assertThat(played).isLessThan(ArenaRules.MAX_ENCOUNTERS);
                record = record.after((mask >> played & 1) == 1);
                played++;
            }
            assertThat(record.wins() == 7 ^ record.losses() == 3).isTrue();
            assertThat(record.encountersPlayed()).isEqualTo(played).isBetween(3, 9);
            ArenaRecord over = record;
            assertThatThrownBy(() -> over.after(true)).isInstanceOf(IllegalStateException.class);
            assertThatThrownBy(over::nextDifficulty).isInstanceOf(IllegalStateException.class);
            runs++;
            if (played == 9) {
                nine++;
            }
        }
        assertThat(runs).isEqualTo(512);
        assertThat(nine).isPositive();
    }

    @Test
    void impossibleRecordsAreRefused() {
        assertThatThrownBy(() -> new ArenaRecord(7, 3)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new ArenaRecord(8, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new ArenaRecord(0, 4)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new ArenaRecord(-1, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThat(new ArenaRecord(7, 2).isOver()).isTrue();
        assertThat(new ArenaRecord(6, 3).isOver()).isTrue();
        assertThat(new ArenaRecord(6, 2).isOver()).isFalse();
    }
}
