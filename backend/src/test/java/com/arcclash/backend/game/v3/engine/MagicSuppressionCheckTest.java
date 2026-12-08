package com.arcclash.backend.game.v3.engine;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.v3.model.Comparison;
import com.arcclash.backend.game.v3.model.Condition;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.EffectSpec.SuppressScope;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SourceKind;
import com.arcclash.backend.game.v3.model.StatBasis;
import com.arcclash.backend.game.v3.model.Subject;
import com.arcclash.backend.game.v3.model.Target;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static com.arcclash.backend.game.v3.V3.KNIGHT;
import static com.arcclash.backend.game.v3.V3.NINJA;
import static com.arcclash.backend.game.v3.V3.always;
import static com.arcclash.backend.game.v3.V3.event;
import static com.arcclash.backend.game.v3.V3.magic;
import static com.arcclash.backend.game.v3.V3.power;
import static com.arcclash.backend.game.v3.V3.unsuppressible;
import static com.arcclash.backend.game.v3.V3.when;
import static com.arcclash.backend.game.v3.engine.MagicSuppressionCheck.certainlySuppressed;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Acceptance criterion 5 of the E2 plan: the Q-25 check uses only public and own information. */
class MagicSuppressionCheckTest {

    private static final EffectSpec ALL_MAGIC = new EffectSpec.Suppress(SuppressScope.ALL_MAGIC, null);
    private static final SourceDefinition BOOST = magic("boost", always(power(Target.SELF, 1)));

    @Test
    void anUnconditionalMagicSuppressionByTheEventIsCertain() {
        assertThat(certainlySuppressed(event("anti-magic", always(ALL_MAGIC)), BOOST, NINJA, Stance.ATTACK)).isTrue();
    }

    @Test
    void conditionsOnTheEventAndTheOwnSubmissionAreDecided() {
        var nullZone = event("null-zone", when(new Condition.AllOf(List.of(
                new Condition.FighterFaction(Subject.OWN, "Ninja"),
                new Condition.OwnSubmittedStance(Stance.SPEED),
                new Condition.StatCompare(Subject.OWN, Stat.SPEED, StatBasis.BASE, Comparison.AT_LEAST, 5, false),
                new Condition.MagicCommitted(Subject.OWN, null))), ALL_MAGIC));

        assertThat(certainlySuppressed(nullZone, BOOST, NINJA, Stance.SPEED)).isTrue();
        assertThat(certainlySuppressed(nullZone, BOOST, NINJA, Stance.ATTACK)).isFalse();
        assertThat(certainlySuppressed(nullZone, BOOST, KNIGHT, Stance.SPEED)).isFalse();
    }

    @Test
    void anUnsuppressibleCardIsNeverRefused() {
        assertThat(certainlySuppressed(event("anti-magic", always(ALL_MAGIC)), unsuppressible(BOOST), NINJA,
                Stance.ATTACK)).isFalse();
    }

    @Test
    void aSuppressionThatDependsOnTheOpponentOrLaterStateIsNeverCertain() {
        for (Condition condition : List.of(new Condition.FighterFaction(Subject.OPPONENT, "Knight"),
                new Condition.OpponentSubmittedStance(Stance.DEFENSE),
                new Condition.MagicCommitted(Subject.OPPONENT, null),
                new Condition.Wins(Subject.OWN, Comparison.AT_LEAST, 0),
                new Condition.DuelNumber(Comparison.AT_LEAST, 1),
                new Condition.RosterDistinctFactions(Comparison.AT_LEAST, 0),
                new Condition.Not(new Condition.FighterFaction(Subject.OPPONENT, "Mage")))) {
            var conditional = event("conditional", when(condition, ALL_MAGIC));

            assertThat(certainlySuppressed(conditional, BOOST, NINJA, Stance.ATTACK)).as(condition.kind()).isFalse();
        }
    }

    @Test
    void onlyAMagicSuppressionCounts() {
        var other = event("other", always(new EffectSpec.Suppress(SuppressScope.ALL_ABILITIES, null),
                power(Target.ALL_FIGHTERS, 1)));

        assertThat(certainlySuppressed(other, BOOST, NINJA, Stance.ATTACK)).isFalse();
        assertThat(certainlySuppressed(event("calm", always(power(Target.ALL_FIGHTERS, 1))), BOOST, NINJA, Stance.ATTACK))
                .isFalse();
    }

    @Test
    void theCategoryOfTheOwnCardCanDecide() {
        var curseBreaker = event("curse-breaker", when(new Condition.MagicCommitted(Subject.OWN, "curse"), ALL_MAGIC));
        var curse = new SourceDefinition("hex", "Hex", SourceKind.MAGIC, null, "curse", Set.of(), false,
                List.of(always(power(Target.OPPONENT, -1))));

        assertThat(certainlySuppressed(curseBreaker, curse, NINJA, Stance.ATTACK)).isTrue();
        assertThat(certainlySuppressed(curseBreaker, BOOST, NINJA, Stance.ATTACK)).isFalse();
    }

    @Test
    void rejectsSourcesOfTheWrongKind() {
        assertThatThrownBy(() -> certainlySuppressed(BOOST, BOOST, NINJA, Stance.ATTACK))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
