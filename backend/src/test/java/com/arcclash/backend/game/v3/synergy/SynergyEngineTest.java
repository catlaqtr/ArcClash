package com.arcclash.backend.game.v3.synergy;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.v3.SyntheticExpansion;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SourceKind;
import com.arcclash.backend.game.v3.model.SynergyShape;
import com.arcclash.backend.game.v3.model.SynergyShape.Tier;
import com.arcclash.backend.game.v3.model.Target;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.TreeMap;

import static com.arcclash.backend.game.v3.V3.always;
import static com.arcclash.backend.game.v3.V3.power;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** The synergy rules of specification 9 and 10, on the complete synthetic expansion and small catalogs. */
class SynergyEngineTest {

    private static final SynergyCatalog COMPLETE = SynergyCatalog.from(SyntheticExpansion.ruleset());
    private static final List<String> FACTIONS = SyntheticExpansion.FACTIONS;

    private static SynergySelection select(List<String> roster, List<String> previous, String fighter) {
        return SynergyEngine.select(COMPLETE, roster, history(previous), fighter);
    }

    private static List<HistoryEntry> history(List<String> factions) {
        List<HistoryEntry> history = new ArrayList<>();
        for (int i = 0; i < factions.size(); i++) {
            history.add(new HistoryEntry(factions.get(i), Stance.ATTACK, i % 2 == 0 ? DuelResult.WON : DuelResult.LOST));
        }
        return history;
    }

    private static Optional<SynergyShape> shape(Optional<ShapedSynergy> synergy) {
        return synergy.map(ShapedSynergy::shape);
    }

    private static ShapedSynergy shaped(String id, SynergyShape shape) {
        SourceKind kind = shape.sourceKind();
        return new ShapedSynergy(SourceDefinition.of(id, id, kind, always(power(Target.SELF, 1))), shape);
    }

    @Nested
    class FactionTiers {

        @Test
        void everyThresholdSelectsExactlyItsTier() {
            List<String> others = List.of("Knight", "Mage", "Mech", "Spirit");
            Map<Integer, Optional<Tier>> expected = Map.of(1, Optional.empty(), 2, Optional.of(Tier.I),
                    3, Optional.of(Tier.II), 4, Optional.of(Tier.II), 5, Optional.of(Tier.III));
            for (int count = 1; count <= 5; count++) {
                List<String> roster = new ArrayList<>(Collections.nCopies(count, "Ninja"));
                roster.addAll(others.subList(0, 5 - count));
                SynergySelection selection = select(roster, List.of(), "Ninja");
                assertThat(shape(selection.tier())).as("%d Ninja", count)
                        .isEqualTo(expected.get(count).map(tier -> new SynergyShape.FactionTier("Ninja", tier)));
                assertThat(selection.active().stream().filter(s -> s.shape() instanceof SynergyShape.FactionTier))
                        .as("only the highest tier").hasSizeLessThanOrEqualTo(1);
            }
        }

        @Test
        void consumedFightersStillCount() {
            List<String> roster = List.of("Ninja", "Ninja", "Ninja", "Knight", "Mage");
            SynergySelection fresh = select(roster, List.of(), "Ninja");
            SynergySelection afterTwoNinjasPlayed = select(roster, List.of("Ninja", "Ninja"), "Ninja");

            assertThat(shape(fresh.tier())).contains(new SynergyShape.FactionTier("Ninja", Tier.II));
            assertThat(afterTwoNinjasPlayed.tier()).isEqualTo(fresh.tier());
        }

        @Test
        void aTierAppliesOnlyToAFighterOfItsFaction() {
            SynergySelection pirate = select(List.of("Ninja", "Ninja", "Ninja", "Pirate", "Knight"), List.of(), "Pirate");

            assertThat(pirate.tier()).isEmpty();
        }

