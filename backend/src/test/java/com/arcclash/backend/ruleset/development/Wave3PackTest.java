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
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.game.v3.synergy.SynergyEngine;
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
 * E5 Wave 3 (approved development content, 2026-12-12) as a cumulative development pack (expansion
 * specification 5, 8, 9, 10, 19; roadmap E5 wave 3): the approved Wave 1 and Wave 2 content unchanged,
 * plus Celestial, Mech, Dragon and Spirit, the last four factions. Its values remain subject to
 * comprehensive balancing; these tests check the approved rules it must follow, not its balance.
 */
class Wave3PackTest {
    static final String ID = "dev-e5-wave3";
    static final List<String> NEW_FACTIONS = List.of("Celestial", "Mech", "Dragon", "Spirit");
    static final List<String> FACTIONS = List.of("Ninja", "Pirate", "Knight", "Mage", "Samurai", "Demon", "Undead",
            "Beast", "Celestial", "Mech", "Dragon", "Spirit");

    static DevelopmentPack pack() {
        try {
            return DevelopmentPack.read(DevelopmentPackTest.resource("/content/development/" + ID + "/ruleset.json"),
                    DevelopmentPackTest.resource("/content/development/" + ID + "/pack.json"));
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    static final ContentRuleset WAVE = pack().ruleset();
    static final SynergyCatalog CATALOG = SynergyCatalog.from(WAVE);
    static final Set<String> EARLIER_IDS = Stream.of(Wave2PackTest.WAVE.characters().stream().map(CharacterCard::id),
                    Wave2PackTest.WAVE.magic().stream().map(SourceDefinition::id),
                    Wave2PackTest.WAVE.synergies().stream().map(SourceDefinition::id))
            .flatMap(s -> s).collect(Collectors.toUnmodifiableSet());

    @Test
    void theWaveIsValidDevelopmentContentWithoutStrengthMismatchesAndWithAPlayableDeck() {
        DevelopmentPack pack = pack();
        assertThat(pack.id()).isEqualTo(ID);
        assertThat(pack.report().errors()).isEmpty();
        assertThat(pack.report().warnings()).extracting(ValidationProblem::code)
                .doesNotContain("STRENGTH_MISMATCH", "SYNERGY_UNSTRUCTURED", "PARTNERSHIP_NOT_APPROVED",
                        "PAIR_NOT_PARTNERS", "CHAIN_REPEATS_PAIR", "CHAIN_NOT_STRONGER");
        assertThat(pack.report().warnings()).as("no validator warning at all").isEmpty();
        assertThat(pack.report().unsuppressible()).as("wave 3 declares no unsuppressible source").isEmpty();
        assertThat(ContentValidator.validateDeck(WAVE, pack.deck()).errors()).isEmpty();
        assertThat(WAVE.counterBonus()).as("+4 stays for expansion drafts (17.2)").isEqualTo(4);
        assertThat(pack.deck().characterIds()).as("the ready deck shows the new factions")
                .allMatch(id -> NEW_FACTIONS.contains(WAVE.character(id).orElseThrow().faction()));
    }

    /**
     * Checked as a complete expansion, the twelve factions already have the whole approved synergy
     * structure; the only gap left is the two chains reserved for wave 4.
     */
    @Test
    void asACompleteExpansionOnlyTheTwoChainsReservedForWaveFourAreMissing() {
        assertThat(ContentValidator.validateComplete(WAVE, PartnershipMap.EXPANSION_1).errors())
                .extracting(ValidationProblem::code).containsExactly("CHAIN_COUNT");
        assertThat(ContentValidator.validateComplete(WAVE, PartnershipMap.EXPANSION_1).warnings())
                .extracting(ValidationProblem::code).doesNotContain("CHAIN_COVERAGE");
    }

    /** The approved Wave 1 and Wave 2 definitions are copied unchanged: same JSON, same order, same events. */
    @Test
    void everyEarlierDefinitionIsCopiedUnchanged() throws IOException {
        JsonMapper json = JsonMapper.builder().build();
        JsonNode two = json.readTree(DevelopmentPackTest.resource("/content/development/dev-e5-wave2/ruleset.json"));
        JsonNode three = json.readTree(DevelopmentPackTest.resource("/content/development/" + ID + "/ruleset.json"));
        assertThat(three.get("contentFormat")).isEqualTo(two.get("contentFormat"));
        assertThat(three.get("counterBonus")).isEqualTo(two.get("counterBonus"));
        assertThat(three.get("events")).isEqualTo(two.get("events"));
        for (String section : List.of("characters", "magic", "synergies")) {
            JsonNode old = two.get(section);
            JsonNode copy = three.get(section);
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
        assertThat(WAVE.characters()).hasSize(180);
        assertThat(WAVE.characters()).extracting(CharacterCard::name).doesNotHaveDuplicates();
        assertThat(WAVE.characters()).extracting(CharacterCard::id).doesNotHaveDuplicates();
        assertThat(WAVE.characters().stream().filter(c -> NEW_FACTIONS.contains(c.faction())).map(CharacterCard::id))
                .as("new ids are lowercase faction_name ids").allMatch(id -> id.matches("[a-z]+_[a-z_]+"))
                .noneMatch(EARLIER_IDS::contains);
    }

    /** Specification 5.1 coverage rule over the complete twelve-faction collection. */
    @Test
    void everyFactionUsesAtLeastFiveApprovedCategoriesAndEveryCategoryAppearsInThreeFactions() {
        Map<String, Set<String>> categories = categoriesByFaction();
        for (CharacterCard card : WAVE.characters()) {
            assertThat(card.ability().tags()).as(card.id()).isNotEmpty();
            assertThat(Wave1PackTest.CATEGORIES).as(card.id()).containsAll(card.ability().tags());
        }
        categories.forEach((faction, used) -> assertThat(used).as(faction).hasSizeGreaterThanOrEqualTo(5));
        Map<String, Long> factionsPerCategory = categories.values().stream().flatMap(Set::stream)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        assertThat(factionsPerCategory.keySet()).as("all sixteen categories are in use")
                .containsExactlyInAnyOrderElementsOf(Wave1PackTest.CATEGORIES);
        assertThat(factionsPerCategory).allSatisfy((category, count) -> assertThat(count).as(category)
                .isGreaterThanOrEqualTo(3));
    }

    @Test
    void threeFactionMagicPerFactionAndTheRetainedUniversalCards() {
        Map<String, Long> perFaction = WAVE.magic().stream().filter(m -> m.faction() != null)
                .collect(Collectors.groupingBy(SourceDefinition::faction, Collectors.counting()));
        assertThat(perFaction).containsOnlyKeys(FACTIONS).allSatisfy((faction, count) -> assertThat(count).isEqualTo(3));
        assertThat(WAVE.magic().stream().filter(m -> m.faction() == null).map(SourceDefinition::id))
                .containsExactlyInAnyOrder("flame-blade", "iron-fortress", "lightning-dash", "mirror-curse",
                        "weakening-curse", "armor-shatter", "time-snare", "spell-shield");
        assertThat(WAVE.magic()).hasSize(44);
        assertThat(WAVE.events()).extracting(SourceDefinition::id).containsExactlyInAnyOrder("blood-moon", "heavy-fog",
                "knights-kingdom", "wind-festival", "chaotic-battlefield");
    }

    @Test
    void theSynergiesAreTheWholeApprovedStructureExceptTwoChains() {
        List<SynergyShape> shapes = WAVE.synergies().stream().map(s -> WAVE.synergyShapes().get(s.id())).toList();
        assertThat(shapes).doesNotContainNull();
        List<SynergyShape.FactionTier> tiers = shapes.stream().filter(SynergyShape.FactionTier.class::isInstance)
                .map(SynergyShape.FactionTier.class::cast).toList();
        assertThat(tiers).hasSize(36);
        for (String faction : FACTIONS) {
            assertThat(tiers.stream().filter(t -> t.faction().equals(faction)).map(SynergyShape.FactionTier::tier))
                    .as(faction).containsExactlyInAnyOrder(SynergyShape.Tier.values());
        }

        // Every approved partnership, both sides, and nothing else: four partners per faction.
        Set<String> expected = new TreeSet<>();
        for (List<String> partnership : PartnershipMap.EXPANSION_1.partnerships()) {
            expected.add(String.join("-", partnership.stream().sorted().toList()));
        }
        assertThat(expected).hasSize(24);
        List<SynergyShape.Partnership> partnerships = shapes.stream().filter(SynergyShape.Partnership.class::isInstance)
                .map(SynergyShape.Partnership.class::cast).toList();
        assertThat(partnerships).hasSize(48);
        Map<String, Set<String>> sides = new TreeMap<>();
        partnerships.forEach(p -> sides.computeIfAbsent(String.join("-", Stream.of(p.first(), p.second()).sorted()
                .toList()), k -> new TreeSet<>()).add(p.beneficiary()));
        assertThat(sides.keySet()).containsExactlyInAnyOrderElementsOf(expected);
        sides.values().forEach(beneficiaries -> assertThat(beneficiaries).hasSize(2));
        for (String faction : FACTIONS) {
            assertThat(sides.keySet().stream().filter(k -> List.of(k.split("-")).contains(faction))).as(faction)
                    .hasSize(4);
        }

        List<SynergyShape.Pair> pairs = shapes.stream().filter(SynergyShape.Pair.class::isInstance)
                .map(SynergyShape.Pair.class::cast).toList();
        assertThat(pairs).hasSize(60);
        assertThat(pairs.stream().filter(SynergyShape.Pair::sameFaction).map(SynergyShape.Pair::from))
                .containsExactlyInAnyOrderElementsOf(FACTIONS);
        Set<String> crossOrders = pairs.stream().filter(p -> !p.sameFaction()).map(p -> p.from() + ">" + p.to())
                .collect(Collectors.toSet());
        assertThat(crossOrders).hasSize(48);
        for (String key : expected) {
            String[] f = key.split("-");
            assertThat(crossOrders).as("both directions of " + key).contains(f[0] + ">" + f[1], f[1] + ">" + f[0]);
        }

        List<SynergyShape.Chain> chains = shapes.stream().filter(SynergyShape.Chain.class::isInstance)
                .map(SynergyShape.Chain.class::cast).toList();
        assertThat(chains).as("22 of the approved 24 chains; two are reserved for wave 4").hasSize(22);
        assertThat(chains.stream().map(SynergyShape.Chain::distinctFactions).distinct()).containsExactlyInAnyOrder(1, 2, 3);
        for (String faction : FACTIONS) {
            assertThat(chains.stream().filter(c -> c.factions().contains(faction))).as(faction)
                    .hasSizeGreaterThanOrEqualTo(NEW_FACTIONS.contains(faction) ? 2 : 3);
        }
        List<String> newChainIds = WAVE.synergies().stream().map(SourceDefinition::id)
                .filter(id -> !EARLIER_IDS.contains(id) && WAVE.synergyShapes().get(id) instanceof SynergyShape.Chain)
                .toList();
        assertThat(newChainIds).hasSize(6);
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
     * set histories, a one-faction and a mixed roster with their real synergies on both sides, and
     * committed magic (a strike, a curse and a protection card); the first match is enough.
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
        ownMagic.add(WAVE.magicCard("spell-shield").orElseThrow());
        SourceDefinition opponentMagic = WAVE.magicCard("armor-shatter").orElseThrow();
        List<List<String>> rosters = List.of(Collections.nCopies(5, fighter.faction()),
                List.of(fighter.faction(), fighter.faction(), "Knight", "Mage", "Pirate"));
        for (List<String> roster : rosters) {
            for (List<HistoryEntry> history : histories(fighter.faction())) {
                int ownWins = (int) history.stream().filter(h -> h.result() == DuelResult.WON).count();
                int opponentWins = history.size() - ownWins;
                for (SourceDefinition event : WAVE.events()) {
                    for (CharacterCard opponent : WAVE.characters()) {
                        List<HistoryEntry> opponentHistory = history.stream().map(h -> new HistoryEntry(
                                opponent.faction(), Stance.DEFENSE,
                                h.result() == DuelResult.WON ? DuelResult.LOST : DuelResult.WON)).toList();
                        for (Stance own : Stance.values()) {
                            for (Stance theirs : Stance.values()) {
                                for (SourceDefinition magic : ownMagic) {
                                    SideSetup mine = SynergyEngine.withSynergies(CATALOG, new SideSetup(fighter, own,
                                            magic, List.of(), roster, history, ownWins));
                                    SideSetup other = SynergyEngine.withSynergies(CATALOG, new SideSetup(opponent,
                                            theirs, opponentMagic, List.of(), Collections.nCopies(5, opponent.faction()),
                                            opponentHistory, opponentWins));
                                    ResolutionV3 r = engine.resolve(new DuelSetupV3(WAVE.counterBonus(), event, mine,
                                            other, history.size() + 1, PlayerSide.PLAYER_ONE), new SeededRandomSource(1));
                                    if (acted(r, fighter.id())) {
                                        return Optional.of(r);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return Optional.empty();
    }

    /**
     * Wave 1's notion of acting, plus the interceptions Wave 3 relies on: an effect actually negated by
     * the ability's protection or turned by its redirect, and event effects removed for its fighter.
     */
    static boolean acted(ResolutionV3 resolution, String sourceId) {
        return Wave1PackTest.acted(resolution, sourceId) || resolution.steps().stream().anyMatch(step -> switch (step) {
            case StepV3.EffectNegated n -> n.protection().id().equals(sourceId)
                    && n.protection().controller() == PlayerSide.PLAYER_ONE;
            case StepV3.EffectRedirected r -> r.redirect().id().equals(sourceId)
                    && r.redirect().controller() == PlayerSide.PLAYER_ONE;
            case StepV3.EventEffectsRemoved e -> e.by().id().equals(sourceId);
            default -> false;
        });
    }

    /** Empty; one earlier duel of each faction, stance and result; two earlier duels with the same result. */
    private static List<List<HistoryEntry>> histories(String ownFaction) {
        List<List<HistoryEntry>> all = new ArrayList<>();
        all.add(List.of());
        for (String previous : FACTIONS) {
            for (DuelResult result : DuelResult.values()) {
                for (Stance stance : List.of(Stance.ATTACK, Stance.DEFENSE)) {
                    all.add(List.of(new HistoryEntry(previous, stance, result)));
                }
                all.add(List.of(new HistoryEntry(ownFaction, Stance.ATTACK, result),
                        new HistoryEntry(previous, Stance.SPEED, result)));
            }
        }
        return all;
    }

    // ------------------------------------------------------------ exact values of the unusual abilities

    private static SideSetup side(String id, Stance stance, SourceDefinition magic, List<String> roster,
                                  List<HistoryEntry> history) {
        int wins = (int) history.stream().filter(h -> h.result() == DuelResult.WON).count();
        return SynergyEngine.withSynergies(CATALOG, new SideSetup(WAVE.character(id).orElseThrow(), stance, magic,
                List.of(), roster, history, wins));
    }

    private static List<HistoryEntry> mirrored(List<HistoryEntry> history, String faction) {
        return history.stream().map(h -> new HistoryEntry(faction, Stance.DEFENSE,
                h.result() == DuelResult.WON ? DuelResult.LOST : DuelResult.WON)).toList();
    }

    private static ResolutionV3 duel(String event, SideSetup one, SideSetup two) {
        return new DuelEngineV3().resolve(new DuelSetupV3(4, WAVE.event(event).orElseThrow(), one, two,
                one.history().size() + 1, PlayerSide.PLAYER_ONE), new SeededRandomSource(7));
    }

    private static SideSetup plain(String id, Stance stance, SourceDefinition magic) {
        String faction = WAVE.character(id).orElseThrow().faction();
        // One fighter of each Wave 2 faction besides: no tier or partnership for the factions these tests use.
        return side(id, stance, magic, List.of(faction, "Samurai", "Demon", "Undead", "Beast"), List.of());
    }

    private static SourceDefinition magic(String id) {
        return WAVE.magicCard(id).orElseThrow();
    }

    @Test
    void haloGuardPurifiesOneStatEffectButNotAPowerEffect() {
        // Armor Shatter (DEF -3) is a stat effect: purified. Halo Guard 6/8/7.
        ResolutionV3 r = duel("blood-moon", plain("celestial_halo_guard", Stance.DEFENSE, null),
                plain("pirate_storm_captain", Stance.ATTACK, magic("armor-shatter")));
        assertThat(r.playerOne().finalStats().getDefense()).isEqualTo(8);
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.EffectNegated n
                && n.protection().id().equals("celestial_halo_guard"));
        // Broadside (Duel Power -4) is a power effect: not purified.
        ResolutionV3 power = duel("blood-moon", plain("celestial_halo_guard", Stance.DEFENSE, null),
                plain("pirate_storm_captain", Stance.ATTACK, magic("pirate-broadside")));
        assertThat(power.steps()).noneMatch(StepV3.EffectNegated.class::isInstance);
        assertThat(power.steps()).anyMatch(s -> s instanceof StepV3.PowerModified p && p.side() == PlayerSide.PLAYER_ONE
                && p.amount() == -4);
    }

    @Test
    void mercyClericPurifiesTwoEffectsAndNoMore() {
        // Hex of Ruin is one atomic multi-stat effect; Demon Legion III adds a DEF -2 of its own.
        ResolutionV3 r = duel("heavy-fog", plain("celestial_mercy_cleric", Stance.DEFENSE, null),
                side("demon_malice_seer", Stance.ATTACK, magic("demon-hex-of-ruin"), Collections.nCopies(5, "Demon"),
                        List.of()));
        assertThat(r.steps().stream().filter(s -> s instanceof StepV3.EffectNegated n
                && n.protection().id().equals("celestial_mercy_cleric"))).hasSize(2);
    }

    @Test
    void mistMaidenTurnsTheFirstOpposingCurseOnItsSource() {
        // Armor Shatter aimed at Mist Maiden (7/6/8) hits the Pirate (DEF 6 - 3 = 3) instead.
        ResolutionV3 r = duel("blood-moon", plain("spirit_mist_maiden", Stance.SPEED, null),
                plain("pirate_storm_captain", Stance.ATTACK, magic("armor-shatter")));
        assertThat(r.playerOne().finalStats().getDefense()).isEqualTo(6);
        assertThat(r.playerTwo().finalStats().getDefense()).isEqualTo(3);
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.EffectRedirected x && x.redirect().id()
                .equals("spirit_mist_maiden") && x.to() == PlayerSide.PLAYER_TWO);
    }

    @Test
    void aRedirectedCurseIsStoppedByTheNewTargetsPurification() {
        // Halo Guard's Armor Shatter is turned back on Halo Guard by Mist Maiden, and Halo Guard's own
        // stat purification then prevents it (specification 7.6: it now counts as Spirit-controlled).
        ResolutionV3 r = duel("blood-moon", plain("spirit_mist_maiden", Stance.SPEED, null),
                plain("celestial_halo_guard", Stance.DEFENSE, magic("armor-shatter")));
        assertThat(r.steps()).anyMatch(StepV3.EffectRedirected.class::isInstance);
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.EffectNegated n
                && n.protection().id().equals("celestial_halo_guard"));
        assertThat(r.playerOne().finalStats().getDefense()).isEqualTo(6);
        assertThat(r.playerTwo().finalStats().getDefense()).isEqualTo(8);
    }

    @Test
    void templeKeeperIsShelteredFromTheFogButTheOpponentIsNot() {
        ResolutionV3 r = duel("heavy-fog", plain("celestial_temple_keeper", Stance.DEFENSE, null),
                plain("knight_iron_guard", Stance.ATTACK, null));
        assertThat(r.playerOne().finalStats().getSpeed()).as("no fog for the Temple Keeper").isEqualTo(7);
        assertThat(r.playerOne().finalStats().getDefense()).isEqualTo(7 + 2);
        assertThat(r.playerTwo().finalStats().getSpeed()).as("the fog still slows the opponent").isEqualTo(4 - 2);
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.EventEffectsRemoved e
                && e.side() == PlayerSide.PLAYER_ONE);
    }

    @Test
    void skyTyrantCancelsTheEventForBothFighters() {
        ResolutionV3 r = duel("blood-moon", plain("dragon_sky_tyrant", Stance.ATTACK, null),
                plain("knight_iron_guard", Stance.DEFENSE, null));
        assertThat(r.playerOne().finalStats().getAttack()).as("8 + 2, no Blood Moon").isEqualTo(10);
        assertThat(r.playerTwo().finalStats().getAttack()).as("no Blood Moon for the opponent").isEqualTo(5);
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.SourceSuppressed x
                && x.target().id().equals("blood-moon"));
    }

    @Test
    void seraphBladeSuppressesTheOpposingPairAndSignalJammerTheOpposingTier() {
        List<HistoryEntry> history = List.of(new HistoryEntry("Beast", Stance.ATTACK, DuelResult.WON));
        ResolutionV3 pair = duel("heavy-fog", side("celestial_seraph_blade", Stance.DEFENSE, null,
                        List.of("Celestial", "Ninja", "Pirate", "Knight", "Mage"), mirrored(history, "Celestial")),
                side("beast_grey_wolf", Stance.ATTACK, null, List.of("Beast", "Beast", "Pirate", "Knight", "Mage"),
                        history));
        assertThat(pair.steps()).anyMatch(s -> s instanceof StepV3.SourceSuppressed x
                && x.target().id().equals("pack-hunt"));

        ResolutionV3 tier = duel("heavy-fog", plain("mech_signal_jammer", Stance.DEFENSE, null),
                side("knight_iron_guard", Stance.ATTACK, null, Collections.nCopies(5, "Knight"), List.of()));
        assertThat(tier.steps()).anyMatch(s -> s instanceof StepV3.SourceSuppressed x
                && x.target().id().equals("knight-guard-iii"));
    }

    @Test
    void choirHeraldAmplifiesItsOwnSynergies() {
        // Heavenly Host II (ATK +1, DEF +1) becomes ATK +2, DEF +2 for Choir Herald 6/6/6.
        ResolutionV3 r = duel("heavy-fog", side("celestial_choir_herald", Stance.DEFENSE, null,
                        List.of("Celestial", "Celestial", "Celestial", "Knight", "Mage"), List.of()),
                plain("knight_iron_guard", Stance.ATTACK, null));
        assertThat(r.playerOne().finalStats().getAttack()).isEqualTo(8);
        assertThat(r.playerOne().finalStats().getDefense()).isEqualTo(8);
    }

    @Test
    void assimilatorCopiesHigherPrintedStatsAfterTheAdditiveChanges() {
        // Iron Guard 5/10/4: ATK is lower, DEF is copied (10). Blackwake 9/5/4: ATK 9 copied, DEF stays 6.
        ResolutionV3 guard = duel("heavy-fog", plain("mech_assimilator", Stance.DEFENSE, null),
                plain("knight_iron_guard", Stance.ATTACK, null));
        assertThat(guard.playerOne().finalStats().getAttack()).isEqualTo(6);
        assertThat(guard.playerOne().finalStats().getDefense()).isEqualTo(10);
        ResolutionV3 raider = duel("heavy-fog", plain("mech_assimilator", Stance.ATTACK, null),
                plain("pirate_blackwake", Stance.SPEED, magic("flame-blade")));
        assertThat(raider.playerOne().finalStats().getAttack()).as("9 + Flame Blade 3").isEqualTo(12);
        assertThat(raider.playerOne().finalStats().getDefense()).isEqualTo(6);
    }

    @Test
    void colossusZeroConvertsAllItsSpeedOnlyInAttackStance() {
        ResolutionV3 attack = duel("blood-moon", plain("mech_colossus_zero", Stance.ATTACK, null),
                plain("knight_iron_guard", Stance.SPEED, null));
        assertThat(attack.playerOne().finalStats().getAttack()).as("7 + 2 Blood Moon + 2 + 5 SPD").isEqualTo(16);
        assertThat(attack.playerOne().finalStats().getSpeed()).isZero();
        assertThat(attack.playerOne().finalStats().getDefense()).isEqualTo(6);
        ResolutionV3 guard = duel("blood-moon", plain("mech_colossus_zero", Stance.DEFENSE, null),
                plain("knight_iron_guard", Stance.SPEED, null));
        assertThat(guard.playerOne().finalStats().getSpeed()).isEqualTo(5);
    }

    @Test
    void omegaPrototypeGrowsWithTheDuelsPlayed() {
        // Earlier Knights: no Mech pair or chain joins in.
        List<HistoryEntry> three = List.of(new HistoryEntry("Knight", Stance.ATTACK, DuelResult.WON),
                new HistoryEntry("Knight", Stance.ATTACK, DuelResult.LOST),
                new HistoryEntry("Knight", Stance.ATTACK, DuelResult.WON));
        ResolutionV3 r = duel("heavy-fog", side("mech_omega_prototype", Stance.ATTACK, null,
                List.of("Mech", "Ninja", "Pirate", "Knight", "Mage"), three),
                side("knight_iron_guard", Stance.DEFENSE, null, Collections.nCopies(5, "Knight"), mirrored(three, "Knight")));
        assertThat(r.playerOne().finalStats().getAttack()).isEqualTo(6 + 4);
        assertThat(r.playerOne().finalStats().getDefense()).isEqualTo(5 + 4);
    }

    @Test
    void elderWyrmNeedsTenCurrentAttackForItsPower() {
        ResolutionV3 below = duel("heavy-fog", plain("dragon_elder_wyrm", Stance.ATTACK, null),
                plain("knight_iron_guard", Stance.SPEED, null));
        assertThat(below.steps()).noneMatch(s -> s instanceof StepV3.PowerModified p
                && p.source().id().equals("dragon_elder_wyrm"));
        ResolutionV3 above = duel("blood-moon", plain("dragon_elder_wyrm", Stance.ATTACK, null),
                plain("knight_iron_guard", Stance.SPEED, null));
        assertThat(above.steps()).anyMatch(s -> s instanceof StepV3.PowerModified p
                && p.source().id().equals("dragon_elder_wyrm") && p.amount() == 4);
    }

    @Test
    void dragonEmperorDominatesOnlyWeakerPrintedAttack() {
        ResolutionV3 weaker = duel("heavy-fog", plain("dragon_dragon_emperor", Stance.ATTACK, null),
                plain("knight_iron_guard", Stance.SPEED, null));
        assertThat(weaker.steps()).anyMatch(s -> s instanceof StepV3.PowerModified p
                && p.source().id().equals("dragon_dragon_emperor") && p.amount() == 5);
        ResolutionV3 stronger = duel("heavy-fog", plain("dragon_dragon_emperor", Stance.ATTACK, null),
                plain("pirate_blackwake", Stance.SPEED, null));
        assertThat(stronger.steps()).noneMatch(s -> s instanceof StepV3.PowerModified p
                && p.source().id().equals("dragon_dragon_emperor"));
    }

    @Test
    void spiritStanceIllusionsAreDrawnAtResolutionAndALockKeepsTheStance() {
        ResolutionV3 r = duel("heavy-fog", plain("spirit_nine_tailed_fox", Stance.SPEED, null),
                plain("pirate_blackwake", Stance.ATTACK, null));
        assertThat(r.randomOutcomes()).singleElement()
                .satisfies(o -> assertThat(o.source().id()).isEqualTo("spirit_nine_tailed_fox"));
        assertThat(r.playerTwo().finalStance()).isNotEqualTo(Stance.ATTACK);
        ResolutionV3 locked = duel("heavy-fog", plain("spirit_nine_tailed_fox", Stance.SPEED, null),
                plain("knight_stone_wall", Stance.DEFENSE, null));
        assertThat(locked.playerTwo().finalStance()).isEqualTo(Stance.DEFENSE);
        assertThat(locked.steps()).anyMatch(StepV3.StanceChangeBlocked.class::isInstance);
    }

    @Test
    void whisperingShadeSuppressesOnlyCurses() {
        ResolutionV3 curse = duel("heavy-fog", plain("spirit_whispering_shade", Stance.SPEED, null),
                plain("pirate_storm_captain", Stance.ATTACK, magic("armor-shatter")));
        assertThat(curse.steps()).anyMatch(s -> s instanceof StepV3.SourceSuppressed x
                && x.target().id().equals("armor-shatter"));
        ResolutionV3 blade = duel("heavy-fog", plain("spirit_whispering_shade", Stance.SPEED, null),
                plain("pirate_storm_captain", Stance.ATTACK, magic("flame-blade")));
        assertThat(blade.steps()).noneMatch(StepV3.SourceSuppressed.class::isInstance);
    }

    /** The categories each faction uses; the catalog export prints the same table. */
    static Map<String, Set<String>> categoriesByFaction() {
        Map<String, Set<String>> categories = new LinkedHashMap<>();
        FACTIONS.forEach(f -> categories.put(f, new TreeSet<>()));
        WAVE.characters().forEach(c -> categories.get(c.faction()).addAll(c.ability().tags()));
        return categories;
    }
}
