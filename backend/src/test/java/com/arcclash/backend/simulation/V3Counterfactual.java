package com.arcclash.backend.simulation;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.DuelSetupV3;
import com.arcclash.backend.game.v3.engine.ResolutionV3;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.engine.SourceRef;
import com.arcclash.backend.game.v3.engine.StepV3;
import com.arcclash.backend.game.v3.model.SourceDefinition;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * "Would the winner change without this side's own synergies (or its committed magic)?" — the
 * counterfactual of simulation harness v2.
 *
 * <p><b>Same random outcomes.</b> The real duel logs every random draw exactly once, in draw order,
 * as a {@link StepV3.RandomOutcome} naming its source. The counterfactual is resolved with the real
 * draws minus those of the removed sources, and it is accepted only if it makes exactly those draws
 * again (same source, stage, side, bound and value, in order). Matching draws by position alone could
 * hand one source's outcome to another; here that can never happen silently.
 *
 * <p><b>Not replayable.</b> If removing the sources makes another source draw differently (for
 * example a removed suppression lets an opposing random ability trigger), the counterfactual would
 * need an outcome the duel never drew. It is then reported as not replayable and left out of the
 * decisive-rate denominator, never estimated with an invented draw; the report counts these cases.
 */
final class V3Counterfactual {

    /**
     * @param winner     the counterfactual winner, or {@code null} when not replayable
     * @param replayable whether the counterfactual reused the duel's own random outcomes exactly
     */
    record Outcome(PlayerSide winner, boolean replayable) {
    }

    private V3Counterfactual() {
    }

    /** {@code null} if the side had nothing to remove (no synergies, or no committed magic). */
    static Outcome without(DuelEngineV3 engine, DuelSetupV3 duel, ResolutionV3 real, PlayerSide side,
                           boolean synergies) {
        SideSetup s = duel.side(side);
        if (synergies ? s.synergies().isEmpty() : s.magic() == null) {
            return null;
        }
        Set<String> removed = new HashSet<>();
        if (synergies) {
            s.synergies().forEach(synergy -> removed.add(synergy.id()));
        } else {
            removed.add(s.magic().id());
        }
        List<SourceDefinition> keptSynergies = synergies ? List.of() : s.synergies();
        SideSetup reduced = new SideSetup(s.fighter(), s.stance(), synergies ? s.magic() : null, keptSynergies,
                s.rosterFactions(), s.history(), s.wins());
        return resolveWithout(engine, duel, real, side, reduced, removed);
    }

    /**
     * The duel without the committed fighter's own ability (E5 wave reports): the same fighter, stats
     * and stance with no ability. {@code null} if the fighter has none.
     */
    static Outcome withoutAbility(DuelEngineV3 engine, DuelSetupV3 duel, ResolutionV3 real, PlayerSide side) {
        SideSetup s = duel.side(side);
        CharacterCard fighter = s.fighter();
        if (fighter.ability() == null) {
            return null;
        }
        CharacterCard plain = new CharacterCard(fighter.id(), fighter.name(), fighter.faction(), fighter.stats(),
                fighter.strength(), null);
        SideSetup reduced = new SideSetup(plain, s.stance(), s.magic(), s.synergies(), s.rosterFactions(), s.history(),
                s.wins());
        return resolveWithout(engine, duel, real, side, reduced, Set.of(fighter.id()));
    }

    private static Outcome resolveWithout(DuelEngineV3 engine, DuelSetupV3 duel, ResolutionV3 real, PlayerSide side,
                                          SideSetup reduced, Set<String> removed) {
        DuelSetupV3 counterfactual = side == PlayerSide.PLAYER_ONE
                ? new DuelSetupV3(duel.counterBonus(), duel.event(), reduced, duel.playerTwo(), duel.duelNumber(),
                duel.priorityHolder())
                : new DuelSetupV3(duel.counterBonus(), duel.event(), duel.playerOne(), reduced, duel.duelNumber(),
                duel.priorityHolder());

        List<StepV3.RandomOutcome> kept = real.randomOutcomes().stream()
                .filter(outcome -> !isRemoved(outcome.source(), side, removed)).toList();
        ResolutionV3 resolved;
        try {
            resolved = engine.resolve(counterfactual, new Replay(kept));
        } catch (DrawUnavailable notReplayable) {
            return new Outcome(null, false);
        }
        if (!resolved.randomOutcomes().equals(kept)) {
            return new Outcome(null, false);
        }
        return new Outcome(resolved.winner(), true);
    }

    private static boolean isRemoved(SourceRef source, PlayerSide side, Set<String> removed) {
        return source.controller() == side && removed.contains(source.id());
    }

    /** The counterfactual asked for a draw the duel did not make. */
    private static final class DrawUnavailable extends RuntimeException {
        DrawUnavailable() {
            super("counterfactual needs a random draw the duel did not make", null, false, false);
        }
    }

    /** Hands out the kept draws in order; anything else is not replayable. */
    private static final class Replay implements RandomSource {
        private final List<StepV3.RandomOutcome> draws;
        private int next;

        Replay(List<StepV3.RandomOutcome> draws) {
            this.draws = draws;
        }

        @Override
        public int nextInt(int bound) {
            if (next >= draws.size() || draws.get(next).bound() != bound) {
                throw new DrawUnavailable();
            }
            return draws.get(next++).value();
        }
    }
}
