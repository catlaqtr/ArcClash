package com.arcclash.backend.ruleset.development;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.SeededRandomSource;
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
import com.arcclash.backend.game.v3.model.Amount;
import com.arcclash.backend.game.v3.model.Clause;
import com.arcclash.backend.game.v3.model.Condition;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.PartnershipMap;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SynergyShape;
import com.arcclash.backend.game.v3.model.Target;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.game.v3.synergy.SynergyEngine;
import com.arcclash.backend.game.v3.synergy.SynergySelection;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;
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
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * E5 Wave 4 (approved development content, 2026-12-12) as the complete development pack (expansion specification 8, 10, 11,
 * 19; roadmap E5 wave 4): the approved Waves 1 to 3 unchanged, plus 16 universal magic cards, 31
 * battlefield events and the last two chains. Every value remains subject to balancing; these tests check
 * the approved rules and the exact structure of the complete collection, not its balance.
 */
class Wave4PackTest {
    static final String ID = "dev-e5-wave4";
    static final List<String> FACTIONS = Wave3PackTest.FACTIONS;
    static final List<String> RETAINED_MAGIC = List.of("flame-blade", "iron-fortress", "lightning-dash", "mirror-curse",
            "weakening-curse", "armor-shatter", "time-snare", "spell-shield");
    static final List<String> RETAINED_EVENTS = List.of("blood-moon", "heavy-fog", "knights-kingdom", "wind-festival",
            "chaotic-battlefield");
    /** Specification 8.4: the twenty magic categories the whole collection must cover. */
    static final List<String> TWENTY_CATEGORIES = List.of("stat enhancement", "stat reduction",
            "multi-stat enhancement", "direct power increase", "direct power reduction", "stat swapping",
            "stat conversion", "stat stealing", "stat multiplication", "stat equalization", "magic protection",
            "ability suppression", "ability amplification", "stance manipulation", "random stance manipulation",
            "counter enhancement", "counter cancellation", "synergy amplification", "event suppression",
            "conditional effects");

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
    static final ContentRuleset WAVE_3 = Wave3PackTest.WAVE;

    static Stream<String> newUniversalMagicIds() {
        Set<String> earlier = WAVE_3.magic().stream().map(SourceDefinition::id).collect(Collectors.toSet());
        return WAVE.magic().stream().map(SourceDefinition::id).filter(id -> !earlier.contains(id));
    }

    static Stream<String> newEventIds() {
        return WAVE.events().stream().map(SourceDefinition::id).filter(id -> !RETAINED_EVENTS.contains(id));
    }

    static Stream<String> newChainIds() {
        Set<String> earlier = WAVE_3.synergies().stream().map(SourceDefinition::id).collect(Collectors.toSet());
        return WAVE.synergies().stream().map(SourceDefinition::id).filter(id -> !earlier.contains(id));
    }

    // ------------------------------------------------------------ the pack as a whole

    @Test
    void theWaveIsValidCompleteContentWithAPlayableDeckOfNewUniversalMagic() {
        DevelopmentPack pack = pack();
        assertThat(pack.id()).isEqualTo(ID);
        assertThat(pack.report().errors()).isEmpty();
        assertThat(pack.report().warnings()).as("no validator warning at all").isEmpty();
        assertThat(pack.report().unsuppressible()).as("wave 4 declares no unsuppressible source").isEmpty();
        assertThat(ContentValidator.validateDeck(WAVE, pack.deck()).errors()).isEmpty();
        assertThat(WAVE.counterBonus()).as("+4 stays for expansion drafts (17.2)").isEqualTo(4);
        assertThat(pack.deck().magicIds()).as("the ready deck showcases the new universal magic")
                .hasSize(8).noneMatch(RETAINED_MAGIC::contains)
                .allMatch(id -> WAVE.magicCard(id).orElseThrow().faction() == null);
    }

    /** As a complete expansion: every approved structure is present, nothing is missing. */
    @Test
    void asACompleteExpansionNothingIsMissing() {
        var report = ContentValidator.validateComplete(WAVE, PartnershipMap.EXPANSION_1);
        assertThat(report.errors()).isEmpty();
        assertThat(report.warnings()).extracting(ValidationProblem::code).doesNotContain("CHAIN_COVERAGE");
    }

