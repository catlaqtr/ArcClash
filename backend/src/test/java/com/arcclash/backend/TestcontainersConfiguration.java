package com.arcclash.backend;

import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.random.SeededRandomSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.testcontainers.postgresql.PostgreSQLContainer;

/**
 * Shared test infrastructure for every test that boots the Spring context.
 *
 * <p>Import this configuration with {@code @Import(TestcontainersConfiguration.class)}.
 * Because the container is a bean, Spring's test-context cache reuses one container
 * for all test classes that share the same context configuration. The image version
 * matches {@code compose.yaml}.
 *
 * <p><b>Reproducible randomness.</b> Server-side random outcomes (draft offers, events, priority
 * markers, CPU choices) come from a seeded source instead of {@code SecureRandom}. Each test
 * context logs its seed; a failure can be replayed with
 * {@code ./mvnw verify -Darcclash.test.seed=<seed>} (exactly for sequential tests; concurrent
 * tests consume the sequence in a timing-dependent order). Without the property every run uses a
 * new seed, so repeated runs keep exploring different games.
 */
@TestConfiguration(proxyBeanMethods = false)
public class TestcontainersConfiguration {

    public static final String SEED_PROPERTY = "arcclash.test.seed";
    private static final Logger log = LoggerFactory.getLogger(TestcontainersConfiguration.class);

    @Bean
    @ServiceConnection
    PostgreSQLContainer postgresContainer() {
        return new PostgreSQLContainer("postgres:17");
    }

    @Bean
    @Primary
    RandomSource seededTestRandomSource() {
        long seed = Long.getLong(SEED_PROPERTY, System.nanoTime());
        log.info("Server-side random seed for this test context: {} (replay with -D{}={})", seed, SEED_PROPERTY, seed);
        return new SeededRandomSource(seed);
    }
}
