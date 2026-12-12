package com.arcclash.backend.ruleset.development;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.rules.RuleViolation;
import com.arcclash.backend.game.v3.content.RulesText;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.DuelSetupV3;
import com.arcclash.backend.game.v3.engine.ResolutionV3;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.engine.StepV3;
import com.arcclash.backend.game.v3.match.QuickDuelRulesV3;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.synergy.SynergyEngine;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The interactions the Wave 4 brief singles out (owner, 2026-12-12), on the real complete pack:
 * suppression and immunity, protection and redirection, amplification, multiplication and conversion,
 * counter reversal, random determinism, event cancellation, magic consumption, stacking and the
 * event offer with 36 events. Each test resolves duels with the real {@link DuelEngineV3} and the real
 * synergies. Storm Captain (8/6/6) and Iron Guard (5/10/4) are used where an inactive ability keeps
 * the numbers plain: both abilities need three fighters of their faction, and these rosters have one.
 */
class Wave4InteractionTest {

    private static final List<String> MIXED = List.of("Samurai", "Demon", "Undead", "Beast");

    private static SideSetup plain(String id, Stance stance, String magic) {
        return plain(id, stance, magic, List.of());
    }

    private static SideSetup plain(String id, Stance stance, String magic, List<HistoryEntry> history) {
        var fighter = Wave4PackTest.WAVE.character(id).orElseThrow();
        List<String> roster = new ArrayList<>(MIXED);
        roster.addFirst(fighter.faction());
        return side(id, stance, magic, roster, history);
    }

    private static SideSetup side(String id, Stance stance, String magic, List<String> roster,
                                  List<HistoryEntry> history) {
        SourceDefinition card = magic == null ? null : Wave4PackTest.WAVE.magicCard(magic).orElseThrow();
        int wins = (int) history.stream().filter(h -> h.result() == DuelResult.WON).count();
        return SynergyEngine.withSynergies(Wave4PackTest.CATALOG, new SideSetup(
                Wave4PackTest.WAVE.character(id).orElseThrow(), stance, card, List.of(), roster, history, wins));
    }

    private static ResolutionV3 duel(String event, SideSetup one, SideSetup two) {
        return duel(event, one, two, 7);
    }

    private static ResolutionV3 duel(String event, SideSetup one, SideSetup two, long seed) {
        int duelNumber = one.history().size() + 1;
        return new DuelEngineV3().resolve(new DuelSetupV3(4, Wave4PackTest.WAVE.event(event).orElseThrow(), one,
                two, duelNumber, PlayerSide.PLAYER_ONE), new SeededRandomSource(seed));
    }

    private static long count(ResolutionV3 r, Class<? extends StepV3> type) {
        return r.steps().stream().filter(type::isInstance).count();
    }

    private static boolean suppressed(ResolutionV3 r, String id) {
        return r.steps().stream().anyMatch(s -> s instanceof StepV3.SourceSuppressed x && x.target().id().equals(id));
    }

    // ------------------------------------------------------------ suppression, immunity and consumption

    @Test
    void silentSanctumRefusesMagicAtSubmissionEvenForSkyTyrantBecauseItsSuppressionStillActs() {
        SourceDefinition sanctum = Wave4PackTest.WAVE.event("silent-sanctum").orElseThrow();
        SourceDefinition flameBlade = Wave4PackTest.WAVE.magicCard("flame-blade").orElseThrow();
        var tyrant = Wave4PackTest.WAVE.character("dragon_sky_tyrant").orElseThrow();
        assertThat(QuickDuelRulesV3.magicRefusal(sanctum, flameBlade, tyrant, Stance.ATTACK))
                .contains(RuleViolation.MAGIC_SUPPRESSED_BY_EVENT);
        // Rule 3 of 7.4: all suppressions happen at once, so Sky Tyrant suppressing the event does not
        // stop the event's own suppression of magic. The refusal is therefore certain, as Q-25 requires.
        ResolutionV3 r = duel("silent-sanctum", plain("dragon_sky_tyrant", Stance.ATTACK, "flame-blade"),
                plain("knight_iron_guard", Stance.DEFENSE, "armor-shatter"));
        assertThat(suppressed(r, "silent-sanctum")).isTrue();
        assertThat(suppressed(r, "flame-blade")).isTrue();
        assertThat(suppressed(r, "armor-shatter")).as("symmetric").isTrue();
        assertThat(r.steps()).filteredOn(StepV3.SuppressedMagicConsumed.class::isInstance).hasSize(2);
        assertThat(r.playerOne().finalStats().getAttack()).as("Sky Tyrant's own ATK +2 only").isEqualTo(8 + 2);
    }

