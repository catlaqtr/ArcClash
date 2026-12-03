package com.arcclash.backend.simulation;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.cpu.CpuDraftContext;
import com.arcclash.backend.game.cpu.CpuDuelContext;
import com.arcclash.backend.game.cpu.CpuDuelDecision;
import com.arcclash.backend.game.cpu.CpuEventContext;
import com.arcclash.backend.game.cpu.CpuMagicContext;
import com.arcclash.backend.game.cpu.CpuStrategy;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.random.RandomSource;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Simulation-only baseline: every decision is uniformly random among the legal options. Each
 * duel commits no magic or one available card with equal probability. Never offered to real
 * matches.
 */
final class RandomLegalStrategy implements CpuStrategy {
    static final String ID = "random-legal";

    private final RandomSource random;

    RandomLegalStrategy(RandomSource random) {
        this.random = Objects.requireNonNull(random, "random");
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public CharacterDefinition chooseDraftPick(CpuDraftContext context) {
        return pick(context.offer());
    }

    @Override
    public List<MagicCardDefinition> chooseMagic(CpuMagicContext context) {
        List<MagicCardDefinition> remaining = new ArrayList<>(context.magicDeck());
        MagicCardDefinition first = remaining.remove(random.nextInt(remaining.size()));
        MagicCardDefinition second = remaining.remove(random.nextInt(remaining.size()));
        return List.of(first, second);
    }

    @Override
    public BattlefieldEventDefinition chooseEvent(CpuEventContext context) {
        return pick(context.options());
    }

    @Override
    public CpuDuelDecision chooseDuel(CpuDuelContext context) {
        CharacterDefinition fighter = pick(context.ownAvailableFighters());
        Stance stance = Stance.values()[random.nextInt(Stance.values().length)];
        List<MagicCardDefinition> magic = context.ownAvailableMagic();
        int choice = random.nextInt(magic.size() + 1);
        return new CpuDuelDecision(fighter, stance, choice == magic.size() ? null : magic.get(choice));
    }

    private <T> T pick(List<T> options) {
        return options.get(random.nextInt(options.size()));
    }
}