        @Test
        void incompleteContentNeverFailsSelectionItOnlySelectsWhatExists() {
            // Development content: one side of one partnership, one pair, nothing else.
            SynergyCatalog partial = SynergyCatalog.of(List.of(
                    shaped("ninja-side", new SynergyShape.Partnership("Ninja", "Pirate", "Ninja")),
                    shaped("ninja-pirate", new SynergyShape.Pair("Ninja", "Pirate"))));
            List<String> roster = List.of("Ninja", "Ninja", "Pirate", "Pirate", "Knight");

            assertThat(SynergyEngine.select(partial, roster, List.of(), "Ninja").partnership().map(ShapedSynergy::id))
                    .contains("ninja-side");
            assertThat(SynergyEngine.select(partial, roster, List.of(), "Pirate").partnership())
                    .as("the missing Pirate side is not replaced by the Ninja side").isEmpty();
            assertThat(SynergyEngine.select(partial, roster, history(List.of("Knight", "Ninja")), "Pirate").battleOrder()
                    .map(ShapedSynergy::id)).as("no chain written: the pair applies").contains("ninja-pirate");
            for (String a : FACTIONS) {
                for (String b : FACTIONS) {
                    for (String c : FACTIONS) {
                        assertThat(SynergyEngine.select(SynergyCatalog.EMPTY, List.of(a, b, c), history(List.of(a, b)), c))
                                .isEqualTo(SynergySelection.NONE);
                    }
                }
            }
        }

        @Test
        void aMissingTierDefinitionGivesNothing() {
            SynergyCatalog onlyTierOne = SynergyCatalog.of(List.of(shaped("t1", new SynergyShape.FactionTier("Ninja", Tier.I))));

            assertThat(SynergyEngine.select(onlyTierOne, List.of("Ninja", "Ninja", "Ninja"), List.of(), "Ninja").tier())
                    .as("tier II reached, only tier I written: the lower tier does not stand in").isEmpty();
        }
    }

    @Nested
    class Partnerships {

        @Test
        void twoOfEachPartnerFactionActivateItForBothFactionsOnly() {
            List<String> roster = List.of("Ninja", "Ninja", "Pirate", "Pirate", "Knight");

            assertThat(shape(select(roster, List.of(), "Ninja").partnership()))
                    .contains(new SynergyShape.Partnership("Ninja", "Pirate", "Ninja"));
            assertThat(shape(select(roster, List.of(), "Pirate").partnership()))
                    .contains(new SynergyShape.Partnership("Ninja", "Pirate", "Pirate"));
            assertThat(select(roster, List.of(), "Knight").partnership()).as("not a participating faction").isEmpty();
        }

        @Test
        void itStacksWithTheTier() {
            SynergySelection ninja = select(List.of("Ninja", "Ninja", "Ninja", "Pirate", "Pirate"), List.of(), "Ninja");

            assertThat(shape(ninja.tier())).contains(new SynergyShape.FactionTier("Ninja", Tier.II));
            assertThat(shape(ninja.partnership())).contains(new SynergyShape.Partnership("Ninja", "Pirate", "Ninja"));
            assertThat(ninja.sources()).hasSize(2);
        }

        @Test
        void oneFighterOfAFactionIsNotEnough() {
            assertThat(select(List.of("Ninja", "Ninja", "Pirate", "Knight", "Mage"), List.of(), "Ninja").partnership())
                    .isEmpty();
        }

        @Test
        void unrelatedFactionsGetNoPartnershipBonus() {
            // Celestial and Demon are deliberately not partners (specification 9.3).
            List<String> roster = List.of("Celestial", "Celestial", "Demon", "Demon", "Ninja");

            assertThat(select(roster, List.of(), "Celestial").partnership()).isEmpty();
            assertThat(select(roster, List.of(), "Demon").partnership()).isEmpty();
        }
    }

    @Nested
    class BattleOrder {

        private final SynergyCatalog oneWay = SynergyCatalog.of(List.of(shaped("ninja-pirate",
                new SynergyShape.Pair("Ninja", "Pirate"))));

        @Test
        void pairsAreDirectional() {
            List<String> roster = List.of("Ninja", "Pirate", "Knight", "Mage", "Mech");

            assertThat(SynergyEngine.select(oneWay, roster, history(List.of("Ninja")), "Pirate").battleOrder()).isPresent();
            assertThat(SynergyEngine.select(oneWay, roster, history(List.of("Pirate")), "Ninja").battleOrder()).isEmpty();
        }

