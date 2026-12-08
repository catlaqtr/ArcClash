package com.arcclash.backend.game.v3.synergy;

import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SynergyShape;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * The structured synergies of a ruleset, indexed for selection. Each place of the structure holds at
 * most one synergy (a tier of a faction, a side of a partnership, a pair, a chain), so selection never
 * depends on the order of the content; {@link com.arcclash.backend.game.v3.content.ContentValidator}
 * reports a second synergy for one place as an error before a catalog is built.
 */
public final class SynergyCatalog {

    /** No synergies. */
    public static final SynergyCatalog EMPTY = of(List.of());

    private final List<ShapedSynergy> synergies;
    private final Map<SynergyShape, ShapedSynergy> byPlace = new HashMap<>();

    private SynergyCatalog(List<ShapedSynergy> synergies) {
        this.synergies = synergies.stream().sorted(Comparator.comparing(ShapedSynergy::id)).toList();
        for (ShapedSynergy synergy : this.synergies) {
            ShapedSynergy first = byPlace.putIfAbsent(synergy.shape(), synergy);
            if (first != null) {
                throw new IllegalArgumentException("synergies " + first.id() + " and " + synergy.id()
                        + " have the same place: " + synergy.shape());
            }
        }
    }

    public static SynergyCatalog of(List<ShapedSynergy> synergies) {
        return new SynergyCatalog(List.copyOf(synergies));
    }

    /** The structured synergies of a ruleset; synergies without a shape are never selected. */
    public static SynergyCatalog from(ContentRuleset ruleset) {
        List<ShapedSynergy> shaped = new ArrayList<>();
        for (SourceDefinition synergy : ruleset.synergies()) {
            ruleset.shapeOf(synergy.id()).ifPresent(shape -> shaped.add(new ShapedSynergy(synergy, shape)));
        }
        return of(shaped);
    }

    /** Every structured synergy, by id. */
    public List<ShapedSynergy> synergies() {
        return synergies;
    }

    public Optional<ShapedSynergy> tier(String faction, SynergyShape.Tier tier) {
        return find(new SynergyShape.FactionTier(faction, tier));
    }

    public Optional<ShapedSynergy> partnership(String first, String second, String beneficiary) {
        return find(new SynergyShape.Partnership(first, second, beneficiary));
    }

    public Optional<ShapedSynergy> pair(String from, String to) {
        return find(new SynergyShape.Pair(from, to));
    }

    public Optional<ShapedSynergy> chain(String first, String second, String third) {
        return find(new SynergyShape.Chain(first, second, third));
    }

    private Optional<ShapedSynergy> find(SynergyShape place) {
        return Optional.ofNullable(byPlace.get(place));
    }
}
