package com.arcclash.backend.simulation;

import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ValidationProblem;
import com.arcclash.backend.ruleset.development.DevelopmentPack;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The frozen first Wave 1 proposal stays byte-for-byte comparable, and every balance experiment is
 * valid development content with the same cards (so it draws the same decks).
 */
class Wave1BaselineTest {

    @Test
    void theBaselineIsFrozenByItsContentHash() throws IOException {
        DevelopmentPack baseline = Wave1Simulation.read(Wave1Simulation.BASELINE, List.of());
        assertThat(baseline.contentHash()).isEqualTo(Wave1Simulation.BASELINE_HASH);
        assertThat(baseline.report().errors()).isEmpty();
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
}
