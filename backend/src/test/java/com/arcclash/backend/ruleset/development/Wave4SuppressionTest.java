package com.arcclash.backend.ruleset.development;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.rules.RuleViolation;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.DuelSetupV3;
import com.arcclash.backend.game.v3.engine.ResolutionV3;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.engine.StepV3;
import com.arcclash.backend.game.v3.match.QuickDuelRulesV3;
import com.arcclash.backend.game.v3.model.Checkpoint;
import com.arcclash.backend.game.v3.model.Clause;
import com.arcclash.backend.game.v3.model.Condition;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.Subject;
import com.arcclash.backend.game.v3.synergy.SynergyEngine;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Simultaneous suppression on the complete Wave 4 pack (expansion specification 7.4, Q-10 and Q-25),
 * one test per point of the owner's Wave 4 approval (2026-12-12). The approved architecture is not
 * changed; these tests pin how the real Wave 4 content resolves under it. Storm Captain (8/6/6) and
 * Iron Guard (5/10/4) keep the numbers plain: their abilities need three fighters of their faction.
 */
class Wave4SuppressionTest {

    private static final List<String> MIXED = List.of("Samurai", "Demon", "Undead", "Beast");

    private static SideSetup fighter(String id, Stance stance, String magic) {
        return fighter(id, stance, magic == null ? null : Wave4PackTest.WAVE.magicCard(magic).orElseThrow());
    }

    private static SideSetup fighter(String id, Stance stance, SourceDefinition magic) {
        CharacterCard card = Wave4PackTest.WAVE.character(id).orElseThrow();
        List<String> roster = new ArrayList<>(MIXED);
        roster.addFirst(card.faction());
        return SynergyEngine.withSynergies(Wave4PackTest.CATALOG,
                new SideSetup(card, stance, magic, List.of(), roster, List.of(), 0));
    }

    private static ResolutionV3 duel(String event, SideSetup one, SideSetup two) {
        return new DuelEngineV3().resolve(new DuelSetupV3(4, Wave4PackTest.WAVE.event(event).orElseThrow(), one, two,
                1, PlayerSide.PLAYER_ONE), new SeededRandomSource(7));
    }

    private static Optional<StepV3.SourceSuppressed> suppression(ResolutionV3 r, String id) {
        return r.steps().stream().filter(StepV3.SourceSuppressed.class::isInstance).map(StepV3.SourceSuppressed.class::cast)
                .filter(s -> s.target().id().equals(id)).findFirst();
    }

    private static List<String> suppressors(ResolutionV3 r, String id) {
        return suppression(r, id).orElseThrow(() -> new AssertionError(id + " is not suppressed")).by().stream()
                .map(b -> b.id()).toList();
    }

    private static List<String> consumed(ResolutionV3 r) {
        return r.steps().stream().filter(StepV3.SuppressedMagicConsumed.class::isInstance)
                .map(s -> ((StepV3.SuppressedMagicConsumed) s).magic().id()).toList();
    }

    private static Optional<RuleViolation> refusal(String event, String magic, String fighter) {
        return refusal(event, Wave4PackTest.WAVE.magicCard(magic).orElseThrow(), fighter);
    }

    private static Optional<RuleViolation> refusal(String event, SourceDefinition magic, String fighter) {
        return QuickDuelRulesV3.magicRefusal(Wave4PackTest.WAVE.event(event).orElseThrow(), magic,
                Wave4PackTest.WAVE.character(fighter).orElseThrow(), Stance.ATTACK);
    }

    /** The source ids that applied an effect of their own (the suppression steps excluded). */
    private static List<String> actingSources(ResolutionV3 r) {
        List<String> ids = new ArrayList<>();
        for (StepV3 step : r.steps()) {
            switch (step) {
                case StepV3.StatModified s -> ids.add(s.source().id());
                case StepV3.PowerModified s -> ids.add(s.source().id());
                case StepV3.StatMultiplied s -> ids.add(s.source().id());
                case StepV3.StatConverted s -> ids.add(s.source().id());
                case StepV3.StatStolen s -> ids.add(s.source().id());
                case StepV3.StatsSwapped s -> ids.add(s.source().id());
                case StepV3.StanceChanged s -> ids.add(s.source().id());
                case StepV3.CounterBonusChanged s -> ids.add(s.source().id());
                case StepV3.CounterBonusCancelled s -> ids.add(s.source().id());
                case StepV3.ProtectionGranted s -> ids.add(s.source().id());
                case StepV3.RedirectGranted s -> ids.add(s.source().id());
                case StepV3.StanceLockGranted s -> ids.add(s.source().id());
                case StepV3.SourceAmplified s -> ids.add(s.by().id());
                case StepV3.CounterCycleReversed s -> ids.add(s.source().id());
                default -> {
                }
            }
        }
        return ids;
    }

