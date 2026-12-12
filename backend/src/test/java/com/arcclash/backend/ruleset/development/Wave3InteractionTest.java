package com.arcclash.backend.ruleset.development;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.DuelSetupV3;
import com.arcclash.backend.game.v3.engine.ResolutionV3;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.engine.StepV3;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.synergy.SynergyEngine;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The interactions the Wave 3 review checks on real content (owner, 2026-12-12): purification,
 * redirection, event suppression and synergy amplification together, suppression and protection
 * priority (specification 7.6), suppressed magic still consumed, and the edges of the refined cards.
 * Each test resolves one duel with the real {@link DuelEngineV3} and the real synergies.
 */
class Wave3InteractionTest {

    private static final List<String> MIXED = List.of("Samurai", "Demon", "Undead", "Beast");

    /** A roster with the fighter's faction once and one fighter of each Wave 2 faction: no tier. */
    private static SideSetup plain(String id, Stance stance, String magic) {
        var fighter = Wave3PackTest.WAVE.character(id).orElseThrow();
        List<String> roster = new java.util.ArrayList<>(MIXED);
        roster.addFirst(fighter.faction());
        return side(id, stance, magic, roster);
    }

    private static SideSetup side(String id, Stance stance, String magic, List<String> roster) {
        SourceDefinition card = magic == null ? null : Wave3PackTest.WAVE.magicCard(magic).orElseThrow();
        return SynergyEngine.withSynergies(Wave3PackTest.CATALOG, new SideSetup(
                Wave3PackTest.WAVE.character(id).orElseThrow(), stance, card, List.of(), roster, List.of(), 0));
    }

    private static ResolutionV3 duel(String event, SideSetup one, SideSetup two) {
        return new DuelEngineV3().resolve(new DuelSetupV3(4, Wave3PackTest.WAVE.event(event).orElseThrow(), one,
                two, 1, PlayerSide.PLAYER_ONE), new SeededRandomSource(7));
    }

    private static long count(ResolutionV3 r, Class<? extends StepV3> type) {
        return r.steps().stream().filter(type::isInstance).count();
    }

    // ------------------------------------------------------------ redirection

