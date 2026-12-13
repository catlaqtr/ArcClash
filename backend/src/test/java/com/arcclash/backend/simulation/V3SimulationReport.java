package com.arcclash.backend.simulation;

import com.arcclash.backend.content.data.ContentDocuments;
import com.arcclash.backend.simulation.V3SimulationRunner.Config;
import com.arcclash.backend.simulation.V3SimulationRunner.Pairing;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import static com.arcclash.backend.simulation.SimulationReport.ci;
import static com.arcclash.backend.simulation.V3Collector.*;

/**
 * The report of simulation harness v2: a readable {@code report.md} and the complete measurements in
 * {@code metrics.json}. Both are deterministic for the same configuration (fixed key and field order,
 * integer sums underneath).
 *
 * <p>Every run on synthetic content says so at the top: synthetic outcomes measure the rules engine
 * and the harness, never the balance of the final game.
 */
final class V3SimulationReport {

    static final String DISCLAIMER = "Synthetic content: these numbers exercise the contract-v3 rules, the synergy"
            + " engine and the harness. They are not evidence about the balance of the real expansion, whose"
            + " cards and values are not written yet (specification 19).";

    static final String READING = "**Reading the numbers.** A set is one Quick Duel. Synergy measures count side-duels"
            + " (one side's fighter in one duel). *Decisive* means the winner changes when that side's own synergies"
            + " (all of them together) or its committed magic are removed, everything else equal: the same commitments"
            + " (nobody re-decides) and the duel's own random outcomes. A counterfactual that would need a random"
            + " outcome the duel never drew is not replayable; it is counted separately and left out of the decisive"
            + " rate, which therefore describes the replayable duels only. Win rates *when committed* or *with a"
            + " synergy* are associations shaped by when the strategies choose to play them, not causal effects.";

    private final Config config;
    private final Map<Pairing, Metrics> results;

    V3SimulationReport(Config config, Map<Pairing, Metrics> results) {
        this.config = config;
        this.results = results;
    }

    void write(Path directory) throws IOException {
        Files.createDirectories(directory);
        Files.writeString(directory.resolve("report.md"), markdown());
        Files.writeString(directory.resolve("metrics.json"), json());
    }

    // ================================================================ JSON

    String json() {
        Map<String, Object> root = new LinkedHashMap<>();
        root.put("harness", "v2 (contract v3)");
        root.put("label", config.label());
        root.put("rulesetVersion", config.ruleset().version());
        root.put("rulesetHash", ContentDocuments.hash(config.ruleset()));
        root.put("masterSeed", config.masterSeed());
        root.put("seeds", config.seeds());
        root.put("decks", config.decks().name());
        root.put("disclaimer", config.disclaimer());
        List<Object> pairings = new ArrayList<>();
        results.forEach((pairing, metrics) -> {
            Map<String, Object> entry = new LinkedHashMap<>();
            entry.put("pairing", pairing.label());
            entry.put("clusters", metrics.clusters);
            entry.put("games", metrics.games);
            Map<String, Object> ratios = new LinkedHashMap<>();
            metrics.ratios.keySet().forEach(key -> {
                Estimate e = metrics.estimate(key);
                if (e != null) {
                    Map<String, Object> value = new LinkedHashMap<>();
                    value.put("successes", e.successes());
                    value.put("trials", e.trials());
                    value.put("value", round(e.value()));
                    value.put("lower", round(e.lower()));
                    value.put("upper", round(e.upper()));
                    value.put("designEffect", round(e.designEffect()));
                    ratios.put(key, value);
                }
            });
            entry.put("ratios", ratios);
            entry.put("counts", metrics.counts);
            Map<String, Object> moments = new LinkedHashMap<>();
            metrics.moments.forEach((key, m) -> {
                Map<String, Object> value = new LinkedHashMap<>();
                value.put("count", m.count);
                value.put("mean", round(m.mean()));
                value.put("sd", round(m.standardDeviation()));
                moments.put(key, value);
            });
            entry.put("moments", moments);
            entry.put("maxima", metrics.maxima);
            pairings.add(entry);
        });
        root.put("pairings", pairings);
        return JsonMapper.builder().enable(SerializationFeature.INDENT_OUTPUT).build().writeValueAsString(root);
    }

    private static double round(double value) {
        return Double.isNaN(value) ? -1 : Math.round(value * 1e6) / 1e6;
    }

    // ================================================================ markdown

