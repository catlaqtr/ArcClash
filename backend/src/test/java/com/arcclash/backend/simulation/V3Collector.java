package com.arcclash.backend.simulation;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.engine.EffectOutcome;
import com.arcclash.backend.game.v3.engine.EffectRecord;
import com.arcclash.backend.game.v3.engine.FighterResultV3;
import com.arcclash.backend.game.v3.engine.ResolutionV3;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.engine.SourceRef;
import com.arcclash.backend.game.v3.engine.StepV3;
import com.arcclash.backend.game.v3.model.Condition;
import com.arcclash.backend.game.v3.model.PartnershipMap;
import com.arcclash.backend.game.v3.model.SourceKind;
import com.arcclash.backend.game.v3.model.SynergyShape;
import com.arcclash.backend.game.v3.synergy.ShapedSynergy;
import com.arcclash.backend.game.v3.synergy.SynergySelection;
import com.arcclash.backend.simulation.Metrics.ClusterTally;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/**
 * Turns one simulated contract-v3 set into metric observations. Keys are plain strings (the
 * {@link Metrics} store is shared with the prototype harness); the report reads them back by the
 * same constants. Synergy observations are per <em>side-duel</em>: one side's committed fighter in
 * one duel.
 */
final class V3Collector {

    // Ratios (cluster-robust estimates).
    static final String SET_SEAT_ONE = "set: seat 1 wins";
    static final String SET_INITIAL_MARKER = "set: initial marker holder wins";
    static final String SET_STRATEGY = "set: strategy ";
    static final String SET_DECK = "set: deck ";
    static final String SET_PROFILE = "set: roster ";
    static final String DUEL_SEAT_ONE = "duel: seat 1 wins";
    static final String DUEL_MARKER = "duel: marker holder wins";
    static final String DUEL_FACTION = "duel: faction ";
    static final String DUEL_SYNERGY_COUNT = "duel: synergies ";
    static final String DUEL_COUNTER_WIN = "duel: sole counter bonus wins";
    static final String DUEL_MAGIC_USED = "duel: magic committed";
    static final String DUEL_WITH_MAGIC_WINS = "duel: side with magic wins";
    static final String DUEL_CHOOSER_WINS = "duel: event chooser wins";
    static final String SYNERGY_WIN = "synergy wins: ";
    static final String SYNERGY_ID_WIN = "synergy id wins: ";
    static final String CHAIN_ACTIVE = "duel: chain active ";
    static final String MAGIC_WIN = "magic wins: ";
    static final String DECISIVE_SYNERGIES = "decisive: own synergies";
    static final String DECISIVE_MAGIC = "decisive: own magic";
    static final String DECISIVE_ABILITY = "decisive: own ability";
    // Per card (E5 wave reports).
    static final String DUEL_CHARACTER = "duel: character ";
    static final String DUEL_STRENGTH = "duel: strength ";
    static final String DUEL_TOTAL = "duel: stat total ";
    static final String DUEL_STANCE = "duel: stance ";
    static final String SET_DRAFTED = "set: drafted ";
    static final String ABILITY_ACTED = "ability acted: ";
    static final String ABILITY_DECISIVE = "ability decisive: ";
    static final String MAGIC_DECISIVE = "magic decisive: ";
    // Events (E5 wave 4): per event and per event category.
    static final String EVENT_CHOOSER_WINS = "event chooser wins: ";
    static final String CATEGORY_CHOOSER_WINS = "event chooser wins, category ";
    static final String EVENT_HIGHER_TOTAL_WINS = "event: higher stat total wins ";
    static final String CATEGORY_HIGHER_TOTAL_WINS = "event: higher stat total wins, category ";
    static final String EVENT_FAVOURED_WINS = "faction event: favoured faction wins ";
    static final String CATEGORY_EVENT_ABILITY_ACTED = "event-conditioned ability acted, category ";
    static final String SET_DUEL_ONE_WINNER = "set: duel 1 winner wins the set";

