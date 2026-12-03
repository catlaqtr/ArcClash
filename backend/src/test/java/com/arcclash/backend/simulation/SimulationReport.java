package com.arcclash.backend.simulation;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.synergy.RosterSynergy;
import com.arcclash.backend.game.synergy.SynergyRules;
import com.arcclash.backend.simulation.SimulationRunner.Config;
import com.arcclash.backend.simulation.SimulationRunner.Pairing;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * Writes a simulation run as machine-readable JSON and a readable Markdown report, and lists
 * <em>potential</em> balance problems found by the stated heuristics. It never changes content.
 */
final class SimulationReport {

    /**
     * Reporting heuristics, not balance targets. A win rate is flagged only when its 95% interval
     * excludes 50% <em>and</em> it deviates by at least the stated size. Cards, events and synergies
     * are flagged as outliers against the median of their peers.
     */
    static final double CHARACTER_WIN_DEVIATION = 0.05;
    static final double FACTION_WIN_DEVIATION = 0.03;
    static final double SEAT_DEVIATION = 0.02;
    /** Gap between an item's interval and the median of comparable items that makes it an outlier. */
    static final double PEER_GAP = 0.10;
    static final double RARELY_SELECTED = 0.05;
    static final double EXTREME_STACK_RATE = 0.01;
    /** Fewer observations than this are never flagged: too little data to call anything a problem. */
    static final long MIN_TRIALS_FOR_FLAG = 100;

    private final Config config;
    private final Map<Pairing, Metrics> results;

    SimulationReport(Config config, Map<Pairing, Metrics> results) {
        this.config = config;
        this.results = results;
    }

    void write(Path directory) throws IOException {
        Files.createDirectories(directory);
        Files.writeString(directory.resolve("metrics.json"), json());
        Files.writeString(directory.resolve("report.md"), markdown());
    }

    // ---------------------------------------------------------------------------------------- JSON

    String json() {
        Map<String, Object> root = new LinkedHashMap<>();
        root.put("rulesetVersion", config.content().ruleset().version());
        root.put("masterSeed", config.masterSeed());
        root.put("seedsPerPairing", config.seeds());
        List<Object> pairings = new ArrayList<>();
        results.forEach((pairing, metrics) -> {
            Map<String, Object> entry = new LinkedHashMap<>();
            entry.put("pairing", pairing.label());
            entry.put("selfPlay", pairing.selfPlay());
            entry.put("clusters", metrics.clusters);
            entry.put("games", metrics.games);
            Map<String, Object> ratios = new TreeMap<>();
            metrics.ratios.keySet().forEach(key -> ratios.put(key, metrics.estimate(key)));
            entry.put("ratios", ratios);
            Map<String, Object> moments = new TreeMap<>();
            metrics.moments.forEach((key, m) -> moments.put(key,
                    new MomentSummary(m.count, round(m.mean()), round(m.standardDeviation()))));
            entry.put("moments", moments);
            entry.put("counts", metrics.counts);
            entry.put("maxima", metrics.maxima);
            pairings.add(entry);
        });
        root.put("pairings", pairings);
        return JsonMapper.builder().enable(SerializationFeature.INDENT_OUTPUT).build().writeValueAsString(root);
    }

    /** A record, not a map, so the field order in the file is the same in every JVM. */
    record MomentSummary(long count, double mean, double sd) {
    }

    private static double round(double value) {
        return Double.isNaN(value) ? 0 : Math.round(value * 10_000) / 10_000.0;
    }

    // ------------------------------------------------------------------------------------ Markdown

