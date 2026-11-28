package com.arcclash.backend.game.cpu;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;

import java.util.List;

/**
 * Decision-making for a computer opponent. Implementations receive only the CPU's own private
 * state and public match information (see the context records); they never see the human
 * player's unrevealed fighter, stance, magic, draft offers or roster. Every decision must be
 * legal for the given context. Different difficulty levels are different implementations.
 */
public interface CpuStrategy {

    /** Stable identifier recorded on the CPU participant. */
    String id();

    CharacterDefinition chooseDraftPick(CpuDraftContext context);

    /** Exactly two distinct cards from the context's magic deck. */
    List<MagicCardDefinition> chooseMagic(CpuMagicContext context);

    BattlefieldEventDefinition chooseEvent(CpuEventContext context);

    CpuDuelDecision chooseDuel(CpuDuelContext context);
}