    @Test
    void nullFieldSuppressesBothAbilitiesAndAwakeningThenAmplifiesNothing() {
        ResolutionV3 r = duel("null-field", plain("dragon_sky_tyrant", Stance.ATTACK, "awakening"),
                plain("celestial_halo_guard", Stance.DEFENSE, "silencing-seal"));
        assertThat(suppressed(r, "dragon_sky_tyrant")).isTrue();
        assertThat(suppressed(r, "celestial_halo_guard")).isTrue();
        assertThat(count(r, StepV3.SourceAmplified.class)).isZero();
        assertThat(count(r, StepV3.ProtectionGranted.class)).isZero();
        assertThat(r.playerOne().finalStats().getAttack()).isEqualTo(8);
        // Silencing Seal and Null Field hit Sky Tyrant together: suppressed once, both named.
        assertThat(r.steps()).filteredOn(s -> s instanceof StepV3.SourceSuppressed x
                && x.target().id().equals("dragon_sky_tyrant")).singleElement()
                .satisfies(s -> assertThat(((StepV3.SourceSuppressed) s).by()).hasSize(2));
    }

    @Test
    void awakeningAmplifiesTheOwnAbilityAndSilencingSealCancelsIt() {
        ResolutionV3 amplified = duel("blood-moon", plain("dragon_sky_tyrant", Stance.ATTACK, "awakening"),
                plain("knight_iron_guard", Stance.DEFENSE, null));
        assertThat(amplified.steps()).anyMatch(s -> s instanceof StepV3.SourceAmplified a
                && a.target().id().equals("dragon_sky_tyrant") && a.by().id().equals("awakening"));
        // Sky Tyrant also cancels Blood Moon for the duel, so only its amplified ATK +2 (+3) counts.
        assertThat(amplified.playerOne().finalStats().getAttack()).as("8 + (2 + 3), the event cancelled")
                .isEqualTo(8 + 5);
        ResolutionV3 sealed = duel("blood-moon", plain("dragon_sky_tyrant", Stance.ATTACK, "awakening"),
                plain("knight_iron_guard", Stance.DEFENSE, "silencing-seal"));
        assertThat(suppressed(sealed, "dragon_sky_tyrant")).isTrue();
        assertThat(count(sealed, StepV3.SourceAmplified.class)).isZero();
        // Rule 3 of 7.4: suppressions act at the same moment, so the suppressed Sky Tyrant still cancels
        // Blood Moon; the seal removes only its ATK +2 (and the amplification).
        assertThat(suppressed(sealed, "blood-moon")).isTrue();
        assertThat(sealed.playerOne().finalStats().getAttack()).isEqualTo(8);
    }

    @Test
    void severedBondsSuppressesEverySynergyAndBattleHymnAmplifiesNothing() {
        List<String> knights = List.of("Knight", "Knight", "Knight", "Knight", "Knight");
        ResolutionV3 bonded = duel("blood-moon", side("knight_iron_guard", Stance.DEFENSE, "battle-hymn", knights,
                List.of()), plain("pirate_storm_captain", Stance.ATTACK, null));
        assertThat(count(bonded, StepV3.SourceAmplified.class)).as("Battle Hymn amplifies the Knight tier")
                .isPositive();
        ResolutionV3 severed = duel("severed-bonds", side("knight_iron_guard", Stance.DEFENSE, "battle-hymn", knights,
                List.of()), plain("pirate_storm_captain", Stance.ATTACK, null));
        assertThat(count(severed, StepV3.SourceAmplified.class)).isZero();
        assertThat(severed.steps()).filteredOn(s -> s instanceof StepV3.SourceSuppressed x
                && x.target().kind() == com.arcclash.backend.game.v3.model.SourceKind.ROSTER_SYNERGY).isNotEmpty();
    }

    // ------------------------------------------------------------ event suppression and cancellation

