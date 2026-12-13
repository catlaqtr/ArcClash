package com.arcclash.backend.ruleset.development;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.core.env.Profiles;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

/**
 * The local development content path (expansion specification 13.5, TD-9).
 *
 * <ul>
 *     <li>Off unless {@value #ENABLED_PROPERTY} is {@code true} (Docker Compose turns it on for local
 *         play). Off, it loads nothing and offers nothing.</li>
 *     <li>Refused under the {@value #PRODUCTION_PROFILE} profile: the application does not start, so
 *         a deployed environment can never offer development content.</li>
 *     <li>Packs come from {@value #LOCATION}; a pack that fails its checks is skipped and logged.</li>
 * </ul>
 */
@Component
public class DevelopmentContent {
    public static final String ENABLED_PROPERTY = "arcclash.development-content.enabled";
    public static final String PRODUCTION_PROFILE = "production";
    static final String LOCATION = "classpath*:content/development/*/ruleset.json";
    static final String CPU_DECKS = "cpu-decks.json";

    private static final Logger log = LoggerFactory.getLogger(DevelopmentContent.class);

    private final boolean enabled;
    private final boolean production;
    private final Map<String, DevelopmentPack> packs;

    @Autowired
    public DevelopmentContent(@Value("${" + ENABLED_PROPERTY + ":false}") boolean enabled, Environment environment) {
        if (enabled && environment.acceptsProfiles(Profiles.of(PRODUCTION_PROFILE))) {
            throw new IllegalStateException(ENABLED_PROPERTY + " must not be true under the '" + PRODUCTION_PROFILE
                    + "' profile: development content is local only");
        }
        this.enabled = enabled;
        this.production = environment.acceptsProfiles(Profiles.of(PRODUCTION_PROFILE));
        this.packs = enabled ? load() : Map.of();
    }

    /** For tests: the given packs, enabled. */
    public DevelopmentContent(List<DevelopmentPack> packs) {
        this.enabled = true;
        this.production = false;
        Map<String, DevelopmentPack> byId = new TreeMap<>();
        packs.forEach(pack -> byId.put(pack.id(), pack));
        this.packs = Collections.unmodifiableMap(byId);
    }

    public boolean isEnabled() {
        return enabled;
    }

    /**
     * Whether development matches already in the database may be viewed and continued. Locally they
     * stay recoverable even with development content switched off (their ruleset document is stored,
     * so no pack is needed). Under the {@code production} profile they are refused entirely: a
     * database copied from a development machine must never serve development content in production.
     */
    public boolean allowsExistingDevelopmentMatches() {
        return !production;
    }

    /** The available packs, by id. Empty when disabled. */
    public List<DevelopmentPack> packs() {
        return List.copyOf(packs.values());
    }

    public Optional<DevelopmentPack> pack(String id) {
        return Optional.ofNullable(id).map(packs::get);
    }

    private static Map<String, DevelopmentPack> load() {
        Map<String, DevelopmentPack> loaded = new TreeMap<>();
        Resource[] rulesets;
        try {
            rulesets = new PathMatchingResourcePatternResolver().getResources(LOCATION);
        } catch (IOException e) {
            log.error("Development content could not be listed; none is offered", e);
            return Map.of();
        }
        for (Resource ruleset : rulesets) {
            try {
                Resource cpuDecks = ruleset.createRelative(CPU_DECKS);
                DevelopmentPack pack = DevelopmentPack.read(read(ruleset), read(ruleset.createRelative("pack.json")),
                        cpuDecks.exists() ? read(cpuDecks) : null);
                if (loaded.putIfAbsent(pack.id(), pack) != null) {
                    log.error("Development pack {} is defined twice; the second one is skipped", pack.id());
                    continue;
                }
                log.info("Development pack {} loaded (content hash {}, {} warning(s), {} CPU deck(s))", pack.id(),
                        pack.contentHash(), pack.report().warnings().size(), pack.cpuDecks().size());
            } catch (IOException | RuntimeException e) {
                log.error("Development pack at {} skipped: {}", ruleset.getDescription(), e.getMessage());
            }
        }
        return Collections.unmodifiableMap(loaded);
    }

    private static String read(Resource resource) throws IOException {
        try (var in = resource.getInputStream()) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