    @Test
    void silentSanctumStaysEffectiveWhenSkyTyrantSuppressesTheEvent() {
        assertThat(refusal("silent-sanctum", "flame-blade", "dragon_sky_tyrant"))
                .as("certain from the public event and the own submission (Q-25)")
                .contains(RuleViolation.MAGIC_SUPPRESSED_BY_EVENT);

        ResolutionV3 r = duel("silent-sanctum", fighter("dragon_sky_tyrant", Stance.ATTACK, "flame-blade"),
                fighter("knight_iron_guard", Stance.DEFENSE, "armor-shatter"));
        assertThat(suppressors(r, "silent-sanctum")).containsExactly("dragon_sky_tyrant");
        assertThat(suppressors(r, "flame-blade")).containsExactly("silent-sanctum");
        assertThat(suppressors(r, "armor-shatter")).as("for both sides alike").containsExactly("silent-sanctum");
        assertThat(r.playerOne().finalStats().getAttack()).as("Sky Tyrant's own ATK +2, no Flame Blade").isEqualTo(10);
        assertThat(r.playerTwo().finalStats().getDefense()).as("no Armor Shatter").isEqualTo(10);
    }

    @Test
    void silencingSealSuppressesSkyTyrantsOtherEffectsButNotItsEventSuppression() {
        ResolutionV3 r = duel("blood-moon", fighter("dragon_sky_tyrant", Stance.ATTACK, (String) null),
                fighter("pirate_storm_captain", Stance.SPEED, "silencing-seal"));
        assertThat(suppressors(r, "dragon_sky_tyrant")).containsExactly("silencing-seal");
        assertThat(suppressors(r, "blood-moon")).as("acted at the same moment (rule 3)").containsExactly("dragon_sky_tyrant");
        assertThat(r.playerOne().finalStats().getAttack()).as("neither its ATK +2 nor Blood Moon's").isEqualTo(8);
        assertThat(r.playerTwo().finalStats().getAttack()).as("Blood Moon cancelled for both").isEqualTo(8);
    }

    @Test
    void nullFieldAndSkyTyrantSuppressEachOther() {
        ResolutionV3 r = duel("null-field", fighter("dragon_sky_tyrant", Stance.ATTACK, (String) null),
                fighter("knight_iron_guard", Stance.DEFENSE, (String) null));
        assertThat(suppressors(r, "null-field")).containsExactly("dragon_sky_tyrant");
        assertThat(suppressors(r, "dragon_sky_tyrant")).containsExactly("null-field");
        assertThat(r.playerOne().finalStats().getAttack()).as("Sky Tyrant's ATK +2 is gone").isEqualTo(8);
    }

    @Test
    void suppressionsAreDecidedInOnePassBeforeAnyOtherEffect() {
        ResolutionV3 r = duel("null-field", fighter("dragon_sky_tyrant", Stance.ATTACK, (String) null),
                fighter("pirate_storm_captain", Stance.SPEED, "silencing-seal"));
        List<StepV3> steps = r.steps();
        int lastActivated = -1;
        int firstSuppressed = Integer.MAX_VALUE;
        int lastSuppressed = -1;
        int firstEffect = Integer.MAX_VALUE;
        for (int i = 0; i < steps.size(); i++) {
            StepV3 step = steps.get(i);
            if (step instanceof StepV3.SuppressionActivated) {
                lastActivated = i;
            } else if (step instanceof StepV3.SourceSuppressed) {
                firstSuppressed = Math.min(firstSuppressed, i);
                lastSuppressed = i;
            } else if (step instanceof StepV3.StatModified || step instanceof StepV3.ClauseTriggered) {
                firstEffect = Math.min(firstEffect, i);
            }
        }
        assertThat(lastActivated).as("every suppression activates before any target is suppressed")
                .isLessThan(firstSuppressed);
        assertThat(lastSuppressed).as("and all of it before any other effect").isLessThan(firstEffect);
        // Event clauses are evaluated per fighter, so Null Field activates once for each side.
        List<String> activated = steps.stream().filter(StepV3.SuppressionActivated.class::isInstance)
                .map(s -> ((StepV3.SuppressionActivated) s).suppressor().id()).toList();
        assertThat(activated).containsExactlyInAnyOrder("null-field", "null-field", "dragon_sky_tyrant", "silencing-seal");
        assertThat(steps.stream().filter(s -> s instanceof StepV3.SourceSuppressed x
                && x.target().id().equals("dragon_sky_tyrant"))).as("suppressed once").hasSize(1);
        assertThat(suppressors(r, "dragon_sky_tyrant")).as("naming every suppressor")
                .containsExactlyInAnyOrder("null-field", "silencing-seal");
        assertThat(suppressors(r, "null-field")).containsExactly("dragon_sky_tyrant");
    }