    String markdown() {
        StringBuilder md = new StringBuilder();
        md.append("# Contract-v3 simulation report: ").append(config.label()).append("\n\n");
        md.append("> **").append(config.disclaimer()).append("**\n\n");
        md.append("| Setting | Value |\n|---|---|\n");
        row(md, "Ruleset", "`" + config.ruleset().version() + "` (content hash `"
                + ContentDocuments.hash(config.ruleset()).substring(0, 12) + "…`)");
        row(md, "Master seed", String.valueOf(config.masterSeed()));
        row(md, "Seeds per pairing", String.valueOf(config.seeds()));
        row(md, "Decks", config.decks().name());
        row(md, "Rotation", "self-play 2 games per seed (worlds swapped), cross-play 4 (each strategy in each seat with"
                + " each world); a seed is one cluster of the 95% intervals");
        md.append('\n');
        md.append(READING).append("\n\n");

        md.append("## Strategy head-to-head\n\n| Pairing | Games | First strategy wins the set |\n|---|---|---|\n");
        results.forEach((pairing, m) -> {
            if (!pairing.selfPlay()) {
                row(md, pairing.label(), String.valueOf(m.games), ci(m.estimate(SET_STRATEGY + pairing.first().id())));
            }
        });
        md.append('\n');

        results.forEach((pairing, m) -> pairing(md, pairing, m));
        return md.toString();
    }

