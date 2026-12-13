package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;

import java.util.Objects;

/**
 * The public collection of the match's pinned ruleset and its synergy rules. Every player can read
 * all of it; it says nothing about which cards an opponent owns, drafted or selected.
 */
public record PublicKnowledge(ContentRuleset ruleset, SynergyCatalog catalog) {
    public PublicKnowledge {
        Objects.requireNonNull(ruleset, "ruleset");
        Objects.requireNonNull(catalog, "catalog");
    }

    public static PublicKnowledge of(ContentRuleset ruleset) {
        return new PublicKnowledge(ruleset, SynergyCatalog.from(ruleset));
    }
}
