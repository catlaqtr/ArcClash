package com.arcclash.backend.simulation;

import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SynergyShape;
import com.arcclash.backend.ruleset.development.DevelopmentPack;
import com.arcclash.backend.simulation.V3SimulationRunner.Pairing;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;

import static com.arcclash.backend.simulation.V3Collector.*;

/**
 * Side-by-side comparison of Wave 1 experiment runs on identical seeds, strategies and decks
 * ({@link Wave1Simulation}). Pooled rates merge the six pairings; {@code synergy} and {@code random}
 * are the self-play pairings of those strategies. Brackets are cluster-robust 95% intervals
 * ({@link Estimate}); {@code n} is the number of trials. Measurement only.
 */
final class Wave1Comparison {

    static final List<String> FACTIONS = Wave1Simulation.FACTIONS;
    static final List<String> PROFILES = List.of("5", "4+1", "3+2", "3+1+1", "2+2+1");
    static final List<String> DECKS = List.of("duo", "pair-duo", "quad", "random", "ready");
    static final List<String> SYNERGIES = List.of("tier I", "tier II", "tier III", "partnership", "pair same-faction",
            "pair cross-faction", "chain 1-faction", "chain 2-faction", "chain 3-faction");
    static final List<String> CHAINS = List.of("chain 1-faction", "chain 2-faction", "chain 3-faction");
    static final List<String> OBSERVED = List.of("mage_void_oracle", "pirate_sea_witch", "mage_hex_binder",
            "ninja_paper_crane", "pirate_kraken_caller", "mage_alchemist", "ninja_ember_step", "ninja_kage_master",
            "knight_stone_wall");

    private Wave1Comparison() {
    }

    static String markdown(String base, long masterSeed, long seeds, Map<String, DevelopmentPack> packs,
                           Map<String, Map<Pairing, Metrics>> runs) {
        List<String> names = List.copyOf(runs.keySet());
        Map<String, Metrics> pooled = new LinkedHashMap<>();
        runs.forEach((name, run) -> {
            Metrics all = new Metrics();
            run.values().forEach(all::merge);
            pooled.put(name, all);
        });
        DevelopmentPack first = packs.get(names.getFirst());
        StringBuilder md = new StringBuilder("# Wave 1 experiments: comparison\n\n> Measurement only, on bot play;"
                + " experiments rewrite content values in memory and never change a pack (CLAUDE.md).\n\n");
        md.append("Base: `").append(base).append("`; master seed ").append(masterSeed).append("; ").append(seeds)
                .append(" seeds per pairing (").append(18 * seeds).append(" sets per run); identical decks, strategies"
                        + " and seeds in every run. Pooled = all six pairings merged; synergy = `v3-synergy` self-play;"
                        + " random = `v3-random` self-play. `a [b–c]` is a rate with its cluster-robust 95% interval;"
                        + " `n` counts trials (duels, sets or side-duels).\n\n");
        header(md, "Run", names);
        row(md, "content hash", names, n -> "`" + packs.get(n).contentHash().substring(0, 12) + "`");
        md.append('\n');

        section(md, "Faction duel win rate", names);
        for (String faction : FACTIONS) {
            row(md, faction + " pooled", names, n -> ci(pooled.get(n), DUEL_FACTION + faction));
            row(md, faction + " random", names, n -> ci(random(runs.get(n)), DUEL_FACTION + faction));
            row(md, faction + " synergy", names, n -> ci(synergy(runs.get(n)), DUEL_FACTION + faction));
        }
        row(md, "spread pooled (max − min)", names, n -> spread(pooled.get(n)));
        row(md, "spread random", names, n -> spread(random(runs.get(n))));
        row(md, "spread synergy", names, n -> spread(synergy(runs.get(n))));
        md.append('\n');

        section(md, "Roster profile (synergy self-play): set win rate, n sets", names);
        for (String profile : PROFILES) {
            row(md, profile, names, n -> ciN(synergy(runs.get(n)), SET_PROFILE + profile));
        }
        md.append('\n');
        section(md, "Roster profile (pooled): set win rate, n sets", names);
        for (String profile : PROFILES) {
            row(md, profile, names, n -> ciN(pooled.get(n), SET_PROFILE + profile));
        }
        md.append('\n');

        section(md, "Deck archetype set win rate (pooled): duo = partner factions, pair-duo = non-partner", names);
        for (String deck : DECKS) {
            row(md, deck, names, n -> ci(pooled.get(n), SET_DECK + deck));
        }
        md.append('\n');

        section(md, "Synergy win rate when selected, n side-duels", names);
        for (String type : SYNERGIES) {
            row(md, type + " pooled", names, n -> ciN(pooled.get(n), SYNERGY_WIN + type));
            row(md, type + " synergy", names, n -> ciN(synergy(runs.get(n)), SYNERGY_WIN + type));
        }
        md.append('\n');

        section(md, "Chain activation: share of side-duels with a chain active", names);
        for (String chain : CHAINS) {
            row(md, chain + " pooled", names, n -> ci(pooled.get(n), CHAIN_ACTIVE + chain));
            row(md, chain + " random", names, n -> ci(random(runs.get(n)), CHAIN_ACTIVE + chain));
            row(md, chain + " synergy", names, n -> ci(synergy(runs.get(n)), CHAIN_ACTIVE + chain));
        }
        md.append('\n');

        section(md, "Each chain and cross pair: win rate when selected (pooled), n side-duels", names);
        for (SourceDefinition synergy : first.ruleset().synergies()) {
            SynergyShape shape = first.ruleset().shapeOf(synergy.id()).orElse(null);
            if (shape instanceof SynergyShape.Chain || shape instanceof SynergyShape.Pair pair && !pair.sameFaction()) {
                row(md, synergy.name() + " (" + type(shape) + ")", names,
                        n -> ciN(pooled.get(n), SYNERGY_ID_WIN + synergy.id()));
            }
        }
        md.append('\n');

        section(md, "Strength classes and stances (duel win rate)", names);
        for (String strength : List.of("WEAK", "MODERATE", "STRONG", "EXCEPTIONAL")) {
            row(md, strength + " pooled", names, n -> ci(pooled.get(n), DUEL_STRENGTH + strength));
            row(md, strength + " random", names, n -> ci(random(runs.get(n)), DUEL_STRENGTH + strength));
        }
        for (String stance : List.of("ATTACK", "DEFENSE", "SPEED")) {
            row(md, stance + " pooled", names, n -> ci(pooled.get(n), DUEL_STANCE + stance));
        }
        md.append('\n');

        section(md, "Characters: duel win rate when played (pooled), n duels", names);
        for (CharacterCard card : first.ruleset().characters()) {
            row(md, card.name() + " (" + card.faction() + ")", names, n -> ciN(pooled.get(n), DUEL_CHARACTER + card.id()));
        }
        row(md, "characters outside 40–60% (informational, not a target)", names,
                n -> outside(pooled.get(n), packs.get(n)));
        md.append('\n');

        section(md, "Characters under observation: ability acted / decisive (pooled)", names);
        for (String id : OBSERVED) {
            row(md, id + " acted", names, n -> ci(pooled.get(n), ABILITY_ACTED + id));
            row(md, id + " decisive", names, n -> ciN(pooled.get(n), ABILITY_DECISIVE + id));
        }
        md.append('\n');

        section(md, "Magic: decisive rate when committed (pooled), n duels", names);
        for (SourceDefinition magic : first.ruleset().magic()) {
            row(md, magic.name() + (magic.faction() == null ? "" : " (" + magic.faction() + ")"), names,
                    n -> ciN(pooled.get(n), MAGIC_DECISIVE + magic.id()));
        }
        return md.toString();
    }