    // Counts.
    static final String DUELS_PER_SET = "duels per set";
    static final String FACTION_OFFERED = "faction offered";
    static final String FACTION_DRAFTED = "faction drafted";
    static final String FACTION_PLAYED = "faction played";
    static final String CHARACTER_OFFERED = "character offered";
    static final String CHARACTER_DRAFTED = "character drafted";
    static final String CHARACTER_PLAYED = "character played";
    static final String ROSTER_PROFILE = "roster profile";
    static final String ROSTER_PARTNERSHIP = "roster partnership";
    static final String SYNERGY_SELECTED = "synergy selected";
    static final String SYNERGY_APPLIED = "synergy applied";
    static final String SYNERGY_SUPPRESSED = "synergy suppressed";
    static final String SYNERGY_ID = "synergy id";
    static final String CHAIN_REPLACED_PAIR = "chain replaced its pair";
    static final String STACK_SYNERGIES = "synergies per fighter";
    static final String TIE_BREAK = "tie-break";
    static final String COUNTER = "counter";
    static final String CYCLE = "counter cycle";
    static final String MAGIC_COMMITTED = "magic committed";
    static final String MAGIC_SUPPRESSED = "magic suppressed";
    static final String EVENT_ACTIVE = "event active";
    static final String EVENT_CHOSEN = "event chosen";
    static final String EVENT_OFFERED = "event offered";
    static final String POWER_FINAL = "final power";
    static final String POWER_MARGIN = "power margin";
    static final String COUNTERFACTUAL_NOT_REPLAYABLE = "counterfactual not replayable";

    // Moments and maxima.
    static final String M_POWER_WINNER = "power: winner";
    static final String M_POWER_LOSER = "power: loser";
    static final String M_POWER_MARGIN = "power: margin";
    static final String M_EFFECTS_ON_FIGHTER = "applied effects on a fighter";
    static final String M_SOURCES_APPLIED = "own sources with an applied effect";
    static final String M_DUELS = "duels per set";
    static final String M_MARGIN_CATEGORY = "power margin, category ";
    static final String M_COUNTER_BONUS = "counter bonus of a countering fighter";
    /** The highest winner's Duel Power under each event: where the measured extremes happened. */
    static final String M_POWER_WINNER_EVENT = "power: winner, event ";

    /** The synergy types, in report order. */
    static final List<String> SYNERGY_TYPES = List.of("tier I", "tier II", "tier III", "partnership",
            "pair same-faction", "pair cross-faction", "chain 1-faction", "chain 2-faction", "chain 3-faction");

    private V3Collector() {
    }

    static String type(SynergyShape shape) {
        return switch (shape) {
            case SynergyShape.FactionTier tier -> "tier " + tier.tier().name();
            case SynergyShape.Partnership ignored -> "partnership";
            case SynergyShape.Pair pair -> pair.sameFaction() ? "pair same-faction" : "pair cross-faction";
            case SynergyShape.Chain chain -> "chain " + chain.distinctFactions() + "-faction";
        };
    }

    /** The faction counts of a roster, largest first: {@code 2+2+1}. */
    static String profile(List<String> factions) {
        Map<String, Integer> counts = new TreeMap<>();
        factions.forEach(faction -> counts.merge(faction, 1, Integer::sum));
        List<Integer> sizes = new ArrayList<>(counts.values());
        sizes.sort((a, b) -> b - a);
        return String.join("+", sizes.stream().map(String::valueOf).toList());
    }

