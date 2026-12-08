package com.arcclash.backend.game.v3.model;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

/**
 * An immutable, declarative effect source of contract v3 (expansion specification 6.2): an event,
 * a roster or battle-order synergy, a character ability or a magic card. Behaviour comes only from
 * its clauses; tags are for filters and coverage, except that event tags and categories can be read
 * by {@code EVENT_TAG} and {@code EVENT_CATEGORY} conditions.
 *
 * @param faction        magic only, optional: only fighters of this faction may use the card
 * @param category       optional category (magic category, event category)
 * @param unsuppressible declared on the definition, never granted during a duel (7.4)
 */
public record SourceDefinition(String id, String name, SourceKind kind, String faction, String category,
                               Set<String> tags, boolean unsuppressible, List<Clause> clauses) {
    public SourceDefinition {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("source id must not be blank");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("source name must not be blank");
        }
        Objects.requireNonNull(kind, "kind");
        if (faction != null && faction.isBlank()) {
            throw new IllegalArgumentException("faction must not be blank");
        }
        if (category != null && category.isBlank()) {
            throw new IllegalArgumentException("category must not be blank");
        }
        tags = tags == null ? Set.of() : java.util.Collections.unmodifiableSet(new TreeSet<>(tags));
        if (clauses == null || clauses.isEmpty() || clauses.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("a source needs at least one clause");
        }
        clauses = List.copyOf(clauses);
    }

    /** A source without faction, category, tags or the unsuppressible flag. */
    public static SourceDefinition of(String id, String name, SourceKind kind, Clause... clauses) {
        return new SourceDefinition(id, name, kind, null, null, Set.of(), false, List.of(clauses));
    }

    /** The number of effect components of all clauses (Q-20 counts these for abilities). */
    public int componentCount() {
        return clauses.stream().mapToInt(clause -> clause.effects().size()).sum();
    }
}