    String markdown() {
        StringBuilder md = new StringBuilder();
        md.append("# Balance simulation report: ").append(config.content().ruleset().version()).append("\n\n");
        md.append("- Master seed `").append(config.masterSeed()).append("`, ").append(config.seeds())
                .append(" seeds per pairing\n");
        long totalGames = results.values().stream().mapToLong(m -> m.games).sum();
        md.append("- ").append(totalGames).append(" simulated Quick Duels in total\n");
        md.append("- Rotation per seed: self-play 2 games (worlds swapped), cross-play 4 games (every strategy and"
                + " world in every seat)\n");
        md.append("- Intervals: 95%, cluster-robust over seeds (see `Estimate`)\n\n");

        flags(md);
        headToHead(md);
        for (Map.Entry<Pairing, Metrics> entry : results.entrySet()) {
            if (entry.getKey().selfPlay()) {
                selfPlay(md, entry.getKey(), entry.getValue());
            }
        }
        return md.toString();
    }

    private void flags(StringBuilder md) {
        md.append("## Potential balance problems (heuristic flags)\n\n");
        List<Map.Entry<Pairing, Metrics>> selfPlay = results.entrySet().stream().filter(e -> e.getKey().selfPlay()).toList();

        md.append("### Consistent across all self-play strategies\n\n");
        List<String> consistent = new ArrayList<>();
        for (CharacterDefinition c : config.content().deck().characters()) {
            consistentFlag(selfPlay, "char." + c.getId() + ".duel_win", CHARACTER_WIN_DEVIATION).ifPresent(text ->
                    consistent.add(String.format(Locale.ROOT, "%s (%s, %d/%d/%d, total %d): %s", c.getName(), faction(c),
                            c.getStats().getAttack(), c.getStats().getDefense(), c.getStats().getSpeed(),
                            c.getStats().total(), text)));
        }
        for (String f : factions()) {
            consistentFlag(selfPlay, "faction." + f + ".duel_win", FACTION_WIN_DEVIATION).ifPresent(text ->
                    consistent.add(f + " fighters: " + text));
        }
        list(md, consistent);

        for (Map.Entry<Pairing, Metrics> entry : selfPlay) {
            String s = entry.getKey().first().id();
            md.append("### ").append(s).append("\n\n");
            list(md, strategyFlags(s, entry.getValue()));
        }
        md.append(String.format(Locale.ROOT, "Heuristics: duel win rates whose interval excludes 50%% and that deviate by"
                        + " at least %.0f points (characters), %.0f (factions) or %.0f (seat one, marker holder); magic, events"
                        + " and synergies whose \"decides the duel\" interval lies at least %.0f points from the median of"
                        + " their peers (synergies grouped as roster tier I, tier II and battle order); own-effect boosts of %d+ Duel Power in at least %.0f%% of fighter-duels; weighted-v1"
                        + " selection rate below %.0f%%; at least %d observations each.%n%n",
                CHARACTER_WIN_DEVIATION * 100, FACTION_WIN_DEVIATION * 100, SEAT_DEVIATION * 100, PEER_GAP * 100,
                MetricsCollector.EXTREME_STACK, EXTREME_STACK_RATE * 100, RARELY_SELECTED * 100, MIN_TRIALS_FOR_FLAG));
    }

    /** "strong/weak in every strategy: …" when every self-play strategy deviates the same way. */
    private static Optional<String> consistentFlag(List<Map.Entry<Pairing, Metrics>> selfPlay, String key,
                                                             double deviation) {
        int direction = 0;
        List<String> values = new ArrayList<>();
        for (Map.Entry<Pairing, Metrics> entry : selfPlay) {
            Estimate e = entry.getValue().estimate(entry.getKey().first().id() + "|" + key);
            if (!deviates(e, 0.5, deviation)) {
                return Optional.empty();
            }
            int sign = e.value() > 0.5 ? 1 : -1;
            if (direction != 0 && sign != direction) {
                return Optional.empty();
            }
            direction = sign;
            values.add(entry.getKey().first().id() + " " + pct(e));
        }
        return selfPlay.isEmpty() ? Optional.empty() : Optional.of(
                (direction > 0 ? "strong" : "weak") + " in every strategy (" + String.join(", ", values) + ")");
    }