    private void pairing(StringBuilder md, Pairing pairing, Metrics m) {
        md.append("## ").append(pairing.selfPlay() ? "Self-play: " + pairing.first().id() : pairing.label())
                .append("\n\n");
        long duels = m.counts.getOrDefault(TIE_BREAK, Map.of()).values().stream().mapToLong(Long::longValue).sum();
        long sideDuels = 2 * duels;

        md.append("### Sets, seats and the priority marker\n\n| Measure | Value |\n|---|---|\n");
        row(md, "Sets / duels", m.games + " / " + duels);
        row(md, "Duels per set", counts(m, DUELS_PER_SET, duels == 0 ? 0 : m.games));
        row(md, "Seat 1 wins the set", ci(m.estimate(SET_SEAT_ONE)));
        row(md, "Seat 1 wins a duel", ci(m.estimate(DUEL_SEAT_ONE)));
        row(md, "Initial marker holder wins the set", ci(m.estimate(SET_INITIAL_MARKER)));
        row(md, "Marker holder wins a duel", ci(m.estimate(DUEL_MARKER)));
        row(md, "Tie-breaks", counts(m, TIE_BREAK, duels));
        md.append('\n');

        md.append("### Factions\n\n| Faction | Offered | Drafted | Played | Duel win rate when played |\n"
                + "|---|---|---|---|---|\n");
        m.counts.getOrDefault(FACTION_PLAYED, Map.of()).keySet().stream().sorted().forEach(faction -> row(md, faction,
                String.valueOf(m.counts.get(FACTION_OFFERED).getOrDefault(faction, 0L)),
                String.valueOf(m.counts.get(FACTION_DRAFTED).getOrDefault(faction, 0L)),
                String.valueOf(m.counts.get(FACTION_PLAYED).get(faction)), ci(m.estimate(DUEL_FACTION + faction))));
        md.append('\n');

        md.append("### Rosters and decks\n\n| Roster profile (faction counts) | Rosters | Set win rate |\n"
                + "|---|---|---|\n");
        m.counts.getOrDefault(ROSTER_PROFILE, Map.of()).forEach((profile, n) -> row(md, profile, String.valueOf(n),
                ci(m.estimate(SET_PROFILE + profile))));
        md.append("\n| Partnership eligibility of rosters | Rosters |\n|---|---|\n");
        m.counts.getOrDefault(ROSTER_PARTNERSHIP, Map.of()).forEach((label, n) -> row(md, label, String.valueOf(n)));
        md.append("\n| Deck archetype | Set win rate |\n|---|---|\n");
        m.ratios.keySet().stream().filter(key -> key.startsWith(SET_DECK)).forEach(key ->
                row(md, key.substring(SET_DECK.length()), ci(m.estimate(key))));
        md.append('\n');

        md.append("### Synergy activation\n\nPer side-duel (one side's fighter in one duel; ").append(sideDuels)
                .append(" side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects"
                        + " applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did"
                        + " not hold, or every effect negated or without effect). Win rate: of the side that had it."
                        + "\n\n| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |\n"
                        + "|---|---|---|---|---|---|---|\n");
        for (String type : SYNERGY_TYPES) {
            long selected = selected(m, type);
            long applied = m.counts.getOrDefault(SYNERGY_APPLIED, Map.of()).getOrDefault(type, 0L);
            long suppressed = m.counts.getOrDefault(SYNERGY_SUPPRESSED, Map.of()).getOrDefault(type, 0L);
            row(md, type, String.valueOf(selected), pct(selected, sideDuels), String.valueOf(applied),
                    String.valueOf(suppressed), String.valueOf(selected - applied - suppressed),
                    ci(m.estimate(SYNERGY_WIN + type)));
        }
        md.append("\n| Two-fighter pairs versus three-fighter chains | Value |\n|---|---|\n");
        long pairs = selected(m, "pair same-faction") + selected(m, "pair cross-faction");
        long chains = selected(m, "chain 1-faction") + selected(m, "chain 2-faction") + selected(m, "chain 3-faction");
        row(md, "Pairs / chains selected", pairs + " / " + chains);
        row(md, "Chains that replaced an authored pair (share of chains)", counts(m, CHAIN_REPLACED_PAIR, chains));
        row(md, "Most selected synergies", top(m, SYNERGY_ID, 8));
        md.append('\n');

        md.append("### Stacking\n\n| Measure | Value |\n|---|---|\n");
        row(md, "Synergies per fighter", counts(m, STACK_SYNERGIES, sideDuels));
        m.ratios.keySet().stream().filter(key -> key.startsWith(DUEL_SYNERGY_COUNT)).forEach(key ->
                row(md, "Duel win rate with " + key.substring(DUEL_SYNERGY_COUNT.length()) + " synergies",
                        ci(m.estimate(key))));
        row(md, "Applied effects on a fighter", moments(m, M_EFFECTS_ON_FIGHTER));
        row(md, "Own sources with an applied effect", moments(m, M_SOURCES_APPLIED));
        row(md, "Own synergies decided the duel (winner flips without them)", ci(m.estimate(DECISIVE_SYNERGIES)));
        row(md, "Counterfactuals not replayable (excluded from the decisive rates)",
                counts(m, COUNTERFACTUAL_NOT_REPLAYABLE, -1));
        md.append('\n');

        md.append("### Counters\n\n| Measure | Value |\n|---|---|\n");
        row(md, "Counter outcomes", counts(m, COUNTER, duels));
        row(md, "The sole counter bonus wins the duel", ci(m.estimate(DUEL_COUNTER_WIN)));
        row(md, "Counter cycle", counts(m, CYCLE, duels));
        md.append('\n');

        md.append("### Magic\n\n| Measure | Value |\n|---|---|\n");
        row(md, "Side-duels with committed magic", ci(m.estimate(DUEL_MAGIC_USED)));
        row(md, "Side with magic wins", ci(m.estimate(DUEL_WITH_MAGIC_WINS)));
        row(md, "Own magic decided the duel", ci(m.estimate(DECISIVE_MAGIC)));
        row(md, "Suppressed committed magic", counts(m, MAGIC_SUPPRESSED, -1));
        md.append("\n| Magic | Committed | Win rate when committed |\n|---|---|---|\n");
        m.counts.getOrDefault(MAGIC_COMMITTED, Map.of()).forEach((id, n) -> row(md, id, String.valueOf(n),
                ci(m.estimate(MAGIC_WIN + id))));
        md.append('\n');

        md.append("### Events\n\n| Measure | Value |\n|---|---|\n");
        row(md, "Active", counts(m, EVENT_ACTIVE, duels));
        row(md, "Chosen by the previous loser", counts(m, EVENT_CHOSEN, -1));
        row(md, "The chooser wins the duel", ci(m.estimate(DUEL_CHOOSER_WINS)));
        row(md, "The winner of duel 1 wins the set", ratioOrDash(m, SET_DUEL_ONE_WINNER));
        row(md, "Counter bonus of a countering fighter", moments(m, M_COUNTER_BONUS) + "; max "
                + m.maxima.getOrDefault(M_COUNTER_BONUS, 0L));
        md.append('\n');
        events(md, m);

        md.append("### Duel Power\n\n| Measure | Value |\n|---|---|\n");
        row(md, "Winner's power", moments(m, M_POWER_WINNER) + "; max " + m.maxima.getOrDefault(M_POWER_WINNER, 0L));
        row(md, "Loser's power", moments(m, M_POWER_LOSER));
        row(md, "Margin", moments(m, M_POWER_MARGIN) + "; max " + m.maxima.getOrDefault(M_POWER_MARGIN, 0L));
        row(md, "Final power quantiles (10/25/50/75/90%)", quantiles(m, POWER_FINAL));
        row(md, "Margin quantiles (10/25/50/75/90%)", quantiles(m, POWER_MARGIN));
        md.append('\n');

        if (m.counts.containsKey(CHARACTER_PLAYED)) {
            cards(md, m);
        }
    }

