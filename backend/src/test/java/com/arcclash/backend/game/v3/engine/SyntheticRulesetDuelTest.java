package com.arcclash.backend.game.v3.engine;

import com.arcclash.backend.content.data.ContentDocuments;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Content that passes the validator resolves: seeded duels between random fighters, stances, magic,
 * events, synergies, rosters and histories of the synthetic ruleset (which uses every effect and
 * condition kind) all resolve under the invariants of contract v3, and every source of the ruleset
 * triggers in some duel.
 */
class SyntheticRulesetDuelTest {

    private static final int DUELS = 3_000;

    @Test
    void everyDuelOfTheSyntheticRulesetResolvesUnderTheInvariants() throws IOException {
        ContentRuleset ruleset = ContentDocuments.read(synthetic());
        DuelEngineV3 engine = new DuelEngineV3();
        Random random = new Random(20261206L);
        Set<String> triggered = new HashSet<>();
        for (int i = 0; i < DUELS; i++) {
            int duelNumber = 1 + random.nextInt(5);
            DuelSetupV3 setup = new DuelSetupV3(ruleset.counterBonus(), pick(random, ruleset.events()),
                    side(random, ruleset, duelNumber), side(random, ruleset, duelNumber), duelNumber,
                    random.nextBoolean() ? PlayerSide.PLAYER_ONE : PlayerSide.PLAYER_TWO);
            ResolutionV3 result = engine.resolve(setup, new SeededRandomSource(i));

            assertThat(engine.resolve(setup, new SeededRandomSource(i))).isEqualTo(result);
            DuelEngineV3InvariantTest.assertBounded(result);
            DuelEngineV3InvariantTest.assertAccounted(result);
            DuelEngineV3InvariantTest.assertMirrored(engine, setup, result, i);
            result.steps().stream().filter(StepV3.ClauseTriggered.class::isInstance)
                    .map(step -> ((StepV3.ClauseTriggered) step).source().id()).forEach(triggered::add);
        }
        List<String> all = new ArrayList<>();
        ruleset.characters().forEach(card -> all.add(card.id()));
        ruleset.magic().forEach(card -> all.add(card.id()));
        ruleset.events().forEach(event -> all.add(event.id()));
        ruleset.synergies().forEach(synergy -> all.add(synergy.id()));
        assertThat(triggered).containsAll(all.stream().filter(id -> !isControlOnly(ruleset, id)).toList());
    }

    /** Sources made only of suppression and amplification act in their own steps, not as triggered clauses. */
    private static boolean isControlOnly(ContentRuleset ruleset, String id) {
        List<SourceDefinition> sources = new ArrayList<>(ruleset.magic());
        sources.addAll(ruleset.events());
        sources.addAll(ruleset.synergies());
        ruleset.characters().forEach(card -> sources.add(card.ability()));
        return sources.stream().filter(source -> source.id().equals(id)).findFirst().orElseThrow().clauses().stream()
                .allMatch(clause -> clause.effects().stream().allMatch(effect -> effect.kind().equals("SUPPRESS")
                        || effect.kind().equals("AMPLIFY") || effect.kind().equals("COUNTER_CYCLE_REVERSE")));
    }

    private static SideSetup side(Random random, ContentRuleset ruleset, int duelNumber) {
        CharacterCard fighter = pick(random, ruleset.characters());
        List<SourceDefinition> usable = ruleset.magic().stream()
                .filter(card -> card.faction() == null || card.faction().equals(fighter.faction())).toList();
        SourceDefinition magic = random.nextInt(4) == 0 ? null : pick(random, usable);
        List<SourceDefinition> synergies = ruleset.synergies().stream().filter(s -> random.nextBoolean()).toList();
        List<String> roster = new ArrayList<>(List.of(fighter.faction()));
        for (int i = 0; i < 4; i++) {
            roster.add(pick(random, ruleset.characters()).faction());
        }
        List<HistoryEntry> history = new ArrayList<>();
        int wins = 0;
        for (int i = 1; i < duelNumber; i++) {
            DuelResult result = wins < 2 && random.nextBoolean() ? DuelResult.WON : DuelResult.LOST;
            wins += result == DuelResult.WON ? 1 : 0;
            history.add(new HistoryEntry(pick(random, ruleset.characters()).faction(), pick(random, List.of(Stance.values())),
                    result));
        }
        return new SideSetup(fighter, pick(random, List.of(Stance.values())), magic, synergies, roster, history, wins);
    }

    private static <T> T pick(Random random, List<T> values) {
        return values.get(random.nextInt(values.size()));
    }

    private static String synthetic() throws IOException {
        try (InputStream in = SyntheticRulesetDuelTest.class.getResourceAsStream("/content/synthetic-v3.json")) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
