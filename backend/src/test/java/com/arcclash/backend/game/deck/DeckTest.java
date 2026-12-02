package com.arcclash.backend.game.deck;

import com.arcclash.backend.game.character.CharacterDefinition;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DeckTest {

    @Test
    void starterDeckHasTwentyOneCharactersAndEightMagic() {
        Deck deck = Deck.starter();

        assertThat(deck.characters()).hasSize(21);
        assertThat(deck.magic()).hasSize(8);
        assertThat(deck.character("knight_iron_guard").getStats().getDefense()).isEqualTo(10);
        assertThat(deck.magicCard("time-snare").getName()).isEqualTo("Time Snare");
    }

    @Test
    void rejectsWrongCountsAndDuplicates() {
        Deck starter = Deck.starter();
        assertThatThrownBy(() -> new Deck(starter.characters().subList(0, 20), starter.magic()))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Deck(starter.characters(), starter.magic().subList(0, 7)))
                .isInstanceOf(IllegalArgumentException.class);
        List<CharacterDefinition> duplicate = new ArrayList<>(starter.characters());
        duplicate.set(20, duplicate.getFirst());
        assertThatThrownBy(() -> new Deck(duplicate, starter.magic())).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> starter.character("missing")).isInstanceOf(IllegalArgumentException.class);
    }
}
