package com.arcclash.backend.simulation;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.DuelResolution;
import com.arcclash.backend.game.duel.DuelStep;
import com.arcclash.backend.game.duel.FighterResolution;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.duel.TieBreak;
import com.arcclash.backend.game.effect.EffectSource;
import com.arcclash.backend.game.effect.PrintedEffect;
import com.arcclash.backend.game.effect.SourceType;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.ruleset.StarterContent;
import com.arcclash.backend.simulation.Metrics.ClusterTally;
import com.arcclash.backend.simulation.MatchRecord.Commitment;
import com.arcclash.backend.simulation.MatchRecord.DuelRecord;
import com.arcclash.backend.simulation.MatchRecord.SeatRecord;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/**
 * Turns one simulated match into observations. Seat-level keys are prefixed with the seat's
 * strategy id ({@code "weighted-v1|char.x.duel_win"}), so self-play pools both seats and
 * cross-play keeps the strategies apart. Duel- and match-level keys have no prefix.
 *
 * <p>Everything is read from the engine's own resolutions and step logs, and from counterfactual
 * re-resolutions of the same duel ({@link MatchRecord.Counterfactuals}).
 */
final class MetricsCollector {

    /** Own-sourced Duel Power boost at or above which a combination is listed as an extreme stack. */
    static final int EXTREME_STACK = 10;

    private final StarterContent content;

    MetricsCollector(StarterContent content) {
        this.content = content;
    }

    void collect(MatchRecord record, ClusterTally tally) {
        tally.games++;
        List<DuelRecord> duels = record.duels();
        PlayerSide winner = record.winner();
        tally.hit("seat.player_one_win", winner == PlayerSide.PLAYER_ONE);
        tally.hit("marker.initial_holder_set_win", winner == record.initialPriorityHolder());
        tally.hit("marker.initial_holder_is_player_one", record.initialPriorityHolder() == PlayerSide.PLAYER_ONE);
        tally.count("shape.duels_per_set", String.valueOf(duels.size()));
        tally.count("shape.final_score", "3-" + (duels.size() - 3));
        tally.hit("shape.first_duel_winner_wins_set", duels.getFirst().resolution().winner() == winner);
        comeback(duels, winner, tally);

        for (PlayerSide side : PlayerSide.values()) {
            String strategy = record.strategies().get(side);
            String opponent = record.strategies().get(side.opponent());
            tally.hit("h2h." + strategy + ".vs." + opponent, winner == side);
            seat(strategy + "|", record.seats().get(side), duels, side, winner == side, tally);
        }
        for (DuelRecord duel : duels) {
            duel(duel, record, tally);
        }
    }

    private static void comeback(List<DuelRecord> duels, PlayerSide winner, ClusterTally tally) {
        for (PlayerSide side : PlayerSide.values()) {
            boolean downZeroTwo = duels.stream().anyMatch(d -> d.winsBefore().get(side) == 0
                    && d.winsBefore().get(side.opponent()) == 2);
            if (downZeroTwo) {
                tally.hit("shape.comeback_after_0_2", winner == side);
            }
        }
    }

    private void seat(String p, SeatRecord seat, List<DuelRecord> duels, PlayerSide side, boolean wonSet,
                      ClusterTally tally) {
        for (int i = 0; i < seat.offers().size(); i++) {
            CharacterDefinition picked = seat.picks().get(i);
            for (CharacterDefinition offered : seat.offers().get(i)) {
                tally.hit(p + "char." + offered.getId() + ".pick_when_offered", offered == picked);
                tally.hit(p + "faction." + faction(offered) + ".pick_when_offered", offered == picked);
            }
            tally.count(p + "draft.faction_by_pick." + (i + 1), faction(picked));
        }
        for (String faction : factions()) {
            long drafted = seat.picks().stream().filter(c -> faction(c).equals(faction)).count();
            tally.count(p + "faction." + faction + ".drafted_count", String.valueOf(drafted));
        }
        Set<String> played = new TreeSet<>();
        duels.forEach(d -> played.add(d.commitments().get(side).fighter().getId()));
        for (CharacterDefinition drafted : seat.picks()) {
            tally.hit(p + "char." + drafted.getId() + ".played_when_drafted", played.contains(drafted.getId()));
            tally.hit(p + "char." + drafted.getId() + ".set_win_when_drafted", wonSet);
            tally.hit(p + "faction." + faction(drafted) + ".set_win_when_drafted", wonSet);
        }
        Set<String> used = new TreeSet<>();
        duels.stream().map(d -> d.commitments().get(side).magic()).filter(m -> m != null)
                .forEach(m -> used.add(m.getId()));
        for (MagicCardDefinition card : content.deck().magic()) {
            boolean selected = seat.magic().contains(card);
            tally.hit(p + "magic." + card.getId() + ".selected", selected);
            if (selected) {
                tally.hit(p + "magic." + card.getId() + ".used_when_selected", used.contains(card.getId()));
            }
        }
    }

