package com.arcclash.backend.ruleset.development;

import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.content.ContentValidator;
import com.arcclash.backend.game.v3.content.RulesText;
import com.arcclash.backend.game.v3.model.PartnershipMap;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SynergyShape;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Writes the readable E5 Wave 3 catalog and design sheets in {@code docs/expansion/content/wave-3/}
 * from the cumulative development pack {@code dev-e5-wave3} and its design notes, with every rules
 * text produced by {@link RulesText} (the server's own wording). It checks that the committed sheets
 * match the pack; regenerate them with {@code -Darcclash.wave3.write=true} after changing the pack or
 * the notes. The Wave 1 and Wave 2 sheets stay in {@code wave-1/} and {@code wave-2/}.
 */
class Wave3CatalogExportTest {
    static final Path DIR = Path.of("..", "docs", "expansion", "content", "wave-3");
    static final List<String> FACTIONS = Wave3PackTest.FACTIONS;
    static final List<String> NEW_FACTIONS = Wave3PackTest.NEW_FACTIONS;
    static final List<String> STRENGTHS = List.of("WEAK", "MODERATE", "STRONG", "EXCEPTIONAL");
    static final String BANNER = "> **Approved development content (2026-12-12), not published.** The owner approved"
            + " Wave 3 (Celestial, Mech, Dragon, Spirit) as development content with decisions W3-1 to W3-7; every"
            + " value remains subject to comprehensive balancing (expansion roadmap E7, E10), the approved Wave 1 and"
            + " Wave 2 content is copied unchanged, and `expansion-1` is not published. Generated"
            + " from the development pack `dev-e5-wave3` by `Wave3CatalogExportTest`; do not edit by hand.\n\n";

    @Test
    void theCommittedSheetsMatchThePack() throws IOException {
        ContentRuleset wave = Wave3PackTest.WAVE;
        JsonNode notes = JsonMapper.builder().build()
                .readTree(Files.readString(DIR.resolve("design-notes.json"), StandardCharsets.UTF_8));
        for (CharacterCard card : wave.characters()) {
            if (isNew(card.faction())) {
                assertThat(notes.get("characters").has(card.id())).as("design notes for " + card.id()).isTrue();
                assertThat(notes.get("characters").get(card.id()).path("counter").asString(""))
                        .as("intended counter-play for " + card.id()).isNotBlank();
            }
        }
        for (SourceDefinition magic : wave.magic()) {
            if (isNew(magic.faction())) {
                assertThat(notes.get("magic").has(magic.id())).as("design notes for " + magic.id()).isTrue();
            }
        }
        for (Map.Entry<String, JsonNode> deck : notes.get("decks").properties()) {
            ContentDeck parsed = new ContentDeck(strings(deck.getValue().get("characterIds")),
                    strings(deck.getValue().get("magicIds")));
            assertThat(ContentValidator.validateDeck(wave, parsed).errors()).as(deck.getKey()).isEmpty();
        }
        assertThat(strings(notes.get("decks").get("Final Banners (the pack's ready deck)").get("characterIds")))
                .isEqualTo(Wave3PackTest.pack().deck().characterIds());

        Map<String, String> files = new LinkedHashMap<>();
        files.put("catalog.md", catalog(wave, notes));
        for (String faction : NEW_FACTIONS) {
            files.put(faction.toLowerCase(Locale.ROOT) + ".md", factionSheet(wave, notes, faction));
        }
        files.put("magic-and-synergies.md", magicAndSynergies(wave, notes));
        files.put("decks.md", decks(wave, notes));
        files.put("category-coverage.md", coverage(wave));

        boolean write = Boolean.getBoolean("arcclash.wave3.write");
        for (Map.Entry<String, String> file : files.entrySet()) {
            Path path = DIR.resolve(file.getKey());
            if (write) {
                Files.writeString(path, file.getValue(), StandardCharsets.UTF_8);
            }
            assertThat(Files.exists(path)).as("run with -Darcclash.wave3.write=true to create " + path).isTrue();
            assertThat(Files.readString(path, StandardCharsets.UTF_8).replace("\r\n", "\n"))
                    .as("regenerate %s with -Darcclash.wave3.write=true", path).isEqualTo(file.getValue());
        }
    }

    // ------------------------------------------------------------ documents

    private static String catalog(ContentRuleset wave, JsonNode notes) {
        StringBuilder md = new StringBuilder("# E5 Wave 3 catalog\n\n").append(BANNER);
        md.append("The cumulative development pack `dev-e5-wave3`: the approved Wave 1 and Wave 2 content unchanged"
                + " (120 characters of Ninja, Pirate, Knight, Mage, Samurai, Demon, Undead and Beast, their 24 faction"
                + " magic, the 8 retained universal magic, the 5 retained events and 84 synergy entries; listed in the"
                + " [Wave 1](../wave-1/catalog.md) and [Wave 2](../wave-2/catalog.md) catalogs) plus the new Celestial,"
                + " Mech, Dragon and Spirit: 60 characters, 12 faction magic and 82 synergy entries. Stats are"
                + " ATK / DEF / SPD. Design reasoning per card: the faction sheets ([Celestial](celestial.md),"
                + " [Mech](mech.md), [Dragon](dragon.md), [Spirit](spirit.md)), [magic and synergies]"
                + "(magic-and-synergies.md) and the [category coverage](category-coverage.md).\n\n");
        md.append("| Pack total | Characters | Abilities | Faction magic | Universal magic | Events | Tier effects |"
                + " Partnerships | Battle-order pairs | Chains |\n|---|---|---|---|---|---|---|---|---|---|\n");
        List<SynergyShape> shapes = wave.synergies().stream().map(s -> wave.synergyShapes().get(s.id())).toList();
        md.append("| `dev-e5-wave3` | ").append(wave.characters().size()).append(" | ")
                .append(wave.characters().stream().filter(c -> c.ability() != null).count()).append(" | ")
                .append(wave.magic().stream().filter(m -> m.faction() != null).count()).append(" | ")
                .append(wave.magic().stream().filter(m -> m.faction() == null).count()).append(" | ")
                .append(wave.events().size()).append(" | ")
                .append(shapes.stream().filter(SynergyShape.FactionTier.class::isInstance).count()).append(" | ")
                .append(shapes.stream().filter(SynergyShape.Partnership.class::isInstance).count() / 2).append(" | ")
                .append(shapes.stream().filter(SynergyShape.Pair.class::isInstance).count()).append(" | ")
                .append(shapes.stream().filter(SynergyShape.Chain.class::isInstance).count()).append(" |\n\n");
        md.append("| Faction | Wave | Characters | WEAK | MODERATE | STRONG | EXCEPTIONAL | Average total | Average ATK |"
                + " Average DEF | Average SPD |\n|---|---|---|---|---|---|---|---|---|---|---|\n");
        for (String faction : FACTIONS) {
            List<CharacterCard> cards = of(wave, faction);
            md.append("| ").append(faction).append(" | ").append(wave(faction))
                    .append(" | ").append(cards.size());
            for (String strength : STRENGTHS) {
                md.append(" | ").append(cards.stream().filter(c -> c.strength().name().equals(strength)).count());
            }
            md.append(String.format(Locale.ROOT, " | %.1f | %.1f | %.1f | %.1f |\n",
                    cards.stream().mapToInt(Wave3CatalogExportTest::total).average().orElse(0),
                    cards.stream().mapToInt(c -> c.stats().getAttack()).average().orElse(0),
                    cards.stream().mapToInt(c -> c.stats().getDefense()).average().orElse(0),
                    cards.stream().mapToInt(c -> c.stats().getSpeed()).average().orElse(0)));
        }
        md.append('\n');
        for (String faction : NEW_FACTIONS) {
            md.append("## ").append(faction).append("\n\n| Character | Stats | Total | Strength | Ability | Category |"
                    + " Rules text |\n|---|---|---|---|---|---|---|\n");
            for (CharacterCard card : of(wave, faction)) {
                md.append("| **").append(card.name()).append("** `").append(card.id()).append("` | ")
                        .append(stats(card)).append(" | ").append(total(card)).append(" | ")
                        .append(card.strength().name()).append(" | ").append(card.ability().name()).append(" | ")
                        .append(String.join(", ", card.ability().tags().stream().sorted().toList())).append(" | ")
                        .append(cell(RulesText.of(card))).append(" |\n");
            }
            md.append('\n');
        }
        md.append("## New faction magic\n\n| Card | Eligibility | Category | Rules text |\n|---|---|---|---|\n");
        for (SourceDefinition magic : wave.magic()) {
            if (isNew(magic.faction())) {
                md.append("| **").append(magic.name()).append("** `").append(magic.id()).append("` | ")
                        .append(magic.faction()).append(" fighters | ").append(magic.category()).append(" | ")
                        .append(cell(RulesText.of(magic))).append(" |\n");
            }
        }
        md.append("\nThe 24 Wave 1 and Wave 2 faction cards and the 8 universal cards are unchanged (see the earlier"
                + " catalogs).\n");
        md.append("\n## New synergies\n\n");
        synergyTable(md, wave, null, true);
        md.append("\n## Ready-made deck and deck concepts\n\nSee [decks](decks.md): the pack's ready deck (Final"
                + " Banners), deck concepts for seven of the new partnerships and a twelve-faction deck, all legal decks"
                + " of the pack.\n");
        return md.toString();
    }

    private static String decks(ContentRuleset wave, JsonNode notes) {
        StringBuilder md = new StringBuilder("# E5 Wave 3 decks\n\n").append(BANNER);
        md.append("Legal decks of the pack: 21 characters and 8 magic each, no duplicates (`ContentValidator"
                + ".validateDeck`, checked by `Wave3CatalogExportTest`). Development matches and the CPU use the"
                + " pack's ready deck (Final Banners) until E7; a player can build any of the others in the deck"
                + " builder (each list below can be pasted into its import field as `characterIds` and `magicIds`)."
                + " Stats are ATK / DEF / SPD.\n\n| Deck |");
        FACTIONS.forEach(f -> md.append(' ').append(f).append(" |"));
        md.append(" WEAK | MODERATE | STRONG | EXCEPTIONAL | Average total |\n|---|");
        md.append("---|".repeat(FACTIONS.size() + 5)).append('\n');
        for (Map.Entry<String, JsonNode> deck : notes.get("decks").properties()) {
            List<CharacterCard> cards = strings(deck.getValue().get("characterIds")).stream()
                    .map(id -> wave.character(id).orElseThrow()).toList();
            md.append("| ").append(deck.getKey());
            for (String faction : FACTIONS) {
                md.append(" | ").append(cards.stream().filter(c -> c.faction().equals(faction)).count());
            }
            for (String strength : STRENGTHS) {
                md.append(" | ").append(cards.stream().filter(c -> c.strength().name().equals(strength)).count());
            }
            md.append(String.format(Locale.ROOT, " | %.1f |\n",
                    cards.stream().mapToInt(Wave3CatalogExportTest::total).average().orElse(0)));
        }
        for (Map.Entry<String, JsonNode> deck : notes.get("decks").properties()) {
            md.append("\n## ").append(deck.getKey()).append("\n\n").append(deck.getValue().get("description").asString())
                    .append("\n\n| # | Character | Id | Faction | Stats | Strength | Ability |\n|---|---|---|---|---|---|---|\n");
            int n = 1;
            for (String id : strings(deck.getValue().get("characterIds"))) {
                CharacterCard card = wave.character(id).orElseThrow();
                md.append("| ").append(n++).append(" | ").append(card.name()).append(" | `").append(id).append("` | ")
                        .append(card.faction()).append(" | ").append(stats(card)).append(" | ")
                        .append(card.strength().name()).append(" | ").append(card.ability().name()).append(" |\n");
            }
            md.append("\n| # | Magic | Id | Eligibility |\n|---|---|---|---|\n");
            n = 1;
            for (String id : strings(deck.getValue().get("magicIds"))) {
                SourceDefinition magic = wave.magicCard(id).orElseThrow();
                md.append("| ").append(n++).append(" | ").append(magic.name()).append(" | `").append(id).append("` | ")
                        .append(magic.faction() == null ? "Any fighter" : magic.faction() + " fighters").append(" |\n");
            }
        }
        return md.toString();
    }

    private static String factionSheet(ContentRuleset wave, JsonNode notes, String faction) {
        List<CharacterCard> cards = of(wave, faction);
        StringBuilder md = new StringBuilder("# ").append(faction).append(" — Wave 3 design sheet\n\n").append(BANNER);
        md.append("**Identity.** ").append(notes.get("factions").get(faction).asString()).append("\n\n");
        md.append("**Partners** (`PartnershipMap.EXPANSION_1`): ")
                .append(String.join(", ", PartnershipMap.EXPANSION_1.partnersOf(faction).stream()
                        .map(p -> p + " (wave " + wave(p).charAt(0) + ")").toList()))
                .append(".\n\n");
        md.append("**Stat budget.** Every character's ATK + DEF + SPD lies in its strength band (specification 5.2):"
                + " WEAK 21–22, MODERATE 19–20, STRONG 17–18, EXCEPTIONAL 15–16; the stronger the ability, the fewer"
                + " stat points. Each stat is 1–10. Every ability has at most two effect components.\n\n");
        md.append("| Strength | Characters |\n|---|---|\n");
        for (String strength : STRENGTHS) {
            md.append("| ").append(strength).append(" | ").append(String.join(", ", cards.stream()
                    .filter(c -> c.strength().name().equals(strength)).map(CharacterCard::name).toList())).append(" |\n");
        }
        md.append("\n| Category | Characters |\n|---|---|\n");
        Map<String, List<String>> byCategory = new TreeMap<>();
        cards.forEach(c -> c.ability().tags().forEach(t -> byCategory.computeIfAbsent(t, k -> new ArrayList<>())
                .add(c.name())));
        byCategory.forEach((category, names) -> md.append("| ").append(category).append(" | ")
                .append(String.join(", ", names)).append(" |\n"));
        md.append('\n');
        for (CharacterCard card : cards) {
            JsonNode note = notes.get("characters").get(card.id());
            md.append("## ").append(card.name()).append(" `").append(card.id()).append("` — new\n\n")
                    .append("| | |\n|---|---|\n")
                    .append("| Faction | ").append(card.faction()).append(" |\n")
                    .append("| ATK / DEF / SPD | ").append(stats(card)).append(" (total ").append(total(card)).append(") |\n")
                    .append("| Strength | ").append(card.strength().name()).append(" |\n")
                    .append("| Ability | ").append(card.ability().name()).append(" |\n")
                    .append("| Category | ").append(String.join(", ", card.ability().tags().stream().sorted().toList()))
                    .append(" |\n")
                    .append("| Activation | ").append(cell(note.get("activation").asString())).append(" |\n")
                    .append("| Rules text | ").append(cell(RulesText.of(card))).append(" |\n")
                    .append("| Role | ").append(cell(note.get("role").asString())).append(" |\n")
                    .append("| Stat budget | ").append(cell(note.get("budget").asString())).append(" |\n")
                    .append("| Synergy combinations | ").append(cell(note.get("combos").asString())).append(" |\n")
                    .append("| Intended counter-play | ").append(cell(note.get("counter").asString())).append(" |\n\n");
        }
        md.append("## Faction magic\n\n| Card | Category | Rules text | Role | Balance note |\n|---|---|---|---|---|\n");
        for (SourceDefinition magic : wave.magic()) {
            if (faction.equals(magic.faction())) {
                JsonNode note = notes.get("magic").get(magic.id());
                md.append("| **").append(magic.name()).append("** `").append(magic.id()).append("` | ")
                        .append(magic.category()).append(" | ").append(cell(RulesText.of(magic))).append(" | ")
                        .append(cell(note.get("role").asString())).append(" | ")
                        .append(cell(note.get("balance").asString())).append(" |\n");
            }
        }
        md.append("\n## Synergies involving ").append(faction).append("\n\n");
        synergyTable(md, wave, faction, false);
        return md.toString();
    }

    private static String magicAndSynergies(ContentRuleset wave, JsonNode notes) {
        StringBuilder md = new StringBuilder("# Wave 3 magic and synergies\n\n").append(BANNER);
        md.append("## New faction magic\n\nThree cards per new faction, usable only by a fighter of that faction (rule"
                + " 8.2), measured against the +3 anchor of Flame Blade; faction and conditional cards may exceed it."
                + " The eight universal cards keep their prototype-2 values (universal magic is wave 4 work) and the"
                + " Wave 1 and Wave 2 faction cards are unchanged.\n\n| Card | Eligibility | Category | Rules text | Role |"
                + " Balance note |\n|---|---|---|---|---|---|\n");
        for (SourceDefinition magic : wave.magic()) {
            if (isNew(magic.faction())) {
                JsonNode note = notes.get("magic").get(magic.id());
                md.append("| **").append(magic.name()).append("** `").append(magic.id()).append("` | ")
                        .append(cell(note.get("eligibility").asString())).append(" | ").append(magic.category())
                        .append(" | ").append(cell(RulesText.of(magic))).append(" | ")
                        .append(cell(note.get("role").asString())).append(" | ")
                        .append(cell(note.get("balance").asString())).append(" |\n");
            }
        }
        md.append("\n## New synergies\n\nThe Wave 3 share of the approved structure (specification 9 and 10, ADR-0008):"
                + " tiers I–III for each new faction (following the earlier progression: tier I one stat point, tier II"
                + " two, tier III three plus at most one extra component), the fifteen remaining partnerships of"
                + " `PartnershipMap.EXPANSION_1` with +1 per side and both directed pairs, four same-faction pairs, and"
                + " six chains (each new faction takes part in two; each chain is stronger than the pair it replaces)."
                + " With them the collection has 22 of the approved 24 chains; the last two are left for wave 4"
                + " (decision W3-1 in the final review). The 84 Wave 1 and Wave 2 synergy entries are unchanged. Tier"
                + " thresholds and the partnership map are rules, not content.\n\n");
        synergyTable(md, wave, null, true);
        md.append("\n## All twenty-four partnerships\n\n| Partnership | Wave | Pairs |\n|---|---|---|\n");
        for (List<String> partnership : PartnershipMap.EXPANSION_1.partnerships()) {
            List<String> pairs = new ArrayList<>();
            for (SourceDefinition synergy : wave.synergies()) {
                if (wave.synergyShapes().get(synergy.id()) instanceof SynergyShape.Pair p && !p.sameFaction()
                        && Set.of(p.from(), p.to()).equals(Set.copyOf(partnership))) {
                    pairs.add(synergy.name() + " (" + p.from() + " → " + p.to() + ")");
                }
            }
            md.append("| ").append(String.join("–", partnership)).append(" | ").append(partnershipWave(partnership))
                    .append(" | ").append(String.join(", ", pairs)).append(" |\n");
        }
        md.append("\nAfter Wave 3 every faction has its four partners; wave 4 adds no partnership.\n");
        return md.toString();
    }

    /** Ability-category coverage across all twelve factions against the specification targets. */
    private static String coverage(ContentRuleset wave) {
        Map<String, java.util.Set<String>> byFaction = Wave3PackTest.categoriesByFaction();
        StringBuilder md = new StringBuilder("# Ability-category coverage after Wave 3\n\n").append(BANNER);
        md.append("Specification 5.3 asks for at least five categories per faction and every one of the sixteen"
                + " categories in at least three of the twelve factions. A cell shows how many of the faction's 15"
                + " characters carry the category tag (a character may carry two).\n\n| Category |");
        FACTIONS.forEach(f -> md.append(' ').append(f).append(" |"));
        md.append(" Factions now | Target (of 12) | Status |\n|---|").append("---|".repeat(FACTIONS.size() + 3)).append('\n');
        for (String category : Wave1PackTest.CATEGORIES.stream().sorted().toList()) {
            md.append("| ").append(category);
            int factions = 0;
            for (String faction : FACTIONS) {
                long count = of(wave, faction).stream().filter(c -> c.ability().tags().contains(category)).count();
                md.append(" | ").append(count == 0 ? "–" : String.valueOf(count));
                if (count > 0) {
                    factions++;
                }
            }
            md.append(" | ").append(factions).append(" | 3 | ").append(factions >= 3 ? "met" : "open")
                    .append(" |\n");
        }
        md.append("| **Categories used** |");
        for (String faction : FACTIONS) {
            md.append(" **").append(byFaction.get(faction).size()).append("** |");
        }
        md.append(" | 5 per faction | ").append(byFaction.values().stream().allMatch(s -> s.size() >= 5) ? "met" : "open")
                .append(" |\n\nWith all twelve factions present, both targets are checked as final by"
                        + " `Wave3PackTest`.\n");
        return md.toString();
    }

    private static void synergyTable(StringBuilder md, ContentRuleset wave, String faction, boolean newOnly) {
        md.append("| Synergy | Structure | Rules text |\n|---|---|---|\n");
        Set<String> earlier = Wave3PackTest.EARLIER_IDS;
        for (SourceDefinition synergy : wave.synergies()) {
            SynergyShape shape = wave.synergyShapes().get(synergy.id());
            if (faction != null && !shape.factions().contains(faction) || newOnly && earlier.contains(synergy.id())) {
                continue;
            }
            md.append("| **").append(synergy.name()).append("** `").append(synergy.id()).append("` | ")
                    .append(structure(shape)).append(" | ").append(cell(RulesText.of(wave, synergy))).append(" |\n");
        }
    }

    private static String structure(SynergyShape shape) {
        return switch (shape) {
            case SynergyShape.FactionTier t -> t.faction() + " tier " + t.tier();
            case SynergyShape.Partnership p -> "partnership " + p.first() + "–" + p.second() + ", " + p.beneficiary()
                    + " side";
            case SynergyShape.Pair p -> "pair " + String.join(" → ", p.factions());
            case SynergyShape.Chain c -> "chain " + String.join(" → ", c.factions());
        };
    }

    private static List<String> strings(JsonNode array) {
        List<String> values = new ArrayList<>();
        array.forEach(value -> values.add(value.asString()));
        return values;
    }

    /** The wave that brought a faction: "1", "2" or "3 (new)". */
    private static String wave(String faction) {
        if (NEW_FACTIONS.contains(faction)) {
            return "3 (new)";
        }
        return Wave2PackTest.NEW_FACTIONS.contains(faction) ? "2" : "1";
    }

    private static String partnershipWave(List<String> partnership) {
        return String.valueOf(partnership.stream().mapToInt(f -> wave(f).charAt(0) - '0').max().orElseThrow())
                + (partnership.stream().anyMatch(NEW_FACTIONS::contains) ? " (new)" : "");
    }

    private static boolean isNew(String faction) {
        return faction != null && NEW_FACTIONS.contains(faction);
    }

    private static List<CharacterCard> of(ContentRuleset wave, String faction) {
        return wave.characters().stream().filter(c -> c.faction().equals(faction)).toList();
    }

    private static int total(CharacterCard card) {
        return card.stats().getAttack() + card.stats().getDefense() + card.stats().getSpeed();
    }

    private static String stats(CharacterCard card) {
        return card.stats().getAttack() + " / " + card.stats().getDefense() + " / " + card.stats().getSpeed();
    }

    private static String cell(String text) {
        return text.replace("|", "\\|").replace("\n", " ");
    }
}