    private List<String> strategyFlags(String s, Metrics m) {
        String p = s + "|";
        List<String> flags = new ArrayList<>();
        for (CharacterDefinition c : config.content().deck().characters()) {
            Estimate e = m.estimate(p + "char." + c.getId() + ".duel_win");
            if (deviates(e, 0.5, CHARACTER_WIN_DEVIATION)) {
                flags.add(String.format(Locale.ROOT, "%s (%s, total %d) wins %s of its duels", c.getName(), faction(c),
                        c.getStats().total(), ci(e)));
            }
        }
        for (String f : factions()) {
            Estimate e = m.estimate(p + "faction." + f + ".duel_win");
            if (deviates(e, 0.5, FACTION_WIN_DEVIATION)) {
                flags.add(String.format(Locale.ROOT, "%s fighters win %s of their duels", f, ci(e)));
            }
        }
        Estimate seat = m.estimate("seat.player_one_win");
        if (deviates(seat, 0.5, SEAT_DEVIATION)) {
            flags.add("Player one wins " + ci(seat) + " of matches");
        }
        Estimate holder = m.estimate("marker.holder_wins_duel");
        if (deviates(holder, 0.5, SEAT_DEVIATION)) {
            flags.add("The priority-marker holder wins " + ci(holder) + " of duels");
        }
        Map<String, Estimate> magic = new LinkedHashMap<>();
        for (MagicCardDefinition card : config.content().deck().magic()) {
            magic.put(card.getName(), m.estimate(p + "magic." + card.getId() + ".decisive"));
            Estimate selected = m.estimate(p + "magic." + card.getId() + ".selected");
            if (s.equals(SimulationStrategy.WEIGHTED_V1.id()) && enough(selected) && selected.value() < RARELY_SELECTED) {
                flags.add(card.getName() + " is selected in only " + ci(selected) + " of sets");
            }
        }
        outliers(magic, "magic card", "decides", flags);
        Map<String, Estimate> events = new LinkedHashMap<>();
        for (BattlefieldEventDefinition event : config.content().ruleset().events()) {
            events.put(event.getName(), m.estimate("event." + event.getId() + ".decisive"));
        }
        outliers(events, "event", "changes the winner of", flags);
        // Synergies are compared with synergies of the same kind and size: roster tier I, tier II, battle order.
        SynergyRules rules = config.content().ruleset().synergies();
        for (int tier = 0; tier < 2; tier++) {
            Map<String, Estimate> group = new LinkedHashMap<>();
            for (RosterSynergy synergy : rules.rosterSynergies()) {
                if (tier < synergy.tiers().size()) {
                    String name = synergy.tiers().get(tier).name();
                    group.put(name, m.estimate(p + "synergy." + name + ".decisive"));
                }
            }
            outliers(group, "roster synergy (tier " + (tier + 1) + ")", "decides", flags);
        }
        Map<String, Estimate> battleOrder = new LinkedHashMap<>();
        rules.battleOrderSynergies().forEach(synergy ->
                battleOrder.put(synergy.name(), m.estimate(p + "synergy." + synergy.name() + ".decisive")));
        outliers(battleOrder, "battle-order synergy", "decides", flags);
        Estimate extreme = m.estimate(p + "stack.extreme");
        if (enough(extreme) && extreme.value() >= EXTREME_STACK_RATE) {
            flags.add(String.format(Locale.ROOT, "Own effects add %d+ Duel Power in %s of fighter-duels (largest %d)",
                    MetricsCollector.EXTREME_STACK, ci(extreme), m.maxima.getOrDefault(p + "stack.own_boost.max", 0L)));
        }
        return flags;
    }

