package com.arcclash.backend.game.magic;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.effect.EffectSource;
import com.arcclash.backend.game.effect.StatModifier;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_ONE;
import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_TWO;
import static org.assertj.core.api.Assertions.assertThat;

class MagicCardCatalogTest {

    private final List<MagicCardDefinition> deck = new MagicCardCatalog().getStarterDeck();

    @Test
    void starterDeckHasEightDistinctCards() {
        assertThat(deck).hasSize(MagicSelection.MAGIC_DECK_SIZE);
        assertThat(deck).extracting(MagicCardDefinition::getId).doesNotHaveDuplicates()
                .doesNotContain("spirit-burst");
        assertThat(new MagicSelection(deck).getMagicDeck()).isEqualTo(deck);
    }

    /** Every card's effects when cast by player one: affected side, stat and amount. */
    @ParameterizedTest(name = "{0}")
    @CsvSource({
            "flame-blade,     PLAYER_ONE, ATTACK,  3,  ,           ,      ",
            "iron-fortress,   PLAYER_ONE, DEFENSE, 3,  ,           ,      ",
            "lightning-dash,  PLAYER_ONE, SPEED,   3,  ,           ,      ",
            "dual-momentum,   PLAYER_ONE, ATTACK,  2,  PLAYER_ONE, SPEED, 2",
            "weakening-curse, PLAYER_TWO, ATTACK,  -3, ,           ,      ",
            "armor-shatter,   PLAYER_TWO, DEFENSE, -3, ,           ,      ",
            "time-snare,      PLAYER_TWO, SPEED,   -3, ,           ,      ",
            "winters-grasp,   PLAYER_TWO, DEFENSE, -2, PLAYER_TWO, SPEED, -2"
    })
    void cardEffectsWhenCastByPlayerOne(String id, PlayerSide target1, Stat stat1, int amount1,
                                        PlayerSide target2, Stat stat2, Integer amount2) {
        MagicCardDefinition card = deck.stream().filter(c -> c.getId().equals(id)).findFirst().orElseThrow();
        EffectSource source = EffectSource.magic(id, card.getName(), PLAYER_ONE);

        var effects = card.effectsFor(PLAYER_ONE);

        StatModifier first = new StatModifier(source, target1, stat1, amount1);
        if (target2 == null) {
            assertThat(effects).containsExactly(first);
        } else {
            assertThat(effects).containsExactly(first, new StatModifier(source, target2, stat2, amount2));
        }
    }

    @Test
    void targetsAreRelativeToTheCaster() {
        MagicCardDefinition curse = deck.stream()
                .filter(c -> c.getId().equals("weakening-curse")).findFirst().orElseThrow();

        assertThat(curse.effectsFor(PLAYER_TWO)).singleElement()
                .satisfies(effect -> assertThat(effect.target()).isEqualTo(PLAYER_ONE));
    }

    @Test
    void prototypeOneStarterDeckNeverChangesWhenTheCatalogGrows() {
        assertThat(new MagicCardCatalog().getStarterDeck()).extracting(MagicCardDefinition::getId).containsExactly(
                "flame-blade", "iron-fortress", "lightning-dash", "dual-momentum", "weakening-curse", "armor-shatter",
                "time-snare", "winters-grasp");
        assertThat(com.arcclash.backend.game.deck.Deck.starter().magic()).isEqualTo(new MagicCardCatalog().getStarterDeck());
    }

    /** D1: Mirror Curse and Spell Shield replace Dual Momentum and Winter's Grasp (not yet used for play, D11). */
    @Test
    void revisedStarterDeckIsAValidEightCardDeck() {
        MagicCardCatalog catalog = new MagicCardCatalog();
        List<MagicCardDefinition> revised = catalog.getRevisedStarterDeck();

        assertThat(revised).extracting(MagicCardDefinition::getId).containsExactly("flame-blade", "iron-fortress",
                "lightning-dash", "mirror-curse", "weakening-curse", "armor-shatter", "time-snare", "spell-shield");
        assertThat(new MagicSelection(revised).getMagicDeck()).hasSize(MagicSelection.MAGIC_DECK_SIZE);
        assertThat(catalog.getAllCards()).hasSize(10).extracting(MagicCardDefinition::getId).doesNotHaveDuplicates();
    }

    @Test
    void mirrorCurseSwapsTheOpponentsCurrentAttackAndDefenseAndSpellShieldProtectsTheCaster() {
        MagicCardCatalog catalog = new MagicCardCatalog();
        EffectSource curse = EffectSource.magic("mirror-curse", "Mirror Curse", PlayerSide.PLAYER_ONE);
        EffectSource shield = EffectSource.magic("spell-shield", "Spell Shield", PlayerSide.PLAYER_TWO);

        assertThat(catalog.card("mirror-curse").effectsFor(PlayerSide.PLAYER_ONE)).containsExactly(
                new com.arcclash.backend.game.effect.StatSwap(curse, PlayerSide.PLAYER_TWO, Stat.ATTACK, Stat.DEFENSE));
        assertThat(catalog.card("spell-shield").effectsFor(PlayerSide.PLAYER_TWO)).containsExactly(
                new com.arcclash.backend.game.effect.Protection(shield, PlayerSide.PLAYER_TWO));
    }
}
