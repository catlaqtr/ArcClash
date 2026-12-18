package com.arcclash.backend.game.v3.arena;

import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.cpu.ladder.CpuDifficulty;
import com.arcclash.backend.game.v3.cpu.ladder.CpuPersonality;
import com.arcclash.backend.game.v3.model.SourceDefinition;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * The Draft Arena (expansion specification 13.4, Q-16): the temporary deck draft, the run's limits,
 * the CPU difficulty table and the opponent draw. Pure rules: no Spring, no persistence; every random
 * outcome comes from the injected {@link RandomSource} and must be stored by the caller.
 *
 * <p><b>Draw order.</b> Candidates are sorted by id before drawing, so a draw depends only on the
 * pinned content and the random source, never on collection or database order.
 */
public final class ArenaRules {
    public static final int CHARACTER_PICKS = 21;
    public static final int MAGIC_PICKS = 8;
    public static final int OFFER_SIZE = 3;
    public static final int WINS_TO_COMPLETE = 7;
    public static final int LOSSES_TO_ELIMINATE = 3;
    /** 6 wins and 3 losses, or 7 wins and 2 losses. */
    public static final int MAX_ENCOUNTERS = WINS_TO_COMPLETE + LOSSES_TO_ELIMINATE - 1;

    private ArenaRules() {
    }

    /**
     * Specification 13.4 (PROVISIONAL): wins before the encounter 0–1 Easy, 2–3 Normal, 4–5 Hard, 6
     * Expert.
     */
    public static CpuDifficulty difficultyFor(int winsBefore) {
        if (winsBefore < 0 || winsBefore >= WINS_TO_COMPLETE) {
            throw new IllegalArgumentException("no encounter is played with " + winsBefore + " wins");
        }
        if (winsBefore <= 1) {
            return CpuDifficulty.EASY;
        }
        if (winsBefore <= 3) {
            return CpuDifficulty.NORMAL;
        }
        return winsBefore <= 5 ? CpuDifficulty.HARD : CpuDifficulty.EXPERT;
    }

    /**
     * The characters that may still be offered: the whole collection minus every character already
     * offered in the run (picked or rejected).
     */
    public static List<String> eligibleCharacters(List<CharacterCard> collection, Collection<String> offeredSoFar) {
        Set<String> offered = new HashSet<>(offeredSoFar);
        return collection.stream().map(CharacterCard::id).filter(id -> !offered.contains(id)).sorted().toList();
    }

    /** Three distinct characters never offered before in the run. */
    public static List<String> characterOffer(List<CharacterCard> collection, Collection<String> offeredSoFar,
                                              RandomSource random) {
        return draw(eligibleCharacters(collection, offeredSoFar), random);
    }

    /**
     * The magic that may still be offered: universal magic, and faction magic of a faction at least one
     * drafted character belongs to, minus every magic card already offered in the run.
     */
    public static List<String> eligibleMagic(List<SourceDefinition> magic, Set<String> draftedFactions,
                                             Collection<String> offeredSoFar) {
        Set<String> offered = new HashSet<>(offeredSoFar);
        return magic.stream()
                .filter(card -> card.faction() == null || draftedFactions.contains(card.faction()))
                .map(SourceDefinition::id).filter(id -> !offered.contains(id)).sorted().toList();
    }

    /** Three distinct eligible magic cards never offered before in the run. */
    public static List<String> magicOffer(List<SourceDefinition> magic, Set<String> draftedFactions,
                                          Collection<String> offeredSoFar, RandomSource random) {
        return draw(eligibleMagic(magic, draftedFactions, offeredSoFar), random);
    }

    /**
     * Whether a collection can always complete a run's draft and opponents: 21 × 3 characters to offer,
     * 8 × 3 universal magic (so every magic offer can be filled even if no faction magic qualifies),
     * a CPU deck for each of the at most nine encounters, and two personalities to alternate.
     */
    public static boolean supports(List<CharacterCard> characters, List<SourceDefinition> magic, int cpuDecks) {
        long universal = magic.stream().filter(card -> card.faction() == null).count();
        return characters.size() >= CHARACTER_PICKS * OFFER_SIZE && universal >= (long) MAGIC_PICKS * OFFER_SIZE
                && cpuDecks >= MAX_ENCOUNTERS && CpuPersonality.values().length >= 2;
    }

    /** The drawn opponent of one encounter. */
    public record Opponent(String cpuDeckId, CpuPersonality personality) {
        public Opponent {
            Objects.requireNonNull(cpuDeckId, "cpuDeckId");
            Objects.requireNonNull(personality, "personality");
        }
    }

    /**
     * One of the CPU decks not yet used in the run and one personality other than the previous
     * encounter's ({@code null} before the first encounter).
     */
    public static Opponent drawOpponent(List<String> cpuDeckIds, Collection<String> usedDeckIds,
                                        CpuPersonality previousPersonality, RandomSource random) {
        Set<String> used = new HashSet<>(usedDeckIds);
        List<String> decks = cpuDeckIds.stream().filter(id -> !used.contains(id)).sorted().toList();
        if (decks.isEmpty()) {
            throw new IllegalStateException("no unused CPU deck left in the run");
        }
        List<CpuPersonality> personalities = new ArrayList<>(List.of(CpuPersonality.values()));
        personalities.remove(previousPersonality);
        personalities.sort(Comparator.comparing(CpuPersonality::id));
        String deck = decks.get(random.nextInt(decks.size()));
        CpuPersonality personality = personalities.get(random.nextInt(personalities.size()));
        return new Opponent(deck, personality);
    }

    /** A run's win-loss record. */
    public record ArenaRecord(int wins, int losses) {
        public ArenaRecord {
            if (wins < 0 || wins > WINS_TO_COMPLETE || losses < 0 || losses > LOSSES_TO_ELIMINATE) {
                throw new IllegalArgumentException("impossible arena record " + wins + "-" + losses);
            }
            if (wins == WINS_TO_COMPLETE && losses == LOSSES_TO_ELIMINATE) {
                throw new IllegalArgumentException("a run ends at its seventh win or its third loss");
            }
        }

        public static ArenaRecord start() {
            return new ArenaRecord(0, 0);
        }

        public boolean isOver() {
            return wins == WINS_TO_COMPLETE || losses == LOSSES_TO_ELIMINATE;
        }

        /** The record after one more encounter. */
        public ArenaRecord after(boolean won) {
            if (isOver()) {
                throw new IllegalStateException("the run is over");
            }
            return won ? new ArenaRecord(wins + 1, losses) : new ArenaRecord(wins, losses + 1);
        }

        public int encountersPlayed() {
            return wins + losses;
        }

        /** The difficulty of the next encounter. */
        public CpuDifficulty nextDifficulty() {
            if (isOver()) {
                throw new IllegalStateException("the run is over");
            }
            return difficultyFor(wins);
        }
    }

    private static List<String> draw(List<String> candidates, RandomSource random) {
        if (candidates.size() < OFFER_SIZE) {
            throw new IllegalStateException("fewer than three cards left to offer");
        }
        List<String> pool = new ArrayList<>(candidates);
        List<String> offer = new ArrayList<>(OFFER_SIZE);
        for (int i = 0; i < OFFER_SIZE; i++) {
            offer.add(pool.remove(random.nextInt(pool.size())));
        }
        return List.copyOf(offer);
    }
}
