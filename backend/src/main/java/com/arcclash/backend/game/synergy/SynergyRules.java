package com.arcclash.backend.game.synergy;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.EffectSource;
import com.arcclash.backend.game.effect.PrintedEffect;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * The roster and battle-order synergies of a ruleset. A match pins its ruleset, so the synergies
 * of a running match never change. Synergies only ever affect duels through the effects they give
 * the owner's committed fighter; the log names the synergy (and tier) that applied, never the
 * roster behind it.
 */
public record SynergyRules(List<RosterSynergy> rosterSynergies, List<BattleOrderSynergy> battleOrderSynergies) {

    /** No synergies (ruleset prototype-1). */
    public static final SynergyRules NONE = new SynergyRules(List.of(), List.of());

    public SynergyRules {
        rosterSynergies = List.copyOf(rosterSynergies);
        battleOrderSynergies = List.copyOf(battleOrderSynergies);
        if (rosterSynergies.stream().map(RosterSynergy::id).distinct().count() != rosterSynergies.size()
                || battleOrderSynergies.stream().map(BattleOrderSynergy::id).distinct().count()
                != battleOrderSynergies.size()) {
            throw new IllegalArgumentException("synergy ids must be unique");
        }
    }

    public boolean isEmpty() {
        return rosterSynergies.isEmpty() && battleOrderSynergies.isEmpty();
    }

    /**
     * The synergy effects for the owner's committed fighter in one duel.
     *
     * @param draftedRoster      all five fighters the owner drafted this set, including consumed ones
     * @param fighter            the committed fighter
     * @param previousOwnFighter the owner's fighter from the previous duel of this set, or {@code null}
     */
    public List<DuelEffect> effectsFor(PlayerSide owner, List<CharacterDefinition> draftedRoster,
                                       CharacterDefinition fighter, CharacterDefinition previousOwnFighter) {
        Objects.requireNonNull(owner, "owner");
        Objects.requireNonNull(draftedRoster, "draftedRoster");
        Objects.requireNonNull(fighter, "fighter");
        List<DuelEffect> effects = new ArrayList<>();
        rosterSynergies.stream().sorted(Comparator.comparing(RosterSynergy::id)).forEach(synergy -> {
            if (fighter.getFactions().contains(synergy.faction())) {
                synergy.highestTier(draftedRoster).ifPresent(tier -> add(effects,
                        EffectSource.rosterSynergy(synergy.id(), tier.name(), owner), tier.effects(), owner));
            }
        });
        battleOrderSynergies.stream().sorted(Comparator.comparing(BattleOrderSynergy::id)).forEach(synergy -> {
            if (synergy.appliesTo(previousOwnFighter, fighter)) {
                add(effects, EffectSource.battleOrderSynergy(synergy.id(), synergy.name(), owner), synergy.effects(),
                        owner);
            }
        });
        return List.copyOf(effects);
    }

    private static void add(List<DuelEffect> effects, EffectSource source, List<PrintedEffect> printed,
                            PlayerSide owner) {
        printed.forEach(effect -> effects.add(effect.toDuelEffect(source, owner)));
    }
}
