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
import com.arcclash.backend.game.character.AbilityCondition;
import com.arcclash.backend.game.synergy.BattleOrderSynergy;
import com.arcclash.backend.game.synergy.RosterSynergy;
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

        Deck restored = codec.readDeck(codec.writeDeck(original, Ruleset.PROTOTYPE_1));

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

        String json = codec.writeResolution(Ruleset.PROTOTYPE_1, "knights-kingdom", resolution, null, "time-snare");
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

        String newer = fixture("ruleset-v2.json").replace("\"formatVersion\" : 2", "\"formatVersion\" : 3");
        assertThatThrownBy(() -> codec.readRuleset(newer)).isInstanceOf(MatchDataCorruptionException.class)
                .hasMessageContaining("format version 3");
        String unversioned = codec.writeDeck(Deck.starter(), Ruleset.PROTOTYPE_1).replace("\"formatVersion\":1,", "");
        assertThatThrownBy(() -> codec.readDeck(unversioned)).isInstanceOf(MatchDataCorruptionException.class);
        String newerResolution = fixture("resolution-v2.json").replace("\"formatVersion\" : 2", "\"formatVersion\" : 9");
        assertThatThrownBy(() -> codec.readResolution(newerResolution)).isInstanceOf(MatchDataCorruptionException.class);
    }

    /** D10: the match's pinned ruleset decides the format version of all its documents. */
    @Test
    void prototypeOneContentIsWrittenAsVersionOneAndPrototypeTwoContentAsVersionTwo() {
        assertThat(version(codec.writeDeck(Deck.starter(), Ruleset.PROTOTYPE_1))).isEqualTo(GameSnapshotCodec.FORMAT_VERSION_1);
        assertThat(version(codec.writeRuleset(Ruleset.PROTOTYPE_1))).isEqualTo(GameSnapshotCodec.FORMAT_VERSION_1);
        assertThat(version(codec.writeDeck(Deck.revisedStarter(), Ruleset.PROTOTYPE_2))).isEqualTo(GameSnapshotCodec.FORMAT_VERSION_2);
        assertThat(version(codec.writeRuleset(Ruleset.PROTOTYPE_2))).isEqualTo(GameSnapshotCodec.FORMAT_VERSION_2);

        DuelResolution plain = new DuelEngine().resolve(new DuelSide(Deck.starter().characters().get(0), Stance.ATTACK),
                new DuelSide(Deck.starter().characters().get(1), Stance.SPEED), List.of(), PlayerSide.PLAYER_ONE);
        assertThat(version(codec.writeResolution(Ruleset.PROTOTYPE_1, "blood-moon", plain, null, null))).isEqualTo(1);
        assertThat(version(codec.writeResolution(Ruleset.PROTOTYPE_2, "blood-moon", plain, null, null)))
                .as("prototype-2 matches write version 2 throughout").isEqualTo(2);
    }

    /**
     * Regression (Phase 3 review): the version follows the match's ruleset, not the content. A
     * prototype-2 match stores version 2 even for content version 1 could express, and a prototype-1
     * match never silently switches to version 2: content it cannot store is refused.
     */
    @Test
    void theFormatVersionFollowsTheMatchesRulesetNotTheContent() {
        assertThat(GameSnapshotCodec.formatVersionFor(Ruleset.PROTOTYPE_1)).isEqualTo(1);
        assertThat(GameSnapshotCodec.formatVersionFor(Ruleset.PROTOTYPE_2)).isEqualTo(2);

        String plainDeckInPrototype2 = codec.writeDeck(Deck.starter(), Ruleset.PROTOTYPE_2);
        assertThat(version(plainDeckInPrototype2)).isEqualTo(2);
        assertThat(codec.readTree(plainDeckInPrototype2).get("characters").get(0).get("abilities")).isEmpty();
        assertThat(codec.readDeck(plainDeckInPrototype2).magic()).extracting(m -> m.getEffects())
                .isEqualTo(Deck.starter().magic().stream().map(m -> m.getEffects()).toList());

        assertThatThrownBy(() -> codec.writeDeck(Deck.revisedStarter(), Ruleset.PROTOTYPE_1))
                .isInstanceOf(IllegalStateException.class).hasMessageContaining("prototype-1");
        Ruleset unassigned = new Ruleset("prototype-x", Ruleset.PROTOTYPE_1.duelRules(), Ruleset.PROTOTYPE_1.events());
        assertThatThrownBy(() -> codec.writeRuleset(unassigned)).isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("prototype-x");
        assertThatThrownBy(() -> codec.writeDeck(Deck.starter(), unassigned)).isInstanceOf(IllegalStateException.class);
    }

    /** Prototype-1 documents are written exactly as before Phase 3: same JSON as the committed version-1 fixtures. */
    @Test
    void prototypeOneDocumentsAreUnchangedByPhaseThree() throws IOException {
        assertThat(codec.readTree(codec.writeDeck(Deck.starter(), Ruleset.PROTOTYPE_1))).isEqualTo(codec.readTree(fixture("deck-v1.json")));
        assertThat(codec.readTree(codec.writeRuleset(Ruleset.PROTOTYPE_1)))
                .isEqualTo(codec.readTree(fixture("ruleset-v1.json")));
    }

    /** Committed version-2 fixtures (Phase 3 content) must keep decoding to these literal values. */
    @Test
    void committedFormatVersionTwoFixturesStayReadable() throws IOException {
        Deck deck = codec.readDeck(fixture("deck-v2.json"));
        assertThat(deck.magicCard("mirror-curse").getEffects())
                .containsExactly(new PrintedEffect.Swap(EffectTarget.OPPONENT, Stat.ATTACK, Stat.DEFENSE));
        assertThat(deck.magicCard("spell-shield").getEffects()).containsExactly(new PrintedEffect.Shield());
        assertThat(deck.characters()).hasSize(21).allSatisfy(c -> assertThat(c.getAbilities()).isEmpty());

        Deck withAbilities = codec.readDeck(fixture("deck-v2-abilities.json"));
        assertThat(withAbilities.characters().getFirst().getAbilities()).extracting(a -> a.condition())
                .containsExactly(new AbilityCondition.Always(), new AbilityCondition.WhenSubmittedStance(Stance.DEFENSE),
                        new AbilityCondition.WhenEvent("heavy-fog"), new AbilityCondition.WhenOpponentFaction("Pirate"));
        assertThat(withAbilities.characters().getFirst().getAbilities().get(3).effects()).containsExactly(
                new PrintedEffect.CancelCounterBonus(EffectTarget.OPPONENT), new PrintedEffect.PowerChange(EffectTarget.SELF, 1));

        Ruleset ruleset = codec.readRuleset(fixture("ruleset-v2.json"));
        assertThat(ruleset.version()).isEqualTo("prototype-2");
        assertThat(ruleset.eventRules().find("chaotic-battlefield").getEffects())
                .containsExactly(new EventEffect.SwapAllFighters(Stat.ATTACK, Stat.DEFENSE));
        assertThat(ruleset.synergies().rosterSynergies()).extracting(RosterSynergy::id)
                .containsExactly("ninja-pack", "knight-guard", "pirate-crew", "mage-circle");
        assertThat(ruleset.synergies().rosterSynergies().getLast().tiers().getLast()).isEqualTo(new RosterSynergy.Tier(3,
                "Mage Circle II", List.of(new PrintedEffect.StatChange(EffectTarget.SELF, Stat.ATTACK, 1),
                new PrintedEffect.StatChange(EffectTarget.SELF, Stat.DEFENSE, 1))));
        assertThat(ruleset.synergies().battleOrderSynergies()).extracting(BattleOrderSynergy::name)
                .containsExactly("Surprise Raid", "Tide Ambush", "Warded Charge", "Shielded Casting");

        ResolutionDocument resolution = codec.readResolution(fixture("resolution-v2.json"));
        assertThat(resolution.winner()).isEqualTo("PLAYER_TWO");
        assertThat(resolution.playerOne().finalPower()).isEqualTo(25);
        assertThat(resolution.playerTwo().finalPower()).isEqualTo(40);
        assertThat(resolution.playerOne().counterBonusCancelled()).isTrue();
        JsonNode steps = codec.readTree(fixture("resolution-v2.json")).get("steps");
        List<String> types = new ArrayList<>();
        steps.forEach(step -> types.add(step.get("type").asString()));
        assertThat(types).containsExactly("FIGHTER_REVEALED", "FIGHTER_REVEALED", "PROTECTION_GRANTED", "STAT_MODIFIED",
                "STAT_MODIFIED", "STAT_MODIFIED", "STATS_SWAPPED", "STATS_SWAPPED", "EFFECT_NEGATED", "STANCE_CHANGED",
                "COUNTER_BONUS_CANCELLED", "BASE_POWER_CALCULATED", "BASE_POWER_CALCULATED", "COUNTER_BONUS_APPLIED",
                "FINAL_POWER", "FINAL_POWER", "WINNER_DECLARED");
        JsonNode negated = steps.get(8);
        assertThat(negated.get("negated").get("kind").asString()).isEqualTo("STAT_SWAP");
        assertThat(negated.get("negated").get("source").get("id").asString()).isEqualTo("mirror-curse");
        assertThat(negated.get("reason").asString()).isEqualTo("HARMFUL_EFFECT_FROM_OPPONENT");
        JsonNode stance = steps.get(9);
        assertThat(stance.get("random").asBoolean()).as("the actual random outcome is persisted").isTrue();
        assertThat(stance.get("to").asString()).isEqualTo("DEFENSE");
    }

    @Test
    void versionTwoRoundTripsEveryPhaseThreeElement() throws IOException {
        Deck abilities = codec.readDeck(fixture("deck-v2-abilities.json"));
        assertThat(codec.readDeck(codec.writeDeck(abilities, Ruleset.PROTOTYPE_2)).characters().getFirst().getAbilities())
                .isEqualTo(abilities.characters().getFirst().getAbilities());
        assertThat(codec.readDeck(codec.writeDeck(Deck.revisedStarter(), Ruleset.PROTOTYPE_2)).magic()).extracting(m -> m.getEffects())
                .isEqualTo(Deck.revisedStarter().magic().stream().map(m -> m.getEffects()).toList());
        Ruleset restored = codec.readRuleset(codec.writeRuleset(Ruleset.PROTOTYPE_2));
        assertThat(restored.synergies()).isEqualTo(Ruleset.PROTOTYPE_2.synergies());
        assertThat(restored.events()).extracting(BattlefieldEventDefinition::getEffects)
                .isEqualTo(Ruleset.PROTOTYPE_2.events().stream().map(BattlefieldEventDefinition::getEffects).toList());
    }

    /** A version-1 document must never carry version-2 content; such a document is corrupt. */
    @Test
    void versionTwoContentInAVersionOneDocumentIsRejected() throws IOException {
        String swapInV1 = fixture("deck-v2.json").replace("\"formatVersion\" : 2", "\"formatVersion\" : 1");
        assertThatThrownBy(() -> codec.readDeck(swapInV1)).isInstanceOf(MatchDataCorruptionException.class);
        String synergiesInV1 = fixture("ruleset-v2.json").replace("\"formatVersion\" : 2", "\"formatVersion\" : 1");
        assertThatThrownBy(() -> codec.readRuleset(synergiesInV1)).isInstanceOf(MatchDataCorruptionException.class);
        String cancelledInV1 = fixture("resolution-v2.json").replace("\"formatVersion\" : 2", "\"formatVersion\" : 1");
        assertThatThrownBy(() -> codec.readResolution(cancelledInV1)).isInstanceOf(MatchDataCorruptionException.class);
        String stepInV1 = fixture("resolution-v1.json").replace("\"WINNER_DECLARED\"", "\"STANCE_CHANGED\"");
        assertThatThrownBy(() -> codec.readResolution(stepInV1)).isInstanceOf(MatchDataCorruptionException.class);
        assertThat(codec.readResolution(fixture("resolution-v1.json")).steps()).hasSize(11);
    }

    private int version(String json) {
        return codec.readTree(json).get("formatVersion").asInt();
    }

    private static String fixture(String name) throws IOException {
        try (InputStream in = GameSnapshotCodecTest.class.getResourceAsStream("/snapshots/" + name)) {
            if (in == null) {
                throw new IOException("missing fixture " + name);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    @Test
    void unreadableSnapshotIsReportedAsCorruption() {
        assertThatThrownBy(() -> codec.readDeck("{\"characters\": []}")).isInstanceOf(MatchDataCorruptionException.class);
        assertThatThrownBy(() -> codec.readRuleset("not json")).isInstanceOf(MatchDataCorruptionException.class);
    }
}