    /** Items whose "decisive" interval lies at least {@link #PEER_GAP} above or below the peer median. */
    private static void outliers(Map<String, Estimate> items, String kind, String verb, List<String> flags) {
        List<Double> values = items.values().stream().filter(SimulationReport::enough).map(Estimate::value).sorted().toList();
        if (values.size() < 3) {
            return;
        }
        double median = values.size() % 2 == 1 ? values.get(values.size() / 2)
                : (values.get(values.size() / 2 - 1) + values.get(values.size() / 2)) / 2;
        items.forEach((name, e) -> {
            if (!enough(e)) {
                return;
            }
            if (e.lower() >= median + PEER_GAP || e.upper() <= median - PEER_GAP) {
                flags.add(String.format(Locale.ROOT, "The %s %s %s %s of its duels (median of its peers %.1f%%)", kind, name,
                        verb, ci(e), median * 100));
            }
        });
    }

    private static void list(StringBuilder md, List<String> items) {
        if (items.isEmpty()) {
            md.append("None.\n\n");
        } else {
            items.forEach(item -> md.append("- ").append(item).append('\n'));
            md.append('\n');
        }
    }

    private void headToHead(StringBuilder md) {
        md.append("## Strategy head-to-head (cross-play)\n\n| Pairing | Games | First strategy's match win rate |\n|---|---:|---|\n");
        results.forEach((pairing, m) -> {
            if (!pairing.selfPlay()) {
                Estimate e = m.estimate("h2h." + pairing.first().id() + ".vs." + pairing.second().id());
                md.append("| ").append(pairing.label()).append(" | ").append(m.games).append(" | ").append(ci(e))
                        .append(" |\n");
            }
        });
        md.append('\n');
    }

