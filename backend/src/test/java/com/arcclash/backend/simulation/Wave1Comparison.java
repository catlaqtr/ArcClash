package com.arcclash.backend.simulation;

import com.arcclash.backend.ruleset.development.DevelopmentPack;
import com.arcclash.backend.simulation.V3SimulationRunner.Pairing;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;

import static com.arcclash.backend.simulation.V3Collector.*;

/**
 * Side-by-side comparison of Wave 1 experiment runs on identical seeds, strategies and decks
 * ({@link Wave1Simulation}). Pooled rates sum successes and trials over the six pairings; the
 * {@code synergy} columns are the synergy-seeking self-play. Measurement only.
 */
final class Wave1Comparison {

    static final List<String> FACTIONS = Wave1Simulation.FACTIONS;
    static final List<String> PROFILES = List.of("5", "4+1", "3+2", "3+1+1", "2+2+1");
    static final List<String> DECKS = List.of("duo", "pair-duo", "quad", "random", "ready");
    static final List<String> SYNERGIES = List.of("tier II", "tier III", "partnership", "pair same-faction",
            "pair cross-faction", "chain 1-faction", "chain 2-faction", "chain 3-faction");
    static final List<String> WATCHED = List.of("knight_stone_wall", "knight_iron_charger", "knight_shield_maiden",
            "knight_oathkeeper", "knight_dawn_sentinel", "knight_lionheart", "knight_bastion_warden",
            "knight_banner_bearer", "pirate_cutlass_brawler", "mage_arcane_scholar", "ninja_night_hawk",
            "mage_void_oracle", "pirate_sea_witch", "mage_hex_binder", "mage_flame_weaver", "ninja_kage_master",
            "knight_vow_keeper", "pirate_powder_monkey", "ninja_paper_crane", "ninja_ember_step");
    static final List<String> WATCHED_MAGIC = List.of("pirate-plunder", "knight-rally-banner", "knight-aegis",
            "spell-shield", "knight-hold-the-line", "mage-arcane-surge");

    private Wave1Comparison() {
    }

