package com.arcclash.backend.ruleset.development;

import com.arcclash.backend.game.character.CharacterCatalog;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.content.ContentValidator;
import com.arcclash.backend.game.v3.content.RulesText;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SynergyShape;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Writes the readable E5 Wave 1 catalog and design sheets in {@code docs/expansion/content/wave-1/}
 * from the development pack and its design notes, with every rules text produced by {@link RulesText}
 * (the server's own wording). It checks that the committed sheets match the pack; regenerate them with
 * {@code -Darcclash.wave1.write=true} after changing the pack or the notes.
 */
class Wave1CatalogExportTest {
    static final Path DIR = Path.of("..", "docs", "expansion", "content", "wave-1");
    static final List<String> FACTIONS = Wave1PackTest.FACTIONS;
    static final String BANNER = "> **Approved development content (2026-12-10), not published.** The owner approved"
            + " Wave 1 as development content; every value remains subject to comprehensive balancing after the"
            + " remaining factions and the advanced CPU strategies (expansion roadmap E5, E10), and `expansion-1` is"
            + " not published. Generated from the development pack `dev-e5-wave1` by `Wave1CatalogExportTest`; do"
            + " not edit by hand.\n\n";

    @Test
    void theCommittedSheetsMatchThePack() throws IOException {
        ContentRuleset wave = Wave1PackTest.WAVE;
        JsonNode notes = JsonMapper.builder().build()
                .readTree(Files.readString(DIR.resolve("design-notes.json"), StandardCharsets.UTF_8));
        for (CharacterCard card : wave.characters()) {
            assertThat(notes.get("characters").has(card.id())).as("design notes for " + card.id()).isTrue();
            // Specification 19, step 1: every design sheet states the intended counter-play.
            assertThat(notes.get("characters").get(card.id()).path("counter").asString(""))
                    .as("intended counter-play for " + card.id()).isNotBlank();
        }
        for (SourceDefinition magic : wave.magic()) {
            assertThat(notes.get("magic").has(magic.id())).as("design notes for " + magic.id()).isTrue();
        }

        for (Map.Entry<String, JsonNode> deck : notes.get("decks").properties()) {
            ContentDeck parsed = new ContentDeck(strings(deck.getValue().get("characterIds")),
                    strings(deck.getValue().get("magicIds")));
            assertThat(ContentValidator.validateDeck(wave, parsed).errors()).as(deck.getKey()).isEmpty();
        }
        assertThat(strings(notes.get("decks").get("Four Banners (the pack's ready deck)").get("characterIds")))
                .isEqualTo(Wave1PackTest.pack().deck().characterIds());

        Map<String, String> files = new LinkedHashMap<>();
        files.put("catalog.md", catalog(wave, notes));
        for (String faction : FACTIONS) {
            files.put(faction.toLowerCase() + ".md", factionSheet(wave, notes, faction));
        }
        files.put("magic-and-synergies.md", magicAndSynergies(wave, notes));
        files.put("decks.md", decks(wave, notes));

        boolean write = Boolean.getBoolean("arcclash.wave1.write");
        for (Map.Entry<String, String> file : files.entrySet()) {
            Path path = DIR.resolve(file.getKey());
            if (write) {
                Files.writeString(path, file.getValue(), StandardCharsets.UTF_8);
            }
            assertThat(Files.exists(path)).as("run with -Darcclash.wave1.write=true to create " + path).isTrue();
            assertThat(Files.readString(path, StandardCharsets.UTF_8).replace("\r\n", "\n"))
                    .as("regenerate %s with -Darcclash.wave1.write=true", path).isEqualTo(file.getValue());
        }
    }

    // ------------------------------------------------------------ documents

    private static String catalog(ContentRuleset wave, JsonNode notes) {
        StringBuilder md = new StringBuilder("# E5 Wave 1 catalog\n\n").append(BANNER);
        md.append("Sixty characters of Ninja, Pirate, Knight and Mage (the 21 prototype characters keep their ids,"
                + " names and factions; 39 are new), 12 faction magic cards beside the 8 retained universal cards, the"
                + " 5 retained events, and the Wave 1 synergies. Stats are ATK / DEF / SPD. Design reasoning per card:"
                + " the faction sheets ([Ninja](ninja.md), [Pirate](pirate.md), [Knight](knight.md), [Mage](mage.md))"
                + " and [magic and synergies](magic-and-synergies.md).\n\n");
        md.append("| Faction | Characters | WEAK | MODERATE | STRONG | EXCEPTIONAL | Average total | Average SPD |\n"
                + "|---|---|---|---|---|---|---|---|\n");
        for (String faction : FACTIONS) {
            List<CharacterCard> cards = of(wave, faction);
            md.append("| ").append(faction).append(" | ").append(cards.size());
            for (String strength : List.of("WEAK", "MODERATE", "STRONG", "EXCEPTIONAL")) {
                md.append(" | ").append(cards.stream().filter(c -> c.strength().name().equals(strength)).count());
            }
            md.append(String.format(java.util.Locale.ROOT, " | %.1f | %.1f |\n",
                    cards.stream().mapToInt(Wave1CatalogExportTest::total).average().orElse(0),
                    cards.stream().mapToInt(c -> c.stats().getSpeed()).average().orElse(0)));
        }
        md.append('\n');
        for (String faction : FACTIONS) {
            md.append("## ").append(faction).append("\n\n| Character | Stats | Total | Strength | Ability | Rules text |\n"
                    + "|---|---|---|---|---|---|\n");
            for (CharacterCard card : of(wave, faction)) {
                JsonNode note = notes.get("characters").get(card.id());
                md.append("| **").append(card.name()).append("** `").append(card.id()).append('`')
                        .append(note.get("retained").asBoolean() ? " (retained)" : " (new)").append(" | ")
                        .append(stats(card)).append(" | ").append(total(card)).append(" | ")
                        .append(card.strength().name()).append(" | ").append(card.ability().name()).append(" | ")
                        .append(cell(RulesText.of(card))).append(" |\n");
            }
            md.append('\n');
        }
        md.append("## Magic\n\n| Card | Eligibility | Category | Rules text |\n|---|---|---|---|\n");
        for (SourceDefinition magic : wave.magic()) {
            md.append("| **").append(magic.name()).append("** `").append(magic.id()).append("` | ")
                    .append(magic.faction() == null ? "Any fighter" : magic.faction() + " fighters").append(" | ")
                    .append(magic.category()).append(" | ").append(cell(RulesText.of(magic))).append(" |\n");
        }
        md.append("\n## Events (retained at prototype-2 values)\n\n| Event | Category | Tags | Rules text |\n"
                + "|---|---|---|---|\n");
        for (SourceDefinition event : wave.events()) {
            md.append("| **").append(event.name()).append("** `").append(event.id()).append("` | ")
                    .append(event.category()).append(" | ").append(String.join(", ", event.tags().stream().sorted().toList()))
                    .append(" | ").append(cell(RulesText.of(event))).append(" |\n");
        }
        md.append("\n## Synergies\n\n");
        synergyTable(md, wave, null);
        md.append("\n## Ready-made decks\n\nAll five are legal decks of the pack (21 characters, 8 magic, no"
                + " duplicates; checked by `Wave1CatalogExportTest`). Development matches use the pack's ready deck for"
                + " both players (one deck per pack; choosing a deck belongs to the E6 deck builder); the other four"
                + " give Duel Lab rosters and playtest plans.\n\n");
        for (Map.Entry<String, JsonNode> deck : notes.get("decks").properties()) {
            md.append("### ").append(deck.getKey()).append("\n\n").append(deck.getValue().get("description").asString())
                    .append("\n\n- Characters: ").append(String.join(", ", strings(deck.getValue().get("characterIds"))
                            .stream().map(id -> wave.character(id).orElseThrow().name()).toList()))
                    .append("\n- Magic: ").append(String.join(", ", strings(deck.getValue().get("magicIds")).stream()
                            .map(id -> wave.magicCard(id).orElseThrow().name()).toList()))
                    .append("\n\n");
        }
        return md.toString();
    }

    private static String decks(ContentRuleset wave, JsonNode notes) {
        StringBuilder md = new StringBuilder("# E5 Wave 1 prebuilt decks\n\n").append(BANNER);
        md.append("Five legal decks of the pack: 21 characters and 8 magic each, no duplicates (`ContentValidator"
                + ".validateDeck`, checked by `Wave1CatalogExportTest`). Development matches use the pack's ready deck"
                + " (Four Banners) for both players: a pack has one deck, and choosing a deck belongs to the E6 deck"
                + " builder. The other four are Duel Lab rosters and playtest plans. Stats are ATK / DEF / SPD.\n\n");
        md.append("| Deck | Ninja | Pirate | Knight | Mage | WEAK | MODERATE | STRONG | EXCEPTIONAL | Average total |\n"
                + "|---|---|---|---|---|---|---|---|---|---|\n");
        for (Map.Entry<String, JsonNode> deck : notes.get("decks").properties()) {
            List<CharacterCard> cards = strings(deck.getValue().get("characterIds")).stream()
                    .map(id -> wave.character(id).orElseThrow()).toList();
            md.append("| ").append(deck.getKey());
            for (String faction : FACTIONS) {
                md.append(" | ").append(cards.stream().filter(c -> c.faction().equals(faction)).count());
            }
            for (String strength : List.of("WEAK", "MODERATE", "STRONG", "EXCEPTIONAL")) {
                md.append(" | ").append(cards.stream().filter(c -> c.strength().name().equals(strength)).count());
            }
            md.append(String.format(java.util.Locale.ROOT, " | %.1f |\n",
                    cards.stream().mapToInt(Wave1CatalogExportTest::total).average().orElse(0)));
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
        md.append("\n## Simulation deck archetypes\n\n`Wave1Simulation` does not use only these five decks. Each seat"
                + " draws one archetype with equal probability from its own seeded deck stream, so every experiment"
                + " meets identical decks:\n\n"
                + "| Archetype | Characters | Magic |\n|---|---|---|\n"
                + "| `ready` | Four Banners | Four Banners |\n"
                + "| `duo` | a partnership, Ninja–Pirate or Knight–Mage, 11 + 10 random cards | 2 faction cards of each, 4 random universal |\n"
                + "| `pair-duo` | Ninja or Pirate with Knight or Mage (not partners), 11 + 10 | 2 faction cards of each, 4 random universal |\n"
                + "| `quad` | 6 + 5 + 5 + 5 random cards of the four factions | 1 faction card of each, 4 random universal |\n"
                + "| `random` | 21 of the 60 | 1 faction card of each, 4 random universal |\n");
        return md.toString();
    }

    private static List<String> strings(JsonNode array) {
        List<String> values = new java.util.ArrayList<>();
        array.forEach(value -> values.add(value.asString()));
        return values;
    }

    private static String factionSheet(ContentRuleset wave, JsonNode notes, String faction) {
        List<CharacterCard> cards = of(wave, faction);
        StringBuilder md = new StringBuilder("# ").append(faction).append(" — Wave 1 design sheet\n\n")
                .append(BANNER);
        md.append("**Identity.** ").append(notes.get("factions").get(faction).asString()).append("\n\n");
        md.append("**Stat budget.** Every character's ATK + DEF + SPD lies in its strength band (specification 5.2):"
                + " WEAK 21–22, MODERATE 19–20, STRONG 17–18, EXCEPTIONAL 15–16; the stronger the ability, the fewer"
                + " stat points. Each stat is 1–10.\n\n");
        md.append("| Strength | Characters |\n|---|---|\n");
        for (String strength : List.of("WEAK", "MODERATE", "STRONG", "EXCEPTIONAL")) {
            md.append("| ").append(strength).append(" | ").append(String.join(", ", cards.stream()
                    .filter(c -> c.strength().name().equals(strength)).map(CharacterCard::name).toList())).append(" |\n");
        }
        md.append("\n| Category | Characters |\n|---|---|\n");
        Map<String, List<String>> byCategory = new java.util.TreeMap<>();
        cards.forEach(c -> c.ability().tags().forEach(t -> byCategory.computeIfAbsent(t, k -> new java.util.ArrayList<>())
                .add(c.name())));
        byCategory.forEach((category, names) -> md.append("| ").append(category).append(" | ")
                .append(String.join(", ", names)).append(" |\n"));
        md.append('\n');
        for (CharacterCard card : cards) {
            JsonNode note = notes.get("characters").get(card.id());
            md.append("## ").append(card.name()).append(" `").append(card.id()).append("`")
                    .append(note.get("retained").asBoolean() ? " — retained" : " — new").append("\n\n")
                    .append("| | |\n|---|---|\n")
                    .append("| Faction | ").append(card.faction()).append(" |\n")
                    .append("| ATK / DEF / SPD | ").append(stats(card)).append(" (total ").append(total(card)).append(") |\n")
                    .append(previousStats(card))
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
        md.append("## Faction magic\n\n| Card | Rules text | Role | Balance note |\n|---|---|---|---|\n");
        for (SourceDefinition magic : wave.magic()) {
            if (faction.equals(magic.faction())) {
                JsonNode note = notes.get("magic").get(magic.id());
                md.append("| **").append(magic.name()).append("** `").append(magic.id()).append("` | ")
                        .append(cell(RulesText.of(magic))).append(" | ").append(cell(note.get("role").asString()))
                        .append(" | ").append(cell(note.get("balance").asString())).append(" |\n");
            }
        }
        md.append("\n## Synergies involving ").append(faction).append("\n\n");
        synergyTable(md, wave, faction);
        return md.toString();
    }

    private static String magicAndSynergies(ContentRuleset wave, JsonNode notes) {
        StringBuilder md = new StringBuilder("# Wave 1 magic and synergies\n\n").append(BANNER);
        md.append("## Magic\n\nThree faction cards per faction (usable only by a fighter of that faction, rule 8.2)"
                + " and the eight retained universal cards at their prototype-2 values (rebalanced in wave 4; Dual"
                + " Momentum and Winter's Grasp stay retired). Faction cards are measured against the +3 anchor of"
                + " Flame Blade.\n\n| Card | Eligibility | Rules text | Role | Balance note |\n|---|---|---|---|---|\n");
        for (SourceDefinition magic : wave.magic()) {
            JsonNode note = notes.get("magic").get(magic.id());
            md.append("| **").append(magic.name()).append("** `").append(magic.id()).append("` | ")
                    .append(cell(note.get("eligibility").asString())).append(" | ").append(cell(RulesText.of(magic)))
                    .append(" | ").append(cell(note.get("role").asString())).append(" | ")
                    .append(cell(note.get("balance").asString())).append(" |\n");
        }
        md.append("\n## Synergies\n\nThe Wave 1 share of the approved structure (specification 9 and 10, ADR-0008): four"
                + " faction tiers I–III, the only two approved partnerships between Wave 1 factions (Ninja–Pirate and"
                + " Knight–Mage; each faction's other partners in `PartnershipMap.EXPANSION_1` belong to later"
                + " waves), four same-faction pairs, four directed cross pairs of partners and eight chains."
                + " Tier thresholds and the partnership map are rules, not content.\n\n");
        synergyTable(md, wave, null);
        return md.toString();
    }

    private static void synergyTable(StringBuilder md, ContentRuleset wave, String faction) {
        md.append("| Synergy | Structure | Rules text |\n|---|---|---|\n");
        for (SourceDefinition synergy : wave.synergies()) {
            SynergyShape shape = wave.synergyShapes().get(synergy.id());
            if (faction != null && !shape.factions().contains(faction)) {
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

    /** A retained card's prototype-2 stats (it had no ability there), so a reader sees what changed. */
    private static String previousStats(CharacterCard card) {
        return new CharacterCatalog().getStarterDeck().stream().filter(old -> old.getId().equals(card.id()))
                .findFirst().map(old -> {
                    var s = old.getStats();
                    return "| Prototype-2 stats | " + s.getAttack() + " / " + s.getDefense() + " / " + s.getSpeed()
                            + " (total " + (s.getAttack() + s.getDefense() + s.getSpeed()) + ", no ability) |\n";
                })
                .orElse("");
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
