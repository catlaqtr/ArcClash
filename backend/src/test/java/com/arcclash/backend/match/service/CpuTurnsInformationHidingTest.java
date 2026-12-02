package com.arcclash.backend.match.service;

import com.arcclash.backend.game.cpu.CpuDraftContext;
import com.arcclash.backend.game.cpu.CpuDuelContext;
import com.arcclash.backend.game.cpu.CpuDuelDecision;
import com.arcclash.backend.game.cpu.CpuEventContext;
import com.arcclash.backend.game.cpu.CpuMagicContext;
import com.arcclash.backend.game.cpu.CpuStrategy;
import com.arcclash.backend.game.cpu.WeightedCpuStrategy;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.TieBreak;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.ruleset.Ruleset;
import com.arcclash.backend.match.entity.MatchDraftOfferEntity;
import com.arcclash.backend.match.entity.MatchDraftPickEntity;
import com.arcclash.backend.match.entity.MatchDuelEntity;
import com.arcclash.backend.match.entity.MatchDuelSubmissionEntity;
import com.arcclash.backend.match.entity.MatchEntity;
import com.arcclash.backend.match.entity.MatchMagicSelectionEntity;
import com.arcclash.backend.match.entity.MatchParticipantEntity;
import com.arcclash.backend.match.entity.MatchSetEntity;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The CPU must decide only from its own private state and public information. Two match states
 * that are identical in everything the CPU may see, but differ in all of the human's hidden data
 * (draft offers, picks, magic selection), must produce identical CPU decisions: draft picks, magic
 * selection, event choices and duel commitments.
 */
class CpuTurnsInformationHidingTest {

    private static final OffsetDateTime NOW = OffsetDateTime.parse("2026-11-28T12:00:00Z");
    private static final Deck DECK = Deck.starter();
    private static final PlayerSide HUMAN = PlayerSide.PLAYER_ONE;
    private static final PlayerSide CPU = PlayerSide.PLAYER_TWO;

    /** Builds a mid-set state: duel 1 resolved, duel 2 open. Only the human's hidden data varies. */
    private static MatchState state(int humanVariant) {
        UUID id = UUID.fromString("00000000-0000-0000-0000-000000000001");
        MatchEntity match = MatchEntity.create(id, MatchMode.QUICK_DUEL, "prototype-1", "{}", null, NOW);
        Map<PlayerSide, MatchParticipantEntity> participants = new EnumMap<>(PlayerSide.class);
        participants.put(HUMAN, MatchParticipantEntity.human(id, HUMAN, "h".repeat(64), "{}"));
        participants.put(CPU, MatchParticipantEntity.cpu(id, CPU, WeightedCpuStrategy.ID, "{}"));
        Map<PlayerSide, Deck> decks = new EnumMap<>(PlayerSide.class);
        decks.put(HUMAN, DECK);
        decks.put(CPU, DECK);

        List<MatchDraftOfferEntity> offers = new ArrayList<>();
        List<MatchDraftPickEntity> picks = new ArrayList<>();
        // CPU (identical in both variants): characters 0..14 offered, 0,3,6,9,12 picked.
        for (int pick = 1; pick <= 5; pick++) {
            for (int option = 1; option <= 3; option++) {
                offers.add(new MatchDraftOfferEntity(id, CPU, 1, pick, DECK.characters().get((pick - 1) * 3 + option - 1).getId(), option));
            }
            picks.add(new MatchDraftPickEntity(id, CPU, 1, pick, DECK.characters().get((pick - 1) * 3).getId()));
        }
        // Human hidden data: different offers and picks per variant (the revealed duel-1 fighter is shared).
        String humanRevealed = DECK.characters().get(20).getId();
        int offset = humanVariant == 0 ? 0 : 6;
        for (int pick = 1; pick <= 5; pick++) {
            String picked = pick == 1 ? humanRevealed : DECK.characters().get(offset + pick).getId();
            picks.add(new MatchDraftPickEntity(id, HUMAN, 1, pick, picked));
            offers.add(new MatchDraftOfferEntity(id, HUMAN, 1, pick, picked, 1));
        }
        List<MatchMagicSelectionEntity> magic = new ArrayList<>(List.of(
                new MatchMagicSelectionEntity(id, 1, CPU, 1, "flame-blade"),
                new MatchMagicSelectionEntity(id, 1, CPU, 2, "time-snare"),
                new MatchMagicSelectionEntity(id, 1, HUMAN, 1, humanVariant == 0 ? "iron-fortress" : "armor-shatter"),
                new MatchMagicSelectionEntity(id, 1, HUMAN, 2, humanVariant == 0 ? "dual-momentum" : "winters-grasp")));

        MatchDuelEntity duelOne = new MatchDuelEntity(id, 1, 1, "blood-moon", CPU);
        duelOne.resolve(HUMAN, TieBreak.NONE, "{}", NOW);
        List<MatchDuelSubmissionEntity> submissions = new ArrayList<>(List.of(
                new MatchDuelSubmissionEntity(duelOne, HUMAN, humanRevealed, Stance.ATTACK, null, NOW),
                new MatchDuelSubmissionEntity(duelOne, CPU, DECK.characters().getFirst().getId(), Stance.SPEED, null, NOW)));
        MatchDuelEntity duelTwo = new MatchDuelEntity(id, 1, 2, "knights-kingdom", HUMAN);

        MatchSetEntity set = new MatchSetEntity(id, 1, CPU);
        com.arcclash.backend.game.duel.DuelSet score = set.toDomain();
        score.recordWin(HUMAN);
        set.recordScore(score);

        return new MatchState(match, Ruleset.PROTOTYPE_1, participants, decks, List.of(set), offers, picks, magic,
                List.of(), new ArrayList<>(List.of(duelOne, duelTwo)), submissions);
    }

