package com.arcclash.backend.ruleset.development;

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
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Writes the readable E5 Wave 4 catalog and design sheets in {@code docs/expansion/content/wave-4/}
 * from the complete development pack {@code dev-e5-wave4} and its design notes, with every rules text
 * produced by {@link RulesText} (the server's own wording). It checks that the committed sheets match
 * the pack; regenerate them with {@code -Darcclash.wave4.write=true} after changing the pack or the
 * notes. The Wave 1 to 3 sheets stay in {@code wave-1/} to {@code wave-3/}.
 */
class Wave4CatalogExportTest {
    static final Path DIR = Path.of("..", "docs", "expansion", "content", "wave-4");
    static final List<String> FACTIONS = Wave4PackTest.FACTIONS;
    static final List<String> EVENT_CATEGORIES = List.of("universal-stat", "faction", "special-mechanic", "high-risk");
    static final String BANNER = "> **Approved development content (2026-12-12), not published.** The owner approved"
            + " Wave 4 (universal magic, events, the last two chains) and the complete collection as development content"
            + " with decisions W4-1 to W4-8; every value remains subject to comprehensive balancing (expansion roadmap"
            + " E7, E10), the approved Wave 1 to 3 content is copied unchanged apart from the approved Wind Festival"
            + " adjustment, and `expansion-1` is not published. Generated from the development pack `dev-e5-wave4` by"
            + " `Wave4CatalogExportTest`; do not edit by hand.\n\n";

    @Test
    void theCommittedSheetsMatchThePack() throws IOException {
        ContentRuleset wave = Wave4PackTest.WAVE;
        JsonNode notes = JsonMapper.builder().build()
                .readTree(Files.readString(DIR.resolve("design-notes.json"), StandardCharsets.UTF_8));
        for (SourceDefinition magic : wave.magic()) {
            if (magic.faction() == null) {
                assertThat(notes.get("magic").has(magic.id())).as("design notes for " + magic.id()).isTrue();
            }
        }
        for (SourceDefinition event : wave.events()) {
            assertThat(notes.get("events").has(event.id())).as("design notes for " + event.id()).isTrue();
        }
        Wave4PackTest.newChainIds().forEach(id -> assertThat(notes.get("chains").has(id)).as(id).isTrue());
        for (Map.Entry<String, JsonNode> deck : notes.get("decks").properties()) {
            ContentDeck parsed = new ContentDeck(strings(deck.getValue().get("characterIds")),
                    strings(deck.getValue().get("magicIds")));
            assertThat(ContentValidator.validateDeck(wave, parsed).errors()).as(deck.getKey()).isEmpty();
        }
        assertThat(strings(notes.get("decks").get("Crusade Arsenal (the pack's ready deck)").get("characterIds")))
                .isEqualTo(Wave4PackTest.pack().deck().characterIds());

        Map<String, String> files = new LinkedHashMap<>();
        files.put("catalog.md", catalog(wave));
        files.put("universal-magic.md", universalMagic(wave, notes));
        files.put("magic-category-coverage.md", magicCoverage(wave));
        files.put("events.md", events(wave, notes));
        files.put("chains.md", chains(wave, notes));
        files.put("decks.md", decks(wave, notes));

        boolean write = Boolean.getBoolean("arcclash.wave4.write");
        for (Map.Entry<String, String> file : files.entrySet()) {
            Path path = DIR.resolve(file.getKey());
            if (write) {
                Files.writeString(path, file.getValue(), StandardCharsets.UTF_8);
            }
            assertThat(Files.exists(path)).as("run with -Darcclash.wave4.write=true to create " + path).isTrue();
            assertThat(Files.readString(path, StandardCharsets.UTF_8).replace("\r\n", "\n"))
                    .as("regenerate %s with -Darcclash.wave4.write=true", path).isEqualTo(file.getValue());
        }
    }

    // ------------------------------------------------------------ documents

    private static String catalog(ContentRuleset wave) {
        StringBuilder md = new StringBuilder("# E5 Wave 4 catalog — the complete collection\n\n").append(BANNER);
        md.append("The development pack `dev-e5-wave4` is the complete expansion collection: the approved Waves 1"
                + " to 3 unchanged (180 characters with abilities, 36 faction magic, 36 tiers, 24 partnerships, 60"
                + " battle-order pairs, 22 chains; listed in the [Wave 1](../wave-1/catalog.md), [Wave 2]"
                + "(../wave-2/catalog.md) and [Wave 3](../wave-3/catalog.md) catalogs) plus Wave 4: 16"
                + " universal magic cards beside the 8 retained ones, 31 battlefield events beside the 5 retained ones"
                + " and the last 2 chains. Design reasoning: [universal magic](universal-magic.md), [events]"
                + "(events.md), [chains](chains.md), [magic category coverage](magic-category-coverage.md) and"
                + " [decks](decks.md).\n\n");
        List<SynergyShape> shapes = wave.synergies().stream().map(s -> wave.synergyShapes().get(s.id())).toList();
        long tiers = shapes.stream().filter(SynergyShape.FactionTier.class::isInstance).count();
        long partnerships = shapes.stream().filter(SynergyShape.Partnership.class::isInstance).count() / 2;
        long same = shapes.stream().filter(s -> s instanceof SynergyShape.Pair p && p.sameFaction()).count();
        long directed = shapes.stream().filter(s -> s instanceof SynergyShape.Pair p && !p.sameFaction()).count();
        long chains = shapes.stream().filter(SynergyShape.Chain.class::isInstance).count();
        long universal = wave.magic().stream().filter(m -> m.faction() == null).count();
        md.append("| Definition | Count |\n|---|---|\n")
                .append("| Factions | ").append(FACTIONS.size()).append(" |\n")
                .append("| Characters (each with its ability) | ").append(wave.characters().size()).append(" |\n")
                .append("| Universal magic | ").append(universal).append(" |\n")
                .append("| Faction magic | ").append(wave.magic().size() - universal).append(" |\n")
                .append("| Battlefield events | ").append(wave.events().size()).append(" |\n")
                .append("| Faction tiers | ").append(tiers).append(" |\n")
                .append("| Partnerships (two source definitions each, one per side) | ").append(partnerships)
                .append(" |\n")
                .append("| Same-faction pairs | ").append(same).append(" |\n")
                .append("| Directed cross-faction pairs | ").append(directed).append(" |\n")
                .append("| Chains | ").append(chains).append(" |\n")
                .append("| **Logical definitions** | **").append(wave.characters().size() + wave.magic().size()
                        + wave.events().size() + tiers + partnerships + same + directed + chains).append("** |\n")
                .append("| Synergy source definitions | ").append(wave.synergies().size()).append(" |\n\n");
        md.append("## Universal magic\n\n| Card | Category | Rules text | Wave |\n|---|---|---|---|\n");
        for (SourceDefinition magic : wave.magic()) {
            if (magic.faction() == null) {
                md.append("| **").append(magic.name()).append("** `").append(magic.id()).append("` | ")
                        .append(magic.category()).append(" | ").append(cell(RulesText.of(magic))).append(" | ")
                        .append(Wave4PackTest.RETAINED_MAGIC.contains(magic.id()) ? "retained, unchanged" : "4 (new)")
                        .append(" |\n");
            }
        }
        md.append("\nThe 36 faction magic cards are unchanged (see the earlier catalogs).\n\n## Battlefield events\n\n");
        eventTable(md, wave);
        md.append("\n## New chains\n\n| Chain | Order | Rules text |\n|---|---|---|\n");
        Wave4PackTest.newChainIds().forEach(id -> {
            SourceDefinition chain = synergy(wave, id);
            md.append("| **").append(chain.name()).append("** `").append(id).append("` | ")
                    .append(String.join(" → ", wave.synergyShapes().get(id).factions())).append(" | ")
                    .append(cell(RulesText.of(wave, chain))).append(" |\n");
        });
        return md.toString();
    }

    private static String universalMagic(ContentRuleset wave, JsonNode notes) {
        StringBuilder md = new StringBuilder("# Wave 4 universal magic\n\n").append(BANNER);
        md.append("Twenty-four universal cards, usable by any fighter: the eight retained prototype cards and sixteen"
                + " new ones. The anchor is Flame Blade (+3 to one stat: +6 Duel Power in its stance, +3 elsewhere)."
                + " New cards are tactical alternatives — a different condition, target, stance or risk — never a"
                + " strictly stronger copy of a retained card. The 36 faction cards are unchanged.\n\n");
        md.append("## Retained cards (reviewed)\n\n| Card | Rules text | Review |\n|---|---|---|\n");
        for (String id : Wave4PackTest.RETAINED_MAGIC) {
            SourceDefinition magic = wave.magicCard(id).orElseThrow();
            JsonNode note = notes.get("magic").get(id);
            md.append("| **").append(magic.name()).append("** `").append(id).append("` | ")
                    .append(cell(RulesText.of(magic))).append(" | ").append(cell(note.get("balance").asString()))
                    .append(" |\n");
        }
        md.append("\nNo retained card changes (approved decision W4-1): their identities and values are kept exactly."
                + " The measured weak cards (Mirror Curse, Spell Shield) are revisited in comprehensive balancing."
                + "\n\n## New cards\n\n");
        for (SourceDefinition magic : wave.magic()) {
            if (magic.faction() != null || Wave4PackTest.RETAINED_MAGIC.contains(magic.id())) {
                continue;
            }
            JsonNode note = notes.get("magic").get(magic.id());
            md.append("### ").append(magic.name()).append(" `").append(magic.id()).append("`\n\n")
                    .append("| | |\n|---|---|\n")
                    .append("| Category (card) | ").append(magic.category()).append(" |\n")
                    .append("| Categories (8.4) | ").append(String.join(", ", Wave4PackTest.categories(magic)))
                    .append(" |\n")
                    .append("| Rules text | ").append(cell(RulesText.of(magic))).append(" |\n")
                    .append("| Role | ").append(cell(note.get("role").asString())).append(" |\n")
                    .append("| Balance | ").append(cell(note.get("balance").asString())).append(" |\n")
                    .append("| Tactical alternative to | ").append(cell(note.get("alternative").asString()))
                    .append(" |\n\n");
        }
        return md.toString();
    }

    private static String magicCoverage(ContentRuleset wave) {
        StringBuilder md = new StringBuilder("# Magic category coverage\n\n").append(BANNER);
        md.append("The twenty magic categories of specification 8.4, read from each card's effects (the scheme of"
                + " `Wave4PackTest.categories`: a card can fall into several). Before Wave 4 the 44 cards lacked five"
                + " categories; the new universal cards fill them.\n\n| Category | Universal cards | Faction cards |"
                + " Total |\n|---|---|---|---|\n");
        for (String category : Wave4PackTest.TWENTY_CATEGORIES) {
            Set<String> universal = new TreeSet<>();
            Set<String> faction = new TreeSet<>();
            for (SourceDefinition magic : wave.magic()) {
                if (Wave4PackTest.categories(magic).contains(category)) {
                    (magic.faction() == null ? universal : faction).add(magic.name());
                }
            }
            md.append("| ").append(category).append(" | ").append(String.join(", ", universal)).append(" | ")
                    .append(String.join(", ", faction)).append(" | ").append(universal.size() + faction.size())
                    .append(" |\n");
        }
        return md.toString();
    }

    private static String events(ContentRuleset wave, JsonNode notes) {
        StringBuilder md = new StringBuilder("# Wave 4 battlefield events\n\n").append(BANNER);
        md.append("Thirty-six events: 8 universal stat, 12 faction (exactly one per faction), 10 special mechanic and"
                + " 6 high-risk. The approved event rules are unchanged: an event lasts one duel; the first event of a"
                + " set is drawn at random by the server; after each duel the loser chooses one of two distinct"
                + " events, never the event of the duel just played (older events may return); events are public"
                + " before anyone commits and are not part of any deck. Random outcomes are listed with their chances"
                + " in the rules text, drawn by the server only after both players committed, once per fighter, and"
                + " recorded in the duel log, so a retry, reload or replay never draws again. Suppression by an event"
                + " is symmetric; the counter-cycle reversal lasts its own duel only.\n\n");
        for (String category : EVENT_CATEGORIES) {
            md.append("## ").append(category).append("\n\n| Event | Tags | Rules text | Decision it creates | Fairness |"
                    + " Wave |\n|---|---|---|---|---|---|\n");
            for (SourceDefinition event : wave.events()) {
                if (!event.category().equals(category)) {
                    continue;
                }
                JsonNode note = notes.get("events").get(event.id());
                md.append("| **").append(event.name()).append("** `").append(event.id()).append("` | ")
                        .append(String.join(", ", event.tags().stream().sorted().toList())).append(" | ")
                        .append(cell(RulesText.of(event))).append(" | ")
                        .append(cell(note.get("decision").asString())).append(" | ")
                        .append(cell(note.get("fairness").asString())).append(" | ")
                        .append(note.get("retained").asBoolean() ? (note.has("change") ? "retained, **changed**"
                                : "retained, unchanged") : "4 (new)").append(" |\n");
            }
            md.append('\n');
        }
        md.append("## Changed retained events\n\n");
        for (SourceDefinition event : wave.events()) {
            JsonNode note = notes.get("events").get(event.id());
            if (note.has("change")) {
                md.append("- **").append(event.name()).append("**: ").append(note.get("change").asString())
                        .append(" Now: ").append(RulesText.of(event)).append('\n');
            }
        }
        md.append("\n## Faction events\n\n| Faction | Event |\n|---|---|\n");
        for (String faction : FACTIONS) {
            wave.events().stream().filter(e -> e.category().equals("faction")
                            && Wave4PackTest.favouredFaction(e).equals(faction))
                    .forEach(e -> md.append("| ").append(faction).append(" | ").append(e.name()).append(" |\n"));
        }
        return md.toString();
    }

    private static String chains(ContentRuleset wave, JsonNode notes) {
        StringBuilder md = new StringBuilder("# The twenty-four chains\n\n").append(BANNER);
        md.append("A chain is the battle order of the last three fighters played; it replaces the pair of its last"
                + " two factions and must be stronger than that pair (specification 10, ADR-0008). The 22 approved"
                + " chains are unchanged; Wave 4 adds the last two, both three-faction chains for the factions with"
                + " the fewest chains.\n\n| Chain | Order | Factions | Rules text | Wave |\n|---|---|---|---|---|\n");
        Set<String> fresh = new TreeSet<>(Wave4PackTest.newChainIds().toList());
        for (SourceDefinition synergy : wave.synergies()) {
            if (wave.synergyShapes().get(synergy.id()) instanceof SynergyShape.Chain c) {
                md.append("| **").append(synergy.name()).append("** `").append(synergy.id()).append("` | ")
                        .append(String.join(" → ", c.factions())).append(" | ").append(c.distinctFactions())
                        .append(" | ").append(cell(RulesText.of(wave, synergy))).append(" | ")
                        .append(fresh.contains(synergy.id()) ? "4 (new)" : "1–3").append(" |\n");
            }
        }
        md.append("\n## Participation per faction\n\n| Faction | Chains before Wave 4 | Chains now |\n|---|---|---|\n");
        for (String faction : FACTIONS) {
            long now = 0;
            long before = 0;
            for (SourceDefinition synergy : wave.synergies()) {
                if (wave.synergyShapes().get(synergy.id()) instanceof SynergyShape.Chain c
                        && c.factions().contains(faction)) {
                    now++;
                    if (!fresh.contains(synergy.id())) {
                        before++;
                    }
                }
            }
            md.append("| ").append(faction).append(" | ").append(before).append(" | ").append(now).append(" |\n");
        }
        md.append("\n## Design notes for the new chains\n\n");
        for (String id : fresh) {
            md.append("- **").append(synergy(wave, id).name()).append("**: ").append(notes.get("chains").get(id)
                    .asString()).append('\n');
        }
        return md.toString();
    }

    private static String decks(ContentRuleset wave, JsonNode notes) {
        StringBuilder md = new StringBuilder("# E5 Wave 4 decks\n\n").append(BANNER);
        md.append("Legal decks of the pack: 21 characters and 8 magic each, no duplicates (`ContentValidator"
                + ".validateDeck`, checked by `Wave4CatalogExportTest`). Development matches and the CPU use the"
                + " pack's ready deck until E7. Stats are ATK / DEF / SPD.\n");
        for (Map.Entry<String, JsonNode> deck : notes.get("decks").properties()) {
            md.append("\n## ").append(deck.getKey()).append("\n\n").append(deck.getValue().get("description").asString())
                    .append("\n\n| # | Character | Id | Faction | Stats | Strength | Ability |\n|---|---|---|---|---|---|---|\n");
            int n = 1;
            for (String id : strings(deck.getValue().get("characterIds"))) {
                CharacterCard card = wave.character(id).orElseThrow();
                md.append("| ").append(n++).append(" | ").append(card.name()).append(" | `").append(id).append("` | ")
                        .append(card.faction()).append(" | ").append(card.stats().getAttack()).append(" / ")
                        .append(card.stats().getDefense()).append(" / ").append(card.stats().getSpeed()).append(" | ")
                        .append(card.strength().name()).append(" | ").append(card.ability().name()).append(" |\n");
            }
            md.append("\n| # | Magic | Id | Rules text |\n|---|---|---|---|\n");
            n = 1;
            for (String id : strings(deck.getValue().get("magicIds"))) {
                SourceDefinition magic = wave.magicCard(id).orElseThrow();
                md.append("| ").append(n++).append(" | ").append(magic.name()).append(" | `").append(id).append("` | ")
                        .append(cell(RulesText.of(magic))).append(" |\n");
            }
        }
        return md.toString();
    }

    private static void eventTable(StringBuilder md, ContentRuleset wave) {
        md.append("| Event | Category | Rules text |\n|---|---|---|\n");
        for (SourceDefinition event : wave.events()) {
            md.append("| **").append(event.name()).append("** `").append(event.id()).append("` | ")
                    .append(event.category()).append(" | ").append(cell(RulesText.of(event))).append(" |\n");
        }
    }

    private static SourceDefinition synergy(ContentRuleset wave, String id) {
        return wave.synergies().stream().filter(s -> s.id().equals(id)).findFirst().orElseThrow();
    }

    private static List<String> strings(JsonNode array) {
        List<String> values = new ArrayList<>();
        array.forEach(value -> values.add(value.asString()));
        return values;
    }

    private static String cell(String text) {
        return text.replace("|", "\\|").replace("\n", " ");
    }
}