    @Test
    void suppressedSourcesContributeNoOtherEffects() {
        ResolutionV3 sanctum = duel("silent-sanctum", fighter("knight_iron_guard", Stance.DEFENSE, "eye-of-calm"),
                fighter("mage_ley_walker", Stance.ATTACK, "mage-counterspell"));
        // Counterspell is suppressed, yet its own suppression of the opposing magic still acts (rule 3);
        // everything else it prints (ATK +1) is gone.
        assertThat(suppressors(sanctum, "eye-of-calm")).containsExactlyInAnyOrder("silent-sanctum", "mage-counterspell");
        assertThat(suppressors(sanctum, "mage-counterspell")).containsExactly("silent-sanctum");
        assertThat(actingSources(sanctum)).doesNotContain("eye-of-calm", "mage-counterspell");
        assertThat(sanctum.playerOne().finalStats().getDefense()).as("no DEF +1").isEqualTo(10);
        assertThat(sanctum.playerTwo().finalStats().getAttack()).as("no ATK +1").isEqualTo(6);

        ResolutionV3 tyrant = duel("titans-forge", fighter("dragon_sky_tyrant", Stance.ATTACK, (String) null),
                fighter("knight_iron_guard", Stance.DEFENSE, "silencing-seal"));
        assertThat(suppressors(tyrant, "dragon_sky_tyrant")).containsExactly("silencing-seal");
        assertThat(suppressors(tyrant, "titans-forge")).containsExactly("dragon_sky_tyrant");
        assertThat(actingSources(tyrant)).doesNotContain("dragon_sky_tyrant", "titans-forge");
        assertThat(tyrant.playerOne().finalStats().getAttack()).as("no ATK +2 and no doubling").isEqualTo(8);
    }

    @Test
    void suppressedMagicIsConsumedWhenItWasLegallyCommitted() {
        assertThat(refusal("heavy-fog", "flame-blade", "pirate_storm_captain"))
                .as("an opposing ability is private: never a certain suppression").isEmpty();
        ResolutionV3 r = duel("heavy-fog", fighter("mage_null_weaver", Stance.ATTACK, (String) null),
                fighter("pirate_storm_captain", Stance.ATTACK, "flame-blade"));
        assertThat(suppressors(r, "flame-blade")).containsExactly("mage_null_weaver");
        assertThat(consumed(r)).containsExactly("flame-blade");
        assertThat(r.steps().stream().filter(s -> s instanceof StepV3.SuppressedMagicConsumed c
                && c.side() == PlayerSide.PLAYER_TWO)).hasSize(1);
        assertThat(r.playerTwo().finalStats().getAttack()).isEqualTo(8);
    }

    @Test
    void magicCertainToBeSuppressedIsRefusedUnderSilentSanctumOnly() {
        for (SourceDefinition event : Wave4PackTest.WAVE.events()) {
            for (SourceDefinition magic : Wave4PackTest.WAVE.magic()) {
                String fighter = magic.faction() == null ? "knight_iron_guard" : Wave4PackTest.WAVE.characters()
                        .stream().filter(c -> c.faction().equals(magic.faction())).findFirst().orElseThrow().id();
                Optional<RuleViolation> refusal = refusal(event.id(), magic, fighter);
                if (event.id().equals("silent-sanctum")) {
                    assertThat(refusal).as(magic.id()).contains(RuleViolation.MAGIC_SUPPRESSED_BY_EVENT);
                } else {
                    assertThat(refusal).as(event.id() + " " + magic.id()).isEmpty();
                }
            }
        }
        assertThat(RuleViolation.MAGIC_SUPPRESSED_BY_EVENT.message()).as("client-safe, says nothing was used")
                .contains("Nothing was used");
    }

