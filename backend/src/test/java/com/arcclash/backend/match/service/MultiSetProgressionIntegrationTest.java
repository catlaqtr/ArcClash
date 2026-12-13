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
import com.arcclash.backend.match.view.MatchView.AwaitingAction;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;


import static org.assertj.core.api.Assertions.assertThat;

/**
 * The contract-v2 (Standard) orchestration over a whole Championship: a fresh draft and magic
 * selection every set until two set wins (E8 offers Championship through the API).
 */
@SpringBootTest
@Import(TestcontainersConfiguration.class)
class MultiSetProgressionIntegrationTest {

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
    void championshipStartsAFreshDraftAndMagicSelectionEverySetUntilTwoSetWins() {
        PveMatchDriver driver = new PveMatchDriver(creation, commands, views, 7);
        MatchInvariants invariants = new MatchInvariants(matchRepository, setRepository, offerRepository, pickRepository,
                magicRepository, eventOfferRepository, duelRepository, submissionRepository);
        Session session = driver.create(MatchMode.CHAMPIONSHIP);

        MatchView view = driver.view(session);
        int setsSeen = 1;
        while (view.awaiting() != AwaitingAction.NOTHING) {
            int setBefore = view.setNumber();
            view = driver.step(session);
            invariants.assertConsistent(session.matchId());
            if (view.setNumber() != setBefore) {
                setsSeen++;
                assertThat(view.status()).isEqualTo(MatchStatus.DRAFTING);
                assertThat(view.draft().pickNumber()).isEqualTo(1);
                assertThat(view.roster()).as("fresh roster").isEmpty();
                assertThat(view.magic().selected()).as("magic resets every set").isEmpty();
                assertThat(view.score().yourDuelWins() + view.score().opponentDuelWins()).isZero();
                assertThat(view.opponent().revealedFighters()).isEmpty();
                int newSet = view.setNumber();
                assertThat(pickRepository.findAllByMatchIdOrderBySetNumberAscPickNumberAsc(session.matchId()).stream()
                        .filter(p -> p.getSetNumber() == newSet && p.getPlayerSide() == PlayerSide.PLAYER_TWO))
                        .as("CPU drafted the new set").hasSize(5);
            }
        }

        assertThat(view.status()).isEqualTo(MatchStatus.MATCH_COMPLETE);
        assertThat(setsSeen).isBetween(2, 3);
        assertThat(Math.max(view.score().yourSetWins(), view.score().opponentSetWins())).isEqualTo(2);
        assertThat(setRepository.findAllByMatchIdOrderBySetNumberAsc(session.matchId())).hasSize(setsSeen);
    }
}
