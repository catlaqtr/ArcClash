package com.arcclash.backend.ruleset.development;

import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.content.RulesText;
import com.arcclash.backend.game.v3.model.PartnershipMap;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SynergyShape;
import com.arcclash.backend.game.v3.synergy.ShapedSynergy;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.ruleset.RulesetRejectedException;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * The 24 E7 CPU decks of {@code dev-e5-wave4} (expansion specification 12.6): legal, one per approved
 * partnership, every faction primary in exactly four, and the generated sheet
 * {@code docs/expansion/content/cpu-decks.md} matches them (regenerate with
 * {@code -Darcclash.cpudecks.write=true}).
 */
class CpuDecksTest {
    static final Path SHEET = Path.of("..", "docs", "expansion", "content", "cpu-decks.md");

    static DevelopmentPack pack() throws IOException {
        String base = "/content/development/" + Wave4PackTest.ID + "/";
        return DevelopmentPack.read(DevelopmentPackTest.resource(base + "ruleset.json"),
                DevelopmentPackTest.resource(base + "pack.json"), DevelopmentPackTest.resource(base + "cpu-decks.json"));
    }

    @Test
    void thereIsOneLegalDeckPerApprovedPartnershipAndEveryFactionIsPrimaryInFour() throws IOException {
        DevelopmentPack pack = pack();
        assertThat(pack.contentHash()).as("the CPU decks never change the ruleset")
                .isEqualTo(Wave4PackTest.pack().contentHash());
        List<CpuDeck> decks = pack.cpuDecks();
        assertThat(decks).hasSize(24);
        Set<List<String>> partnerships = new LinkedHashSet<>();
        Map<String, Integer> primary = new TreeMap<>();
        for (CpuDeck deck : decks) {
            assertThat(deck.deck().characterIds()).hasSize(21).doesNotHaveDuplicates();
            assertThat(deck.deck().magicIds()).hasSize(8).doesNotHaveDuplicates();
            assertThat(PartnershipMap.EXPANSION_1.arePartners(deck.primaryFactions().get(0),
                    deck.primaryFactions().get(1))).isTrue();
            partnerships.add(deck.primaryFactions().stream().sorted().toList());
            deck.primaryFactions().forEach(f -> primary.merge(f, 1, Integer::sum));
        }
        assertThat(partnerships).hasSize(24);
        assertThat(primary).hasSize(12).allSatisfy((faction, count) -> assertThat(count).as(faction).isEqualTo(4));
        assertThat(decks.stream().map(CpuDeck::archetype).distinct().count()).isGreaterThanOrEqualTo(6);
        assertThat(decks.stream().map(CpuDeck::suggestedPersonality).distinct().count()).isEqualTo(6);
    }

    @Test
    void theDecksAreBalancedAcrossArchetypesAndCarryOnlyMagicTheirFightersCanUse() throws IOException {
        DevelopmentPack pack = pack();
        Map<String, String> factionOf = pack.ruleset().characters().stream()
                .collect(Collectors.toMap(CharacterCard::id, CharacterCard::faction));
        Map<String, SourceDefinition> magic = pack.ruleset().magic().stream()
                .collect(Collectors.toMap(SourceDefinition::id, m -> m));
        Map<String, Integer> archetypes = new TreeMap<>();
        Map<String, Set<String>> archetypesOfFaction = new TreeMap<>();
        for (CpuDeck deck : pack.cpuDecks()) {
            archetypes.merge(deck.archetype(), 1, Integer::sum);
            deck.primaryFactions().forEach(f -> archetypesOfFaction.computeIfAbsent(f, k -> new LinkedHashSet<>())
                    .add(deck.archetype()));
            Map<String, Long> counts = deck.deck().characterIds().stream()
                    .collect(Collectors.groupingBy(factionOf::get, Collectors.counting()));
            long primary = deck.primaryFactions().stream().mapToLong(f -> counts.getOrDefault(f, 0L)).sum();
            assertThat(primary).as(deck.id() + " primary characters").isGreaterThanOrEqualTo(16);
            assertThat(counts.keySet()).as(deck.id() + " factions").hasSizeLessThanOrEqualTo(3);
            for (String id : deck.deck().magicIds()) {
                String faction = magic.get(id).faction();
                if (faction != null) {
                    // Faction magic is usable only by its own faction: at least four of its fighters in the deck.
                    assertThat(counts.getOrDefault(faction, 0L)).as(deck.id() + " " + id).isGreaterThanOrEqualTo(4);
                }
            }
        }
        assertThat(archetypes).as("each archetype in three decks").hasSize(8)
                .allSatisfy((archetype, count) -> assertThat(count).as(archetype).isEqualTo(3));
        assertThat(archetypesOfFaction).as("a faction's four decks have four archetypes")
                .allSatisfy((faction, set) -> assertThat(set).as(faction).hasSize(4));
    }