    static void collect(V3QuickDuel.Game game, V3SimulationRunner.Pairing pairing, ClusterTally tally) {
        tally.games++;
        PlayerSide winner = game.winner();
        tally.hit(SET_SEAT_ONE, winner == PlayerSide.PLAYER_ONE);
        tally.hit(SET_INITIAL_MARKER, winner == game.initialPriorityHolder());
        tally.count(DUELS_PER_SET, String.valueOf(game.duels().size()));
        tally.observe(M_DUELS, game.duels().size());
        if (!pairing.selfPlay()) {
            String first = pairing.first().id();
            PlayerSide firstSeat = game.strategies().playerOne().equals(first) ? PlayerSide.PLAYER_ONE
                    : PlayerSide.PLAYER_TWO;
            tally.hit(SET_STRATEGY + first, winner == firstSeat);
        }

        for (PlayerSide side : PlayerSide.values()) {
            boolean won = winner == side;
            V3QuickDuel.SeatRecord seat = game.seat(game.seats(), side);
            tally.hit(SET_DECK + game.seat(game.decks(), side).archetype(), won);
            List<String> factions = seat.roster().stream().map(CharacterCard::faction).toList();
            String profile = profile(factions);
            tally.count(ROSTER_PROFILE, profile);
            tally.hit(SET_PROFILE + profile, won);
            tally.count(ROSTER_PARTNERSHIP, partnership(factions));
            seat.offers().forEach(offer -> offer.forEach(card -> {
                tally.count(FACTION_OFFERED, card.faction());
                tally.count(CHARACTER_OFFERED, card.id());
            }));
            factions.forEach(faction -> tally.count(FACTION_DRAFTED, faction));
            seat.roster().forEach(card -> {
                tally.count(CHARACTER_DRAFTED, card.id());
                tally.hit(SET_DRAFTED + card.id(), won);
            });
        }

        for (V3QuickDuel.DuelRecord duel : game.duels()) {
            duel(duel, tally);
        }
        if (!game.duels().isEmpty()) {
            tally.hit(SET_DUEL_ONE_WINNER, game.duels().getFirst().resolution().winner() == winner);
        }
    }

    /** Whether the roster's two factions with two or more fighters are partners (only then one qualifies). */
    private static String partnership(List<String> factions) {
        Map<String, Integer> counts = new TreeMap<>();
        factions.forEach(faction -> counts.merge(faction, 1, Integer::sum));
        List<String> twoOrMore = counts.entrySet().stream().filter(e -> e.getValue() >= 2).map(Map.Entry::getKey)
                .toList();
        if (twoOrMore.size() < 2) {
            return "fewer than two factions with two fighters";
        }
        PartnershipMap map = PartnershipMap.EXPANSION_1;
        return map.arePartners(twoOrMore.get(0), twoOrMore.get(1)) ? "partnership qualifies"
                : "two factions with two fighters, not partners";
    }

