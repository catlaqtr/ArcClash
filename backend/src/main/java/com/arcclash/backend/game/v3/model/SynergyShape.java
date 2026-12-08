package com.arcclash.backend.game.v3.model;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Where a synergy source belongs in the synergy structure of the expansion (specification 9 and 10):
 * which drafted roster or which order of played fighters makes the synergy rules select it. The
 * source itself (its clauses) says what it does; the shape only says when it is a candidate.
 */
public sealed interface SynergyShape {

    /** The source kind a synergy of this shape has. */
    SourceKind sourceKind();

    /** The name of the shape in the content format. */
    String type();

    /** Every faction the shape names, in its order. */
    List<String> factions();

    /**
     * A faction tier (9.1): the thresholds are rules, not content. Tier I needs exactly two drafted
     * fighters of the faction, tier II three or four, tier III five.
     */
    enum Tier {
        I(2, 2), II(3, 4), III(5, 5);

        private final int minimumCount;
        private final int maximumCount;

        Tier(int minimumCount, int maximumCount) {
            this.minimumCount = minimumCount;
            this.maximumCount = maximumCount;
        }

        public int minimumCount() {
            return minimumCount;
        }

        public int maximumCount() {
            return maximumCount;
        }

        /** The single tier a number of drafted fighters of one faction reaches, if any. */
        public static Optional<Tier> forCount(int count) {
            for (Tier tier : values()) {
                if (count >= tier.minimumCount && count <= tier.maximumCount) {
                    return Optional.of(tier);
                }
            }
            return Optional.empty();
        }
    }

    /** One tier of a faction's roster synergy. */
    record FactionTier(String faction, Tier tier) implements SynergyShape {
        public FactionTier {
            requireFaction(faction);
            Objects.requireNonNull(tier, "tier");
        }

        @Override
        public SourceKind sourceKind() {
            return SourceKind.ROSTER_SYNERGY;
        }

        @Override
        public String type() {
            return "FACTION_TIER";
        }

        @Override
        public List<String> factions() {
            return List.of(faction);
        }
    }

    /**
     * One side of a cross-faction partnership (9.2): active when the drafted roster holds at least two
     * fighters of each of the two factions; it gives its effects to a committed fighter of
     * {@code beneficiary}, one of the two. The factions are kept in alphabetical order.
     */
    record Partnership(String first, String second, String beneficiary) implements SynergyShape {
        public Partnership {
            requireFaction(first);
            requireFaction(second);
            requireFaction(beneficiary);
            if (first.equals(second)) {
                throw new IllegalArgumentException("a partnership joins two different factions");
            }
            if (first.compareTo(second) > 0) {
                String swap = first;
                first = second;
                second = swap;
            }
            if (!beneficiary.equals(first) && !beneficiary.equals(second)) {
                throw new IllegalArgumentException("the beneficiary of a partnership is one of its two factions");
            }
        }

        @Override
        public SourceKind sourceKind() {
            return SourceKind.ROSTER_SYNERGY;
        }

        @Override
        public String type() {
            return "PARTNERSHIP";
        }

        @Override
        public List<String> factions() {
            return List.of(first, second);
        }

        /** The partnership itself, independent of the side: {@code "first+second"}. */
        public String key() {
            return first + "+" + second;
        }

        public String partnerOf(String faction) {
            return faction.equals(first) ? second : first;
        }
    }

    /** A two-fighter battle-order synergy (10): the previous own fighter's faction, then the current one's. */
    record Pair(String from, String to) implements SynergyShape {
        public Pair {
            requireFaction(from);
            requireFaction(to);
        }

        @Override
        public SourceKind sourceKind() {
            return SourceKind.BATTLE_ORDER_SYNERGY;
        }

        @Override
        public String type() {
            return "PAIR";
        }

        @Override
        public List<String> factions() {
            return List.of(from, to);
        }

        public boolean sameFaction() {
            return from.equals(to);
        }
    }

    /**
     * A three-fighter chain (10, Q-8): the own fighters of the two previous duels of the set and of
     * the current duel, in this order. It replaces the pair of its last two factions.
     */
    record Chain(String first, String second, String third) implements SynergyShape {
        public Chain {
            requireFaction(first);
            requireFaction(second);
            requireFaction(third);
        }

        @Override
        public SourceKind sourceKind() {
            return SourceKind.BATTLE_ORDER_SYNERGY;
        }

        @Override
        public String type() {
            return "CHAIN";
        }

        @Override
        public List<String> factions() {
            return List.of(first, second, third);
        }

        /** The pair this chain replaces when it matches. */
        public Pair replacedPair() {
            return new Pair(second, third);
        }

        /** How many distinct factions the chain has: 1, 2 or 3 (all three patterns are allowed). */
        public int distinctFactions() {
            return (int) factions().stream().distinct().count();
        }
    }

    private static void requireFaction(String faction) {
        if (faction == null || faction.isBlank()) {
            throw new IllegalArgumentException("a synergy names non-blank factions");
        }
    }
}
