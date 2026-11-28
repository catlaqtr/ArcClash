package com.arcclash.backend.match.service;

import com.arcclash.backend.TestcontainersConfiguration;
import com.arcclash.backend.game.character.CharacterCatalog;
import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.match.entity.MatchDraftOfferEntity;
import com.arcclash.backend.match.exception.MatchStateConflictException;
import com.arcclash.backend.match.repository.MatchDraftOfferRepository;
import com.arcclash.backend.match.repository.MatchRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
class MatchDraftServiceIntegrationTest {

    @Autowired
    private MatchService matches;
    @Autowired
    private MatchDraftService draft;
    @Autowired
    private MatchDraftPickService picks;
    @Autowired
    private MatchDraftOfferRepository offerRepository;
    @Autowired
    private MatchRepository matchRepository;
    @Autowired
    private CharacterCatalog catalog;

    private UUID draftingMatch(MatchMode mode) {
        UUID id = matches.createMatch(mode);
        matches.startDrafting(id);
        return id;
    }

    @Test
    void repeatedOfferRequestReturnsTheStoredOffer() {
        UUID match = draftingMatch(MatchMode.QUICK_DUEL);

        List<String> first = draft.getOrCreateDraftOffers(match, PlayerSide.PLAYER_ONE, 1, 1);
        List<String> second = draft.getOrCreateDraftOffers(match, PlayerSide.PLAYER_ONE, 1, 1);

        assertThat(first).hasSize(3).doesNotHaveDuplicates();
        assertThat(second).isEqualTo(first);
    }

    @Test
    void fullSetOffersFifteenDistinctCharactersAndPersistsTheRoster() {
        UUID match = draftingMatch(MatchMode.QUICK_DUEL);
        List<String> offered = new ArrayList<>();
        List<String> selected = new ArrayList<>();

        for (int pick = 1; pick <= 5; pick++) {
            List<String> offer = draft.getOrCreateDraftOffers(match, PlayerSide.PLAYER_ONE, 1, pick);
            offered.addAll(offer);
            String choice = offer.get(pick % 3);
            picks.saveDraftPick(match, PlayerSide.PLAYER_ONE, 1, pick, choice);
            selected.add(choice);
        }

        assertThat(offered).hasSize(15);
        assertThat(new HashSet<>(offered)).as("no character is offered twice in a set").hasSize(15);
        CharacterRoster roster = draft.buildRoster(match, PlayerSide.PLAYER_ONE, 1);
        assertThat(roster.getCharacters()).extracting(CharacterDefinition::getId).containsExactlyElementsOf(selected);
        assertThat(roster.isComplete()).isTrue();
        assertThatThrownBy(() -> draft.getOrCreateDraftOffers(match, PlayerSide.PLAYER_ONE, 1, 5))
                .isInstanceOf(MatchStateConflictException.class);
    }

    @Test
    void playersDraftIndependently() {
        UUID match = draftingMatch(MatchMode.QUICK_DUEL);
        List<String> one = draft.getOrCreateDraftOffers(match, PlayerSide.PLAYER_ONE, 1, 1);
        picks.saveDraftPick(match, PlayerSide.PLAYER_ONE, 1, 1, one.getFirst());

        List<String> two = draft.getOrCreateDraftOffers(match, PlayerSide.PLAYER_TWO, 1, 1);

        assertThat(two).hasSize(3);
        assertThat(picks.getSetCharacterIds(match, PlayerSide.PLAYER_TWO, 1)).isEmpty();
        assertThat(picks.getSetCharacterIds(match, PlayerSide.PLAYER_ONE, 1)).containsExactly(one.getFirst());
    }

    @Test
    void setNumberIsBoundedByTheMatchMode() {
        UUID quick = draftingMatch(MatchMode.QUICK_DUEL);
        UUID championship = draftingMatch(MatchMode.CHAMPIONSHIP);

        assertThatThrownBy(() -> draft.getOrCreateDraftOffers(quick, PlayerSide.PLAYER_ONE, 2, 1))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> draft.getOrCreateDraftOffers(championship, PlayerSide.PLAYER_ONE, 4, 1))
                .isInstanceOf(IllegalArgumentException.class);
        assertThat(draft.getOrCreateDraftOffers(championship, PlayerSide.PLAYER_ONE, 3, 1)).hasSize(3);
    }

    @Test
    void pickMustMatchTheCurrentStoredOffer() {
        UUID match = draftingMatch(MatchMode.QUICK_DUEL);

        assertThatThrownBy(() -> picks.saveDraftPick(match, PlayerSide.PLAYER_ONE, 1, 1, "ninja_moon_veil"))
                .as("no offer generated yet").isInstanceOf(MatchStateConflictException.class);

        List<String> offer = draft.getOrCreateDraftOffers(match, PlayerSide.PLAYER_ONE, 1, 1);
        String notOffered = catalog.getStarterDeck().stream().map(CharacterDefinition::getId)
                .filter(id -> !offer.contains(id)).findFirst().orElseThrow();

        assertThatThrownBy(() -> picks.saveDraftPick(match, PlayerSide.PLAYER_ONE, 1, 1, notOffered))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> picks.saveDraftPick(match, PlayerSide.PLAYER_ONE, 1, 2, offer.getFirst()))
                .as("out of order").isInstanceOf(MatchStateConflictException.class);

        picks.saveDraftPick(match, PlayerSide.PLAYER_ONE, 1, 1, offer.getFirst());
        assertThatThrownBy(() -> picks.saveDraftPick(match, PlayerSide.PLAYER_ONE, 1, 1, offer.get(1)))
                .as("pick already made").isInstanceOf(MatchStateConflictException.class);
    }

    @Test
    void draftingRequiresTheDraftingPhase() {
        UUID created = matches.createMatch(MatchMode.QUICK_DUEL);

        assertThatThrownBy(() -> draft.getOrCreateDraftOffers(created, PlayerSide.PLAYER_ONE, 1, 1))
                .isInstanceOf(MatchStateConflictException.class);
    }

    /** V5: the database itself rejects offering a character twice within one set. */
    @Test
    void databaseRejectsOfferingACharacterTwiceInOneSet() {
        UUID match = draftingMatch(MatchMode.QUICK_DUEL);
        List<String> offer = draft.getOrCreateDraftOffers(match, PlayerSide.PLAYER_ONE, 1, 1);
        picks.saveDraftPick(match, PlayerSide.PLAYER_ONE, 1, 1, offer.getFirst());

        MatchDraftOfferEntity repeated = new MatchDraftOfferEntity(matchRepository.getReferenceById(match),
                PlayerSide.PLAYER_ONE, 1, 2, offer.get(1), 1);

        assertThatThrownBy(() -> offerRepository.saveAndFlush(repeated))
                .isInstanceOf(DataIntegrityViolationException.class);
    }
}
