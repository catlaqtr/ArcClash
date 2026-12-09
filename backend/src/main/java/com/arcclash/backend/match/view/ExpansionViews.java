package com.arcclash.backend.match.view;

import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.content.RulesText;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SynergyShape;
import com.arcclash.backend.game.v3.synergy.ShapedSynergy;
import com.arcclash.backend.match.view.MatchView.AbilityView;
import com.arcclash.backend.match.view.MatchView.CardView;
import com.arcclash.backend.match.view.MatchView.EventView;
import com.arcclash.backend.match.view.MatchView.MagicCardView;
import com.arcclash.backend.match.view.MatchView.SynergyInfoView;

import java.util.List;

/** Views of contract-v3 content; every text is generated from the structure ({@link RulesText}). */
public final class ExpansionViews {
    private ExpansionViews() {
    }

    public static CardView card(CharacterCard card) {
        AbilityView ability = card.ability() == null ? null
                : new AbilityView(card.ability().name(), RulesText.of(card.ability()));
        return new CardView(card.id(), card.name(), List.of(card.faction()), card.stats().getAttack(),
                card.stats().getDefense(), card.stats().getSpeed(), ability);
    }

    public static MagicCardView magic(SourceDefinition magic) {
        return new MagicCardView(magic.id(), magic.name(), RulesText.of(magic), magic.faction(), magic.unsuppressible());
    }

    public static EventView event(SourceDefinition event) {
        return new EventView(event.id(), event.name(), RulesText.of(event));
    }

    public static SynergyInfoView synergy(ContentRuleset ruleset, ShapedSynergy synergy) {
        SynergyShape shape = synergy.shape();
        String tier = shape instanceof SynergyShape.FactionTier t ? t.tier().name() : null;
        String beneficiary = shape instanceof SynergyShape.Partnership p ? p.beneficiary() : null;
        return new SynergyInfoView(synergy.id(), synergy.source().name(), synergy.source().kind().name(), shape.type(),
                shape.factions(), tier, beneficiary, RulesText.of(ruleset, synergy.source()));
    }
}
