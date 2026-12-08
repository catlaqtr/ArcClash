package com.arcclash.backend.game.v3.synergy;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.SyntheticExpansion;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.DuelEngineV3InvariantTest;
import com.arcclash.backend.game.v3.engine.DuelSetupV3;
import com.arcclash.backend.game.v3.engine.EffectOutcome;
import com.arcclash.backend.game.v3.engine.EffectRecord;
import com.arcclash.backend.game.v3.engine.ResolutionV3;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.engine.StepV3;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SourceKind;
import com.arcclash.backend.game.v3.model.SynergyShape;
import com.arcclash.backend.game.v3.model.Target;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import static com.arcclash.backend.game.v3.V3.ability;
import static com.arcclash.backend.game.v3.V3.always;
import static com.arcclash.backend.game.v3.V3.magic;
import static com.arcclash.backend.game.v3.V3.power;
import static com.arcclash.backend.game.v3.V3.shield;
import static com.arcclash.backend.game.v3.V3.stat;
import static com.arcclash.backend.game.v3.V3.withAbility;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Synergy selection feeding the v3 engine: selected sources resolve like any other source, so
 * stacking, suppression, amplification and protection work for them; resolutions are deterministic
 * and seat-symmetric; and nothing about a roster beyond the applied synergies reaches the log.
 */
class SynergyDuelIntegrationTest {

    private static final ContentRuleset RULESET = SyntheticExpansion.ruleset();
    private static final SynergyCatalog CATALOG = SynergyCatalog.from(RULESET);
    private final DuelEngineV3 engine = new DuelEngineV3();

    private static CharacterCard card(String faction, int index) {
        return RULESET.character(SyntheticExpansion.characterId(faction, index)).orElseThrow();
    }

    /** A plain fighter of the faction (without its synthetic ability, so only the synergies act). */
    private static CharacterCard plain(String faction) {
        CharacterCard card = card(faction, 1);
        return withAbility(card, ability(card.id(), always(power(Target.SELF, 1))));
    }

    private static SideSetup side(SynergyCatalog catalog, CharacterCard fighter, Stance stance, SourceDefinition magic,
                                  List<String> roster, List<String> previous) {
        List<HistoryEntry> history = new ArrayList<>();
        for (String faction : previous) {
            history.add(new HistoryEntry(faction, Stance.SPEED, DuelResult.LOST));
        }
        return SynergyEngine.withSynergies(catalog, new SideSetup(fighter, stance, magic, List.of(), roster, history, 0));
    }

    private static SideSetup side(CharacterCard fighter, Stance stance, SourceDefinition magic, List<String> roster,
                                  List<String> previous) {
        return side(CATALOG, fighter, stance, magic, roster, previous);
    }

    private static DuelSetupV3 duel(SourceDefinition event, SideSetup one, SideSetup two) {
        return new DuelSetupV3(4, event, one, two, one.history().size() + 1, PlayerSide.PLAYER_ONE);
    }

    private static SourceDefinition calm() {
        return RULESET.event("syn-event-calm").orElseThrow();
    }

    private static Set<String> applied(ResolutionV3 result) {
        return result.effects().stream().filter(r -> r.outcome() == EffectOutcome.APPLIED)
                .map(r -> r.source().id()).collect(Collectors.toSet());
    }

    private static final List<String> NINJA_PIRATE = List.of("Ninja", "Ninja", "Ninja", "Pirate", "Pirate");
    private static final List<String> KNIGHTS = List.of("Knight", "Knight", "Mage", "Mech", "Spirit");