    /**
     * The approved Wave 1 to 3 definitions are copied unchanged (same JSON, same order): every
     * character, ability, faction magic card, retained universal card and synergy. The only changed
     * earlier definition is the event Wind Festival (proposal W4-2), and the five events stay first.
     */
    @Test
    void everyApprovedDefinitionIsCopiedUnchanged() throws IOException {
        JsonMapper json = JsonMapper.builder().build();
        JsonNode three = json.readTree(DevelopmentPackTest.resource("/content/development/dev-e5-wave3/ruleset.json"));
        JsonNode four = json.readTree(DevelopmentPackTest.resource("/content/development/" + ID + "/ruleset.json"));
        assertThat(four.get("contentFormat")).isEqualTo(three.get("contentFormat"));
        assertThat(four.get("counterBonus")).isEqualTo(three.get("counterBonus"));
        assertThat(four.get("characters")).isEqualTo(three.get("characters"));
        for (String section : List.of("magic", "synergies", "events")) {
            JsonNode old = three.get(section);
            JsonNode copy = four.get(section);
            assertThat(copy.size()).as(section).isGreaterThan(old.size());
            for (int i = 0; i < old.size(); i++) {
                if (old.get(i).get("id").asString().equals("wind-festival")) {
                    assertThat(copy.get(i).get("id").asString()).isEqualTo("wind-festival");
                    continue;
                }
                assertThat(copy.get(i)).as(section + " " + old.get(i).get("id")).isEqualTo(old.get(i));
            }
        }
    }

    @Test
    void sixtyMagicCardsTwentyFourUniversalAndThreePerFaction() {
        assertThat(WAVE.magic()).hasSize(60);
        assertThat(WAVE.magic()).extracting(SourceDefinition::id).doesNotHaveDuplicates();
        assertThat(WAVE.magic()).extracting(SourceDefinition::name).doesNotHaveDuplicates();
        List<String> universal = WAVE.magic().stream().filter(m -> m.faction() == null).map(SourceDefinition::id)
                .toList();
        assertThat(universal).hasSize(24).containsAll(RETAINED_MAGIC);
        Map<String, Long> perFaction = WAVE.magic().stream().filter(m -> m.faction() != null)
                .collect(Collectors.groupingBy(SourceDefinition::faction, Collectors.counting()));
        assertThat(perFaction).containsOnlyKeys(FACTIONS).allSatisfy((faction, count) -> assertThat(count).isEqualTo(3));
        for (SourceDefinition magic : WAVE.magic()) {
            assertThat(RulesText.of(magic)).as(magic.id()).isNotBlank();
        }
    }

    /** Specification 8.4: all twenty magic categories appear in the complete collection. */
    @Test
    void theCompleteCollectionCoversAllTwentyMagicCategories() {
        Map<String, Set<String>> coverage = new TreeMap<>();
        for (SourceDefinition magic : WAVE.magic()) {
            for (String category : categories(magic)) {
                coverage.computeIfAbsent(category, k -> new TreeSet<>()).add(magic.id());
            }
        }
        assertThat(coverage.keySet()).containsAll(TWENTY_CATEGORIES);
        // The five categories the 44 earlier cards lacked are filled by the new universal cards.
        Set<String> earlier = new TreeSet<>();
        WAVE_3.magic().forEach(m -> earlier.addAll(categories(m)));
        assertThat(TWENTY_CATEGORIES.stream().filter(c -> !earlier.contains(c))).containsExactlyInAnyOrder(
                "ability amplification", "stance manipulation", "counter enhancement", "synergy amplification",
                "event suppression");
    }