        @Test
        void thePreviousFighterCountsWhateverItsResult() {
            List<String> roster = List.of("Ninja", "Pirate", "Knight", "Mage", "Mech");
            for (DuelResult result : DuelResult.values()) {
                List<HistoryEntry> history = List.of(new HistoryEntry("Ninja", Stance.SPEED, result));
                assertThat(SynergyEngine.select(oneWay, roster, history, "Pirate").battleOrder()).as("%s", result)
                        .isPresent();
            }
        }

        @Test
        void theFirstDuelOfASetHasNoBattleOrder() {
            assertThat(select(List.of("Ninja", "Ninja", "Ninja", "Knight", "Mage"), List.of(), "Ninja").battleOrder())
                    .isEmpty();
        }

        @Test
        void aChainNeedsTwoPreviousDuels() {
            SynergySelection second = select(List.of("Ninja", "Ninja", "Ninja", "Knight", "Mage"), List.of("Ninja"),
                    "Ninja");

            assertThat(shape(second.battleOrder())).contains(new SynergyShape.Pair("Ninja", "Ninja"));
            assertThat(second.chainApplies()).isFalse();
        }

        @Test
        void aSameFactionChainReplacesItsPair() {
            SynergySelection third = select(List.of("Ninja", "Ninja", "Ninja", "Knight", "Mage"),
                    List.of("Ninja", "Ninja"), "Ninja");

            assertThat(shape(third.battleOrder())).contains(new SynergyShape.Chain("Ninja", "Ninja", "Ninja"));
            assertThat(shape(third.replacedPair())).contains(new SynergyShape.Pair("Ninja", "Ninja"));
            assertThat(third.sources()).extracting(SourceDefinition::id).doesNotContain("syn-pair-ninja-ninja")
                    .contains("syn-chain-ninja-ninja-ninja");
        }

        @Test
        void twoAndThreeFactionChainsMatchInTheirOrder() {
            for (SynergyShape.Chain chain : SyntheticExpansion.chains()) {
                List<String> roster = new ArrayList<>(List.of(chain.first(), chain.second(), chain.third()));
                SynergySelection selection = select(roster, List.of(chain.first(), chain.second()), chain.third());
                assertThat(shape(selection.battleOrder())).as("%s", chain).contains(chain);
            }
            SynergyShape.Chain mixed = SyntheticExpansion.chains().stream().filter(c -> c.distinctFactions() == 3)
                    .findFirst().orElseThrow();
            SynergySelection reversed = select(List.of(mixed.first(), mixed.second(), mixed.third()),
                    List.of(mixed.third(), mixed.second()), mixed.first());
            assertThat(reversed.chainApplies()).as("order matters").isFalse();
        }

        @Test
        void aChainWithoutAPairForItsLastTwoFactionsSimplyApplies() {
            SynergyCatalog chainOnly = SynergyCatalog.of(List.of(shaped("abc",
                    new SynergyShape.Chain("Ninja", "Knight", "Mage"))));

            SynergySelection selection = SynergyEngine.select(chainOnly, List.of("Ninja", "Knight", "Mage"),
                    history(List.of("Ninja", "Knight")), "Mage");

            assertThat(selection.chainApplies()).isTrue();
            assertThat(selection.replacedPair()).isEmpty();
        }

        @Test
        void onlyTheTwoMostRecentDuelsFormAChain() {
            SynergySelection late = select(List.of("Mage", "Ninja", "Ninja", "Ninja", "Knight"),
                    List.of("Mage", "Ninja", "Ninja"), "Ninja");

            assertThat(late.chainApplies()).isTrue();
        }

        @Test
        void historyIsTheCurrentSetsOnly() {
            List<String> roster = List.of("Ninja", "Ninja", "Ninja", "Knight", "Mage");

            assertThat(select(roster, List.of("Ninja", "Ninja"), "Ninja").battleOrder()).isPresent();
            assertThat(select(roster, List.of(), "Ninja").battleOrder()).as("a new set starts without history").isEmpty();
        }
    }

