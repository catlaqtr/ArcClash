package com.arcclash.backend.game.character;

import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.rules.RuleViolation;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static com.arcclash.backend.game.rules.RuleAssertions.assertViolation;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DraftSystemTest {

    private static List<CharacterDefinition> deck() {
        List<CharacterDefinition> deck = new ArrayList<>();
        for (int i = 1; i <= 21; i++) {
            deck.add(new CharacterDefinition("char" + i, "Character " + i, new CharacterStats(5, 5, 5), Set.of("Knight")));
        }
        return deck;
    }

    /** Drafts a full set picking the given option index each time; returns every offered id. */
    private static List<String> draftFullSet(DraftSystem draft, int optionToPick) {
        List<String> offered = new ArrayList<>();
        for (int pick = 0; pick < DraftSystem.PICKS_PER_SET; pick++) {
            List<CharacterDefinition> offer = draft.draft();
            assertThat(offer).hasSize(DraftSystem.OFFER_SIZE);
            offer.forEach(character -> offered.add(character.getId()));
            draft.choice(offer.get(optionToPick).getId());
        }
        return offered;
    }

    /** LOCKED: 15 offered (all distinct), 5 selected, 10 rejected, 6 never offered. */
    @Test
    void everySetOffersFifteenDistinctCardsAcrossFivePicks() {
        for (long seed = 0; seed < 1_000; seed++) {
            CharacterRoster roster = new CharacterRoster();
            DraftSystem draft = new DraftSystem(deck(), roster, new SeededRandomSource(seed));

            List<String> offered = draftFullSet(draft, (int) (seed % 3));

            Set<String> distinctOffered = new HashSet<>(offered);
            Set<String> selected = new HashSet<>();
            roster.getCharacters().forEach(character -> selected.add(character.getId()));
            assertThat(offered).as("seed %d", seed).hasSize(15);
            assertThat(distinctOffered).as("seed %d: no card is offered twice in a set", seed).hasSize(15);
            assertThat(selected).hasSize(5);
            assertThat(distinctOffered).containsAll(selected);
            assertThat(distinctOffered.size() - selected.size()).as("rejected").isEqualTo(10);
            assertThat(21 - distinctOffered.size()).as("never offered").isEqualTo(6);
            assertThat(roster.isComplete()).isTrue();
        }
    }

    @Test
    void rejectedCardsNeverReturnInTheSameSet() {
        DraftSystem draft = new DraftSystem(deck(), new CharacterRoster(), new SeededRandomSource(99));
        List<CharacterDefinition> first = draft.draft();
        draft.choice(first.getFirst().getId());
        Set<String> rejected = Set.of(first.get(1).getId(), first.get(2).getId());

        for (int pick = 2; pick <= 5; pick++) {
            List<CharacterDefinition> offer = draft.draft();
            assertThat(offer).extracting(CharacterDefinition::getId).doesNotContainAnyElementsOf(rejected);
            draft.choice(offer.getFirst().getId());
        }
    }

    /** Championship: each set is a fresh draft from the full 21-card deck. */
    @Test
    void newSetIsAFreshDraftFromTheFullDeck() {
        int setOnePicksOfferedAgain = 0;
        for (long seed = 0; seed < 200; seed++) {
            CharacterRoster setOne = new CharacterRoster();
            DraftSystem draft = new DraftSystem(deck(), setOne, new SeededRandomSource(seed));
            draftFullSet(draft, 0);
            Set<String> setOnePicks = new HashSet<>();
            setOne.getCharacters().forEach(character -> setOnePicks.add(character.getId()));

            CharacterRoster setTwo = new CharacterRoster();
            draft.startNewSet(setTwo);
            assertThat(draft.getOfferedThisSet()).isEmpty();
            List<String> offered = draftFullSet(draft, 0);

            assertThat(new HashSet<>(offered)).hasSize(15);
            assertThat(setTwo.isComplete()).isTrue();
            setOnePicksOfferedAgain += (int) offered.stream().filter(setOnePicks::contains).count();
        }
        assertThat(setOnePicksOfferedAgain).as("set-1 picks must be eligible again in set 2").isPositive();
    }

    @Test
    void choiceMustComeFromTheCurrentOffer() {
        DraftSystem draft = new DraftSystem(deck(), new CharacterRoster(), new SeededRandomSource(1));
        assertThatThrownBy(() -> draft.choice("char1")).isInstanceOf(IllegalStateException.class);

        List<CharacterDefinition> offer = draft.draft();
        String notOffered = deck().stream().map(CharacterDefinition::getId)
                .filter(id -> offer.stream().noneMatch(c -> c.getId().equals(id))).findFirst().orElseThrow();

        assertViolation(() -> draft.choice(notOffered), RuleViolation.CHARACTER_NOT_OFFERED);
        assertThat(draft.getCurrentOffer()).isEqualTo(offer);
    }

    @Test
    void offerCannotBeRerolledWhilePending() {
        DraftSystem draft = new DraftSystem(deck(), new CharacterRoster(), new SeededRandomSource(1));
        draft.draft();
        assertThatThrownBy(draft::draft).isInstanceOf(IllegalStateException.class);
    }

    @Test
    void noSixthPick() {
        DraftSystem draft = new DraftSystem(deck(), new CharacterRoster(), new SeededRandomSource(1));
        draftFullSet(draft, 1);
        assertThatThrownBy(draft::draft).isInstanceOf(IllegalStateException.class);
    }

    @Test
    void newSetRequiresACompleteRosterAndAnEmptyNewRoster() {
        DraftSystem draft = new DraftSystem(deck(), new CharacterRoster(), new SeededRandomSource(1));
        assertThatThrownBy(() -> draft.startNewSet(new CharacterRoster())).isInstanceOf(IllegalStateException.class);

        draftFullSet(draft, 0);
        CharacterRoster notEmpty = new CharacterRoster();
        notEmpty.addCharacter(deck().getFirst());
        assertThatThrownBy(() -> draft.startNewSet(notEmpty)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void deckMustHaveTwentyOneDistinctCharacters() {
        List<CharacterDefinition> twenty = deck().subList(0, 20);
        assertThatThrownBy(() -> new DraftSystem(twenty, new CharacterRoster(), bound -> 0))
                .isInstanceOf(IllegalArgumentException.class);

        List<CharacterDefinition> duplicate = new ArrayList<>(deck());
        duplicate.set(20, duplicate.getFirst());
        assertThatThrownBy(() -> new DraftSystem(duplicate, new CharacterRoster(), bound -> 0))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void resumedDraftExcludesEverythingOfferedEarlierInTheSet() {
        List<CharacterDefinition> deck = deck();
        CharacterRoster roster = new CharacterRoster();
        roster.addCharacter(deck.get(0));
        roster.addCharacter(deck.get(3));
        List<String> offered = List.of("char1", "char2", "char3", "char4", "char5", "char6");

        for (long seed = 0; seed < 100; seed++) {
            DraftSystem resumed = DraftSystem.resume(deck, copy(roster), offered, new SeededRandomSource(seed));
            assertThat(resumed.draft()).extracting(CharacterDefinition::getId).doesNotContainAnyElementsOf(offered);
        }
    }

    @Test
    void resumeRejectsInconsistentState() {
        List<CharacterDefinition> deck = deck();
        CharacterRoster onePick = new CharacterRoster();
        onePick.addCharacter(deck.getFirst());

        assertThatThrownBy(() -> DraftSystem.resume(deck, copy(onePick), List.of("char1", "char2"), bound -> 0))
                .as("offer count must be 3 per completed pick").isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> DraftSystem.resume(deck, copy(onePick), List.of("char2", "char3", "char4"), bound -> 0))
                .as("picked card must have been offered").isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> DraftSystem.resume(deck, copy(onePick), List.of("char1", "char1", "char2"), bound -> 0))
                .as("no duplicate offers").isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> DraftSystem.resume(deck, copy(onePick), List.of("char1", "x", "y"), bound -> 0))
                .as("offers must come from the deck").isInstanceOf(IllegalArgumentException.class);
    }

    private static CharacterRoster copy(CharacterRoster source) {
        CharacterRoster copy = new CharacterRoster();
        source.getCharacters().forEach(copy::addCharacter);
        return copy;
    }

    @Test
    void resumeWithPendingOfferValidatesTheChoiceAgainstTheStoredOffer() {
        List<CharacterDefinition> deck = deck();
        CharacterRoster roster = new CharacterRoster();
        roster.addCharacter(deck.get(0));
        DraftSystem draft = DraftSystem.resumeWithPendingOffer(deck, roster, List.of("char1", "char2", "char3"),
                List.of("char4", "char5", "char6"), bound -> 0);

        assertViolation(() -> draft.choice("char2"), RuleViolation.CHARACTER_NOT_OFFERED);
        draft.choice("char5");
        assertThat(roster.getCharacters()).extracting(CharacterDefinition::getId).containsExactly("char1", "char5");
        assertThat(draft.draft()).extracting(CharacterDefinition::getId)
                .doesNotContainAnyElementsOf(List.of("char1", "char2", "char3", "char4", "char5", "char6"));
    }

    @Test
    void resumeWithPendingOfferRejectsInconsistentState() {
        List<CharacterDefinition> deck = deck();
        assertThatThrownBy(() -> DraftSystem.resumeWithPendingOffer(deck, new CharacterRoster(), List.of(),
                List.of("char1", "char2"), bound -> 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> DraftSystem.resumeWithPendingOffer(deck, new CharacterRoster(), List.of(),
                List.of("char1", "char1", "char2"), bound -> 0)).isInstanceOf(IllegalArgumentException.class);
    }
}