    @Test
    void thirtySixEventsInTheApprovedDistribution() {
        assertThat(WAVE.events()).hasSize(36);
        assertThat(WAVE.events()).extracting(SourceDefinition::id).doesNotHaveDuplicates().containsAll(RETAINED_EVENTS);
        assertThat(WAVE.events()).extracting(SourceDefinition::name).doesNotHaveDuplicates();
        Map<String, Long> byCategory = WAVE.events().stream()
                .collect(Collectors.groupingBy(SourceDefinition::category, Collectors.counting()));
        assertThat(byCategory).containsExactlyInAnyOrderEntriesOf(Map.of("universal-stat", 8L, "faction", 12L,
                "special-mechanic", 10L, "high-risk", 6L));
        // Exactly one event per faction: each names one faction and favours it.
        List<String> favoured = WAVE.events().stream().filter(e -> e.category().equals("faction"))
                .map(Wave4PackTest::favouredFaction).toList();
        assertThat(favoured).containsExactlyInAnyOrderElementsOf(FACTIONS);
        // The rules and chances are public: every random event states the chance of each outcome.
        for (SourceDefinition event : WAVE.events()) {
            String text = RulesText.of(event);
            assertThat(text).as(event.id()).isNotBlank();
            if (randomOutcomes(event) > 0) {
                assertThat(text).as(event.id()).contains("(each 1 in " + randomOutcomes(event) + ")");
                assertThat(event.category()).as(event.id()).isEqualTo("high-risk");
            }
        }
        assertThat(WAVE.events().stream().filter(e -> e.category().equals("high-risk")))
                .as("high-risk events are random or extreme, never a forced result").hasSize(6);
    }

    @Test
    void oneHundredEightyCharactersWithOneAutomaticAbilityEachCoveringTheSixteenCategories() {
        assertThat(WAVE.characters()).hasSize(180);
        assertThat(WAVE.characters()).allSatisfy(c -> assertThat(c.ability()).as(c.id()).isNotNull()
                .satisfies(a -> assertThat(a.clauses()).isNotEmpty()));
        for (String faction : FACTIONS) {
            assertThat(WAVE.characters().stream().filter(c -> c.faction().equals(faction))).as(faction).hasSize(15);
        }
        Set<String> categories = WAVE.characters().stream().flatMap(c -> c.ability().tags().stream())
                .collect(Collectors.toCollection(java.util.TreeSet::new));
        assertThat(categories).containsExactlyInAnyOrder("anti-counter", "battle-order", "battlefield-event-based",
                "counter-based", "magic-amplification", "magic-negation", "opponent-based", "passive",
                "previous-defeat", "previous-victory", "roster-based", "score-based", "stance-based",
                "stance-manipulation", "stat-based", "stat-manipulation");
    }

    @Test
    void theApprovedSynergyStructureIsComplete() {
        List<SynergyShape> shapes = WAVE.synergies().stream().map(s -> WAVE.synergyShapes().get(s.id())).toList();
        assertThat(shapes).doesNotContainNull().hasSize(168);
        assertThat(shapes.stream().filter(SynergyShape.FactionTier.class::isInstance)).hasSize(36);
        assertThat(shapes.stream().filter(SynergyShape.Partnership.class::isInstance)).as("24 partnerships, both sides")
                .hasSize(48);
        List<SynergyShape.Pair> pairs = shapes.stream().filter(SynergyShape.Pair.class::isInstance)
                .map(SynergyShape.Pair.class::cast).toList();
        assertThat(pairs.stream().filter(SynergyShape.Pair::sameFaction)).hasSize(12);
        assertThat(pairs.stream().filter(p -> !p.sameFaction())).hasSize(48);
        List<SynergyShape.Chain> chains = shapes.stream().filter(SynergyShape.Chain.class::isInstance)
                .map(SynergyShape.Chain.class::cast).toList();
        assertThat(chains).hasSize(24);
        assertThat(chains.stream().map(c -> c.first() + ">" + c.second() + ">" + c.third())).doesNotHaveDuplicates();
        for (String faction : FACTIONS) {
            assertThat(chains.stream().filter(c -> c.factions().contains(faction))).as(faction)
                    .hasSizeGreaterThanOrEqualTo(3);
        }
        // 180 characters + 60 magic + 36 events + 144 logical synergies = 420 logical definitions.
        long logicalSynergies = 36 + 24 + 12 + 48 + 24;
        assertThat(WAVE.characters().size() + WAVE.magic().size() + WAVE.events().size() + logicalSynergies)
                .isEqualTo(420);
    }

    // ------------------------------------------------------------ every new card, event and chain acts

