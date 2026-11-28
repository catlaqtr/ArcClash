package com.arcclash.backend.game.event;

import com.arcclash.backend.game.random.SeededRandomSource;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_ONE;
import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_TWO;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BattlefieldEventSystemTest {

    private static final List<BattlefieldEventDefinition> EVENTS = List.of(
            new BattlefieldEventDefinition("blood_moon", "Blood Moon"),
            new BattlefieldEventDefinition("heavy_fog", "Heavy Fog"),
            new BattlefieldEventDefinition("wind_festival", "Wind Festival"),
            new BattlefieldEventDefinition("knights_kingdom", "Knight's Kingdom"));

    private BattlefieldEventSystem system;

    @BeforeEach
    void setUp() {
        system = new BattlefieldEventSystem(EVENTS, new SeededRandomSource(7));
    }

    @Test
    void firstEventOfASetIsChosenAtRandom() {
        BattlefieldEventSystem fixed = new BattlefieldEventSystem(EVENTS, bound -> 2);
        fixed.startSet();
        assertThat(fixed.getCurrentEvent().getId()).isEqualTo("wind_festival");
    }

    @Test
    void loserChoosesOneOfTwoDistinctOffers() {
        system.startSet();

        List<BattlefieldEventDefinition> offer = system.afterDuel(PLAYER_ONE);

        assertThat(offer).hasSize(2).doesNotHaveDuplicates();
        assertThatThrownBy(() -> system.choose(offer.getFirst().getId(), PLAYER_TWO))
                .isInstanceOf(IllegalArgumentException.class);
        system.choose(offer.getLast().getId(), PLAYER_ONE);
        assertThat(system.getCurrentEvent()).isEqualTo(offer.getLast());
    }

    @Test
    void onlyOfferedEventsCanBeChosen() {
        system.startSet();
        List<BattlefieldEventDefinition> offer = system.afterDuel(PLAYER_TWO);
        String notOffered = EVENTS.stream().map(BattlefieldEventDefinition::getId)
                .filter(id -> offer.stream().noneMatch(e -> e.getId().equals(id))).findFirst().orElseThrow();

        assertThatThrownBy(() -> system.choose(notOffered, PLAYER_TWO)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void pendingOfferCannotBeRerolled() {
        system.startSet();
        system.afterDuel(PLAYER_ONE);

        assertThatThrownBy(() -> system.afterDuel(PLAYER_ONE)).isInstanceOf(IllegalStateException.class);
    }

    @Test
    void choosingWithoutAPendingOfferIsRejected() {
        system.startSet();
        assertThatThrownBy(() -> system.choose("blood_moon", PLAYER_ONE)).isInstanceOf(IllegalStateException.class);
    }

    @Test
    void offersRequireAStartedSet() {
        assertThatThrownBy(() -> system.afterDuel(PLAYER_ONE)).isInstanceOf(IllegalStateException.class);
    }

    @Test
    void rejectsInvalidEventLists() {
        assertThatThrownBy(() -> new BattlefieldEventSystem(List.of(EVENTS.getFirst()), bound -> 0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new BattlefieldEventSystem(List.of(EVENTS.getFirst(), EVENTS.getFirst()), bound -> 0))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
