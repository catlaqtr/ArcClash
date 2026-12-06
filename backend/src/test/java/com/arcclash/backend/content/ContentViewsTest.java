package com.arcclash.backend.content;

import com.arcclash.backend.content.ContentView.CardView;
import com.arcclash.backend.content.ContentView.CharacterView;
import com.arcclash.backend.content.ContentView.CounterView;
import com.arcclash.backend.content.ContentView.EffectKind;
import com.arcclash.backend.content.ContentView.EffectTargetView;
import com.arcclash.backend.content.ContentView.EffectView;
import com.arcclash.backend.game.character.CharacterCatalog;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.effect.EffectTarget;
import com.arcclash.backend.game.effect.PrintedEffect;
import com.arcclash.backend.game.ruleset.StarterContent;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/** The public content view (B1) describes exactly the content new matches pin, without changing it. */
class ContentViewsTest {

    private static final List<String> REVISED_MAGIC = List.of("flame-blade", "iron-fortress", "lightning-dash",
            "mirror-curse", "weakening-curse", "armor-shatter", "time-snare", "spell-shield");

    @Test
    void prototypeTwoContentListsDeckEventsSynergiesAndCounterCycle() {
        ContentView view = ContentViews.of(StarterContent.PROTOTYPE_2);

        assertThat(view.rulesetVersion()).isEqualTo("prototype-2");
        assertThat(view.factions()).containsExactly("Knight", "Mage", "Ninja", "Pirate");
        assertThat(view.characters()).hasSize(21);
        assertThat(view.characters()).extracting(CharacterView::id).containsExactlyElementsOf(
                new CharacterCatalog().getStarterDeck().stream().map(c -> c.getId()).toList());
        var first = new CharacterCatalog().getStarterDeck().getFirst();
        assertThat(view.characters().getFirst()).isEqualTo(new CharacterView(first.getId(), first.getName(),
                first.getFactions().stream().sorted().toList(), first.getStats().getAttack(),
                first.getStats().getDefense(), first.getStats().getSpeed()));

        assertThat(view.magic()).extracting(CardView::id).containsExactlyElementsOf(REVISED_MAGIC);
        assertThat(card(view.magic(), "flame-blade").effects()).containsExactly(
                new EffectView(EffectKind.STAT_CHANGE, EffectTargetView.SELF, null, Stat.ATTACK, 3, null, null, null));
        assertThat(card(view.magic(), "mirror-curse").effects()).containsExactly(
                new EffectView(EffectKind.SWAP, EffectTargetView.OPPONENT, null, null, null, Stat.ATTACK, Stat.DEFENSE,
                        null));
        assertThat(card(view.magic(), "spell-shield").effects()).containsExactly(
                new EffectView(EffectKind.SHIELD, EffectTargetView.SELF, null, null, null, null, null, null));

        assertThat(view.events()).extracting(CardView::id).containsExactly("blood-moon", "heavy-fog",
                "knights-kingdom", "wind-festival", "chaotic-battlefield");
        assertThat(card(view.events(), "knights-kingdom").effects()).containsExactly(
                new EffectView(EffectKind.STAT_CHANGE, EffectTargetView.FACTION_FIGHTERS, "Knight", Stat.DEFENSE, 3,
                        null, null, null),
                new EffectView(EffectKind.STAT_CHANGE, EffectTargetView.FACTION_FIGHTERS, "Pirate", Stat.ATTACK, -1,
                        null, null, null));
        assertThat(card(view.events(), "heavy-fog").effects()).containsExactly(
                new EffectView(EffectKind.STAT_CHANGE, EffectTargetView.ALL_FIGHTERS, null, Stat.SPEED, -2, null,
                        null, null));
        assertThat(card(view.events(), "chaotic-battlefield").effects()).containsExactly(
                new EffectView(EffectKind.SWAP, EffectTargetView.ALL_FIGHTERS, null, null, null, Stat.ATTACK,
                        Stat.DEFENSE, null));

        assertThat(view.rosterSynergies()).hasSize(4);
        var ninja = view.rosterSynergies().stream().filter(s -> s.id().equals("ninja-pack")).findFirst().orElseThrow();
        assertThat(ninja.faction()).isEqualTo("Ninja");
        assertThat(ninja.tiers()).extracting(t -> t.minimumCount() + " " + t.name())
                .containsExactly("2 Ninja Pack I", "3 Ninja Pack II");
        assertThat(ninja.tiers().get(1).effects()).containsExactly(
                new EffectView(EffectKind.STAT_CHANGE, EffectTargetView.SELF, null, Stat.SPEED, 2, null, null, null));
        assertThat(view.battleOrderSynergies()).extracting(s -> s.fromFaction() + ">" + s.toFaction())
                .containsExactly("Ninja>Pirate", "Pirate>Ninja", "Mage>Knight", "Knight>Mage");

        assertThat(view.counterCycle()).containsExactly(new CounterView(Stance.ATTACK, Stance.SPEED),
                new CounterView(Stance.DEFENSE, Stance.ATTACK), new CounterView(Stance.SPEED, Stance.DEFENSE));
        assertThat(view.counterBonus()).isEqualTo(4);
    }