    /** Wraps a seeded strategy and records the duel context it receives. */
    private static final class RecordingStrategy implements CpuStrategy {
        private final WeightedCpuStrategy delegate = new WeightedCpuStrategy(new SeededRandomSource(2026));
        private final AtomicReference<CpuDuelContext> lastDuelContext = new AtomicReference<>();
        private final AtomicReference<CpuDraftContext> lastDraftContext = new AtomicReference<>();

        @Override
        public String id() {
            return WeightedCpuStrategy.ID;
        }

        @Override
        public com.arcclash.backend.game.character.CharacterDefinition chooseDraftPick(CpuDraftContext context) {
            lastDraftContext.set(context);
            return delegate.chooseDraftPick(context);
        }

        @Override
        public List<com.arcclash.backend.game.magic.MagicCardDefinition> chooseMagic(CpuMagicContext context) {
            return delegate.chooseMagic(context);
        }

        @Override
        public BattlefieldEventDefinition chooseEvent(CpuEventContext context) {
            return delegate.chooseEvent(context);
        }

        @Override
        public CpuDuelDecision chooseDuel(CpuDuelContext context) {
            lastDuelContext.set(context);
            return delegate.chooseDuel(context);
        }
    }

    @Test
    void cpuDecisionsIgnoreTheHumansHiddenState() {
        BattlefieldEventDefinition event = Ruleset.PROTOTYPE_1.eventRules().find("knights-kingdom");
        List<BattlefieldEventDefinition> eventOptions = List.of(event, Ruleset.PROTOTYPE_1.eventRules().find("heavy-fog"));

        RecordingStrategy first = new RecordingStrategy();
        RecordingStrategy second = new RecordingStrategy();
        CpuTurns turnsA = new CpuTurns(new CpuStrategies(List.of(first)));
        CpuTurns turnsB = new CpuTurns(new CpuStrategies(List.of(second)));
        MatchState variantA = state(0);
        MatchState variantB = state(1);

        List<com.arcclash.backend.game.character.CharacterDefinition> cpuOffer = DECK.characters().subList(15, 18);
        for (int i = 0; i < 25; i++) {
            assertThat(turnsB.chooseDraftPick(variantB, 1, cpuOffer)).isEqualTo(turnsA.chooseDraftPick(variantA, 1, cpuOffer));
            assertThat(turnsB.chooseDuel(variantB, event)).isEqualTo(turnsA.chooseDuel(variantA, event));
            assertThat(turnsB.chooseEvent(variantB, eventOptions)).isEqualTo(turnsA.chooseEvent(variantA, eventOptions));
            assertThat(turnsB.chooseMagic(variantB)).isEqualTo(turnsA.chooseMagic(variantA));
        }

        CpuDraftContext draftContext = first.lastDraftContext.get();
        assertThat(draftContext.offer()).isEqualTo(cpuOffer);
        assertThat(draftContext.rosterSoFar()).extracting(c -> c.getId()).as("only the CPU's own picks")
                .containsExactly(DECK.characters().get(0).getId(), DECK.characters().get(3).getId(),
                        DECK.characters().get(6).getId(), DECK.characters().get(9).getId(),
                        DECK.characters().get(12).getId());

        CpuDuelContext context = first.lastDuelContext.get();
        assertThat(context.ownDraftedRoster()).extracting(c -> c.getId()).as("the CPU's own five picks only")
                .containsExactly(DECK.characters().get(0).getId(), DECK.characters().get(3).getId(),
                        DECK.characters().get(6).getId(), DECK.characters().get(9).getId(),
                        DECK.characters().get(12).getId());
        assertThat(context.ownPreviousFighter().getId()).as("the CPU's own duel-1 fighter")
                .isEqualTo(DECK.characters().getFirst().getId());
        assertThat(context.synergies()).isEqualTo(Ruleset.PROTOTYPE_1.synergies());
        assertThat(context.opponentRevealedActions()).singleElement()
                .satisfies(action -> assertThat(action.fighter().getId()).isEqualTo(DECK.characters().get(20).getId()));
        assertThat(context.ownAvailableFighters()).hasSize(4);
        assertThat(context.ownAvailableMagic()).extracting(m -> m.getId()).containsExactly("flame-blade", "time-snare");
    }
}
