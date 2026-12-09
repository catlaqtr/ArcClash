package com.arcclash.backend.simulation;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.MagicSuppressionCheck;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SynergyShape;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.game.v3.synergy.SynergyEngine;
import com.arcclash.backend.game.v3.synergy.SynergySelection;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The test-only strategies of simulation harness v2. They are measuring instruments, not CPU
 * opponents (advanced CPU behaviour is a later milestone): each uses only its own seat's state and
 * public information ({@link V3Strategy.SeatView}).
 *
 * <ul>
 *     <li>{@code v3-random}: uniformly random legal decisions; magic in about half of the duels.</li>
 *     <li>{@code v3-greedy}: stat-greedy and synergy-blind. Drafts the highest printed total, plays
 *     its strongest remaining fighter in the stance of its highest stat and spends magic at once.</li>
 *     <li>{@code v3-synergy}: drafts towards faction tiers and a partnership, then plays the fighter
 *     whose selected synergies are strongest (chains first), avoids events that suppress all
 *     synergies, and keeps magic for duels where a seat is one win from the set.</li>
 * </ul>
 */
final class V3Strategies {

    static final V3Strategy RANDOM = new RandomV3();
    static final V3Strategy GREEDY = new GreedyV3();
    static final V3Strategy SYNERGY = new SynergyV3();

    static final List<V3Strategy> ALL = List.of(RANDOM, GREEDY, SYNERGY);

    private V3Strategies() {
    }

    /** The unused selected magic this fighter may legally commit in this stance (faction rule 8.2, Q-25). */
    static List<SourceDefinition> usableMagic(V3Strategy.SeatView view, CharacterCard fighter, Stance stance) {
        return view.ownUnusedMagic().stream()
                .filter(magic -> DuelEngineV3.magicUsableBy(magic, fighter.faction()))
                .filter(magic -> !MagicSuppressionCheck.certainlySuppressed(view.event(), magic, fighter, stance))
                .toList();
    }

    static Stance strongestStance(CharacterCard fighter) {
        Stance best = Stance.ATTACK;
        for (Stance stance : Stance.values()) {
            if (fighter.stats().get(stance.matchingStat()) > fighter.stats().get(best.matchingStat())) {
                best = stance;
            }
        }
        return best;
    }

    static int total(CharacterCard card) {
        return card.stats().getAttack() + card.stats().getDefense() + card.stats().getSpeed();
    }

    /** Magic the roster can use most, faction cards first among equals, then deck order. */
    static List<SourceDefinition> mostUsableMagic(List<SourceDefinition> deckMagic, List<CharacterCard> roster) {
        List<SourceDefinition> ranked = new ArrayList<>(deckMagic);
        ranked.sort(Comparator.comparingInt((SourceDefinition magic) -> -usableBy(magic, roster))
                .thenComparingInt(magic -> magic.faction() == null ? 1 : 0));
        return List.of(ranked.get(0), ranked.get(1));
    }

    private static int usableBy(SourceDefinition magic, List<CharacterCard> roster) {
        return (int) roster.stream().filter(card -> DuelEngineV3.magicUsableBy(magic, card.faction())).count();
    }

    private static <T> T any(List<T> values, RandomSource random) {
        return values.get(random.nextInt(values.size()));
    }

    // ================================================================ random

    private static final class RandomV3 implements V3Strategy {
        @Override
        public String id() {
            return "v3-random";
        }

        @Override
        public CharacterCard draftPick(List<CharacterCard> offer, List<CharacterCard> ownRosterSoFar,
                                       ContentRuleset ruleset, SynergyCatalog catalog, RandomSource random) {
            return any(offer, random);
        }

        @Override
        public List<SourceDefinition> selectMagic(List<SourceDefinition> deckMagic, List<CharacterCard> ownRoster,
                                                  RandomSource random) {
            List<SourceDefinition> pool = new ArrayList<>(deckMagic);
            SourceDefinition first = pool.remove(random.nextInt(pool.size()));
            return List.of(first, pool.get(random.nextInt(pool.size())));
        }

        @Override
        public Commitment commit(SeatView view, RandomSource random) {
            CharacterCard fighter = any(view.ownRemaining(), random);
            Stance stance = Stance.values()[random.nextInt(3)];
            List<SourceDefinition> usable = usableMagic(view, fighter, stance);
            SourceDefinition magic = !usable.isEmpty() && random.nextInt(2) == 0 ? any(usable, random) : null;
            return new Commitment(fighter, stance, magic);
        }

        @Override
        public SourceDefinition chooseEvent(List<SourceDefinition> offered, SeatView view, RandomSource random) {
            return any(offered, random);
        }
    }

    // ================================================================ greedy

    private static final class GreedyV3 implements V3Strategy {
        @Override
        public String id() {
            return "v3-greedy";
        }

        @Override
        public CharacterCard draftPick(List<CharacterCard> offer, List<CharacterCard> ownRosterSoFar,
                                       ContentRuleset ruleset, SynergyCatalog catalog, RandomSource random) {
            return offer.stream().max(Comparator.comparingInt(V3Strategies::total)).orElseThrow();
        }

