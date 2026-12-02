package com.arcclash.backend.match.service;

import com.arcclash.backend.TestcontainersConfiguration;
import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.ruleset.StarterContent;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.magic.MagicCardDefinition;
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
import com.arcclash.backend.match.repository.MatchParticipantRepository;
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
import org.springframework.jdbc.core.JdbcTemplate;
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
    private MatchParticipantRepository participantRepository;
    @Autowired
    private JdbcTemplate jdbc;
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
        assertThat(view.rulesetVersion()).as("new matches pin prototype-2 (D11)").isEqualTo("prototype-2");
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
                MatchView next = seeded.step(session);
                assertThat(next.version()).as("every change increases the version, even with a fixed clock")
                        .isGreaterThan(last.version());
                last = next;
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
        List<String> offerIds = view.draft().currentOffer().stream().map(MatchView.CardView::id).toList();
        String notOffered = Deck.starter().characters().stream().map(CharacterDefinition::getId)
                .filter(id -> !offerIds.contains(id)).findFirst().orElseThrow();
        assertViolation(() -> commands.draftPick(session.matchId(), session.authorization(),
                new DraftPick(1, 1, notOffered)), RuleViolation.CHARACTER_NOT_OFFERED);
        assertThat(driver.view(session).version()).as("rejected commands change nothing").isEqualTo(view.version());

        commands.draftPick(session.matchId(), session.authorization(), new DraftPick(1, 1, offered));
        long version = driver.view(session).version();
        assertThat(version).isGreaterThan(view.version());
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
        List<String> selected = view.magic().selected().stream().map(e -> e.card().id()).toList();
        String unselected = StarterContent.FOR_NEW_MATCHES.deck().magic().stream().map(MagicCardDefinition::getId)
                .filter(id -> !selected.contains(id)).findFirst().orElseThrow();
        assertViolation(() -> commands.submitDuel(session.matchId(), session.authorization(),
                new DuelSubmission(1, 1, legal.characterId(), Stance.ATTACK, unselected)), RuleViolation.MAGIC_NOT_SELECTED);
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
        if (afterReplay.awaiting() == AwaitingAction.YOUR_EVENT_CHOICE) { // the human lost duel 1
            commands.chooseEvent(session.matchId(), session.authorization(),
                    new EventChoice(1, 2, afterReplay.eventChoice().getFirst().id()));
        }
        assertThat(driver.view(session).awaiting()).isEqualTo(AwaitingAction.YOUR_DUEL_SUBMISSION);
        assertViolation(() -> commands.submitDuel(session.matchId(), session.authorization(),
                new DuelSubmission(1, 2, legal.characterId(), Stance.ATTACK, null)), RuleViolation.CHARACTER_ALREADY_PLAYED);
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

        // An exact replay of a filled position is still authorized first: it never answers another caller.
        String picked = driver.view(first).draft().currentOffer().getFirst().id();
        DraftPick pick = new DraftPick(1, 1, picked);
        commands.draftPick(first.matchId(), first.authorization(), pick);
        assertProblem(() -> commands.draftPick(first.matchId(), null, pick), MatchProblem.PARTICIPANT_TOKEN_REQUIRED);
        assertProblem(() -> commands.draftPick(first.matchId(), "Bearer short", pick),
                MatchProblem.PARTICIPANT_TOKEN_MALFORMED);
        assertProblem(() -> commands.draftPick(first.matchId(), second.authorization(), pick), MatchProblem.MATCH_NOT_FOUND);
        commands.draftPick(first.matchId(), first.authorization(), pick); // the owner's replay succeeds
    }

    @Test
    void creationRetryReissuesAnUnusedTokenWithinTheWindowOnly() {
        MutableClock mutableClock = (MutableClock) clock;
        String key = "creation-key-" + UUID.randomUUID();

        CreatedMatch first = creation.create(MatchMode.QUICK_DUEL, key);
        CreatedMatch retry = creation.create(MatchMode.QUICK_DUEL, key);
        CreatedMatch secondRetry = creation.create(MatchMode.QUICK_DUEL, key);

        assertThat(List.of(retry.matchId(), secondRetry.matchId())).containsOnly(first.matchId());
        assertThat(retry.replayed()).isTrue();
        assertThat(new HashSet<>(List.of(first.participantToken(), retry.participantToken(),
                secondRetry.participantToken()))).hasSize(3);
        assertProblem(() -> views.view(first.matchId(), "Bearer " + first.participantToken()), MatchProblem.MATCH_NOT_FOUND);
        assertProblem(() -> views.view(first.matchId(), "Bearer " + retry.participantToken()), MatchProblem.MATCH_NOT_FOUND);
        assertProblem(() -> creation.create(MatchMode.CHAMPIONSHIP, key), MatchProblem.UNSUPPORTED_MATCH_MODE);
        assertProblem(() -> creation.create(MatchMode.QUICK_DUEL, "too-short"), MatchProblem.IDEMPOTENCY_KEY_MALFORMED);
        assertProblem(() -> creation.create(MatchMode.QUICK_DUEL, "0".repeat(40)), MatchProblem.IDEMPOTENCY_KEY_MALFORMED);

        mutableClock.advance(MatchCreationService.CREATION_REPLAY_WINDOW.plusSeconds(1));
        assertProblem(() -> creation.create(MatchMode.QUICK_DUEL, key), MatchProblem.CREATION_REPLAY_EXPIRED);
        assertThat(views.view(first.matchId(), "Bearer " + secondRetry.participantToken()).matchId())
                .as("an expired retry leaves the current token working").isEqualTo(first.matchId());

        String pickedKey = "creation-key-" + UUID.randomUUID();
        CreatedMatch picked = creation.create(MatchMode.QUICK_DUEL, pickedKey);
        driver.step(new Session(picked.matchId(), "Bearer " + picked.participantToken())); // first draft pick
        assertProblem(() -> creation.create(MatchMode.QUICK_DUEL, pickedKey), MatchProblem.CREATION_REPLAY_EXPIRED);
        assertThat(matchRepository.findById(picked.matchId()).orElseThrow().getStatus()).isEqualTo(MatchStatus.DRAFTING);
    }

    /** Duels resolve with the counter bonus pinned in the match's ruleset snapshot, not a global default. */
    @Test
    void duelsResolveWithTheMatchesPinnedCounterBonus() {
        boolean counterSeen = false;
        for (long seed = 300; seed < 310 && !counterSeen; seed++) {
            PveMatchDriver seeded = new PveMatchDriver(creation, commands, views, seed);
            Session session = seeded.create(MatchMode.QUICK_DUEL);
            jdbc.update("UPDATE matches SET ruleset_snapshot = jsonb_set(ruleset_snapshot, '{counterBonus}', '9')"
                    + " WHERE id = ?", session.matchId());

            MatchView last = seeded.playToCompletion(session);

            for (MatchView.DuelResultView duel : last.duels()) {
                assertThat(List.of(duel.playerOne().counterBonus(), duel.playerTwo().counterBonus()))
                        .allSatisfy(bonus -> assertThat(bonus).isIn(0, 9));
                counterSeen |= duel.playerOne().counterBonus() == 9 || duel.playerTwo().counterBonus() == 9;
            }
        }
        assertThat(counterSeen).as("some duel was won or lost with a stance counter").isTrue();
    }

    /** A leaked or colliding idempotency key cannot take over a match whose token is already in use. */
    @Test
    void creationRetryCannotReplaceATokenThatWasUsed() {
        String viewedKey = "creation-key-" + UUID.randomUUID();
        CreatedMatch viewed = creation.create(MatchMode.QUICK_DUEL, viewedKey);
        String owner = "Bearer " + viewed.participantToken();
        views.view(viewed.matchId(), owner); // first use: a read

        assertProblem(() -> creation.create(MatchMode.QUICK_DUEL, viewedKey), MatchProblem.CREATION_REPLAY_EXPIRED);
        assertThat(views.view(viewed.matchId(), owner).matchId()).isEqualTo(viewed.matchId());

        String rejectedKey = "creation-key-" + UUID.randomUUID();
        CreatedMatch rejected = creation.create(MatchMode.QUICK_DUEL, rejectedKey);
        String rejectedOwner = "Bearer " + rejected.participantToken();
        assertProblem(() -> commands.draftPick(rejected.matchId(), rejectedOwner, new DraftPick(1, 2, "x")),
                MatchProblem.STALE_POSITION); // first use: a rejected command still counts

        assertProblem(() -> creation.create(MatchMode.QUICK_DUEL, rejectedKey), MatchProblem.CREATION_REPLAY_EXPIRED);
        assertThat(views.view(rejected.matchId(), rejectedOwner).status()).isEqualTo(MatchStatus.DRAFTING);
        assertThat(participantRepository.findByMatchIdAndSeat(rejected.matchId(), PlayerSide.PLAYER_ONE).orElseThrow()
                .getAccessTokenUsedAt()).isNotNull();
    }
}
