package com.arcclash.backend.config;

import com.arcclash.backend.game.character.CharacterCatalog;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.random.SecureRandomSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Exposes the framework-free game domain components as Spring beans. */
@Configuration(proxyBeanMethods = false)
public class GameConfiguration {

    @Bean
    RandomSource randomSource() {
        return new SecureRandomSource();
    }

    @Bean
    CharacterCatalog characterCatalog() {
        return new CharacterCatalog();
    }
}