    // ------------------------------------------------------------ measures

    private static Metrics synergy(Map<Pairing, Metrics> run) {
        return selfPlay(run, "v3-synergy");
    }

    private static Metrics random(Map<Pairing, Metrics> run) {
        return selfPlay(run, "v3-random");
    }

    private static Metrics selfPlay(Map<Pairing, Metrics> run, String strategy) {
        return run.entrySet().stream().filter(e -> e.getKey().selfPlay() && e.getKey().first().id().equals(strategy))
                .map(Map.Entry::getValue).findFirst().orElseThrow();
    }

    private static String ci(Metrics m, String key) {
        Estimate e = m.estimate(key);
        return e == null ? "–" : String.format(Locale.ROOT, "%.1f [%.1f–%.1f]", 100 * e.value(), 100 * e.lower(),
                100 * e.upper());
    }

    private static String ciN(Metrics m, String key) {
        Estimate e = m.estimate(key);
        return e == null ? "– (n 0)" : ci(m, key) + " n " + e.trials();
    }

    private static String spread(Metrics m) {
        double max = 0;
        double min = 1;
        for (String faction : FACTIONS) {
            Estimate e = m.estimate(DUEL_FACTION + faction);
            max = Math.max(max, e.value());
            min = Math.min(min, e.value());
        }
        return String.format(Locale.ROOT, "%.1f pts", 100 * (max - min));
    }

    private static String outside(Metrics m, DevelopmentPack pack) {
        int count = 0;
        double best = 0;
        double worst = 1;
        for (CharacterCard card : pack.ruleset().characters()) {
            Estimate e = m.estimate(DUEL_CHARACTER + card.id());
            if (e == null) {
                continue;
            }
            best = Math.max(best, e.value());
            worst = Math.min(worst, e.value());
            if (e.value() < 0.40 || e.value() > 0.60) {
                count++;
            }
        }
        return String.format(Locale.ROOT, "%d (%.1f–%.1f%%)", count, 100 * worst, 100 * best);
    }

    // ------------------------------------------------------------ formatting

    private static void header(StringBuilder md, String first, List<String> names) {
        md.append("| ").append(first).append(" | ").append(String.join(" | ", names)).append(" |\n|---")
                .append("|---".repeat(names.size())).append("|\n");
    }

    private static void section(StringBuilder md, String title, List<String> names) {
        md.append("## ").append(title).append("\n\n");
        header(md, "Measure", names);
    }

    private static void row(StringBuilder md, String label, List<String> names, Function<String, String> value) {
        md.append("| ").append(label);
        names.forEach(n -> md.append(" | ").append(value.apply(n)));
        md.append(" |\n");
    }
}
