package com.arcclash.backend.simulation;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ArrayNode;
import tools.jackson.databind.node.ObjectNode;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Named balance experiments on the Wave 1 baseline (E5 wave 1, the owner's review of R1–R8). Each
 * variant rewrites values of the baseline ruleset JSON in memory, for simulation only: the
 * development pack and the committed baseline are never changed. Only content values change (stats,
 * strength classes, effect amounts); thresholds, deck rules, the Duel Power formula, the counter cycle
 * and bonus and the tie-break are rules and are not touched.
 */
final class Wave1Variants {

    private static final JsonMapper JSON = JsonMapper.builder().build();
    private static final String A = "ATTACK";
    private static final String D = "DEFENSE";
    private static final String S = "SPEED";

    /** Every variant by name, in a stable order. */
    static final Map<String, Consumer<ObjectNode>> ALL = new LinkedHashMap<>();

    static {
        // R1 — Knight walls.
        ALL.put("R1", r -> {
            stats(r, "knight_stone_wall", 4, 10, 5, "MODERATE");
            stats(r, "knight_iron_charger", 7, 7, 7, "WEAK");
            stats(r, "knight_shield_maiden", 6, 8, 7, "WEAK");
            synergy(r, "knight-guard-iii", stat(D, 2));
            synergy(r, "unbroken-line", stat(D, 3));
        });
        // R2 — WEAK cards capped at 21.
        ALL.put("R2", r -> {
            stats(r, "pirate_cutlass_brawler", 8, 7, 6, "WEAK");
            stats(r, "mage_arcane_scholar", 8, 6, 7, "WEAK");
            stats(r, "ninja_night_hawk", 7, 6, 8, "WEAK");
            stats(r, "knight_iron_charger", 7, 7, 7, "WEAK");
        });
        // R3 options — same-faction dominance.
        ALL.put("T3", r -> { // tier III one point lower (equal in points to tier II)
            synergy(r, "ninja-pack-iii", stat(A, 2));
            synergy(r, "pirate-crew-iii", stat(A, 2));
            synergy(r, "knight-guard-iii", multi(A, 1, D, 1));
            synergy(r, "mage-circle-iii", multi(A, 1, D, 1), "{\"kind\":\"AMPLIFY\",\"scope\":\"OWN_MAGIC\",\"amount\":1}");
        });
        ALL.put("SF", r -> { // same-faction pairs and chains one point lower
            synergy(r, "shadow-relay", stat(A, 1));
            synergy(r, "boarding-wave", stat(A, 1));
            synergy(r, "shield-wall", stat(D, 1));
            synergy(r, "arcane-resonance", stat(A, 1));
            synergy(r, "hundred-shadows", multi(A, 1, S, 1));
            synergy(r, "full-broadside", stat(A, 2));
            synergy(r, "unbroken-line", stat(D, 2));
            synergy(r, "grand-ritual", multi(A, 1, D, 1));
        });
        ALL.put("CF", r -> { // cross-faction partnerships, pairs and chains one point higher
            synergy(r, "raiders-accord-ninja", stat(A, 2));
            synergy(r, "raiders-accord-pirate", multi(A, 1, S, 1));
            synergy(r, "warded-arcanum-knight", multi(A, 1, D, 1));
            synergy(r, "warded-arcanum-mage", multi(A, 1, D, 1));
            synergy(r, "surprise-raid", stat(A, 3));
            synergy(r, "tide-ambush", multi(A, 2, S, 1));
            synergy(r, "warded-charge", stat(D, 3));
            synergy(r, "shielded-casting", stat(A, 3));
            synergy(r, "hit-and-run", multi(A, 3, S, 1));
            synergy(r, "spellguard-formation", multi(A, 2, D, 3));
            synergy(r, "arcane-ambush", stat(A, 4));
            synergy(r, "silent-vanguard", multi(A, 3, D, 1));
        });
        // R4 — negation cards.
        ALL.put("R4", r -> {
            stats(r, "mage_void_oracle", 5, 6, 5, "EXCEPTIONAL");
            ability(r, "mage_void_oracle", "{\"kind\":\"SUPPRESS\",\"scope\":\"OPPONENT_ABILITY\"}", stat(D, 2));
            ability(r, "pirate_sea_witch", "{\"kind\":\"SUPPRESS\",\"scope\":\"OPPONENT_MAGIC\"}", stat(A, 1));
            ability(r, "mage_hex_binder", "{\"kind\":\"SUPPRESS\",\"scope\":\"OPPONENT_ABILITY\"}", stat(A, 1));
        });
        // R5 — abilities that rarely act.
        ALL.put("R5", r -> {
            ability(r, "mage_flame_weaver", "{\"kind\":\"AMPLIFY\",\"scope\":\"OWN_MAGIC\",\"amount\":2}", stat(A, 1));
            ability(r, "ninja_kage_master",
                    "{\"kind\":\"STAT_CHANGE\",\"target\":\"SELF\",\"stat\":\"ATTACK\",\"amount\":{\"base\":0,"
                            + "\"perUnit\":1,\"scale\":\"OWN_ROSTER_FACTION_COUNT\",\"faction\":\"Ninja\"}}");
            stats(r, "knight_vow_keeper", 5, 7, 4, "EXCEPTIONAL");
            ability(r, "knight_vow_keeper", "{\"kind\":\"SHIELD\",\"charges\":1}", stat(D, 3));
            ability(r, "pirate_powder_monkey", stat(D, -3).replace("\"SELF\"", "\"OPPONENT\""));
        });
        // R6 — strongest faction magic.
        ALL.put("R6", r -> {
            magic(r, "pirate-plunder", "{\"kind\":\"STAT_STEAL\",\"stat\":\"ATTACK\",\"amount\":2}");
            magic(r, "knight-rally-banner", "{\"kind\":\"STAT_CHANGE\",\"target\":\"SELF\",\"stat\":\"DEFENSE\","
                    + "\"amount\":{\"base\":0,\"perUnit\":1,\"scale\":\"OWN_ROSTER_FACTION_COUNT\",\"faction\":\"Knight\"}}");
        });
        // Second iteration after the first comparison.
        ALL.put("R1b", r -> { // R1 without the tier III change (T3 covers it) and Iron Charger keeps DEF highest
            stats(r, "knight_stone_wall", 4, 10, 5, "MODERATE");
            stats(r, "knight_iron_charger", 7, 8, 6, "WEAK");
            stats(r, "knight_shield_maiden", 6, 8, 7, "WEAK");
            synergy(r, "unbroken-line", stat(D, 3));
        });
        ALL.put("R2b", r -> { // only the two over-performing WEAK cards
            stats(r, "pirate_cutlass_brawler", 8, 7, 6, "WEAK");
            stats(r, "mage_arcane_scholar", 8, 6, 7, "WEAK");
        });
        ALL.put("CF2", r -> { // cross-faction pairs and chains one point higher; partnerships unchanged
            synergy(r, "surprise-raid", stat(A, 3));
            synergy(r, "tide-ambush", multi(A, 2, S, 1));
            synergy(r, "warded-charge", stat(D, 3));
            synergy(r, "shielded-casting", stat(A, 3));
            synergy(r, "hit-and-run", multi(A, 3, S, 1));
            synergy(r, "spellguard-formation", multi(A, 2, D, 3));
            synergy(r, "arcane-ambush", stat(A, 4));
            synergy(r, "silent-vanguard", multi(A, 3, D, 1));
        });
        ALL.put("R5b", r -> { // R5 with Kage Master keeping its second clause (+2 ATK after a Ninja)
            ability(r, "mage_flame_weaver", "{\"kind\":\"AMPLIFY\",\"scope\":\"OWN_MAGIC\",\"amount\":2}", stat(A, 1));
            ObjectNode first = (ObjectNode) find(r, "characters", "ninja_kage_master").get("ability").get("clauses").get(0)
                    .get("effects").get(0);
            first.put("stat", A);
            stats(r, "knight_vow_keeper", 5, 7, 4, "EXCEPTIONAL");
            ability(r, "knight_vow_keeper", "{\"kind\":\"SHIELD\",\"charges\":1}", stat(D, 3));
            ability(r, "pirate_powder_monkey", stat(D, -3).replace("\"SELF\"", "\"OPPONENT\""));
        });
        // The candidate package for the next iteration (order matters: later variants win).
        ALL.put("PKG", r -> List.of("T3", "SF", "CF2", "R1b", "R2b", "R4", "R5b", "R6", "R8")
                .forEach(name -> ALL.get(name).accept(r)));
        // ---------------------------------------------------- balance iteration 1 (owner, 2026-12-10)
        ALL.put("R6p", r -> magic(r, "pirate-plunder", "{\"kind\":\"STAT_STEAL\",\"stat\":\"ATTACK\",\"amount\":2}"));
        // The approved first iteration: R1b, R2b and the Plunder part of R6. dev-e5-wave1 is exactly this.
        ALL.put("I1", r -> List.of("R1b", "R2b", "R6p").forEach(name -> ALL.get(name).accept(r)));
        // R3 B: tier III keeps exactly one point (Mage: one point and amplify) over tier II, so it stays
        // stronger than tier II (T3 above made them equal), but the point above tier II moves off the
        // faction's main attacking stat. Knight's extra point (ATK) is already off its main stat.
        ALL.put("T3b", r -> {
            synergy(r, "ninja-pack-iii", "{\"kind\":\"MULTI_STAT_CHANGE\",\"target\":\"SELF\",\"amounts\":"
                    + "{\"ATTACK\":1,\"DEFENSE\":1,\"SPEED\":1}}");
            synergy(r, "pirate-crew-iii", multi(A, 2, S, 1));
            synergy(r, "mage-circle-iii", multi(A, 1, D, 2), "{\"kind\":\"AMPLIFY\",\"scope\":\"OWN_MAGIC\",\"amount\":1}");
        });
        // R3 C: cross-faction pairs one point higher; partnerships unchanged; a chain rises only where it
        // would otherwise not be worth more than the pair it replaces (specification 10): Hit and Run
        // replaces Tide Ambush, Arcane Ambush Surprise Raid, Silent Vanguard Shielded Casting.
        // Spellguard Formation (ATK +1 DEF +3) stays above Warded Charge (DEF +3) unchanged.
        ALL.put("CP", r -> {
            synergy(r, "surprise-raid", stat(A, 3));
            synergy(r, "tide-ambush", multi(A, 2, S, 1));
            synergy(r, "warded-charge", stat(D, 3));
            synergy(r, "shielded-casting", stat(A, 3));
            synergy(r, "hit-and-run", multi(A, 3, S, 1));
            synergy(r, "arcane-ambush", stat(A, 4));
            synergy(r, "silent-vanguard", multi(A, 3, D, 1));
        });
        // Void Oracle probes: its double negation stays; only the stat budget changes.
        ALL.put("VOa", r -> stats(r, "mage_void_oracle", 5, 6, 5, "EXCEPTIONAL"));
        ALL.put("VOb", r -> stats(r, "mage_void_oracle", 5, 7, 4, "EXCEPTIONAL"));
        ALL.put("VOc", r -> stats(r, "mage_void_oracle", 6, 6, 4, "EXCEPTIONAL"));
        ALL.put("VOd", r -> stats(r, "mage_void_oracle", 5, 7, 5, "STRONG"));
        // R7 — Ninja tier I (measured only; the recommendation is to wait for human playtests).
        ALL.put("R7", r -> synergy(r, "ninja-pack-i", stat(A, 1)));
        // R8 — Aegis.
        ALL.put("R8", r -> magic(r, "knight-aegis", "{\"kind\":\"SHIELD\",\"charges\":1}", stat(D, 2)));
        // R5c — R5b without its Kage Master change: the owner keeps Kage Master unchanged until a
        // better proposal exists (2026-12-10).
        ALL.put("R5c", r -> {
            ability(r, "mage_flame_weaver", "{\"kind\":\"AMPLIFY\",\"scope\":\"OWN_MAGIC\",\"amount\":2}", stat(A, 1));
            stats(r, "knight_vow_keeper", 5, 7, 4, "EXCEPTIONAL");
            ability(r, "knight_vow_keeper", "{\"kind\":\"SHIELD\",\"charges\":1}", stat(D, 3));
            ability(r, "pirate_powder_monkey", stat(D, -3).replace("\"SELF\"", "\"OPPONENT\""));
        });
        // The held candidates of 2026-12-10 on top of iteration 1, as one experimental pack: Void Oracle
        // 5/7/5 reclassified STRONG (the owner's requested version, its double negation unchanged).
        ALL.put("HC", r -> List.of("I1", "VOd", "R5c", "R8").forEach(name -> ALL.get(name).accept(r)));
        // The first held-candidates pack, with Void Oracle 5/7/4 EXCEPTIONAL, kept for comparison.
        ALL.put("HCb", r -> List.of("I1", "VOb", "R5c", "R8").forEach(name -> ALL.get(name).accept(r)));
        // GG — the owner's naming correction (2026-12-10): Gold Tooth's ability is "Gilded Grab", so it
        // no longer shares its name with the Pirate magic card Plunder. Name only; nothing else changes.
        ALL.put("GG", r -> ((ObjectNode) find(r, "characters", "pirate_gold_tooth").get("ability"))
                .put("name", "Gilded Grab"));
    }

    private Wave1Variants() {
    }

    /** The baseline JSON with the named variants applied in order. */
    static String apply(String rulesetJson, List<String> names) {
        ObjectNode root = (ObjectNode) JSON.readTree(rulesetJson);
        for (String name : names) {
            Consumer<ObjectNode> variant = ALL.get(name);
            if (variant == null) {
                throw new IllegalArgumentException("unknown Wave 1 variant " + name + "; known: " + ALL.keySet());
            }
            variant.accept(root);
        }
        return JSON.writeValueAsString(root);
    }

    // ------------------------------------------------------------ editing helpers

    private static String stat(String stat, int amount) {
        return "{\"kind\":\"STAT_CHANGE\",\"target\":\"SELF\",\"stat\":\"" + stat + "\",\"amount\":" + amount + "}";
    }

    private static String multi(String first, int a, String second, int b) {
        return "{\"kind\":\"MULTI_STAT_CHANGE\",\"target\":\"SELF\",\"amounts\":{\"" + first + "\":" + a + ",\""
                + second + "\":" + b + "}}";
    }

    private static ObjectNode find(ObjectNode root, String array, String id) {
        for (JsonNode node : root.get(array)) {
            if (node.get("id").asString().equals(id)) {
                return (ObjectNode) node;
            }
        }
        throw new IllegalArgumentException("no " + array + " entry " + id);
    }

    private static void stats(ObjectNode root, String id, int attack, int defense, int speed, String strength) {
        ObjectNode card = find(root, "characters", id);
        ObjectNode stats = (ObjectNode) card.get("stats");
        stats.put("attack", attack);
        stats.put("defense", defense);
        stats.put("speed", speed);
        card.put("strength", strength);
    }

    /** Replaces a source's clauses by one unconditional clause with these effects. */
    private static void clauses(ObjectNode source, String... effects) {
        ArrayNode list = JSON.createArrayNode();
        for (String effect : effects) {
            list.add(JSON.readTree(effect));
        }
        ObjectNode clause = JSON.createObjectNode();
        clause.set("effects", list);
        ArrayNode clauses = JSON.createArrayNode();
        clauses.add(clause);
        source.set("clauses", clauses);
    }

    private static void synergy(ObjectNode root, String id, String... effects) {
        clauses(find(root, "synergies", id), effects);
    }

    private static void magic(ObjectNode root, String id, String... effects) {
        clauses(find(root, "magic", id), effects);
    }

    private static void ability(ObjectNode root, String id, String... effects) {
        clauses((ObjectNode) find(root, "characters", id).get("ability"), effects);
    }
}
