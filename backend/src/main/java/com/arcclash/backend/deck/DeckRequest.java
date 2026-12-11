package com.arcclash.backend.deck;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * A deck to validate or analyse (expansion specification 14): the caller's own card ids and the
 * ruleset they are meant for. Bounded input: an incomplete or oversized deck is answered with
 * findings, but more than {@value #MAXIMUM_IDS} ids per list, an id longer than 80 characters or a
 * ruleset id longer than 40 is 400 {@code invalid-request}.
 */
public record DeckRequest(@NotBlank @Size(max = 40) String ruleset,
                          @NotNull @Size(max = MAXIMUM_IDS) List<@NotBlank @Size(max = 80) String> characterIds,
                          @NotNull @Size(max = MAXIMUM_IDS) List<@NotBlank @Size(max = 80) String> magicIds) {
    public static final int MAXIMUM_IDS = 64;
}
