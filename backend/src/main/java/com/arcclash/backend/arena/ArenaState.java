package com.arcclash.backend.arena;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/** A run with its offers, picks and encounters, as loaded in one transaction. */
record ArenaState(ArenaRunEntity run, List<ArenaOfferEntity> offers, List<ArenaPickEntity> picks,
                  List<ArenaEncounterEntity> encounters) {

    ArenaState {
        offers = offers.stream().sorted(Comparator.comparing(ArenaOfferEntity::getKind)
                .thenComparingInt(ArenaOfferEntity::getPickNumber).thenComparingInt(ArenaOfferEntity::getSlot)).toList();
        picks = picks.stream().sorted(Comparator.comparing(ArenaPickEntity::getKind)
                .thenComparingInt(ArenaPickEntity::getPickNumber)).toList();
        encounters = encounters.stream().sorted(Comparator.comparingInt(ArenaEncounterEntity::getEncounterNumber))
                .toList();
    }

    List<String> picked(ArenaCardKind kind) {
        return picks.stream().filter(p -> p.getKind() == kind).map(ArenaPickEntity::getCardId).toList();
    }

    Optional<ArenaPickEntity> pick(ArenaCardKind kind, int pickNumber) {
        return picks.stream().filter(p -> p.getKind() == kind && p.getPickNumber() == pickNumber).findFirst();
    }

    /** Every card of this kind offered so far in the run, rejected ones included. */
    List<String> offered(ArenaCardKind kind) {
        return offers.stream().filter(o -> o.getKind() == kind).map(ArenaOfferEntity::getCardId).toList();
    }

    /** The offer of one pick, in slot order. */
    List<String> offer(ArenaCardKind kind, int pickNumber) {
        return offers.stream().filter(o -> o.getKind() == kind && o.getPickNumber() == pickNumber)
                .map(ArenaOfferEntity::getCardId).toList();
    }

    Optional<ArenaEncounterEntity> openEncounter() {
        return encounters.stream().filter(ArenaEncounterEntity::isOpen).findFirst();
    }

    Optional<ArenaEncounterEntity> encounter(int number) {
        return encounters.stream().filter(e -> e.getEncounterNumber() == number).findFirst();
    }
}
