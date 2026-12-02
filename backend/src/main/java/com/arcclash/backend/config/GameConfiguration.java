package com.arcclash.backend.config;

import com.arcclash.backend.game.character.CharacterCatalog;
import com.arcclash.backend.game.cpu.CpuStrategy;
import com.arcclash.backend.game.cpu.WeightedCpuStrategy;
import com.arcclash.backend.game.match.MatchDuelCoordinator;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.random.SecureRandomSource;
import com.arcclash.backend.game.ruleset.StarterContent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

/** Exposes the framework-free game domain components as Spring beans. */
@Configuration(proxyBeanMethods = false)
public class GameConfiguration {

    @Bean
    RandomSource randomSource() {
        return new SecureRandomSource();
    }

    /**
     * What newly created matches pin (owner decision D11). Fixed in code; tests may override the
     * bean to create matches of an older ruleset. Not a runtime flag: no property selects it.
     */
    @Bean
    StarterContent newMatchContent() {
        return StarterContent.FOR_NEW_MATCHES;
    }

    @Bean
    CharacterCatalog characterCatalog() {
        return new CharacterCatalog();
    }

    @Bean
    Clock clock() {
        return Clock.systemUTC();
    }

    @Bean
    MatchDuelCoordinator matchDuelCoordinator() {
        return new MatchDuelCoordinator();
    }

    @Bean
    CpuStrategy weightedCpuStrategy(RandomSource randomSource) {
        return new WeightedCpuStrategy(randomSource);
    }
}