    @Test
    void eyeOfCalmRemovesTheEventForItsFighterOnlyAndKeepsDuelWideRules() {
        ResolutionV3 meteors = duel("meteor-shower", plain("pirate_storm_captain", Stance.ATTACK, "eye-of-calm"),
                plain("knight_iron_guard", Stance.DEFENSE, null));
        assertThat(meteors.steps()).anyMatch(s -> s instanceof StepV3.EventEffectsRemoved e
                && e.side() == PlayerSide.PLAYER_ONE && e.by().id().equals("eye-of-calm"));
        assertThat(meteors.playerOne().finalStats()).satisfies(s -> {
            assertThat(s.getAttack()).isEqualTo(8);
            assertThat(s.getDefense()).isEqualTo(6 + 1);
            assertThat(s.getSpeed()).isEqualTo(6);
        });
        var two = meteors.playerTwo().finalStats();
        assertThat(two.getAttack() + two.getDefense() + two.getSpeed()).as("the opponent still takes -3")
                .isEqualTo(5 + 10 + 4 - 3);

        // Inverted Realm: the reversal is a duel-wide rule and stays for both fighters (7.4, OWN_FIGHTER).
        ResolutionV3 inverted = duel("inverted-realm", plain("pirate_storm_captain", Stance.ATTACK, "eye-of-calm"),
                plain("knight_iron_guard", Stance.DEFENSE, null));
        assertThat(inverted.counterCycleReversed()).isTrue();
        assertThat(inverted.playerOne().countered()).as("Attack beats Defense when reversed").isTrue();
    }

    @Test
    void skyTyrantCancelsAnEventForTheWholeDuelIncludingTheReversal() {
        ResolutionV3 r = duel("inverted-realm", plain("dragon_sky_tyrant", Stance.ATTACK, null),
                plain("knight_iron_guard", Stance.DEFENSE, null));
        assertThat(suppressed(r, "inverted-realm")).isTrue();
        assertThat(r.counterCycleReversed()).isFalse();
        assertThat(r.playerTwo().countered()).as("the normal cycle: Defense beats Attack").isTrue();
    }

    // ------------------------------------------------------------ protection and redirection

    @Test
    void reboundTurnsAPowerCurseAndProtectionComesFirst() {
        ResolutionV3 r = duel("blood-moon", plain("pirate_storm_captain", Stance.ATTACK, "rebound"),
                plain("knight_iron_guard", Stance.DEFENSE, "hex-of-weakness"));
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.EffectRedirected x
                && x.source().id().equals("hex-of-weakness") && x.to() == PlayerSide.PLAYER_TWO);
        assertThat(r.playerOne().directPowerModifier()).isZero();
        assertThat(r.playerTwo().directPowerModifier()).isEqualTo(-3);