    @Test
    void unsuppressibleSourcesAndBypassConditionsAreRespected() {
        SourceDefinition flameBlade = Wave4PackTest.WAVE.magicCard("flame-blade").orElseThrow();
        // Synthetic, test-only: no Wave 4 source is unsuppressible.
        SourceDefinition sealed = new SourceDefinition("test-unsuppressible-blade", "Unsuppressible Blade",
                flameBlade.kind(), null, flameBlade.category(), flameBlade.tags(), true, flameBlade.clauses());
        assertThat(refusal("silent-sanctum", sealed, "knight_iron_guard")).as("never refused").isEmpty();
        ResolutionV3 r = duel("silent-sanctum", fighter("knight_iron_guard", Stance.ATTACK, sealed),
                fighter("pirate_storm_captain", Stance.DEFENSE, (String) null));
        assertThat(r.steps()).anyMatch(s -> s instanceof StepV3.SuppressionIgnored i
                && i.target().id().equals(sealed.id()) && i.by().id().equals("silent-sanctum"));
        assertThat(suppression(r, sealed.id())).isEmpty();
        assertThat(consumed(r)).isEmpty();
        assertThat(r.playerOne().finalStats().getAttack()).isEqualTo(5 + 3);

        // A bypass condition of real content: Whispering Shade suppresses only an opposing curse.
        ResolutionV3 blade = duel("heavy-fog", fighter("spirit_whispering_shade", Stance.SPEED, (String) null),
                fighter("pirate_storm_captain", Stance.ATTACK, "flame-blade"));
        assertThat(suppression(blade, "flame-blade")).isEmpty();
        assertThat(blade.playerTwo().finalStats().getAttack()).isEqualTo(8 + 3);
        ResolutionV3 curse = duel("heavy-fog", fighter("spirit_whispering_shade", Stance.SPEED, (String) null),
                fighter("pirate_storm_captain", Stance.ATTACK, "weakening-curse"));
        assertThat(suppressors(curse, "weakening-curse")).containsExactly("spirit_whispering_shade");

        // A conditional event suppression (synthetic) is certain only when the own submission decides it.
        SourceDefinition sanctum = Wave4PackTest.WAVE.event("silent-sanctum").orElseThrow();
        SourceDefinition mageSanctum = withCondition(sanctum, new Condition.FighterFaction(Subject.OWN, "Mage"));
        SourceDefinition opposingSanctum = withCondition(sanctum, new Condition.FighterFaction(Subject.OPPONENT, "Mage"));
        assertThat(QuickDuelRulesV3.magicRefusal(mageSanctum, flameBlade,
                Wave4PackTest.WAVE.character("mage_null_weaver").orElseThrow(), Stance.ATTACK))
                .contains(RuleViolation.MAGIC_SUPPRESSED_BY_EVENT);
        assertThat(QuickDuelRulesV3.magicRefusal(mageSanctum, flameBlade,
                Wave4PackTest.WAVE.character("knight_iron_guard").orElseThrow(), Stance.ATTACK)).isEmpty();
        assertThat(QuickDuelRulesV3.magicRefusal(opposingSanctum, flameBlade,
                Wave4PackTest.WAVE.character("mage_null_weaver").orElseThrow(), Stance.ATTACK))
                .as("the opponent's fighter is private").isEmpty();
    }

    private static SourceDefinition withCondition(SourceDefinition event, Condition condition) {
        List<Clause> clauses = event.clauses().stream()
                .map(c -> new Clause(Checkpoint.REVEAL, condition, c.effects())).toList();
        return new SourceDefinition("test-" + event.id(), event.name(), event.kind(), event.faction(), event.category(),
                event.tags(), event.unsuppressible(), clauses);
    }

    @Test
    void theActiveEventKeepsItsIdentityWhenItsEffectsAreSuppressed() {
        // Sky Tyrant cancels Blood Moon, yet Grail Seeker's "the event is Blood Moon" still holds (rule 6).
        ResolutionV3 r = duel("blood-moon", fighter("dragon_sky_tyrant", Stance.ATTACK, (String) null),
                fighter("knight_grail_seeker", Stance.ATTACK, (String) null));
        assertThat(suppressors(r, "blood-moon")).containsExactly("dragon_sky_tyrant");
        assertThat(actingSources(r)).contains("knight_grail_seeker").doesNotContain("blood-moon");
        assertThat(r.playerTwo().finalStats().getAttack()).as("its own ATK +2, not Blood Moon's").isEqualTo(8 + 2);

        // Likewise an event category: Ember Hatchling still sees Hailstorm as a universal stat event.
        ResolutionV3 hail = duel("hailstorm", fighter("dragon_sky_tyrant", Stance.ATTACK, (String) null),
                fighter("dragon_ember_hatchling", Stance.ATTACK, (String) null));
        assertThat(suppressors(hail, "hailstorm")).containsExactly("dragon_sky_tyrant");
        assertThat(hail.playerTwo().finalStats().getAttack()).isEqualTo(8 + 2);
        assertThat(hail.playerTwo().finalStats().getDefense()).as("no Hailstorm DEF -2").isEqualTo(7);
    }
}