    /**
     * Per-card measures (E5 wave reports). *Acted*: the ability changed the duel (see
     * {@link V3Collector#abilityActed}). *Decisive*: removing it would change the winner, with the same
     * random outcomes. A flag marks a win-rate interval entirely above 55% or below 45%.
     */
    private void cards(StringBuilder md, Metrics m) {
        md.append("### Strength classes, stat totals and stances\n\n| Group | Duel win rate when played |\n|---|---|\n");
        for (String strength : List.of("WEAK", "MODERATE", "STRONG", "EXCEPTIONAL")) {
            if (m.ratios.containsKey(DUEL_STRENGTH + strength)) {
                row(md, "strength " + strength, ci(m.estimate(DUEL_STRENGTH + strength)));
            }
        }
        m.ratios.keySet().stream().filter(key -> key.startsWith(DUEL_TOTAL)).sorted().forEach(key ->
                row(md, "stat total " + key.substring(DUEL_TOTAL.length()), ci(m.estimate(key))));
        m.ratios.keySet().stream().filter(key -> key.startsWith(DUEL_STANCE)).sorted().forEach(key ->
                row(md, "submitted stance " + key.substring(DUEL_STANCE.length()), ci(m.estimate(key))));
        row(md, "Own ability decisive (all fighters)", ci(m.estimate(DECISIVE_ABILITY)));
        md.append('\n');

        md.append("### Characters\n\nSorted by duel win rate when played.\n\n| Character | Faction | Strength | Total |"
                + " Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |\n"
                + "|---|---|---|---|---|---|---|---|---|---|---|\n");
        Map<String, Long> played = m.counts.get(CHARACTER_PLAYED);
        played.keySet().stream().sorted(java.util.Comparator.comparingDouble(
                        (String id) -> -m.estimate(DUEL_CHARACTER + id).value()).thenComparing(id -> id))
                .forEach(id -> {
                    var card = config.ruleset().character(id).orElseThrow();
                    int total = card.stats().getAttack() + card.stats().getDefense() + card.stats().getSpeed();
                    Estimate win = m.estimate(DUEL_CHARACTER + id);
                    String flag = win.trials() < 100 ? "" : win.lower() > 0.55 ? "high" : win.upper() < 0.45 ? "low" : "";
                    row(md, id, card.faction(), card.strength().name(), String.valueOf(total),
                            String.valueOf(m.counts.getOrDefault(CHARACTER_DRAFTED, Map.of()).getOrDefault(id, 0L)),
                            String.valueOf(played.get(id)), ci(win), ci(m.estimate(SET_DRAFTED + id)),
                            ratioOrDash(m, ABILITY_ACTED + id), ratioOrDash(m, ABILITY_DECISIVE + id), flag);
                });
        md.append('\n');

        md.append("### Magic cards\n\n| Card | Faction | Committed | Win rate of the side | Decisive |\n"
                + "|---|---|---|---|---|\n");
        m.counts.getOrDefault(MAGIC_COMMITTED, Map.of()).keySet().stream().sorted().forEach(id -> {
            var card = config.ruleset().magicCard(id).orElseThrow();
            row(md, id, card.faction() == null ? "universal" : card.faction(),
                    String.valueOf(m.counts.get(MAGIC_COMMITTED).get(id)), ci(m.estimate(MAGIC_WIN + id)),
                    ratioOrDash(m, MAGIC_DECISIVE + id));
        });
        md.append('\n');
    }