    @Test
    void tierPartnershipAndPairStackWithAbilityAndMagic() {
        SourceDefinition boost = magic("boost", always(power(Target.SELF, 2)));
        SideSetup one = side(plain("Ninja"), Stance.ATTACK, boost, NINJA_PIRATE, List.of("Pirate"));
        ResolutionV3 result = engine.resolve(duel(calm(), one, side(plain("Knight"), Stance.DEFENSE, null, KNIGHTS,
                List.of("Mage"))), new SeededRandomSource(1));

        assertThat(one.synergies()).extracting(SourceDefinition::id).containsExactly("syn-tier-ninja-ii",
                "syn-partners-ninja-pirate-for-ninja", "syn-pair-pirate-ninja");
        assertThat(applied(result)).contains("syn-tier-ninja-ii", "syn-partners-ninja-pirate-for-ninja",
                "syn-pair-pirate-ninja", "boost", "syn-ninja-01", "syn-event-calm");
        DuelEngineV3InvariantTest.assertAccounted(result);
    }

    @Test
    void aChainReplacesItsPairInTheResolution() {
        SideSetup one = side(plain("Ninja"), Stance.ATTACK, null, NINJA_PIRATE, List.of("Ninja", "Ninja"));
        ResolutionV3 result = engine.resolve(duel(calm(), one, side(plain("Knight"), Stance.DEFENSE, null, KNIGHTS,
                List.of("Knight", "Mage"))), new SeededRandomSource(1));

        assertThat(applied(result)).contains("syn-chain-ninja-ninja-ninja").doesNotContain("syn-pair-ninja-ninja");
        assertThat(result.effects()).noneMatch(r -> r.source().id().equals("syn-pair-ninja-ninja"));
    }

    @Test
    void suppressionScopesHitTheirSynergiesOnly() {
        SourceDefinition rosterSeal = magic("roster-seal", always(new EffectSpec.Suppress(
                EffectSpec.SuppressScope.OPPONENT_ROSTER_SYNERGIES, null)));
        SourceDefinition orderSeal = magic("order-seal", always(new EffectSpec.Suppress(
                EffectSpec.SuppressScope.OPPONENT_BATTLE_ORDER_SYNERGY, null)));
        SideSetup one = side(plain("Ninja"), Stance.ATTACK, null, NINJA_PIRATE, List.of("Ninja", "Ninja"));

        ResolutionV3 roster = engine.resolve(duel(calm(), one, side(plain("Knight"), Stance.DEFENSE, rosterSeal, KNIGHTS,
                List.of("Knight", "Mage"))), new SeededRandomSource(1));
        assertThat(suppressed(roster)).containsExactlyInAnyOrder("syn-tier-ninja-ii", "syn-partners-ninja-pirate-for-ninja");
        assertThat(applied(roster)).contains("syn-chain-ninja-ninja-ninja");

        ResolutionV3 order = engine.resolve(duel(calm(), one, side(plain("Knight"), Stance.DEFENSE, orderSeal, KNIGHTS,
                List.of("Knight", "Mage"))), new SeededRandomSource(1));
        assertThat(suppressed(order)).containsExactly("syn-chain-ninja-ninja-ninja");

        SideSetup two = side(plain("Knight"), Stance.DEFENSE, null, KNIGHTS, List.of("Knight", "Mage"));
        ResolutionV3 silence = engine.resolve(duel(RULESET.event("syn-event-silence").orElseThrow(), one, two),
                new SeededRandomSource(1));
        assertThat(suppressed(silence)).as("an event suppresses both sides alike").containsExactlyInAnyOrder(
                "syn-tier-ninja-ii", "syn-partners-ninja-pirate-for-ninja", "syn-chain-ninja-ninja-ninja",
                "syn-tier-knight-i", "syn-pair-mage-knight");
    }

    private static List<String> suppressed(ResolutionV3 result) {
        return result.steps().stream().filter(StepV3.SourceSuppressed.class::isInstance)
                .map(step -> ((StepV3.SourceSuppressed) step).target().id()).toList();
    }

