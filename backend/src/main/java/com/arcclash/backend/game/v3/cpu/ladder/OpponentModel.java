package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.MagicSuppressionCheck;
import com.arcclash.backend.game.v3.model.PartnershipMap;
import com.arcclash.backend.game.v3.model.SourceDefinition;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The CPU's picture of the opponent, built only from {@link PublicKnowledge} and the opponent's
 * {@link RevealedDuel}s (ADR-0005, expansion specification 12.3). It never receives the opponent's
 * deck, offers, picks, roster, magic selection or pending submission: its type has no way to hold
 * them. Hypothetical opponents and hidden rosters are drawn from the public collection, weighted by
 * what was revealed.
 *
 * <ul>
 *     <li><b>Fighters:</b> every character of the public collection the opponent has not already
 *     played this set, weighted by its printed strength and by the evidence of revealed factions
 *     (a revealed faction and its partners are likely in the deck; a fighter revealed in an earlier
 *     set is in the deck).</li>
 *     <li><b>Stances:</b> the revealed submitted stances (with a prior) times how well the stance
 *     suits the fighter's printed stats.</li>
 *     <li><b>Magic:</b> the opponent's unused selection count is public (two per set minus the cards
 *     it revealed this set); cards are drawn from the public cards its fighter could use.</li>
 * </ul>
 */
final class OpponentModel {

    /** A hypothetical opponent side for one duel. */
    record Hypothesis(CharacterCard fighter, Stance stance, SourceDefinition magic, List<String> rosterFactions) {
    }

    /** A hypothetical hidden opponent state for the rest of the set (Expert). */
    record World(List<CharacterCard> remaining, List<String> rosterFactions, List<SourceDefinition> unusedMagic) {
    }

    private final PublicKnowledge knowledge;
    private final CpuSetState state;
    private final List<CharacterCard> candidates;
    private final double[] weights;
    private final OpponentTendencies tendencies;
    private final double predictionTrust;
    private final Map<String, List<SourceDefinition>> magicByFaction = new HashMap<>();

    private OpponentModel(PublicKnowledge knowledge, CpuSetState state, double predictionTrust) {
        this.knowledge = knowledge;
        this.state = state;
        this.predictionTrust = predictionTrust;
        this.tendencies = OpponentTendencies.from(state.revealed());
        Set<String> playedThisSet = new HashSet<>();
        state.revealedThisSet().forEach(d -> playedThisSet.add(d.opponentFighter().id()));
        Set<String> seenBefore = new HashSet<>();
        state.revealed().stream().filter(d -> d.setNumber() != state.setNumber())
                .forEach(d -> seenBefore.add(d.opponentFighter().id()));
        Map<String, Integer> factionCounts = new HashMap<>();
        state.revealed().forEach(d -> factionCounts.merge(d.opponentFighter().faction(), 1, Integer::sum));
        int evidence = state.revealed().size();

        List<CharacterCard> pool = knowledge.ruleset().characters().stream()
                .filter(c -> !playedThisSet.contains(c.id())).toList();
        double meanProxy = pool.stream().mapToDouble(Strength::proxy).average().orElse(0);
        this.candidates = pool;
        this.weights = new double[pool.size()];
        for (int i = 0; i < pool.size(); i++) {
            CharacterCard card = pool.get(i);
            double weight = Math.exp(0.12 * (Strength.proxy(card) - meanProxy));
            if (evidence > 0) {
                double share = factionCounts.getOrDefault(card.faction(), 0) / (double) evidence;
                double partnerShare = 0;
                for (Map.Entry<String, Integer> entry : factionCounts.entrySet()) {
                    if (!entry.getKey().equals(card.faction()) && partners(entry.getKey(), card.faction())) {
                        partnerShare += entry.getValue() / (double) evidence;
                    }
                }
                double confidence = Math.min(1.0, evidence / 2.0);
                weight *= (1 - confidence) + confidence * (0.25 + 4.0 * share + 0.8 * partnerShare);
            }
            if (seenBefore.contains(card.id())) {
                weight *= 2.5;
            }
            weights[i] = weight;
        }
    }

    private static boolean partners(String a, String b) {
        return PartnershipMap.EXPANSION_1.factions().contains(a) && PartnershipMap.EXPANSION_1.factions().contains(b)
                && PartnershipMap.EXPANSION_1.arePartners(a, b);
    }

    static OpponentModel build(PublicKnowledge knowledge, CpuSetState state, double predictionTrust) {
        return new OpponentModel(knowledge, state, predictionTrust);
    }

    OpponentTendencies tendencies() {
        return tendencies;
    }

    /** The {@code count} most plausible opponent fighters, most plausible first (Normal's guess). */
    List<CharacterCard> representatives(int count) {
        List<Integer> order = new ArrayList<>();
        for (int i = 0; i < candidates.size(); i++) {
            order.add(i);
        }
        order.sort(Comparator.comparingDouble((Integer i) -> -weights[i]).thenComparing(i -> candidates.get(i).id()));
        return order.stream().limit(count).map(candidates::get).toList();
    }

    /**
     * Candidate weights for one sampled hidden world: decks are built around a faction and a partner,
     * so the world picks a focus (a revealed faction if there is one, else a likely faction, and one of
     * its partners) and makes the focus three times as likely as before.
     */
    private double[] focusedWeights(RandomSource random) {
        String first;
        List<RevealedDuel> revealed = state.revealed();
        if (!revealed.isEmpty()) {
            first = Draws.any(revealed, random).opponentFighter().faction();
        } else {
            first = candidates.get(Draws.weighted(weights, random)).faction();
        }
        List<String> partners = PartnershipMap.EXPANSION_1.factions().contains(first)
                ? PartnershipMap.EXPANSION_1.partnersOf(first) : List.of();
        String second = partners.isEmpty() ? first : Draws.any(partners, random);
        double[] focused = weights.clone();
        for (int i = 0; i < candidates.size(); i++) {
            String faction = candidates.get(i).faction();
            if (faction.equals(first) || faction.equals(second)) {
                focused[i] *= 3.0;
            }
        }
        return focused;
    }