    @Test
    void prototypeOneContentHasNoSynergiesAndItsOwnEventsAndMagic() {
        ContentView view = ContentViews.of(StarterContent.PROTOTYPE_1);

        assertThat(view.rulesetVersion()).isEqualTo("prototype-1");
        assertThat(view.events()).extracting(CardView::id)
                .containsExactly("blood-moon", "heavy-fog", "knights-kingdom", "wind-festival");
        assertThat(view.magic()).extracting(CardView::id).contains("dual-momentum", "winters-grasp")
                .doesNotContain("mirror-curse", "spell-shield");
        assertThat(view.rosterSynergies()).isEmpty();
        assertThat(view.battleOrderSynergies()).isEmpty();
    }

    @Test
    void everyPrintedEffectKindHasAView() {
        assertThat(ContentViews.effects(List.of(
                new PrintedEffect.PowerChange(EffectTarget.SELF, 5),
                new PrintedEffect.ForceStance(EffectTarget.OPPONENT, Stance.DEFENSE),
                new PrintedEffect.RandomizeStance(EffectTarget.OPPONENT),
                new PrintedEffect.CancelCounterBonus(EffectTarget.OPPONENT)))).containsExactly(
                new EffectView(EffectKind.POWER_CHANGE, EffectTargetView.SELF, null, null, 5, null, null, null),
                new EffectView(EffectKind.FORCE_STANCE, EffectTargetView.OPPONENT, null, null, null, null, null,
                        Stance.DEFENSE),
                new EffectView(EffectKind.RANDOMIZE_STANCE, EffectTargetView.OPPONENT, null, null, null, null, null,
                        null),
                new EffectView(EffectKind.CANCEL_COUNTER_BONUS, EffectTargetView.OPPONENT, null, null, null, null, null,
                        null));
    }

    @Test
    void effectJsonOmitsFieldsThatDoNotApply() {
        JsonMapper json = JsonMapper.builder().build();

        assertThat(json.writeValueAsString(
                new EffectView(EffectKind.SHIELD, EffectTargetView.SELF, null, null, null, null, null, null)))
                .isEqualTo("{\"kind\":\"SHIELD\",\"target\":\"SELF\"}");
        assertThat(json.writeValueAsString(new EffectView(EffectKind.STAT_CHANGE, EffectTargetView.FACTION_FIGHTERS,
                "Knight", Stat.DEFENSE, 3, null, null, null)))
                .isEqualTo("{\"kind\":\"STAT_CHANGE\",\"target\":\"FACTION_FIGHTERS\",\"faction\":\"Knight\","
                        + "\"stat\":\"DEFENSE\",\"amount\":3}");
    }

    @Test
    void theViewIsTheSameEveryTime() {
        assertThat(ContentViews.of(StarterContent.FOR_NEW_MATCHES)).isEqualTo(ContentViews.of(StarterContent.FOR_NEW_MATCHES));
    }

    private static CardView card(List<CardView> cards, String id) {
        return cards.stream().filter(c -> c.id().equals(id)).findFirst().orElseThrow();
    }
}
