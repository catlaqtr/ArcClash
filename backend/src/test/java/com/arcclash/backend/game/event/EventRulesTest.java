package com.arcclash.backend.game.event;

import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.rules.RuleViolation;
import org.junit.jupiter.api.Test;

import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static com.arcclash.backend.game.rules.RuleAssertions.assertViolation;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class EventRulesTest {

    private final EventRules rules = new EventRules(new BattlefieldEventCatalog().getPrototype1Events());

    @Test
    void firstEventIsDrawnFromTheWholePool() {
        assertThat(rules.firstEvent(bound -> 2).getId()).isEqualTo("knights-kingdom");

        Set<String> seen = new HashSet<>();
        SeededRandomSource random = new SeededRandomSource(5);
        for (int i = 0; i < 200; i++) {
            seen.add(rules.firstEvent(random).getId());
        }
        assertThat(seen).containsExactlyInAnyOrder("blood-moon", "heavy-fog", "knights-kingdom", "wind-festival");
    }

    @Test
    void offerHasTwoDistinctEventsAndNeverThePreviousOne() {
        SeededRandomSource random = new SeededRandomSource(11);
        for (BattlefieldEventDefinition previous : rules.events()) {
            Set<String> offeredOverRuns = new HashSet<>();
            for (int i = 0; i < 300; i++) {
                List<BattlefieldEventDefinition> offer = rules.offerAfterDuel(previous.getId(), random);
                assertThat(offer).hasSize(EventRules.OFFER_SIZE).doesNotHaveDuplicates();
                assertThat(offer).extracting(BattlefieldEventDefinition::getId).doesNotContain(previous.getId());
                offer.forEach(e -> offeredOverRuns.add(e.getId()));
            }
            assertThat(offeredOverRuns).as("every other event is eligible").hasSize(rules.events().size() - 1);
        }
    }

    @Test
    void earlierEventsMayReturnAfterTheNextDuel() {
        // blood-moon was active two duels ago; after heavy-fog it is eligible again.
        SeededRandomSource random = new SeededRandomSource(3);
        boolean returned = false;
        for (int i = 0; i < 100 && !returned; i++) {
            returned = rules.offerAfterDuel("heavy-fog", random).stream().anyMatch(e -> e.getId().equals("blood-moon"));
        }
        assertThat(returned).isTrue();
    }

    @Test
    void chooserMustPickAnOfferedEvent() {
        List<String> offered = List.of("blood-moon", "wind-festival");

        assertThat(rules.choose(offered, "wind-festival").getId()).isEqualTo("wind-festival");
        assertViolation(() -> rules.choose(offered, "heavy-fog"), RuleViolation.EVENT_NOT_OFFERED);
        assertViolation(() -> rules.choose(offered, null), RuleViolation.EVENT_NOT_OFFERED);
    }

    @Test
    void poolNeedsAtLeastThreeDistinctEvents() {
        List<BattlefieldEventDefinition> two = rules.events().subList(0, 2);
        assertThatThrownBy(() -> new EventRules(two)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new EventRules(List.of(two.getFirst(), two.getFirst(), two.getLast())))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> rules.offerAfterDuel("unknown", bound -> 0)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void eventEffectsValidateTheirValues() {
        assertThatThrownBy(() -> new EventEffect.AllFighters(Stat.ATTACK, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new EventEffect.FactionFighters(" ", Stat.ATTACK, 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new BattlefieldEventDefinition("x", "X", "text", List.of()))
                .isInstanceOf(IllegalArgumentException.class);
        assertThat(EnumSet.allOf(Stat.class)).hasSize(3);
    }
}