    private static void duel(V3QuickDuel.DuelRecord duel, ClusterTally tally) {
        ResolutionV3 resolution = duel.resolution();
        PlayerSide winner = resolution.winner();
        tally.hit(DUEL_SEAT_ONE, winner == PlayerSide.PLAYER_ONE);
        tally.hit(DUEL_MARKER, winner == duel.priorityHolder());
        tally.count(TIE_BREAK, resolution.tieBreak().name());
        tally.count(CYCLE, resolution.counterCycleReversed() ? "reversed" : "normal");
        tally.count(EVENT_ACTIVE, duel.event().id());
        String eventId = duel.event().id();
        String category = duel.event().category();
        if (duel.chooser() != null) {
            tally.hit(DUEL_CHOOSER_WINS, winner == duel.chooser());
            tally.hit(EVENT_CHOOSER_WINS + eventId, winner == duel.chooser());
            tally.hit(CATEGORY_CHOOSER_WINS + category, winner == duel.chooser());
            tally.count(EVENT_CHOSEN, eventId);
            duel.offered().forEach(event -> tally.count(EVENT_OFFERED, event.id()));
        }
        // How often the fighter with the higher printed stat total still wins: how much an event
        // category decides duels instead of the commitments (equal totals are left out).
        int one = total(duel.sides().playerOne().fighter());
        int two = total(duel.sides().playerTwo().fighter());
        if (one != two) {
            PlayerSide higher = one > two ? PlayerSide.PLAYER_ONE : PlayerSide.PLAYER_TWO;
            tally.hit(EVENT_HIGHER_TOTAL_WINS + eventId, winner == higher);
            tally.hit(CATEGORY_HIGHER_TOTAL_WINS + category, winner == higher);
        }
        // A faction event: the side whose fighter is of the favoured faction, when only one side is.
        String favoured = favouredFaction(duel.event());
        if (favoured != null) {
            boolean oneFavoured = duel.sides().playerOne().fighter().faction().equals(favoured);
            boolean twoFavoured = duel.sides().playerTwo().fighter().faction().equals(favoured);
            if (oneFavoured != twoFavoured) {
                tally.hit(EVENT_FAVOURED_WINS + eventId,
                        winner == (oneFavoured ? PlayerSide.PLAYER_ONE : PlayerSide.PLAYER_TWO));
            }
        }

        List<PlayerSide> bonus = resolution.steps().stream().filter(StepV3.CounterBonusApplied.class::isInstance)
                .map(step -> ((StepV3.CounterBonusApplied) step).side()).toList();
        long withheld = resolution.steps().stream().filter(StepV3.CounterBonusWithheld.class::isInstance).count();
        if (bonus.size() == 1) {
            tally.count(COUNTER, withheld > 0 ? "one bonus applied, one withheld" : "one side's counter bonus applied");
            tally.hit(DUEL_COUNTER_WIN, bonus.getFirst() == winner);
        } else if (bonus.size() > 1) {
            tally.count(COUNTER, "both sides' counter bonuses applied");
        } else {
            tally.count(COUNTER, withheld > 0 ? "counter bonus withheld (cancelled)" : "no counter");
        }

        FighterResultV3 won = resolution.side(winner);
        FighterResultV3 lost = resolution.side(winner.opponent());
        tally.observe(M_POWER_WINNER, won.power());
        tally.observe(M_POWER_LOSER, lost.power());
        tally.observe(M_POWER_MARGIN, won.power() - lost.power());
        tally.max(M_POWER_WINNER, won.power());
        tally.max(M_POWER_WINNER_EVENT + eventId, won.power());
        tally.max(M_POWER_MARGIN, won.power() - lost.power());
        tally.observe(M_MARGIN_CATEGORY + category, won.power() - lost.power());
        for (FighterResultV3 fighter : List.of(won, lost)) {
            if (fighter.countered() && !fighter.counterBonusCancelled()) {
                tally.observe(M_COUNTER_BONUS, fighter.counterBonus());
                tally.max(M_COUNTER_BONUS, fighter.counterBonus());
            }
        }
        for (FighterResultV3 fighter : List.of(won, lost)) {
            tally.count(POWER_FINAL, String.format(Locale.ROOT, "%03d", fighter.power()));
        }
        tally.count(POWER_MARGIN, String.format(Locale.ROOT, "%03d", won.power() - lost.power()));

        for (PlayerSide side : PlayerSide.values()) {
            side(duel, side, tally);
        }
    }

