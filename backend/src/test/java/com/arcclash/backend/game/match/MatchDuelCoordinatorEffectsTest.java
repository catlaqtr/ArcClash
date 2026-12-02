package com.arcclash.backend.game.match;

import com.arcclash.backend.game.character.AbilityCondition;
import com.arcclash.backend.game.character.AbilityDefinition;
import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.DuelChoice;
import com.arcclash.backend.game.duel.DuelResolution;
import com.arcclash.backend.game.duel.DuelRules;
import com.arcclash.backend.game.duel.DuelStep;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.effect.EffectTarget;
import com.arcclash.backend.game.effect.PrintedEffect;
import com.arcclash.backend.game.effect.PrintedEffect.StatChange;
import com.arcclash.backend.game.effect.SourceType;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.event.EventEffect;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.magic.MagicHand;
import com.arcclash.backend.game.magic.MagicSelection;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.ruleset.Ruleset;
import com.arcclash.backend.game.synergy.BattleOrderSynergy;
import com.arcclash.backend.game.synergy.RosterSynergy;
import com.arcclash.backend.game.synergy.SynergyRules;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_ONE;
import static com.arcclash.backend.game.duel.PlayerSide.PLAYER_TWO;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Phase 3 effects through the match coordinator: synergies across duels and sets, abilities,
 * protection with magic consumption, random stance changes and the pinned ruleset. All
 * definitions here are test fixtures, not catalog content.
 */
class MatchDuelCoordinatorEffectsTest {

    private static final RandomSource NO_RANDOMNESS = bound -> {
        throw new AssertionError("no random effect expected");
    };

    private static final BattlefieldEventDefinition CALM = new BattlefieldEventDefinition("calm", "Calm",
            "Mages gain +1 DEF.", List.of(new EventEffect.FactionFighters("Mage", Stat.DEFENSE, 1)));
    private static final BattlefieldEventDefinition CHAOS = new BattlefieldEventDefinition("chaotic-battlefield",
            "Chaotic Battlefield", "Swap every fighter's ATK and DEF.",
            List.of(new EventEffect.SwapAllFighters(Stat.ATTACK, Stat.DEFENSE)));

    private static final BattlefieldEventDefinition DUSK = new BattlefieldEventDefinition("dusk", "Dusk",
            "Pirates gain +1 SPD.", List.of(new EventEffect.FactionFighters("Pirate", Stat.SPEED, 1)));

    private static final SynergyRules SYNERGIES = new SynergyRules(
            List.of(new RosterSynergy("ninja-pack", "Ninja", List.of(
                    new RosterSynergy.Tier(2, "Ninja Pack I", List.of(new StatChange(EffectTarget.SELF, Stat.SPEED, 1))),
                    new RosterSynergy.Tier(3, "Ninja Pack II", List.of(new StatChange(EffectTarget.SELF, Stat.SPEED, 2)))))),
            List.of(new BattleOrderSynergy("surprise-raid", "Surprise Raid", "Ninja", "Pirate",
                    List.of(new StatChange(EffectTarget.SELF, Stat.ATTACK, 2)))));
    private static final Ruleset RULESET = new Ruleset("test-synergies", DuelRules.PROTOTYPE, List.of(CALM, CHAOS, DUSK), SYNERGIES);

    private static final List<MagicCardDefinition> MAGIC_DECK = List.of(
            card("spell-shield", new PrintedEffect.Shield()),
            card("weakening-curse", new StatChange(EffectTarget.OPPONENT, Stat.ATTACK, -3)),
            card("mirror-curse", new PrintedEffect.Swap(EffectTarget.OPPONENT, Stat.ATTACK, Stat.DEFENSE)),
            card("confusion", new PrintedEffect.RandomizeStance(EffectTarget.OPPONENT)),
            card("flame-blade", new StatChange(EffectTarget.SELF, Stat.ATTACK, 3)),
            card("iron-fortress", new StatChange(EffectTarget.SELF, Stat.DEFENSE, 3)),
            card("lightning-dash", new StatChange(EffectTarget.SELF, Stat.SPEED, 3)),
            card("time-snare", new StatChange(EffectTarget.OPPONENT, Stat.SPEED, -3)));