    private void selfPlay(StringBuilder md, Pairing pairing, Metrics m) {
        String s = pairing.first().id();
        String p = s + "|";
        md.append("## Self-play: ").append(s).append("\n\n");
        md.append(m.games).append(" games over ").append(m.clusters).append(" seeds.\n\n");

        md.append("### Seats, priority marker, ties and match shape\n\n| Measure | Value |\n|---|---|\n");
        row(md, "Player one match win rate", ci(m.estimate("seat.player_one_win")));
        row(md, "Priority holder duel win rate", ci(m.estimate("marker.holder_wins_duel")));
        row(md, "Initial priority holder set win rate", ci(m.estimate("marker.initial_holder_set_win")));
        row(md, "Games where player one starts with the marker", ci(m.estimate("marker.initial_holder_is_player_one")));
        row(md, "Duels decided by a tie-break", ci(m.estimate("tie.rate")));
        row(md, "Tie-break rules", counts(m, "tie.rule"));
        row(md, "Duels per set", distribution(m, "shape.duels_per_set"));
        row(md, "Final score", distribution(m, "shape.final_score"));
        row(md, "Comeback after 0–2", ci(m.estimate("shape.comeback_after_0_2")));
        row(md, "First-duel winner wins the set", ci(m.estimate("shape.first_duel_winner_wins_set")));
        md.append('\n');

        md.append("### Characters\n\n| Character | Faction | ATK/DEF/SPD | Total | Pick when offered | Played when drafted"
                + " | Duel win rate | Set win when drafted |\n|---|---|---|---:|---|---|---|---|\n");
        List<CharacterDefinition> characters = new ArrayList<>(config.content().deck().characters());
        characters.sort(Comparator.comparingDouble((CharacterDefinition c) ->
                value(m.estimate(p + "char." + c.getId() + ".duel_win"))).reversed());
        for (CharacterDefinition c : characters) {
            md.append("| ").append(c.getName()).append(" | ").append(faction(c)).append(" | ")
                    .append(c.getStats().getAttack()).append('/').append(c.getStats().getDefense()).append('/')
                    .append(c.getStats().getSpeed()).append(" | ").append(c.getStats().total()).append(" | ")
                    .append(pct(m.estimate(p + "char." + c.getId() + ".pick_when_offered"))).append(" | ")
                    .append(pct(m.estimate(p + "char." + c.getId() + ".played_when_drafted"))).append(" | ")
                    .append(ci(m.estimate(p + "char." + c.getId() + ".duel_win"))).append(" | ")
                    .append(ci(m.estimate(p + "char." + c.getId() + ".set_win_when_drafted"))).append(" |\n");
        }
        md.append('\n');

        md.append("### Factions\n\n| Faction | Pick when offered | Duel win rate | Set win when drafted | Drafted per set"
                + " (0/1/2/3/4/5) |\n|---|---|---|---|---|\n");
        for (String f : factions()) {
            Map<String, Long> drafted = m.counts.getOrDefault(p + "faction." + f + ".drafted_count", Map.of());
            long seats = drafted.values().stream().mapToLong(Long::longValue).sum();
            StringBuilder dist = new StringBuilder();
            for (int k = 0; k <= 5; k++) {
                dist.append(k == 0 ? "" : " / ").append(pct(drafted.getOrDefault(String.valueOf(k), 0L), seats));
            }
            md.append("| ").append(f).append(" | ").append(pct(m.estimate(p + "faction." + f + ".pick_when_offered")))
                    .append(" | ").append(ci(m.estimate(p + "faction." + f + ".duel_win"))).append(" | ")
                    .append(ci(m.estimate(p + "faction." + f + ".set_win_when_drafted"))).append(" | ").append(dist)
                    .append(" |\n");
        }
        md.append('\n');

        md.append("### Stances and counters\n\n| Measure | Value |\n|---|---|\n");
        row(md, "Submitted stances", distribution(m, p + "stance.submitted"));
        for (String archetype : List.of("ATTACK", "DEFENSE", "SPEED", "BALANCED")) {
            if (m.counts.containsKey(p + "stance.by_archetype." + archetype)) {
                row(md, "Stances of " + archetype.toLowerCase(Locale.ROOT) + "-peaked fighters",
                        distribution(m, p + "stance.by_archetype." + archetype));
            }
        }
        row(md, "Duels with a counter bonus", ci(m.estimate("counter.duel_has_counter")));
        row(md, "Win rate when countering", ci(m.estimate(p + "counter.win_when_countering")));
        row(md, "Winner's counter bonus was decisive", ci(m.estimate("counter.decisive_when_winner_countered")));
        md.append('\n');

        md.append("### Magic\n\n| Card | Selected | Used when selected | Mean duel of use | Win rate when used"
                + " | Mean margin swing | Decisive |\n|---|---|---|---:|---|---:|---|\n");
        for (MagicCardDefinition card : config.content().deck().magic()) {
            String k = p + "magic." + card.getId();
            Metrics.Moments duelNumber = m.moments.get(k + ".duel_number");
            Metrics.Moments swing = m.moments.get(k + ".swing");
            md.append("| ").append(card.getName()).append(" | ").append(pct(m.estimate(k + ".selected"))).append(" | ")
                    .append(pct(m.estimate(k + ".used_when_selected"))).append(" | ")
                    .append(duelNumber == null ? "–" : String.format(Locale.ROOT, "%.2f", duelNumber.mean())).append(" | ")
                    .append(ci(m.estimate(k + ".win_when_used"))).append(" | ")
                    .append(swing == null ? "–" : String.format(Locale.ROOT, "%+.2f", swing.mean())).append(" | ")
                    .append(ci(m.estimate(k + ".decisive"))).append(" |\n");
        }
        md.append('\n');
        for (MagicCardDefinition card : config.content().deck().magic()) {
            String k = p + "magic." + card.getId();
            if (m.ratios.containsKey(k + ".blocked_an_effect")) {
                md.append("- ").append(card.getName()).append(" blocked an effect in ")
                        .append(ci(m.estimate(k + ".blocked_an_effect"))).append(" of uses; blocked: ")
                        .append(counts(m, k + ".blocked_source")).append('\n');
            }
        }
        if (m.counts.containsKey(p + "magic.blocked_by_opponent_shield")) {
            md.append("- Cards blocked by the opponent's shield: ").append(counts(m, p + "magic.blocked_by_opponent_shield"))
                    .append('\n');
        }
        md.append('\n');

        md.append("### Synergies\n\n| Measure | Value |\n|---|---|\n");
        row(md, "Fighter-duels with a roster synergy", ci(m.estimate(p + "synergy.roster_active")));
        row(md, "Roster tiers", distribution(m, p + "synergy.roster_tier"));
        row(md, "Battle order active (duels 2+)", ci(m.estimate(p + "synergy.battle_order_active_after_duel_1")));
        row(md, "Battle-order synergies", distribution(m, p + "synergy.battle_order"));
        row(md, "Synergies decided the duel (when active)", ci(m.estimate(p + "synergy.decisive_when_active")));
        Metrics.Moments synergySwing = m.moments.get(p + "synergy.swing");
        row(md, "Mean margin swing when active", synergySwing == null ? "–"
                : String.format(Locale.ROOT, "%+.2f", synergySwing.mean()));
        md.append("\n| Synergy (alone) | Active in fighter-duels | Mean margin swing | Decides the duel |\n|---|---:|---:|---|\n");
        m.ratios.keySet().stream()
                .filter(key -> key.startsWith(p + "synergy.") && key.endsWith(".decisive"))
                .forEach(key -> {
                    String name = key.substring((p + "synergy.").length(), key.length() - ".decisive".length());
                    Estimate decisive = m.estimate(key);
                    Metrics.Moments swing = m.moments.get(p + "synergy." + name + ".swing");
                    md.append("| ").append(name).append(" | ").append(decisive.trials()).append(" | ")
                            .append(swing == null ? "–" : String.format(Locale.ROOT, "%+.2f", swing.mean())).append(" | ")
                            .append(ci(decisive)).append(" |\n");
                });
        md.append('\n');

        md.append("### Events\n\n| Event | Random first event | Chosen by loser | Changes the winner | Mean absolute swing |\n"
                + "|---|---:|---:|---|---:|\n");
        for (BattlefieldEventDefinition event : config.content().ruleset().events()) {
            Metrics.Moments swing = m.moments.get("event." + event.getId() + ".abs_swing");
            md.append("| ").append(event.getName()).append(" | ")
                    .append(m.counts.getOrDefault("event.frequency.random first event", Map.of()).getOrDefault(event.getId(), 0L))
                    .append(" | ")
                    .append(m.counts.getOrDefault("event.frequency.chosen by loser", Map.of()).getOrDefault(event.getId(), 0L))
                    .append(" | ").append(ci(m.estimate("event." + event.getId() + ".decisive"))).append(" | ")
                    .append(swing == null ? "–" : String.format(Locale.ROOT, "%.2f", swing.mean())).append(" |\n");
        }
        md.append("\nThe loser who chose the event wins the next duel in ")
                .append(ci(m.estimate("event.chooser_wins_duel"))).append(".\n\n");

        md.append("### Duel Power and stacking\n\n| Measure | Value |\n|---|---|\n");
        for (Stance stance : Stance.values()) {
            Metrics.Moments power = m.moments.get(p + "power.final." + stance.name());
            if (power != null) {
                row(md, "Final power, final stance " + stance.name(), String.format(Locale.ROOT,
                        "mean %.2f, sd %.2f (n = %d)", power.mean(), power.standardDeviation(), power.count));
            }
        }
        row(md, "Final power quantiles (p1/p50/p99)", quantiles(m, p + "power.final", 0.01, 0.5, 0.99));
        row(md, "Highest final power", String.valueOf(m.maxima.getOrDefault("power.max_final", 0L)));
        row(md, "Winning margin quantiles (p10/p50/p90)", quantiles(m, "power.winning_margin", 0.1, 0.5, 0.9));
        row(md, "Own-effect boost quantiles (p50/p90/p99)", quantiles(m, p + "stack.own_boost", 0.5, 0.9, 0.99));
        row(md, "Largest own-effect boost", String.valueOf(m.maxima.getOrDefault(p + "stack.own_boost.max", 0L)));
        row(md, "Fighter-duels with an own boost ≥ " + MetricsCollector.EXTREME_STACK, ci(m.estimate(p + "stack.extreme")));
        row(md, "Most frequent extreme combinations", top(m, p + "stack.extreme_combination", 5));
        md.append('\n');
    }

