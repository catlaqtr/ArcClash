package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.model.SourceDefinition;

import java.util.List;

/**
 * A contract-v3 CPU opponent of the ladder (expansion specification 12). Every decision receives a
 * view of the CPU's own private state and public or revealed information only, and the injected
 * {@link RandomSource}: the same view and the same draws give the same decision. Every decision is
 * legal for its view.
 */
public interface CpuPlayer {

    /** The pinned strategy id. */
    String id();

    /** One card of the offer. */
    CharacterCard draftPick(CpuDraftView view, RandomSource random);

    /** Exactly two distinct cards of the own magic deck. */
    List<SourceDefinition> selectMagic(CpuMagicView view, RandomSource random);

    /** One of the offered events. */
    SourceDefinition chooseEvent(CpuEventView view, RandomSource random);

    /** A legal commitment for the duel. */
    CpuCommitment commit(CpuDuelView view, RandomSource random);
}
