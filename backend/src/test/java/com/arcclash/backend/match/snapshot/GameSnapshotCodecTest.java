package com.arcclash.backend.match.snapshot;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.DuelEngine;
import com.arcclash.backend.game.duel.DuelResolution;
import com.arcclash.backend.game.duel.DuelSide;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.ruleset.Ruleset;
import com.arcclash.backend.match.exception.MatchDataCorruptionException;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.ResolutionDocument;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class GameSnapshotCodecTest {

    private final GameSnapshotCodec codec = new GameSnapshotCodec(JsonMapper.builder().build());

    @Test
    void deckRoundTripsWithAllCardValues() {
        Deck original = Deck.starter();

        Deck restored = codec.readDeck(codec.writeDeck(original));

        assertThat(restored.characters()).hasSize(21);
        for (int i = 0; i < 21; i++) {
            CharacterDefinition a = original.characters().get(i);
            CharacterDefinition b = restored.characters().get(i);
            assertThat(b.getId()).isEqualTo(a.getId());
            assertThat(b.getName()).isEqualTo(a.getName());
            assertThat(b.getStats()).isEqualTo(a.getStats());
            assertThat(b.getFactions()).isEqualTo(a.getFactions());
        }
        for (int i = 0; i < 8; i++) {
            MagicCardDefinition a = original.magic().get(i);
            MagicCardDefinition b = restored.magic().get(i);
            assertThat(b.getId()).isEqualTo(a.getId());
            assertThat(b.getDescription()).isEqualTo(a.getDescription());
            assertThat(b.getEffects()).isEqualTo(a.getEffects());
        }
    }

    @Test
    void rulesetRoundTripsWithCounterBonusAndEvents() {
        Ruleset restored = codec.readRuleset(codec.writeRuleset(Ruleset.PROTOTYPE_1));

        assertThat(restored.version()).isEqualTo("prototype-1");
        assertThat(restored.duelRules()).isEqualTo(Ruleset.PROTOTYPE_1.duelRules());
        assertThat(restored.events()).extracting(BattlefieldEventDefinition::getId)
                .containsExactly("blood-moon", "heavy-fog", "knights-kingdom", "wind-festival");
        for (int i = 0; i < 4; i++) {
            assertThat(restored.events().get(i).getEffects()).isEqualTo(Ruleset.PROTOTYPE_1.events().get(i).getEffects());
        }
    }

    @Test
    void resolutionDocumentRecordsFinalNumbersAndOrderedTypedSteps() {
        Deck deck = Deck.starter();
        CharacterDefinition knight = deck.character("knight_iron_guard");
        CharacterDefinition pirate = deck.character("pirate_blackwake");
        BattlefieldEventDefinition kingdom = Ruleset.PROTOTYPE_1.eventRules().find("knights-kingdom");
        List<DuelEffect> effects = new ArrayList<>(kingdom.effectsFor(knight, pirate));
        effects.addAll(deck.magicCard("time-snare").effectsFor(PlayerSide.PLAYER_TWO));
        DuelResolution resolution = new DuelEngine().resolve(new DuelSide(knight, Stance.DEFENSE),
                new DuelSide(pirate, Stance.ATTACK), effects, PlayerSide.PLAYER_ONE);

        String json = codec.writeResolution("prototype-1", "knights-kingdom", resolution, null, "time-snare");
        ResolutionDocument document = codec.readResolution(json);
        JsonNode tree = codec.readTree(json);

        assertThat(document.winner()).isEqualTo(resolution.winner().name());
        assertThat(document.playerOne().finalPower()).isEqualTo(resolution.playerOne().finalPower());
        assertThat(document.playerTwo().magicId()).isEqualTo("time-snare");
        assertThat(document.playerOne().finalStats().speed()).isZero(); // 3 - 3, no floor needed
        assertThat(tree.get("steps")).hasSize(resolution.steps().size());
        assertThat(tree.get("steps").get(0).get("type").asString()).isEqualTo("FIGHTER_REVEALED");
        assertThat(tree.get("steps").get(tree.get("steps").size() - 1).get("type").asString()).isEqualTo("WINNER_DECLARED");
        assertThat(tree.get("steps").get(2).get("source").get("type").asString()).isEqualTo("BATTLEFIELD_EVENT");
    }

    @Test
    void unreadableSnapshotIsReportedAsCorruption() {
        assertThatThrownBy(() -> codec.readDeck("{\"characters\": []}")).isInstanceOf(MatchDataCorruptionException.class);
        assertThatThrownBy(() -> codec.readRuleset("not json")).isInstanceOf(MatchDataCorruptionException.class);
    }
}