    /** One interaction test per new universal card: some legal duel exists in which it changes the duel. */
    @ParameterizedTest
    @MethodSource("newUniversalMagicIds")
    void everyNewUniversalCardChangesSomeLegalDuel(String id) {
        SourceDefinition magic = WAVE.magicCard(id).orElseThrow();
        assertThat(magic.faction()).isNull();
        assertThat(RulesText.of(magic)).isNotBlank();
        assertThat(firstMagicActivation(magic)).as(id + " never acts").isPresent();
    }

    /** One interaction test per new event: some legal duel exists in which it changes the duel. */
    @ParameterizedTest
    @MethodSource("newEventIds")
    void everyNewEventChangesSomeLegalDuel(String id) {
        assertThat(firstEventActivation(WAVE.event(id).orElseThrow())).as(id + " never acts").isPresent();
    }

    /** The new chains: selected for their battle order, replace their pair, stronger than it, and act. */
    @ParameterizedTest
    @MethodSource("newChainIds")
    void everyNewChainIsSelectedReplacesItsPairAndActs(String id) {
        SynergyShape.Chain chain = (SynergyShape.Chain) WAVE.shapeOf(id).orElseThrow();
        assertThat(chain.distinctFactions()).isEqualTo(3);
        List<String> roster = List.of(chain.first(), chain.second(), chain.third(), chain.third(), chain.third());
        List<HistoryEntry> history = List.of(new HistoryEntry(chain.first(), Stance.ATTACK, DuelResult.WON),
                new HistoryEntry(chain.second(), Stance.DEFENSE, DuelResult.LOST));
        SynergySelection selection = SynergyEngine.select(CATALOG, roster, history, chain.third());
        assertThat(selection.battleOrder().map(s -> s.source().id())).contains(id);
        String pair = CATALOG.pair(chain.second(), chain.third()).orElseThrow().source().id();
        assertThat(selection.replacedPair().map(s -> s.source().id())).contains(pair);
        assertThat(RulesText.of(WAVE.synergies().stream().filter(s -> s.id().equals(id)).findFirst().orElseThrow()))
                .isNotBlank();
        CharacterCard fighter = WAVE.characters().stream().filter(c -> c.faction().equals(chain.third())).findFirst()
                .orElseThrow();
        SideSetup mine = SynergyEngine.withSynergies(CATALOG, new SideSetup(fighter, Stance.DEFENSE, null, List.of(),
                roster, history, 1));
        SideSetup other = new SideSetup(WAVE.character("knight_iron_guard").orElseThrow(), Stance.ATTACK, null,
                List.of(), Collections.nCopies(5, "Knight"), List.of(), 1);
        ResolutionV3 r = new DuelEngineV3().resolve(new DuelSetupV3(WAVE.counterBonus(),
                WAVE.event("blood-moon").orElseThrow(), mine, other, 3, PlayerSide.PLAYER_ONE), new SeededRandomSource(1));
        assertThat(Wave3PackTest.acted(r, id)).isTrue();
        assertThat(Wave3PackTest.acted(r, pair)).as("the replaced pair does not apply").isFalse();
    }

    // ------------------------------------------------------------ helpers

