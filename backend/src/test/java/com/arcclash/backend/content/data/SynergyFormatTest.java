package com.arcclash.backend.content.data;

import com.arcclash.backend.game.v3.SyntheticExpansion;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.content.RulesText;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SynergyShape;
import com.arcclash.backend.match.snapshot.ContractV3Codec;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** The optional {@code synergy} structure of a synergy entry in the content format (E3). */
class SynergyFormatTest {

    /** Pins the canonical document of the synthetic expansion generator; change it only deliberately. */
    static final String SYNTHETIC_EXPANSION_HASH = "3fd1aaf27adc6c135f42d7038f86c40dd80d8298e4015931e6e2fd73c24a1dbc";

    private static final ContentRuleset EXPANSION = SyntheticExpansion.ruleset();

    @Test
    void structuredSynergiesSurviveTheCanonicalDocumentAndFormatThree() {
        String document = ContentDocuments.write(EXPANSION);
        ContentRuleset read = ContentDocuments.read(document);

        assertThat(read).isEqualTo(EXPANSION);
        assertThat(ContentDocuments.write(read)).isEqualTo(document);
        assertThat(ContentDocuments.hash(EXPANSION)).isEqualTo(SYNTHETIC_EXPANSION_HASH);

        ContractV3Codec codec = new ContractV3Codec();
        assertThat(codec.readRuleset(codec.writeRuleset(EXPANSION))).isEqualTo(EXPANSION);
    }

    @Test
    void eachShapeHasItsDocumentedForm() {
        String document = ContentDocuments.write(EXPANSION);

        assertThat(document).contains("\"kind\":\"ROSTER_SYNERGY\",\"synergy\":{\"type\":\"FACTION_TIER\","
                + "\"faction\":\"Beast\",\"tier\":\"I\"}");
        assertThat(document).contains("\"synergy\":{\"type\":\"PARTNERSHIP\",\"factions\":[\"Beast\",\"Celestial\"],"
                + "\"beneficiary\":\"Beast\"}");
        assertThat(document).contains("\"synergy\":{\"type\":\"PAIR\",\"order\":[\"Celestial\",\"Beast\"]}");
        assertThat(document).contains("\"synergy\":{\"type\":\"CHAIN\",\"order\":[\"Ninja\",\"Ninja\",\"Ninja\"]}");
    }

    @Test
    void partnershipFactionsAreWrittenInAlphabeticalOrderWhateverTheAuthorWrote() {
        assertThat(new SynergyShape.Partnership("Pirate", "Ninja", "Pirate"))
                .isEqualTo(new SynergyShape.Partnership("Ninja", "Pirate", "Pirate"));
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource(delimiter = '|', value = {
            "unknown type      | {\"type\":\"TRIO\",\"order\":[\"Ninja\",\"Ninja\",\"Ninja\"]}     | $.synergies[0].synergy.type",
            "unknown tier      | {\"type\":\"FACTION_TIER\",\"faction\":\"Ninja\",\"tier\":\"IV\"} | $.synergies[0].synergy.tier",
            "a tier threshold  | {\"type\":\"FACTION_TIER\",\"faction\":\"Ninja\",\"tier\":\"I\",\"minimum\":3} | $.synergies[0].synergy.minimum",
            "two-fighter chain | {\"type\":\"CHAIN\",\"order\":[\"Ninja\",\"Ninja\"]}               | $.synergies[0].synergy.order",
            "three partners    | {\"type\":\"PARTNERSHIP\",\"factions\":[\"Ninja\",\"Pirate\",\"Mage\"],\"beneficiary\":\"Ninja\"} | $.synergies[0].synergy.factions",
            "outside benefit   | {\"type\":\"PARTNERSHIP\",\"factions\":[\"Ninja\",\"Pirate\"],\"beneficiary\":\"Mage\"} | $.synergies[0].synergy",
            "self partnership  | {\"type\":\"PARTNERSHIP\",\"factions\":[\"Ninja\",\"Ninja\"],\"beneficiary\":\"Ninja\"} | $.synergies[0].synergy"})
    void malformedStructuresAreRefusedWithTheirPath(String what, String shape, String path) {
        String document = "{\"contentFormat\":1,\"version\":\"v\",\"counterBonus\":4,\"characters\":[],\"magic\":[],"
                + "\"events\":[],\"synergies\":[{\"id\":\"s\",\"name\":\"S\",\"kind\":\"BATTLE_ORDER_SYNERGY\","
                + "\"synergy\":" + shape + ",\"clauses\":[{\"effects\":[{\"kind\":\"POWER_CHANGE\",\"target\":\"SELF\","
                + "\"amount\":1}]}]}]}";

        assertThatThrownBy(() -> ContentDocuments.read(document)).as(what).isInstanceOf(ContentFormatException.class)
                .satisfies(e -> assertThat(((ContentFormatException) e).path()).as(what).isEqualTo(path));
    }

    @Test
    void rulesTextSaysWhenEachShapeApplies() {
        assertThat(text("syn-tier-ninja-i")).isEqualTo("Ninja tier I: with exactly 2 Ninja fighters drafted this set"
                + " (played ones included), for your Ninja fighter. Your fighter gets DEF +1.");
        assertThat(text("syn-tier-ninja-ii")).startsWith("Ninja tier II: with 3 or 4 Ninja fighters drafted");
        assertThat(text("syn-tier-ninja-iii")).startsWith("Ninja tier III: with 5 Ninja fighters drafted");
        assertThat(text("syn-partners-ninja-pirate-for-pirate")).startsWith("Ninja and Pirate partnership: with at least"
                + " two of each drafted this set (played ones included), for your Pirate fighter.");
        assertThat(text("syn-pair-ninja-pirate")).startsWith("Battle order Ninja → Pirate: when your fighter of the"
                + " previous duel of this set was a Ninja and this one is a Pirate, whatever the result.");
        assertThat(text("syn-chain-ninja-ninja-ninja")).startsWith("Chain Ninja → Ninja → Ninja: when your fighters of"
                + " the two previous duels of this set and this one follow this order, whatever the results. Replaces the"
                + " Ninja → Ninja pair.");
    }

    private static String text(String id) {
        SourceDefinition synergy = EXPANSION.synergies().stream().filter(s -> s.id().equals(id)).findFirst().orElseThrow();
        return RulesText.of(synergy, EXPANSION.shapeOf(id).orElseThrow());
    }
}