    // ------------------------------------------------------------------------------------- helpers

    private static void row(StringBuilder md, String measure, String value) {
        md.append("| ").append(measure).append(" | ").append(value).append(" |\n");
    }

    private static boolean deviates(Estimate e, double neutral, double minimum) {
        return enough(e) && e.excludes(neutral) && Math.abs(e.value() - neutral) >= minimum;
    }

    private static boolean enough(Estimate e) {
        return e != null && e.trials() >= MIN_TRIALS_FOR_FLAG;
    }

    private static double value(Estimate e) {
        return e == null ? -1 : e.value();
    }

    static String ci(Estimate e) {
        if (e == null) {
            return "–";
        }
        return String.format(Locale.ROOT, "%.1f%% [%.1f, %.1f] (n = %d)", e.value() * 100, e.lower() * 100,
                e.upper() * 100, e.trials());
    }

    static String pct(Estimate e) {
        return e == null ? "–" : String.format(Locale.ROOT, "%.1f%%", e.value() * 100);
    }

    private static String pct(long part, long whole) {
        return whole == 0 ? "–" : String.format(Locale.ROOT, "%.1f%%", 100.0 * part / whole);
    }

    private static String distribution(Metrics m, String key) {
        Map<String, Long> counts = m.counts.getOrDefault(key, Map.of());
        long total = counts.values().stream().mapToLong(Long::longValue).sum();
        List<String> parts = new ArrayList<>();
        counts.forEach((label, n) -> parts.add(label + " " + pct(n, total)));
        return parts.isEmpty() ? "–" : String.join(", ", parts);
    }

