package com.arcclash.backend.match.service;

import com.arcclash.backend.TestcontainersConfiguration;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.game.rules.RuleViolation;
import com.arcclash.backend.match.entity.MatchDraftOfferEntity;
import com.arcclash.backend.match.error.MatchProblem;
import com.arcclash.backend.match.error.MatchProblemException;
import com.arcclash.backend.match.model.MatchStatus;
import com.arcclash.backend.match.repository.MatchDraftOfferRepository;
import com.arcclash.backend.match.repository.MatchDraftPickRepository;
import com.arcclash.backend.match.repository.MatchDuelRepository;
import com.arcclash.backend.match.repository.MatchDuelSubmissionRepository;
import com.arcclash.backend.match.repository.MatchEventOfferRepository;
import com.arcclash.backend.match.repository.MatchMagicSelectionRepository;
import com.arcclash.backend.match.repository.MatchRepository;
import com.arcclash.backend.match.repository.MatchSetRepository;
import com.arcclash.backend.match.service.MatchCommandService.DraftPick;
import com.arcclash.backend.match.service.MatchCommandService.DuelSubmission;
import com.arcclash.backend.match.service.MatchCommandService.EventChoice;
import com.arcclash.backend.match.service.MatchCommandService.MagicSelectionCommand;
import com.arcclash.backend.match.service.MatchCreationService.CreatedMatch;
import com.arcclash.backend.match.service.PveMatchDriver.Session;
import com.arcclash.backend.match.view.MatchView;
import com.arcclash.backend.match.view.MatchView.AwaitingAction;
import org.assertj.core.api.ThrowableAssert.ThrowingCallable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.convention.TestBean;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

import static com.arcclash.backend.game.rules.RuleAssertions.assertViolation;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
class PveMatchFlowIntegrationTest {

    /** A controllable clock for the creation replay window. */
    static final class MutableClock extends Clock {
        private Instant now = Instant.parse("2026-11-28T12:00:00Z");

        void advance(Duration duration) {
            now = now.plus(duration);
        }

        @Override
        public ZoneId getZone() {
            return ZoneOffset.UTC;
        }

        @Override
        public Clock withZone(ZoneId zone) {
            return this;
        }

        @Override
        public Instant instant() {
            return now;
        }
    }

    @TestBean
    private Clock clock;

