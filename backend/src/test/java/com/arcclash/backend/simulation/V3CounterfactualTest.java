package com.arcclash.backend.simulation;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.DuelSetupV3;
import com.arcclash.backend.game.v3.engine.ResolutionV3;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.engine.StepV3;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.Target;
import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.List;

import static com.arcclash.backend.game.v3.V3.CALM;
import static com.arcclash.backend.game.v3.V3.KNIGHT;
import static com.arcclash.backend.game.v3.V3.NINJA;
import static com.arcclash.backend.game.v3.V3.ability;
import static com.arcclash.backend.game.v3.V3.always;
import static com.arcclash.backend.game.v3.V3.battleOrderSynergy;
import static com.arcclash.backend.game.v3.V3.duel;
import static com.arcclash.backend.game.v3.V3.event;
import static com.arcclash.backend.game.v3.V3.magic;
import static com.arcclash.backend.game.v3.V3.power;
import static com.arcclash.backend.game.v3.V3.side;
import static com.arcclash.backend.game.v3.V3.withAbility;
import static org.assertj.core.api.Assertions.assertThat;

/** The counterfactual of harness v2 reuses exactly the duel's own random outcomes, or reports that it cannot. */
class V3CounterfactualTest {

    private final DuelEngineV3 engine = new DuelEngineV3();

    private static final SourceDefinition LUCKY = battleOrderSynergy("lucky",
            always(new EffectSpec.RandomOneOf(List.of(power(Target.SELF, 1), power(Target.SELF, 9)))));
    private static final SourceDefinition CHAOS = event("chaos", always(new EffectSpec.RandomizeStance(Target.ALL_FIGHTERS)));

    /**
     * The removed synergy drew first; the event's stance draws have the same bound (2), so matching by
     * position would hand the synergy's outcome to a stance change. The counterfactual keeps every
     * stance outcome of the real duel.
     */
    @Test
    void removedSourcesDrawsAreDroppedAndEveryOtherOutcomeIsReusedAsDrawn() {
        for (long seed = 0; seed < 40; seed++) {
            DuelSetupV3 duel = duel(CHAOS, side(NINJA, Stance.SPEED, null, LUCKY), side(KNIGHT, Stance.DEFENSE));
            ResolutionV3 real = engine.resolve(duel, new SeededRandomSource(seed));
            assertThat(real.randomOutcomes()).hasSize(3);

            V3Counterfactual.Outcome outcome = V3Counterfactual.without(engine, duel, real, PlayerSide.PLAYER_ONE, true);

            List<StepV3.RandomOutcome> stanceDraws = real.randomOutcomes().stream()
                    .filter(o -> o.stage() == StepV3.RandomStage.STANCE_PHASE).toList();
            Iterator<StepV3.RandomOutcome> next = stanceDraws.iterator();
            DuelSetupV3 withoutSynergy = duel(CHAOS, side(NINJA, Stance.SPEED), side(KNIGHT, Stance.DEFENSE));
            ResolutionV3 expected = engine.resolve(withoutSynergy, bound -> next.next().value());
            assertThat(outcome.replayable()).isTrue();
            assertThat(outcome.winner()).as("seed %d", seed).isEqualTo(expected.winner());
            assertThat(expected.randomOutcomes()).isEqualTo(stanceDraws);
        }
    }

    /** Removing a suppression lets an opposing random ability trigger: that draw never happened. */
    @Test
    void aCounterfactualThatNeedsANewDrawIsNotReplayable() {
        SourceDefinition silencer = battleOrderSynergy("silencer",
                always(new EffectSpec.Suppress(EffectSpec.SuppressScope.OPPONENT_ABILITY, null)));
        SourceDefinition gamble = ability("gamble",
                always(new EffectSpec.RandomOneOf(List.of(power(Target.SELF, 0), power(Target.SELF, 30)))));
        DuelSetupV3 duel = duel(CALM, side(NINJA, Stance.ATTACK, null, silencer),
                SideSetup.simple(withAbility(KNIGHT, gamble), Stance.DEFENSE, null));
        ResolutionV3 real = engine.resolve(duel, new SeededRandomSource(1));
        assertThat(real.randomOutcomes()).isEmpty();

        V3Counterfactual.Outcome outcome = V3Counterfactual.without(engine, duel, real, PlayerSide.PLAYER_ONE, true);

        assertThat(outcome.replayable()).isFalse();
        assertThat(outcome.winner()).isNull();
    }

    @Test
    void nothingToRemoveGivesNoCounterfactualAndMagicIsRemovedLikeSynergies() {
        SourceDefinition boost = magic("boost", always(power(Target.SELF, 20)));
        DuelSetupV3 duel = duel(CALM, side(KNIGHT, Stance.ATTACK, boost), side(NINJA, Stance.ATTACK));
        ResolutionV3 real = engine.resolve(duel);

        assertThat(V3Counterfactual.without(engine, duel, real, PlayerSide.PLAYER_ONE, true)).isNull();
        assertThat(V3Counterfactual.without(engine, duel, real, PlayerSide.PLAYER_TWO, false)).isNull();
        V3Counterfactual.Outcome withoutMagic = V3Counterfactual.without(engine, duel, real, PlayerSide.PLAYER_ONE,
                false);
        assertThat(real.winner()).isEqualTo(PlayerSide.PLAYER_ONE);
        assertThat(withoutMagic).isEqualTo(new V3Counterfactual.Outcome(
                engine.resolve(duel(CALM, side(KNIGHT, Stance.ATTACK), side(NINJA, Stance.ATTACK))).winner(), true));
    }
}