    private static String counts(Metrics m, String key) {
        Map<String, Long> counts = m.counts.getOrDefault(key, Map.of());
        List<String> parts = new ArrayList<>();
        counts.entrySet().stream().sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .forEach(entry -> parts.add(entry.getKey() + " " + entry.getValue()));
        return parts.isEmpty() ? "–" : String.join(", ", parts);
    }

    private static String top(Metrics m, String key, int limit) {
        Map<String, Long> counts = m.counts.getOrDefault(key, Map.of());
        List<String> parts = new ArrayList<>();
        counts.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey()))
                .limit(limit)
                .forEach(entry -> parts.add(entry.getKey() + " (" + entry.getValue() + ")"));
        return parts.isEmpty() ? "–" : String.join("; ", parts);
    }

    /** Quantiles of an integer-labelled histogram. */
    static String quantiles(Metrics m, String key, double... qs) {
        Map<String, Long> counts = m.counts.getOrDefault(key, Map.of());
        TreeMap<Integer, Long> sorted = new TreeMap<>();
        counts.forEach((label, n) -> sorted.put(Integer.parseInt(label), n));
        long total = sorted.values().stream().mapToLong(Long::longValue).sum();
        if (total == 0) {
            return "–";
        }
        List<String> parts = new ArrayList<>();
        for (double q : qs) {
            long target = (long) Math.ceil(q * total);
            long seen = 0;
            for (Map.Entry<Integer, Long> entry : sorted.entrySet()) {
                seen += entry.getValue();
                if (seen >= Math.max(1, target)) {
                    parts.add(String.valueOf(entry.getKey()));
                    break;
                }
            }
        }
        return String.join(" / ", parts);
    }

    private static String faction(CharacterDefinition character) {
        return String.join("/", new TreeSet<>(character.getFactions()));
    }

    private List<String> factions() {
        TreeSet<String> factions = new TreeSet<>();
        config.content().deck().characters().forEach(c -> factions.add(faction(c)));
        return List.copyOf(factions);
    }
}
