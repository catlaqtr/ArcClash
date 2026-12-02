package com.arcclash.backend.game.cpu;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.duel.DuelRules;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.synergy.SynergyRules;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;

import java.util.List;
import java.util.Objects;

/**
 * Information for the CPU's secret duel commitment. The CPU commits before the human player can
 * submit, so the human's choice for this duel does not even exist yet.
 *
 * @param cpuSide                  the CPU's seat
 * @param rules                    the match's pinned duel rules
 * @param synergies                the match's pinned synergy rules (public rules, not hidden data)
 * @param activeEvent              the public battlefield event for this duel
 * @param ownDraftedRoster         the CPU's own five drafted fighters this set, including consumed ones
 * @param ownAvailableFighters     the CPU's own unplayed fighters
 * @param ownPreviousFighter       the CPU's own fighter from the previous duel of this set, or {@code null}
 * @param ownAvailableMagic        the CPU's own selected, unused magic cards
 * @param opponentRevealedActions  what the opponent openly played in resolved duels this set
 * @param ownWins                  the CPU's duel wins this set
 * @param opponentWins             the opponent's duel wins this set
 */
public record CpuDuelContext(PlayerSide cpuSide, DuelRules rules, SynergyRules synergies,
                             BattlefieldEventDefinition activeEvent,
                             List<CharacterDefinition> ownDraftedRoster,
                             List<CharacterDefinition> ownAvailableFighters,
                             CharacterDefinition ownPreviousFighter,
                             List<MagicCardDefinition> ownAvailableMagic,
                             List<RevealedAction> opponentRevealedActions,
                             int ownWins, int opponentWins) {
    public CpuDuelContext {
        Objects.requireNonNull(cpuSide, "cpuSide");
        Objects.requireNonNull(rules, "rules");
        Objects.requireNonNull(synergies, "synergies");
        Objects.requireNonNull(activeEvent, "activeEvent");
        ownDraftedRoster = List.copyOf(ownDraftedRoster);
        ownAvailableFighters = List.copyOf(ownAvailableFighters);
        ownAvailableMagic = List.copyOf(ownAvailableMagic);
        opponentRevealedActions = List.copyOf(opponentRevealedActions);
        if (ownAvailableFighters.isEmpty()) {
            throw new IllegalArgumentException("the CPU must have an available fighter");
        }
    }
}
