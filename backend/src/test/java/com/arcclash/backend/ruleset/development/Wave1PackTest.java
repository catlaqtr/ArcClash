package com.arcclash.backend.ruleset.development;

import com.arcclash.backend.game.character.CharacterCatalog;
import com.arcclash.backend.game.character.CharacterDefinition;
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
import com.arcclash.backend.game.v3.engine.SourceRef;
import com.arcclash.backend.game.v3.engine.StepV3;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SynergyShape;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The E5 Wave 1 proposal as a development pack (expansion specification 5, 8, 9, 10, 19; roadmap E5
 * wave 1). Its content is PROVISIONAL until the owner approves the complete wave; these tests check
 * the approved rules it must follow, not its balance.
 */
class Wave1PackTest {
    static final String ID = "dev-e5-wave1";
    static final List<String> FACTIONS = List.of("Ninja", "Pirate", "Knight", "Mage");
    /** The sixteen approved ability categories (specification 5.3), as authoring tags. */
    static final Set<String> CATEGORIES = Set.of("passive", "stance-based", "counter-based", "anti-counter",
            "opponent-based", "stat-based", "stat-manipulation", "stance-manipulation", "magic-amplification",
            "magic-negation", "roster-based", "battle-order", "previous-victory", "previous-defeat", "score-based",
            "battlefield-event-based");

