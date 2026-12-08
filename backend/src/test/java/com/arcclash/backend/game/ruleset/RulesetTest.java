package com.arcclash.backend.game.ruleset;

import com.arcclash.backend.game.duel.DuelRules;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RulesetTest {

    @Test
    void prototypeRulesetPinsCounterBonusAndEventPool() {
        Ruleset ruleset = Ruleset.PROTOTYPE_1;

        assertThat(ruleset.version()).isEqualTo("prototype-1");
        assertThat(ruleset.duelRules().counterBonus()).isEqualTo(4);
        assertThat(ruleset.events()).hasSize(4);
        assertThat(ruleset.eventRules().events()).isEqualTo(ruleset.events());
    }

    @Test
    void rulesetValidatesItsContent() {
        assertThatThrownBy(() -> new Ruleset(" ", DuelRules.PROTOTYPE, Ruleset.PROTOTYPE_1.events()))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Ruleset("v", DuelRules.PROTOTYPE, List.of()))
                .isInstanceOf(IllegalArgumentException.class);
    }

    /** ADR-0007: the published prototypes resolve under contract v2, whatever else is added. */
    @Test
    void thePrototypeRulesetsResolveUnderContractV2() {
        assertThat(Ruleset.PROTOTYPE_1.contract()).isEqualTo(ResolutionContract.V2);
        assertThat(Ruleset.PROTOTYPE_2.contract()).isEqualTo(ResolutionContract.V2);
        assertThat(StarterContent.FOR_NEW_MATCHES.ruleset().contract()).isEqualTo(ResolutionContract.V2);
        assertThat(StarterContent.FOR_NEW_MATCHES).isSameAs(StarterContent.PROTOTYPE_2);
    }
}
