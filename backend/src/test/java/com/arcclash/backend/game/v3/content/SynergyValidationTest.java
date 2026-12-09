package com.arcclash.backend.game.v3.content;

import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.v3.SyntheticExpansion;
import com.arcclash.backend.game.v3.model.PartnershipMap;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SourceKind;
import com.arcclash.backend.game.v3.model.SynergyShape;
import com.arcclash.backend.game.v3.model.Target;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

import static com.arcclash.backend.game.v3.V3.always;
import static com.arcclash.backend.game.v3.V3.power;
import static com.arcclash.backend.game.v3.V3.stat;
import static org.assertj.core.api.Assertions.assertThat;

/** Synergy structure in the content validator: development content and complete expansions (E3). */
class SynergyValidationTest {

    private static final ContentRuleset COMPLETE = SyntheticExpansion.ruleset();
    private static final PartnershipMap MAP = PartnershipMap.EXPANSION_1;

    private static List<String> codes(ValidationReport report) {
        return report.problems().stream().map(p -> p.severity() + " " + p.code()).toList();
    }

    private static List<String> errorCodes(ValidationReport report) {
        return report.errors().stream().map(ValidationProblem::code).distinct().toList();
    }

    /** The complete ruleset with some synergies removed and others added. */
    private static ContentRuleset change(Predicate<SynergyShape> remove, Map<SourceDefinition, SynergyShape> add) {
        List<SourceDefinition> synergies = new ArrayList<>();
        Map<String, SynergyShape> shapes = new LinkedHashMap<>();
        for (SourceDefinition synergy : COMPLETE.synergies()) {
            SynergyShape shape = COMPLETE.shapeOf(synergy.id()).orElseThrow();
            if (!remove.test(shape)) {
                synergies.add(synergy);
                shapes.put(synergy.id(), shape);
            }
        }
        add.forEach((source, shape) -> {
            synergies.add(source);
            if (shape != null) {
                shapes.put(source.id(), shape);
            }
        });
        return new ContentRuleset(COMPLETE.version(), COMPLETE.counterBonus(), COMPLETE.characters(), COMPLETE.magic(),
                COMPLETE.events(), synergies, shapes);
    }

    /** Development content: the complete characters, magic and events, and only the given synergies. */
    private static ContentRuleset development(Map<SourceDefinition, SynergyShape> synergies) {
        return change(shape -> true, synergies);
    }

    private static SourceDefinition roster(String id, int amount) {
        return SourceDefinition.of(id, id, SourceKind.ROSTER_SYNERGY, always(power(Target.SELF, amount)));
    }

    private static SourceDefinition order(String id, int amount) {
        return SourceDefinition.of(id, id, SourceKind.BATTLE_ORDER_SYNERGY, always(power(Target.SELF, amount)));
    }

    private static Map<SourceDefinition, SynergyShape> map(Object... entries) {
        Map<SourceDefinition, SynergyShape> result = new LinkedHashMap<>();
        for (int i = 0; i < entries.length; i += 2) {
            result.put((SourceDefinition) entries[i], (SynergyShape) entries[i + 1]);
        }
        return result;
    }

    @Nested
    class CompleteExpansion {

        @Test
        void theCompleteSyntheticExpansionIsValidAsACompleteExpansion() {
            ValidationReport report = ContentValidator.validateComplete(COMPLETE, MAP);

            assertThat(report.problems()).isEmpty();
            assertThat(COMPLETE.synergies()).hasSize(36 + 48 + 12 + 48 + 24);
        }

