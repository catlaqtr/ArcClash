package com.arcclash.backend.content;

import com.arcclash.backend.content.ContentView.BattleOrderSynergyView;
import com.arcclash.backend.content.ContentView.CardView;
import com.arcclash.backend.content.ContentView.CharacterView;
import com.arcclash.backend.content.ContentView.CounterView;
import com.arcclash.backend.content.ContentView.EffectKind;
import com.arcclash.backend.content.ContentView.EffectTargetView;
import com.arcclash.backend.content.ContentView.EffectView;
import com.arcclash.backend.content.ContentView.RosterSynergyView;
import com.arcclash.backend.content.ContentView.TierView;
import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.effect.EffectTarget;
import com.arcclash.backend.game.effect.PrintedEffect;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.event.EventEffect;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.ruleset.StarterContent;
import com.arcclash.backend.game.synergy.BattleOrderSynergy;
import com.arcclash.backend.game.synergy.RosterSynergy;

import java.util.Arrays;
import java.util.List;

/**
 * Converts immutable content definitions into their public view. Only reads definitions; the
 * result is the same for the same content.
 */
public final class ContentViews {

    private ContentViews() {
    }

    public static ContentView of(StarterContent content) {
        List<CharacterDefinition> characters = content.deck().characters();
        return new ContentView(
                content.ruleset().version(),
                characters.stream().flatMap(c -> c.getFactions().stream()).distinct().sorted().toList(),
                characters.stream().map(ContentViews::character).toList(),
                content.deck().magic().stream().map(ContentViews::magic).toList(),
                content.ruleset().events().stream().map(ContentViews::event).toList(),
                content.ruleset().synergies().rosterSynergies().stream().map(ContentViews::rosterSynergy).toList(),
                content.ruleset().synergies().battleOrderSynergies().stream().map(ContentViews::battleOrder).toList(),
                Arrays.stream(Stance.values()).map(ContentViews::counter).toList(),
                content.ruleset().duelRules().counterBonus());
    }

    static CharacterView character(CharacterDefinition character) {
        return new CharacterView(character.getId(), character.getName(),
                character.getFactions().stream().sorted().toList(), character.getStats().getAttack(),
                character.getStats().getDefense(), character.getStats().getSpeed());
    }

    static CardView magic(MagicCardDefinition card) {
        return new CardView(card.getId(), card.getName(), card.getDescription(), effects(card.getEffects()));
    }

    static CardView event(BattlefieldEventDefinition event) {
        return new CardView(event.getId(), event.getName(), event.getDescription(),
                event.getEffects().stream().map(ContentViews::eventEffect).toList());
    }

    static RosterSynergyView rosterSynergy(RosterSynergy synergy) {
        return new RosterSynergyView(synergy.id(), synergy.faction(),
                synergy.tiers().stream().map(ContentViews::tier).toList());
    }

    public static TierView tier(RosterSynergy.Tier tier) {
        return new TierView(tier.minimumCount(), tier.name(), effects(tier.effects()));
    }

    public static BattleOrderSynergyView battleOrder(BattleOrderSynergy synergy) {
        return new BattleOrderSynergyView(synergy.id(), synergy.name(), synergy.fromFaction(), synergy.toFaction(),
                effects(synergy.effects()));
    }

    static CounterView counter(Stance stance) {
        Stance beats = Arrays.stream(Stance.values()).filter(stance::counters).findFirst()
                .orElseThrow(() -> new IllegalStateException("every stance counters exactly one other"));
        return new CounterView(stance, beats);
    }

    public static List<EffectView> effects(List<PrintedEffect> effects) {
        return effects.stream().map(ContentViews::printedEffect).toList();
    }

    static EffectView printedEffect(PrintedEffect effect) {
        return switch (effect) {
            case PrintedEffect.StatChange change ->
                    new EffectView(EffectKind.STAT_CHANGE, target(change.target()), null, change.stat(), change.amount(),
                            null, null, null);
            case PrintedEffect.PowerChange change ->
                    new EffectView(EffectKind.POWER_CHANGE, target(change.target()), null, null, change.amount(),
                            null, null, null);
            case PrintedEffect.Swap swap ->
                    new EffectView(EffectKind.SWAP, target(swap.target()), null, null, null, swap.first(), swap.second(),
                            null);
            case PrintedEffect.Shield ignored ->
                    new EffectView(EffectKind.SHIELD, EffectTargetView.SELF, null, null, null, null, null, null);
            case PrintedEffect.ForceStance force ->
                    new EffectView(EffectKind.FORCE_STANCE, target(force.target()), null, null, null, null, null,
                            force.stance());
            case PrintedEffect.RandomizeStance randomize ->
                    new EffectView(EffectKind.RANDOMIZE_STANCE, target(randomize.target()), null, null, null, null, null,
                            null);
            case PrintedEffect.CancelCounterBonus cancel ->
                    new EffectView(EffectKind.CANCEL_COUNTER_BONUS, target(cancel.target()), null, null, null, null,
                            null, null);
        };
    }

    static EffectView eventEffect(EventEffect effect) {
        return switch (effect) {
            case EventEffect.AllFighters all ->
                    new EffectView(EffectKind.STAT_CHANGE, EffectTargetView.ALL_FIGHTERS, null, all.stat(), all.amount(),
                            null, null, null);
            case EventEffect.FactionFighters faction ->
                    new EffectView(EffectKind.STAT_CHANGE, EffectTargetView.FACTION_FIGHTERS, faction.faction(),
                            faction.stat(), faction.amount(), null, null, null);
            case EventEffect.SwapAllFighters swap ->
                    new EffectView(EffectKind.SWAP, EffectTargetView.ALL_FIGHTERS, null, null, null, swap.first(),
                            swap.second(), null);
        };
    }

    private static EffectTargetView target(EffectTarget target) {
        return switch (target) {
            case SELF -> EffectTargetView.SELF;
            case OPPONENT -> EffectTargetView.OPPONENT;
        };
    }
}