    private void duel(DuelRecord duel, MatchRecord record, ClusterTally tally) {
        DuelResolution resolution = duel.resolution();
        PlayerSide winner = resolution.winner();
        FighterResolution winning = resolution.fighter(winner);
        FighterResolution losing = resolution.fighter(winner.opponent());

        String origin = duel.eventChooser() == null ? "random first event" : "chosen by loser";
        tally.count("event.frequency." + origin, duel.event().getId());
        if (duel.eventChooser() != null) {
            tally.hit("event.chooser_wins_duel", winner == duel.eventChooser());
            tally.hit(record.strategies().get(duel.eventChooser()) + "|event.chooser_wins_duel",
                    winner == duel.eventChooser());
        }
        DuelResolution withoutEvent = duel.counterfactuals().withoutEvent();
        tally.hit("event." + duel.event().getId() + ".decisive", withoutEvent != null && withoutEvent.winner() != winner);
        tally.observe("event." + duel.event().getId() + ".abs_swing",
                withoutEvent == null ? 0 : Math.abs(swing(resolution, withoutEvent, PlayerSide.PLAYER_ONE)));

        tally.hit("tie.rate", resolution.tieBreak() != TieBreak.NONE);
        if (resolution.tieBreak() != TieBreak.NONE) {
            tally.count("tie.rule", resolution.tieBreak().name());
        }
        tally.hit("marker.holder_wins_duel", winner == duel.priorityHolder());
        tally.hit("counter.duel_has_counter", resolution.playerOne().counterBonus() > 0
                || resolution.playerTwo().counterBonus() > 0);
        if (winning.counterBonus() > 0) {
            tally.hit("counter.decisive_when_winner_countered",
                    winning.finalPower() - winning.counterBonus() <= losing.finalPower());
        }
        tally.count("power.winning_margin", String.valueOf(winning.finalPower() - losing.finalPower()));
        tally.observe("power.winning_margin", winning.finalPower() - losing.finalPower());

        for (PlayerSide side : PlayerSide.values()) {
            duelSide(record.strategies().get(side) + "|", duel, side, tally);
        }
    }

    private void duelSide(String p, DuelRecord duel, PlayerSide side, ClusterTally tally) {
        DuelResolution resolution = duel.resolution();
        boolean won = resolution.winner() == side;
        Commitment commitment = duel.commitments().get(side);
        CharacterDefinition fighter = commitment.fighter();
        FighterResolution result = resolution.fighter(side);

        tally.hit(p + "char." + fighter.getId() + ".duel_win", won);
        tally.hit(p + "faction." + faction(fighter) + ".duel_win", won);
        tally.count(p + "stance.submitted", commitment.stance().name());
        tally.count(p + "stance.by_archetype." + archetype(fighter.getStats()), commitment.stance().name());
        if (result.counterBonus() > 0) {
            tally.hit(p + "counter.win_when_countering", won);
        }
        tally.observe(p + "power.final." + result.finalStance().name(), result.finalPower());
        tally.count(p + "power.final", String.valueOf(result.finalPower()));
        tally.max("power.max_final", result.finalPower());

        if (commitment.magic() != null) {
            magic(p, duel, side, commitment.magic(), won, tally);
        }
        synergies(p, duel, side, won, tally);
        stacking(p, duel, side, tally);
    }

    private static void magic(String p, DuelRecord duel, PlayerSide side, MagicCardDefinition card, boolean won,
                              ClusterTally tally) {
        String key = p + "magic." + card.getId();
        DuelResolution resolution = duel.resolution();
        DuelResolution without = duel.counterfactuals().withoutMagic().get(side);
        tally.hit(key + ".win_when_used", won);
        tally.hit(key + ".decisive", won && without != null && without.winner() != side);
        tally.observe(key + ".swing", without == null ? 0 : swing(resolution, without, side));
        tally.observe(key + ".duel_number", duel.duelNumber());
        if (card.getEffects().stream().anyMatch(effect -> effect instanceof PrintedEffect.Shield)) {
            List<DuelStep.EffectNegated> blocks = resolution.steps().stream()
                    .filter(step -> step instanceof DuelStep.EffectNegated negated && negated.side() == side
                            && negated.protection().id().equals(card.getId()))
                    .map(DuelStep.EffectNegated.class::cast)
                    .toList();
            tally.hit(key + ".blocked_an_effect", !blocks.isEmpty());
            blocks.forEach(block -> tally.count(key + ".blocked_source", block.negated().source().name()));
        }
        // Did the opponent's protection waste this card's harmful effect?
        resolution.steps().stream()
                .filter(step -> step instanceof DuelStep.EffectNegated negated && negated.side() == side.opponent()
                        && negated.negated().source().id().equals(card.getId()))
                .findFirst()
                .ifPresent(step -> tally.count(p + "magic.blocked_by_opponent_shield", card.getId()));
    }

