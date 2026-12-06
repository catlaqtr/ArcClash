package com.arcclash.backend.game.synergy;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.effect.PrintedEffect;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * A faction synergy of the five drafted fighters (design section 5.2, LOCKED concept; values
 * PROVISIONAL). The count includes fighters already consumed this set. Only the highest tier
 * reached applies; lower tiers never stack (decision D3). The tier's effects apply in a duel only
 * when the committed fighter belongs to the faction. A fighter with several factions counts once
 * for each of them.
 *
 * @param id      stable id
 * @param faction counted faction
 * @param tiers   tiers in strictly increasing order of their minimum count
 */
public record RosterSynergy(String id, String faction, List<Tier> tiers) {

    /**
     * @param minimumCount drafted fighters of the faction needed (1 to 5)
     * @param name         display name shown in the resolution log (names the tier, never the roster)
     * @param effects      effects for the owner's committed fighter, printed relative to the owner
     */
    public record Tier(int minimumCount, String name, List<PrintedEffect> effects) {
        public Tier {
            if (minimumCount < 1 || minimumCount > CharacterRoster.ROSTER_SIZE) {
                throw new IllegalArgumentException("tier minimum must be between 1 and " + CharacterRoster.ROSTER_SIZE);
            }
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("tier name must not be blank");
            }
            if (effects == null || effects.isEmpty() || effects.stream().anyMatch(Objects::isNull)) {
                throw new IllegalArgumentException("a tier needs at least one effect");
            }
            effects = List.copyOf(effects);
        }
    }

    public RosterSynergy {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("synergy id must not be blank");
        }
        if (faction == null || faction.isBlank()) {
            throw new IllegalArgumentException("synergy faction must not be blank");
        }
        if (tiers == null || tiers.isEmpty() || tiers.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("a synergy needs at least one tier");
        }
        for (int i = 1; i < tiers.size(); i++) {
            if (tiers.get(i).minimumCount() <= tiers.get(i - 1).minimumCount()) {
                throw new IllegalArgumentException("tiers must have strictly increasing minimum counts");
            }
        }
        tiers = List.copyOf(tiers);
    }

    /** How many fighters of the (possibly still incomplete) drafted roster belong to the faction. */
    public int count(List<CharacterDefinition> draftedRoster) {
        return (int) draftedRoster.stream().filter(c -> c.getFactions().contains(faction)).count();
    }

    /** The highest tier the drafted roster reaches, if any. */
    public Optional<Tier> highestTier(List<CharacterDefinition> draftedRoster) {
        int count = count(draftedRoster);
        Tier reached = null;
        for (Tier tier : tiers) {
            if (count >= tier.minimumCount()) {
                reached = tier;
            }
        }
        return Optional.ofNullable(reached);
    }

    /** The lowest tier the drafted roster does not reach yet, if any. */
    public Optional<Tier> nextTier(List<CharacterDefinition> draftedRoster) {
        int count = count(draftedRoster);
        return tiers.stream().filter(tier -> tier.minimumCount() > count).findFirst();
    }
}
