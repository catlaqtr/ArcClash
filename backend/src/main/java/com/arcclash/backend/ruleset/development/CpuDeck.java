package com.arcclash.backend.ruleset.development;

import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.content.ContentValidator;
import com.arcclash.backend.game.v3.cpu.ladder.CpuPersonality;
import com.arcclash.backend.game.v3.model.PartnershipMap;
import com.arcclash.backend.ruleset.RulesetRejectedException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * An E7 CPU deck (expansion specification 12.6): a legal deck of a development pack built around one
 * approved partnership, with its description. Read from the pack's {@code cpu-decks.json}; a match
 * pins the chosen deck's card list as the CPU's deck snapshot, so editing this file never changes a
 * match that exists. Development content, subject to the owner's content approval.
 *
 * @param primaryFactions the partnership's two factions, which hold most of the deck
 * @param splashFaction   a third faction with a few cards, or {@code null}
 * @param intendedChain   the synergy id of the chain the deck is built around, or {@code null}
 */
public record CpuDeck(String id, String name, String archetype, List<String> primaryFactions, String splashFaction,
                      CpuPersonality suggestedPersonality, String theme, String strengths, String weaknesses,
                      String combinations, String intendedChain, ContentDeck deck) {

    /** At least this many of the 21 characters belong to the two primary factions. */
    public static final int MINIMUM_PRIMARY_CARDS = 16;

    private static final ObjectMapper MAPPER = JsonMapper.builder().build();

    public CpuDeck {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(archetype, "archetype");
        primaryFactions = List.copyOf(primaryFactions);
        Objects.requireNonNull(suggestedPersonality, "suggestedPersonality");
        Objects.requireNonNull(theme, "theme");
        Objects.requireNonNull(strengths, "strengths");
        Objects.requireNonNull(weaknesses, "weaknesses");
        Objects.requireNonNull(combinations, "combinations");
        Objects.requireNonNull(deck, "deck");
    }

    /**
     * Reads and checks the CPU decks of a pack. Every deck must be a valid deck of the ruleset
     * ({@link ContentValidator#validateDeck}: 21 unique characters, 8 unique magic cards), name an
     * approved partnership as its primary factions with at least {@value #MINIMUM_PRIMARY_CARDS} of its
     * characters, and have a unique id; ids are unique and the chain, if any, exists.
     */
    public static List<CpuDeck> readAll(ContentRuleset ruleset, String json) {
        JsonNode root;
        try {
            root = MAPPER.readTree(json);
        } catch (RuntimeException e) {
            throw new RulesetRejectedException("cpu-decks.json of " + ruleset.version() + " is not JSON");
        }
        JsonNode decks = root.get("decks");
        if (decks == null || !decks.isArray()) {
            throw new RulesetRejectedException("cpu-decks.json of " + ruleset.version() + " needs an array 'decks'");
        }
        List<CpuDeck> result = new ArrayList<>();
        Set<String> ids = new HashSet<>();
        for (JsonNode node : decks) {
            CpuDeck deck = read(ruleset, node);
            if (!ids.add(deck.id())) {
                throw new RulesetRejectedException("CPU deck " + deck.id() + " is defined twice");
            }
            result.add(deck);
        }
        return List.copyOf(result);
    }

    private static CpuDeck read(ContentRuleset ruleset, JsonNode node) {
        String id = text(node, "id");
        CpuDeck deck = new CpuDeck(id, text(node, "name"), text(node, "archetype"), strings(node, "primaryFactions", id),
                optional(node, "splashFaction"), CpuPersonality.fromId(text(node, "suggestedPersonality"))
                        .orElseThrow(() -> new RulesetRejectedException("CPU deck " + id + " suggests an unknown personality")),
                text(node, "theme"), text(node, "strengths"), text(node, "weaknesses"), text(node, "combinations"),
                optional(node, "intendedChain"),
                new ContentDeck(strings(node, "characterIds", id), strings(node, "magicIds", id)));
        if (!ContentValidator.validateDeck(ruleset, deck.deck()).isValid()) {
            throw new RulesetRejectedException("CPU deck " + id + " is not a valid deck of " + ruleset.version());
        }
        List<String> primary = deck.primaryFactions();
        if (primary.size() != 2 || !PartnershipMap.EXPANSION_1.arePartners(primary.get(0), primary.get(1))) {
            throw new RulesetRejectedException("CPU deck " + id + " must name an approved partnership");
        }
        long inPrimary = deck.deck().characterIds().stream().map(c -> ruleset.character(c).orElseThrow())
                .map(CharacterCard::faction).filter(primary::contains).count();
        if (inPrimary < MINIMUM_PRIMARY_CARDS) {
            throw new RulesetRejectedException("CPU deck " + id + " has too few cards of its primary factions");
        }
        if (deck.intendedChain() != null && ruleset.shapeOf(deck.intendedChain()).isEmpty()) {
            throw new RulesetRejectedException("CPU deck " + id + " names an unknown chain");
        }
        return deck;
    }

    private static String text(JsonNode node, String field) {
        JsonNode value = node.get(field);
        if (value == null || !value.isString() || value.asString().isBlank()) {
            throw new RulesetRejectedException("a CPU deck needs a non-blank '" + field + "'");
        }
        return value.asString();
    }

    private static String optional(JsonNode node, String field) {
        JsonNode value = node.get(field);
        return value == null || value.isNull() ? null : value.asString();
    }

    private static List<String> strings(JsonNode node, String field, String id) {
        JsonNode values = node.get(field);
        if (values == null || !values.isArray()) {
            throw new RulesetRejectedException("CPU deck " + id + " needs an array '" + field + "'");
        }
        List<String> result = new ArrayList<>();
        values.forEach(v -> result.add(v.asString()));
        return result;
    }
}