        /**
         * 144 logical synergies (36 tiers, 24 partnerships, 12 same-faction and 48 cross-faction pairs,
         * 24 chains) are 168 sources: each partnership is two faction-specific sources, one per side.
         */
        @Test
        void aCompleteExpansionHas144LogicalSynergiesIn168Sources() {
            Map<String, Long> sourcesByType = new java.util.TreeMap<>();
            java.util.Set<Object> logical = new java.util.HashSet<>();
            Map<String, List<String>> sidesByPartnership = new java.util.TreeMap<>();
            for (SourceDefinition synergy : COMPLETE.synergies()) {
                SynergyShape shape = COMPLETE.shapeOf(synergy.id()).orElseThrow();
                sourcesByType.merge(shape.type(), 1L, Long::sum);
                if (shape instanceof SynergyShape.Partnership p) {
                    logical.add(p.key());
                    sidesByPartnership.computeIfAbsent(p.key(), k -> new ArrayList<>()).add(p.beneficiary());
                } else {
                    logical.add(shape);
                }
            }

            assertThat(sourcesByType).containsExactlyInAnyOrderEntriesOf(Map.of("FACTION_TIER", 36L, "PARTNERSHIP", 48L,
                    "PAIR", 60L, "CHAIN", 24L));
            assertThat(COMPLETE.synergies()).hasSize(168);
            assertThat(logical).hasSize(36 + 24 + 12 + 48 + 24).hasSize(144);
            assertThat(sidesByPartnership).hasSize(24);
            sidesByPartnership.forEach((key, beneficiaries) -> assertThat(beneficiaries).as(key)
                    .containsExactlyInAnyOrder(key.split("\\+")));
        }

        @Test
        void aMissingTierIsAnError() {
            ContentRuleset ruleset = change(shape -> shape.equals(new SynergyShape.FactionTier("Mech", SynergyShape.Tier.III)),
                    Map.of());

            assertThat(errorCodes(ContentValidator.validateComplete(ruleset, MAP))).containsExactly("MISSING_TIER");
            assertThat(ContentValidator.validate(ruleset).isValid()).as("fine for development content").isTrue();
        }

        @Test
        void eachPartnershipNeedsBothSides() {
            ContentRuleset oneSide = change(shape -> shape.equals(new SynergyShape.Partnership("Ninja", "Pirate", "Pirate")),
                    Map.of());
            assertThat(errorCodes(ContentValidator.validateComplete(oneSide, MAP))).containsExactly("MISSING_PARTNERSHIP");

            ContentRuleset none = change(shape -> shape instanceof SynergyShape.Partnership p && p.key().equals("Ninja+Pirate"),
                    Map.of());
            assertThat(errorCodes(ContentValidator.validateComplete(none, MAP)))
                    .containsExactlyInAnyOrder("PARTNERSHIP_COUNT", "MISSING_PARTNERSHIP", "PARTNER_COUNT");
        }

        @Test
        void aPartnershipOutsideTheApprovedMapIsAnError() {
            ContentRuleset extra = change(shape -> false, map(roster("celestial-demon", 1),
                    new SynergyShape.Partnership("Celestial", "Demon", "Celestial")));

            ValidationReport report = ContentValidator.validateComplete(extra, MAP);
            assertThat(errorCodes(report)).containsExactlyInAnyOrder("PARTNERSHIP_NOT_APPROVED", "PARTNERSHIP_COUNT",
                    "PARTNER_COUNT");
            assertThat(report.errors()).filteredOn(p -> p.code().equals("PARTNER_COUNT")).extracting(ValidationProblem::message)
                    .containsExactly("Celestial has 5 partners, not 4", "Demon has 5 partners, not 4");
            assertThat(codes(ContentValidator.validate(extra))).contains("WARNING PARTNERSHIP_NOT_APPROVED");
        }

        @Test
        void pairsMustBeTheTwelveSameFactionAndFortyEightPartnerDirections() {
            ContentRuleset missingCross = change(shape -> shape.equals(new SynergyShape.Pair("Pirate", "Ninja")), Map.of());
            assertThat(errorCodes(ContentValidator.validateComplete(missingCross, MAP))).containsExactly("PAIR_COUNT");

            ContentRuleset missingSame = change(shape -> shape.equals(new SynergyShape.Pair("Dragon", "Dragon")), Map.of());
            assertThat(errorCodes(ContentValidator.validateComplete(missingSame, MAP))).containsExactly("PAIR_COUNT");

            ContentRuleset stranger = change(shape -> false, map(order("ninja-knight", 1), new SynergyShape.Pair("Ninja", "Knight")));
            assertThat(errorCodes(ContentValidator.validateComplete(stranger, MAP)))
                    .containsExactlyInAnyOrder("PAIR_NOT_PARTNERS", "PAIR_COUNT");
        }

