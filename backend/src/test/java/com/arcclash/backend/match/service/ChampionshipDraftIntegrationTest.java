package com.arcclash.backend.match.service;

import com.arcclash.backend.TestcontainersConfiguration;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.game.random.RandomSource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.convention.TestBean;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Championship sets are fresh drafts (LOCKED). Uses a deterministic random source that always
 * takes the first remaining card, so later sets are guaranteed to offer earlier picks again.
 */
@SpringBootTest
@Import(TestcontainersConfiguration.class)
class ChampionshipDraftIntegrationTest {

    @TestBean
    private RandomSource randomSource;

    @Autowired
    private MatchService matches;
    @Autowired
    private MatchDraftService draft;
    @Autowired
    private MatchDraftPickService picks;

    static RandomSource randomSource() {
        return bound -> 0;
    }

    private List<String> draftSet(UUID match, int setNumber) {
        List<String> offered = new ArrayList<>();
        for (int pick = 1; pick <= 5; pick++) {
            List<String> offer = draft.getOrCreateDraftOffers(match, PlayerSide.PLAYER_ONE, setNumber, pick);
            offered.addAll(offer);
            picks.saveDraftPick(match, PlayerSide.PLAYER_ONE, setNumber, pick, offer.getFirst());
        }
        return offered;
    }

    @Test
    void laterSetsCanOfferAndDraftCharactersPickedInEarlierSets() {
        UUID match = matches.createMatch(MatchMode.CHAMPIONSHIP);
        matches.startDrafting(match);

        draftSet(match, 1);
        Set<String> setOnePicks = new HashSet<>(picks.getSetCharacterIds(match, PlayerSide.PLAYER_ONE, 1));
        List<String> setTwoOffered = draftSet(match, 2);
        List<String> setThreeOffered = draftSet(match, 3);

        assertThat(new HashSet<>(setTwoOffered)).hasSize(15);
        assertThat(new HashSet<>(setThreeOffered)).hasSize(15);
        assertThat(picks.getSetCharacterIds(match, PlayerSide.PLAYER_ONE, 2))
                .as("set 2 is drafted from the full deck again")
                .containsExactlyInAnyOrderElementsOf(setOnePicks);
        assertThat(picks.getSetCharacterIds(match, PlayerSide.PLAYER_ONE, 3))
                .containsExactlyInAnyOrderElementsOf(setOnePicks);
    }
}
