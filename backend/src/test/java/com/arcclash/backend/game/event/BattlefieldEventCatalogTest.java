package com.arcclash.backend.game.event;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.DuelEngine;
import com.arcclash.backend.game.duel.DuelResolution;
import com.arcclash.backend.game.duel.DuelSide;
import com.arcclash.backend.game.duel.DuelStep;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.EffectSource;
import com.arcclash.backend.game.effect.StatModifier;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_ONE;
import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_TWO;
import static org.assertj.core.api.Assertions.assertThat;

class BattlefieldEventCatalogTest {

    private static final CharacterDefinition KNIGHT = fighter("k", "Knight");
    private static final CharacterDefinition PIRATE = fighter("p", "Pirate");
    private static final CharacterDefinition NINJA = fighter("n", "Ninja");
    private static final CharacterDefinition MAGE = fighter("m", "Mage");

    private final List<BattlefieldEventDefinition> events = new BattlefieldEventCatalog().getPrototype1Events();

    private static CharacterDefinition fighter(String id, String faction) {
        return new CharacterDefinition(id, id, new CharacterStats(5, 5, 5), Set.of(faction));
    }

    private BattlefieldEventDefinition event(String id) {
        return events.stream().filter(e -> e.getId().equals(id)).findFirst().orElseThrow();
    }

    @Test
    void catalogHasTheFourApprovedEvents() {
        assertThat(events).extracting(BattlefieldEventDefinition::getId)
                .containsExactly("blood-moon", "heavy-fog", "knights-kingdom", "wind-festival");
        assertThat(events).allSatisfy(e -> assertThat(e.getDescription()).isNotBlank());
    }

    @Test
    void bloodMoonGivesEveryFighterTwoAttack() {
        EffectSource source = EffectSource.battlefieldEvent("blood-moon", "Blood Moon");
        assertThat(event("blood-moon").effectsFor(KNIGHT, MAGE)).containsExactly(
                new StatModifier(source, PLAYER_ONE, Stat.ATTACK, 2),
                new StatModifier(source, PLAYER_TWO, Stat.ATTACK, 2));
    }

    @Test
    void heavyFogTakesTwoSpeedFromEveryFighter() {
        EffectSource source = EffectSource.battlefieldEvent("heavy-fog", "Heavy Fog");
        assertThat(event("heavy-fog").effectsFor(NINJA, PIRATE)).containsExactly(
                new StatModifier(source, PLAYER_ONE, Stat.SPEED, -2),
                new StatModifier(source, PLAYER_TWO, Stat.SPEED, -2));
    }

    @Test
    void knightsKingdomBuffsKnightsAndWeakensPirates() {
        EffectSource source = EffectSource.battlefieldEvent("knights-kingdom", "Knight's Kingdom");
        assertThat(event("knights-kingdom").effectsFor(KNIGHT, PIRATE)).containsExactly(
                new StatModifier(source, PLAYER_ONE, Stat.DEFENSE, 3),
                new StatModifier(source, PLAYER_TWO, Stat.ATTACK, -1));
        assertThat(event("knights-kingdom").effectsFor(PIRATE, KNIGHT)).containsExactly(
                new StatModifier(source, PLAYER_TWO, Stat.DEFENSE, 3),
                new StatModifier(source, PLAYER_ONE, Stat.ATTACK, -1));
        assertThat(event("knights-kingdom").effectsFor(NINJA, MAGE)).isEmpty();
    }

    @Test
    void windFestivalSpeedsUpOnlyNinjas() {
        EffectSource source = EffectSource.battlefieldEvent("wind-festival", "Wind Festival");
        assertThat(event("wind-festival").effectsFor(MAGE, NINJA)).containsExactly(
                new StatModifier(source, PLAYER_TWO, Stat.SPEED, 1));
        assertThat(event("wind-festival").effectsFor(NINJA, NINJA)).hasSize(2);
    }

    /** Heavy Fog respects the adopted floor rule: modifiers are summed, then floored once. */
    @Test
    void heavyFogCombinedWithSpeedDebuffIsFlooredAtZero() {
        Deck deck = Deck.starter();
        CharacterDefinition ironGuard = deck.character("knight_iron_guard"); // SPD 3
        CharacterDefinition mistRunner = deck.character("ninja_mist_runner");
        List<DuelEffect> effects = new ArrayList<>(
                event("heavy-fog").effectsFor(ironGuard, mistRunner));
        effects.addAll(deck.magicCard("time-snare").effectsFor(PLAYER_TWO));

        DuelResolution result = new DuelEngine().resolve(
                new DuelSide(ironGuard, Stance.SPEED),
                new DuelSide(mistRunner, Stance.SPEED),
                effects, PLAYER_ONE);

        assertThat(result.playerOne().finalStats().getSpeed()).isZero();
        assertThat(result.steps()).contains(new DuelStep.StatFloored(PLAYER_ONE, Stat.SPEED, -2));
        assertThat(result.playerTwo().finalStats().getSpeed()).isEqualTo(8); // 10 - 2
    }

    @Test
    void prototypeOnePoolNeverChangesWhenTheCatalogGrows() {
        BattlefieldEventCatalog catalog = new BattlefieldEventCatalog();
        assertThat(catalog.getPrototype1Events()).extracting(BattlefieldEventDefinition::getId)
                .containsExactly("blood-moon", "heavy-fog", "knights-kingdom", "wind-festival");
        assertThat(com.arcclash.backend.game.ruleset.Ruleset.PROTOTYPE_1.events()).isEqualTo(catalog.getPrototype1Events());
        assertThat(catalog.getAllEvents()).extracting(BattlefieldEventDefinition::getId)
                .contains("chaotic-battlefield").doesNotHaveDuplicates();
    }

    /** D9: Chaotic Battlefield swaps both fighters' current ATK and DEF at the transformation stage. */
    @Test
    void chaoticBattlefieldSwapsBothFightersAttackAndDefense() {
        BattlefieldEventDefinition chaos = new BattlefieldEventCatalog().event("chaotic-battlefield");
        EffectSource source = EffectSource.battlefieldEvent("chaotic-battlefield", "Chaotic Battlefield");

        assertThat(chaos.effectsFor(KNIGHT, PIRATE)).containsExactly(
                new com.arcclash.backend.game.effect.StatSwap(source, PLAYER_ONE, Stat.ATTACK, Stat.DEFENSE),
                new com.arcclash.backend.game.effect.StatSwap(source, PLAYER_TWO, Stat.ATTACK, Stat.DEFENSE));
        assertThat(source.controller()).as("a public event can never be negated").isNull();
    }
}