    private static void synergies(String p, DuelRecord duel, PlayerSide side, boolean won, ClusterTally tally) {
        Set<String> roster = new TreeSet<>();
        Set<String> battleOrder = new TreeSet<>();
        for (DuelStep step : duel.resolution().steps()) {
            if (step instanceof DuelStep.StatModified modified && modified.side() == side
                    && modified.source().controller() == side) {
                if (modified.source().type() == SourceType.ROSTER_SYNERGY) {
                    roster.add(modified.source().name());
                } else if (modified.source().type() == SourceType.BATTLE_ORDER_SYNERGY) {
                    battleOrder.add(modified.source().name());
                }
            }
        }
        tally.hit(p + "synergy.roster_active", !roster.isEmpty());
        tally.count(p + "synergy.roster_tier", roster.isEmpty() ? "none" : String.join(" + ", roster));
        if (duel.duelNumber() > 1) {
            tally.hit(p + "synergy.battle_order_active_after_duel_1", !battleOrder.isEmpty());
            tally.count(p + "synergy.battle_order", battleOrder.isEmpty() ? "none" : String.join(" + ", battleOrder));
        }
        DuelResolution without = duel.counterfactuals().withoutSynergies().get(side);
        if (without != null) {
            tally.hit(p + "synergy.decisive_when_active", won && without.winner() != side);
            tally.observe(p + "synergy.swing", swing(duel.resolution(), without, side));
        }
        // Each synergy on its own: the same duel without only that synergy's effects.
        duel.counterfactuals().withoutEachSynergy().get(side).forEach((name, withoutThis) -> {
            tally.hit(p + "synergy." + name + ".decisive", won && withoutThis.winner() != side);
            tally.observe(p + "synergy." + name + ".swing", swing(duel.resolution(), withoutThis, side));
        });
    }

    private static void stacking(String p, DuelRecord duel, PlayerSide side, ClusterTally tally) {
        DuelResolution without = duel.counterfactuals().withoutOwn().get(side);
        int boost = without == null ? 0
                : duel.resolution().fighter(side).finalPower() - without.fighter(side).finalPower();
        tally.observe(p + "stack.own_boost", boost);
        tally.count(p + "stack.own_boost", String.valueOf(boost));
        tally.max(p + "stack.own_boost.max", boost);
        tally.hit(p + "stack.extreme", boost >= EXTREME_STACK);
        if (boost >= EXTREME_STACK) {
            Set<String> sources = new TreeSet<>();
            for (DuelStep step : duel.resolution().steps()) {
                EffectSource source = ownSource(step, side);
                if (source != null) {
                    sources.add(source.name());
                }
            }
            tally.count(p + "stack.extreme_combination", String.join(" + ", sources));
        }
    }

    /** The own-controlled source of a step that changed the side's own fighter, if any. */
    private static EffectSource ownSource(DuelStep step, PlayerSide side) {
        EffectSource source = switch (step) {
            case DuelStep.StatModified s when s.side() == side -> s.source();
            case DuelStep.PowerModified s when s.side() == side -> s.source();
            case DuelStep.StatsSwapped s when s.side() == side -> s.source();
            case DuelStep.StanceChanged s when s.side() == side -> s.source();
            default -> null;
        };
        return source != null && source.controller() == side ? source : null;
    }

    /** How much the removed effects improved {@code side}'s Duel Power margin. */
    static int swing(DuelResolution actual, DuelResolution without, PlayerSide side) {
        return margin(actual, side) - margin(without, side);
    }

    private static int margin(DuelResolution resolution, PlayerSide side) {
        return resolution.fighter(side).finalPower() - resolution.fighter(side.opponent()).finalPower();
    }

    /** The fighter's highest stat, or BALANCED when the highest value is shared. */
    static String archetype(CharacterStats stats) {
        int peak = Math.max(stats.getAttack(), Math.max(stats.getDefense(), stats.getSpeed()));
        Stat best = null;
        for (Stat stat : Stat.values()) {
            if (stats.get(stat) == peak) {
                if (best != null) {
                    return "BALANCED";
                }
                best = stat;
            }
        }
        return best.name();
    }

    private static String faction(CharacterDefinition character) {
        return String.join("/", new TreeSet<>(character.getFactions()));
    }

    private Set<String> factions() {
        Set<String> factions = new TreeSet<>();
        content.deck().characters().forEach(c -> factions.add(faction(c)));
        return factions;
    }
}
