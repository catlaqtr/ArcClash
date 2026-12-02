package com.arcclash.backend.match.service;

import com.arcclash.backend.TestcontainersConfiguration;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.match.model.MatchStatus;
import com.arcclash.backend.match.repository.MatchDraftOfferRepository;
import com.arcclash.backend.match.repository.MatchDraftPickRepository;
import com.arcclash.backend.match.repository.MatchDuelRepository;
import com.arcclash.backend.match.repository.MatchDuelSubmissionRepository;
import com.arcclash.backend.match.repository.MatchEventOfferRepository;
import com.arcclash.backend.match.repository.MatchMagicSelectionRepository;
import com.arcclash.backend.match.repository.MatchRepository;
import com.arcclash.backend.match.repository.MatchSetRepository;
import com.arcclash.backend.match.service.PveMatchDriver.Session;
import com.arcclash.backend.match.view.MatchView;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.util.EnumMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/** Many complete seeded matches: every rule invariant holds for every one of them. */
@SpringBootTest
@Import(TestcontainersConfiguration.class)
class PveSoakTest {

    private static final int MATCHES = 100;

    @Autowired
    private MatchCreationService creation;
    @Autowired
    private MatchCommandService commands;
    @Autowired
    private MatchViewService views;
    @Autowired
    private MatchRepository matchRepository;
    @Autowired
    private MatchSetRepository setRepository;
    @Autowired
    private MatchDraftOfferRepository offerRepository;
    @Autowired
    private MatchDraftPickRepository pickRepository;
    @Autowired
    private MatchMagicSelectionRepository magicRepository;
    @Autowired
    private MatchEventOfferRepository eventOfferRepository;
    @Autowired
    private MatchDuelRepository duelRepository;
    @Autowired
    private MatchDuelSubmissionRepository submissionRepository;

    @Test
    void hundredsOfSeededMatchesAllSatisfyTheRules() {
        MatchInvariants invariants = new MatchInvariants(matchRepository, setRepository, offerRepository,
                pickRepository, magicRepository, eventOfferRepository, duelRepository, submissionRepository);
        Map<PlayerSide, Integer> winners = new EnumMap<>(PlayerSide.class);
        int humanEventChoices = 0;
        for (long seed = 1; seed <= MATCHES; seed++) {
            PveMatchDriver driver = new PveMatchDriver(creation, commands, views, seed);
            Session session = driver.create(MatchMode.QUICK_DUEL);
            MatchView view = driver.view(session);
            while (view.awaiting() != MatchView.AwaitingAction.NOTHING) {
                if (view.awaiting() == MatchView.AwaitingAction.YOUR_EVENT_CHOICE) {
                    humanEventChoices++;
                }
                view = driver.step(session);
            }
            invariants.assertConsistent(session.matchId());
            assertThat(view.status()).isEqualTo(MatchStatus.MATCH_COMPLETE);
            winners.merge(view.winner(), 1, Integer::sum);
        }
        assertThat(winners.values().stream().mapToInt(Integer::intValue).sum()).isEqualTo(MATCHES);
        assertThat(winners).as("both sides win some matches").containsKeys(PlayerSide.PLAYER_ONE, PlayerSide.PLAYER_TWO);
        assertThat(humanEventChoices).as("loser event choices were exercised").isPositive();
    }
}