    /**
     * Per event category and per event (E5 wave 4): whether the chooser (the previous loser) wins, how
     * often the fighter with the higher printed stat total still wins (how much the event decides
     * instead of the commitments), the margin, the favoured faction's win rate under its own faction
     * event, and how often abilities that depend on the event acted.
     */
    private void events(StringBuilder md, Metrics m) {
        List<String> categories = m.ratios.keySet().stream().filter(k -> k.startsWith(CATEGORY_HIGHER_TOTAL_WINS))
                .map(k -> k.substring(CATEGORY_HIGHER_TOTAL_WINS.length())).sorted().toList();
        if (categories.isEmpty()) {
            return;
        }
        md.append("#### Events by category\n\n| Category | Chooser wins | Higher stat total wins | Margin |"
                + " Event-conditioned abilities acted |\n|---|---|---|---|---|\n");
        for (String category : categories) {
            row(md, category, ratioOrDash(m, CATEGORY_CHOOSER_WINS + category),
                    ratioOrDash(m, CATEGORY_HIGHER_TOTAL_WINS + category), moments(m, M_MARGIN_CATEGORY + category),
                    ratioOrDash(m, CATEGORY_EVENT_ABILITY_ACTED + category));
        }
        md.append("\n#### Each event\n\n| Event | Category | Active | Chosen | Chooser wins | Higher stat total wins |"
                + " Favoured faction wins | Highest winner's power |\n|---|---|---|---|---|---|---|---|\n");
        Map<String, Long> active = m.counts.getOrDefault(EVENT_ACTIVE, Map.of());
        for (var event : config.ruleset().events()) {
            String id = event.id();
            row(md, id, event.category(), String.valueOf(active.getOrDefault(id, 0L)),
                    String.valueOf(m.counts.getOrDefault(EVENT_CHOSEN, Map.of()).getOrDefault(id, 0L)),
                    ratioOrDash(m, EVENT_CHOOSER_WINS + id), ratioOrDash(m, EVENT_HIGHER_TOTAL_WINS + id),
                    ratioOrDash(m, EVENT_FAVOURED_WINS + id),
                    m.maxima.containsKey(M_POWER_WINNER_EVENT + id)
                            ? String.valueOf(m.maxima.get(M_POWER_WINNER_EVENT + id)) : "–");
        }
        md.append('\n');
    }

    private static String ratioOrDash(Metrics m, String key) {
        return m.ratios.containsKey(key) ? ci(m.estimate(key)) : "–";
    }

    // ================================================================ formatting

    private static long selected(Metrics m, String type) {
        return m.counts.getOrDefault(SYNERGY_SELECTED, Map.of()).getOrDefault(type, 0L);
    }

    private static void row(StringBuilder md, String... cells) {
        md.append("| ").append(String.join(" | ", cells)).append(" |\n");
    }

    private static String pct(long part, long whole) {
        return whole == 0 ? "–" : String.format(Locale.ROOT, "%.1f%%", 100.0 * part / whole);
    }

    /** {@code label: n (share)}, or plain counts when {@code whole} is negative. */
    private static String counts(Metrics m, String key, long whole) {
        Map<String, Long> values = m.counts.getOrDefault(key, Map.of());
        if (values.isEmpty()) {
            return "–";
        }
        List<String> parts = new ArrayList<>();
        values.forEach((label, n) -> parts.add(label + ": " + n + (whole > 0 ? " (" + pct(n, whole) + ")" : "")));
        return String.join("; ", parts);
    }

    private static String top(Metrics m, String key, int limit) {
        return String.join(", ", m.counts.getOrDefault(key, Map.of()).entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey()))
                .limit(limit).map(e -> e.getKey() + " (" + e.getValue() + ")").toList());
    }

    private static String moments(Metrics m, String key) {
        Metrics.Moments moments = m.moments.get(key);
        return moments == null ? "–" : String.format(Locale.ROOT, "mean %.2f, sd %.2f", moments.mean(),
                moments.standardDeviation());
    }

    /** Quantiles of a count histogram whose labels are zero-padded integers. */
    static String quantiles(Metrics m, String key) {
        Map<String, Long> histogram = m.counts.getOrDefault(key, Map.of());
        long total = histogram.values().stream().mapToLong(Long::longValue).sum();
        if (total == 0) {
            return "–";
        }
        List<String> values = new ArrayList<>();
        for (double q : new double[] {0.1, 0.25, 0.5, 0.75, 0.9}) {
            long seen = 0;
            for (Map.Entry<String, Long> entry : histogram.entrySet()) {
                seen += entry.getValue();
                if (seen >= Math.ceil(q * total)) {
                    values.add(String.valueOf(Integer.parseInt(entry.getKey())));
                    break;
                }
            }
        }
        return String.join(" / ", values);
    }
}
