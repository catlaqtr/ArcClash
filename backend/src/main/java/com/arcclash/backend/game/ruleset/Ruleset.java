package com.arcclash.backend.game.ruleset;

import com.arcclash.backend.game.duel.DuelRules;
import com.arcclash.backend.game.event.BattlefieldEventCatalog;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.event.EventRules;

import com.arcclash.backend.game.synergy.SynergyCatalog;
import com.arcclash.backend.game.synergy.SynergyRules;

import java.util.List;
import java.util.Objects;

/**
 * The rules values, public event pool and synergies a match is played with. Every match pins a
 * snapshot of its ruleset at creation, so later balance changes never alter a match in progress.
 *
 * @param version    identifier recorded on the match
 * @param duelRules  numeric duel rules (counter bonus)
 * @param events     battlefield event pool
 * @param synergies  roster and battle-order synergies (none in prototype-1)
 */
public record Ruleset(String version, DuelRules duelRules, List<BattlefieldEventDefinition> events,
                      SynergyRules synergies) {

    /** First PvE prototype ruleset: +4 counter bonus and the four initial events. */
    public static final Ruleset PROTOTYPE_1 =
            new Ruleset("prototype-1", DuelRules.PROTOTYPE, new BattlefieldEventCatalog().getPrototype1Events());

    /**
     * Phase 3 ruleset (owner decision D11, 2026-12-02): +4 counter bonus, the prototype-1 events plus
     * Chaotic Battlefield, and the approved faction and battle-order synergies. Values PROVISIONAL.
     */
    public static final Ruleset PROTOTYPE_2 = new Ruleset("prototype-2", DuelRules.PROTOTYPE,
            new BattlefieldEventCatalog().getPrototype2Events(), new SynergyCatalog().getPrototype2Synergies());

    public Ruleset {
        if (version == null || version.isBlank()) {
            throw new IllegalArgumentException("ruleset version must not be blank");
        }
        Objects.requireNonNull(duelRules, "duelRules");
        Objects.requireNonNull(synergies, "synergies");
        events = List.copyOf(events);
        new EventRules(events); // validates the pool
    }

    /** A ruleset without synergies. */
    public Ruleset(String version, DuelRules duelRules, List<BattlefieldEventDefinition> events) {
        this(version, duelRules, events, SynergyRules.NONE);
    }

    /**
     * The resolution contract of this ruleset: always {@link ResolutionContract#V2}. This type can
     * only express v2 content; contract-v3 rulesets are {@code game.v3.content.ContentRuleset}s.
     */
    public ResolutionContract contract() {
        return ResolutionContract.V2;
    }

    public EventRules eventRules() {
        return new EventRules(events);
    }
}
