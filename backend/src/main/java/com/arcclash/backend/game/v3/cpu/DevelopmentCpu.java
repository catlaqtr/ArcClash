package com.arcclash.backend.game.v3.cpu;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.match.QuickDuelRulesV3;
import com.arcclash.backend.game.v3.model.SourceDefinition;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * The opponent of development matches (E4): a deliberately simple CPU so local development content
 * can be played. It is not the difficulty ladder of expansion specification 12, which is a later
 * milestone. Every input is the CPU's own private data or public information (ADR-0003, ADR-0005):
 * its own offer, roster, magic and remaining fighters, and the public event; it never receives the
 * opponent's roster, magic or submission.
 */
public final class DevelopmentCpu {
    /** The strategy id recorded on the CPU participant of development matches. */
    public static final String ID = "dev-basic-v3";

    private final RandomSource random;

    public DevelopmentCpu(RandomSource random) {
        this.random = Objects.requireNonNull(random, "random");
    }

    /** The offered character with the highest printed stat total (the first such in offer order). */
    public CharacterCard draftPick(List<CharacterCard> ownOffer) {
        return ownOffer.stream().max(Comparator.comparingInt(DevelopmentCpu::total)).orElseThrow();
    }

    /** Two of its eight cards, preferring cards a drafted fighter can use (in deck order). */
    public List<String> magic(List<SourceDefinition> ownMagicDeck, List<CharacterCard> ownRoster) {
        List<SourceDefinition> ordered = new ArrayList<>(ownMagicDeck);
        ordered.sort(Comparator.comparing(card -> usable(card, ownRoster) ? 0 : 1));
        return ordered.subList(0, QuickDuelRulesV3.MAGIC_PER_SET).stream().map(SourceDefinition::id).toList();
    }

    /** One of the two publicly offered events at random. */
    public String chooseEvent(List<String> publicOptions) {
        return publicOptions.get(random.nextInt(publicOptions.size()));
    }

    /** A decision for the next duel. */
    public record Decision(String fighterId, Stance stance, String magicId) {
    }

    /**
     * A random remaining fighter and stance; half of the time an unused card that the submission
     * rules accept for that fighter and stance under the public event.
     */
    public Decision duel(SourceDefinition publicEvent, List<CharacterCard> ownRemaining, List<SourceDefinition> ownUnusedMagic) {
        CharacterCard fighter = ownRemaining.get(random.nextInt(ownRemaining.size()));
        Stance stance = Stance.values()[random.nextInt(Stance.values().length)];
        List<SourceDefinition> legal = ownUnusedMagic.stream()
                .filter(card -> QuickDuelRulesV3.magicRefusal(publicEvent, card, fighter, stance).isEmpty()).toList();
        String magic = null;
        if (!legal.isEmpty() && random.nextInt(2) == 0) {
            magic = legal.get(random.nextInt(legal.size())).id();
        }
        return new Decision(fighter.id(), stance, magic);
    }

    private static boolean usable(SourceDefinition card, List<CharacterCard> roster) {
        return card.faction() == null || roster.stream().anyMatch(c -> c.faction().equals(card.faction()));
    }

    private static int total(CharacterCard card) {
        return card.stats().getAttack() + card.stats().getDefense() + card.stats().getSpeed();
    }
}
