package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.model.SourceDefinition;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * The contract-v3 CPU ladder (expansion specification 12): one difficulty and one personality,
 * pinned by its {@link LadderStrategyId}. Difficulty is how it reasons; the personality tilts the
 * same scoring. All randomness comes from the injected {@link RandomSource}, all search is bounded by
 * a fixed {@link Budget}, and every commitment passes the server's own legality checks; a commitment
 * that would not (never expected) is replaced by Easy's choice, the deterministic fallback.
 */
public final class LadderCpu implements CpuPlayer {

    private final LadderStrategyId id;
    private final Budget budget;

    public LadderCpu(LadderStrategyId id) {
        this(id, Budget.STANDARD);
    }

    LadderCpu(LadderStrategyId id, Budget budget) {
        this.id = Objects.requireNonNull(id, "id");
        this.budget = Objects.requireNonNull(budget, "budget");
    }

    /** The ladder player for a pinned id, if it names one. */
    public static Optional<CpuPlayer> forId(String strategyId) {
        return LadderStrategyId.parse(strategyId).map(LadderCpu::new);
    }

    @Override
    public String id() {
        return id.id();
    }

    public CpuDifficulty difficulty() {
        return id.difficulty();
    }

    public CpuPersonality personality() {
        return id.personality();
    }

    private PersonalityProfile profile(List<RevealedDuel> revealed) {
        PersonalityProfile profile = id.personality().profile();
        return id.personality() == CpuPersonality.ADAPTIVE
                ? profile.adaptedTo(OpponentTendencies.from(revealed)) : profile;
    }

    @Override
    public CharacterCard draftPick(CpuDraftView view, RandomSource random) {
        CharacterCard pick = DraftPlanner.pick(id.difficulty(), view, profile(view.revealed()), random);
        return view.offer().contains(pick) ? pick : view.offer().get(0);
    }

    @Override
    public List<SourceDefinition> selectMagic(CpuMagicView view, RandomSource random) {
        List<SourceDefinition> chosen = MagicPlanner.select(id.difficulty(), view, profile(view.revealed()),
                new DuelEvaluator(view.knowledge()), random);
        if (chosen.size() == 2 && !chosen.get(0).equals(chosen.get(1)) && view.ownDeckMagic().containsAll(chosen)) {
            return chosen;
        }
        return List.of(view.ownDeckMagic().get(0), view.ownDeckMagic().get(1));
    }

    @Override
    public SourceDefinition chooseEvent(CpuEventView view, RandomSource random) {
        SourceDefinition event = EventPlanner.choose(id.difficulty(), view, profile(view.state().revealed()),
                new DuelEvaluator(view.knowledge()), budget, random);
        return view.offered().contains(event) ? event : view.offered().get(0);
    }

    @Override
    public CpuCommitment commit(CpuDuelView view, RandomSource random) {
        PersonalityProfile profile = profile(view.state().revealed());
        DuelEvaluator evaluator = new DuelEvaluator(view.knowledge());
        CpuCommitment commitment = switch (id.difficulty()) {
            case BEGINNER -> DuelPlanner.beginner(view, profile, random);
            case EASY -> DuelPlanner.easy(view, profile, evaluator, random);
            case NORMAL -> DuelPlanner.normal(view, profile, evaluator, budget, random);
            case HARD -> DuelPlanner.hard(view, profile, evaluator, budget, random);
            case EXPERT -> Lookahead.expert(view, profile, evaluator, budget, random);
        };
        if (ActionSpace.isLegal(view, commitment)) {
            return commitment;
        }
        return DuelPlanner.easy(view, PersonalityProfile.BALANCED, evaluator, random);
    }
}
