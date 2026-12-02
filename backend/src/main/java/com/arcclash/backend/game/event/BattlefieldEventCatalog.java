package com.arcclash.backend.game.event;

import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.event.EventEffect.AllFighters;
import com.arcclash.backend.game.event.EventEffect.FactionFighters;

import java.util.List;

/**
 * Initial battlefield events (owner decision 2026-11-28). Values are PROVISIONAL; see
 * docs/card-catalog.md. Advanced events (stat swaps, protection, stance manipulation) are planned
 * for the effect-system milestone.
 */
public final class BattlefieldEventCatalog {

    private static final List<BattlefieldEventDefinition> EVENTS = List.of(
            new BattlefieldEventDefinition("blood-moon", "Blood Moon", "All fighters gain +2 ATK.",
                    List.of(new AllFighters(Stat.ATTACK, 2))),
            new BattlefieldEventDefinition("heavy-fog", "Heavy Fog", "All fighters lose 2 SPD.",
                    List.of(new AllFighters(Stat.SPEED, -2))),
            new BattlefieldEventDefinition("knights-kingdom", "Knight's Kingdom",
                    "Knight fighters gain +3 DEF; Pirate fighters lose 1 ATK.",
                    List.of(new FactionFighters("Knight", Stat.DEFENSE, 3),
                            new FactionFighters("Pirate", Stat.ATTACK, -1))),
            new BattlefieldEventDefinition("wind-festival", "Wind Festival", "Ninja fighters gain +1 SPD.",
                    List.of(new FactionFighters("Ninja", Stat.SPEED, 1)))
    );

    public List<BattlefieldEventDefinition> getEvents() {
        return EVENTS;
    }
}
