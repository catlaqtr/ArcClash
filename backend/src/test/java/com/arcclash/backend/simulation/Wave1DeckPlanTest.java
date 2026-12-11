package com.arcclash.backend.simulation;

import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.content.ContentValidator;
import com.arcclash.backend.ruleset.development.DevelopmentPack;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;

/** Every deck the Wave 1 simulation builds is a legal deck of the pack (21 + 8, no duplicates, known ids). */
class Wave1DeckPlanTest {

    @Test
    void everyArchetypeBuildsLegalDecks() throws IOException {
        DevelopmentPack pack = Wave1Simulation.pack();
        java.util.Set<String> archetypes = new java.util.TreeSet<>();
        for (long seed = 0; seed < 300; seed++) {
            var world = new SeedWorld.World("w" + seed, seed * 31 + 1, seed + 2);
            var choice = Wave1Simulation.decks(pack).deckFor(world);
            archetypes.add(choice.archetype());
            ContentDeck deck = choice.deck();
            assertThat(ContentValidator.validateDeck(pack.ruleset(), deck).errors()).as(choice.archetype()).isEmpty();
        }
        assertThat(archetypes).containsExactlyInAnyOrder("ready", "duo", "pair-duo", "quad", "random");
        assertThat(Wave1Simulation.deck(pack.ruleset(), java.util.List.of("Ninja", "Pirate"), new int[]{11, 10},
                new SeededRandomSource(3)).magicIds()).hasSize(8);
    }
}