    /** A plausible roster around a fighter: the factions revealed this set, the fighter, then likely ones. */
    List<String> plausibleRoster(CharacterCard fighter, RandomSource random) {
        List<String> factions = new ArrayList<>();
        state.revealedThisSet().forEach(d -> factions.add(d.opponentFighter().faction()));
        factions.add(fighter.faction());
        while (factions.size() < 5) {
            factions.add(candidates.get(Draws.weighted(weights, random)).faction());
        }
        return factions;
    }

    /** Normal's roster guess: revealed factions, the fighter, then the fighter's own faction. */
    List<String> simpleRoster(CharacterCard fighter) {
        List<String> factions = new ArrayList<>();
        state.revealedThisSet().forEach(d -> factions.add(d.opponentFighter().faction()));
        factions.add(fighter.faction());
        while (factions.size() < 5) {
            factions.add(fighter.faction());
        }
        return factions;
    }

    /**
     * Stance probabilities for a fighter: how often the opponent has played its fighter's best stat
     * (the alignment tendency), spread over the stances of that fighter's highest stat, and the
     * opponent's raw stance habits.
     */
    double[] stanceDistribution(CharacterCard fighter) {
        double alignment = tendencies.alignment();
        int peak = Strength.peak(fighter);
        int peaks = 0;
        for (Stance stance : Stance.values()) {
            if (fighter.stats().get(stance.matchingStat()) == peak) {
                peaks++;
            }
        }
        double[] p = new double[3];
        for (Stance stance : Stance.values()) {
            boolean best = fighter.stats().get(stance.matchingStat()) == peak;
            double base = (best ? alignment / peaks : 0) + (1 - alignment) / 3;
            double habit = Math.pow(tendencies.smoothed(stance, 2.0) * 3, 0.5 * predictionTrust);
            p[stance.ordinal()] = base * habit;
        }
        return Draws.normalized(p);
    }

    /** The plausibility weight of a candidate, normalized over the given candidates. */
    double[] weightsOf(List<CharacterCard> chosen) {
        double[] result = new double[chosen.size()];
        for (int i = 0; i < chosen.size(); i++) {
            result[i] = weights[candidates.indexOf(chosen.get(i))];
        }
        return Draws.normalized(result);
    }

    /** The chance the opponent commits magic in the coming duel: its public unused count over its fighters. */
    double magicChance() {
        int left = Math.max(0, 2 - state.opponentMagicUsedThisSet());
        int fighters = Math.max(1, state.opponentRemainingCount());
        return Math.min(0.9, left / (double) fighters);
    }

    /** One sampled opponent side for the coming duel under {@code event}. */
    Hypothesis sample(SourceDefinition event, RandomSource random) {
        CharacterCard fighter = candidates.get(Draws.weighted(weights, random));
        Stance stance = Stance.values()[Draws.weighted(stanceDistribution(fighter), random)];
        SourceDefinition magic = null;
        if (Draws.unit(random) < magicChance()) {
            magic = sampleMagic(fighter, stance, event, random);
        }
        return new Hypothesis(fighter, stance, magic, plausibleRoster(fighter, random));
    }

    SourceDefinition sampleMagic(CharacterCard fighter, Stance stance, SourceDefinition event, RandomSource random) {
        List<SourceDefinition> usable = magicByFaction.computeIfAbsent(fighter.faction(), faction ->
                knowledge.ruleset().magic().stream().filter(m -> DuelEngineV3.magicUsableBy(m, faction)).toList());
        if (usable.isEmpty()) {
            return null;
        }
        for (int attempt = 0; attempt < 3; attempt++) {
            SourceDefinition magic = Draws.any(usable, random);
            if (event == null || !MagicSuppressionCheck.certainlySuppressed(event, magic, fighter, stance)) {
                return magic;
            }
        }
        return null;
    }

    /**
     * A hidden opponent state consistent with everything revealed (Expert): the fighters it played
     * this set are gone; its remaining fighters and unused magic are drawn from the public collection.
     */
    World sampleWorld(RandomSource random) {
        int count = Math.max(0, state.opponentRemainingCount());
        List<CharacterCard> remaining = new ArrayList<>();
        double[] w = focusedWeights(random);
        for (int i = 0; i < count && i < candidates.size(); i++) {
            int index = Draws.weighted(w, random);
            remaining.add(candidates.get(index));
            w[index] = 0;
        }
        List<String> factions = new ArrayList<>();
        state.revealedThisSet().forEach(d -> factions.add(d.opponentFighter().faction()));
        remaining.forEach(c -> factions.add(c.faction()));
        int magicLeft = Math.max(0, 2 - state.opponentMagicUsedThisSet());
        List<SourceDefinition> magic = new ArrayList<>();
        for (int i = 0; i < magicLeft && !remaining.isEmpty(); i++) {
            CharacterCard user = Draws.any(remaining, random);
            SourceDefinition card = sampleMagic(user, Stance.ATTACK, null, random);
            if (card != null && !magic.contains(card)) {
                magic.add(card);
            }
        }
        return new World(remaining, factions, magic);
    }
}