    @Test
    void anEffectIsRedirectedAtMostOnceEvenWhenTheNewTargetHasARedirect() {
        // Both Mist Maidens hold a stat redirect; player two's Armor Shatter is turned on player two
        // and is not turned again (7.6).
        ResolutionV3 r = duel("blood-moon", plain("spirit_mist_maiden", Stance.SPEED, null),
                plain("spirit_mist_maiden", Stance.ATTACK, "armor-shatter"));
        assertThat(count(r, StepV3.EffectRedirected.class)).isEqualTo(1);
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.EffectRedirected x
                && x.source().id().equals("armor-shatter") && x.source().controller() == PlayerSide.PLAYER_TWO
                && x.from() == PlayerSide.PLAYER_ONE && x.to() == PlayerSide.PLAYER_TWO);
        assertThat(r.playerOne().finalStats().getDefense()).isEqualTo(6);
        assertThat(r.playerTwo().finalStats().getDefense()).isEqualTo(6 - 3);
    }

    @Test
    void protectionComesBeforeRedirection() {
        // Spell Shield negates the curse first; Mist Maiden's redirect is left unused.
        ResolutionV3 r = duel("blood-moon", plain("spirit_mist_maiden", Stance.SPEED, "spell-shield"),
                plain("pirate_storm_captain", Stance.ATTACK, "armor-shatter"));
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.EffectNegated n
                && n.protection().id().equals("spell-shield"));
        assertThat(count(r, StepV3.EffectRedirected.class)).isZero();
        assertThat(r.playerTwo().finalStats().getDefense()).as("the Pirate keeps its DEF").isEqualTo(6);
    }

    @Test
    void suppressionComesBeforeProtectionAndRedirection() {
        // Spirit Sovereign suppresses Mist Maiden's ability (no redirect is granted to player one)
        // and turns player one's Armor Shatter back on player one with its own redirect.
        ResolutionV3 r = duel("heavy-fog", plain("spirit_mist_maiden", Stance.SPEED, "armor-shatter"),
                plain("spirit_spirit_sovereign", Stance.DEFENSE, null));
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.SourceSuppressed x
                && x.target().id().equals("spirit_mist_maiden"));
        assertThat(r.steps()).noneMatch(s -> s instanceof StepV3.RedirectGranted g && g.side() == PlayerSide.PLAYER_ONE);
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.EffectRedirected x
                && x.redirect().id().equals("spirit_spirit_sovereign") && x.to() == PlayerSide.PLAYER_ONE);
        assertThat(r.playerOne().finalStats().getDefense()).isEqualTo(6 - 3);

        // Spirit Silence suppresses Seraphim's ability before its shield exists: nothing is protected.
        ResolutionV3 silenced = duel("heavy-fog", plain("celestial_seraphim", Stance.DEFENSE, null),
                plain("spirit_yurei", Stance.ATTACK, "spirit-spirit-silence"));
        assertThat(silenced.steps()).anyMatch(s -> s instanceof StepV3.SourceSuppressed x
                && x.target().id().equals("celestial_seraphim"));
        assertThat(silenced.steps()).noneMatch(StepV3.ProtectionGranted.class::isInstance);
    }

    // ------------------------------------------------------------ purification

    @Test
    void purificationNeverTouchesEventEffects() {
        // Heavy Fog is not an opposing effect: Halo Guard (6/8/7) still loses 2 SPD.
        ResolutionV3 r = duel("heavy-fog", plain("celestial_halo_guard", Stance.DEFENSE, null),
                plain("knight_iron_guard", Stance.ATTACK, null));
        assertThat(r.playerOne().finalStats().getSpeed()).isEqualTo(7 - 2);
        assertThat(count(r, StepV3.EffectNegated.class)).isZero();
    }

    @Test
    void purifyLetsStanceEffectsThrough() {
        // Purify covers stat, power and transformation: Mind Fog's stance change is not prevented,
        // its SPD -2 is.
        ResolutionV3 r = duel("heavy-fog", plain("celestial_mercy_cleric", Stance.DEFENSE, "celestial-purify"),
                plain("spirit_yurei", Stance.ATTACK, "spirit-mind-fog"));
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.StanceChanged c && c.side() == PlayerSide.PLAYER_ONE);
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.EffectNegated n
                && n.source().id().equals("spirit-mind-fog"));
    }

    // ------------------------------------------------------------ events

    @Test
    void skyTyrantAndTempleKeeperTogetherRemoveTheEventOnce() {
        // Rule the Skies suppresses Heavy Fog for the duel; Sanctuary then has nothing left to remove.
        ResolutionV3 r = duel("heavy-fog", plain("dragon_sky_tyrant", Stance.ATTACK, null),
                plain("celestial_temple_keeper", Stance.DEFENSE, null));
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.SourceSuppressed x
                && x.target().id().equals("heavy-fog"));
        assertThat(r.playerOne().finalStats().getSpeed()).isEqualTo(4);
        assertThat(r.playerTwo().finalStats().getSpeed()).isEqualTo(7);
        assertThat(r.playerTwo().finalStats().getDefense()).as("Sanctuary's own DEF +2 still applies").isEqualTo(9);
    }

    @Test
    void templeKeeperKeepsTheEventForTheOpponentAndDoesNotRemoveTheEventItself() {
        ResolutionV3 r = duel("blood-moon", plain("celestial_temple_keeper", Stance.DEFENSE, null),
                plain("knight_iron_guard", Stance.ATTACK, null));
        // Blood Moon is not weather or chaos: Sanctuary's condition fails, both get ATK +2.
        assertThat(r.playerOne().finalStats().getAttack()).isEqualTo(6 + 2);
        ResolutionV3 chaos = duel("chaotic-battlefield", plain("celestial_temple_keeper", Stance.DEFENSE, null),
                plain("knight_iron_guard", Stance.ATTACK, null));
        // Chaotic Battlefield swaps ATK and DEF for the opponent only.
        assertThat(chaos.playerOne().finalStats().getAttack()).isEqualTo(6);
        assertThat(chaos.playerTwo().finalStats().getAttack()).isEqualTo(10);
        assertThat(chaos.steps()).anyMatch(s -> s instanceof StepV3.EventEffectsRemoved e
                && e.side() == PlayerSide.PLAYER_ONE && e.event().id().equals("chaotic-battlefield"));
    }

    // ------------------------------------------------------------ synergy amplification

    @Test
    void choirHeraldAmplifiesNoSuppressedSynergyAndNoShieldCharge() {
        List<String> celestials = Collections.nCopies(5, "Celestial");
        // Signal Jammer suppresses the roster synergies: nothing left to amplify (6/6/6).
        ResolutionV3 jammed = duel("heavy-fog", side("celestial_choir_herald", Stance.DEFENSE, null, celestials),
                plain("mech_signal_jammer", Stance.ATTACK, null));
        assertThat(jammed.playerOne().finalStats().getAttack()).isEqualTo(6);
        assertThat(jammed.playerOne().finalStats().getDefense()).isEqualTo(6);
        // Heavenly Host III (ATK +1, DEF +2, one stat purification): amounts +1, the charge stays one.
        ResolutionV3 host = duel("heavy-fog", side("celestial_choir_herald", Stance.DEFENSE, null, celestials),
                plain("knight_iron_guard", Stance.ATTACK, null));
        assertThat(host.playerOne().finalStats().getAttack()).isEqualTo(6 + 2);
        assertThat(host.playerOne().finalStats().getDefense()).isEqualTo(6 + 3);
        assertThat(host.steps()).anyMatch(s -> s instanceof StepV3.ProtectionGranted g
                && g.source().id().equals("celestial-host-iii") && g.charges() == 1);
    }

    // ------------------------------------------------------------ magic consumption

    @Test
    void suppressedMagicIsStillConsumed() {
        // Grand Illusionist suppresses Phantom Ward: no redirect, no SPD +2, and the card is used up.
        ResolutionV3 r = duel("heavy-fog", plain("spirit_moon_hare", Stance.SPEED, "spirit-phantom-ward"),
                plain("spirit_grand_illusionist", Stance.ATTACK, null));
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.SourceSuppressed x
                && x.target().id().equals("spirit-phantom-ward"));
        assertThat(r.steps()).noneMatch(s -> s instanceof StepV3.RedirectGranted g && g.side() == PlayerSide.PLAYER_ONE);
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.SuppressedMagicConsumed c
                && c.magic().id().equals("spirit-phantom-ward"));
    }

    // ------------------------------------------------------------ the refined cards

    @Test
    void lumenPriestessCountsACommittedCardEvenWhenItIsSuppressed() {
        // Its condition reads the committed card (as Arcane Scholar's does), not whether it resolved.
        ResolutionV3 r = duel("heavy-fog", plain("celestial_lumen_priestess", Stance.DEFENSE, "iron-fortress"),
                plain("spirit_grand_illusionist", Stance.ATTACK, null));
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.SourceSuppressed x
                && x.target().id().equals("iron-fortress"));
        assertThat(r.playerOne().finalStats().getAttack()).isEqualTo(6 + 2);
        // A strike card is neither protection nor enhancement.
        ResolutionV3 strike = duel("heavy-fog", plain("celestial_lumen_priestess", Stance.DEFENSE,
                "celestial-last-light"), plain("knight_iron_guard", Stance.ATTACK, null));
        assertThat(strike.playerOne().finalStats().getAttack()).isEqualTo(6);
    }

    @Test
    void colossusZeroConvertsByItsChosenStanceEvenWhenAnIllusionChangesIt() {
        // The conversion reads the submitted stance, so Mind Fog's stance change does not undo it. The
        // fog and Mind Fog each take 2 SPD first: the 1 SPD left becomes ATK (7 + 2 + 1).
        ResolutionV3 r = duel("heavy-fog", plain("mech_colossus_zero", Stance.ATTACK, null),
                plain("spirit_yurei", Stance.DEFENSE, "spirit-mind-fog"));
        assertThat(r.playerOne().finalStance()).isNotEqualTo(Stance.ATTACK);
        assertThat(r.playerOne().finalStats().getSpeed()).isZero();
        assertThat(r.playerOne().finalStats().getAttack()).isEqualTo(7 + 2 + (5 - 2 - 2));
    }

    @Test
    void sentryTurretsCurseIsPurifiedByHaloGuardAndTurnedBackByMistMaiden() {
        // Sentry Turret (7/8/5): SPD -3 to an opponent in Speed stance. Blood Moon changes no SPD.
        ResolutionV3 purified = duel("blood-moon", plain("celestial_halo_guard", Stance.SPEED, null),
                plain("mech_sentry_turret", Stance.DEFENSE, null));
        assertThat(purified.playerOne().finalStats().getSpeed()).isEqualTo(7);
        assertThat(purified.steps()).anyMatch(s -> s instanceof StepV3.EffectNegated n
                && n.source().id().equals("mech_sentry_turret"));
        ResolutionV3 turned = duel("blood-moon", plain("spirit_mist_maiden", Stance.SPEED, null),
                plain("mech_sentry_turret", Stance.DEFENSE, null));
        assertThat(turned.playerOne().finalStats().getSpeed()).isEqualTo(8);
        assertThat(turned.playerTwo().finalStats().getSpeed()).isEqualTo(5 - 3);
    }

    @Test
    void nineTailedFoxSanctumGuardianAndPhantomWardActAsTheirRefinedText() {
        ResolutionV3 fox = duel("heavy-fog", plain("spirit_nine_tailed_fox", Stance.SPEED, null),
                plain("knight_iron_guard", Stance.DEFENSE, null));
        assertThat(fox.playerOne().finalStats().getAttack()).isEqualTo(5 + 1);
        assertThat(fox.playerOne().finalStats().getSpeed()).isEqualTo(7 + 1 - 2);
        ResolutionV3 guardian = duel("heavy-fog", plain("celestial_sanctum_guardian", Stance.DEFENSE, null),
                plain("pirate_blackwake", Stance.SPEED, null));
        assertThat(guardian.steps()).anyMatch(StepV3.CounterBonusCancelled.class::isInstance);
        assertThat(guardian.playerOne().finalStats().getDefense()).isEqualTo(8 + 2);
        ResolutionV3 ward = duel("heavy-fog", plain("spirit_moon_hare", Stance.DEFENSE, "spirit-phantom-ward"),
                plain("pirate_storm_captain", Stance.ATTACK, null));
        assertThat(ward.playerOne().finalStats().getSpeed()).isEqualTo(8 - 2 + 2);
        assertThat(count(ward, StepV3.EffectRedirected.class)).as("a redirect that meets nothing").isZero();
    }
}
