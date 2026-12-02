package com.arcclash.backend.match.repository;

import com.arcclash.backend.TestcontainersConfiguration;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.TieBreak;
import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.game.ruleset.Ruleset;
import com.arcclash.backend.match.entity.MatchDuelEntity;
import com.arcclash.backend.match.entity.MatchEventOfferEntity;
import com.arcclash.backend.match.entity.MatchEntity;
import com.arcclash.backend.match.entity.MatchParticipantEntity;
import com.arcclash.backend.match.model.MatchStatus;
import com.arcclash.backend.match.snapshot.GameSnapshotCodec;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/** Entity mapping against the real schema, including JSONB columns, row locking and versioning. */
@SpringBootTest
@Import(TestcontainersConfiguration.class)
class MatchPersistenceIntegrationTest {

    @Autowired
    private MatchRepository matches;
    @Autowired
    private MatchParticipantRepository participants;
    @Autowired
    private MatchDuelRepository duels;
    @Autowired
    private MatchEventOfferRepository eventOffers;
    @Autowired
    private GameSnapshotCodec codec;
    @Autowired
    private TransactionTemplate transactions;

    private static final OffsetDateTime NOW = OffsetDateTime.of(2026, 11, 28, 12, 0, 0, 0, ZoneOffset.UTC);

    @Test
    void snapshotsAndResolutionRoundTripThroughJsonb() {
        UUID id = UUID.randomUUID();
        String ruleset = codec.writeRuleset(Ruleset.PROTOTYPE_1);
        String deck = codec.writeDeck(Deck.starter(), Ruleset.PROTOTYPE_1);
        transactions.executeWithoutResult(status -> {
            matches.save(MatchEntity.create(id, MatchMode.QUICK_DUEL, "prototype-1", ruleset, null, NOW));
            participants.save(MatchParticipantEntity.human(id, PlayerSide.PLAYER_ONE, "a".repeat(64), deck));
            participants.save(MatchParticipantEntity.cpu(id, PlayerSide.PLAYER_TWO, "weighted-v1", deck));
            eventOffers.save(new MatchEventOfferEntity(id, 1, 1, null, 1, "blood-moon"));
            MatchDuelEntity duel = new MatchDuelEntity(id, 1, 1, "blood-moon", PlayerSide.PLAYER_TWO);
            duel.resolve(PlayerSide.PLAYER_ONE, TieBreak.NONE, "{\"winner\":\"PLAYER_ONE\",\"steps\":[]}", NOW);
            duels.save(duel);
        });

        MatchEntity loaded = matches.findById(id).orElseThrow();
        assertThat(loaded.getStatus()).isEqualTo(MatchStatus.DRAFTING);
        assertThat(codec.readRuleset(loaded.getRulesetSnapshot()).events()).hasSize(4);
        assertThat(codec.readDeck(participants.findByMatchIdAndSeat(id, PlayerSide.PLAYER_TWO).orElseThrow()
                .getDeckSnapshot()).characters()).hasSize(21);
        assertThat(participants.findByMatchIdAndAccessTokenHash(id, "a".repeat(64))).isPresent();
        assertThat(codec.readTree(duels.findAllByMatchIdOrderBySetNumberAscDuelNumberAsc(id).getFirst().getResolution())
                .get("winner").asString()).isEqualTo("PLAYER_ONE");
    }

    @Test
    void lockedLoadAndVersioningWork() {
        UUID id = UUID.randomUUID();
        transactions.executeWithoutResult(status -> matches.save(MatchEntity.create(id, MatchMode.QUICK_DUEL,
                "prototype-1", codec.writeRuleset(Ruleset.PROTOTYPE_1), null, NOW)));
        long before = matches.findById(id).orElseThrow().getVersion();

        transactions.executeWithoutResult(status -> matches.findByIdForUpdate(id).orElseThrow()
                .moveTo(MatchStatus.MAGIC_SELECTION, NOW.plusMinutes(1)));

        MatchEntity after = matches.findById(id).orElseThrow();
        assertThat(after.getStatus()).isEqualTo(MatchStatus.MAGIC_SELECTION);
        assertThat(after.getVersion()).isEqualTo(before + 1);
    }

    @Test
    void versionIncreasesOnEveryChangeEvenWhenTheClockStandsStill() {
        UUID id = UUID.randomUUID();
        transactions.executeWithoutResult(status -> matches.save(MatchEntity.create(id, MatchMode.QUICK_DUEL,
                "prototype-1", codec.writeRuleset(Ruleset.PROTOTYPE_1), null, NOW)));
        long version = matches.findById(id).orElseThrow().getVersion();

        for (int i = 0; i < 3; i++) {
            transactions.executeWithoutResult(status -> matches.findByIdForUpdate(id).orElseThrow().touch(NOW));
            long next = matches.findById(id).orElseThrow().getVersion();
            assertThat(next).isGreaterThan(version);
            version = next;
        }
        transactions.executeWithoutResult(status -> matches.findByIdForUpdate(id).orElseThrow());
        assertThat(matches.findById(id).orElseThrow().getVersion()).as("reading changes nothing").isEqualTo(version);
    }

    @Test
    void tokenIsReplaceableOnlyUntilItsFirstUse() {
        UUID id = UUID.randomUUID();
        String original = randomHash();
        String replacement = randomHash();
        String deck = codec.writeDeck(Deck.starter(), Ruleset.PROTOTYPE_1);
        MatchParticipantEntity human = MatchParticipantEntity.human(id, PlayerSide.PLAYER_ONE, original, deck);
        transactions.executeWithoutResult(status -> {
            matches.save(MatchEntity.create(id, MatchMode.QUICK_DUEL, "prototype-1",
                    codec.writeRuleset(Ruleset.PROTOTYPE_1), null, NOW));
            participants.save(human);
        });

        assertThat(inTransaction(() -> participants.replaceUnusedToken(human.getId(), replacement)))
                .isEqualTo(1);
        assertThat(inTransaction(() -> participants.markTokenUsed(human.getId(), original, NOW)))
                .as("the replaced token can no longer be marked used").isZero();
        assertThat(participants.holdsToken(human.getId(), original)).isFalse();
        assertThat(inTransaction(() -> participants.markTokenUsed(human.getId(), replacement, NOW)))
                .isEqualTo(1);
        assertThat(inTransaction(() -> participants.markTokenUsed(human.getId(), replacement, NOW)))
                .as("first use is recorded once").isZero();
        assertThat(inTransaction(() -> participants.replaceUnusedToken(human.getId(), randomHash())))
                .as("a used token is never replaced").isZero();

        MatchParticipantEntity stored = participants.findById(human.getId()).orElseThrow();
        assertThat(stored.getAccessTokenHash()).isEqualTo(replacement);
        assertThat(stored.getAccessTokenUsedAt()).isNotNull();
        assertThat(participants.holdsToken(human.getId(), replacement)).isTrue();
    }

    private static String randomHash() {
        return (UUID.randomUUID().toString() + UUID.randomUUID()).replace("-", "");
    }

    private int inTransaction(java.util.function.IntSupplier update) {
        Integer rows = transactions.execute(status -> update.getAsInt());
        return rows == null ? -1 : rows;
    }
}
