package com.arcclash.backend.simulation;

import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ValidationProblem;
import com.arcclash.backend.ruleset.development.DevelopmentPack;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The frozen first Wave 1 proposal stays byte-for-byte comparable; the development pack is exactly
 * the baseline plus the approved first balance iteration; every balance experiment is valid content
 * with the same cards (so it draws the same decks).
 */
class Wave1BaselineTest {

    private static final JsonMapper JSON = JsonMapper.builder().build();
    /** The variants the owner asked to compare, which must keep tier III above tier II. */
    private static final List<List<String>> LADDER_VARIANTS = List.of(List.of(), List.of("I1"),
            List.of("I1", "T3b"), List.of("I1", "CP"), List.of("I1", "T3b", "CP"), List.of("HC"), List.of("HCb"), List.of("I1", "GG"));

    @Test
    void theBaselineIsFrozenByItsContentHash() throws IOException {
        DevelopmentPack baseline = Wave1Simulation.read(Wave1Simulation.BASELINE, List.of());
        assertThat(baseline.contentHash()).isEqualTo(Wave1Simulation.BASELINE_HASH);
        assertThat(baseline.report().errors()).isEmpty();
    }

    @Test
    void theDevelopmentPackIsTheBaselineWithTheApprovedFirstIteration() throws IOException {
        DevelopmentPack pack = Wave1Simulation.read(Wave1Simulation.PACK, List.of());
        DevelopmentPack expected = Wave1Simulation.read(Wave1Simulation.BASELINE, List.of("I1", "GG"));
        assertThat(pack.contentHash()).isEqualTo(expected.contentHash());
        assertThat(pack.deck()).isEqualTo(expected.deck());
    }

    @Test
    void everyExperimentIsValidContentWithTheBaselineCards() throws IOException {
        DevelopmentPack baseline = Wave1Simulation.read(Wave1Simulation.BASELINE, List.of());
        for (String variant : Wave1Variants.ALL.keySet()) {
            DevelopmentPack pack = Wave1Simulation.read(Wave1Simulation.BASELINE, List.of(variant));
            assertThat(pack.report().errors()).as(variant).isEmpty();
            assertThat(pack.report().warnings()).extracting(ValidationProblem::code).as(variant)
                    .doesNotContain("STRENGTH_MISMATCH", "CHAIN_NOT_STRONGER");
            assertThat(pack.contentHash()).as(variant).isNotEqualTo(Wave1Simulation.BASELINE_HASH);
            assertThat(pack.ruleset().characters()).extracting(CharacterCard::id)
                    .containsExactlyElementsOf(baseline.ruleset().characters().stream().map(CharacterCard::id).toList());
            assertThat(pack.deck()).isEqualTo(baseline.deck());
        }
    }

    @Test
    void theComparedVariantsKeepEveryTierAboveTheOneBelowAndEveryChainAboveItsPair() throws IOException {
        String baseline = Wave1Simulation.resource(Wave1Simulation.BASELINE + "ruleset.json");
        for (List<String> variants : LADDER_VARIANTS) {
            JsonNode root = JSON.readTree(variants.isEmpty() ? baseline : Wave1Variants.apply(baseline, variants));
            for (String faction : Wave1Simulation.FACTIONS) {
                int one = tier(root, faction, "I");
                int two = tier(root, faction, "II");
                int three = tier(root, faction, "III");
                assertThat(two).as("%s %s tier II over I", variants, faction).isGreaterThan(one);
                assertThat(three).as("%s %s tier III over II", variants, faction).isGreaterThan(two);
            }
            // The validator's chain check (CHAIN_NOT_STRONGER) covers chains; printed amounts are whole
            // points, so a chain prints at least one point more than the pair it replaces.
            String json = variants.isEmpty() ? baseline : Wave1Variants.apply(baseline, variants);
            DevelopmentPack pack = DevelopmentPack.read(json, Wave1Simulation.resource(Wave1Simulation.BASELINE + "pack.json"));
            assertThat(pack.report().warnings()).extracting(ValidationProblem::code).as("%s", variants)
                    .doesNotContain("CHAIN_NOT_STRONGER");
        }
    }

    @Test
    void theHeldCandidatesKeepVoidOraclesDoubleNegationAndLeaveKageMasterUnchanged() throws IOException {
        // The owner's conditions of 2026-12-10: Void Oracle keeps its identity; Kage Master is not changed
        // until a better proposal exists.
        DevelopmentPack current = Wave1Simulation.read(Wave1Simulation.BASELINE, List.of("I1"));
        DevelopmentPack held = Wave1Simulation.read(Wave1Simulation.BASELINE, List.of("HC"));
        assertThat(card(held, "ninja_kage_master")).isEqualTo(card(current, "ninja_kage_master"));
        assertThat(card(held, "mage_void_oracle").ability()).isEqualTo(card(current, "mage_void_oracle").ability());
        // The owner's requested version: 5 / 7 / 5, reclassified STRONG.
        assertThat(card(held, "mage_void_oracle").strength().name()).isEqualTo("STRONG");
        assertThat(card(held, "mage_void_oracle").stats().getAttack()).isEqualTo(5);
        assertThat(card(held, "mage_void_oracle").stats().getDefense()).isEqualTo(7);
        assertThat(card(held, "mage_void_oracle").stats().getSpeed()).isEqualTo(5);
    }

    private static CharacterCard card(DevelopmentPack pack, String id) {
        return pack.ruleset().characters().stream().filter(card -> card.id().equals(id)).findFirst().orElseThrow();
    }

    @Test
    void theFirstTierThreeExperimentMadeTierThreeEqualToTierTwo() throws IOException {
        // Recorded so T3's results are read correctly: it is not a candidate (the owner requires tier III
        // to stay stronger than tier II).
        JsonNode root = JSON.readTree(Wave1Variants.apply(
                Wave1Simulation.resource(Wave1Simulation.BASELINE + "ruleset.json"), List.of("T3")));
        assertThat(tier(root, "Pirate", "III")).isEqualTo(tier(root, "Pirate", "II"));
    }

    /** Printed points of a faction tier: stat amounts, amplify amounts and shield charges. */
    private static int tier(JsonNode root, String faction, String tier) {
        for (JsonNode synergy : root.get("synergies")) {
            JsonNode shape = synergy.get("synergy");
            if (shape.get("type").asString().equals("FACTION_TIER") && shape.get("faction").asString().equals(faction)
                    && shape.get("tier").asString().equals(tier)) {
                int points = 0;
                for (JsonNode clause : synergy.get("clauses")) {
                    for (JsonNode effect : clause.get("effects")) {
                        points += switch (effect.get("kind").asString()) {
                            case "STAT_CHANGE", "AMPLIFY" -> effect.get("amount").asInt();
                            case "MULTI_STAT_CHANGE" -> effect.get("amounts").properties().stream()
                                    .mapToInt(e -> e.getValue().asInt()).sum();
                            case "SHIELD" -> effect.get("charges").asInt();
                            default -> throw new IllegalStateException("unexpected tier effect " + effect);
                        };
                    }
                }
                return points;
            }
        }
        throw new IllegalStateException("no " + faction + " tier " + tier);
    }
}