    static Clock clock() {
        return new MutableClock();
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

    private PveMatchDriver driver;
    private MatchInvariants invariants;

    @BeforeEach
    void setUp() {
        driver = new PveMatchDriver(creation, commands, views, 42);
        invariants = new MatchInvariants(matchRepository, setRepository, offerRepository, pickRepository,
                magicRepository, eventOfferRepository, duelRepository, submissionRepository);
    }

    private static void assertProblem(ThrowingCallable call, MatchProblem expected) {
        assertThatThrownBy(call).isInstanceOfSatisfying(MatchProblemException.class,
                e -> assertThat(e.problem()).isEqualTo(expected));
    }

    private MatchView advanceUntil(Session session, AwaitingAction target) {
        MatchView view = driver.view(session);
        while (view.awaiting() != target && view.awaiting() != AwaitingAction.NOTHING) {
            view = driver.step(session);
        }
        return view;
    }

    @Test
    void creationStartsTheDraftWithTheCpuAlreadyDrafted() {
        Session session = driver.create(MatchMode.QUICK_DUEL);
        MatchView view = driver.view(session);

        assertThat(view.status()).isEqualTo(MatchStatus.DRAFTING);
        assertThat(view.awaiting()).isEqualTo(AwaitingAction.YOUR_DRAFT_PICK);
        assertThat(view.you()).isEqualTo(PlayerSide.PLAYER_ONE);
        assertThat(view.draft().pickNumber()).isEqualTo(1);
        assertThat(view.draft().currentOffer()).hasSize(3);
        assertThat(view.rulesetVersion()).isEqualTo("prototype-1");
        List<MatchDraftOfferEntity> cpuOffers = offerRepository
                .findAllByMatchIdOrderBySetNumberAscPickNumberAscOptionNumberAsc(session.matchId()).stream()
                .filter(o -> o.getPlayerSide() == PlayerSide.PLAYER_TWO).toList();
        assertThat(new HashSet<>(cpuOffers.stream().map(MatchDraftOfferEntity::getCharacterId).toList())).hasSize(15);
        assertThat(pickRepository.findAllByMatchIdOrderBySetNumberAscPickNumberAsc(session.matchId()).stream()
                .filter(p -> p.getPlayerSide() == PlayerSide.PLAYER_TWO)).hasSize(5);
        invariants.assertConsistent(session.matchId());
    }

    @Test
    void completeQuickDuelsSatisfyEveryRule() {
        for (long seed = 1; seed <= 6; seed++) {
            PveMatchDriver seeded = new PveMatchDriver(creation, commands, views, seed);
            Session session = seeded.create(MatchMode.QUICK_DUEL);
            MatchView last = driver.view(session);
            while (last.awaiting() != AwaitingAction.NOTHING) {
                last = seeded.step(session);
                invariants.assertConsistent(session.matchId());
            }
            assertThat(last.status()).isEqualTo(MatchStatus.MATCH_COMPLETE);
            assertThat(last.winner()).isNotNull();
            assertThat(Math.max(last.score().yourDuelWins(), last.score().opponentDuelWins())).isEqualTo(3);
            assertThat(last.duels()).hasSizeBetween(3, 5);
            assertThat(last.duels()).allSatisfy(d -> assertThat(d.steps()).isNotEmpty());
            assertThat(last.magic().selected()).hasSize(2);
        }
    }

    @Test
    void draftPicksAreValidatedAndIdempotent() {
        Session session = driver.create(MatchMode.QUICK_DUEL);
        MatchView view = driver.view(session);
        String offered = view.draft().currentOffer().getFirst().id();
        String other = view.draft().currentOffer().get(1).id();

        assertProblem(() -> commands.draftPick(session.matchId(), session.authorization(), new DraftPick(1, 2, offered)),
                MatchProblem.STALE_POSITION);
        String notOffered = "knight_iron_guard".equals(offered) || view.draft().currentOffer().stream()
                .anyMatch(c -> c.id().equals("knight_iron_guard")) ? "mage_star_sage" : "knight_iron_guard";
        if (view.draft().currentOffer().stream().noneMatch(c -> c.id().equals(notOffered))) {
            assertViolation(() -> commands.draftPick(session.matchId(), session.authorization(),
                    new DraftPick(1, 1, notOffered)), RuleViolation.CHARACTER_NOT_OFFERED);
        }

        commands.draftPick(session.matchId(), session.authorization(), new DraftPick(1, 1, offered));
        long version = driver.view(session).version();
        commands.draftPick(session.matchId(), session.authorization(), new DraftPick(1, 1, offered)); // replay

        assertThat(driver.view(session).version()).as("replay changes nothing").isEqualTo(version);
        assertProblem(() -> commands.draftPick(session.matchId(), session.authorization(), new DraftPick(1, 1, other)),
                MatchProblem.ALREADY_SUBMITTED);
        assertProblem(() -> commands.selectMagic(session.matchId(), session.authorization(),
                new MagicSelectionCommand(1, List.of("flame-blade", "time-snare"))), MatchProblem.WRONG_PHASE);
    }

    @Test
    void magicSelectionIsValidatedAndIdempotent() {
        Session session = driver.create(MatchMode.QUICK_DUEL);
        advanceUntil(session, AwaitingAction.YOUR_MAGIC_SELECTION);

        assertViolation(() -> commands.selectMagic(session.matchId(), session.authorization(),
                new MagicSelectionCommand(1, List.of("flame-blade"))), RuleViolation.INVALID_MAGIC_SELECTION);
        assertViolation(() -> commands.selectMagic(session.matchId(), session.authorization(),
                new MagicSelectionCommand(1, List.of("flame-blade", "spirit-burst"))), RuleViolation.INVALID_MAGIC_SELECTION);
        commands.selectMagic(session.matchId(), session.authorization(),
                new MagicSelectionCommand(1, List.of("flame-blade", "time-snare")));
        commands.selectMagic(session.matchId(), session.authorization(),
                new MagicSelectionCommand(1, List.of("time-snare", "flame-blade"))); // replay in any order

        MatchView view = driver.view(session);
        assertThat(view.status()).isEqualTo(MatchStatus.AWAITING_DUEL_SUBMISSION);
        assertThat(view.activeEvent()).isNotNull();
        assertThat(view.opponent().ready()).isTrue();
        assertThat(view.magic().selected()).hasSize(2);
        assertProblem(() -> commands.selectMagic(session.matchId(), session.authorization(),
                new MagicSelectionCommand(1, List.of("flame-blade", "iron-fortress"))), MatchProblem.ALREADY_SUBMITTED);
        invariants.assertConsistent(session.matchId());
    }

    @Test
    void rejectedDuelSubmissionsConsumeNothingAndReplaysReturnTheSameResult() {
        Session session = driver.create(MatchMode.QUICK_DUEL);
        MatchView view = advanceUntil(session, AwaitingAction.YOUR_DUEL_SUBMISSION);
        DuelSubmission legal = driver.submission(view);
        String unselected = view.magic().selected().stream().map(e -> e.card().id()).toList().contains("iron-fortress")
                ? "lightning-dash" : "iron-fortress";
        if (view.magic().selected().stream().noneMatch(e -> e.card().id().equals(unselected))) {
            assertViolation(() -> commands.submitDuel(session.matchId(), session.authorization(),
                    new DuelSubmission(1, 1, legal.characterId(), Stance.ATTACK, unselected)), RuleViolation.MAGIC_NOT_SELECTED);
        }
        assertViolation(() -> commands.submitDuel(session.matchId(), session.authorization(),
                new DuelSubmission(1, 1, "not-in-roster", Stance.ATTACK, null)), RuleViolation.CHARACTER_NOT_IN_ROSTER);
        assertThat(driver.view(session).duels()).as("rejected submissions resolve nothing").isEmpty();

        commands.submitDuel(session.matchId(), session.authorization(), legal);
        MatchView afterFirst = driver.view(session);
        commands.submitDuel(session.matchId(), session.authorization(), legal); // replay
        MatchView afterReplay = driver.view(session);

        assertThat(afterReplay.version()).isEqualTo(afterFirst.version());
        assertThat(afterReplay.duels()).hasSize(1);
        assertProblem(() -> commands.submitDuel(session.matchId(), session.authorization(),
                new DuelSubmission(1, 1, legal.characterId(), legal.stance() == Stance.ATTACK ? Stance.SPEED : Stance.ATTACK,
                        legal.magicId())), MatchProblem.ALREADY_SUBMITTED);
        if (afterReplay.awaiting() == AwaitingAction.YOUR_DUEL_SUBMISSION) {
            assertViolation(() -> commands.submitDuel(session.matchId(), session.authorization(),
                    new DuelSubmission(1, 2, legal.characterId(), Stance.ATTACK, null)), RuleViolation.CHARACTER_ALREADY_PLAYED);
        }
        invariants.assertConsistent(session.matchId());
    }

    @Test
    void humanLoserChoosesOnlyAnOfferedEvent() {
        for (long seed = 100; seed < 130; seed++) {
            PveMatchDriver seeded = new PveMatchDriver(creation, commands, views, seed);
            Session session = seeded.create(MatchMode.QUICK_DUEL);
            MatchView view = seeded.view(session);
            while (view.awaiting() != AwaitingAction.YOUR_EVENT_CHOICE && view.awaiting() != AwaitingAction.NOTHING) {
                view = seeded.step(session);
            }
            if (view.awaiting() != AwaitingAction.YOUR_EVENT_CHOICE) {
                continue;
            }
            int nextDuel = view.duelNumber() + 1;
            List<String> options = view.eventChoice().stream().map(MatchView.EventView::id).toList();
            assertThat(options).hasSize(2).doesNotContain(view.activeEvent().id());
            assertThat(seeded.view(session).eventChoice()).as("reloading never re-rolls")
                    .isEqualTo(view.eventChoice());
            String notOffered = List.of("blood-moon", "heavy-fog", "knights-kingdom", "wind-festival").stream()
                    .filter(id -> !options.contains(id)).findFirst().orElseThrow();
            assertViolation(() -> commands.chooseEvent(session.matchId(), session.authorization(),
                    new EventChoice(1, nextDuel, notOffered)), RuleViolation.EVENT_NOT_OFFERED);

            commands.chooseEvent(session.matchId(), session.authorization(), new EventChoice(1, nextDuel, options.get(1)));
            commands.chooseEvent(session.matchId(), session.authorization(), new EventChoice(1, nextDuel, options.get(1)));

            MatchView after = seeded.view(session);
            assertThat(after.activeEvent().id()).isEqualTo(options.get(1));
            assertThat(after.awaiting()).isEqualTo(AwaitingAction.YOUR_DUEL_SUBMISSION);
            assertProblem(() -> commands.chooseEvent(session.matchId(), session.authorization(),
                    new EventChoice(1, nextDuel, options.getFirst())), MatchProblem.ALREADY_SUBMITTED);
            invariants.assertConsistent(session.matchId());
            return;
        }
        throw new AssertionError("no seed produced a human event choice");
    }

    @Test
    void finishedMatchAcceptsNoFurtherCommands() {
        Session session = driver.create(MatchMode.QUICK_DUEL);
        MatchView last = driver.playToCompletion(session);

        assertProblem(() -> commands.draftPick(session.matchId(), session.authorization(), new DraftPick(1, 9, "x")),
                MatchProblem.MATCH_FINISHED);
        assertProblem(() -> commands.submitDuel(session.matchId(), session.authorization(),
                new DuelSubmission(1, last.duelNumber() + 1, "x", Stance.ATTACK, null)), MatchProblem.MATCH_FINISHED);
    }

    @Test
    void unsupportedModeIsRejectedWithoutCreatingAnything() {
        long before = matchRepository.count();

        assertProblem(() -> creation.create(MatchMode.CHAMPIONSHIP, null), MatchProblem.UNSUPPORTED_MATCH_MODE);
        assertProblem(() -> creation.create(null, null), MatchProblem.UNSUPPORTED_MATCH_MODE);
        assertThat(matchRepository.count()).isEqualTo(before);
    }

    @Test
    void participantTokenIsRequiredAndScopedToItsMatch() {
        Session first = driver.create(MatchMode.QUICK_DUEL);
        Session second = driver.create(MatchMode.QUICK_DUEL);

        assertProblem(() -> views.view(first.matchId(), null), MatchProblem.PARTICIPANT_TOKEN_REQUIRED);
        assertProblem(() -> views.view(first.matchId(), "Basic abc"), MatchProblem.PARTICIPANT_TOKEN_MALFORMED);
        assertProblem(() -> views.view(first.matchId(), "Bearer short"), MatchProblem.PARTICIPANT_TOKEN_MALFORMED);
        assertProblem(() -> views.view(first.matchId(), second.authorization()), MatchProblem.MATCH_NOT_FOUND);
        assertProblem(() -> views.view(UUID.randomUUID(), first.authorization()), MatchProblem.MATCH_NOT_FOUND);
        assertProblem(() -> commands.draftPick(first.matchId(), second.authorization(), new DraftPick(1, 1, "x")),
                MatchProblem.MATCH_NOT_FOUND);
        assertThat(views.view(first.matchId(), first.authorization()).matchId()).isEqualTo(first.matchId());
    }

    @Test
    void creationRetryReissuesTheTokenWithinTheWindowOnly() {
        MutableClock mutableClock = (MutableClock) clock;
        String key = "creation-key-" + UUID.randomUUID();

        CreatedMatch first = creation.create(MatchMode.QUICK_DUEL, key);
        CreatedMatch retry = creation.create(MatchMode.QUICK_DUEL, key);

        assertThat(retry.matchId()).isEqualTo(first.matchId());
        assertThat(retry.replayed()).isTrue();
        assertThat(retry.participantToken()).isNotEqualTo(first.participantToken());
        assertProblem(() -> views.view(first.matchId(), "Bearer " + first.participantToken()), MatchProblem.MATCH_NOT_FOUND);
        assertThat(views.view(first.matchId(), "Bearer " + retry.participantToken()).matchId()).isEqualTo(first.matchId());
        assertProblem(() -> creation.create(MatchMode.CHAMPIONSHIP, key), MatchProblem.UNSUPPORTED_MATCH_MODE);
        assertProblem(() -> creation.create(MatchMode.QUICK_DUEL, "too-short"), MatchProblem.IDEMPOTENCY_KEY_MALFORMED);

        mutableClock.advance(MatchCreationService.CREATION_REPLAY_WINDOW.plusSeconds(1));
        assertProblem(() -> creation.create(MatchMode.QUICK_DUEL, key), MatchProblem.CREATION_REPLAY_EXPIRED);

        String secondKey = "creation-key-" + UUID.randomUUID();
        CreatedMatch other = creation.create(MatchMode.QUICK_DUEL, secondKey);
        Session session = new Session(other.matchId(), "Bearer " + other.participantToken());
        driver.step(session); // first draft pick
        assertProblem(() -> creation.create(MatchMode.QUICK_DUEL, secondKey), MatchProblem.CREATION_REPLAY_EXPIRED);
        assertThat(matchRepository.findById(other.matchId()).orElseThrow().getStatus()).isEqualTo(MatchStatus.DRAFTING);
    }
}
