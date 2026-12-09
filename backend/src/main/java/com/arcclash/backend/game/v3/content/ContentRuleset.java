package com.arcclash.backend.game.v3.content;

import com.arcclash.backend.game.ruleset.ResolutionContract;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SynergyShape;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/**
 * A ruleset written as data and resolved under contract v3 (ADR-0006, ADR-0007): the counter bonus,
 * the characters, magic cards, events and synergy sources. Immutable; identified by its version and,
 * once stored, by the content hash of its canonical document. Which synergies apply to a duel is
 * decided by the synergy rules ({@code game.v3.synergy}) from each synergy's {@link SynergyShape};
 * the v3 engine resolves whatever synergy sources it is given.
 *
 * @param synergyShapes the structure of each structured synergy, by synergy id; a synergy without a
 *                      shape (E2 test content) is never selected by the synergy rules
 */
public record ContentRuleset(String version, int counterBonus, List<CharacterCard> characters,
                             List<SourceDefinition> magic, List<SourceDefinition> events,
                             List<SourceDefinition> synergies, Map<String, SynergyShape> synergyShapes) {
    public ContentRuleset {
        if (version == null || version.isBlank()) {
            throw new IllegalArgumentException("ruleset version must not be blank");
        }
        characters = copy(characters, "characters");
        magic = copy(magic, "magic");
        events = copy(events, "events");
        synergies = copy(synergies, "synergies");
        if (synergyShapes == null) {
            throw new IllegalArgumentException("synergyShapes must not be null");
        }
        Set<String> ids = new HashSet<>();
        synergies.forEach(synergy -> ids.add(synergy.id()));
        if (!ids.containsAll(synergyShapes.keySet())) {
            throw new IllegalArgumentException("a synergy shape names an unknown synergy");
        }
        synergyShapes = Map.copyOf(synergyShapes);
    }

    /** A ruleset whose synergies have no shapes (the E2 form). */
    public ContentRuleset(String version, int counterBonus, List<CharacterCard> characters,
                          List<SourceDefinition> magic, List<SourceDefinition> events,
                          List<SourceDefinition> synergies) {
        this(version, counterBonus, characters, magic, events, synergies, Map.of());
    }

    public Optional<SynergyShape> shapeOf(String synergyId) {
        return Optional.ofNullable(synergyShapes.get(synergyId));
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
