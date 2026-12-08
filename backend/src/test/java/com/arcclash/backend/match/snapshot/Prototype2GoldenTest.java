package com.arcclash.backend.match.snapshot;

import com.arcclash.backend.game.character.AbilityContext;
import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.character.DraftSystem;
import com.arcclash.backend.game.cpu.CpuDraftContext;
import com.arcclash.backend.game.cpu.CpuDuelContext;
import com.arcclash.backend.game.cpu.CpuDuelDecision;
import com.arcclash.backend.game.cpu.CpuEventContext;
import com.arcclash.backend.game.cpu.CpuMagicContext;
import com.arcclash.backend.game.cpu.RevealedAction;
import com.arcclash.backend.game.cpu.WeightedCpuStrategy;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.DuelChoice;
import com.arcclash.backend.game.duel.DuelEngine;
import com.arcclash.backend.game.duel.DuelResolution;
import com.arcclash.backend.game.duel.DuelSide;
import com.arcclash.backend.game.duel.DuelStep;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.EffectSource;
import com.arcclash.backend.game.effect.SourceType;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.event.EventRules;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.magic.MagicHand;
import com.arcclash.backend.game.magic.MagicSelection;
import com.arcclash.backend.game.match.DuelCommitment;
import com.arcclash.backend.game.match.GameMatch;
import com.arcclash.backend.game.match.MatchDuelCoordinator;
import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.ruleset.Ruleset;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.List;
import java.util.Random;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * {@code prototype-2} matches must keep their exact behaviour when resolution contract v3 is added
 * (expansion milestone E2). The committed files were captured from the contract-v2 implementation
 * on 2026-12-06 (base commit cd9d750), before any v3 code existed:
 * <ul>
 *     <li>{@code prototype2-resolution-hashes.txt}: the persisted resolution documents of 2,000
 *         seeded duels with every effect a {@code prototype-2} duel collects (event, both roster and
 *         battle-order synergies, abilities, magic) and recorded random stance outcomes. Duels 0–1499
 *         use the revised starter deck (random rosters, previous fighters, events, magic, stances,
 *         priority holder, engine seed); duels 1500–1999 use the abilities deck fixture with the
 *         ability fighter in alternating seats, so every v2 ability condition and printed effect
 *         kind appears.</li>
 *     <li>{@code prototype2-match-hashes.txt}: 300 complete CPU-versus-CPU Quick Duels
 *         ({@code weighted-v1} in both seats) through the real draft, magic selection, event rules,
 *         match and duel coordinator; one hash per match over its whole transcript.</li>
 * </ul>
 *
 * <p>Never regenerate these files: a mismatch means historical behaviour changed. To capture them
 * the one time they were written, the test ran with {@code -Darcclash.golden.capture=true}, which
 * writes to {@code target/golden-capture} and never into the test resources.
 */
class Prototype2GoldenTest {

    private static final int STARTER_DUELS = 1500;
    private static final int ABILITY_DUELS = 500;
    private static final int MATCHES = 300;

    private final GameSnapshotCodec codec = new GameSnapshotCodec();

    @Test
    void prototypeTwoDuelsResolveExactlyAsCaptured() throws Exception {
        List<String> actual = duelHashes();
        if (capture("prototype2-resolution-hashes.txt", actual)) {
            return;
        }
        List<String> expected = golden("prototype2-resolution-hashes.txt");
        assertThat(expected).hasSize(STARTER_DUELS + ABILITY_DUELS);
        for (int i = 0; i < expected.size(); i++) {
            assertThat(actual.get(i)).as("duel %d changed", i).isEqualTo(expected.get(i));
        }
    }