    @Nested
    class Guards {

        @Test
        void inputsOutsideTheRulesAreProgrammingErrors() {
            assertThatThrownBy(() -> select(Collections.nCopies(6, "Ninja"), List.of(), "Ninja"))
                    .isInstanceOf(IllegalArgumentException.class);
            assertThatThrownBy(() -> select(List.of("Ninja", "Ninja"), List.of(), "Pirate"))
                    .isInstanceOf(IllegalArgumentException.class);
            assertThatThrownBy(() -> select(List.of("Ninja"), Collections.nCopies(5, "Ninja"), "Ninja"))
                    .isInstanceOf(IllegalArgumentException.class);
            assertThatThrownBy(() -> SynergyCatalog.of(List.of(shaped("a", new SynergyShape.Pair("Ninja", "Ninja")),
                    shaped("b", new SynergyShape.Pair("Ninja", "Ninja"))))).isInstanceOf(IllegalArgumentException.class);
            assertThatThrownBy(() -> new ShapedSynergy(SourceDefinition.of("x", "x", SourceKind.ROSTER_SYNERGY,
                    always(power(Target.SELF, 1))), new SynergyShape.Pair("Ninja", "Ninja")))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }

    @Nested
    class Exhaustive {

        /**
         * Every legal five-fighter faction composition (multisets of five out of twelve factions:
         * C(16, 5) = 4,368), every faction of it as the committed fighter.
         */
        @Test
        void everyFiveFighterCompositionSelectsTheRightRosterSynergies() {
            List<List<String>> compositions = new ArrayList<>();
            compositions(new ArrayList<>(), 0, compositions);
            assertThat(compositions).hasSize(4368);

            int partnerships = 0;
            for (List<String> roster : compositions) {
                Map<String, Integer> counts = new TreeMap<>();
                roster.forEach(f -> counts.merge(f, 1, Integer::sum));
                List<String> twoOrMore = counts.entrySet().stream().filter(e -> e.getValue() >= 2).map(Map.Entry::getKey)
                        .toList();
                assertThat(twoOrMore).as("at most two factions reach two fighters").hasSizeLessThanOrEqualTo(2);
                boolean qualifies = twoOrMore.size() == 2
                        && SyntheticExpansion.MAP.arePartners(twoOrMore.get(0), twoOrMore.get(1));
                Set<String> partnershipKeys = new HashSet<>();
                for (String fighter : counts.keySet()) {
                    SynergySelection selection = select(roster, List.of(), fighter);
                    Optional<Tier> tier = Tier.forCount(counts.get(fighter));
                    assertThat(shape(selection.tier())).as("%s %s", roster, fighter)
                            .isEqualTo(tier.map(t -> new SynergyShape.FactionTier(fighter, t)));
                    boolean participates = qualifies && twoOrMore.contains(fighter);
                    assertThat(selection.partnership().isPresent()).as("%s %s", roster, fighter).isEqualTo(participates);
                    selection.partnership().ifPresent(p -> {
                        SynergyShape.Partnership shape = (SynergyShape.Partnership) p.shape();
                        assertThat(shape.beneficiary()).isEqualTo(fighter);
                        partnershipKeys.add(shape.key());
                    });
                    assertThat(selection.battleOrder()).isEmpty();
                }
                assertThat(partnershipKeys).as("at most one partnership per roster").hasSizeLessThanOrEqualTo(1);
                if (qualifies) {
                    partnerships++;
                }
            }
            assertThat(partnerships).as("compositions with a partnership").isPositive();
        }

        private void compositions(List<String> current, int from, List<List<String>> out) {
            if (current.size() == 5) {
                out.add(List.copyOf(current));
                return;
            }
            for (int i = from; i < FACTIONS.size(); i++) {
                current.add(FACTIONS.get(i));
                compositions(current, i, out);
                current.removeLast();
            }
        }

