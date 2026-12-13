package com.arcclash.backend.ruleset.development;

import com.arcclash.backend.content.data.ContentDocuments;
import com.arcclash.backend.content.data.ContentFormatException;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.content.ContentValidator;
import com.arcclash.backend.game.v3.content.ValidationReport;
import com.arcclash.backend.ruleset.RulesetPublication;
import com.arcclash.backend.ruleset.RulesetRejectedException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * One local development ruleset (expansion specification 13.5): a wave in progress, its ready-made
 * deck and the content hash that every match created from it pins.
 *
 * @param id          the ruleset version ({@code dev-*}); identifies the pack
 * @param contentHash SHA-256 of the canonical ruleset content
 * @param cpuDecks    E7: the pack's CPU decks ({@code cpu-decks.json} beside the ruleset), empty if it
 *                    has none; they are not part of the ruleset and do not change its hash
 */
public record DevelopmentPack(String id, String label, String description, ContentRuleset ruleset, String contentHash,
                              ContentDeck deck, ValidationReport report, List<CpuDeck> cpuDecks) {

    private static final ObjectMapper MAPPER = JsonMapper.builder().build();

    public DevelopmentPack {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(label, "label");
        Objects.requireNonNull(description, "description");
        Objects.requireNonNull(ruleset, "ruleset");
        Objects.requireNonNull(contentHash, "contentHash");
        Objects.requireNonNull(deck, "deck");
        Objects.requireNonNull(report, "report");
        cpuDecks = List.copyOf(cpuDecks);
    }

    /** A pack with CPU decks read from its {@code cpu-decks.json} ({@link CpuDeck#readAll}). */
    public static DevelopmentPack read(String rulesetJson, String packJson, String cpuDecksJson) {
        DevelopmentPack pack = read(rulesetJson, packJson);
        return cpuDecksJson == null ? pack : new DevelopmentPack(pack.id(), pack.label(), pack.description(),
                pack.ruleset(), pack.contentHash(), pack.deck(), pack.report(),
                CpuDeck.readAll(pack.ruleset(), cpuDecksJson));
    }

    public java.util.Optional<CpuDeck> cpuDeck(String deckId) {
        return cpuDecks.stream().filter(d -> d.id().equals(deckId)).findFirst();
    }

    /**
     * Reads and checks a pack: the ruleset must be development content ({@code dev-*}) without
     * validation errors (gaps of a wave in progress are allowed), and the deck must be a valid deck of it.
     */
    public static DevelopmentPack read(String rulesetJson, String packJson) {
        ContentRuleset ruleset;
        try {
            ruleset = ContentDocuments.read(rulesetJson);
        } catch (ContentFormatException e) {
            throw new RulesetRejectedException("development ruleset is not valid content: " + e.getMessage());
        }
        RulesetPublication.DEVELOPMENT.check(ruleset);
        JsonNode pack;
        try {
            pack = MAPPER.readTree(packJson);
        } catch (RuntimeException e) {
            throw new RulesetRejectedException("pack.json of " + ruleset.version() + " is not JSON");
        }
        String label = text(pack, "label", ruleset.version());
        String description = text(pack, "description", ruleset.version());
        JsonNode deck = pack.get("deck");
        if (deck == null || !deck.isObject()) {
            throw new RulesetRejectedException("pack.json of " + ruleset.version() + " has no deck");
        }
        ContentDeck contentDeck = new ContentDeck(ids(deck, "characterIds", ruleset.version()),
                ids(deck, "magicIds", ruleset.version()));
        ValidationReport deckReport = ContentValidator.validateDeck(ruleset, contentDeck);
        if (!deckReport.isValid()) {
            throw new RulesetRejectedException("the ready-made deck of " + ruleset.version() + " has "
                    + deckReport.errors().size() + " validation error(s)");
        }
        return new DevelopmentPack(ruleset.version(), label, description, ruleset, ContentDocuments.hash(ruleset),
                contentDeck, ContentValidator.validate(ruleset), List.of());
    }

    private static String text(JsonNode node, String field, String version) {
        JsonNode value = node.get(field);
        if (value == null || !value.isString() || value.asString().isBlank()) {
            throw new RulesetRejectedException("pack.json of " + version + " needs a non-blank '" + field + "'");
        }
        return value.asString();
    }

    private static List<String> ids(JsonNode deck, String field, String version) {
        JsonNode values = deck.get(field);
        if (values == null || !values.isArray()) {
            throw new RulesetRejectedException("the deck of " + version + " needs an array '" + field + "'");
        }
        List<String> ids = new ArrayList<>();
        for (JsonNode value : values) {
            if (!value.isString()) {
                throw new RulesetRejectedException("the deck of " + version + " lists a non-text id");
            }
            ids.add(value.asString());
        }
        return ids;
    }
}
