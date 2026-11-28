package com.arcclash.backend;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.postgresql.PostgreSQLContainer;

/**
 * Shared PostgreSQL container for every test that boots the Spring context.
 *
 * <p>Import this configuration with {@code @Import(TestcontainersConfiguration.class)}.
 * Because the container is a bean, Spring's test-context cache reuses one container
 * for all test classes that share the same context configuration. The image version
 * matches {@code compose.yaml}.
 */
@TestConfiguration(proxyBeanMethods = false)
public class TestcontainersConfiguration {

    @Bean
    @ServiceConnection
    PostgreSQLContainer postgresContainer() {
        return new PostgreSQLContainer("postgres:17");
    }
}
