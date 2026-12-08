package com.arcclash.backend.content.data;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.content.RulesText;
import com.arcclash.backend.game.v3.model.Amount;
import com.arcclash.backend.game.v3.model.Clause;
import com.arcclash.backend.game.v3.model.Condition;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.InterceptKind;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.Subject;
import com.arcclash.backend.game.v3.model.Target;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Set;

import static com.arcclash.backend.game.v3.V3.always;
import static com.arcclash.backend.game.v3.V3.event;
import static com.arcclash.backend.game.v3.V3.magic;
import static com.arcclash.backend.game.v3.V3.power;
import static com.arcclash.backend.game.v3.V3.when;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Rules text generated from the structure (specification 6.1, acceptance criterion 10): the text of
 * every source of the synthetic ruleset, which uses every effect and condition kind, was reviewed and
 * is pinned in {@code content/synthetic-v3-rules-text.txt}; a change of wording is a deliberate,
 * reviewed change of that file.
 */
class RulesTextTest {

    @Test
    void theReviewedTextOfEverySyntheticSourceIsGeneratedExactly() throws IOException {
        ContentRuleset ruleset = ContentDocumentsTest.syntheticRuleset();
        StringBuilder generated = new StringBuilder();
        ruleset.characters().forEach(card -> generated.append(card.id()).append(" | ").append(RulesText.of(card)).append('\n'));
        for (List<SourceDefinition> section : List.of(ruleset.magic(), ruleset.events(), ruleset.synergies())) {
            section.forEach(source -> generated.append(source.id()).append(" | ").append(RulesText.of(source)).append('\n'));
        }

        assertThat(generated.toString()).isEqualTo(reviewed());
    }

    @Test
    void theTextFollowsTheStructureAndNothingElse() {
        var guarded = new SourceDefinition("g", "Guard", com.arcclash.backend.game.v3.model.SourceKind.MAGIC, "Knight",
                "ward", Set.of("t"), true, List.of(always(new EffectSpec.Shield(2, Set.of(InterceptKind.STAT,
                InterceptKind.TRANSFORMATION)))));

        assertThat(RulesText.of(guarded)).isEqualTo("Your fighter is protected from the next 2 harmful opposing effects of "
                + "kind stat or transformation. Only Knight fighters can use this card. Cannot be suppressed.");
        assertThat(RulesText.of(magic("r", always(new EffectSpec.Redirect(2, null)))))
                .isEqualTo("The next 2 harmful opposing effects on your fighter are turned on the opposing fighter.");
        assertThat(RulesText.of(magic("c", always(new EffectSpec.Convert(Target.SELF, Stat.SPEED, Stat.DEFENSE,
                new Amount(1, 1, Amount.Scale.OWN_WINS, null))))))
                .isEqualTo("Your fighter converts up to 1 plus 1 per duel you won this set SPD into DEF.");
        assertThat(RulesText.of(magic("e", always(new EffectSpec.Equalize(Stat.ATTACK, EffectSpec.EqualizeMode.BOTH_TO_LOWER),
                new EffectSpec.Equalize(Stat.SPEED, EffectSpec.EqualizeMode.BOTH_TO_AVERAGE)))))
                .isEqualTo("Both fighters' ATK become the lower of the two; both fighters' SPD become their average "
                        + "(rounded down).");
        assertThat(RulesText.of(magic("n", when(new Condition.Not(new Condition.OpponentSubmittedStance(Stance.SPEED)),
                power(Target.OPPONENT, -2)))))
                .isEqualTo("Unless the opponent chose Speed stance: the opposing fighter gets Duel Power -2.");
        assertThat(RulesText.of(magic("w", when(new Condition.Wins(Subject.OWN, com.arcclash.backend.game.v3.model.Comparison
                .EXACTLY, 2), power(Target.SELF, 1))))).isEqualTo("If you have exactly 2 duel wins this set: your fighter "
                + "gets Duel Power +1.");
    }

    @Test
    void anEventSpeaksOfTheFightersAndPerFighterWhenItsConditionCanDiffer() {
        assertThat(RulesText.of(event("e", when(new Condition.Wins(Subject.OWN, com.arcclash.backend.game.v3.model.Comparison
                .AT_LEAST, 1), power(Target.factionFighters("Mage"), 2)))))
                .isEqualTo("For each fighter, if its player has at least 1 duel win this set: it, if a Mage, gets "
                        + "Duel Power +2.");
        assertThat(RulesText.of(event("e", new Clause(com.arcclash.backend.game.v3.model.Checkpoint.AFTER_STANCES,
                new Condition.Counters(Subject.OPPONENT), List.of(power(Target.ALL_FIGHTERS, 1))))))
                .isEqualTo("After stances are final, for each fighter, if the other fighter counters it: it gets Duel "
                        + "Power +1.");
        assertThat(RulesText.of(event("e", when(new Condition.EventTag("calm"), power(Target.ALL_FIGHTERS, 1)))))
                .isEqualTo("If the event is tagged calm: each fighter gets Duel Power +1.");
    }

    @Test
    void theSameDefinitionAlwaysGivesTheSameText() {
        ContentRuleset first = ContentDocumentsTest.syntheticRuleset();
        ContentRuleset second = ContentDocuments.read(ContentDocuments.write(first));
        for (int i = 0; i < first.events().size(); i++) {
            assertThat(RulesText.of(second.events().get(i))).isEqualTo(RulesText.of(first.events().get(i)));
        }
    }

    private static String reviewed() throws IOException {
        try (InputStream in = RulesTextTest.class.getResourceAsStream("/content/synthetic-v3-rules-text.txt")) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8).replace("\r\n", "\n");
        }
    }
}