    private final MatchDuelCoordinator coordinator = new MatchDuelCoordinator();
    private final MagicSelection selection = new MagicSelection(MAGIC_DECK);
    private GameMatch match;

    private static MagicCardDefinition card(String id, PrintedEffect effect) {
        return new MagicCardDefinition(id, id, "Test card " + id + ".", List.of(effect));
    }

    private static CharacterDefinition fighter(String id, String faction) {
        return new CharacterDefinition(id, id, new CharacterStats(5, 5, 5), Set.of(faction));
    }

    private static CharacterRoster roster(CharacterDefinition... fighters) {
        CharacterRoster roster = new CharacterRoster();
        for (CharacterDefinition fighter : fighters) {
            roster.addCharacter(fighter);
        }
        return roster;
    }

    private static <T extends DuelStep> List<T> steps(DuelResolution result, Class<T> type) {
        return result.steps().stream().filter(type::isInstance).map(type::cast).toList();
    }

    @BeforeEach
    void setUp() {
        match = new GameMatch(MatchMode.QUICK_DUEL, bound -> 0);
    }

    private DuelResolution play(CharacterRoster one, MagicHand handOne, String fighterOne, Stance stanceOne, String magicOne,
                                CharacterRoster two, MagicHand handTwo, String fighterTwo, Stance stanceTwo, String magicTwo,
                                BattlefieldEventDefinition event, RandomSource random) {
        return coordinator.playDuel(match, RULESET, random,
                new DuelCommitment(one, handOne, new DuelChoice(fighterOne, stanceOne), magicOne),
                new DuelCommitment(two, handTwo, new DuelChoice(fighterTwo, stanceTwo), magicTwo), event);
    }

    @Test
    void rosterSynergyCountsConsumedFightersAndBattleOrderFollowsTheOwnPreviousFighterEvenAfterALoss() {
        CharacterRoster ninjas = roster(fighter("n1", "Ninja"), fighter("n2", "Ninja"), fighter("n3", "Ninja"),
                fighter("pirate", "Pirate"), fighter("mage", "Mage"));
        CharacterRoster mages = roster(fighter("m1", "Mage"), fighter("m2", "Mage"), fighter("m3", "Mage"),
                fighter("m4", "Mage"), fighter("m5", "Mage"));
        MagicHand handOne = selection.select(List.of("flame-blade", "iron-fortress"));
        MagicHand handTwo = selection.select(List.of("lightning-dash", "time-snare"));

        // Duel 1: n1 (3 Ninjas drafted: Ninja Pack II +2 SPD) in Speed loses to a Mage in Attack (+4 counter, +1 DEF).
        DuelResolution first = play(ninjas, handOne, "n1", Stance.SPEED, null, mages, handTwo, "m1", Stance.ATTACK,
                null, CALM, NO_RANDOMNESS);
        assertThat(first.playerOne().finalStats()).isEqualTo(new CharacterStats(5, 5, 7));
        assertThat(first.winner()).isEqualTo(PLAYER_TWO);

        // Duel 2: n2 still gets tier II although n1 is consumed.
        DuelResolution second = play(ninjas, handOne, "n2", Stance.ATTACK, null, mages, handTwo, "m2", Stance.ATTACK,
                null, CALM, NO_RANDOMNESS);
        assertThat(second.playerOne().finalStats()).isEqualTo(new CharacterStats(5, 5, 7));
        assertThat(steps(second, DuelStep.StatModified.class)).extracting(s -> s.source().name())
                .contains("Ninja Pack II").doesNotContain("Ninja Pack I");

        // Duel 3: the pirate follows n2 (own previous fighter, a Ninja): Surprise Raid +2 ATK.
        DuelResolution third = play(ninjas, handOne, "pirate", Stance.ATTACK, null, mages, handTwo, "m3", Stance.ATTACK,
                null, CALM, NO_RANDOMNESS);
        assertThat(third.playerOne().finalStats()).isEqualTo(new CharacterStats(7, 5, 5));
        assertThat(steps(third, DuelStep.StatModified.class)).extracting(s -> s.source().type())
                .containsExactly(SourceType.BATTLE_ORDER_SYNERGY, SourceType.BATTLEFIELD_EVENT);
    }

