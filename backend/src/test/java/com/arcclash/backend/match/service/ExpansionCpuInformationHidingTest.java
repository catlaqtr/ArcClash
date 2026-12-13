package com.arcclash.backend.match.service;

import com.arcclash.backend.game.cpu.WeightedCpuStrategy;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.cpu.DevelopmentCpu;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.match.entity.MatchDraftOfferEntity;
import com.arcclash.backend.match.entity.MatchDraftPickEntity;
import com.arcclash.backend.match.entity.MatchDuelEntity;
import com.arcclash.backend.match.entity.MatchEntity;
import com.arcclash.backend.match.entity.MatchMagicSelectionEntity;
import com.arcclash.backend.match.entity.MatchParticipantEntity;
import com.arcclash.backend.match.entity.MatchSetEntity;
import com.arcclash.backend.ruleset.development.DevelopmentPack;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * ADR-0005 with custom decks (E6): a player's deck list is private. Two contract-v3 matches that are
 * identical in everything the CPU may see, but where the human plays a different custom deck (and so
 * different offers, picks and magic), must produce identical CPU decisions.
 */
class ExpansionCpuInformationHidingTest {
    private static final OffsetDateTime NOW = OffsetDateTime.parse("2026-12-10T12:00:00Z");
    private static final PlayerSide HUMAN = PlayerSide.PLAYER_ONE;
    private static final PlayerSide CPU = PlayerSide.PLAYER_TWO;
    private static final DevelopmentPack PACK = DevelopmentPack.read(resource("ruleset.json"), resource("pack.json"));

