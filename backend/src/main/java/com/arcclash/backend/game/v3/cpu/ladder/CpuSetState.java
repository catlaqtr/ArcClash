package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;

import java.util.List;
import java.util.Objects;

/**
 * The CPU's set during play: its own roster, remaining fighters, unused magic and history, the score,
 * the public priority marker, and the opponent's revealed duels of this match (ADR-0005). There is no
 * field for the opponent's roster, remaining fighters, magic selection or pending submission.
 *
 * @param duelNumber      the duel about to be played
 * @param previousEventId the event of the previous duel of this set, or {@code null} before duel 1
 * @param revealed        every resolved duel of this match, oldest first
 */
public record CpuSetState(PlayerSide seat, int setNumber, int duelNumber, int ownWins, int opponentWins,
                          PlayerSide priorityHolder, List<CharacterCard> ownRoster, List<CharacterCard> ownRemaining,
                          List<SourceDefinition> ownUnusedMagic, List<HistoryEntry> ownHistory,
                          String previousEventId, List<RevealedDuel> revealed) {
    public CpuSetState {
        Objects.requireNonNull(seat, "seat");
        Objects.requireNonNull(priorityHolder, "priorityHolder");
        ownRoster = List.copyOf(ownRoster);
        ownRemaining = List.copyOf(ownRemaining);
        ownUnusedMagic = List.copyOf(ownUnusedMagic);
        ownHistory = List.copyOf(ownHistory);
        revealed = List.copyOf(revealed);
        if (ownRemaining.isEmpty()) {
            throw new IllegalArgumentException("the CPU must have a remaining fighter");
        }
        if (duelNumber < 1) {
            throw new IllegalArgumentException("duel numbers start at 1");
        }
    }

    List<String> ownRosterFactions() {
        return ownRoster.stream().map(CharacterCard::faction).toList();
    }

    /** The opponent's revealed duels of this set, oldest first. */
    List<RevealedDuel> revealedThisSet() {
        return revealed.stream().filter(d -> d.setNumber() == setNumber).toList();
    }

    /** The opponent's history of this set, as public as the reveal that produced it. */
    List<HistoryEntry> opponentHistory() {
        return revealedThisSet().stream().map(d -> new HistoryEntry(d.opponentFighter().faction(),
                d.opponentFinalStance(), d.opponentWon() ? DuelResult.WON : DuelResult.LOST)).toList();
    }

    int opponentMagicUsedThisSet() {
        return (int) revealedThisSet().stream().filter(d -> d.opponentMagicId() != null).count();
    }

    int opponentRemainingCount() {
        return 5 - revealedThisSet().size();
    }

    boolean ownPriority() {
        return priorityHolder == seat;
    }
}
