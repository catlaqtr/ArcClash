package com.arcclash.backend.match.service;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.match.error.MatchDataCorruptionException;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * The pinned content of a contract-v3 match: the verified ruleset document (by content hash), its
 * synergy catalog and both participants' format-3 decks.
 */
public record ExpansionContent(String contentHash, ContentRuleset ruleset, SynergyCatalog synergies,
                               Map<PlayerSide, ContentDeck> decks) {

    public ExpansionContent {
        decks = new EnumMap<>(decks);
    }

    public ContentDeck deck(PlayerSide side) {
        return decks.get(side);
    }

    public CharacterCard character(String id) {
        return ruleset.character(id).orElseThrow(() -> new MatchDataCorruptionException("unknown character " + id));
    }

    public SourceDefinition magic(String id) {
        return ruleset.magicCard(id).orElseThrow(() -> new MatchDataCorruptionException("unknown magic card " + id));
    }

    public SourceDefinition event(String id) {
        return ruleset.event(id).orElseThrow(() -> new MatchDataCorruptionException("unknown event " + id));
    }

    public List<String> eventIds() {
        return ruleset.events().stream().map(SourceDefinition::id).toList();
    }
}
