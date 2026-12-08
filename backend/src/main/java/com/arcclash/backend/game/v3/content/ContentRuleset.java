package com.arcclash.backend.game.v3.content;

import com.arcclash.backend.game.ruleset.ResolutionContract;
import com.arcclash.backend.game.v3.model.SourceDefinition;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * A ruleset written as data and resolved under contract v3 (ADR-0006, ADR-0007): the counter bonus,
 * the characters, magic cards, events and synergy sources. Immutable; identified by its version and,
 * once stored, by the content hash of its canonical document. Which synergies apply to a duel is
 * decided by the synergy engine (expansion milestone E3); the v3 engine accepts any synergy source.
 */
public record ContentRuleset(String version, int counterBonus, List<CharacterCard> characters,
                             List<SourceDefinition> magic, List<SourceDefinition> events,
                             List<SourceDefinition> synergies) {
    public ContentRuleset {
        if (version == null || version.isBlank()) {
            throw new IllegalArgumentException("ruleset version must not be blank");
        }
        characters = copy(characters, "characters");
        magic = copy(magic, "magic");
        events = copy(events, "events");
        synergies = copy(synergies, "synergies");
    }

    public ResolutionContract contract() {
        return ResolutionContract.V3;
    }

    public Optional<CharacterCard> character(String id) {
        return characters.stream().filter(card -> card.id().equals(id)).findFirst();
    }

    public Optional<SourceDefinition> magicCard(String id) {
        return magic.stream().filter(card -> card.id().equals(id)).findFirst();
    }

    public Optional<SourceDefinition> event(String id) {
        return events.stream().filter(event -> event.id().equals(id)).findFirst();
    }

    private static <T> List<T> copy(List<T> values, String what) {
        if (values == null || values.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException(what + " must not be null or contain null");
        }
        return List.copyOf(values);
    }
}
