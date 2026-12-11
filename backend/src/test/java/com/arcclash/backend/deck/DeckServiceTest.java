package com.arcclash.backend.deck;

import com.arcclash.backend.match.error.MatchProblem;
import com.arcclash.backend.match.error.MatchProblemException;
import com.arcclash.backend.ruleset.development.DevelopmentContent;
import org.junit.jupiter.api.Test;
import org.springframework.mock.env.MockEnvironment;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Custom decks exist only for enabled development packs (E6 plan D1, D2): with development content
 * off, and always under the production profile, every deck request is unavailable.
 */
class DeckServiceTest {

    @Test
    void theProductionProfileOffersNoRulesetForCustomDecks() {
        MockEnvironment production = new MockEnvironment();
        production.setActiveProfiles("production");
        DeckService decks = new DeckService(new DevelopmentContent(false, production));
        DeckRequest request = new DeckRequest("dev-e5-wave1", List.of(), List.of());

        for (Runnable call : List.<Runnable>of(() -> decks.collection("dev-e5-wave1"), () -> decks.validate(request),
                () -> decks.analyse(request), () -> decks.ruleset("dev-e4-lab"))) {
            assertThatThrownBy(call::run).isInstanceOfSatisfying(MatchProblemException.class,
                    e -> assertThat(e.problem()).isEqualTo(MatchProblem.DEVELOPMENT_CONTENT_UNAVAILABLE));
        }
    }

    @Test
    void enabledDevelopmentContentOffersEachPackAndNothingElse() {
        DeckService decks = new DeckService(new DevelopmentContent(true, new MockEnvironment()));

        assertThat(decks.collection("dev-e5-wave1").characters()).hasSize(60);
        assertThatThrownBy(() -> decks.collection("prototype-2")).isInstanceOf(MatchProblemException.class);
        assertThatThrownBy(() -> decks.collection("expansion-1")).isInstanceOf(MatchProblemException.class);
    }
}
