package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.ruleset.development.DevelopmentPack;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Legality, determinism and budgets of the 30 ladder strategies at random set states of the complete
 * development collection (dev-e5-wave4).
 */
class LadderCpuTest {

    static ContentRuleset ruleset;
    static PublicKnowledge knowledge;
    static List<CharacterCard> deckCharacters;
    static List<SourceDefinition> deckMagic;

    @BeforeAll
    static void load() throws IOException {
        DevelopmentPack pack = DevelopmentPack.read(resource("ruleset.json"), resource("pack.json"));
        ruleset = pack.ruleset();
        knowledge = PublicKnowledge.of(ruleset);
        deckCharacters = pack.deck().characterIds().stream().map(id -> ruleset.character(id).orElseThrow()).toList();
        deckMagic = pack.deck().magicIds().stream().map(id -> ruleset.magicCard(id).orElseThrow()).toList();
    }

    static String resource(String name) throws IOException {
        try (InputStream in = LadderCpuTest.class.getResourceAsStream("/content/development/dev-e5-wave4/" + name)) {
            assertThat(in).as(name).isNotNull();
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    static <T> List<T> pick(List<T> from, int count, RandomSource random) {
        List<T> pool = new ArrayList<>(from);
        List<T> chosen = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            chosen.add(pool.remove(random.nextInt(pool.size())));
        }
        return chosen;
    }

    /** A random but legal mid-set state: duels 1 to 5, a consistent score, history and reveals. */
    static CpuSetState randomState(long seed) {
        RandomSource random = new SeededRandomSource(seed);
        List<CharacterCard> roster = pick(deckCharacters, 5, random);
        List<SourceDefinition> magic = pick(deckMagic, 2, random);
        int played = random.nextInt(5);
        int ownWins = 0;
        int opponentWins = 0;
        List<HistoryEntry> history = new ArrayList<>();
        List<RevealedDuel> revealed = new ArrayList<>();
        List<CharacterCard> opponentPool = pick(ruleset.characters(), 5, random);
        List<SourceDefinition> events = ruleset.events();
        for (int d = 0; d < played; d++) {
            boolean ownWon = ownWins < 2 && (opponentWins == 2 || random.nextInt(2) == 0);
            if (ownWon) {
                ownWins++;
            } else {
                opponentWins++;
            }
            history.add(new HistoryEntry(roster.get(d).faction(), Stance.values()[random.nextInt(3)],
                    ownWon ? DuelResult.WON : DuelResult.LOST));
            Stance stance = Stance.values()[random.nextInt(3)];
            revealed.add(new RevealedDuel(1, d + 1, events.get(random.nextInt(events.size())).id(),
                    opponentPool.get(d), stance, stance, null, !ownWon));
        }
        List<SourceDefinition> unused = new ArrayList<>(magic);
        if (played > 0 && random.nextInt(2) == 0) {
            unused.removeFirst();
        }
        return new CpuSetState(PlayerSide.PLAYER_TWO, 1, played + 1, ownWins, opponentWins,
                random.nextInt(2) == 0 ? PlayerSide.PLAYER_ONE : PlayerSide.PLAYER_TWO, roster,
                roster.subList(played, 5), unused, history,
                played == 0 ? null : revealed.getLast().eventId(), revealed);
    }

    static SourceDefinition randomEvent(long seed) {
        List<SourceDefinition> events = ruleset.events();
        return events.get(new SeededRandomSource(seed ^ 0x5EED).nextInt(events.size()));
    }

    @Test
    void everyStrategyCommitsLegallyAndReproduciblyAtRandomStates() {
        for (LadderStrategyId id : LadderStrategyId.all()) {
            CpuPlayer cpu = LadderCpu.forId(id.id()).orElseThrow();
            for (long seed = 0; seed < 6; seed++) {
                CpuDuelView view = new CpuDuelView(knowledge, randomState(seed * 31 + id.id().hashCode()),
                        randomEvent(seed));
                CpuCommitment first = cpu.commit(view, new SeededRandomSource(seed));
                CpuCommitment again = cpu.commit(view, new SeededRandomSource(seed));
                assertThat(again).as(id.id()).isEqualTo(first);
                assertThat(view.state().ownRemaining()).contains(first.fighter());
                if (first.magic() != null) {
                    assertThat(view.state().ownUnusedMagic()).contains(first.magic());
                }
                assertThat(ActionSpace.isLegal(view, first)).isTrue();
            }
        }
    }

    @Test
    void everyStrategyDraftsSelectsMagicAndChoosesEventsLegally() {
        for (LadderStrategyId id : LadderStrategyId.all()) {
            CpuPlayer cpu = LadderCpu.forId(id.id()).orElseThrow();
            RandomSource random = new SeededRandomSource(id.id().hashCode());
            List<CharacterCard> picks = new ArrayList<>();
            List<String> offered = new ArrayList<>();
            List<CharacterCard> pool = new ArrayList<>(deckCharacters);
            for (int p = 0; p < 5; p++) {
                List<CharacterCard> offer = pick(pool, 3, random);
                pool.removeAll(offer);
                offer.forEach(c -> offered.add(c.id()));
                CharacterCard chosen = cpu.draftPick(new CpuDraftView(knowledge, 1, deckCharacters, deckMagic, offer,
                        picks, offered, List.of()), new SeededRandomSource(p));
                assertThat(offer).as(id.id()).contains(chosen);
                picks.add(chosen);
            }
            List<SourceDefinition> magic = cpu.selectMagic(new CpuMagicView(knowledge, 1, deckMagic, picks, List.of()),
                    new SeededRandomSource(9));
            assertThat(magic).hasSize(2).doesNotHaveDuplicates();
            assertThat(deckMagic).containsAll(magic);
            List<SourceDefinition> events = pick(ruleset.events(), 2, random);
            SourceDefinition chosen = cpu.chooseEvent(new CpuEventView(knowledge, randomState(3), events),
                    new SeededRandomSource(4));
            assertThat(events).contains(chosen);
        }
    }

    @Test
    void identicalPublicContextsGiveIdenticalDecisionsAcrossFreshInstances() {
        for (LadderStrategyId id : LadderStrategyId.all()) {
            CpuDuelView view = new CpuDuelView(knowledge, randomState(77), randomEvent(77));
            CpuCommitment a = new LadderCpu(id).commit(view, new SeededRandomSource(5));
            CpuCommitment b = new LadderCpu(id).commit(new CpuDuelView(PublicKnowledge.of(ruleset), randomState(77),
                    randomEvent(77)), new SeededRandomSource(5));
            assertThat(b).as(id.id()).isEqualTo(a);
        }
    }

    @Test
    void computationIsBoundedByCountsNotTime() {
        for (CpuDifficulty difficulty : CpuDifficulty.values()) {
            DuelEvaluator evaluator = new DuelEvaluator(knowledge);
            CpuDuelView view = new CpuDuelView(knowledge, randomState(1), randomEvent(1));
            LadderStrategyId id = new LadderStrategyId(difficulty, CpuPersonality.TACTICAL);
            PersonalityProfile profile = id.personality().profile();
            switch (difficulty) {
                case BEGINNER -> DuelPlanner.beginner(view, profile, new SeededRandomSource(1));
                case EASY -> DuelPlanner.easy(view, profile, evaluator, new SeededRandomSource(1));
                case NORMAL -> DuelPlanner.normal(view, profile, evaluator, Budget.STANDARD, new SeededRandomSource(1));
                case HARD -> DuelPlanner.hard(view, profile, evaluator, Budget.STANDARD, new SeededRandomSource(1));
                case EXPERT -> Lookahead.expert(view, profile, evaluator, Budget.STANDARD, new SeededRandomSource(1));
            }
            int actions = ActionSpace.legal(view).size();
            long bound = switch (difficulty) {
                case BEGINNER -> 0;
                case EASY -> actions * 2L;
                case NORMAL -> actions * (Budget.STANDARD.representatives() * 3L + 1);
                case HARD -> actions * (Budget.STANDARD.modelled() * 3L + 1);
                // Each modelled fighter in each stance, once plain and once per sampled magic card; the
                // event focus judges each modelled fighter in its three stances once.
                case EXPERT -> actions * (Budget.STANDARD.expertModelled() * 3L
                        * (1 + Budget.STANDARD.expertOpponentMagic()) + 1)
                        + (Budget.STANDARD.expertEventFocus() > 0 ? Budget.STANDARD.expertModelled() * 3L : 0)
                        + (long) Budget.STANDARD.shortlist() * Budget.STANDARD.worlds() * 5;
            };
            assertThat(evaluator.evaluations()).as(difficulty.id()).isLessThanOrEqualTo(bound);
        }
    }

    @Test
    void personalitiesShareTheDifficultyButDecideDifferently() {
        int differing = 0;
        for (long seed = 0; seed < 20; seed++) {
            CpuDuelView view = new CpuDuelView(knowledge, randomState(seed), randomEvent(seed));
            java.util.Set<CpuCommitment> seen = new java.util.HashSet<>();
            for (CpuPersonality personality : CpuPersonality.values()) {
                seen.add(new LadderCpu(new LadderStrategyId(CpuDifficulty.HARD, personality)).commit(view,
                        new SeededRandomSource(seed)));
            }
            if (seen.size() > 1) {
                differing++;
            }
        }
        assertThat(differing).isGreaterThan(5);
    }

    @Test
    void strategyIdsRoundTripAndUnknownIdsAreRefused() {
        assertThat(LadderStrategyId.all()).hasSize(30);
        for (LadderStrategyId id : LadderStrategyId.all()) {
            assertThat(LadderStrategyId.parse(id.id())).contains(id);
            assertThat(LadderCpu.forId(id.id()).orElseThrow().id()).isEqualTo(id.id());
        }
        assertThat(LadderCpu.forId("dev-basic-v3")).isEmpty();
        assertThat(LadderCpu.forId("cpu2-legendary-adaptive")).isEmpty();
        assertThat(LadderCpu.forId("cpu2-hard-")).isEmpty();
    }
}