    private static String resource(String file) {
        try (InputStream in = ExpansionCpuInformationHidingTest.class
                .getResourceAsStream("/content/development/dev-e5-wave1/" + file)) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    /** The human's deck: the ready-made deck, or a custom deck of 21 other characters and other magic. */
    private static ContentDeck humanDeck(int variant) {
        if (variant == 0) {
            return PACK.deck();
        }
        List<String> others = PACK.ruleset().characters().stream().map(CharacterCard::id)
                .filter(id -> !PACK.deck().characterIds().contains(id)).limit(21).toList();
        List<String> otherMagic = PACK.ruleset().magic().stream().map(SourceDefinition::id)
                .filter(id -> !PACK.deck().magicIds().contains(id)).limit(8).toList();
        return new ContentDeck(others, otherMagic);
    }

    private static MatchState state(int variant) {
        return state(variant, MatchParticipantEntity.cpu(UUID.fromString("00000000-0000-0000-0000-0000000000e6"), CPU,
                DevelopmentCpu.ID, "{}"));
    }

    private static MatchState state(int variant, MatchParticipantEntity cpuParticipant) {
        UUID id = UUID.fromString("00000000-0000-0000-0000-0000000000e6");
        MatchEntity match = MatchEntity.createPinned(id, MatchMode.QUICK_DUEL, PACK.id(), PACK.contentHash(), true,
                null, NOW);
        Map<PlayerSide, MatchParticipantEntity> participants = new EnumMap<>(PlayerSide.class);
        participants.put(HUMAN, MatchParticipantEntity.human(id, HUMAN, "h".repeat(64), "{}"));
        participants.put(CPU, cpuParticipant);
        ContentDeck human = humanDeck(variant);
        Map<PlayerSide, ContentDeck> decks = new EnumMap<>(PlayerSide.class);
        decks.put(HUMAN, human);
        decks.put(CPU, PACK.deck());
        ExpansionContent content = new ExpansionContent(PACK.contentHash(), PACK.ruleset(),
                SynergyCatalog.from(PACK.ruleset()), decks);

        List<String> cpuCards = PACK.deck().characterIds();
        List<MatchDraftOfferEntity> offers = new ArrayList<>();
        List<MatchDraftPickEntity> picks = new ArrayList<>();
        for (int pick = 1; pick <= 5; pick++) {
            for (int option = 1; option <= 3; option++) {
                offers.add(new MatchDraftOfferEntity(id, CPU, 1, pick, cpuCards.get((pick - 1) * 3 + option - 1), option));
            }
            picks.add(new MatchDraftPickEntity(id, CPU, 1, pick, cpuCards.get((pick - 1) * 3)));
            String humanPick = human.characterIds().get(pick + variant);
            offers.add(new MatchDraftOfferEntity(id, HUMAN, 1, pick, humanPick, 1));
            picks.add(new MatchDraftPickEntity(id, HUMAN, 1, pick, humanPick));
        }
        List<MatchMagicSelectionEntity> magic = List.of(
                new MatchMagicSelectionEntity(id, 1, CPU, 1, PACK.deck().magicIds().get(0)),
                new MatchMagicSelectionEntity(id, 1, CPU, 2, PACK.deck().magicIds().get(1)),
                new MatchMagicSelectionEntity(id, 1, HUMAN, 1, human.magicIds().get(2 + variant)),
                new MatchMagicSelectionEntity(id, 1, HUMAN, 2, human.magicIds().get(4 + variant)));
        MatchDuelEntity duelOne = new MatchDuelEntity(id, 1, 1, PACK.ruleset().events().getFirst().id(), CPU);
        return new MatchState(match, null, content, participants, new EnumMap<>(PlayerSide.class), List.of(new MatchSetEntity(id, 1, CPU)),
                offers, picks, magic, List.of(), new ArrayList<>(List.of(duelOne)), List.of());
    }

    @Test
    void cpuDecisionsIgnoreTheHumansPrivateCustomDeck() {
        CpuTurns cpu = new CpuTurns(new CpuStrategies(List.of(new WeightedCpuStrategy(new SeededRandomSource(1)))));
        MatchState readyMade = state(0);
        MatchState custom = state(1);
        assertThat(readyMade.expansion().deck(HUMAN)).isNotEqualTo(custom.expansion().deck(HUMAN));
        List<String> cpuOffer = PACK.deck().characterIds().subList(15, 18);
        List<String> events = PACK.ruleset().events().stream().limit(2).map(SourceDefinition::id).toList();

        for (long seed = 1; seed <= 25; seed++) {
            assertThat(cpu.chooseExpansionDraftPick(custom, cpuOffer, new SeededRandomSource(seed)))
                    .isEqualTo(cpu.chooseExpansionDraftPick(readyMade, cpuOffer, new SeededRandomSource(seed)));
            assertThat(cpu.chooseExpansionMagic(custom, 1, new SeededRandomSource(seed)))
                    .isEqualTo(cpu.chooseExpansionMagic(readyMade, 1, new SeededRandomSource(seed)));
            assertThat(cpu.chooseExpansionEvent(custom, events, new SeededRandomSource(seed)))
                    .isEqualTo(cpu.chooseExpansionEvent(readyMade, events, new SeededRandomSource(seed)));
            assertThat(cpu.chooseExpansionDuel(custom, events.getFirst(), new SeededRandomSource(seed)))
                    .isEqualTo(cpu.chooseExpansionDuel(readyMade, events.getFirst(), new SeededRandomSource(seed)));
        }
    }

    /**
     * E7 (ADR-0010): every ladder difficulty decides identically when the human's private deck,
     * offers, picks and magic differ and everything the CPU may see is equal.
     */
    @Test
    void ladderCpuDecisionsIgnoreTheHumansPrivateData() {
        CpuTurns cpu = new CpuTurns(new CpuStrategies(List.of(new WeightedCpuStrategy(new SeededRandomSource(1)))));
        List<String> cpuOffer = PACK.deck().characterIds().subList(15, 18);
        List<String> events = PACK.ruleset().events().stream().limit(2).map(SourceDefinition::id).toList();
        UUID id = UUID.fromString("00000000-0000-0000-0000-0000000000e6");
        for (var strategy : com.arcclash.backend.game.v3.cpu.ladder.LadderStrategyId.all()) {
            if (!strategy.personality().id().equals("tactical") && !strategy.personality().id().equals("adaptive")) {
                continue;
            }
            MatchState readyMade = state(0, MatchParticipantEntity.configuredCpu(id, CPU, strategy.id(), "{}",
                    "cpu-test", false, false));
            MatchState custom = state(1, MatchParticipantEntity.configuredCpu(id, CPU, strategy.id(), "{}",
                    "cpu-test", false, false));
            for (long seed = 1; seed <= 3; seed++) {
                assertThat(cpu.chooseExpansionDraftPick(custom, cpuOffer, new SeededRandomSource(seed)))
                        .as(strategy.id()).isEqualTo(cpu.chooseExpansionDraftPick(readyMade, cpuOffer,
                                new SeededRandomSource(seed)));
                assertThat(cpu.chooseExpansionMagic(custom, 1, new SeededRandomSource(seed)))
                        .isEqualTo(cpu.chooseExpansionMagic(readyMade, 1, new SeededRandomSource(seed)));
                assertThat(cpu.chooseExpansionEvent(custom, events, new SeededRandomSource(seed)))
                        .isEqualTo(cpu.chooseExpansionEvent(readyMade, events, new SeededRandomSource(seed)));
                assertThat(cpu.chooseExpansionDuel(custom, events.getFirst(), new SeededRandomSource(seed)))
                        .isEqualTo(cpu.chooseExpansionDuel(readyMade, events.getFirst(), new SeededRandomSource(seed)));
            }
        }
    }
}
