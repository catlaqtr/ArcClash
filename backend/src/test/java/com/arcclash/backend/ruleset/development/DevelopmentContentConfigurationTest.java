package com.arcclash.backend.ruleset.development;

import org.junit.jupiter.api.Test;
import org.springframework.mock.env.MockEnvironment;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Development content is off by default, explicit to enable, and impossible under the production profile. */
class DevelopmentContentConfigurationTest {

    @Test
    void disabledByDefaultLoadsNoPack() {
        DevelopmentContent content = new DevelopmentContent(false, new MockEnvironment());

        assertThat(content.isEnabled()).isFalse();
        assertThat(content.packs()).isEmpty();
        assertThat(content.pack("dev-e4-lab")).isEmpty();
    }

    @Test
    void enabledLoadsTheValidPacksFromTheClasspath() {
        DevelopmentContent content = new DevelopmentContent(true, new MockEnvironment());

        assertThat(content.isEnabled()).isTrue();
        assertThat(content.packs()).extracting(DevelopmentPack::id).contains("dev-e4-lab");
        assertThat(content.packs()).allSatisfy(pack -> assertThat(pack.ruleset().version()).startsWith("dev-"));
    }

    @Test
    void theProductionProfileRefusesToStartWithDevelopmentContent() {
        MockEnvironment production = new MockEnvironment();
        production.setActiveProfiles("production");

        assertThatThrownBy(() -> new DevelopmentContent(true, production)).isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("production");
        assertThat(new DevelopmentContent(false, production).isEnabled()).isFalse();
    }

    @Test
    void theShippedPropertiesKeepItOffAndOnlyComposeTurnsItOnLocally() throws IOException {
        assertThat(property("/application.properties")).isEqualTo("false");
        assertThat(property("/application-production.properties")).isEqualTo("false");
    }

    private static String property(String file) throws IOException {
        Properties properties = new Properties();
        try (InputStream in = DevelopmentContentConfigurationTest.class.getResourceAsStream(file)) {
            properties.load(in);
        }
        return properties.getProperty(DevelopmentContent.ENABLED_PROPERTY);
    }
}
