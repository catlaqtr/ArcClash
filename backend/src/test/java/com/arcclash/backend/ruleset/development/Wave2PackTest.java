package com.arcclash.backend.ruleset.development;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.content.AbilityStrength;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.content.ContentValidator;
import com.arcclash.backend.game.v3.content.RulesText;
import com.arcclash.backend.game.v3.content.ValidationProblem;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.DuelSetupV3;
import com.arcclash.backend.game.v3.engine.ResolutionV3;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.engine.StepV3;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.PartnershipMap;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SynergyShape;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * E5 Wave 2 (approved development content, 2026-12-12) as a cumulative development pack (expansion specification 5, 8, 9, 10, 19;
 * roadmap E5 wave 2): the approved Wave 1 content unchanged, plus Samurai, Demon, Undead and Beast.
 * Its new content is PROVISIONAL until the owner approves the wave; these tests check the approved
 * rules it must follow, not its balance.
 */
class Wave2PackTest {
    static final String ID = "dev-e5-wave2";
    static final List<String> NEW_FACTIONS = List.of("Samurai", "Demon", "Undead", "Beast");
    static final List<String> FACTIONS = List.of("Ninja", "Pirate", "Knight", "Mage", "Samurai", "Demon", "Undead",
            "Beast");

    static DevelopmentPack pack() {
        try {
            return DevelopmentPack.read(DevelopmentPackTest.resource("/content/development/" + ID + "/ruleset.json"),
                    DevelopmentPackTest.resource("/content/development/" + ID + "/pack.json"));
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    static final ContentRuleset WAVE = pack().ruleset();
    static final Set<String> WAVE_1_IDS = Stream.of(Wave1PackTest.WAVE.characters().stream().map(CharacterCard::id),
                    Wave1PackTest.WAVE.magic().stream().map(SourceDefinition::id),
                    Wave1PackTest.WAVE.synergies().stream().map(SourceDefinition::id))
            .flatMap(s -> s).collect(Collectors.toUnmodifiableSet());

    @Test
    void theWaveIsValidDevelopmentContentWithoutStrengthMismatchesAndWithAPlayableDeck() {
        DevelopmentPack pack = pack();
        assertThat(pack.id()).isEqualTo(ID);
        assertThat(pack.report().errors()).isEmpty();
        assertThat(pack.report().warnings()).extracting(ValidationProblem::code)
                .doesNotContain("STRENGTH_MISMATCH", "SYNERGY_UNSTRUCTURED", "PARTNERSHIP_NOT_APPROVED",
                        "PAIR_NOT_PARTNERS", "CHAIN_REPEATS_PAIR", "CHAIN_NOT_STRONGER");
        assertThat(pack.report().unsuppressible()).as("wave 2 declares no unsuppressible source").isEmpty();
        assertThat(ContentValidator.validateDeck(WAVE, pack.deck()).errors()).isEmpty();
        assertThat(WAVE.counterBonus()).as("+4 stays for expansion drafts (17.2)").isEqualTo(4);
        assertThat(pack.deck().characterIds()).as("the ready deck shows the new factions")
                .allMatch(id -> NEW_FACTIONS.contains(WAVE.character(id).orElseThrow().faction()));
    }

    /** The approved Wave 1 definitions are copied unchanged: same JSON, same order, same events. */
    @Test
    void everyWaveOneDefinitionIsCopiedUnchanged() throws IOException {
        JsonMapper json = JsonMapper.builder().build();
        JsonNode one = json.readTree(DevelopmentPackTest.resource("/content/development/dev-e5-wave1/ruleset.json"));
        JsonNode two = json.readTree(DevelopmentPackTest.resource("/content/development/" + ID + "/ruleset.json"));
        assertThat(two.get("contentFormat")).isEqualTo(one.get("contentFormat"));
        assertThat(two.get("counterBonus")).isEqualTo(one.get("counterBonus"));
        assertThat(two.get("events")).isEqualTo(one.get("events"));
        for (String section : List.of("characters", "magic", "synergies")) {
            JsonNode old = one.get(section);
            JsonNode copy = two.get(section);
            assertThat(copy.size()).as(section).isGreaterThan(old.size());
            for (int i = 0; i < old.size(); i++) {
                assertThat(copy.get(i)).as(section + " " + old.get(i).get("id")).isEqualTo(old.get(i));
            }
        }
    }

    @Test
    void fifteenCharactersPerFactionWithEveryStrengthAndTotalsInsideTheirBands() {
        Map<String, List<CharacterCard>> byFaction = WAVE.characters().stream()
                .collect(Collectors.groupingBy(CharacterCard::faction, TreeMap::new, Collectors.toList()));
        assertThat(byFaction.keySet()).containsExactlyInAnyOrderElementsOf(FACTIONS);
        byFaction.forEach((faction, cards) -> {
            assertThat(cards).as(faction).hasSize(15);
            assertThat(cards).extracting(CharacterCard::strength).as(faction).contains(AbilityStrength.values());
        });
        for (CharacterCard card : WAVE.characters()) {
            int total = card.stats().getAttack() + card.stats().getDefense() + card.stats().getSpeed();
            int[] band = switch (card.strength()) {
                case WEAK -> new int[]{21, 22};
                case MODERATE -> new int[]{19, 20};
                case STRONG -> new int[]{17, 18};
                case EXCEPTIONAL -> new int[]{15, 16};
            };
            assertThat(total).as(card.id()).isBetween(band[0], band[1]);
            assertThat(List.of(card.stats().getAttack(), card.stats().getDefense(), card.stats().getSpeed()))
                    .as(card.id()).allMatch(v -> v >= 1 && v <= 10);
            assertThat(card.ability()).as(card.id()).isNotNull();
            assertThat(card.ability().id()).as("an ability carries its character's id").isEqualTo(card.id());
        }
        assertThat(WAVE.characters()).hasSize(120);
        assertThat(WAVE.characters()).extracting(CharacterCard::name).doesNotHaveDuplicates();
        assertThat(WAVE.characters()).extracting(CharacterCard::id).doesNotHaveDuplicates();
        assertThat(WAVE.characters().stream().filter(c -> NEW_FACTIONS.contains(c.faction())).map(CharacterCard::id))
                .as("new ids are lowercase faction_name ids").allMatch(id -> id.matches("[a-z]+_[a-z_]+"))
                .noneMatch(WAVE_1_IDS::contains);
    }

    @Test
    void everyFactionUsesAtLeastFiveApprovedCategoriesAndEveryCategoryAppears() {
        Map<String, Set<String>> categories = new TreeMap<>();
        for (CharacterCard card : WAVE.characters()) {
            assertThat(card.ability().tags()).as(card.id()).isNotEmpty();
            assertThat(Wave1PackTest.CATEGORIES).as(card.id()).containsAll(card.ability().tags());
            categories.computeIfAbsent(card.faction(), f -> new TreeSet<>()).addAll(card.ability().tags());
        }
        categories.forEach((faction, used) -> assertThat(used).as(faction).hasSizeGreaterThanOrEqualTo(5));
        Map<String, Long> factionsPerCategory = categories.values().stream().flatMap(Set::stream)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        assertThat(factionsPerCategory.keySet()).as("all sixteen categories are in use")
                .containsExactlyInAnyOrderElementsOf(Wave1PackTest.CATEGORIES);
        assertThat(factionsPerCategory).as("eight factions already reach the twelve-faction coverage of most categories")
                .allSatisfy((category, count) -> assertThat(count).as(category).isGreaterThanOrEqualTo(3));
    }

    @Test
    void threeFactionMagicPerFactionAndTheRetainedUniversalCards() {
        Map<String, Long> perFaction = WAVE.magic().stream().filter(m -> m.faction() != null)
                .collect(Collectors.groupingBy(SourceDefinition::faction, Collectors.counting()));
        assertThat(perFaction).containsOnlyKeys(FACTIONS).allSatisfy((faction, count) -> assertThat(count).isEqualTo(3));
        assertThat(WAVE.magic().stream().filter(m -> m.faction() == null).map(SourceDefinition::id))
                .containsExactlyInAnyOrder("flame-blade", "iron-fortress", "lightning-dash", "mirror-curse",
                        "weakening-curse", "armor-shatter", "time-snare", "spell-shield");
        assertThat(WAVE.magic()).hasSize(32);
        assertThat(WAVE.events()).extracting(SourceDefinition::id).containsExactlyInAnyOrder("blood-moon", "heavy-fog",
                "knights-kingdom", "wind-festival", "chaotic-battlefield");
    }

    @Test
    void theSynergiesAreTheEightFactionShareOfTheApprovedStructure() {
        List<SynergyShape> shapes = WAVE.synergies().stream().map(s -> WAVE.synergyShapes().get(s.id())).toList();
        assertThat(shapes).doesNotContainNull();
        List<SynergyShape.FactionTier> tiers = shapes.stream().filter(SynergyShape.FactionTier.class::isInstance)
                .map(SynergyShape.FactionTier.class::cast).toList();
        assertThat(tiers).hasSize(24);
        for (String faction : FACTIONS) {
            assertThat(tiers.stream().filter(t -> t.faction().equals(faction)).map(SynergyShape.FactionTier::tier))
                    .as(faction).containsExactlyInAnyOrder(SynergyShape.Tier.values());
        }

        // Every approved partnership between two available factions, both sides, and nothing else.
        Set<String> expected = new TreeSet<>();
        for (List<String> partnership : PartnershipMap.EXPANSION_1.partnerships()) {
            if (FACTIONS.containsAll(partnership)) {
                expected.add(String.join("-", partnership.stream().sorted().toList()));
            }
        }
        assertThat(expected).hasSize(9);
        List<SynergyShape.Partnership> partnerships = shapes.stream().filter(SynergyShape.Partnership.class::isInstance)
                .map(SynergyShape.Partnership.class::cast).toList();
        assertThat(partnerships).hasSize(18);
        Map<String, Set<String>> sides = new TreeMap<>();
        partnerships.forEach(p -> sides.computeIfAbsent(String.join("-", Stream.of(p.first(), p.second()).sorted()
                .toList()), k -> new TreeSet<>()).add(p.beneficiary()));
        assertThat(sides.keySet()).containsExactlyInAnyOrderElementsOf(expected);
        sides.values().forEach(beneficiaries -> assertThat(beneficiaries).hasSize(2));

        List<SynergyShape.Pair> pairs = shapes.stream().filter(SynergyShape.Pair.class::isInstance)
                .map(SynergyShape.Pair.class::cast).toList();
        assertThat(pairs).hasSize(26);
        assertThat(pairs.stream().filter(SynergyShape.Pair::sameFaction).map(SynergyShape.Pair::from))
                .containsExactlyInAnyOrderElementsOf(FACTIONS);
        Set<String> crossOrders = pairs.stream().filter(p -> !p.sameFaction()).map(p -> p.from() + ">" + p.to())
                .collect(Collectors.toSet());
        assertThat(crossOrders).hasSize(18);
        for (String key : expected) {
            String[] f = key.split("-");
            assertThat(crossOrders).as("both directions of " + key).contains(f[0] + ">" + f[1], f[1] + ">" + f[0]);
        }

        List<SynergyShape.Chain> chains = shapes.stream().filter(SynergyShape.Chain.class::isInstance)
                .map(SynergyShape.Chain.class::cast).toList();
        assertThat(chains).as("16 of the approved 24 chains").hasSize(16);
        assertThat(chains.stream().map(SynergyShape.Chain::distinctFactions).distinct()).containsExactlyInAnyOrder(1, 2, 3);
        for (String faction : FACTIONS) {
            assertThat(chains.stream().filter(c -> c.factions().contains(faction))).as(faction).hasSizeGreaterThanOrEqualTo(3);
        }
        // A chain does not have to follow partnerships (specification 10.4); each new chain includes a new faction.
        List<String> newChainIds = WAVE.synergies().stream().map(SourceDefinition::id)
                .filter(id -> !WAVE_1_IDS.contains(id) && WAVE.synergyShapes().get(id) instanceof SynergyShape.Chain)
                .toList();
        assertThat(newChainIds).hasSize(8);
        for (String id : newChainIds) {
            assertThat(WAVE.synergyShapes().get(id).factions()).as(id).containsAnyElementsOf(NEW_FACTIONS);
        }
    }

    // ------------------------------------------------------------ every new ability acts

    static Stream<String> newCharacterIds() {
        return WAVE.characters().stream().filter(c -> NEW_FACTIONS.contains(c.faction())).map(CharacterCard::id);
    }

    /**
     * One interaction test per new ability (specification 19, step 4): some legal duel exists in which
     * the ability changes the duel, as the engine logs it. The search covers opponents, stances, events,
     * set histories and committed magic (a strike and a curse); the first match is enough.
     */
    @ParameterizedTest
    @MethodSource("newCharacterIds")
    void everyNewAbilityChangesSomeLegalDuel(String id) {
        CharacterCard fighter = WAVE.character(id).orElseThrow();
        assertThat(RulesText.of(fighter)).isNotBlank();
        assertThat(firstActivation(fighter)).as(id + " never acts").isPresent();
    }

    private static Optional<ResolutionV3> firstActivation(CharacterCard fighter) {
        DuelEngineV3 engine = new DuelEngineV3();
        List<SourceDefinition> ownMagic = new ArrayList<>();
        ownMagic.add(null);
        ownMagic.add(WAVE.magicCard("flame-blade").orElseThrow());
        ownMagic.add(WAVE.magicCard("weakening-curse").orElseThrow());
        SourceDefinition opponentMagic = WAVE.magicCard("armor-shatter").orElseThrow();
        List<String> roster = Collections.nCopies(5, fighter.faction());
        for (List<HistoryEntry> history : histories(fighter.faction())) {
            int ownWins = (int) history.stream().filter(h -> h.result() == DuelResult.WON).count();
            int opponentWins = history.size() - ownWins;
            List<HistoryEntry> opponentHistory = history.stream().map(h -> new HistoryEntry("Knight", Stance.DEFENSE,
                    h.result() == DuelResult.WON ? DuelResult.LOST : DuelResult.WON)).toList();
            for (SourceDefinition event : WAVE.events()) {
                for (CharacterCard opponent : WAVE.characters()) {
                    for (Stance own : Stance.values()) {
                        for (Stance theirs : Stance.values()) {
                            for (SourceDefinition magic : ownMagic) {
                                SideSetup mine = new SideSetup(fighter, own, magic, List.of(), roster, history, ownWins);
                                SideSetup other = new SideSetup(opponent, theirs, opponentMagic, List.of(),
                                        Collections.nCopies(5, opponent.faction()), opponentHistory, opponentWins);
                                ResolutionV3 r = engine.resolve(new DuelSetupV3(WAVE.counterBonus(), event, mine, other,
                                        history.size() + 1, PlayerSide.PLAYER_ONE), new SeededRandomSource(1));
                                if (Wave1PackTest.acted(r, fighter.id())) {
                                    return Optional.of(r);
                                }
                            }
                        }
                    }
                }
            }
        }
        return Optional.empty();
    }

    /** Empty; one earlier duel of each faction, stance and result; two earlier duels with the same result. */
    private static List<List<HistoryEntry>> histories(String ownFaction) {
        List<List<HistoryEntry>> all = new ArrayList<>();
        all.add(List.of());
        for (String previous : FACTIONS) {
            for (DuelResult result : DuelResult.values()) {
                for (Stance stance : List.of(Stance.ATTACK, Stance.SPEED)) {
                    all.add(List.of(new HistoryEntry(previous, stance, result)));
                }
                all.add(List.of(new HistoryEntry(ownFaction, Stance.ATTACK, result),
                        new HistoryEntry(previous, Stance.SPEED, result)));
            }
        }
        return all;
    }

    // ------------------------------------------------------------ exact values of the unusual abilities

    private static ResolutionV3 duel(String own, Stance ownStance, List<String> ownRoster, List<HistoryEntry> history,
                                     String opponent, Stance opponentStance) {
        int ownWins = (int) history.stream().filter(h -> h.result() == DuelResult.WON).count();
        List<HistoryEntry> opponentHistory = history.stream().map(h -> new HistoryEntry("Knight", Stance.DEFENSE,
                h.result() == DuelResult.WON ? DuelResult.LOST : DuelResult.WON)).toList();
        SideSetup one = new SideSetup(WAVE.character(own).orElseThrow(), ownStance, null, List.of(), ownRoster, history,
                ownWins);
        CharacterCard other = WAVE.character(opponent).orElseThrow();
        SideSetup two = new SideSetup(other, opponentStance, null, List.of(), Collections.nCopies(5, other.faction()),
                opponentHistory, history.size() - ownWins);
        return new DuelEngineV3().resolve(new DuelSetupV3(4, WAVE.event("heavy-fog").orElseThrow(), one, two,
                history.size() + 1, PlayerSide.PLAYER_ONE), new SeededRandomSource(7));
    }

    private static List<HistoryEntry> lost(int count) {
        return Collections.nCopies(count, new HistoryEntry("Knight", Stance.DEFENSE, DuelResult.LOST));
    }

    @Test
    void swordSaintChangesItsOwnStanceToCounterTheOpponent() {
        ResolutionV3 r = duel("samurai_sword_saint", Stance.ATTACK, Collections.nCopies(5, "Ninja"), List.of(),
                "knight_iron_guard", Stance.DEFENSE);
        assertThat(r.playerOne().finalStance()).isEqualTo(Stance.SPEED);
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.CounterBonusApplied c && c.side() == PlayerSide.PLAYER_ONE);
        ResolutionV3 attack = duel("samurai_sword_saint", Stance.SPEED, Collections.nCopies(5, "Ninja"), List.of(),
                "pirate_blackwake", Stance.ATTACK);
        assertThat(attack.playerOne().finalStance()).isEqualTo(Stance.DEFENSE);
    }

    @Test
    void kenseiDeniesTheOpposingCounterBonus() {
        // Attack is countered by Defense: the opponent would get +4, Way of the Sword cancels it.
        ResolutionV3 r = duel("samurai_kensei", Stance.ATTACK, Collections.nCopies(5, "Samurai"), List.of(),
                "knight_iron_guard", Stance.DEFENSE);
        assertThat(r.steps()).noneMatch(s -> s instanceof StepV3.CounterBonusApplied c && c.side() == PlayerSide.PLAYER_TWO
                && c.bonus() > 0);
        assertThat(r.steps()).anyMatch(StepV3.CounterBonusCancelled.class::isInstance);
        assertThat(r.playerOne().finalStats().getAttack()).isEqualTo(7 + 3);
    }

    @Test
    void archfiendDoublesItsAttackAfterTheAdditiveChanges() {
        // ATK 6 doubled = 12; DEF 3 - 3 = 0.
        ResolutionV3 r = duel("demon_archfiend", Stance.ATTACK, Collections.nCopies(5, "Ninja"), List.of(),
                "mage_star_sage", Stance.SPEED);
        assertThat(r.playerOne().finalStats().getAttack()).isEqualTo(12);
        assertThat(r.playerOne().finalStats().getDefense()).isEqualTo(0);
    }

    @Test
    void deathShepherdGrowsWithTheDuelsPlayed() {
        // Duel 4 (three duels played): -1 - 3 = -4 ATK and DEF on the opponent.
        ResolutionV3 r = duel("undead_death_shepherd", Stance.DEFENSE, Collections.nCopies(5, "Undead"),
                List.of(new HistoryEntry("Undead", Stance.ATTACK, DuelResult.WON),
                        new HistoryEntry("Undead", Stance.ATTACK, DuelResult.LOST),
                        new HistoryEntry("Undead", Stance.ATTACK, DuelResult.WON)),
                "pirate_blackwake", Stance.ATTACK);
        // Blackwake 9/5/4 (its own ability needs a won previous duel; its last duel was lost).
        assertThat(r.playerTwo().finalStats().getAttack()).isEqualTo(5);
        assertThat(r.playerTwo().finalStats().getDefense()).isEqualTo(1);
    }

    @Test
    void lichGrowsWithTheOwnDefeatsAndRevenantNeedsTwoInARow() {
        ResolutionV3 lich = duel("undead_lich", Stance.DEFENSE, Collections.nCopies(5, "Undead"), lost(2),
                "knight_iron_guard", Stance.ATTACK);
        assertThat(lich.playerOne().finalStats().getAttack()).isEqualTo(5 + 3);
        assertThat(lich.playerOne().finalStats().getDefense()).isEqualTo(6 + 3);

        ResolutionV3 revenant = duel("undead_revenant", Stance.DEFENSE, List.of("Undead", "Knight", "Mage", "Ninja",
                "Pirate"), lost(2), "knight_iron_guard", Stance.ATTACK);
        assertThat(revenant.playerOne().finalStats().getAttack()).isEqualTo(10);
        ResolutionV3 once = duel("undead_revenant", Stance.DEFENSE, List.of("Undead", "Knight", "Mage", "Ninja",
                        "Pirate"), List.of(new HistoryEntry("Knight", Stance.DEFENSE, DuelResult.LOST),
                        new HistoryEntry("Knight", Stance.DEFENSE, DuelResult.WON), new HistoryEntry("Knight",
                                Stance.DEFENSE, DuelResult.LOST)), "knight_iron_guard", Stance.ATTACK);
        assertThat(once.playerOne().finalStats().getAttack()).as("one defeat in a row is not enough").isEqualTo(7);
    }

    @Test
    void beastKingGrowsWithTheBeastsDrafted() {
        ResolutionV3 r = duel("beast_beast_king", Stance.ATTACK, List.of("Beast", "Beast", "Beast", "Mage", "Ninja"),
                List.of(), "mage_star_sage", Stance.SPEED);
        assertThat(r.playerOne().finalStats().getAttack()).isEqualTo(5 + 3);
        assertThat(r.playerOne().finalStats().getDefense()).isEqualTo(5 + 3);
    }

    @Test
    void woollyMammothMultipliesItsAttackOnlyInAttackStance() {
        ResolutionV3 r = duel("beast_woolly_mammoth", Stance.ATTACK, Collections.nCopies(5, "Ninja"), List.of(),
                "mage_star_sage", Stance.SPEED);
        assertThat(r.playerOne().finalStats().getAttack()).isEqualTo(12);
        ResolutionV3 guard = duel("beast_woolly_mammoth", Stance.DEFENSE, Collections.nCopies(5, "Ninja"), List.of(),
                "mage_star_sage", Stance.SPEED);
        assertThat(guard.playerOne().finalStats().getAttack()).isEqualTo(8);
    }

    @Test
    void chaosImpDrawsItsPowerAtResolutionAndRecordsIt() {
        ResolutionV3 r = duel("demon_chaos_imp", Stance.ATTACK, Collections.nCopies(5, "Demon"), List.of(),
                "knight_stone_wall", Stance.DEFENSE);
        assertThat(r.randomOutcomes()).singleElement()
                .satisfies(o -> assertThat(o.source().id()).isEqualTo("demon_chaos_imp"));
    }

    @Test
    void abyssLordSuppressesTheOpposingAbility() {
        ResolutionV3 r = duel("demon_abyss_lord", Stance.ATTACK, Collections.nCopies(5, "Demon"), List.of(),
                "samurai_kensei", Stance.DEFENSE);
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.SourceSuppressed x
                && x.target().id().equals("samurai_kensei"));
    }

    /** The categories each faction uses; the catalog export prints the same table. */
    static Map<String, Set<String>> categoriesByFaction() {
        Map<String, Set<String>> categories = new LinkedHashMap<>();
        FACTIONS.forEach(f -> categories.put(f, new TreeSet<>()));
        WAVE.characters().forEach(c -> categories.get(c.faction()).addAll(c.ability().tags()));
        return categories;
    }
}