    @Test
    void anIllegalCpuDeckIsRefused() throws IOException {
        ContentRuleset wave = Wave4PackTest.WAVE;
        String json = DevelopmentPackTest.resource("/content/development/" + Wave4PackTest.ID + "/cpu-decks.json");
        String duplicated = json.replaceFirst("\"knight_", "\"ninja_shadow_blade\", \"knight_x_");
        assertThatThrownBy(() -> CpuDeck.readAll(wave, duplicated)).isInstanceOf(RulesetRejectedException.class);
        assertThatThrownBy(() -> CpuDeck.readAll(wave, "{\"decks\": 3}")).isInstanceOf(RulesetRejectedException.class);
        String twice = json.replaceFirst("\"id\": \"cpu-beast-dragon\"", "\"id\": \"cpu-beast-celestial\"");
        assertThatThrownBy(() -> CpuDeck.readAll(wave, twice)).hasMessageContaining("defined twice");
        String notPartners = json.replaceFirst("\"Beast\",\\s*\"Celestial\"", "\"Beast\", \"Ninja\"");
        assertThatThrownBy(() -> CpuDeck.readAll(wave, notPartners)).hasMessageContaining("partnership");
    }

    @Test
    void theCommittedSheetMatchesTheDecks() throws IOException {
        String sheet = sheet(pack());
        if (Boolean.getBoolean("arcclash.cpudecks.write")) {
            Files.writeString(SHEET, sheet, StandardCharsets.UTF_8);
        }
        assertThat(Files.exists(SHEET)).as("run with -Darcclash.cpudecks.write=true to create " + SHEET).isTrue();
        assertThat(Files.readString(SHEET, StandardCharsets.UTF_8).replace("\r\n", "\n"))
                .as("regenerate %s with -Darcclash.cpudecks.write=true", SHEET).isEqualTo(sheet);
    }

    // ------------------------------------------------------------ the sheet