        @Override
        public List<SourceDefinition> selectMagic(List<SourceDefinition> deckMagic, List<CharacterCard> ownRoster,
                                                  RandomSource random) {
            return mostUsableMagic(deckMagic, ownRoster);
        }

        @Override
        public Commitment commit(SeatView view, RandomSource random) {
            CharacterCard fighter = view.ownRemaining().stream()
                    .max(Comparator.comparingInt((CharacterCard card) -> total(card)
                            + card.stats().get(strongestStance(card).matchingStat())))
                    .orElseThrow();
            Stance stance = strongestStance(fighter);
            List<SourceDefinition> usable = usableMagic(view, fighter, stance);
            return new Commitment(fighter, stance, usable.isEmpty() ? null : usable.getFirst());
        }

        @Override
        public SourceDefinition chooseEvent(List<SourceDefinition> offered, SeatView view, RandomSource random) {
            return any(offered, random);
        }
    }

    // ================================================================ synergy-seeking

    private static final class SynergyV3 implements V3Strategy {
        @Override
        public String id() {
            return "v3-synergy";
        }

        @Override
        public CharacterCard draftPick(List<CharacterCard> offer, List<CharacterCard> ownRosterSoFar,
                                       ContentRuleset ruleset, SynergyCatalog catalog, RandomSource random) {
            CharacterCard best = null;
            double bestScore = Double.NEGATIVE_INFINITY;
            for (CharacterCard card : offer) {
                List<String> factions = new ArrayList<>(ownRosterSoFar.stream().map(CharacterCard::faction).toList());
                factions.add(card.faction());
                double score = rosterPotential(factions, catalog) + total(card) / 100.0;
                if (score > bestScore) {
                    best = card;
                    bestScore = score;
                }
            }
            return best;
        }

        /**
         * A rough value of a (partial) roster: each fighter's reached tier, a qualifying partnership,
         * and some credit for a single fighter that could still become a pair.
         */
        private static double rosterPotential(List<String> factions, SynergyCatalog catalog) {
            Map<String, Integer> counts = new HashMap<>();
            factions.forEach(faction -> counts.merge(faction, 1, Integer::sum));
            double score = 0;
            List<String> twoOrMore = new ArrayList<>();
            for (Map.Entry<String, Integer> entry : counts.entrySet()) {
                int count = entry.getValue();
                score += SynergyShape.Tier.forCount(count).map(tier -> count * (tier.ordinal() + 1.0)).orElse(0.3);
                if (count >= 2) {
                    twoOrMore.add(entry.getKey());
                }
            }
            if (twoOrMore.size() == 2 && catalog.partnership(twoOrMore.get(0), twoOrMore.get(1), twoOrMore.get(0))
                    .isPresent()) {
                score += 3;
            }
            return score;
        }

        @Override
        public List<SourceDefinition> selectMagic(List<SourceDefinition> deckMagic, List<CharacterCard> ownRoster,
                                                  RandomSource random) {
            return mostUsableMagic(deckMagic, ownRoster);
        }

        @Override
        public Commitment commit(SeatView view, RandomSource random) {
            CharacterCard best = null;
            double bestScore = Double.NEGATIVE_INFINITY;
            for (CharacterCard card : view.ownRemaining()) {
                SynergySelection selection = SynergyEngine.select(view.catalog(), view.ownRosterFactions(),
                        view.ownHistory(), card.faction());
                double score = selection.active().size() * 2 + (selection.chainApplies() ? 3 : 0)
                        + selection.tier().map(t -> ((SynergyShape.FactionTier) t.shape()).tier().ordinal())
                        .orElse(0) + (total(card) + card.stats().get(strongestStance(card).matchingStat())) / 10.0;
                if (score > bestScore) {
                    best = card;
                    bestScore = score;
                }
            }
            Stance stance = strongestStance(best);
            boolean decisive = view.ownWins() == 2 || view.opponentWins() == 2;
            boolean spare = view.ownUnusedMagic().size() >= view.ownRemaining().size();
            List<SourceDefinition> usable = usableMagic(view, best, stance);
            SourceDefinition magic = (decisive || spare) && !usable.isEmpty() ? usable.getFirst() : null;
            return new Commitment(best, stance, magic);
        }

        @Override
        public SourceDefinition chooseEvent(List<SourceDefinition> offered, SeatView view, RandomSource random) {
            List<SourceDefinition> keepingSynergies = offered.stream().filter(event -> !suppressesAllSynergies(event))
                    .toList();
            return any(keepingSynergies.isEmpty() ? offered : keepingSynergies, random);
        }

        private static boolean suppressesAllSynergies(SourceDefinition event) {
            return event.clauses().stream().flatMap(clause -> clause.effects().stream())
                    .anyMatch(effect -> effect instanceof EffectSpec.Suppress suppress
                            && suppress.scope() == EffectSpec.SuppressScope.ALL_SYNERGIES);
        }
    }
}
