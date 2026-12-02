package com.arcclash.backend.match.service;

import com.arcclash.backend.game.match.MatchMode;
import org.springframework.stereotype.Component;

import java.util.EnumSet;
import java.util.Set;

/**
 * Which match modes can be created. Phase 2 supports playable PvE Quick Duel only; the persisted
 * model and orchestration are multi-set capable, but Championship is not offered yet (owner
 * decision 2026-11-28).
 */
@Component
public class MatchModePolicy {

    private final Set<MatchMode> supported;

    public MatchModePolicy() {
        this(EnumSet.of(MatchMode.QUICK_DUEL));
    }

    public MatchModePolicy(Set<MatchMode> supported) {
        this.supported = EnumSet.copyOf(supported);
    }

    public boolean isSupported(MatchMode mode) {
        return mode != null && supported.contains(mode);
    }
}