    @Test
    void battleOrderSynergyResetsWithTheNextSetsRoster() {
        CharacterRoster setOne = roster(fighter("n1", "Ninja"), fighter("pirate", "Pirate"), fighter("a", "Mage"),
                fighter("b", "Mage"), fighter("c", "Mage"));
        setOne.playCharacter("n1");
        assertThat(setOne.lastPlayed()).map(CharacterDefinition::getId).contains("n1");

        CharacterRoster setTwo = roster(fighter("n1", "Ninja"), fighter("pirate", "Pirate"), fighter("a", "Mage"),
                fighter("b", "Mage"), fighter("c", "Mage"));
        CharacterRoster mages = roster(fighter("m1", "Mage"), fighter("m2", "Mage"), fighter("m3", "Mage"),
                fighter("m4", "Mage"), fighter("m5", "Mage"));
        DuelResolution firstOfSet = play(setTwo, selection.select(List.of("flame-blade", "iron-fortress")), "pirate",
                Stance.ATTACK, null, mages, selection.select(List.of("lightning-dash", "time-snare")), "m1",
                Stance.ATTACK, null, CALM, NO_RANDOMNESS);

        assertThat(steps(firstOfSet, DuelStep.StatModified.class))
                .noneMatch(s -> s.source().type() == SourceType.BATTLE_ORDER_SYNERGY);
    }

    @Test
    void spellShieldNegatesTheCurseAndBothCommittedCardsAreConsumed() {
        CharacterRoster one = roster(fighter("k1", "Knight"), fighter("k2", "Knight"), fighter("k3", "Knight"),
                fighter("k4", "Knight"), fighter("k5", "Knight"));
        CharacterRoster two = roster(fighter("p1", "Pirate"), fighter("p2", "Pirate"), fighter("p3", "Pirate"),
                fighter("p4", "Pirate"), fighter("p5", "Pirate"));
        MagicHand handOne = selection.select(List.of("spell-shield", "flame-blade"));
        MagicHand handTwo = selection.select(List.of("weakening-curse", "time-snare"));

        DuelResolution result = play(one, handOne, "k1", Stance.ATTACK, "spell-shield", two, handTwo, "p1",
                Stance.ATTACK, "weakening-curse", CALM, NO_RANDOMNESS);

        assertThat(result.playerOne().finalStats()).isEqualTo(new CharacterStats(5, 5, 5));
        assertThat(steps(result, DuelStep.EffectNegated.class)).singleElement()
                .satisfies(n -> assertThat(n.negated().source().id()).isEqualTo("weakening-curse"));
        assertThat(handOne.getPlayedMagicIds()).containsExactly("spell-shield");
        assertThat(handTwo.getPlayedMagicIds()).as("a negated card is still consumed").containsExactly("weakening-curse");
    }

    @Test
    void mirrorCurseAndChaoticBattlefieldSwapCurrentValuesInSourceOrder() {
        CharacterRoster one = roster(new CharacterDefinition("tank", "tank", new CharacterStats(3, 9, 4), Set.of("Knight")),
                fighter("k2", "Knight"), fighter("k3", "Knight"), fighter("k4", "Knight"), fighter("k5", "Knight"));
        CharacterRoster two = roster(fighter("p1", "Pirate"), fighter("p2", "Pirate"), fighter("p3", "Pirate"),
                fighter("p4", "Pirate"), fighter("p5", "Pirate"));

        // The event swaps the tank's ATK/DEF (3/9 -> 9/3), then the opponent's Mirror Curse swaps them back.
        DuelResolution result = play(one, selection.select(List.of("flame-blade", "iron-fortress")), "tank",
                Stance.DEFENSE, null, two, selection.select(List.of("mirror-curse", "time-snare")), "p1", Stance.ATTACK,
                "mirror-curse", CHAOS, NO_RANDOMNESS);

        assertThat(steps(result, DuelStep.StatsSwapped.class)).extracting(s -> s.source().id())
                .containsExactly("chaotic-battlefield", "chaotic-battlefield", "mirror-curse");
        assertThat(result.playerOne().finalStats()).isEqualTo(new CharacterStats(3, 9, 4));
    }

