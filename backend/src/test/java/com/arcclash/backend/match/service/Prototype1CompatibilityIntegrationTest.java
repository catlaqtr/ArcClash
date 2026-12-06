package com.arcclash.backend.match.service;

import com.arcclash.backend.TestcontainersConfiguration;
import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.game.ruleset.StarterContent;
import com.arcclash.backend.match.entity.MatchDuelEntity;
import com.arcclash.backend.match.repository.MatchDraftOfferRepository;
import com.arcclash.backend.match.repository.MatchDraftPickRepository;
import com.arcclash.backend.match.repository.MatchDuelRepository;
import com.arcclash.backend.match.repository.MatchDuelSubmissionRepository;
import com.arcclash.backend.match.repository.MatchEventOfferRepository;
import com.arcclash.backend.match.repository.MatchMagicSelectionRepository;
import com.arcclash.backend.match.repository.MatchParticipantRepository;
import com.arcclash.backend.match.repository.MatchRepository;
import com.arcclash.backend.match.repository.MatchSetRepository;
import com.arcclash.backend.match.service.PveMatchDriver.Session;
import com.arcclash.backend.match.snapshot.GameSnapshotCodec;
import com.arcclash.backend.match.view.MatchView;
import com.arcclash.backend.match.view.MatchView.AwaitingAction;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.convention.TestBean;
import tools.jackson.databind.JsonNode;

import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Backward compatibility (D11): a prototype-1 match keeps its original cards, events, CPU and
 * rules, and stores version-1 documents, exactly as before Phase 3. The content bean is
 * overridden to create prototype-1 matches the way Phase 2 created them.
 */
@SpringBootTest
@Import(TestcontainersConfiguration.class)
class Prototype1CompatibilityIntegrationTest {

    private static final Set<String> PROTOTYPE_1_EVENTS = Set.of("blood-moon", "heavy-fog", "knights-kingdom", "wind-festival");
    private static final Set<String> PROTOTYPE_1_MAGIC = Set.of("flame-blade", "iron-fortress", "lightning-dash",
            "dual-momentum", "weakening-curse", "armor-shatter", "time-snare", "winters-grasp");
    private static final Set<String> VERSION_1_STEPS = Set.of("FIGHTER_REVEALED", "STAT_MODIFIED", "STAT_FLOORED",
            "BASE_POWER_CALCULATED", "COUNTER_BONUS_APPLIED", "POWER_MODIFIED", "FINAL_POWER", "TIE_BROKEN",
            "WINNER_DECLARED");

    @TestBean
    private StarterContent newMatchContent;

    static StarterContent newMatchContent() {
        return StarterContent.PROTOTYPE_1;
    }

    @Autowired
    private MatchCreationService creation;
    @Autowired
    private MatchCommandService commands;
    @Autowired
    private MatchViewService views;
    @Autowired
    private MatchRepository matchRepository;
    @Autowired
    private MatchParticipantRepository participants;
    @Autowired
    private MatchSetRepository sets;
    @Autowired
    private MatchDraftOfferRepository offers;
    @Autowired
    private MatchDraftPickRepository picks;
    @Autowired
    private MatchMagicSelectionRepository magic;
    @Autowired
    private MatchEventOfferRepository eventOffers;
    @Autowired
    private MatchDuelRepository duels;
    @Autowired
    private MatchDuelSubmissionRepository submissions;
    @Autowired
    private GameSnapshotCodec codec;

    @Test
    void prototypeOneMatchesPlayExactlyAsInPhaseTwo() {
        MatchInvariants invariants = new MatchInvariants(matchRepository, sets, offers, picks, magic, eventOffers, duels,
                submissions);
        for (long seed = 1; seed <= 8; seed++) {
            PveMatchDriver driver = new PveMatchDriver(creation, commands, views, seed);
            Session session = driver.create(MatchMode.QUICK_DUEL);
            MatchView last = driver.view(session);
            assertThat(last.rulesetVersion()).isEqualTo("prototype-1");
            while (last.awaiting() != AwaitingAction.NOTHING) {
                last = driver.step(session);
                invariants.assertConsistent(session.matchId());
                // B4 with the pinned prototype-1 rules: no synergies, ever.
                assertThat(last.yourSynergies().roster()).isEmpty();
                assertThat(last.yourSynergies().battleOrder()).isEmpty();
                assertThat(last.yourSynergies().fighters()).allSatisfy(f -> assertThat(f.synergies()).isEmpty());
            }

            var match = matchRepository.findById(session.matchId()).orElseThrow();
            assertThat(codec.readTree(match.getRulesetSnapshot()).get("formatVersion").asInt()).isEqualTo(1);
            assertThat(codec.readRuleset(match.getRulesetSnapshot()).synergies().isEmpty()).isTrue();
            participants.findAllByMatchId(session.matchId()).forEach(participant -> {
                assertThat(codec.readTree(participant.getDeckSnapshot()).get("formatVersion").asInt()).isEqualTo(1);
                assertThat(codec.readDeck(participant.getDeckSnapshot()).magic())
                        .extracting(m -> m.getId()).containsExactlyInAnyOrderElementsOf(PROTOTYPE_1_MAGIC);
            });
            List<MatchDuelEntity> played = duels.findAllByMatchIdOrderBySetNumberAscDuelNumberAsc(session.matchId());
            assertThat(played).extracting(MatchDuelEntity::getEventId).allMatch(PROTOTYPE_1_EVENTS::contains);
            for (MatchDuelEntity duel : played) {
                JsonNode resolution = codec.readTree(duel.getResolution());
                assertThat(resolution.get("formatVersion").asInt()).isEqualTo(1);
                assertThat(resolution.get("playerOne").has("counterBonusCancelled")).isFalse();
                resolution.get("steps").forEach(step -> assertThat(step.get("type").asString()).isIn(VERSION_1_STEPS));
            }
            assertThat(last.duels()).allSatisfy(d -> {
                assertThat(d.playerOne().finalStance()).isEqualTo(d.playerOne().stance());
                assertThat(d.playerTwo().finalStance()).isEqualTo(d.playerTwo().stance());
            });
            assertThat(participants.findAllByMatchId(session.matchId())).filteredOn(p -> p.getCpuStrategy() != null)
                    .singleElement().satisfies(cpu -> assertThat(cpu.getCpuStrategy()).isEqualTo("weighted-v1"));
        }
    }
}
