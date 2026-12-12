package com.arcclash.backend.game.v3.deck;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.content.ContentValidator;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SynergyShape;
import com.arcclash.backend.game.v3.synergy.ShapedSynergy;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.game.v3.synergy.SynergyEngine;
import com.arcclash.backend.game.v3.synergy.SynergySelection;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/**
 * What a deck of a contract-v3 ruleset can do (expansion specification 14): its composition and the
 * synergies a five-fighter roster drafted from it <em>could</em> reach. Nothing here is active: the
 * drafted roster and the order of play decide activation (specification 9 and 10), so every synergy
 * is reported as potential, with the condition the deck satisfies.
 *
 * <p>A synergy is potential when the real {@link SynergyEngine} selects it for some five-fighter
 * roster the deck can supply and some order of play: the analysis enumerates the roster's faction
 * compositions and asks the engine, so no selection rule (tier thresholds, the two-faction
 * partnership condition, pairs replaced by chains) is restated here. A deck with fewer than five
 * characters has no roster and so no potential synergy, and neither does a deck with more than
 * {@link ContentDeck#CHARACTERS} characters (invalid; this also bounds the work for any request).
 * Cards the ruleset does not know and repeated ids are left out here; the deck validation reports
 * them. Pure: no Spring, no state.
 */
public final class DeckAnalysis {

    private DeckAnalysis() {
    }

    /** The analysis of one deck; lists are in a fixed order (count, then id). */
    public record Result(int characterCount, int magicCount, List<FactionCount> factions, StatSummary stats,
                         List<CategoryCount> abilityCategories, List<PotentialTier> tiers,
                         List<PotentialPartnership> partnerships, List<PotentialPair> pairs,
                         List<PotentialChain> chains, List<MagicCompatibility> magic) {
    }

    public record FactionCount(String faction, int characters, int magic) {
    }

    /** Averages rounded to one decimal; {@code distribution} counts characters per printed value. */
    public record StatSummary(double averageAttack, double averageDefense, double averageSpeed, double averageTotal,
                              List<StatDistribution> distribution) {
    }

    /** @param stat {@code ATTACK}, {@code DEFENSE}, {@code SPEED} or {@code TOTAL} */
    public record StatDistribution(String stat, List<ValueCount> values) {
    }

    public record ValueCount(int value, int count) {
    }

    public record CategoryCount(String category, int count) {
    }

    /** A faction tier some roster from this deck reaches ({@code deckCount}: the faction's characters in the deck). */
    public record PotentialTier(String synergyId, String faction, String tier, int minimumCount, int maximumCount,
                                int deckCount) {
    }

    /** One side of a partnership some roster from this deck reaches. */
    public record PotentialPartnership(String synergyId, String first, String second, String beneficiary) {
    }

    /** A pair some roster from this deck can play in order: its from-faction, then its to-faction. */
    public record PotentialPair(String synergyId, String from, String to, boolean sameFaction) {
    }

    /** A chain some roster from this deck can play in order; it replaces the pair of its last two factions. */
    public record PotentialChain(String synergyId, String first, String second, String third) {
    }

    /**
     * @param faction            {@code null} for universal magic
     * @param eligibleCharacters characters in the deck that may use it (all for universal magic)
     * @param offeredChance      faction magic only: the chance that a set offers at least one of them
     *                           (specification 8.3), else {@code null}
     * @param status             {@code UNIVERSAL}, {@code USABLE}, {@code RARE} (one or two eligible
     *                           characters) or {@code UNUSABLE} (none)
     */
    public record MagicCompatibility(String magicId, String faction, int eligibleCharacters, Double offeredChance,
                                     String status) {
    }

    public static Result analyse(ContentRuleset ruleset, ContentDeck deck) {
        List<CharacterCard> characters = deck.characterIds().stream().distinct()
                .flatMap(id -> ruleset.character(id).stream()).toList();
        List<SourceDefinition> magic = deck.magicIds().stream().distinct()
                .flatMap(id -> ruleset.magicCard(id).stream()).toList();

        Map<String, Integer> counts = new TreeMap<>();
        characters.forEach(c -> counts.merge(c.faction(), 1, Integer::sum));
        Map<String, Integer> magicCounts = new TreeMap<>();
        magic.stream().filter(m -> m.faction() != null).forEach(m -> magicCounts.merge(m.faction(), 1, Integer::sum));

        SynergyCatalog catalog = SynergyCatalog.from(ruleset);
        // An oversized deck is invalid (the validation says so) and could only be drafted once trimmed:
        // it reports no potential synergy, which also bounds the work per request to a legal deck's.
        Reachable reachable = characters.size() > ContentDeck.CHARACTERS
                ? new Reachable(Set.of(), Set.of())
                : reachable(catalog, counts);
        return new Result(characters.size(), magic.size(), factions(counts, magicCounts), stats(characters),
                abilityCategories(characters), tiers(catalog, reachable, counts), partnerships(catalog, reachable),
                pairs(catalog, reachable), chains(catalog, reachable), magic(magic, counts));
    }

