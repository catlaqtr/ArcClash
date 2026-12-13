package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.content.AbilityStrength;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.DuelSetupV3;
import com.arcclash.backend.game.v3.engine.ResolutionV3;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.synergy.SynergyEngine;

import java.util.List;

/**
 * Resolves hypothetical duels with the real {@link DuelEngineV3} and {@link SynergyEngine}: the CPU
 * tests its options against the rules themselves, including suppression, protection, redirection,
 * amplification, conversion and random events. Each evaluation draws its random outcomes from a
 * stream seeded from the CPU's injected source, never from the match's future draws.
 */
final class DuelEvaluator {

    /** A fighter with no stats, faction or ability: the "nobody" Easy measures its own power against. */
    static final CharacterCard NEUTRAL = new CharacterCard("cpu-neutral-evaluation", "Neutral",
            "Neutral", new CharacterStats(0, 0, 0), AbilityStrength.WEAK, null);

    /** The result of one hypothetical duel from the CPU's side. */
    record Outcome(boolean won, int margin, int ownPower) {
    }

    private final DuelEngineV3 engine = new DuelEngineV3();
    private final PublicKnowledge knowledge;
    private long evaluations;

    DuelEvaluator(PublicKnowledge knowledge) {
        this.knowledge = knowledge;
    }

    /** How many duels this evaluator resolved (the budget counters of the tests read it). */
    long evaluations() {
        return evaluations;
    }

    SideSetup ownSide(CpuSetState state, OwnAction action) {
        return side(action.fighter(), action.stance(), action.magic(), state.ownRosterFactions(), state.ownHistory(),
                state.ownWins());
    }

    SideSetup side(CharacterCard fighter, com.arcclash.backend.game.duel.Stance stance, SourceDefinition magic,
                   List<String> rosterFactions, List<HistoryEntry> history, int wins) {
        return SynergyEngine.withSynergies(knowledge.catalog(), new SideSetup(fighter, stance, magic, List.of(),
                rosterFactions, history, wins));
    }

    /** The neutral opponent in the given stance: no synergies, no history. */
    static SideSetup neutral(com.arcclash.backend.game.duel.Stance stance) {
        return new SideSetup(NEUTRAL, stance, null, List.of(), List.of(NEUTRAL.faction()), List.of(), 0);
    }

    Outcome duel(CpuSetState state, SourceDefinition event, int duelNumber, SideSetup own, SideSetup opponent,
                 long seed) {
        return duel(state.seat(), state.priorityHolder(), event, duelNumber, own, opponent, seed);
    }

    Outcome duel(PlayerSide seat, PlayerSide priorityHolder, SourceDefinition event, int duelNumber, SideSetup own,
                 SideSetup opponent, long seed) {
        DuelSetupV3 setup = seat == PlayerSide.PLAYER_ONE
                ? new DuelSetupV3(knowledge.ruleset().counterBonus(), event, own, opponent, duelNumber, priorityHolder)
                : new DuelSetupV3(knowledge.ruleset().counterBonus(), event, opponent, own, duelNumber, priorityHolder);
        ResolutionV3 resolution = engine.resolve(setup, new SeededRandomSource(seed));
        evaluations++;
        int ownPower = resolution.side(seat).power();
        return new Outcome(resolution.winner() == seat, ownPower - resolution.side(seat.opponent()).power(), ownPower);
    }
}
