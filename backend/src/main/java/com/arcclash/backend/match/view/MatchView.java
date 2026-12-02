package com.arcclash.backend.match.view;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.TieBreak;
import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.match.model.MatchStatus;
import tools.jackson.databind.JsonNode;

import java.util.List;
import java.util.UUID;

/**
 * The match as one participant may see it. Privacy is structural: no field can carry the
 * opponent's draft offers or picks, unplayed roster, magic selection or unrevealed submission.
 * The opponent section and duel results contain only information revealed by resolved duels.
 *
 * @param you         the caller's seat
 * @param awaiting    what the server waits for from the caller
 * @param duelNumber  current or most recent duel of the current set, {@code null} before duel 1
 * @param draft       the caller's current draft offer, only while drafting
 * @param roster      the caller's own roster for the current set
 * @param magic       the caller's own magic (the deck is listed only during magic selection)
 * @param eventChoice options offered to the caller, only while the caller must choose
 * @param duels       revealed results of every resolved duel, oldest first
 * @param winner      match winner once complete
 * @param version     increases on every change; useful to detect stale views
 */
public record MatchView(
        UUID matchId,
        MatchMode mode,
        MatchStatus status,
        PlayerSide you,
        String rulesetVersion,
        int setNumber,
        Integer duelNumber,
        AwaitingAction awaiting,
        ScoreView score,
        PlayerSide priorityHolder,
        EventView activeEvent,
        DraftView draft,
        List<RosterEntryView> roster,
        MagicView magic,
        List<EventView> eventChoice,
        OpponentView opponent,
        List<DuelResultView> duels,
        PlayerSide winner,
        long version
) {

    public enum AwaitingAction {
        YOUR_DRAFT_PICK, YOUR_MAGIC_SELECTION, YOUR_EVENT_CHOICE, YOUR_DUEL_SUBMISSION, NOTHING
    }

    public record ScoreView(int yourDuelWins, int opponentDuelWins, int yourSetWins, int opponentSetWins) {
    }

    public record CardView(String id, String name, List<String> factions, int attack, int defense, int speed) {
    }

    public record MagicCardView(String id, String name, String description) {
    }

    public record EventView(String id, String name, String description) {
    }

    public record DraftView(int pickNumber, List<CardView> currentOffer) {
    }

    public record RosterEntryView(CardView character, boolean played) {
    }

    public record MagicEntryView(MagicCardView card, boolean used) {
    }

    /** @param deck the caller's 8 magic cards, listed only while selecting */
    public record MagicView(List<MagicCardView> deck, List<MagicEntryView> selected) {
    }

    /**
     * @param ready              true when the opponent has committed for the current duel (readiness only)
     * @param fightersRemaining  fighters the opponent has not yet revealed this set
     * @param revealedFighters   fighters the opponent played in resolved duels this set
     * @param revealedMagic      magic the opponent committed in resolved duels this set
     */
    public record OpponentView(PlayerSide seat, String kind, boolean ready, int fightersRemaining,
                               List<CardView> revealedFighters, List<MagicCardView> revealedMagic) {
    }

    public record StatsView(int attack, int defense, int speed) {
    }

    /**
     * @param stance      the stance the player submitted
     * @param finalStance the stance used for scoring, after stance-changing effects (equal to
     *                    {@code stance} unless an effect changed it)
     */
    public record DuelSideView(CardView fighter, Stance stance, Stance finalStance, MagicCardView magic,
                               StatsView finalStats, int finalPower, int counterBonus, int directPowerModifier) {
    }

    /** @param steps the ordered explanation log stored at resolution */
    public record DuelResultView(int setNumber, int duelNumber, EventView event, PlayerSide winner, TieBreak tieBreak,
                                 DuelSideView playerOne, DuelSideView playerTwo, JsonNode steps) {
    }
}
