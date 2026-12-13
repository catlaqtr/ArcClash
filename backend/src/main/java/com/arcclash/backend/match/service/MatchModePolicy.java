package com.arcclash.backend.match.service;

import com.arcclash.backend.game.match.MatchMode;
import org.springframework.stereotype.Component;

import java.util.EnumSet;
import java.util.Set;

/**
 * Which match modes can be created. Quick Duel since Phase 2; Championship (best of three sets,
 * expansion specification 13.2) since E8, for Standard and development matches alike. The policy
 * stays injectable so tests can narrow it.
 */
@Component
public class MatchModePolicy {

    private final Set<MatchMode> supported;

    public MatchModePolicy() {
        this(EnumSet.allOf(MatchMode.class));
    }

    public MatchModePolicy(Set<MatchMode> supported) {
        this.supported = EnumSet.copyOf(supported);
    }

    public boolean isSupported(MatchMode mode) {
        return mode != null && supported.contains(mode);
    }
}
