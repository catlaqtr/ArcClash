package com.arcclash.backend.ruleset;

import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.content.ContentValidator;
import com.arcclash.backend.game.v3.content.ValidationReport;
import com.arcclash.backend.game.v3.model.PartnershipMap;

/**
 * Whether a contract-v3 ruleset is stored as development content or as a published ruleset, and the
 * guard that keeps synthetic, incomplete or development content from ever being stored as published
 * (expansion specification 13.5, roadmap section 5).
 */
public enum RulesetPublication {
    /** A wave in progress: local only, version {@code dev-*}, development validation (gaps allowed). */
    DEVELOPMENT,
    /** A published expansion ruleset: version {@code expansion-*}, complete validation against the approved map. */
    PUBLISHED;

    public static final String DEVELOPMENT_PREFIX = "dev-";
    public static final String PUBLISHED_PREFIX = "expansion-";

    /** Refuses a ruleset that may not be stored this way; the message names the reason, not the content. */
    public void check(ContentRuleset ruleset) {
        String version = ruleset.version();
        ValidationReport report;
        if (this == DEVELOPMENT) {
            if (!version.startsWith(DEVELOPMENT_PREFIX)) {
                throw new RulesetRejectedException("a development ruleset version must start with '" + DEVELOPMENT_PREFIX + "'");
            }
            report = ContentValidator.validate(ruleset);
        } else {
            if (!version.startsWith(PUBLISHED_PREFIX)) {
                throw new RulesetRejectedException("a published ruleset version must start with '" + PUBLISHED_PREFIX + "'");
            }
            report = ContentValidator.validateComplete(ruleset, PartnershipMap.EXPANSION_1);
        }
        if (!report.isValid()) {
            throw new RulesetRejectedException(this + " ruleset " + version + " has " + report.errors().size()
                    + " validation error(s)");
        }
    }
}
