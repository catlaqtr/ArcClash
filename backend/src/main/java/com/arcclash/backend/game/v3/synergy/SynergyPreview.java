package com.arcclash.backend.game.v3.synergy;

import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SynergyShape;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * A player's own synergy preview (specification 9.4 and 10): the roster synergies their drafted
 * roster reaches, and for each of their remaining fighters what it would get if committed in the next
 * duel. It is built only from the owner's own roster, own history and own remaining fighters, and is
 * meant only for the owner's view; the opponent learns a synergy only when it applies in a resolved
 * duel (C-5). Views use it from E4 on, when matches of contract v3 exist.
 *
 * @param rosterSynergies every faction tier and partnership side the roster reaches, by synergy id
 * @param nextDuel        per remaining own fighter id, the synergies it would get in the next duel
 */
public record SynergyPreview(List<ShapedSynergy> rosterSynergies, Map<String, SynergySelection> nextDuel) {

    public SynergyPreview {
        rosterSynergies = List.copyOf(rosterSynergies);
        nextDuel = java.util.Collections.unmodifiableMap(new LinkedHashMap<>(nextDuel));
    }

    /**
     * @param ownRoster    the owner's drafted fighters, consumed ones included
     * @param ownHistory   the owner's resolved duels of the current set, oldest first
     * @param ownRemaining the owner's fighters not yet played in this set
     */
    public static SynergyPreview forOwner(SynergyCatalog catalog, List<CharacterCard> ownRoster,
                                          List<HistoryEntry> ownHistory, List<CharacterCard> ownRemaining) {
        List<String> factions = ownRoster.stream().map(CharacterCard::faction).toList();
        if (!ownRoster.containsAll(ownRemaining)) {
            throw new IllegalArgumentException("remaining fighters belong to the owner's roster");
        }
        Map<String, Integer> counts = SynergyEngine.counts(factions);
        List<ShapedSynergy> roster = new ArrayList<>();
        counts.forEach((faction, count) -> SynergyShape.Tier.forCount(count)
                .flatMap(tier -> catalog.tier(faction, tier)).ifPresent(roster::add));
        List<String> twoOrMore = counts.entrySet().stream().filter(e -> e.getValue() >= 2).map(Map.Entry::getKey)
                .toList();
        if (twoOrMore.size() == 2) {
            for (String beneficiary : twoOrMore) {
                Optional<ShapedSynergy> side = catalog.partnership(twoOrMore.get(0), twoOrMore.get(1), beneficiary);
                side.ifPresent(roster::add);
            }
        }
        roster.sort(java.util.Comparator.comparing(ShapedSynergy::id));
        Map<String, SynergySelection> next = new LinkedHashMap<>();
        boolean setOver = ownHistory.size() >= SynergyEngine.MAXIMUM_HISTORY + 1;
        if (!setOver) {
            ownRemaining.stream().sorted(java.util.Comparator.comparing(CharacterCard::id)).forEach(fighter ->
                    next.put(fighter.id(), SynergyEngine.select(catalog, factions, ownHistory, fighter.faction())));
        }
        return new SynergyPreview(roster, next);
    }
}