    @Test
    void prototypeTwoMatchesPlayExactlyAsCaptured() throws Exception {
        List<String> actual = new ArrayList<>();
        for (int i = 0; i < MATCHES; i++) {
            actual.add(sha256(matchTranscript(i)));
        }
        if (capture("prototype2-match-hashes.txt", actual)) {
            return;
        }
        List<String> expected = golden("prototype2-match-hashes.txt");
        assertThat(expected).hasSize(MATCHES);
        for (int i = 0; i < expected.size(); i++) {
            assertThat(actual.get(i)).as("match %d changed:%n%s", i, matchTranscript(i)).isEqualTo(expected.get(i));
        }
    }

    // ---------------------------------------------------------------- isolated duels

    /**
     * The captured duels are comprehensive: every v2 step kind, every source type, every effect
     * source of the ruleset and both decks, both tie-breaks and both random stance outcomes appear.
     */
    @Test
    void theCapturedDuelsCoverEveryPrototypeTwoRule() throws Exception {
        List<DuelResolution> resolutions = new ArrayList<>();
        duelHashes(resolutions);
        Set<String> steps = new HashSet<>();
        Set<String> sources = new HashSet<>();
        Set<String> sourceTypes = new HashSet<>();
        Set<String> tieBreaks = new HashSet<>();
        Set<Stance> randomOutcomes = new HashSet<>();
        for (DuelResolution resolution : resolutions) {
            tieBreaks.add(resolution.tieBreak().name());
            for (DuelStep step : resolution.steps()) {
                steps.add(step.getClass().getSimpleName());
                EffectSource source = switch (step) {
                    case DuelStep.StatModified s -> s.source();
                    case DuelStep.StatsSwapped s -> s.source();
                    case DuelStep.StanceChanged s -> s.source();
                    case DuelStep.CounterBonusCancelled s -> s.source();
                    case DuelStep.PowerModified s -> s.source();
                    case DuelStep.ProtectionGranted s -> s.source();
                    case DuelStep.EffectNegated s -> s.negated().source();
                    default -> null;
                };
                if (source != null) {
                    sources.add(source.id());
                    sourceTypes.add(source.type().name());
                }
                if (step instanceof DuelStep.StanceChanged changed && changed.random()) {
                    randomOutcomes.add(changed.to());
                }
            }
        }
        assertThat(steps).containsAll(java.util.Arrays.stream(DuelStep.class.getPermittedSubclasses())
                .map(Class::getSimpleName).toList());
        assertThat(sourceTypes).containsAll(java.util.Arrays.stream(SourceType.values()).map(Enum::name).toList());
        assertThat(tieBreaks).containsExactlyInAnyOrder("NONE", "FINAL_SPEED", "PRIORITY_MARKER");
        assertThat(randomOutcomes).containsExactlyInAnyOrder(Stance.values());
        Ruleset ruleset = Ruleset.PROTOTYPE_2;
        ruleset.events().stream().filter(event -> !event.getEffects().isEmpty())
                .forEach(event -> assertThat(sources).as("event").contains(event.getId()));
        ruleset.synergies().rosterSynergies().forEach(synergy -> assertThat(sources).as("roster").contains(synergy.id()));
        ruleset.synergies().battleOrderSynergies()
                .forEach(synergy -> assertThat(sources).as("battle order").contains(synergy.id()));
        Deck.revisedStarter().magic().forEach(card -> assertThat(sources).as("magic").contains(card.getId()));
    }

    private List<String> duelHashes() throws Exception {
        return duelHashes(new ArrayList<>());
    }

