package com.arcclash.backend.game.ruleset;

import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/** D11: new matches pin prototype-2; prototype-1 content stays exactly as it was. */
class StarterContentTest {

    @Test
    void newMatchesPinPrototypeTwo() {
        assertThat(StarterContent.FOR_NEW_MATCHES).isSameAs(StarterContent.PROTOTYPE_2);
        assertThat(StarterContent.PROTOTYPE_2.ruleset().version()).isEqualTo("prototype-2");
    }

    @Test
    void prototypeTwoHasTheApprovedPoolDeckAndSynergies() {
        Ruleset ruleset = Ruleset.PROTOTYPE_2;
        assertThat(ruleset.duelRules().counterBonus()).isEqualTo(4);
        assertThat(ruleset.events()).extracting(BattlefieldEventDefinition::getId).containsExactly(
                "blood-moon", "heavy-fog", "knights-kingdom", "wind-festival", "chaotic-battlefield");
        assertThat(ruleset.synergies().rosterSynergies()).hasSize(4);
        assertThat(ruleset.synergies().battleOrderSynergies()).hasSize(4);

        Deck deck = StarterContent.PROTOTYPE_2.deck();
        assertThat(deck.magic()).extracting(MagicCardDefinition::getId).containsExactly("flame-blade", "iron-fortress",
                "lightning-dash", "mirror-curse", "weakening-curse", "armor-shatter", "time-snare", "spell-shield");
        assertThat(deck.characters()).isEqualTo(Deck.starter().characters());
        assertThat(deck.characters()).allSatisfy(c -> assertThat(c.getAbilities()).as("D5").isEmpty());
    }

    @Test
    void prototypeOneKeepsItsOriginalContent() {
        assertThat(StarterContent.PROTOTYPE_1.ruleset()).isSameAs(Ruleset.PROTOTYPE_1);
        assertThat(Ruleset.PROTOTYPE_1.synergies().isEmpty()).isTrue();
        assertThat(Ruleset.PROTOTYPE_1.events()).extracting(BattlefieldEventDefinition::getId)
                .containsExactly("blood-moon", "heavy-fog", "knights-kingdom", "wind-festival");
        assertThat(StarterContent.PROTOTYPE_1.deck().magic()).extracting(MagicCardDefinition::getId).containsExactly(
                "flame-blade", "iron-fortress", "lightning-dash", "dual-momentum", "weakening-curse", "armor-shatter",
                "time-snare", "winters-grasp");
    }
}
