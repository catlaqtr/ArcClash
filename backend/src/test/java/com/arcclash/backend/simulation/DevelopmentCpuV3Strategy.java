package com.arcclash.backend.simulation;

import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.cpu.DevelopmentCpu;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;

import java.util.List;

/**
 * The E4 development CPU ({@code dev-basic-v3}, unchanged) as a harness strategy, so the E7 ladder is
 * measured against the CPU development matches had before it. Each call wraps the seat's injected
 * random source, as {@code CpuTurns} wraps the match's.
 */
final class DevelopmentCpuV3Strategy implements V3Strategy {
    static final DevelopmentCpuV3Strategy INSTANCE = new DevelopmentCpuV3Strategy();

    @Override
    public String id() {
        return DevelopmentCpu.ID;
    }

    @Override
    public CharacterCard draftPick(List<CharacterCard> offer, List<CharacterCard> ownRosterSoFar, ContentRuleset ruleset,
                                   SynergyCatalog catalog, RandomSource random) {
        return new DevelopmentCpu(random).draftPick(offer);
    }

    @Override
    public List<SourceDefinition> selectMagic(List<SourceDefinition> deckMagic, List<CharacterCard> ownRoster,
                                              RandomSource random) {
        List<String> ids = new DevelopmentCpu(random).magic(deckMagic, ownRoster);
        return ids.stream().map(id -> deckMagic.stream().filter(m -> m.id().equals(id)).findFirst().orElseThrow())
                .toList();
    }

    @Override
    public Commitment commit(SeatView view, RandomSource random) {
        DevelopmentCpu.Decision decision = new DevelopmentCpu(random).duel(view.event(), view.ownRemaining(),
                view.ownUnusedMagic());
        CharacterCard fighter = view.ownRemaining().stream().filter(c -> c.id().equals(decision.fighterId()))
                .findFirst().orElseThrow();
        SourceDefinition magic = decision.magicId() == null ? null : view.ownUnusedMagic().stream()
                .filter(m -> m.id().equals(decision.magicId())).findFirst().orElseThrow();
        return new Commitment(fighter, decision.stance(), magic);
    }

    @Override
    public SourceDefinition chooseEvent(List<SourceDefinition> offered, SeatView view, RandomSource random) {
        String id = new DevelopmentCpu(random).chooseEvent(offered.stream().map(SourceDefinition::id).toList());
        return offered.stream().filter(e -> e.id().equals(id)).findFirst().orElseThrow();
    }
}
