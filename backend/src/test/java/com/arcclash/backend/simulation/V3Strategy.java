package com.arcclash.backend.simulation;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;

import java.util.List;
import java.util.Objects;

/**
 * A test-only decision strategy for contract-v3 simulations (simulation harness v2, specification
 * 17.3). Every decision gets the deciding seat's own state and public information only: a
 * {@link SeatView} has no field for the opponent's roster, remaining fighters, magic selection or
 * deck, so a strategy cannot use them (specification 12.3).
 */
interface V3Strategy {

    String id();

    /** One of the three offered cards. */
    CharacterCard draftPick(List<CharacterCard> offer, List<CharacterCard> ownRosterSoFar, ContentRuleset ruleset,
                            SynergyCatalog catalog, RandomSource random);

    /**
     * One of the three offered cards, with the seat's own deck and the ids of its own cards offered so
     * far this set (the current offer included). Strategies that do not need them keep the shorter
     * signature, so this default changes no existing strategy.
     */
    default CharacterCard draftPick(DraftInput input, RandomSource random) {
        return draftPick(input.offer(), input.ownRosterSoFar(), input.ruleset(), input.catalog(), random);
    }

    /** A seat's own draft information. */
    record DraftInput(List<CharacterCard> offer, List<CharacterCard> ownRosterSoFar, ContentRuleset ruleset,
                      SynergyCatalog catalog, List<CharacterCard> ownDeckCharacters,
                      List<SourceDefinition> ownDeckMagic, List<String> ownOfferedThisSet) {
    }

    /** Exactly two of the eight magic cards of the own deck. */
    List<SourceDefinition> selectMagic(List<SourceDefinition> deckMagic, List<CharacterCard> ownRoster,
                                       RandomSource random);

    /** Exactly two of the eight magic cards, with the ruleset (the shorter form is used by default). */
    default List<SourceDefinition> selectMagic(MagicInput input, RandomSource random) {
        return selectMagic(input.deckMagic(), input.ownRoster(), random);
    }

    /** A seat's own magic-selection information. */
    record MagicInput(List<SourceDefinition> deckMagic, List<CharacterCard> ownRoster, ContentRuleset ruleset,
                      SynergyCatalog catalog) {
    }

    /** The fighter, stance and optional magic for the next duel, once the event is public. */
    Commitment commit(SeatView view, RandomSource random);

    /** The previous loser's choice of the next event, one of the two offered. */
    SourceDefinition chooseEvent(List<SourceDefinition> offered, SeatView view, RandomSource random);

    /** A seat's secret commitment. */
    record Commitment(CharacterCard fighter, Stance stance, SourceDefinition magic) {
        public Commitment {
            Objects.requireNonNull(fighter, "fighter");
            Objects.requireNonNull(stance, "stance");
        }
    }

    /** What the opponent revealed in a resolved duel (its submitted and its final stance included). */
    record RevealedDuel(int number, String eventId, String opponentFighterId, String opponentFaction,
                        Stance opponentFinalStance, String opponentMagicId, boolean won,
                        Stance opponentSubmittedStance) {
    }

    /**
     * One seat's view: its own private state and public information.
     *
     * @param event the public event of the coming duel, or {@code null} while the event is chosen
     */
    record SeatView(PlayerSide seat, ContentRuleset ruleset, SynergyCatalog catalog, List<CharacterCard> ownRoster,
                    List<CharacterCard> ownRemaining, List<SourceDefinition> ownUnusedMagic, List<HistoryEntry> ownHistory,
                    List<RevealedDuel> revealed, int ownWins, int opponentWins, int duelNumber, SourceDefinition event,
                    boolean holdsPriority) {
        public SeatView {
            ownRoster = List.copyOf(ownRoster);
            ownRemaining = List.copyOf(ownRemaining);
            ownUnusedMagic = List.copyOf(ownUnusedMagic);
            ownHistory = List.copyOf(ownHistory);
            revealed = List.copyOf(revealed);
        }

        List<String> ownRosterFactions() {
            return ownRoster.stream().map(CharacterCard::faction).toList();
        }
    }
}
