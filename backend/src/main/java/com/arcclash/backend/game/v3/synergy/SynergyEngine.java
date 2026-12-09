package com.arcclash.backend.game.v3.synergy;

import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SynergyShape;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.TreeMap;

/**
 * The synergy rules of the expansion (specification 9 and 10): which synergy sources apply to one
 * side's committed fighter in one duel. Pure and deterministic; it reads only that side's own data —
 * its drafted roster, its own history of the current set and the committed fighter — and never the
 * opponent's. The selected sources are resolved by {@code DuelEngineV3} like every other source, so
 * conditions, suppression, amplification, protection and the log work for synergies as for any
 * source; nothing of a duel's resolution is computed here.
 *
 * <ul>
 *     <li><b>Faction tier:</b> tier I with exactly two drafted fighters of the committed fighter's
 *     faction, tier II with three or four, tier III with five; only that one tier; consumed fighters
 *     count.</li>
 *     <li><b>Partnership:</b> when the roster holds at least two fighters of each of two partner
 *     factions, the committed fighter's side of that partnership, if it belongs to one of them. Five
 *     drafted fighters can hold two or more of at most two factions, so at most one partnership
 *     qualifies.</li>
 *     <li><b>Battle order:</b> the chain of the own fighters of the two previous duels of the set and
 *     the current one, if one is authored; it replaces the pair of its last two factions. Otherwise
 *     the pair of the previous own fighter and the current one. Results do not matter.</li>
 * </ul>
 */
public final class SynergyEngine {

    /** Fighters drafted per set (LOCKED). */
    public static final int ROSTER_SIZE = 5;
    /** A set has at most five duels, so a side has at most four earlier duels in it. */
    public static final int MAXIMUM_HISTORY = 4;

    private SynergyEngine() {
    }

    /**
     * Selects the synergies for a committed fighter.
     *
     * @param rosterFactions the factions of the side's drafted fighters, consumed ones included
     * @param history        the side's own resolved duels of the current set, oldest first
     * @param fighterFaction the committed fighter's faction (one of the roster)
     */
    public static SynergySelection select(SynergyCatalog catalog, List<String> rosterFactions,
                                          List<HistoryEntry> history, String fighterFaction) {
        Objects.requireNonNull(catalog, "catalog");
        Objects.requireNonNull(fighterFaction, "fighterFaction");
        if (rosterFactions.size() > ROSTER_SIZE) {
            throw new IllegalArgumentException("a drafted roster has at most " + ROSTER_SIZE + " fighters");
        }
        if (!rosterFactions.contains(fighterFaction)) {
            throw new IllegalArgumentException("the committed fighter belongs to the drafted roster");
        }
        if (history.size() > MAXIMUM_HISTORY) {
            throw new IllegalArgumentException("a set has at most " + MAXIMUM_HISTORY + " earlier duels");
        }
        Map<String, Integer> counts = counts(rosterFactions);

        Optional<ShapedSynergy> tier = SynergyShape.Tier.forCount(counts.get(fighterFaction))
                .flatMap(reached -> catalog.tier(fighterFaction, reached));

        List<String> twoOrMore = new ArrayList<>();
        counts.forEach((faction, count) -> {
            if (count >= 2) {
                twoOrMore.add(faction);
            }
        });
        Optional<ShapedSynergy> partnership = Optional.empty();
        if (twoOrMore.size() == 2 && twoOrMore.contains(fighterFaction)) {
            partnership = catalog.partnership(twoOrMore.get(0), twoOrMore.get(1), fighterFaction);
        }

        Optional<ShapedSynergy> battleOrder = Optional.empty();
        Optional<ShapedSynergy> replaced = Optional.empty();
        int played = history.size();
        if (played >= 1) {
            String previous = history.get(played - 1).fighterFaction();
            Optional<ShapedSynergy> pair = catalog.pair(previous, fighterFaction);
            Optional<ShapedSynergy> chain = played >= 2
                    ? catalog.chain(history.get(played - 2).fighterFaction(), previous, fighterFaction)
                    : Optional.empty();
            if (chain.isPresent()) {
                battleOrder = chain;
                replaced = pair;
            } else {
                battleOrder = pair;
            }
        }
        return new SynergySelection(tier, partnership, battleOrder, replaced);
    }

    /** Selects the synergies for a side whose roster, history and fighter are already set up. */
    public static SynergySelection select(SynergyCatalog catalog, SideSetup side) {
        return select(catalog, side.rosterFactions(), side.history(), side.fighter().faction());
    }

    /** The side with its selected synergy sources (replacing any it had). */
    public static SideSetup withSynergies(SynergyCatalog catalog, SideSetup side) {
        SynergySelection selection = select(catalog, side);
        return new SideSetup(side.fighter(), side.stance(), side.magic(), selection.sources(), side.rosterFactions(),
                side.history(), side.wins());
    }

    /** How many drafted fighters each faction has, by faction name. */
    static Map<String, Integer> counts(List<String> rosterFactions) {
        Map<String, Integer> counts = new TreeMap<>();
        rosterFactions.forEach(faction -> counts.merge(Objects.requireNonNull(faction, "faction"), 1, Integer::sum));
        return counts;
    }
}