        // Sacred Ground shields every fighter: the shield negates the curse before Rebound can turn it.
        ResolutionV3 sacred = duel("sacred-ground", plain("pirate_storm_captain", Stance.ATTACK, "rebound"),
                plain("knight_iron_guard", Stance.DEFENSE, "hex-of-weakness"));
        assertThat(sacred.steps()).anyMatch(s -> s instanceof StepV3.EffectNegated n
                && n.source().id().equals("hex-of-weakness") && n.protection().id().equals("sacred-ground"));
        assertThat(count(sacred, StepV3.EffectRedirected.class)).isZero();
        assertThat(sacred.playerTwo().directPowerModifier()).isZero();
    }

    @Test
    void heavensGateShieldsCelestialFightersOnly() {
        ResolutionV3 celestial = duel("heavens-gate", plain("celestial_dawn_acolyte", Stance.DEFENSE, null),
                plain("knight_iron_guard", Stance.ATTACK, "armor-shatter"));
        assertThat(celestial.steps()).anyMatch(s -> s instanceof StepV3.EffectNegated n
                && n.protection().id().equals("heavens-gate"));
        ResolutionV3 knight = duel("heavens-gate", plain("knight_iron_guard", Stance.DEFENSE, null),
                plain("celestial_dawn_acolyte", Stance.ATTACK, "armor-shatter"));
        assertThat(count(knight, StepV3.EffectNegated.class)).isZero();
        assertThat(knight.playerOne().finalStats().getDefense()).isEqualTo(10 - 3);
    }

    @Test
    void provokeIsBlockedByAStanceLock() {
        ResolutionV3 forced = duel("blood-moon", plain("pirate_storm_captain", Stance.DEFENSE, "provoke"),
                plain("knight_iron_guard", Stance.SPEED, null));
        assertThat(forced.playerTwo().finalStance()).isEqualTo(Stance.ATTACK);
        assertThat(forced.playerOne().countered()).as("Defense beats the forced Attack").isTrue();
        ResolutionV3 locked = duel("blood-moon", plain("pirate_storm_captain", Stance.DEFENSE, "provoke"),
                plain("knight_stone_wall", Stance.SPEED, null));
        assertThat(locked.steps()).anyMatch(StepV3.StanceChangeBlocked.class::isInstance);
        assertThat(locked.playerTwo().finalStance()).isEqualTo(Stance.SPEED);
    }

    // ------------------------------------------------------------ multiplication, conversion, theft

    @Test
    void titansForgeDoublesAfterTheAdditionsAndBeforeStealingInTheFixedPhaseOrder() {
        // Specification 7.2: additions (R5), then single-fighter transformations in source order (the
        // event before magic), then cross-fighter ones (steal, equalize).
        ResolutionV3 conversion = duel("titans-forge", plain("knight_iron_guard", Stance.ATTACK, "reckless-charge"),
                plain("pirate_storm_captain", Stance.DEFENSE, null));
        assertThat(conversion.playerOne().finalStats().getAttack()).as("5 x 2, then DEF 10 moved to ATK").isEqualTo(20);
        assertThat(conversion.playerOne().finalStats().getDefense()).isZero();
        assertThat(conversion.playerTwo().finalStats().getAttack()).isEqualTo(16);

        ResolutionV3 stealing = duel("titans-forge", plain("knight_iron_guard", Stance.ATTACK, "siphon"),
                plain("pirate_storm_captain", Stance.DEFENSE, null));
        assertThat(stealing.playerOne().finalStats().getAttack()).as("5 x 2 + 2").isEqualTo(12);
        assertThat(stealing.playerTwo().finalStats().getAttack()).as("8 x 2 - 2").isEqualTo(14);
        assertThat(stealing.playerOne().finalStats().getDefense()).as("Siphon's cost is not doubled").isEqualTo(9);

        // Amplification raises an addition, which is then doubled: Storm Captain with three Pirates
        // has ATK +2 (amplified to +5 by Awakening); the Pirate tier adds its own amount.
        SideSetup captain = side("pirate_storm_captain", Stance.ATTACK, "awakening",
                List.of("Pirate", "Pirate", "Pirate", "Knight", "Mage"), List.of());
        ResolutionV3 amplified = duel("titans-forge", captain, plain("knight_iron_guard", Stance.DEFENSE, null));
        assertThat(amplified.steps()).anyMatch(st -> st instanceof StepV3.SourceAmplified a
                && a.target().id().equals("pirate_storm_captain") && a.amount() == 3);
        StepV3.StatMultiplied doubled = amplified.steps().stream()
                .filter(st -> st instanceof StepV3.StatMultiplied m && m.side() == PlayerSide.PLAYER_ONE)
                .map(StepV3.StatMultiplied.class::cast).findFirst().orElseThrow();
        assertThat(doubled.source().id()).isEqualTo("titans-forge");
        assertThat(doubled.before()).as("every addition, the amplified +5 included, comes first")
                .isEqualTo(amplified.playerOne().finalStats().getAttack() / 2);
        assertThat(doubled.before()).isGreaterThanOrEqualTo(8 + 5);
        assertThat(amplified.playerOne().finalStats().getAttack()).isEqualTo(doubled.after())
                .isEqualTo(doubled.before() * 2);
    }

    @Test
    void aConstructedSamuraiCounterStackUnderFatefulClashReachesSixteen() {
        // A constructed case, not a proven maximum: every positive counter-bonus source a Samurai can
        // combine. Base 4, Fateful Clash +4, Blossom Duelist +2, War Horn +2, Samurai tier III +2 (five
        // Samurai) and the Thousand Cuts chain +2 (after two Samurai; it replaces the Samurai pair).
        List<HistoryEntry> twoSamurai = List.of(new HistoryEntry("Samurai", Stance.ATTACK, DuelResult.WON),
                new HistoryEntry("Samurai", Stance.ATTACK, DuelResult.LOST));
        SideSetup duelist = side("samurai_blossom_duelist", Stance.SPEED, "war-horn",
                List.of("Samurai", "Samurai", "Samurai", "Samurai", "Samurai"), twoSamurai);
        ResolutionV3 r = duel("fateful-clash", duelist, plain("knight_iron_guard", Stance.DEFENSE, null, twoSamurai));
        assertThat(r.playerOne().countered()).isTrue();
        assertThat(r.playerOne().counterBonus()).isEqualTo(4 + 4 + 2 + 2 + 2 + 2);
        assertThat(r.steps()).filteredOn(st -> st instanceof StepV3.CounterBonusChanged c && c.side() == PlayerSide.PLAYER_ONE)
                .extracting(st -> ((StepV3.CounterBonusChanged) st).source().id())
                .containsExactlyInAnyOrder("fateful-clash", "samurai_blossom_duelist", "war-horn", "samurai-dojo-iii",
                        "thousand-cuts");
    }

    @Test
    void aConstructedTitansForgeStackReachesDuelPower105() {
        // The highest Duel Power a constructed search found (every character with a five-of-its-faction
        // roster, two earlier own-faction duels and every legal magic card, against a countered Iron
        // Guard): an observation, not a proven maximum. Sabertooth with Pack Call reaches ATK 22, which
        // Titan's Forge doubles to 44 and Attack stance counts twice. Without Titan's Forge the same
        // search found 78 (Woolly Mammoth under Blood Moon).
        List<HistoryEntry> twoBeasts = List.of(new HistoryEntry("Beast", Stance.ATTACK, DuelResult.WON),
                new HistoryEntry("Beast", Stance.ATTACK, DuelResult.WON));
        SideSetup sabertooth = side("beast_sabertooth", Stance.ATTACK, "beast-pack-call",
                List.of("Beast", "Beast", "Beast", "Beast", "Beast"), twoBeasts);
        List<HistoryEntry> lost = List.of(new HistoryEntry("Knight", Stance.ATTACK, DuelResult.LOST),
                new HistoryEntry("Samurai", Stance.ATTACK, DuelResult.LOST));
        ResolutionV3 r = duel("titans-forge", sabertooth, side("knight_iron_guard", Stance.SPEED, null,
                List.of("Knight", "Samurai", "Demon", "Undead", "Beast"), lost), 1);
        assertThat(r.playerOne().finalStats().getAttack()).isEqualTo(44);
        assertThat(r.playerOne().power()).isEqualTo(105);
    }

    @Test
    void aStatIsMultipliedOnceEvenWithBerserkerDraughtUnderTitansForge() {
        ResolutionV3 r = duel("titans-forge", plain("pirate_storm_captain", Stance.ATTACK, "berserker-draught"),
                plain("knight_iron_guard", Stance.DEFENSE, null));
        assertThat(r.steps()).filteredOn(s -> s instanceof StepV3.StatMultiplied m && m.side() == PlayerSide.PLAYER_ONE)
                .hasSize(1);
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.EffectWithoutEffect w && w.side() == PlayerSide.PLAYER_ONE);
        assertThat(r.playerTwo().finalStats().getAttack()).isEqualTo(10);
    }

    @Test
    void recklessChargeUnderQuicksandConvertsInTheFixedOrder() {
        ResolutionV3 r = duel("quicksand", plain("knight_iron_guard", Stance.ATTACK, "reckless-charge"),
                plain("pirate_storm_captain", Stance.DEFENSE, null));
        assertThat(r.steps()).filteredOn(s -> s instanceof StepV3.StatConverted c && c.side() == PlayerSide.PLAYER_ONE)
                .hasSize(2);
        var stats = r.playerOne().finalStats();
        assertThat(stats.getAttack() + stats.getDefense() + stats.getSpeed()).as("conversions keep the total")
                .isEqualTo(5 + 10 + 4);
        ResolutionV3 again = duel("quicksand", plain("knight_iron_guard", Stance.ATTACK, "reckless-charge"),
                plain("pirate_storm_captain", Stance.DEFENSE, null));
        assertThat(again.steps()).isEqualTo(r.steps());
    }

    @Test
    void siphonAndEqualFootingMoveTheExpectedValues() {
        ResolutionV3 siphon = duel("heavy-fog", plain("knight_iron_guard", Stance.DEFENSE, "siphon"),
                plain("pirate_storm_captain", Stance.ATTACK, null));
        assertThat(siphon.playerOne().finalStats().getAttack()).isEqualTo(5 + 2);
        assertThat(siphon.playerTwo().finalStats().getAttack()).isEqualTo(8 - 2);
        assertThat(siphon.playerOne().finalStats().getDefense()).as("Siphon's cost (I1)").isEqualTo(10 - 1);
        ResolutionV3 equal = duel("heavy-fog", plain("pirate_storm_captain", Stance.ATTACK, "equal-footing"),
                plain("knight_iron_guard", Stance.DEFENSE, null));
        assertThat(equal.playerTwo().finalStats().getDefense()).isEqualTo(6);
        assertThat(equal.playerOne().finalStats().getDefense()).isEqualTo(6);
    }

    // ------------------------------------------------------------ counters

    @Test
    void fatefulClashAndWarHornStackOnACounter() {
        ResolutionV3 r = duel("fateful-clash", plain("knight_iron_guard", Stance.DEFENSE, "war-horn"),
                plain("pirate_storm_captain", Stance.ATTACK, null));
        assertThat(r.playerOne().countered()).isTrue();
        assertThat(r.playerOne().counterBonus()).as("4 + Fateful Clash 4 + War Horn 2").isEqualTo(10);
        ResolutionV3 even = duel("even-ground", plain("knight_iron_guard", Stance.DEFENSE, "war-horn"),
                plain("pirate_storm_captain", Stance.ATTACK, null));
        assertThat(even.playerOne().countered()).isTrue();
        assertThat(even.playerOne().counterBonusCancelled()).isTrue();
        assertThat(even.playerOne().counterBonus()).as("a cancelled counter bonus is zero, War Horn included")
                .isZero();
    }

    // ------------------------------------------------------------ random events

    @Test
    void randomEventOutcomesAreDrawnPerFighterRecordedAndReproducible() {
        for (String event : List.of("wild-surge", "dimensional-rift", "meteor-shower", "gamblers-moon")) {
            int outcomes = Wave4PackTest.randomOutcomes(Wave4PackTest.WAVE.event(event).orElseThrow());
            Set<Integer> seen = new HashSet<>();
            for (long seed = 1; seed <= 40; seed++) {
                ResolutionV3 r = duel(event, plain("pirate_storm_captain", Stance.ATTACK, null),
                        plain("knight_iron_guard", Stance.DEFENSE, null), seed);
                List<StepV3.RandomOutcome> draws = r.steps().stream().filter(StepV3.RandomOutcome.class::isInstance)
                        .map(StepV3.RandomOutcome.class::cast).toList();
                assertThat(draws).as(event + " draws once per fighter").hasSize(2);
                assertThat(draws).extracting(StepV3.RandomOutcome::side)
                        .containsExactlyInAnyOrder(PlayerSide.PLAYER_ONE, PlayerSide.PLAYER_TWO);
                assertThat(draws).allMatch(d -> d.bound() == outcomes && d.source().id().equals(event));
                draws.forEach(d -> seen.add(d.value()));
                ResolutionV3 replay = duel(event, plain("pirate_storm_captain", Stance.ATTACK, null),
                        plain("knight_iron_guard", Stance.DEFENSE, null), seed);
                assertThat(replay.steps()).as("the same seed resolves identically").isEqualTo(r.steps());
            }
            assertThat(seen).as(event + " reaches every outcome").hasSize(outcomes);
            assertThat(RulesText.of(Wave4PackTest.WAVE.event(event).orElseThrow()))
                    .contains("(each 1 in " + outcomes + ")");
        }
    }

    @Test
    void eyeOfCalmMeansNoDrawCountsForItsFighter() {
        for (long seed = 1; seed <= 20; seed++) {
            ResolutionV3 r = duel("gamblers-moon", plain("pirate_storm_captain", Stance.ATTACK, "eye-of-calm"),
                    plain("knight_iron_guard", Stance.DEFENSE, null), seed);
            assertThat(r.playerOne().directPowerModifier()).isZero();
            assertThat(r.playerTwo().directPowerModifier()).isIn(4, -2);
        }
    }

    // ------------------------------------------------------------ comeback and deliberate losses

    @Test
    void secondWindAndUnderdogsArenaRewardOnlyTheSideThatIsBehind() {
        List<HistoryEntry> lost = List.of(new HistoryEntry("Knight", Stance.ATTACK, DuelResult.LOST));
        List<HistoryEntry> won = List.of(new HistoryEntry("Knight", Stance.ATTACK, DuelResult.WON));
        ResolutionV3 behind = duel("underdogs-arena", plain("pirate_storm_captain", Stance.ATTACK, "second-wind", lost),
                plain("knight_iron_guard", Stance.DEFENSE, null, won));
        assertThat(behind.playerOne().finalStats().getAttack()).as("8 + Second Wind 2 + Underdog 1").isEqualTo(11);
        assertThat(behind.playerOne().finalStats().getDefense()).as("6 + 2 + 1").isEqualTo(9);
        assertThat(behind.playerTwo().finalStats().getAttack()).as("the leader gets nothing").isEqualTo(5);
        ResolutionV3 level = duel("underdogs-arena", plain("pirate_storm_captain", Stance.ATTACK, "second-wind"),
                plain("knight_iron_guard", Stance.DEFENSE, null));
        assertThat(level.playerOne().finalStats().getAttack()).as("level score, no defeat: SPD +1 only").isEqualTo(8);
        assertThat(level.playerOne().finalStats().getSpeed()).isEqualTo(7);
    }

    // ------------------------------------------------------------ chains

    @Test
    void holyCrusadeReplacesLanceOfTheWyrmAndBattleHymnAmplifiesIt() {
        List<String> roster = List.of("Celestial", "Knight", "Dragon", "Dragon", "Samurai");
        List<HistoryEntry> history = List.of(new HistoryEntry("Celestial", Stance.ATTACK, DuelResult.WON),
                new HistoryEntry("Knight", Stance.DEFENSE, DuelResult.LOST));
        ResolutionV3 r = duel("blood-moon", side("dragon_scale_guard", Stance.DEFENSE, "battle-hymn", roster, history),
                plain("pirate_storm_captain", Stance.ATTACK, null, List.of(
                        new HistoryEntry("Pirate", Stance.ATTACK, DuelResult.LOST),
                        new HistoryEntry("Pirate", Stance.ATTACK, DuelResult.WON))));
        assertThat(Wave3PackTest.acted(r, "holy-crusade")).isTrue();
        assertThat(Wave3PackTest.acted(r, "lance-of-the-wyrm")).isFalse();
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.SourceAmplified a
                && a.target().id().equals("holy-crusade") && a.by().id().equals("battle-hymn"));
    }

    // ------------------------------------------------------------ the event offer with 36 events

    @Test
    void theOfferWithThirtySixEventsNeverRepeatsThePreviousEventAndReachesEveryEvent() {
        List<String> ids = Wave4PackTest.WAVE.events().stream().map(SourceDefinition::id).toList();
        SeededRandomSource random = new SeededRandomSource(20261212);
        Map<String, Integer> offered = new HashMap<>();
        Set<String> first = new HashSet<>();
        String previous = QuickDuelRulesV3.firstEvent(ids, random);
        for (int i = 0; i < 4000; i++) {
            first.add(QuickDuelRulesV3.firstEvent(ids, random));
            List<String> offer = QuickDuelRulesV3.eventOffer(ids, previous, random);
            assertThat(offer).hasSize(2).doesNotHaveDuplicates().doesNotContain(previous);
            offer.forEach(id -> offered.merge(id, 1, Integer::sum));
            previous = offer.get(i % 2);
        }
        assertThat(first).as("the first event can be any event").containsExactlyInAnyOrderElementsOf(ids);
        assertThat(offered.keySet()).as("older events return").containsExactlyInAnyOrderElementsOf(ids);
        // Each event is offered with probability 2/35 per offer: about 229 of 4000; none starves.
        assertThat(offered.values()).allMatch(n -> n > 150 && n < 320);
    }
}