    private static List<FactionCount> factions(Map<String, Integer> characters, Map<String, Integer> magic) {
        Set<String> all = new LinkedHashSet<>(characters.keySet());
        all.addAll(magic.keySet());
        return all.stream().map(f -> new FactionCount(f, characters.getOrDefault(f, 0), magic.getOrDefault(f, 0)))
                .sorted(Comparator.comparingInt(FactionCount::characters).reversed()
                        .thenComparing(FactionCount::faction))
                .toList();
    }

    private static StatSummary stats(List<CharacterCard> characters) {
        List<StatDistribution> distribution = new ArrayList<>();
        for (Stat stat : List.of(Stat.ATTACK, Stat.DEFENSE, Stat.SPEED)) {
            distribution.add(distribution(stat.name(), characters.stream().map(c -> c.stats().get(stat)).toList()));
        }
        distribution.add(distribution("TOTAL", characters.stream().map(c -> c.stats().total()).toList()));
        return new StatSummary(average(characters, Stat.ATTACK), average(characters, Stat.DEFENSE),
                average(characters, Stat.SPEED),
                round(characters.stream().mapToInt(c -> c.stats().total()).average().orElse(0)), distribution);
    }

    private static StatDistribution distribution(String stat, List<Integer> values) {
        Map<Integer, Integer> byValue = new TreeMap<>();
        values.forEach(v -> byValue.merge(v, 1, Integer::sum));
        return new StatDistribution(stat, byValue.entrySet().stream()
                .map(e -> new ValueCount(e.getKey(), e.getValue())).toList());
    }

    private static double average(List<CharacterCard> characters, Stat stat) {
        return round(characters.stream().mapToInt(c -> c.stats().get(stat)).average().orElse(0));
    }

    private static double round(double value) {
        return Math.round(value * 10) / 10.0;
    }

    private static List<CategoryCount> abilityCategories(List<CharacterCard> characters) {
        Map<String, Integer> byCategory = new TreeMap<>();
        characters.stream().filter(c -> c.ability() != null)
                .forEach(c -> c.ability().tags().forEach(tag -> byCategory.merge(tag, 1, Integer::sum)));
        return byCategory.entrySet().stream().map(e -> new CategoryCount(e.getKey(), e.getValue()))
                .sorted(Comparator.comparingInt(CategoryCount::count).reversed()
                        .thenComparing(CategoryCount::category))
                .toList();
    }

    /**
     * Every synergy the real {@link SynergyEngine} selects for some five-fighter roster the deck can
     * supply, for some fighter of it and some order of play. Rosters are enumerated by their faction
     * composition (a few hundred at most), so no selection rule is repeated here.
     */
    private record Reachable(Set<String> rosterIds, Set<String> orderIds) {
    }

    private static Reachable reachable(SynergyCatalog catalog, Map<String, Integer> counts) {
        Set<String> rosterIds = new LinkedHashSet<>();
        Set<String> orderIds = new LinkedHashSet<>();
        List<String> factions = List.copyOf(counts.keySet());
        for (List<String> roster : rosters(factions, counts, 0, SynergyEngine.ROSTER_SIZE, new ArrayList<>())) {
            List<String> present = roster.stream().distinct().toList();
            for (String fighter : present) {
                SynergySelection selection = SynergyEngine.select(catalog, roster, List.of(), fighter);
                selection.tier().ifPresent(s -> rosterIds.add(s.id()));
                selection.partnership().ifPresent(s -> rosterIds.add(s.id()));
            }
            for (String first : present) {
                for (String second : present) {
                    if (!fits(roster, List.of(first, second))) {
                        continue;
                    }
                    SynergyEngine.select(catalog, roster, List.of(played(first)), second).battleOrder()
                            .ifPresent(s -> orderIds.add(s.id()));
                    for (String third : present) {
                        if (fits(roster, List.of(first, second, third))) {
                            SynergyEngine.select(catalog, roster, List.of(played(first), played(second)), third)
                                    .battleOrder().ifPresent(s -> orderIds.add(s.id()));
                        }
                    }
                }
            }
        }
        return new Reachable(rosterIds, orderIds);
    }

