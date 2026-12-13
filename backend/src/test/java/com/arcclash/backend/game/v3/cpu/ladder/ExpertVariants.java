package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.model.SourceDefinition;

import java.util.List;
import java.util.Map;

/**
 * Test-only Expert variants for the E7 refinement experiment ({@code ExpertRefinementExperiment}):
 * the same {@link LadderCpu} with a different fixed {@link Budget}, under its own label so both can
 * play in one simulation. {@code initial} is Expert as first submitted for review (2026-12-12);
 * {@code ME} is the candidate adopted as {@link Budget#STANDARD} after the final evaluation
 * (opponent magic and event focus, docs/expansion/cpu/expert-refinement.md).
 */
public final class ExpertVariants {
    private static final Budget INITIAL = new Budget(6, 10, 20, 12, 5, 16, 64, 0, 0.0);

    static final Map<String, Budget> VARIANTS = Map.ofEntries(
            Map.entry("initial", INITIAL),
            Map.entry("standard", Budget.STANDARD),
            Map.entry("M", new Budget(6, 10, 20, 12, 5, 16, 64, 2, 0.0)),
            Map.entry("ME", new Budget(6, 10, 20, 12, 5, 16, 64, 2, 0.15)),
            Map.entry("E", new Budget(6, 10, 20, 12, 5, 16, 64, 0, 0.15)),
            Map.entry("M3E3", new Budget(6, 10, 20, 12, 5, 16, 64, 3, 0.3)),
            Map.entry("ME3", new Budget(6, 10, 20, 12, 5, 16, 64, 2, 0.3)),
            Map.entry("M30E", new Budget(6, 10, 30, 12, 5, 16, 64, 2, 0.15)));

    private ExpertVariants() {
    }

    public static List<String> names() {
        return List.copyOf(VARIANTS.keySet());
    }

    /** The strategy under {@code budget}, reporting {@code label} as its id. */
    public static CpuPlayer of(LadderStrategyId id, String variant, String label) {
        Budget budget = VARIANTS.get(variant);
        if (budget == null) {
            throw new IllegalArgumentException("unknown variant " + variant);
        }
        LadderCpu cpu = new LadderCpu(id, budget);
        return new CpuPlayer() {
            @Override
            public String id() {
                return label;
            }

            @Override
            public CharacterCard draftPick(CpuDraftView view, RandomSource random) {
                return cpu.draftPick(view, random);
            }

            @Override
            public List<SourceDefinition> selectMagic(CpuMagicView view, RandomSource random) {
                return cpu.selectMagic(view, random);
            }

            @Override
            public SourceDefinition chooseEvent(CpuEventView view, RandomSource random) {
                return cpu.chooseEvent(view, random);
            }

            @Override
            public CpuCommitment commit(CpuDuelView view, RandomSource random) {
                return cpu.commit(view, random);
            }
        };
    }
}