    private List<String> duelHashes(List<DuelResolution> resolutions) throws Exception {
        Ruleset ruleset = Ruleset.PROTOTYPE_2;
        Deck starter = Deck.revisedStarter();
        Deck abilities = codec.readDeck(resource("/snapshots/deck-v2-abilities.json"));
        CharacterDefinition abilityFighter = abilities.characters().stream()
                .filter(character -> !character.getAbilities().isEmpty()).findFirst().orElseThrow();
        DuelEngine engine = new DuelEngine(ruleset.duelRules());
        Random random = new Random(20261206L); // the generator's sequence; must stay java.util.Random
        List<String> hashes = new ArrayList<>();
        for (int i = 0; i < STARTER_DUELS + ABILITY_DUELS; i++) {
            boolean abilityCase = i >= STARTER_DUELS;
            Deck deck = abilityCase ? abilities : starter;
            List<CharacterDefinition> rosterOne = roster(deck, random);
            List<CharacterDefinition> rosterTwo = roster(deck, random);
            if (abilityCase) {
                List<CharacterDefinition> target = i % 2 == 0 ? rosterOne : rosterTwo;
                if (!target.contains(abilityFighter)) {
                    target.set(0, abilityFighter);
                }
                Collections.swap(target, 0, target.indexOf(abilityFighter));
            }
            CharacterDefinition one = abilityCase && i % 2 == 0 ? rosterOne.get(0) : rosterOne.get(random.nextInt(5));
            CharacterDefinition two = abilityCase && i % 2 == 1 ? rosterTwo.get(0) : rosterTwo.get(random.nextInt(5));
            CharacterDefinition previousOne = previous(rosterOne, one, random);
            CharacterDefinition previousTwo = previous(rosterTwo, two, random);
            Stance stanceOne = Stance.values()[random.nextInt(3)];
            Stance stanceTwo = Stance.values()[random.nextInt(3)];
            BattlefieldEventDefinition event = ruleset.events().get(random.nextInt(ruleset.events().size()));
            int magicOne = random.nextInt(deck.magic().size() + 1) - 1;
            int magicTwo = random.nextInt(deck.magic().size() + 1) - 1;
            PlayerSide priority = random.nextBoolean() ? PlayerSide.PLAYER_ONE : PlayerSide.PLAYER_TWO;
            long engineSeed = random.nextLong();
            MagicCardDefinition cardOne = magicOne < 0 ? null : deck.magic().get(magicOne);
            MagicCardDefinition cardTwo = magicTwo < 0 ? null : deck.magic().get(magicTwo);

            // Collected exactly as MatchDuelCoordinator collects them.
            List<DuelEffect> effects = new ArrayList<>(event.effectsFor(one, two));
            effects.addAll(passive(ruleset, PlayerSide.PLAYER_ONE, rosterOne, one, previousOne, stanceOne, two, event));
            effects.addAll(passive(ruleset, PlayerSide.PLAYER_TWO, rosterTwo, two, previousTwo, stanceTwo, one, event));
            if (cardOne != null) {
                effects.addAll(cardOne.effectsFor(PlayerSide.PLAYER_ONE));
            }
            if (cardTwo != null) {
                effects.addAll(cardTwo.effectsFor(PlayerSide.PLAYER_TWO));
            }
            DuelResolution resolution = engine.resolve(new DuelSide(one, stanceOne), new DuelSide(two, stanceTwo),
                    effects, priority, new SeededRandomSource(engineSeed));
            resolutions.add(resolution);
            hashes.add(sha256(codec.writeResolution(ruleset, event.getId(), resolution,
                    cardOne == null ? null : cardOne.getId(), cardTwo == null ? null : cardTwo.getId())));
        }
        return hashes;
    }

    private static List<CharacterDefinition> roster(Deck deck, Random random) {
        List<CharacterDefinition> shuffled = new ArrayList<>(deck.characters());
        Collections.shuffle(shuffled, random);
        return new ArrayList<>(shuffled.subList(0, 5));
    }

    /** Duel 1 of a set (no previous fighter) one time in four; otherwise another drafted fighter. */
    private static CharacterDefinition previous(List<CharacterDefinition> roster, CharacterDefinition fighter,
                                                Random random) {
        if (random.nextInt(4) == 0) {
            return null;
        }
        List<CharacterDefinition> others = roster.stream().filter(character -> character != fighter).toList();
        return others.get(random.nextInt(others.size()));
    }