        /** Every sequence of one, two and three factions: 12 + 144 + 1,728 cases. */
        @Test
        void everyBattleOrderSequenceSelectsItsPairOrChain() {
            Set<SynergyShape.Chain> chains = new HashSet<>(SyntheticExpansion.chains());
            for (String c : FACTIONS) {
                assertThat(select(List.of(c), List.of(), c).battleOrder()).isEmpty();
                for (String b : FACTIONS) {
                    Optional<SynergyShape> pair = b.equals(c) || SyntheticExpansion.MAP.arePartners(b, c)
                            ? Optional.of(new SynergyShape.Pair(b, c)) : Optional.empty();
                    assertThat(shape(select(List.of(b, c), List.of(b), c).battleOrder())).as("%s %s", b, c).isEqualTo(pair);
                    for (String a : FACTIONS) {
                        SynergySelection selection = select(List.of(a, b, c), List.of(a, b), c);
                        SynergyShape.Chain chain = new SynergyShape.Chain(a, b, c);
                        if (chains.contains(chain)) {
                            assertThat(shape(selection.battleOrder())).as("%s", chain).contains(chain);
                            assertThat(shape(selection.replacedPair())).isEqualTo(pair);
                        } else {
                            assertThat(shape(selection.battleOrder())).as("%s", chain).isEqualTo(pair);
                            assertThat(selection.replacedPair()).isEmpty();
                        }
                    }
                }
            }
        }
    }

    @Nested
    class Determinism {

        @Test
        void theSelectionNeverDependsOnTheOrderOfTheContent() {
            List<ShapedSynergy> shuffled = new ArrayList<>(COMPLETE.synergies());
            Collections.shuffle(shuffled, new Random(7));
            SynergyCatalog reordered = SynergyCatalog.of(shuffled);
            List<String> roster = List.of("Ninja", "Ninja", "Pirate", "Pirate", "Pirate");
            List<String> rosterReordered = List.of("Pirate", "Ninja", "Pirate", "Ninja", "Pirate");

            for (String fighter : List.of("Ninja", "Pirate")) {
                SynergySelection a = select(roster, List.of("Pirate", "Ninja"), fighter);
                SynergySelection b = SynergyEngine.select(reordered, rosterReordered, history(List.of("Pirate", "Ninja")),
                        fighter);
                assertThat(b).isEqualTo(a);
            }
        }
    }

    @Nested
    class Previews {

        private final List<CharacterCard> roster = List.of(card("Ninja", 1), card("Ninja", 2), card("Ninja", 3),
                card("Pirate", 1), card("Pirate", 2));

        private CharacterCard card(String faction, int index) {
            String id = SyntheticExpansion.characterId(faction, index);
            return SyntheticExpansion.ruleset().character(id).orElseThrow();
        }

        @Test
        void thePreviewShowsTheOwnRosterSynergiesAndWhatEachRemainingFighterWouldGet() {
            List<CharacterCard> remaining = List.of(roster.get(1), roster.get(3));
            SynergyPreview preview = SynergyPreview.forOwner(COMPLETE, roster, history(List.of("Ninja", "Pirate", "Ninja")),
                    remaining);

            assertThat(preview.rosterSynergies()).extracting(ShapedSynergy::shape).containsExactlyInAnyOrder(
                    new SynergyShape.FactionTier("Ninja", Tier.II), new SynergyShape.FactionTier("Pirate", Tier.I),
                    new SynergyShape.Partnership("Ninja", "Pirate", "Ninja"),
                    new SynergyShape.Partnership("Ninja", "Pirate", "Pirate"));
            assertThat(preview.nextDuel()).containsOnlyKeys(roster.get(1).id(), roster.get(3).id());
            assertThat(shape(preview.nextDuel().get(roster.get(3).id()).battleOrder()))
                    .contains(new SynergyShape.Pair("Ninja", "Pirate"));
        }

        @Test
        void aPreviewIsBuiltFromTheOwnersFightersOnly() {
            CharacterCard stranger = SyntheticExpansion.ruleset().character(SyntheticExpansion.characterId("Mage", 1))
                    .orElseThrow();

            assertThatThrownBy(() -> SynergyPreview.forOwner(COMPLETE, roster, List.of(), List.of(stranger)))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }
}