    private static void side(V3QuickDuel.DuelRecord duel, PlayerSide side, ClusterTally tally) {
        ResolutionV3 resolution = duel.resolution();
        boolean won = resolution.winner() == side;
        SideSetup setup = side == PlayerSide.PLAYER_ONE ? duel.sides().playerOne() : duel.sides().playerTwo();
        SynergySelection selection = side == PlayerSide.PLAYER_ONE ? duel.selections().playerOne()
                : duel.selections().playerTwo();
        String faction = setup.fighter().faction();
        tally.count(FACTION_PLAYED, faction);
        tally.hit(DUEL_FACTION + faction, won);
        CharacterCard fighter = setup.fighter();
        int total = fighter.stats().getAttack() + fighter.stats().getDefense() + fighter.stats().getSpeed();
        tally.count(CHARACTER_PLAYED, fighter.id());
        tally.hit(DUEL_CHARACTER + fighter.id(), won);
        tally.hit(DUEL_STRENGTH + fighter.strength().name(), won);
        tally.hit(DUEL_TOTAL + total, won);
        tally.hit(DUEL_STANCE + setup.stance().name(), won);
        if (fighter.ability() != null) {
            boolean acted = abilityActed(resolution, fighter.id(), side);
            tally.hit(ABILITY_ACTED + fighter.id(), acted);
            if (eventConditioned(fighter)) {
                tally.hit(CATEGORY_EVENT_ABILITY_ACTED + duel.event().category(), acted);
            }
            V3Counterfactual.Outcome without = duel.withoutAbility().get(side);
            counterfactual(tally, ABILITY_DECISIVE + fighter.id(), "ability", without, resolution.winner());
            counterfactual(tally, DECISIVE_ABILITY, "own ability", without, resolution.winner());
        }

        List<ShapedSynergy> active = selection.active();
        tally.count(STACK_SYNERGIES, String.valueOf(active.size()));
        tally.hit(DUEL_SYNERGY_COUNT + active.size(), won);
        for (ShapedSynergy synergy : active) {
            String type = type(synergy.shape());
            tally.count(SYNERGY_SELECTED, type);
            tally.count(SYNERGY_ID, synergy.id());
            tally.hit(SYNERGY_WIN + type, won);
            tally.hit(SYNERGY_ID_WIN + synergy.id(), won);
            boolean applied = resolution.effects().stream().anyMatch(record -> record.source().id().equals(synergy.id())
                    && record.source().controller() == side && record.outcome() == EffectOutcome.APPLIED);
            boolean suppressed = resolution.steps().stream().anyMatch(step -> step instanceof StepV3.SourceSuppressed s
                    && s.target().id().equals(synergy.id()) && s.target().controller() == side);
            if (applied) {
                tally.count(SYNERGY_APPLIED, type);
            }
            if (suppressed) {
                tally.count(SYNERGY_SUPPRESSED, type);
            }
        }
        selection.replacedPair().ifPresent(pair -> tally.count(CHAIN_REPLACED_PAIR, type(pair.shape())));
        for (String chain : List.of("chain 1-faction", "chain 2-faction", "chain 3-faction")) {
            tally.hit(CHAIN_ACTIVE + chain, active.stream().anyMatch(s -> type(s.shape()).equals(chain)));
        }

        long onFighter = resolution.effects().stream().filter(record -> record.target() == side
                && record.outcome() == EffectOutcome.APPLIED).count();
        long sources = resolution.effects().stream().filter(record -> record.controller() == side
                && record.outcome() == EffectOutcome.APPLIED).map(EffectRecord::source).distinct().count();
        tally.observe(M_EFFECTS_ON_FIGHTER, onFighter);
        tally.observe(M_SOURCES_APPLIED, sources);
        tally.max(M_EFFECTS_ON_FIGHTER, onFighter);
        tally.max(M_SOURCES_APPLIED, sources);

        tally.hit(DUEL_MAGIC_USED, setup.magic() != null);
        if (setup.magic() != null) {
            String id = setup.magic().id();
            tally.count(MAGIC_COMMITTED, id);
            tally.hit(MAGIC_WIN + id, won);
            tally.hit(DUEL_WITH_MAGIC_WINS, won);
            boolean suppressed = resolution.steps().stream().anyMatch(step -> step instanceof StepV3.SourceSuppressed s
                    && s.target().kind() == SourceKind.MAGIC && s.target().controller() == side);
            if (suppressed) {
                tally.count(MAGIC_SUPPRESSED, id);
            }
        }

        counterfactual(tally, DECISIVE_SYNERGIES, "own synergies", duel.withoutSynergies().get(side),
                resolution.winner());
        counterfactual(tally, DECISIVE_MAGIC, "own magic", duel.withoutMagic().get(side), resolution.winner());
        if (setup.magic() != null) {
            counterfactual(tally, MAGIC_DECISIVE + setup.magic().id(), "magic card", duel.withoutMagic().get(side),
                    resolution.winner());
        }
    }

