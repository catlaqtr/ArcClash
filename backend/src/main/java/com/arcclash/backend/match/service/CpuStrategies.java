package com.arcclash.backend.match.service;

import com.arcclash.backend.game.cpu.CpuStrategy;
import com.arcclash.backend.match.error.MatchDataCorruptionException;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/** Registry of CPU strategies by the id recorded on the CPU participant. */
@Component
public class CpuStrategies {

    /** Strategy used for new PvE matches. */
    public static final String DEFAULT_STRATEGY = "weighted-v1";

    private final Map<String, CpuStrategy> byId;

    public CpuStrategies(List<CpuStrategy> strategies) {
        this.byId = strategies.stream().collect(Collectors.toUnmodifiableMap(CpuStrategy::id, Function.identity()));
        if (!byId.containsKey(DEFAULT_STRATEGY)) {
            throw new IllegalStateException("default CPU strategy " + DEFAULT_STRATEGY + " is not registered");
        }
    }

    public CpuStrategy get(String id) {
        CpuStrategy strategy = byId.get(id);
        if (strategy == null) {
            throw new MatchDataCorruptionException("unknown CPU strategy " + id);
        }
        return strategy;
    }
}
