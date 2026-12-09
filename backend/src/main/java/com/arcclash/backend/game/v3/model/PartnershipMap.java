package com.arcclash.backend.game.v3.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * A set of factions and the unordered partnerships between them. {@link #EXPANSION_1} is the
 * approved partnership map of specification 9.3 (Q-7, 2026-12-06): twelve factions, 24
 * partnerships, four reciprocal partners per faction. The 48 directed cross-faction battle-order
 * pairs are these partnerships in both directions (specification 10).
 *
 * @param factions     the factions, sorted
 * @param partnerships every partnership as an alphabetically ordered pair, sorted
 */
public record PartnershipMap(List<String> factions, List<List<String>> partnerships) {

    /** The approved map of specification 9.3, in its numbering. */
    public static final PartnershipMap EXPANSION_1 = of(
            List.of("Ninja", "Pirate", "Knight", "Mage", "Samurai", "Demon", "Undead", "Beast", "Celestial", "Mech",
                    "Dragon", "Spirit"),
            "Ninja-Pirate", "Knight-Mage", "Ninja-Samurai", "Ninja-Spirit", "Ninja-Demon", "Pirate-Undead",
            "Pirate-Beast", "Pirate-Mech", "Knight-Celestial", "Knight-Samurai", "Knight-Dragon", "Mage-Spirit",
            "Mage-Mech", "Mage-Demon", "Samurai-Dragon", "Samurai-Celestial", "Demon-Undead", "Demon-Dragon",
            "Undead-Spirit", "Undead-Mech", "Beast-Dragon", "Beast-Celestial", "Beast-Mech", "Celestial-Spirit");

    /** Partners per faction in a complete map (9.2). */
    public static final int PARTNERS_PER_FACTION = 4;

    public PartnershipMap {
        factions = List.copyOf(new TreeSet<>(factions));
        Set<List<String>> pairs = new TreeSet<>(PartnershipMap::compare);
        for (List<String> pair : partnerships) {
            if (pair.size() != 2 || pair.get(0).equals(pair.get(1))) {
                throw new IllegalArgumentException("a partnership joins two different factions: " + pair);
            }
            List<String> ordered = pair.get(0).compareTo(pair.get(1)) < 0 ? List.of(pair.get(0), pair.get(1))
                    : List.of(pair.get(1), pair.get(0));
            if (!factions.containsAll(ordered)) {
                throw new IllegalArgumentException("a partnership names an unknown faction: " + pair);
            }
            if (!pairs.add(ordered)) {
                throw new IllegalArgumentException("partnership listed twice: " + pair);
            }
        }
        partnerships = List.copyOf(pairs);
    }

    /** A map from {@code "A-B"} entries. */
    public static PartnershipMap of(List<String> factions, String... partnerships) {
        List<List<String>> pairs = new ArrayList<>();
        for (String entry : partnerships) {
            String[] parts = entry.split("-");
            pairs.add(List.of(parts[0], parts[1]));
        }
        return new PartnershipMap(factions, pairs);
    }

    public boolean arePartners(String a, String b) {
        return !a.equals(b) && partnerships.contains(a.compareTo(b) < 0 ? List.of(a, b) : List.of(b, a));
    }

    /** The partners of a faction, sorted. */
    public List<String> partnersOf(String faction) {
        Objects.requireNonNull(faction, "faction");
        List<String> partners = new ArrayList<>();
        for (List<String> pair : partnerships) {
            if (pair.get(0).equals(faction)) {
                partners.add(pair.get(1));
            } else if (pair.get(1).equals(faction)) {
                partners.add(pair.get(0));
            }
        }
        Collections.sort(partners);
        return List.copyOf(partners);
    }

    /** The number of partners of every faction. */
    public Map<String, Integer> partnerCounts() {
        Map<String, Integer> counts = new TreeMap<>();
        factions.forEach(faction -> counts.put(faction, partnersOf(faction).size()));
        return counts;
    }

    private static int compare(List<String> a, List<String> b) {
        int first = a.get(0).compareTo(b.get(0));
        return first != 0 ? first : a.get(1).compareTo(b.get(1));
    }
}