    private static Optional<ResolutionV3> firstMagicActivation(SourceDefinition magic) {
        DuelEngineV3 engine = new DuelEngineV3();
        List<List<HistoryEntry>> histories = List.of(List.of(),
                List.of(new HistoryEntry("Knight", Stance.ATTACK, DuelResult.LOST)));
        List<SourceDefinition> opponentMagic = new ArrayList<>();
        opponentMagic.add(null);
        opponentMagic.add(WAVE.magicCard("weakening-curse").orElseThrow());
        for (List<HistoryEntry> history : histories) {
            int ownWins = (int) history.stream().filter(h -> h.result() == DuelResult.WON).count();
            for (String eventId : List.of("blood-moon", "heavy-fog")) {
                SourceDefinition event = WAVE.event(eventId).orElseThrow();
                for (CharacterCard fighter : WAVE.characters()) {
                    for (CharacterCard opponent : sample()) {
                        for (Stance own : Stance.values()) {
                            for (Stance theirs : Stance.values()) {
                                for (SourceDefinition theirMagic : opponentMagic) {
                                    SideSetup mine = SynergyEngine.withSynergies(CATALOG, new SideSetup(fighter, own,
                                            magic, List.of(), Collections.nCopies(5, fighter.faction()), history,
                                            ownWins));
                                    SideSetup other = new SideSetup(opponent, theirs, theirMagic, List.of(),
                                            Collections.nCopies(5, opponent.faction()), List.of(), history.size() - ownWins);
                                    ResolutionV3 r = engine.resolve(new DuelSetupV3(WAVE.counterBonus(), event, mine,
                                            other, history.size() + 1, PlayerSide.PLAYER_ONE), new SeededRandomSource(1));
                                    if (Wave3PackTest.acted(r, magic.id())) {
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

    private static Optional<ResolutionV3> firstEventActivation(SourceDefinition event) {
        DuelEngineV3 engine = new DuelEngineV3();
        List<List<HistoryEntry>> histories = List.of(List.of(),
                List.of(new HistoryEntry("Knight", Stance.ATTACK, DuelResult.LOST)));
        SourceDefinition ownMagic = WAVE.magicCard("flame-blade").orElseThrow();
        SourceDefinition opponentMagic = WAVE.magicCard("weakening-curse").orElseThrow();
        for (List<HistoryEntry> history : histories) {
            int ownWins = (int) history.stream().filter(h -> h.result() == DuelResult.WON).count();
            for (CharacterCard fighter : WAVE.characters()) {
                for (CharacterCard opponent : sample()) {
                    for (Stance own : Stance.values()) {
                        for (Stance theirs : Stance.values()) {
                            SideSetup mine = SynergyEngine.withSynergies(CATALOG, new SideSetup(fighter, own, ownMagic,
                                    List.of(), Collections.nCopies(5, fighter.faction()), history, ownWins));
                            SideSetup other = new SideSetup(opponent, theirs, opponentMagic, List.of(),
                                    Collections.nCopies(5, opponent.faction()), List.of(), history.size() - ownWins);
                            ResolutionV3 r = engine.resolve(new DuelSetupV3(WAVE.counterBonus(), event, mine, other,
                                    history.size() + 1, PlayerSide.PLAYER_ONE), new SeededRandomSource(1));
                            if (eventActed(r, event.id())) {
                                return Optional.of(r);
                            }
                        }
                    }
                }
            }
        }
        return Optional.empty();
    }

    /** The first character of each faction: twelve opponents. */
    private static List<CharacterCard> sample() {
        return FACTIONS.stream().map(f -> WAVE.characters().stream().filter(c -> c.faction().equals(f)).findFirst()
                .orElseThrow()).toList();
    }

    /** An event acted: one of its effects changed a value, a stance, the counter rules or a source. */
    static boolean eventActed(ResolutionV3 resolution, String eventId) {
        return resolution.steps().stream().anyMatch(step -> switch (step) {
            case StepV3.StatModified s -> is(s.source(), eventId) && s.before() != s.after();
            case StepV3.PowerModified s -> is(s.source(), eventId) && s.amount() != 0;
            case StepV3.StatsSwapped s -> is(s.source(), eventId);
            case StepV3.StatConverted s -> is(s.source(), eventId) && s.moved() > 0;
            case StepV3.StatMultiplied s -> is(s.source(), eventId);
            case StepV3.CounterBonusCancelled s -> is(s.source(), eventId);
            case StepV3.CounterBonusChanged s -> is(s.source(), eventId);
            case StepV3.ProtectionGranted s -> is(s.source(), eventId);
            case StepV3.CounterCycleReversed s -> is(s.source(), eventId);
            case StepV3.SourceSuppressed s -> s.by().stream().anyMatch(by -> is(by, eventId));
            default -> false;
        });
    }

    private static boolean is(SourceRef source, String id) {
        return source.id().equals(id);
    }

    static String favouredFaction(SourceDefinition event) {
        Set<String> factions = new TreeSet<>();
        for (Clause clause : event.clauses()) {
            for (EffectSpec effect : clause.effects()) {
                Target target = target(effect);
                if (target != null && target.kind() == Target.Kind.FACTION_FIGHTERS && amountOf(effect) > 0) {
                    factions.add(target.faction());
                }
            }
            if (clause.condition() instanceof Condition.FighterFaction f) {
                factions.add(f.faction());
            }
        }
        assertThat(factions).as(event.id() + " favours exactly one faction").hasSize(1);
        return factions.iterator().next();
    }

    static int randomOutcomes(SourceDefinition source) {
        return source.clauses().stream().flatMap(c -> c.effects().stream())
                .filter(EffectSpec.RandomOneOf.class::isInstance)
                .mapToInt(e -> ((EffectSpec.RandomOneOf) e).outcomes().size()).max().orElse(0);
    }

    private static Target target(EffectSpec effect) {
        return switch (effect) {
            case EffectSpec.StatChange e -> e.target();
            case EffectSpec.MultiStatChange e -> e.target();
            case EffectSpec.PowerChange e -> e.target();
            case EffectSpec.Swap e -> e.target();
            case EffectSpec.Convert e -> e.target();
            case EffectSpec.Multiply e -> e.target();
            case EffectSpec.ForceStance e -> e.target();
            case EffectSpec.RandomizeStance e -> e.target();
            case EffectSpec.CancelCounterBonus e -> e.target();
            case EffectSpec.CounterBonusChange e -> e.target();
            default -> null;
        };
    }

    private static int amountOf(EffectSpec effect) {
        return switch (effect) {
            case EffectSpec.StatChange e -> sign(e.amount());
            case EffectSpec.MultiStatChange e -> e.amounts().values().stream().mapToInt(Wave4PackTest::sign).sum();
            case EffectSpec.PowerChange e -> sign(e.amount());
            case EffectSpec.CounterBonusChange e -> sign(e.amount());
            default -> 0;
        };
    }

    private static int sign(Amount amount) {
        return amount.base() + amount.perUnit();
    }

    /** The specification 8.4 categories of a magic card, from its effects (the scheme of the design sheets). */
    static Set<String> categories(SourceDefinition magic) {
        Set<String> out = new TreeSet<>();
        for (Clause clause : magic.clauses()) {
            if (!(clause.condition() instanceof Condition.Always)) {
                out.add("conditional effects");
            }
            for (EffectSpec effect : clause.effects()) {
                List<EffectSpec> effects = effect instanceof EffectSpec.RandomOneOf r ? r.outcomes() : List.of(effect);
                for (EffectSpec e : effects) {
                    category(e).ifPresent(out::add);
                }
            }
        }
        return out;
    }

    private static Optional<String> category(EffectSpec effect) {
        Target target = target(effect);
        boolean self = Target.SELF.equals(target);
        boolean opponent = Target.OPPONENT.equals(target);
        int amount = amountOf(effect);
        return Optional.ofNullable(switch (effect) {
            case EffectSpec.StatChange e -> self && amount > 0 ? "stat enhancement"
                    : opponent && amount < 0 ? "stat reduction" : null;
            case EffectSpec.MultiStatChange e -> self && amount > 0 ? "multi-stat enhancement"
                    : opponent ? "stat reduction" : null;
            case EffectSpec.PowerChange e -> self && amount > 0 ? "direct power increase"
                    : opponent && amount < 0 ? "direct power reduction" : null;
            case EffectSpec.Swap e -> "stat swapping";
            case EffectSpec.Convert e -> "stat conversion";
            case EffectSpec.Steal e -> "stat stealing";
            case EffectSpec.Multiply e -> "stat multiplication";
            case EffectSpec.Equalize e -> "stat equalization";
            case EffectSpec.Shield e -> "magic protection";
            case EffectSpec.Suppress e -> switch (e.scope()) {
                case OPPONENT_ABILITY -> "ability suppression";
                case EVENT -> "event suppression";
                default -> null;
            };
            case EffectSpec.Amplify e -> switch (e.scope()) {
                case OWN_ABILITY -> "ability amplification";
                case OWN_SYNERGIES -> "synergy amplification";
                default -> null;
            };
            case EffectSpec.ForceStance e -> "stance manipulation";
            case EffectSpec.RandomizeStance e -> "random stance manipulation";
            case EffectSpec.CounterBonusChange e -> "counter enhancement";
            case EffectSpec.CancelCounterBonus e -> "counter cancellation";
            default -> null;
        });
    }
}