    @Test
    void anOwnAmplifierRaisesTheSynergyAmounts() {
        CharacterCard amplifier = withAbility(card("Ninja", 1), ability(card("Ninja", 1).id(),
                always(new EffectSpec.Amplify(EffectSpec.AmplifyScope.OWN_SYNERGIES, 2))));
        SideSetup one = side(amplifier, Stance.ATTACK, null, NINJA_PIRATE, List.of());
        ResolutionV3 result = engine.resolve(duel(calm(), one, side(plain("Knight"), Stance.DEFENSE, null, KNIGHTS,
                List.of())), new SeededRandomSource(1));

        assertThat(result.steps()).filteredOn(StepV3.StatModified.class::isInstance).map(StepV3.StatModified.class::cast)
                .filteredOn(step -> step.source().id().equals("syn-tier-ninja-ii")).singleElement()
                .extracting(StepV3.StatModified::amount).isEqualTo(2 + 2);
        assertThat(result.steps()).filteredOn(StepV3.SourceAmplified.class::isInstance).hasSize(2);
    }

    @Test
    void aShieldNegatesAHarmfulOpposingSynergyEffect() {
        SynergyCatalog curse = SynergyCatalog.of(List.of(new ShapedSynergy(SourceDefinition.of("ninja-curse",
                "Ninja Curse", SourceKind.ROSTER_SYNERGY, always(stat(Target.OPPONENT, Stat.ATTACK, -2))),
                new SynergyShape.FactionTier("Ninja", SynergyShape.Tier.II))));
        SideSetup one = side(curse, plain("Ninja"), Stance.ATTACK, null, NINJA_PIRATE, List.of());
        SideSetup two = side(curse, plain("Knight"), Stance.DEFENSE, magic("ward", always(shield())), KNIGHTS, List.of());

        ResolutionV3 result = engine.resolve(duel(calm(), one, two), new SeededRandomSource(1));

        assertThat(result.effects()).filteredOn(r -> r.source().id().equals("ninja-curse"))
                .extracting(EffectRecord::outcome).containsExactly(EffectOutcome.NEGATED);
    }

    @Test
    void randomSynergyDuelsAreDeterministicFullyAccountedAndSeatSymmetric() {
        Random random = new Random(20261207);
        List<CharacterCard> all = RULESET.characters();
        List<SourceDefinition> events = RULESET.events();
        for (int duel = 0; duel < 1500; duel++) {
            int previous = random.nextInt(5);
            List<DuelResult> results = new ArrayList<>();
            for (int i = 0; i < previous; i++) {
                results.add(random.nextBoolean() ? DuelResult.WON : DuelResult.LOST);
            }
            SideSetup one = randomSide(random, all, results);
            List<DuelResult> mirrored = results.stream().map(r -> r == DuelResult.WON ? DuelResult.LOST : DuelResult.WON)
                    .toList();
            SideSetup two = randomSide(random, all, mirrored);
            PlayerSide holder = random.nextBoolean() ? PlayerSide.PLAYER_ONE : PlayerSide.PLAYER_TWO;
            DuelSetupV3 setup = new DuelSetupV3(4, events.get(random.nextInt(events.size())), one, two, previous + 1, holder);
            long seed = random.nextLong();

            ResolutionV3 result = engine.resolve(setup, new SeededRandomSource(seed));
            assertThat(engine.resolve(setup, new SeededRandomSource(seed))).as("duel %d", duel).isEqualTo(result);
            DuelEngineV3InvariantTest.assertBounded(result);
            DuelEngineV3InvariantTest.assertAccounted(result);
            DuelEngineV3InvariantTest.assertMirrored(engine, setup, result, duel);
        }
    }