        @Test
        void thereAreExactlyTwentyFourChains() {
            ContentRuleset fewer = change(shape -> shape.equals(SyntheticExpansion.chains().getFirst()), Map.of());
            assertThat(errorCodes(ContentValidator.validateComplete(fewer, MAP))).containsExactly("CHAIN_COUNT");

            ContentRuleset more = change(shape -> false, map(order("extra-chain", 9),
                    new SynergyShape.Chain("Ninja", "Pirate", "Samurai")));
            assertThat(errorCodes(ContentValidator.validateComplete(more, MAP))).containsExactly("CHAIN_COUNT");
        }

        @Test
        void aCompleteExpansionHasNoUnstructuredSynergyAndAllTwelveFactions() {
            Map<SourceDefinition, SynergyShape> loose = new LinkedHashMap<>();
            loose.put(roster("loose", 1), null);
            ContentRuleset unstructured = change(shape -> false, loose);
            assertThat(errorCodes(ContentValidator.validateComplete(unstructured, MAP))).containsExactly("SYNERGY_UNSTRUCTURED");
            assertThat(codes(ContentValidator.validate(unstructured))).containsExactly("WARNING SYNERGY_UNSTRUCTURED");

            ContentRuleset elevenFactions = new ContentRuleset(COMPLETE.version(), 4, COMPLETE.characters().stream()
                    .filter(card -> !card.faction().equals("Spirit")).toList(), COMPLETE.magic().stream()
                    .filter(card -> !"Spirit".equals(card.faction())).toList(), COMPLETE.events(), List.of(), Map.of());
            assertThat(errorCodes(ContentValidator.validateComplete(elevenFactions, MAP))).contains("COMPLETE_FACTIONS",
                    "MISSING_TIER", "PARTNERSHIP_COUNT", "PAIR_COUNT", "CHAIN_COUNT");
        }
    }

    @Nested
    class DevelopmentContent {

        @Test
        void incompleteButConsistentContentIsValid() {
            ContentRuleset ruleset = development(map(roster("ninja-1", 1), new SynergyShape.FactionTier("Ninja", SynergyShape.Tier.I),
                    order("ninja-ninja", 1), new SynergyShape.Pair("Ninja", "Ninja")));

            assertThat(ContentValidator.validate(ruleset).problems()).isEmpty();
        }

        @Test
        void twoSynergiesCannotHoldOnePlace() {
            ContentRuleset ruleset = development(map(
                    roster("tier-a", 1), new SynergyShape.FactionTier("Ninja", SynergyShape.Tier.II),
                    roster("tier-b", 2), new SynergyShape.FactionTier("Ninja", SynergyShape.Tier.II),
                    order("pair-a", 1), new SynergyShape.Pair("Ninja", "Pirate"),
                    order("pair-b", 1), new SynergyShape.Pair("Ninja", "Pirate"),
                    order("chain-a", 3), new SynergyShape.Chain("Ninja", "Ninja", "Pirate"),
                    order("chain-b", 3), new SynergyShape.Chain("Ninja", "Ninja", "Pirate"),
                    roster("side-a", 1), new SynergyShape.Partnership("Pirate", "Ninja", "Ninja"),
                    roster("side-b", 1), new SynergyShape.Partnership("Ninja", "Pirate", "Ninja")));

            ValidationReport report = ContentValidator.validate(ruleset);
            assertThat(report.errors()).extracting(ValidationProblem::code, ValidationProblem::path).containsExactly(
                    org.assertj.core.groups.Tuple.tuple("SYNERGY_PLACE", "synergies[1].synergy"),
                    org.assertj.core.groups.Tuple.tuple("SYNERGY_PLACE", "synergies[3].synergy"),
                    org.assertj.core.groups.Tuple.tuple("SYNERGY_PLACE", "synergies[5].synergy"),
                    org.assertj.core.groups.Tuple.tuple("SYNERGY_PLACE", "synergies[7].synergy"));
        }

        @Test
        void aShapeMustFitItsKindAndNameKnownFactions() {
            ContentRuleset ruleset = development(map(
                    roster("wrong-kind", 1), new SynergyShape.Pair("Ninja", "Ninja"),
                    order("unknown", 1), new SynergyShape.Pair("Ninja", "Vampire")));

            assertThat(ContentValidator.validate(ruleset).errors()).extracting(ValidationProblem::code)
                    .containsExactly("SYNERGY_KIND", "UNKNOWN_FACTION");
        }