    private static List<DuelEffect> passive(Ruleset ruleset, PlayerSide side, List<CharacterDefinition> roster,
                                            CharacterDefinition fighter, CharacterDefinition previous, Stance stance,
                                            CharacterDefinition opponent, BattlefieldEventDefinition event) {
        List<DuelEffect> effects = new ArrayList<>(ruleset.synergies().effectsFor(side, roster, fighter, previous));
        AbilityContext context = new AbilityContext(stance, event.getId(), opponent);
        fighter.getAbilities().forEach(ability -> effects.addAll(ability.effectsFor(side, context)));
        return effects;
    }

    // ---------------------------------------------------------------- complete matches

    /** One complete Quick Duel, sequenced like the server's match progression; the transcript is its text. */
    private String matchTranscript(int index) {
        Ruleset ruleset = Ruleset.PROTOTYPE_2;
        Deck deck = Deck.revisedStarter();
        long base = 7_000_000L + index * 1_000L;
        EventRules eventRules = ruleset.eventRules();
        SeededRandomSource events = new SeededRandomSource(base + 1);
        SeededRandomSource engineRandom = new SeededRandomSource(base + 2);
        GameMatch match = new GameMatch(MatchMode.QUICK_DUEL, new SeededRandomSource(base + 3));
        Seat one = new Seat(PlayerSide.PLAYER_ONE, deck, base + 4, base + 5);
        Seat two = new Seat(PlayerSide.PLAYER_TWO, deck, base + 6, base + 7);
        StringBuilder transcript = new StringBuilder();
        transcript.append("holder=").append(match.getCurrentSet().getPriorityHolder()).append('\n');
        for (Seat seat : List.of(one, two)) {
            seat.draftAndSelect(transcript);
        }
        MatchDuelCoordinator coordinator = new MatchDuelCoordinator();
        BattlefieldEventDefinition event = eventRules.firstEvent(events);
        while (true) {
            int winsOne = match.getCurrentSet().getPlayerOneWins();
            int winsTwo = match.getCurrentSet().getPlayerTwoWins();
            CpuDuelDecision decisionOne = one.decide(ruleset, event, two.revealed, winsOne, winsTwo);
            CpuDuelDecision decisionTwo = two.decide(ruleset, event, one.revealed, winsTwo, winsOne);
            DuelResolution resolution = coordinator.playDuel(match, ruleset, engineRandom, one.commitment(decisionOne),
                    two.commitment(decisionTwo), event);
            transcript.append(codec.writeResolution(ruleset, event.getId(), resolution, decisionOne.magicId(),
                    decisionTwo.magicId())).append('\n');
            one.revealed.add(new RevealedAction(decisionOne.fighter(), decisionOne.stance(), decisionOne.magicId()));
            two.revealed.add(new RevealedAction(decisionTwo.fighter(), decisionTwo.stance(), decisionTwo.magicId()));
            if (match.isFinished()) {
                break;
            }
            PlayerSide loser = resolution.loser();
            Seat chooser = loser == PlayerSide.PLAYER_ONE ? one : two;
            Seat other = loser == PlayerSide.PLAYER_ONE ? two : one;
            List<BattlefieldEventDefinition> options = eventRules.offerAfterDuel(event.getId(), events);
            BattlefieldEventDefinition chosen = chooser.chooseEvent(ruleset, options, deck, other.revealed);
            event = eventRules.choose(options.stream().map(BattlefieldEventDefinition::getId).toList(), chosen.getId());
            transcript.append("offer=").append(options.stream().map(BattlefieldEventDefinition::getId).toList())
                    .append(" chosen=").append(event.getId()).append(" by=").append(loser).append('\n');
        }
        transcript.append("winner=").append(match.getWinner()).append('\n');
        return transcript.toString();
    }

    /** One CPU seat's private state; decision contexts use only its own state and public information. */
    private static final class Seat {
        private final PlayerSide side;
        private final Deck deck;
        private final WeightedCpuStrategy cpu;
        private final SeededRandomSource draftRandom;
        private final CharacterRoster roster = new CharacterRoster();
        private final List<RevealedAction> revealed = new ArrayList<>();
        private MagicHand hand;