    static DevelopmentPack pack() {
        try {
            return DevelopmentPack.read(DevelopmentPackTest.resource("/content/development/" + ID + "/ruleset.json"),
                    DevelopmentPackTest.resource("/content/development/" + ID + "/pack.json"));
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    static final ContentRuleset WAVE = pack().ruleset();

    @Test
    void theWaveIsValidDevelopmentContentWithoutStrengthMismatchesAndWithAPlayableDeck() {
        DevelopmentPack pack = pack();
        assertThat(pack.id()).isEqualTo(ID);
        assertThat(pack.report().errors()).isEmpty();
        assertThat(pack.report().warnings()).extracting(ValidationProblem::code)
                .doesNotContain("STRENGTH_MISMATCH", "SYNERGY_UNSTRUCTURED", "PARTNERSHIP_NOT_APPROVED",
                        "PAIR_NOT_PARTNERS", "CHAIN_REPEATS_PAIR", "CHAIN_NOT_STRONGER");
        assertThat(pack.report().unsuppressible()).as("wave 1 declares no unsuppressible source").isEmpty();
        assertThat(ContentValidator.validateDeck(WAVE, pack.deck()).errors()).isEmpty();
        assertThat(WAVE.counterBonus()).as("+4 stays for expansion drafts (17.2)").isEqualTo(4);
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
            assertThat(card.ability()).as(card.id()).isNotNull();
        }
        assertThat(WAVE.characters()).extracting(CharacterCard::name).doesNotHaveDuplicates();
    }

    @Test
    void theTwentyOneExistingCharactersKeepTheirIdsNamesAndFactions() {
        List<CharacterDefinition> existing = new CharacterCatalog().getStarterDeck();
        assertThat(existing).hasSize(21);
        for (CharacterDefinition old : existing) {
            CharacterCard card = WAVE.character(old.getId()).orElseThrow(() -> new AssertionError(old.getId()));
            assertThat(card.name()).isEqualTo(old.getName());
            assertThat(old.getFactions()).containsExactly(card.faction());
        }
        assertThat(WAVE.characters()).hasSize(60);
    }

    @Test
    void everyFactionUsesAtLeastFiveApprovedCategories() {
        Map<String, Set<String>> categories = new TreeMap<>();
        for (CharacterCard card : WAVE.characters()) {
            assertThat(card.ability().tags()).as(card.id()).isNotEmpty();
            assertThat(CATEGORIES).as(card.id()).containsAll(card.ability().tags());
            categories.computeIfAbsent(card.faction(), f -> new java.util.TreeSet<>()).addAll(card.ability().tags());
        }
        categories.forEach((faction, used) -> assertThat(used).as(faction).hasSizeGreaterThanOrEqualTo(5));
    }

    @Test
    void threeFactionMagicPerFactionAndTheRetainedUniversalCards() {
        Map<String, Long> perFaction = WAVE.magic().stream().filter(m -> m.faction() != null)
                .collect(Collectors.groupingBy(SourceDefinition::faction, Collectors.counting()));
        assertThat(perFaction).containsOnlyKeys(FACTIONS).allSatisfy((faction, count) -> assertThat(count).isEqualTo(3));
        assertThat(WAVE.magic().stream().filter(m -> m.faction() == null).map(SourceDefinition::id))
                .containsExactlyInAnyOrder("flame-blade", "iron-fortress", "lightning-dash", "mirror-curse",
                        "weakening-curse", "armor-shatter", "time-snare", "spell-shield");
        assertThat(WAVE.events()).extracting(SourceDefinition::id).containsExactlyInAnyOrder("blood-moon", "heavy-fog",
                "knights-kingdom", "wind-festival", "chaotic-battlefield");
    }

    @Test
    void theSynergiesAreTheWaveOneShareOfTheApprovedStructure() {
        List<SynergyShape> shapes = WAVE.synergies().stream().map(s -> WAVE.synergyShapes().get(s.id())).toList();
        assertThat(shapes).doesNotContainNull();
        assertThat(shapes.stream().filter(SynergyShape.FactionTier.class::isInstance)).hasSize(12);
        assertThat(shapes.stream().filter(SynergyShape.Partnership.class::isInstance)
                .map(s -> ((SynergyShape.Partnership) s).first() + "-" + ((SynergyShape.Partnership) s).second())
                .distinct()).containsExactlyInAnyOrder("Ninja-Pirate", "Knight-Mage");
        assertThat(shapes.stream().filter(s -> s instanceof SynergyShape.Pair p && p.sameFaction())).hasSize(4);
        assertThat(shapes.stream().filter(s -> s instanceof SynergyShape.Pair p && !p.sameFaction())).hasSize(4);
        List<SynergyShape.Chain> chains = shapes.stream().filter(SynergyShape.Chain.class::isInstance)
                .map(SynergyShape.Chain.class::cast).toList();
        assertThat(chains).hasSize(8);
        assertThat(chains.stream().map(SynergyShape.Chain::distinctFactions).distinct()).containsExactlyInAnyOrder(1, 2, 3);
        for (String faction : FACTIONS) {
            assertThat(chains.stream().filter(c -> c.factions().contains(faction))).as(faction).hasSizeGreaterThanOrEqualTo(3);
        }
    }

    // ------------------------------------------------------------ every ability acts

    static Stream<String> characterIds() {
        return WAVE.characters().stream().map(CharacterCard::id);
    }

    /**
     * One interaction test per ability (specification 19, step 4): some legal duel exists in which the
     * ability changes the duel, as the engine logs it. The search covers opponents, stances, events,
     * set histories and committed magic; the first match is enough.
     */
    @ParameterizedTest
    @MethodSource("characterIds")
    void everyAbilityChangesSomeLegalDuel(String id) {
        CharacterCard fighter = WAVE.character(id).orElseThrow();
        assertThat(RulesText.of(fighter)).isNotBlank();
        assertThat(firstActivation(fighter)).as(id + " never acts").isPresent();
    }

    private static Optional<ResolutionV3> firstActivation(CharacterCard fighter) {
        DuelEngineV3 engine = new DuelEngineV3();
        SourceDefinition ownMagic = WAVE.magicCard("flame-blade").orElseThrow();
        SourceDefinition opponentMagic = WAVE.magicCard("weakening-curse").orElseThrow();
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
                            for (SourceDefinition magic : new SourceDefinition[]{null, ownMagic}) {
                                SideSetup mine = new SideSetup(fighter, own, magic, List.of(), roster, history, ownWins);
                                SideSetup other = new SideSetup(opponent, theirs, opponentMagic, List.of(),
                                        Collections.nCopies(5, opponent.faction()), opponentHistory, opponentWins);
                                ResolutionV3 r = engine.resolve(new DuelSetupV3(WAVE.counterBonus(), event, mine, other,
                                        history.size() + 1, PlayerSide.PLAYER_ONE), new SeededRandomSource(1));
                                if (acted(r, fighter.id())) {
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

    /** Empty, then one or two earlier duels of each faction, won and lost. */
    private static List<List<HistoryEntry>> histories(String ownFaction) {
        List<List<HistoryEntry>> all = new ArrayList<>();
        all.add(List.of());
        for (String previous : FACTIONS) {
            for (DuelResult result : DuelResult.values()) {
                all.add(List.of(new HistoryEntry(previous, Stance.SPEED, result)));
                all.add(List.of(new HistoryEntry(ownFaction, Stance.ATTACK, result),
                        new HistoryEntry(previous, Stance.SPEED, result)));
            }
        }
        return all;
    }

    /** Whether a step shows the player-one ability changing something. */
    static boolean acted(ResolutionV3 resolution, String abilityId) {
        return resolution.steps().stream().anyMatch(step -> sources(step).stream()
                .anyMatch(s -> s.id().equals(abilityId) && s.controller() == PlayerSide.PLAYER_ONE));
    }

    private static List<SourceRef> sources(StepV3 step) {
        return switch (step) {
            case StepV3.StatModified s when s.amount() != 0 && s.before() != s.after() -> List.of(s.source());
            case StepV3.PowerModified s when s.amount() != 0 -> List.of(s.source());
            case StepV3.StatStolen s -> List.of(s.source());
            case StepV3.StatsEqualized s -> List.of(s.source());
            case StepV3.StatMultiplied s -> List.of(s.source());
            case StepV3.StatConverted s -> List.of(s.source());
            case StepV3.StatsSwapped s -> List.of(s.source());
            case StepV3.StanceChanged s -> List.of(s.source());
            case StepV3.CounterBonusCancelled s -> List.of(s.source());
            case StepV3.CounterBonusChanged s -> List.of(s.source());
            case StepV3.ProtectionGranted s -> List.of(s.source());
            case StepV3.StanceLockGranted s -> List.of(s.source());
            case StepV3.SourceAmplified s -> List.of(s.by());
            case StepV3.SourceSuppressed s -> s.by();
            default -> List.of();
        };
    }

    // ------------------------------------------------------------ exact values of the unusual abilities

    private static ResolutionV3 duel(String own, Stance ownStance, List<String> ownRoster, String opponent,
                                     Stance opponentStance) {
        SideSetup one = new SideSetup(WAVE.character(own).orElseThrow(), ownStance, null, List.of(), ownRoster, List.of(), 0);
        CharacterCard other = WAVE.character(opponent).orElseThrow();
        SideSetup two = new SideSetup(other, opponentStance, null, List.of(), Collections.nCopies(5, other.faction()),
                List.of(), 0);
        return new DuelEngineV3().resolve(new DuelSetupV3(4, WAVE.event("blood-moon").orElseThrow(), one, two, 1,
                PlayerSide.PLAYER_ONE), new SeededRandomSource(7));
    }

    @Test
    void paperCraneInSpeedForcesTheOpponentIntoDefenseAndCountersIt() {
        ResolutionV3 r = duel("ninja_paper_crane", Stance.SPEED, Collections.nCopies(5, "Ninja"), "pirate_blackwake",
                Stance.ATTACK);
        assertThat(r.playerTwo().finalStance()).isEqualTo(Stance.DEFENSE);
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.CounterBonusApplied c && c.side() == PlayerSide.PLAYER_ONE);
    }

    @Test
    void lionheartMultipliesItsDefenseAfterTheAdditiveChanges() {
        // DEF 7 × 1.5 = 10 (rounded down); +2 ATK from the ability and +2 ATK from Blood Moon.
        ResolutionV3 r = duel("knight_lionheart", Stance.DEFENSE, Collections.nCopies(5, "Knight"), "mage_star_sage",
                Stance.ATTACK);
        assertThat(r.playerOne().finalStats().getDefense()).isEqualTo(10);
        assertThat(r.playerOne().finalStats().getAttack()).isEqualTo(10);
    }

    @Test
    void dreadAdmiralStealsAndGrowsWithThePiratesOfItsRoster() {
        // ATK 5 + 2 (Blood Moon) + 3 (three Pirates) + 2 stolen = 12.
        ResolutionV3 r = duel("pirate_dread_admiral", Stance.ATTACK,
                List.of("Pirate", "Pirate", "Pirate", "Ninja", "Mage"), "knight_iron_guard", Stance.DEFENSE);
        assertThat(r.playerOne().finalStats().getAttack()).isEqualTo(12);
    }

    @Test
    void krakenCallerDrawsItsStatAtResolutionAndRecordsIt() {
        ResolutionV3 r = duel("pirate_kraken_caller", Stance.ATTACK, Collections.nCopies(5, "Pirate"), "knight_stone_wall",
                Stance.DEFENSE);
        assertThat(r.randomOutcomes()).singleElement()
                .satisfies(o -> assertThat(o.source().id()).isEqualTo("pirate_kraken_caller"));
    }

    @Test
    void stoneWallsLockStopsPaperCrane() {
        ResolutionV3 r = duel("ninja_paper_crane", Stance.SPEED, Collections.nCopies(5, "Ninja"), "knight_stone_wall",
                Stance.ATTACK);
        assertThat(r.playerTwo().finalStance()).isEqualTo(Stance.ATTACK);
        assertThat(r.steps()).anyMatch(StepV3.StanceChangeBlocked.class::isInstance);
    }
}