        @Test
        void departuresFromTheApprovedMapAreWarningsInDevelopment() {
            ContentRuleset ruleset = development(map(
                    roster("celestial-undead", 1), new SynergyShape.Partnership("Celestial", "Undead", "Undead"),
                    order("knight-ninja", 1), new SynergyShape.Pair("Knight", "Ninja")));

            assertThat(codes(ContentValidator.validate(ruleset))).containsExactly("WARNING PARTNERSHIP_NOT_APPROVED",
                    "WARNING PAIR_NOT_PARTNERS");
        }

        @Test
        void chainsGetHeuristicWarningsAgainstThePairTheyReplace() {
            SourceDefinition pair = order("pair", 2);
            SynergyShape.Pair pairShape = new SynergyShape.Pair("Ninja", "Pirate");
            SynergyShape.Chain chainShape = new SynergyShape.Chain("Samurai", "Ninja", "Pirate");

            assertThat(codes(ContentValidator.validate(development(map(pair, pairShape, order("weaker", 1), chainShape)))))
                    .containsExactly("WARNING CHAIN_NOT_STRONGER");
            assertThat(codes(ContentValidator.validate(development(map(pair, pairShape,
                    SourceDefinition.of("same", "same", SourceKind.BATTLE_ORDER_SYNERGY, pair.clauses().getFirst()),
                    chainShape))))).containsExactly("WARNING CHAIN_REPEATS_PAIR");
            assertThat(ContentValidator.validate(development(map(pair, pairShape, order("stronger", 4), chainShape)))
                    .problems()).isEmpty();
            assertThat(ContentValidator.validate(development(map(order("alone", 1), chainShape))).problems())
                    .as("no pair to replace: nothing to compare").isEmpty();
            SourceDefinition drawback = SourceDefinition.of("drawback", "drawback", SourceKind.BATTLE_ORDER_SYNERGY,
                    always(stat(Target.SELF, Stat.ATTACK, 5), stat(Target.SELF, Stat.DEFENSE, -4)));
            assertThat(ContentValidator.nominalValue(drawback)).isEqualTo(1);
        }
    }

    @Nested
    class ApprovedMap {

        @Test
        void theApprovedMapIsSpecificationNinePointThree() {
            assertThat(MAP.factions()).hasSize(12);
            assertThat(MAP.partnerships()).hasSize(24);
            assertThat(MAP.partnerCounts().values()).containsOnly(PartnershipMap.PARTNERS_PER_FACTION);
            Map<String, List<String>> table = Map.ofEntries(
                    Map.entry("Ninja", List.of("Demon", "Pirate", "Samurai", "Spirit")),
                    Map.entry("Pirate", List.of("Beast", "Mech", "Ninja", "Undead")),
                    Map.entry("Knight", List.of("Celestial", "Dragon", "Mage", "Samurai")),
                    Map.entry("Mage", List.of("Demon", "Knight", "Mech", "Spirit")),
                    Map.entry("Samurai", List.of("Celestial", "Dragon", "Knight", "Ninja")),
                    Map.entry("Demon", List.of("Dragon", "Mage", "Ninja", "Undead")),
                    Map.entry("Undead", List.of("Demon", "Mech", "Pirate", "Spirit")),
                    Map.entry("Beast", List.of("Celestial", "Dragon", "Mech", "Pirate")),
                    Map.entry("Celestial", List.of("Beast", "Knight", "Samurai", "Spirit")),
                    Map.entry("Mech", List.of("Beast", "Mage", "Pirate", "Undead")),
                    Map.entry("Dragon", List.of("Beast", "Demon", "Knight", "Samurai")),
                    Map.entry("Spirit", List.of("Celestial", "Mage", "Ninja", "Undead")));
            table.forEach((faction, partners) -> assertThat(MAP.partnersOf(faction)).as(faction).isEqualTo(partners));
            assertThat(MAP.arePartners("Celestial", "Demon")).isFalse();
            assertThat(MAP.arePartners("Celestial", "Undead")).isFalse();
            assertThat(MAP.arePartners("Pirate", "Ninja")).isTrue();
        }
    }
}