    /**
     * Whether the fighter's ability changed the duel, as the log shows it: a stat, power, stance or
     * counter change, a transformation, an amplification or suppression it caused, a stance change its
     * lock blocked, an effect its protection negated or its redirect turned, or event effects it removed
     * from its fighter. A shield, redirect or lock that met nothing does not count.
     */
    static boolean abilityActed(ResolutionV3 resolution, String abilityId, PlayerSide side) {
        return resolution.steps().stream().anyMatch(step -> actingSources(step).stream()
                .anyMatch(source -> source.id().equals(abilityId) && source.controller() == side));
    }

    private static List<SourceRef> actingSources(StepV3 step) {
        return switch (step) {
            case StepV3.StatModified s when s.before() != s.after() -> List.of(s.source());
            case StepV3.PowerModified s when s.amount() != 0 -> List.of(s.source());
            case StepV3.StatStolen s -> List.of(s.source());
            case StepV3.StatsEqualized s -> List.of(s.source());
            case StepV3.StatMultiplied s -> List.of(s.source());
            case StepV3.StatConverted s -> List.of(s.source());
            case StepV3.StatsSwapped s -> List.of(s.source());
            case StepV3.StanceChanged s -> List.of(s.source());
            case StepV3.CounterBonusCancelled s -> List.of(s.source());
            case StepV3.CounterBonusChanged s -> List.of(s.source());
            case StepV3.EffectNegated s -> List.of(s.protection());
            case StepV3.EffectRedirected s -> List.of(s.redirect());
            case StepV3.EventEffectsRemoved s -> List.of(s.by());
            case StepV3.StanceChangeBlocked s -> List.of(s.lock());
            case StepV3.SourceAmplified s -> List.of(s.by());
            case StepV3.SourceSuppressed s -> s.by();
            default -> List.of();
        };
    }

    static int total(CharacterCard card) {
        return card.stats().getAttack() + card.stats().getDefense() + card.stats().getSpeed();
    }

    /** The faction a faction event favours: the faction named among its tags; null for other events. */
    static String favouredFaction(com.arcclash.backend.game.v3.model.SourceDefinition event) {
        if (!"faction".equals(event.category())) {
            return null;
        }
        return List.of("Ninja", "Pirate", "Knight", "Mage", "Samurai", "Demon", "Undead", "Beast", "Celestial", "Mech",
                "Dragon", "Spirit").stream().filter(f -> event.tags().contains(f.toLowerCase(Locale.ROOT)))
                .findFirst().orElse(null);
    }

    /** Whether an ability's activation depends on the active event (event id, category or tag). */
    static boolean eventConditioned(CharacterCard card) {
        return card.ability().clauses().stream().anyMatch(clause -> eventCondition(clause.condition()));
    }

    private static boolean eventCondition(Condition condition) {
        return switch (condition) {
            case Condition.EventIs ignored -> true;
            case Condition.EventCategory ignored -> true;
            case Condition.EventTag ignored -> true;
            case Condition.AllOf all -> all.conditions().stream().anyMatch(V3Collector::eventCondition);
            case Condition.AnyOf any -> any.conditions().stream().anyMatch(V3Collector::eventCondition);
            case Condition.Not not -> eventCondition(not.condition());
            default -> false;
        };
    }

    /** Replayable counterfactuals count towards the decisive rate; the others are counted apart. */
    private static void counterfactual(ClusterTally tally, String decisive, String label,
                                       V3Counterfactual.Outcome outcome, PlayerSide winner) {
        if (outcome == null) {
            return;
        }
        if (outcome.replayable()) {
            tally.hit(decisive, outcome.winner() != winner);
        } else {
            tally.count(COUNTERFACTUAL_NOT_REPLAYABLE, label);
        }
    }
}