        Seat(PlayerSide side, Deck deck, long decisionSeed, long draftSeed) {
            this.side = side;
            this.deck = deck;
            this.cpu = new WeightedCpuStrategy(new SeededRandomSource(decisionSeed));
            this.draftRandom = new SeededRandomSource(draftSeed);
        }

        void draftAndSelect(StringBuilder transcript) {
            DraftSystem draft = new DraftSystem(deck.characters(), roster, draftRandom);
            for (int pick = 1; pick <= DraftSystem.PICKS_PER_SET; pick++) {
                List<CharacterDefinition> offer = draft.draft();
                String chosen = cpu.chooseDraftPick(new CpuDraftContext(offer, roster.getCharacters())).getId();
                draft.choice(chosen);
                transcript.append(side).append(" offer=").append(offer.stream().map(CharacterDefinition::getId).toList())
                        .append(" pick=").append(chosen).append('\n');
            }
            List<MagicCardDefinition> magic = cpu.chooseMagic(new CpuMagicContext(deck.magic(), roster.getCharacters()));
            hand = new MagicSelection(deck.magic()).select(magic.stream().map(MagicCardDefinition::getId).toList());
            transcript.append(side).append(" magic=").append(magic.stream().map(MagicCardDefinition::getId).toList())
                    .append('\n');
        }

        CpuDuelDecision decide(Ruleset ruleset, BattlefieldEventDefinition event, List<RevealedAction> opponentRevealed,
                               int ownWins, int opponentWins) {
            List<MagicCardDefinition> availableMagic = hand.getMagicCards().stream()
                    .filter(card -> !hand.getPlayedMagicIds().contains(card.getId())).toList();
            return cpu.chooseDuel(new CpuDuelContext(side, ruleset.duelRules(), ruleset.synergies(), event,
                    roster.getCharacters(), available(), roster.lastPlayed().orElse(null), availableMagic,
                    opponentRevealed, ownWins, opponentWins));
        }

        BattlefieldEventDefinition chooseEvent(Ruleset ruleset, List<BattlefieldEventDefinition> options,
                                               Deck opponentPublicDeck, List<RevealedAction> opponentRevealed) {
            Set<String> seen = new HashSet<>();
            opponentRevealed.forEach(action -> seen.add(action.fighter().getId()));
            List<CharacterDefinition> candidates = opponentPublicDeck.characters().stream()
                    .filter(character -> !seen.contains(character.getId())).toList();
            return cpu.chooseEvent(new CpuEventContext(side, ruleset.duelRules(), options, available(), candidates));
        }

        DuelCommitment commitment(CpuDuelDecision decision) {
            return new DuelCommitment(roster, hand, new DuelChoice(decision.fighter().getId(), decision.stance()),
                    decision.magicId());
        }

        private List<CharacterDefinition> available() {
            return roster.getCharacters().stream()
                    .filter(character -> !roster.getPlayedCharacterIds().contains(character.getId())).toList();
        }
    }

    // ---------------------------------------------------------------- files

    /** In capture mode, writes the values to {@code target/golden-capture} and skips the comparison. */
    private static boolean capture(String name, List<String> values) throws IOException {
        if (!Boolean.getBoolean("arcclash.golden.capture")) {
            return false;
        }
        Path directory = Path.of("target", "golden-capture");
        Files.createDirectories(directory);
        Files.writeString(directory.resolve(name), String.join("\n", values) + "\n", StandardCharsets.UTF_8);
        return true;
    }

    private static List<String> golden(String name) throws IOException {
        return resource("/golden/" + name).lines().toList();
    }

    private static String resource(String path) throws IOException {
        try (InputStream in = Prototype2GoldenTest.class.getResourceAsStream(path)) {
            if (in == null) {
                throw new IOException("missing test resource " + path);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private static String sha256(String text) throws NoSuchAlgorithmException {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(text.getBytes(StandardCharsets.UTF_8)));
    }
}
