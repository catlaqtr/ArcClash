package com.arcclash.backend.game.event;

import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.event.EventEffect.AllFighters;
import com.arcclash.backend.game.event.EventEffect.FactionFighters;
import com.arcclash.backend.game.event.EventEffect.SwapAllFighters;

import java.util.List;

/**
 * Every battlefield event definition (values PROVISIONAL; see docs/card-catalog.md). The catalog
 * can grow; a ruleset names its event pool explicitly, so adding an event never changes the pool
 * of an existing ruleset.
 */
public final class BattlefieldEventCatalog {

    private static final List<BattlefieldEventDefinition> ALL_EVENTS = List.of(
            new BattlefieldEventDefinition("blood-moon", "Blood Moon", "All fighters gain +2 ATK.",
                    List.of(new AllFighters(Stat.ATTACK, 2))),
            new BattlefieldEventDefinition("heavy-fog", "Heavy Fog", "All fighters lose 2 SPD.",
                    List.of(new AllFighters(Stat.SPEED, -2))),
            new BattlefieldEventDefinition("knights-kingdom", "Knight's Kingdom",
                    "Knight fighters gain +3 DEF; Pirate fighters lose 1 ATK.",
                    List.of(new FactionFighters("Knight", Stat.DEFENSE, 3),
                            new FactionFighters("Pirate", Stat.ATTACK, -1))),
            new BattlefieldEventDefinition("wind-festival", "Wind Festival", "Ninja fighters gain +1 SPD.",
                    List.of(new FactionFighters("Ninja", Stat.SPEED, 1))),
            // Approved provisionally 2026-12-02 (D9); in the pool of ruleset prototype-2.
            new BattlefieldEventDefinition("chaotic-battlefield", "Chaotic Battlefield",
                    "Every fighter's current ATK and DEF are swapped.",
                    List.of(new SwapAllFighters(Stat.ATTACK, Stat.DEFENSE)))
    );

    /** The event pool of ruleset prototype-1, fixed forever (owner decision 2026-11-28). */
    private static final List<String> PROTOTYPE_1_POOL =
            List.of("blood-moon", "heavy-fog", "knights-kingdom", "wind-festival");

    /** The event pool of ruleset prototype-2: the prototype-1 events plus Chaotic Battlefield (D11). */
    private static final List<String> PROTOTYPE_2_POOL =
            List.of("blood-moon", "heavy-fog", "knights-kingdom", "wind-festival", "chaotic-battlefield");

    /** Every defined event, including ones that are in no ruleset yet. */
    public List<BattlefieldEventDefinition> getAllEvents() {
        return ALL_EVENTS;
    }

    /** The event pool of ruleset prototype-1, in its fixed order. */
    public List<BattlefieldEventDefinition> getPrototype1Events() {
        return PROTOTYPE_1_POOL.stream().map(this::event).toList();
    }

    /** The event pool of ruleset prototype-2, in its fixed order. */
    public List<BattlefieldEventDefinition> getPrototype2Events() {
        return PROTOTYPE_2_POOL.stream().map(this::event).toList();
    }

    public BattlefieldEventDefinition event(String id) {
        return ALL_EVENTS.stream().filter(e -> e.getId().equals(id)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("unknown event " + id));
    }
}
