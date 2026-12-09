package com.arcclash.backend.game.v3.synergy;

import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SynergyShape;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * The synergies that apply to one side's committed fighter in one duel, with their provenance: at
 * most one faction tier, at most one partnership side and at most one battle-order synergy (a pair, or
 * a chain that replaced its pair). Whether their clauses hold, and whether a source is suppressed or
 * amplified, is decided by the v3 engine.
 *
 * @param tier         the faction tier of the fighter's faction, if the roster reaches one
 * @param partnership  the fighter's side of the roster's partnership, if any
 * @param battleOrder  the pair or chain the fighter completes, if any
 * @param replacedPair the pair a matching chain replaced (shown in explanations; it does not apply)
 */
public record SynergySelection(Optional<ShapedSynergy> tier, Optional<ShapedSynergy> partnership,
                               Optional<ShapedSynergy> battleOrder, Optional<ShapedSynergy> replacedPair) {

    public static final SynergySelection NONE = new SynergySelection(Optional.empty(), Optional.empty(),
            Optional.empty(), Optional.empty());

    public SynergySelection {
        Objects.requireNonNull(tier, "tier");
        Objects.requireNonNull(partnership, "partnership");
        Objects.requireNonNull(battleOrder, "battleOrder");
        Objects.requireNonNull(replacedPair, "replacedPair");
        if (replacedPair.isPresent() && battleOrder.map(s -> !(s.shape() instanceof SynergyShape.Chain)).orElse(true)) {
            throw new IllegalArgumentException("only a chain replaces a pair");
        }
    }

    /** The applying synergies: tier, partnership, battle order. */
    public List<ShapedSynergy> active() {
        return Stream.of(tier, partnership, battleOrder).flatMap(Optional::stream).toList();
    }

    /** The sources for {@link com.arcclash.backend.game.v3.engine.SideSetup#synergies()}. */
    public List<SourceDefinition> sources() {
        return active().stream().map(ShapedSynergy::source).toList();
    }

    public boolean chainApplies() {
        return battleOrder.map(s -> s.shape() instanceof SynergyShape.Chain).orElse(false);
    }
}
