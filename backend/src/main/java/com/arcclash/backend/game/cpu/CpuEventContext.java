package com.arcclash.backend.game.cpu;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.duel.DuelRules;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;

import java.util.List;
import java.util.Objects;

/**
 * Information for choosing the next battlefield event after the CPU lost a duel.
 *
 * @param cpuSide                     the CPU's seat
 * @param rules                       the match's pinned duel rules (never a startup default)
 * @param options                     the publicly offered events
 * @param ownAvailableFighters        the CPU's own unplayed fighters (private to the CPU)
 * @param opponentCandidateFighters   public estimate of what the opponent could still field: the
 *                                    opponent's publicly known deck list minus fighters it has
 *                                    revealed this set. Never the opponent's hidden roster.
 */
public record CpuEventContext(PlayerSide cpuSide, DuelRules rules, List<BattlefieldEventDefinition> options,
                              List<CharacterDefinition> ownAvailableFighters,
                              List<CharacterDefinition> opponentCandidateFighters) {
    public CpuEventContext {
        Objects.requireNonNull(cpuSide, "cpuSide");
        Objects.requireNonNull(rules, "rules");
        options = List.copyOf(options);
        ownAvailableFighters = List.copyOf(ownAvailableFighters);
        opponentCandidateFighters = List.copyOf(opponentCandidateFighters);
        if (options.isEmpty() || ownAvailableFighters.isEmpty()) {
            throw new IllegalArgumentException("options and own fighters must not be empty");
        }
    }
}