    static String markdown(String base, long masterSeed, long seeds, Map<String, DevelopmentPack> packs,
                           Map<String, Map<Pairing, Metrics>> runs) {
        List<String> names = List.copyOf(runs.keySet());
        StringBuilder md = new StringBuilder("# Wave 1 experiments: comparison\n\n> Measurement only, on bot play;"
                + " experiments rewrite content values in memory and never change the pack (CLAUDE.md).\n\n");
        md.append("Base: `").append(base).append("`; master seed ").append(masterSeed).append("; ").append(seeds)
                .append(" seeds per pairing (").append(18 * seeds).append(" sets per run); identical decks, strategies"
                        + " and seeds in every run. Pooled = all six pairings; synergy = `v3-synergy` self-play;"
                        + " random = `v3-random` self-play.\n\n");
        header(md, "Run", names);
        row(md, "content hash", names, n -> "`" + packs.get(n).contentHash().substring(0, 12) + "`");
        md.append('\n');

        section(md, "Faction duel win rate", names);
        for (String faction : FACTIONS) {
            row(md, faction + " pooled", names, n -> pooled(runs.get(n), DUEL_FACTION + faction));
            row(md, faction + " synergy", names, n -> rate(synergy(runs.get(n)), DUEL_FACTION + faction));
            row(md, faction + " random", names, n -> rate(random(runs.get(n)), DUEL_FACTION + faction));
        }
        row(md, "spread pooled (max − min)", names, n -> spread(runs.get(n), null));
        row(md, "spread synergy (max − min)", names, n -> spread(runs.get(n), "v3-synergy"));
        md.append('\n');

        section(md, "Roster profile (synergy self-play): set win rate (share of rosters)", names);
        for (String profile : PROFILES) {
            row(md, profile, names, n -> {
                Metrics m = synergy(runs.get(n));
                long rosters = m.counts.getOrDefault(ROSTER_PROFILE, Map.of()).getOrDefault(profile, 0L);
                long all = m.counts.getOrDefault(ROSTER_PROFILE, Map.of()).values().stream().mapToLong(Long::longValue).sum();
                return rate(m, SET_PROFILE + profile) + " (" + pct(rosters, all) + ")";
            });
        }
        md.append('\n');

        section(md, "Deck archetype set win rate (pooled)", names);
        for (String deck : DECKS) {
            row(md, deck, names, n -> pooled(runs.get(n), SET_DECK + deck));
        }
        md.append('\n');

        section(md, "Synergy win rate when selected (synergy self-play) and selections (pooled)", names);
        for (String type : SYNERGIES) {
            row(md, type, names, n -> rate(synergy(runs.get(n)), SYNERGY_WIN + type) + "; "
                    + runs.get(n).values().stream().mapToLong(m -> m.counts.getOrDefault(SYNERGY_SELECTED, Map.of())
                    .getOrDefault(type, 0L)).sum() + " sel.");
        }
        md.append('\n');

        section(md, "Strength classes and stances (duel win rate)", names);
        for (String strength : List.of("WEAK", "MODERATE", "STRONG", "EXCEPTIONAL")) {
            row(md, strength + " pooled", names, n -> pooled(runs.get(n), DUEL_STRENGTH + strength));
            row(md, strength + " random", names, n -> rate(random(runs.get(n)), DUEL_STRENGTH + strength));
        }
        for (String stance : List.of("ATTACK", "DEFENSE", "SPEED")) {
            row(md, stance + " pooled", names, n -> pooled(runs.get(n), DUEL_STANCE + stance));
        }
        md.append('\n');

        section(md, "Watched characters: duel win rate when played (pooled)", names);
        for (String id : WATCHED) {
            row(md, id, names, n -> pooled(runs.get(n), DUEL_CHARACTER + id));
        }
        row(md, "characters outside 40–60% (pooled)", names, n -> outside(runs.get(n), packs.get(n)));
        md.append('\n');

        section(md, "Watched magic: decisive rate (pooled)", names);
        for (String id : WATCHED_MAGIC) {
            row(md, id, names, n -> pooled(runs.get(n), MAGIC_DECISIVE + id));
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

    private static long[] sums(Map<Pairing, Metrics> run, String key) {
        long[] sums = new long[2];
        run.values().forEach(m -> {
            Metrics.RatioSums r = m.ratios.get(key);
            if (r != null) {
                sums[0] += r.numerator;
                sums[1] += r.denominator;
            }
        });
        return sums;
    }

    private static String pooled(Map<Pairing, Metrics> run, String key) {
        long[] s = sums(run, key);
        return s[1] == 0 ? "–" : pct(s[0], s[1]);
    }

    private static String rate(Metrics m, String key) {
        Metrics.RatioSums r = m.ratios.get(key);
        return r == null || r.denominator == 0 ? "–" : pct(r.numerator, r.denominator) + " (n " + r.denominator + ")";
    }

    private static String spread(Map<Pairing, Metrics> run, String selfPlay) {
        double max = 0;
        double min = 1;
        for (String faction : FACTIONS) {
            long[] s;
            if (selfPlay == null) {
                s = sums(run, DUEL_FACTION + faction);
            } else {
                Metrics.RatioSums r = selfPlay(run, selfPlay).ratios.get(DUEL_FACTION + faction);
                s = new long[] {r.numerator, r.denominator};
            }
            double value = (double) s[0] / s[1];
            max = Math.max(max, value);
            min = Math.min(min, value);
        }
        return String.format(Locale.ROOT, "%.1f pts", 100 * (max - min));
    }

    private static String outside(Map<Pairing, Metrics> run, DevelopmentPack pack) {
        int count = 0;
        double best = 0;
        double worst = 1;
        for (var card : pack.ruleset().characters()) {
            long[] s = sums(run, DUEL_CHARACTER + card.id());
            if (s[1] == 0) {
                continue;
            }
            double value = (double) s[0] / s[1];
            best = Math.max(best, value);
            worst = Math.min(worst, value);
            if (value < 0.40 || value > 0.60) {
                count++;
            }
        }
        return String.format(Locale.ROOT, "%d (%.1f–%.1f%%)", count, 100 * worst, 100 * best);
    }

    // ------------------------------------------------------------ formatting

    private static String pct(long part, long whole) {
        return whole == 0 ? "–" : String.format(Locale.ROOT, "%.1f%%", 100.0 * part / whole);
    }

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
