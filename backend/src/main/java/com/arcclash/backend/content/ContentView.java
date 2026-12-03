package com.arcclash.backend.content;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

/**
 * The public content new matches use ({@code GET /api/content/current}, owner decision B1): the
 * ruleset version, the starter deck, the event pool, the synergy tables and the stance counter
 * cycle. It is reference material only: a match always renders its own pinned content from its
 * match view, never from this resource.
 *
 * @param rulesetVersion       the ruleset new matches pin
 * @param factions             every faction in the starter deck, sorted
 * @param characters           the 21 starter characters, in deck order
 * @param magic                the 8 starter magic cards, in deck order
 * @param events               the battlefield event pool, in pool order
 * @param rosterSynergies      roster (faction) synergies with their tiers
 * @param battleOrderSynergies battle-order synergies
 * @param counterCycle         each stance and the stance it counters
 * @param counterBonus         Duel Power for a successful counter
 */
public record ContentView(
        String rulesetVersion,
        List<String> factions,
        List<CharacterView> characters,
        List<CardView> magic,
        List<CardView> events,
        List<RosterSynergyView> rosterSynergies,
        List<BattleOrderSynergyView> battleOrderSynergies,
        List<CounterView> counterCycle,
        int counterBonus
) {

    public record CharacterView(String id, String name, List<String> factions, int attack, int defense, int speed) {
    }

    /** A magic card or battlefield event: display text and its typed effects. */
    public record CardView(String id, String name, String description, List<EffectView> effects) {
    }

    /**
     * @param tiers in increasing order of {@code minimumCount}; only the highest tier reached applies
     */
    public record RosterSynergyView(String id, String faction, List<TierView> tiers) {
    }

    /**
     * @param minimumCount drafted fighters of the faction the tier needs
     * @param name         the tier name shown in duel logs (for example {@code Ninja Pack II})
     */
    public record TierView(int minimumCount, String name, List<EffectView> effects) {
    }

    /** Applies to your committed fighter of {@code toFaction} when your previous fighter was {@code fromFaction}. */
    public record BattleOrderSynergyView(String id, String name, String fromFaction, String toFaction,
                                         List<EffectView> effects) {
    }

    /** {@code stance} counters {@code beats}. */
    public record CounterView(Stance stance, Stance beats) {
    }

    /**
     * One printed effect, in a vocabulary shared by magic, events and synergies. Fields that do not
     * apply to the kind are omitted.
     *
     * @param kind    what the effect does
     * @param target  whose fighter it affects: {@code SELF} and {@code OPPONENT} are relative to the
     *                card's owner; events use {@code ALL_FIGHTERS} or {@code FACTION_FIGHTERS}
     * @param faction the faction of {@code FACTION_FIGHTERS}
     * @param stat    the stat of {@code STAT_CHANGE}
     * @param amount  the amount of {@code STAT_CHANGE} or {@code POWER_CHANGE}
     * @param first   the first stat of {@code SWAP}
     * @param second  the second stat of {@code SWAP}
     * @param stance  the stance of {@code FORCE_STANCE}
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record EffectView(EffectKind kind, EffectTargetView target, String faction, Stat stat, Integer amount,
                             Stat first, Stat second, Stance stance) {
    }

    public enum EffectKind {
        STAT_CHANGE, POWER_CHANGE, SWAP, SHIELD, FORCE_STANCE, RANDOMIZE_STANCE, CANCEL_COUNTER_BONUS
    }

    public enum EffectTargetView {
        SELF, OPPONENT, ALL_FIGHTERS, FACTION_FIGHTERS
    }
}