    @Test
    void randomStanceChangeUsesTheInjectedRandomSourceAndIsRecorded() {
        CharacterRoster one = roster(fighter("k1", "Knight"), fighter("k2", "Knight"), fighter("k3", "Knight"),
                fighter("k4", "Knight"), fighter("k5", "Knight"));
        CharacterRoster two = roster(fighter("p1", "Pirate"), fighter("p2", "Pirate"), fighter("p3", "Pirate"),
                fighter("p4", "Pirate"), fighter("p5", "Pirate"));
        List<Integer> bounds = new ArrayList<>();

        DuelResolution result = play(one, selection.select(List.of("flame-blade", "iron-fortress")), "k1", Stance.DEFENSE,
                null, two, selection.select(List.of("confusion", "time-snare")), "p1", Stance.ATTACK, "confusion", CALM,
                bound -> {
                    bounds.add(bound);
                    return 1;
                });

        assertThat(bounds).containsExactly(2);
        assertThat(result.playerOne().submittedStance()).isEqualTo(Stance.DEFENSE);
        assertThat(result.playerOne().finalStance()).isEqualTo(Stance.SPEED);
        assertThat(steps(result, DuelStep.StanceChanged.class)).singleElement()
                .satisfies(change -> assertThat(change.random()).isTrue());
        // Speed is countered by the opponent's Attack: the counter follows the final stance.
        assertThat(result.playerTwo().counterBonus()).isEqualTo(4);
    }

    @Test
    void abilitiesSeeTheRevealedOpponentAndResolveBetweenEventsAndMagic() {
        AbilityDefinition pirateHunter = new AbilityDefinition("pirate-hunter", "Pirate Hunter",
                "+2 ATK against Pirates.", new AbilityCondition.WhenOpponentFaction("Pirate"),
                List.of(new StatChange(EffectTarget.SELF, Stat.ATTACK, 2)));
        CharacterDefinition hunter = new CharacterDefinition("hunter", "Hunter", new CharacterStats(5, 5, 5),
                Set.of("Mage"), List.of(pirateHunter));
        CharacterRoster one = roster(hunter, fighter("a", "Mage"), fighter("b", "Mage"), fighter("c", "Mage"),
                fighter("d", "Mage"));
        CharacterRoster two = roster(fighter("p1", "Pirate"), fighter("p2", "Pirate"), fighter("p3", "Pirate"),
                fighter("p4", "Pirate"), fighter("p5", "Pirate"));

        DuelResolution result = play(one, selection.select(List.of("flame-blade", "iron-fortress")), "hunter",
                Stance.ATTACK, "flame-blade", two, selection.select(List.of("lightning-dash", "time-snare")), "p1",
                Stance.ATTACK, null, CALM, NO_RANDOMNESS);

        assertThat(steps(result, DuelStep.StatModified.class)).extracting(s -> s.source().type())
                .containsExactly(SourceType.BATTLEFIELD_EVENT, SourceType.CHARACTER_ABILITY, SourceType.MAGIC);
        assertThat(result.playerOne().finalStats()).isEqualTo(new CharacterStats(10, 6, 5));
    }

    @Test
    void theMatchesPinnedRulesetIsUsedAndPrototypeOneHasNoSynergies() {
        assertThat(Ruleset.PROTOTYPE_1.synergies().isEmpty()).isTrue();
        CharacterRoster ninjas = roster(fighter("n1", "Ninja"), fighter("n2", "Ninja"), fighter("n3", "Ninja"),
                fighter("n4", "Ninja"), fighter("n5", "Ninja"));
        CharacterRoster mages = roster(fighter("m1", "Mage"), fighter("m2", "Mage"), fighter("m3", "Mage"),
                fighter("m4", "Mage"), fighter("m5", "Mage"));

        DuelResolution withoutSynergies = coordinator.playDuel(match,
                new Ruleset("no-synergies", DuelRules.PROTOTYPE, List.of(CALM, CHAOS, DUSK)), NO_RANDOMNESS,
                new DuelCommitment(ninjas, selection.select(List.of("flame-blade", "iron-fortress")),
                        new DuelChoice("n1", Stance.SPEED), null),
                new DuelCommitment(mages, selection.select(List.of("lightning-dash", "time-snare")),
                        new DuelChoice("m1", Stance.SPEED), null), CALM);

        assertThat(withoutSynergies.playerOne().finalStats()).isEqualTo(new CharacterStats(5, 5, 5));
        assertThat(PlayerSide.values()).hasSize(2);
    }
}
