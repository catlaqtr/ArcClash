package com.arcclash.backend.match.snapshot;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.DuelEngine;
import com.arcclash.backend.game.duel.DuelResolution;
import com.arcclash.backend.game.duel.DuelSide;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.EffectSource;
import com.arcclash.backend.game.effect.StatSwap;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.ruleset.Ruleset;
import com.arcclash.backend.game.duel.Stat;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;
import java.util.Random;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Phase 2 matches must keep their exact historical behaviour. The committed hashes are the
 * persisted resolution documents of 500 seeded {@code prototype-1} duels (every fighter, stance,
 * event and magic combination drawn at random), written by the code on main before Phase 3
 * (commit c602689). The current engine must reproduce every document byte for byte: same
 * numbers, same winner, same explanation steps in the same order.
 *
 * <p>Never regenerate the hash file: a mismatch means historical behaviour changed.
 */
class HistoricalResolutionCompatibilityTest {

    private final GameSnapshotCodec codec = new GameSnapshotCodec();

    @Test
    void prototypeOneDuelsResolveExactlyAsBeforePhase3() throws Exception {
        List<String> expected = goldenHashes();
        Deck deck = Deck.starter();
        List<BattlefieldEventDefinition> events = Ruleset.PROTOTYPE_1.events();
        DuelEngine engine = new DuelEngine(Ruleset.PROTOTYPE_1.duelRules());
        Random random = new Random(20261202L); // the generator's sequence; must stay java.util.Random
        for (int i = 0; i < expected.size(); i++) {
            CharacterDefinition one = deck.characters().get(random.nextInt(deck.characters().size()));
            CharacterDefinition two = deck.characters().get(random.nextInt(deck.characters().size()));
            Stance stanceOne = Stance.values()[random.nextInt(3)];
            Stance stanceTwo = Stance.values()[random.nextInt(3)];
            BattlefieldEventDefinition event = events.get(random.nextInt(events.size()));
            int magicOne = random.nextInt(deck.magic().size() + 1) - 1;
            int magicTwo = random.nextInt(deck.magic().size() + 1) - 1;
            PlayerSide priority = random.nextBoolean() ? PlayerSide.PLAYER_ONE : PlayerSide.PLAYER_TWO;
            List<DuelEffect> effects = new ArrayList<>(event.effectsFor(one, two));
            MagicCardDefinition cardOne = magicOne < 0 ? null : deck.magic().get(magicOne);
            MagicCardDefinition cardTwo = magicTwo < 0 ? null : deck.magic().get(magicTwo);
            if (cardOne != null) {
                effects.addAll(cardOne.effectsFor(PlayerSide.PLAYER_ONE));
            }
            if (cardTwo != null) {
                effects.addAll(cardTwo.effectsFor(PlayerSide.PLAYER_TWO));
            }
            DuelResolution resolution = engine.resolve(new DuelSide(one, stanceOne), new DuelSide(two, stanceTwo),
                    effects, priority);
            String json = codec.writeResolution(Ruleset.PROTOTYPE_1, event.getId(), resolution,
                    cardOne == null ? null : cardOne.getId(), cardTwo == null ? null : cardTwo.getId());

            assertThat(sha256(json)).as("duel %d changed: %s", i, json).isEqualTo(expected.get(i));
        }
    }

    /**
     * Regression (Phase 3 review): a prototype-1 match always stores version 1. A resolution with
     * Phase 3 steps (impossible with prototype-1 content) is refused instead of being silently
     * written as version 2.
     */
    @Test
    void aPrototypeOneMatchNeverWritesVersionTwo() {
        CharacterDefinition fighter = new CharacterDefinition("f", "F", new CharacterStats(5, 9, 4), Set.of("Knight"));
        DuelResolution withSwap = new DuelEngine().resolve(new DuelSide(fighter, Stance.ATTACK),
                new DuelSide(fighter, Stance.ATTACK), List.of(new StatSwap(
                        EffectSource.magic("mirror-curse", "Mirror Curse", PlayerSide.PLAYER_TWO), PlayerSide.PLAYER_ONE,
                        Stat.ATTACK, Stat.DEFENSE)), PlayerSide.PLAYER_ONE);

        assertThatThrownBy(() -> codec.writeResolution(Ruleset.PROTOTYPE_1, "blood-moon", withSwap, null, "mirror-curse"))
                .isInstanceOf(IllegalStateException.class).hasMessageContaining("prototype-1");
        String json = codec.writeResolution(Ruleset.PROTOTYPE_2, "blood-moon", withSwap, null, "mirror-curse");
        assertThat(codec.readTree(json).get("formatVersion").asInt()).isEqualTo(GameSnapshotCodec.FORMAT_VERSION_2);
    }

    private static List<String> goldenHashes() throws IOException {
        try (InputStream in = HistoricalResolutionCompatibilityTest.class
                .getResourceAsStream("/golden/prototype1-resolution-hashes.txt")) {
            if (in == null) {
                throw new IOException("missing golden hashes");
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8).lines().toList();
        }
    }

    private static String sha256(String text) throws NoSuchAlgorithmException {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(text.getBytes(StandardCharsets.UTF_8)));
    }
}