    /** Every faction composition of a full roster within the deck's counts, as faction lists. */
    private static List<List<String>> rosters(List<String> factions, Map<String, Integer> counts, int index,
                                              int remaining, List<String> chosen) {
        if (remaining == 0) {
            return List.of(List.copyOf(chosen));
        }
        if (index == factions.size()) {
            return List.of();
        }
        List<List<String>> result = new ArrayList<>();
        String faction = factions.get(index);
        int most = Math.min(remaining, counts.get(faction));
        for (int take = most; take >= 0; take--) {
            for (int i = 0; i < take; i++) {
                chosen.add(faction);
            }
            result.addAll(rosters(factions, counts, index + 1, remaining - take, chosen));
            for (int i = 0; i < take; i++) {
                chosen.removeLast();
            }
        }
        return result;
    }

    /** Whether the roster holds distinct fighters for these positions (a faction twice needs two of it). */
    private static boolean fits(List<String> roster, List<String> positions) {
        Map<String, Integer> needed = new LinkedHashMap<>();
        positions.forEach(f -> needed.merge(f, 1, Integer::sum));
        return needed.entrySet().stream()
                .allMatch(e -> roster.stream().filter(e.getKey()::equals).count() >= e.getValue());
    }

    /** An earlier own duel: only the fighter's faction matters to selection. */
    private static HistoryEntry played(String faction) {
        return new HistoryEntry(faction, Stance.ATTACK, DuelResult.WON);
    }

    private static List<PotentialTier> tiers(SynergyCatalog catalog, Reachable reachable,
                                             Map<String, Integer> counts) {
        List<PotentialTier> tiers = new ArrayList<>();
        for (ShapedSynergy synergy : catalog.synergies()) {
            if (synergy.shape() instanceof SynergyShape.FactionTier t && reachable.rosterIds().contains(synergy.id())) {
                tiers.add(new PotentialTier(synergy.id(), t.faction(), t.tier().name(), t.tier().minimumCount(),
                        t.tier().maximumCount(), counts.getOrDefault(t.faction(), 0)));
            }
        }
        tiers.sort(Comparator.comparing(PotentialTier::faction).thenComparing(PotentialTier::tier));
        return tiers;
    }

    private static List<PotentialPartnership> partnerships(SynergyCatalog catalog, Reachable reachable) {
        List<PotentialPartnership> sides = new ArrayList<>();
        for (ShapedSynergy synergy : catalog.synergies()) {
            if (synergy.shape() instanceof SynergyShape.Partnership p && reachable.rosterIds().contains(synergy.id())) {
                sides.add(new PotentialPartnership(synergy.id(), p.first(), p.second(), p.beneficiary()));
            }
        }
        sides.sort(Comparator.comparing(PotentialPartnership::first).thenComparing(PotentialPartnership::second)
                .thenComparing(PotentialPartnership::beneficiary));
        return sides;
    }

    private static List<PotentialPair> pairs(SynergyCatalog catalog, Reachable reachable) {
        List<PotentialPair> pairs = new ArrayList<>();
        for (ShapedSynergy synergy : catalog.synergies()) {
            if (synergy.shape() instanceof SynergyShape.Pair p && reachable.orderIds().contains(synergy.id())) {
                pairs.add(new PotentialPair(synergy.id(), p.from(), p.to(), p.sameFaction()));
            }
        }
        pairs.sort(Comparator.comparing(PotentialPair::from).thenComparing(PotentialPair::to));
        return pairs;
    }

    private static List<PotentialChain> chains(SynergyCatalog catalog, Reachable reachable) {
        List<PotentialChain> chains = new ArrayList<>();
        for (ShapedSynergy synergy : catalog.synergies()) {
            if (synergy.shape() instanceof SynergyShape.Chain c && reachable.orderIds().contains(synergy.id())) {
                chains.add(new PotentialChain(synergy.id(), c.first(), c.second(), c.third()));
            }
        }
        chains.sort(Comparator.comparing(PotentialChain::first).thenComparing(PotentialChain::second)
                .thenComparing(PotentialChain::third));
        return chains;
    }

    private static List<MagicCompatibility> magic(List<SourceDefinition> magic, Map<String, Integer> counts) {
        int characters = counts.values().stream().mapToInt(Integer::intValue).sum();
        return magic.stream().map(card -> {
            if (card.faction() == null) {
                return new MagicCompatibility(card.id(), null, characters, null, "UNIVERSAL");
            }
            int eligible = counts.getOrDefault(card.faction(), 0);
            String status = eligible == 0 ? "UNUSABLE" : eligible <= 2 ? "RARE" : "USABLE";
            double chance = eligible == 0 ? 0.0
                    : Math.round(ContentValidator.offeredChance(eligible, ContentDeck.CHARACTERS) * 1000) / 1000.0;
            return new MagicCompatibility(card.id(), card.faction(), eligible, chance, status);
        }).toList();
    }
}
