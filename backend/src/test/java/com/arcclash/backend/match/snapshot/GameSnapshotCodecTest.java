package com.arcclash.backend.match.snapshot;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.DuelEngine;
import com.arcclash.backend.game.duel.DuelResolution;
import com.arcclash.backend.game.duel.DuelSide;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.event.EventEffect;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.effect.PrintedEffect;
import com.arcclash.backend.game.effect.EffectTarget;
import com.arcclash.backend.game.ruleset.Ruleset;
import com.arcclash.backend.match.error.MatchDataCorruptionException;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.ResolutionDocument;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class GameSnapshotCodecTest {

    private final GameSnapshotCodec codec = new GameSnapshotCodec();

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

    /**
     * Documents stored by earlier code must stay readable for the life of their matches. These
     * fixtures were written by format version 1 and must never be edited; the expected values are
     * literals from the fixtures, not from today's catalog.
     */
    @Test
    void committedFormatVersionOneFixturesStayReadable() throws IOException {
        Deck deck = codec.readDeck(fixture("deck-v1.json"));
        assertThat(deck.characters()).hasSize(21);
        CharacterDefinition first = deck.characters().getFirst();
        assertThat(first.getId()).isEqualTo("ninja_shadow_blade");
        assertThat(first.getStats()).isEqualTo(new CharacterStats(8, 4, 9));
        assertThat(first.getFactions()).containsExactly("Ninja");
        assertThat(deck.magic()).hasSize(8);
        assertThat(deck.magicCard("flame-blade").getEffects())
                .containsExactly(new PrintedEffect.StatChange(EffectTarget.SELF, Stat.ATTACK, 3));

        Ruleset ruleset = codec.readRuleset(fixture("ruleset-v1.json"));
        assertThat(ruleset.version()).isEqualTo("prototype-1");
        assertThat(ruleset.duelRules().counterBonus()).isEqualTo(4);
        assertThat(ruleset.eventRules().find("knights-kingdom").getEffects()).containsExactly(
                new EventEffect.FactionFighters("Knight", Stat.DEFENSE, 3),
                new EventEffect.FactionFighters("Pirate", Stat.ATTACK, -1));

        ResolutionDocument resolution = codec.readResolution(fixture("resolution-v1.json"));
        assertThat(resolution.winner()).isEqualTo("PLAYER_ONE");
        assertThat(resolution.playerOne().finalPower()).isEqualTo(35);
        assertThat(resolution.playerTwo().finalPower()).isEqualTo(26);
        assertThat(resolution.playerTwo().magicId()).isEqualTo("time-snare");
        assertThat(codec.readTree(fixture("resolution-v1.json")).get("steps")).hasSize(11);
    }

    @Test
    void additiveFieldsAreToleratedButNewerFormatVersionsAreRejected() throws IOException {
        String withExtraField = fixture("ruleset-v1.json").replaceFirst("\\{", "{\"addedLater\": [1, 2],");
        assertThat(codec.readRuleset(withExtraField).version()).isEqualTo("prototype-1");

        String newer = fixture("ruleset-v1.json").replace("\"formatVersion\" : 1", "\"formatVersion\" : 2");
        assertThatThrownBy(() -> codec.readRuleset(newer)).isInstanceOf(MatchDataCorruptionException.class)
                .hasMessageContaining("format version 2");
        String unversioned = codec.writeDeck(Deck.starter()).replace("\"formatVersion\":1,", "");
        assertThatThrownBy(() -> codec.readDeck(unversioned)).isInstanceOf(MatchDataCorruptionException.class);
        String newerResolution = fixture("resolution-v1.json").replace("\"formatVersion\" : 1", "\"formatVersion\" : 9");
        assertThatThrownBy(() -> codec.readResolution(newerResolution)).isInstanceOf(MatchDataCorruptionException.class);
    }

    @Test
    void writtenDocumentsCarryTheCurrentFormatVersion() {
        assertThat(codec.readTree(codec.writeDeck(Deck.starter())).get("formatVersion").asInt())
                .isEqualTo(GameSnapshotCodec.FORMAT_VERSION);
        assertThat(codec.readTree(codec.writeRuleset(Ruleset.PROTOTYPE_1)).get("formatVersion").asInt())
                .isEqualTo(GameSnapshotCodec.FORMAT_VERSION);
    }

    private static String fixture(String name) throws IOException {
        try (InputStream in = GameSnapshotCodecTest.class.getResourceAsStream("/snapshots/" + name)) {
            if (in == null) {
                throw new IOException("missing fixture " + name);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    /** Abilities, synergies and the new effect kinds have no stored format before decision D10. */
    @Test
    void phaseThreeContentIsRefusedUntilItsStorageFormatIsDecided() {
        CharacterDefinition withAbility = new CharacterDefinition("x", "X", new CharacterStats(5, 5, 5),
                java.util.Set.of("Mage"), List.of(new com.arcclash.backend.game.character.AbilityDefinition("a", "A", "An ability.",
                        new com.arcclash.backend.game.character.AbilityCondition.Always(),
                        List.of(new PrintedEffect.StatChange(EffectTarget.SELF, Stat.ATTACK, 1)))));
        List<CharacterDefinition> characters = new ArrayList<>(Deck.starter().characters());
        characters.set(0, withAbility);
        assertThatThrownBy(() -> codec.writeDeck(new Deck(characters, Deck.starter().magic())))
                .isInstanceOf(IllegalStateException.class).hasMessageContaining("D10");

        List<MagicCardDefinition> magic = new ArrayList<>(Deck.starter().magic());
        magic.set(0, new MagicCardDefinition("spell-shield", "Spell Shield", "Negates one harmful effect.",
                List.of(new PrintedEffect.Shield())));
        assertThatThrownBy(() -> codec.writeDeck(new Deck(Deck.starter().characters(), magic)))
                .isInstanceOf(IllegalStateException.class).hasMessageContaining("D10");

        Ruleset withSynergies = new Ruleset("x", Ruleset.PROTOTYPE_1.duelRules(), Ruleset.PROTOTYPE_1.events(),
                new com.arcclash.backend.game.synergy.SynergyRules(List.of(new com.arcclash.backend.game.synergy.RosterSynergy(
                        "ninja-pack", "Ninja", List.of(new com.arcclash.backend.game.synergy.RosterSynergy.Tier(2, "Ninja Pack I",
                        List.of(new PrintedEffect.StatChange(EffectTarget.SELF, Stat.SPEED, 1)))))),
                        List.of()));
        assertThatThrownBy(() -> codec.writeRuleset(withSynergies))
                .isInstanceOf(IllegalStateException.class).hasMessageContaining("D10");
    }

    @Test
    void unreadableSnapshotIsReportedAsCorruption() {
        assertThatThrownBy(() -> codec.readDeck("{\"characters\": []}")).isInstanceOf(MatchDataCorruptionException.class);
        assertThatThrownBy(() -> codec.readRuleset("not json")).isInstanceOf(MatchDataCorruptionException.class);
    }
}