    static String sheet(DevelopmentPack pack) {
        ContentRuleset wave = pack.ruleset();
        SynergyCatalog catalog = SynergyCatalog.from(wave);
        StringBuilder md = new StringBuilder("# E7 CPU decks\n\n");
        md.append("> **Approved by the owner on 2026-12-13 as development content (specification 0.1 E7-A4),"
                + " unchanged, subject to future comprehensive balancing.**"
                + " Generated from `backend/src/main/resources/content/development/dev-e5-wave4/cpu-decks.json` by"
                + " `CpuDecksTest`; do not edit by hand. The decks are not part of the ruleset (its content hash is"
                + " unchanged); a match pins the chosen deck's card list, so editing a deck never changes an existing"
                + " match.\n\n");
        md.append("One legal deck (21 unique characters, 8 unique magic cards) per approved partnership: the"
                + " partnership's two factions are the primary factions (at least 16 of the 21 characters), and"
                + " some decks add a few cards of a third faction. Every faction is a primary faction in exactly four"
                + " decks, and its four decks have four different archetypes. The CPU never knows the player's deck;"
                + " a player who chooses a CPU deck knows it (decision E7-D9).\n\n");
        md.append("These composition conventions (at least 16 primary-faction characters, at most three factions,"
                + " faction magic backed by at least four of its fighters, each archetype in three decks) belong to"
                + " these prebuilt CPU decks only. They are not deck rules: player-created decks keep the"
                + " unrestricted rules (21 + 8 unique cards, no composition restriction; specification 12.5)."
                + " The findings recorded for E10 are in `docs/expansion/cpu/balance-backlog.md`.\n\n");
        md.append("## Overview\n\n| Deck | Primary factions | Splash | Archetype | Suggested personality |"
                + " Intended chain |\n|---|---|---|---|---|---|\n");
        for (CpuDeck deck : pack.cpuDecks()) {
            md.append("| [").append(deck.name()).append("](#").append(deck.id()).append(") `").append(deck.id())
                    .append("` | ").append(String.join(" + ", deck.primaryFactions())).append(" | ")
                    .append(deck.splashFaction() == null ? "—" : deck.splashFaction()).append(" | ")
                    .append(deck.archetype()).append(" | ").append(deck.suggestedPersonality().displayName())
                    .append(" | ").append(deck.intendedChain() == null ? "—" : synergy(wave, deck.intendedChain()).name())
                    .append(" |\n");
        }
        Map<String, List<String>> byFaction = new TreeMap<>();
        pack.cpuDecks().forEach(d -> d.primaryFactions().forEach(f ->
                byFaction.computeIfAbsent(f, k -> new java.util.ArrayList<>()).add(d.archetype())));
        md.append("\n## Primary factions\n\n| Faction | Decks | Archetypes |\n|---|---|---|\n");
        byFaction.forEach((faction, archetypes) -> md.append("| ").append(faction).append(" | ")
                .append(archetypes.size()).append(" | ").append(String.join(", ", archetypes)).append(" |\n"));

        for (CpuDeck deck : pack.cpuDecks()) {
            md.append("\n## <a id=\"").append(deck.id()).append("\"></a>").append(deck.name()).append("\n\n");
            md.append("- **Id:** `").append(deck.id()).append("`\n")
                    .append("- **Primary factions:** ").append(String.join(", ", deck.primaryFactions()))
                    .append(deck.splashFaction() == null ? "" : "; splash: " + deck.splashFaction()).append("\n")
                    .append("- **Archetype:** ").append(deck.archetype()).append("\n")
                    .append("- **Suggested personality:** ").append(deck.suggestedPersonality().displayName())
                    .append("\n- **Theme:** ").append(deck.theme()).append("\n")
                    .append("- **Strengths:** ").append(deck.strengths()).append("\n")
                    .append("- **Weaknesses:** ").append(deck.weaknesses()).append("\n")
                    .append("- **Intended combinations:** ").append(deck.combinations()).append("\n\n");
            List<CharacterCard> characters = deck.deck().characterIds().stream()
                    .map(id -> wave.character(id).orElseThrow()).toList();
            Map<String, Long> counts = characters.stream()
                    .collect(Collectors.groupingBy(CharacterCard::faction, TreeMap::new, Collectors.counting()));
            md.append("Characters by faction: ").append(counts.entrySet().stream()
                    .map(e -> e.getKey() + " " + e.getValue()).collect(Collectors.joining(", "))).append(".\n\n");
            md.append("| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |\n"
                    + "|---|---|---|---|---|---|---|---|\n");
            for (CharacterCard card : characters) {
                md.append("| **").append(card.name()).append("** `").append(card.id()).append("` | ")
                        .append(card.faction()).append(" | ").append(card.stats().getAttack()).append(" | ")
                        .append(card.stats().getDefense()).append(" | ").append(card.stats().getSpeed()).append(" | ")
                        .append(card.stats().getAttack() + card.stats().getDefense() + card.stats().getSpeed())
                        .append(" | ").append(card.strength()).append(" | ").append(cell(RulesText.of(card)))
                        .append(" |\n");
            }
            md.append("\n| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |\n"
                    + "|---|---|---|---|---|\n");
            for (String id : deck.deck().magicIds()) {
                SourceDefinition magic = wave.magicCard(id).orElseThrow();
                long users = magic.faction() == null ? characters.size()
                        : characters.stream().filter(c -> c.faction().equals(magic.faction())).count();
                md.append("| **").append(magic.name()).append("** `").append(id).append("` | ")
                        .append(magic.category()).append(" | ").append(magic.faction() == null ? "universal" : magic.faction())
                        .append(" | ").append(users).append(" of 21 | ").append(cell(RulesText.of(magic))).append(" |\n");
            }
            Set<String> factions = counts.keySet();
            md.append("\nSynergies the deck can reach (it still has to draft and order them):\n\n");
            for (Map.Entry<String, Long> faction : counts.entrySet()) {
                String tiers = java.util.Arrays.stream(SynergyShape.Tier.values())
                        .filter(t -> faction.getValue() >= t.minimumCount())
                        .map(t -> catalog.tier(faction.getKey(), t).map(s -> s.source().name()).orElse(null))
                        .filter(java.util.Objects::nonNull).collect(Collectors.joining(", "));
                if (!tiers.isEmpty()) {
                    md.append("- **").append(faction.getKey()).append(" tiers:** ").append(tiers).append("\n");
                }
            }
            List<String> pairs = catalog.synergies().stream()
                    .filter(s -> s.shape() instanceof SynergyShape.Pair p && factions.contains(p.from())
                            && factions.contains(p.to()))
                    .map(s -> s.source().name() + " (" + String.join(" → ", s.shape().factions()) + ")").toList();
            md.append("- **Pairs:** ").append(pairs.isEmpty() ? "none" : String.join("; ", pairs)).append("\n");
            List<String> chains = catalog.synergies().stream()
                    .filter(s -> s.shape() instanceof SynergyShape.Chain && factions.containsAll(s.shape().factions()))
                    .map(s -> (s.source().id().equals(deck.intendedChain()) ? "**" + s.source().name() + "** (intended)"
                            : s.source().name()) + " (" + String.join(" → ", s.shape().factions()) + ")").toList();
            md.append("- **Chains:** ").append(chains.isEmpty() ? "none" : String.join("; ", chains)).append("\n");
            List<String> partnerships = catalog.synergies().stream()
                    .filter(s -> s.shape() instanceof SynergyShape.Partnership p && factions.contains(p.first())
                            && factions.contains(p.second()))
                    .map(s -> s.source().name()).distinct().toList();
            md.append("- **Partnerships:** ").append(String.join("; ", partnerships)).append("\n");
        }
        return md.toString();
    }

    private static SourceDefinition synergy(ContentRuleset wave, String id) {
        return wave.synergies().stream().filter(s -> s.id().equals(id)).findFirst().orElseThrow();
    }

    private static String cell(String text) {
        return text.replace("|", "\\|").replace("\n", " ");
    }
}
