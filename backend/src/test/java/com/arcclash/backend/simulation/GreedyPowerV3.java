package com.arcclash.backend.simulation;

import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.content.AbilityStrength;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.DuelSetupV3;
import com.arcclash.backend.game.v3.engine.ResolutionV3;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.game.v3.synergy.SynergyEngine;
import com.arcclash.backend.game.v3.engine.MagicSuppressionCheck;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * {@code v3-greedy-power} (decision E7-D8): the contract-v3 counterpart of the prototype
 * {@link GreedyPowerStrategy}, a test-only reference for E7's "Normal must outperform greedy-power".
 * It maximises its expected Duel Power margin without modelling the opponent: every own option is
 * resolved on the real engine against a typical opponent (6/6/6, no faction, no synergy) in each of
 * the three stances with equal weight, so the counter swing of a stance averages out and curses
 * count by their effect on that opponent. Drafts the highest total then the highest peak; selects the
 * two magic cards with the highest average gain for its roster; chooses the event that most raises its
 * remaining fighters' best margin; spends magic whenever it helps. Deterministic (random outcomes of
 * the evaluation use a fixed seed); never offered to matches.
 */
final class GreedyPowerV3 implements V3Strategy {
    static final GreedyPowerV3 INSTANCE = new GreedyPowerV3();

    private static final CharacterCard TYPICAL = new CharacterCard("greedy-typical-opponent", "Typical", "Neutral",
            new CharacterStats(6, 6, 6), AbilityStrength.WEAK, null);
    private final DuelEngineV3 engine = new DuelEngineV3();

    @Override
    public String id() {
        return "v3-greedy-power";
    }

    @Override
    public CharacterCard draftPick(List<CharacterCard> offer, List<CharacterCard> ownRosterSoFar, ContentRuleset ruleset,
                                   SynergyCatalog catalog, RandomSource random) {
        return offer.stream().max(Comparator.comparingInt(V3Strategies::total)
                .thenComparingInt(c -> c.stats().get(V3Strategies.strongestStance(c).matchingStat()))).orElseThrow();
    }

    @Override
    public List<SourceDefinition> selectMagic(List<SourceDefinition> deckMagic, List<CharacterCard> ownRoster,
                                              RandomSource random) {
        throw new UnsupportedOperationException("needs the ruleset: the MagicInput form is used");
    }

    @Override
    public List<SourceDefinition> selectMagic(MagicInput input, RandomSource random) {
        SourceDefinition calm = input.ruleset().events().stream().filter(e -> "universal-stat".equals(e.category()))
                .findFirst().orElse(input.ruleset().events().getFirst());
        List<String> factions = input.ownRoster().stream().map(CharacterCard::faction).toList();
        List<SourceDefinition> ranked = new ArrayList<>(input.deckMagic());
        ranked.sort(Comparator.comparingDouble((SourceDefinition magic) -> {
            double gain = 0;
            for (CharacterCard fighter : input.ownRoster()) {
                if (!DuelEngineV3.magicUsableBy(magic, fighter.faction())) {
                    continue;
                }
                gain += best(input.ruleset(), input.catalog(), calm, fighter, magic, factions, List.of(), 0)
                        - best(input.ruleset(), input.catalog(), calm, fighter, null, factions, List.of(), 0);
            }
            return -gain;
        }));
        return List.of(ranked.get(0), ranked.get(1));
    }

    @Override
    public Commitment commit(SeatView view, RandomSource random) {
        Commitment best = null;
        double bestValue = Double.NEGATIVE_INFINITY;
        for (CharacterCard fighter : view.ownRemaining()) {
            List<SourceDefinition> options = new ArrayList<>();
            options.add(null);
            options.addAll(view.ownUnusedMagic());
            for (SourceDefinition magic : options) {
                for (Stance stance : Stance.values()) {
                    if (magic != null && (!DuelEngineV3.magicUsableBy(magic, fighter.faction())
                            || MagicSuppressionCheck.certainlySuppressed(view.event(), magic, fighter, stance))) {
                        continue;
                    }
                    double value = margin(view.ruleset(), view.catalog(), view.event(), fighter, stance, magic,
                            view.ownRosterFactions(), view.ownHistory(), view.ownWins());
                    if (value > bestValue) {
                        bestValue = value;
                        best = new Commitment(fighter, stance, magic);
                    }
                }
            }
        }
        return best;
    }

    @Override
    public SourceDefinition chooseEvent(List<SourceDefinition> offered, SeatView view, RandomSource random) {
        SourceDefinition best = offered.getFirst();
        double bestValue = Double.NEGATIVE_INFINITY;
        for (SourceDefinition event : offered) {
            double value = 0;
            for (CharacterCard fighter : view.ownRemaining()) {
                value += best(view.ruleset(), view.catalog(), event, fighter, null, view.ownRosterFactions(),
                        view.ownHistory(), view.ownWins());
            }
            if (value > bestValue) {
                bestValue = value;
                best = event;
            }
        }
        return best;
    }

    private double best(ContentRuleset ruleset, SynergyCatalog catalog, SourceDefinition event, CharacterCard fighter,
                        SourceDefinition magic, List<String> factions, List<HistoryEntry> history, int wins) {
        double best = Double.NEGATIVE_INFINITY;
        for (Stance stance : Stance.values()) {
            best = Math.max(best, margin(ruleset, catalog, event, fighter, stance, magic, factions, history, wins));
        }
        return best;
    }

    /** The mean margin against the typical opponent in each stance. */
    private double margin(ContentRuleset ruleset, SynergyCatalog catalog, SourceDefinition event, CharacterCard fighter,
                          Stance stance, SourceDefinition magic, List<String> factions, List<HistoryEntry> history,
                          int wins) {
        SideSetup own = SynergyEngine.withSynergies(catalog, new SideSetup(fighter, stance, magic, List.of(), factions,
                history, wins));
        double total = 0;
        for (Stance opponentStance : Stance.values()) {
            SideSetup typical = new SideSetup(TYPICAL, opponentStance, null, List.of(), List.of(TYPICAL.faction()),
                    List.of(), 0);
            ResolutionV3 resolution = engine.resolve(new DuelSetupV3(ruleset.counterBonus(), event, own, typical,
                    history.size() + 1, PlayerSide.PLAYER_ONE), new SeededRandomSource(0));
            total += resolution.side(PlayerSide.PLAYER_ONE).power() - resolution.side(PlayerSide.PLAYER_TWO).power();
        }
        return total / 3;
    }
}