    private static SideSetup randomSide(Random random, List<CharacterCard> all, List<DuelResult> results) {
        List<CharacterCard> pool = new ArrayList<>(all);
        // Lean on a few factions so tiers, partnerships, pairs and chains all occur.
        List<String> factions = new ArrayList<>(SyntheticExpansion.FACTIONS);
        Collections.shuffle(factions, random);
        List<String> favoured = factions.subList(0, 2 + random.nextInt(2));
        pool.removeIf(card -> !favoured.contains(card.faction()));
        Collections.shuffle(pool, random);
        List<CharacterCard> roster = pool.subList(0, 5);
        List<HistoryEntry> history = new ArrayList<>();
        for (int i = 0; i < results.size(); i++) {
            history.add(new HistoryEntry(roster.get(i).faction(), Stance.values()[random.nextInt(3)], results.get(i)));
        }
        CharacterCard fighter = roster.get(results.size());
        int wins = (int) results.stream().filter(r -> r == DuelResult.WON).count();
        SourceDefinition magic = switch (random.nextInt(3)) {
            case 0 -> null;
            case 1 -> RULESET.magicCard("syn-magic-" + SyntheticExpansion.slug(fighter.faction())).orElseThrow();
            default -> RULESET.magicCard(String.format("syn-universal-%02d", 1 + random.nextInt(24))).orElseThrow();
        };
        return SynergyEngine.withSynergies(CATALOG, new SideSetup(fighter, Stance.values()[random.nextInt(3)], magic,
                List.of(), roster.stream().map(CharacterCard::faction).toList(), history, wins));
    }

    @Test
    void theOpponentsUnplayedRosterNeverChangesTheResolutionBeyondItsAppliedSynergies() {
        SideSetup one = side(plain("Ninja"), Stance.ATTACK, null, NINJA_PIRATE, List.of("Pirate"));
        // The same revealed history (a Spirit played), two different hidden rosters that give the Knight the
        // same synergies: tier I, no partnership, no pair.
        SideSetup a = side(plain("Knight"), Stance.DEFENSE, null, List.of("Knight", "Knight", "Spirit", "Mech", "Beast"),
                List.of("Spirit"));
        SideSetup b = side(plain("Knight"), Stance.DEFENSE, null, List.of("Knight", "Knight", "Spirit", "Dragon", "Undead"),
                List.of("Spirit"));
        assertThat(a.synergies()).isEqualTo(b.synergies());

        ResolutionV3 first = engine.resolve(duel(calm(), one, a), new SeededRandomSource(3));
        ResolutionV3 second = engine.resolve(duel(calm(), one, b), new SeededRandomSource(3));

        assertThat(second).isEqualTo(first);
        Set<String> named = new HashSet<>();
        for (StepV3 step : first.steps()) {
            String text = step.toString();
            for (String faction : List.of("Mech", "Beast", "Dragon", "Undead")) {
                assertThat(text).as("no unplayed roster faction in the log").doesNotContain(faction);
            }
            named.add(text);
        }
        assertThat(named).isNotEmpty();
        assertThat(first.effects()).extracting(r -> r.source().id()).allMatch(id -> !id.startsWith("syn-tier-knight-ii")
                && !id.startsWith("syn-partners-knight"));
    }

    /**
     * The information boundary is structural: selection and previews take one side's data, never a
     * duel setup or a second side.
     */
    @Test
    void selectionAndPreviewsTakeOneSidesDataOnly() {
        for (Class<?> type : List.of(SynergyEngine.class, SynergyPreview.class)) {
            for (java.lang.reflect.Method method : type.getMethods()) {
                if (method.getDeclaringClass() != type) {
                    continue;
                }
                List<Class<?>> parameters = List.of(method.getParameterTypes());
                assertThat(parameters).as(method.toString()).doesNotContain(DuelSetupV3.class);
                assertThat(parameters.stream().filter(SideSetup.class::equals).count()).as(method.toString())
                        .isLessThanOrEqualTo(1);
            }
        }
        SideSetup alone = side(plain("Ninja"), Stance.ATTACK, null, NINJA_PIRATE, List.of("Pirate"));
        assertThat(SynergyEngine.select(CATALOG, alone).sources()).isEqualTo(alone.synergies());
    }
}
