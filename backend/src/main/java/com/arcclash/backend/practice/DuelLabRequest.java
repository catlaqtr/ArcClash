package com.arcclash.backend.practice;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * One Duel Lab duel (expansion specification 13.3): everything is the caller's input, so nothing is
 * hidden. The set score follows from {@code history}: each earlier duel of the set names its winner.
 *
 * @param ruleset        a development pack id (E4: the only contract-v3 rulesets)
 * @param seed           optional; the same request with the same seed gives the same duel
 * @param priorityHolder holder of the tie-priority marker for this duel
 * @param history        earlier duels of the set, oldest first (at most four)
 */
public record DuelLabRequest(@NotBlank @Size(max = 40) String ruleset, @Min(0) @Max(MAX_SEED) Long seed, @NotBlank @Size(max = MAX_ID) String eventId,
                             @NotNull PlayerSide priorityHolder, @NotNull @Valid Side playerOne,
                             @NotNull @Valid Side playerTwo, @Size(max = 4) List<@NotNull @Valid HistoryDuel> history) {

    /** The largest seed: every seed is a safe integer in JavaScript (2^53 − 1). */
    public static final long MAX_SEED = 9_007_199_254_740_991L;

    /** The longest card or event id accepted: the request stays small and every input bounded. */
    public static final int MAX_ID = 80;

    /**
     * @param roster the side's five drafted characters this set (played ones included)
     */
    public record Side(@NotNull @Size(min = 5, max = 5) List<@NotBlank @Size(max = MAX_ID) String> roster,
                       @NotBlank @Size(max = MAX_ID) String fighterId, @NotNull Stance stance,
                       @Size(max = MAX_ID) String magicId) {
    }

    public record HistoryDuel(@NotNull PlayerSide winner, @NotNull @Valid Played playerOne, @NotNull @Valid Played playerTwo) {
    }

    public record Played(@NotBlank @Size(max = MAX_ID) String fighterId, @NotNull Stance finalStance) {
    }

    public List<HistoryDuel> historyOrEmpty() {
        return history == null ? List.of() : history;
    }
}
