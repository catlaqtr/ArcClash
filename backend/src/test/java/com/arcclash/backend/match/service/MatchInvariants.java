package com.arcclash.backend.match.service;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.match.entity.MatchDraftOfferEntity;
import com.arcclash.backend.match.entity.MatchDraftPickEntity;
import com.arcclash.backend.match.entity.MatchDuelEntity;
import com.arcclash.backend.match.entity.MatchDuelSubmissionEntity;
import com.arcclash.backend.match.entity.MatchEntity;
import com.arcclash.backend.match.entity.MatchEventOfferEntity;
import com.arcclash.backend.match.entity.MatchSetEntity;
import com.arcclash.backend.match.model.MatchStatus;
import com.arcclash.backend.match.repository.MatchDraftOfferRepository;
import com.arcclash.backend.match.repository.MatchDraftPickRepository;
import com.arcclash.backend.match.repository.MatchDuelRepository;
import com.arcclash.backend.match.repository.MatchDuelSubmissionRepository;
import com.arcclash.backend.match.repository.MatchEventOfferRepository;
import com.arcclash.backend.match.repository.MatchMagicSelectionRepository;
import com.arcclash.backend.match.repository.MatchRepository;
import com.arcclash.backend.match.repository.MatchSetRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/** Test helper: checks every LOCKED rule against the stored rows of a match (both players). */
public final class MatchInvariants {
    private final MatchRepository matches;
    private final MatchSetRepository sets;
    private final MatchDraftOfferRepository offers;
    private final MatchDraftPickRepository picks;
    private final MatchMagicSelectionRepository magic;
    private final MatchEventOfferRepository eventOffers;
    private final MatchDuelRepository duels;
    private final MatchDuelSubmissionRepository submissions;

    public MatchInvariants(MatchRepository matches, MatchSetRepository sets, MatchDraftOfferRepository offers,
                           MatchDraftPickRepository picks, MatchMagicSelectionRepository magic,
                           MatchEventOfferRepository eventOffers, MatchDuelRepository duels,
                           MatchDuelSubmissionRepository submissions) {
        this.matches = matches;
        this.sets = sets;
        this.offers = offers;
        this.picks = picks;
        this.magic = magic;
        this.eventOffers = eventOffers;
        this.duels = duels;
        this.submissions = submissions;
    }

    public void assertConsistent(UUID matchId) {
        MatchEntity match = matches.findById(matchId).orElseThrow();
        List<MatchSetEntity> allSets = sets.findAllByMatchIdOrderBySetNumberAsc(matchId);
        List<MatchDraftOfferEntity> allOffers = offers.findAllByMatchIdOrderBySetNumberAscPickNumberAscOptionNumberAsc(matchId);
        List<MatchDraftPickEntity> allPicks = picks.findAllByMatchIdOrderBySetNumberAscPickNumberAsc(matchId);
        List<MatchDuelEntity> allDuels = duels.findAllByMatchIdOrderBySetNumberAscDuelNumberAsc(matchId);
        List<MatchDuelSubmissionEntity> allSubmissions = submissions.findAllByMatchId(matchId);
        List<MatchEventOfferEntity> allEventOffers = eventOffers.findAllByMatchIdOrderBySetNumberAscDuelNumberAscOptionNumberAsc(matchId);

        for (MatchSetEntity set : allSets) {
            int n = set.getSetNumber();
            for (PlayerSide side : PlayerSide.values()) {
                List<String> offered = allOffers.stream().filter(o -> o.getSetNumber() == n && o.getPlayerSide() == side)
                        .map(MatchDraftOfferEntity::getCharacterId).toList();
                List<MatchDraftPickEntity> sidePicks = allPicks.stream()
                        .filter(p -> p.getSetNumber() == n && p.getPlayerSide() == side).toList();
                assertThat(new HashSet<>(offered)).as("no repeated offers in a set").hasSameSizeAs(offered);
                assertThat(sidePicks).hasSizeLessThanOrEqualTo(5);
                assertThat(offered.size()).isIn(sidePicks.size() * 3, sidePicks.size() * 3 + 3);
                for (MatchDraftPickEntity pick : sidePicks) {
                    assertThat(allOffers.stream().filter(o -> o.getSetNumber() == n && o.getPlayerSide() == side
                                    && o.getPickNumber() == pick.getPickNumber()).map(MatchDraftOfferEntity::getCharacterId))
                            .as("pick comes from its offer").contains(pick.getCharacterId());
                }
                List<String> selected = magic.findAllByMatchIdOrderBySetNumberAscSlotAsc(matchId).stream()
                        .filter(m -> m.getSetNumber() == n && m.getPlayerSide() == side).map(m -> m.getMagicId()).toList();
                assertThat(selected.size()).as("0 or 2 magic cards per set").isIn(0, 2);
                Set<String> rosterIds = new HashSet<>();
                sidePicks.forEach(p -> rosterIds.add(p.getCharacterId()));
                List<MatchDuelSubmissionEntity> sideSubmissions = allSubmissions.stream()
                        .filter(s -> s.getSetNumber() == n && s.getPlayerSide() == side).toList();
                for (MatchDuelSubmissionEntity submission : sideSubmissions) {
                    assertThat(rosterIds).as("fighter from own roster").contains(submission.getCharacterId());
                    if (submission.getMagicId() != null) {
                        assertThat(selected).as("magic from own selection").contains(submission.getMagicId());
                    }
                }
                assertThat(sideSubmissions.stream().map(MatchDuelSubmissionEntity::getCharacterId).distinct().count())
                        .as("no fighter twice").isEqualTo(sideSubmissions.size());
                List<String> usedMagic = sideSubmissions.stream().map(MatchDuelSubmissionEntity::getMagicId)
                        .filter(id -> id != null).toList();
                assertThat(new HashSet<>(usedMagic)).as("no magic twice").hasSameSizeAs(usedMagic);
            }

            List<MatchDuelEntity> setDuels = allDuels.stream().filter(d -> d.getSetNumber() == n).toList();
            assertThat(setDuels).hasSizeLessThanOrEqualTo(5);
            int oneWins = 0;
            int twoWins = 0;
            for (MatchDuelEntity duel : setDuels) {
                List<MatchEventOfferEntity> options = allEventOffers.stream()
                        .filter(o -> o.getSetNumber() == n && o.getDuelNumber() == duel.getDuelNumber()).toList();
                assertThat(options.stream().map(MatchEventOfferEntity::getEventId)).as("active event was offered")
                        .contains(duel.getEventId());
                if (duel.getDuelNumber() == 1) {
                    assertThat(options).singleElement().satisfies(o -> assertThat(o.getChooserSide()).isNull());
                } else {
                    MatchDuelEntity previous = setDuels.get(duel.getDuelNumber() - 2);
                    assertThat(options).hasSize(2);
                    assertThat(options).allSatisfy(o -> {
                        assertThat(o.getChooserSide()).as("previous loser chooses").isEqualTo(previous.getWinnerSide().opponent());
                        assertThat(o.getEventId()).as("previous event never re-offered").isNotEqualTo(previous.getEventId());
                    });
                }
                if (duel.isResolved()) {
                    assertThat(allSubmissions.stream().filter(s -> s.getDuelId().equals(duel.getId()))).hasSize(2);
                    if (duel.getWinnerSide() == PlayerSide.PLAYER_ONE) {
                        oneWins++;
                    } else {
                        twoWins++;
                    }
                }
            }
            assertThat(set.getPlayerOneWins()).isEqualTo(oneWins);
            assertThat(set.getPlayerTwoWins()).isEqualTo(twoWins);
            if (set.getWinnerSide() != null) {
                assertThat(Math.max(oneWins, twoWins)).isEqualTo(3);
                assertThat(setDuels.getLast().isResolved()).isTrue();
                assertThat(allEventOffers.stream().filter(o -> o.getSetNumber() == n
                        && o.getDuelNumber() == setDuels.size() + 1)).as("no event offer after the final duel").isEmpty();
            }
        }
        // E8: sets are numbered 1..n without gaps, every set but the last is decided, the match's current
        // set is the last one, and no set starts once a side has won the match.
        int setsToWin = match.getMode().setsToWin();
        assertThat(allSets).as("a match has its sets").isNotEmpty().hasSizeLessThanOrEqualTo(match.getMode().maxSets());
        for (int i = 0; i < allSets.size(); i++) {
            assertThat(allSets.get(i).getSetNumber()).as("set numbers without gaps").isEqualTo(i + 1);
            if (i < allSets.size() - 1) {
                assertThat(allSets.get(i).getWinnerSide()).as("only the last set may be open").isNotNull();
                int decided = i + 1;
                for (PlayerSide side : PlayerSide.values()) {
                    assertThat(allSets.subList(0, decided).stream().filter(s -> s.getWinnerSide() == side).count())
                            .as("no set after a side won %d", setsToWin).isLessThan(setsToWin);
                }
            }
        }
        assertThat(match.getCurrentSetNumber()).as("the current set is the last one").isEqualTo(allSets.size());
        if (match.getStatus() == MatchStatus.MATCH_COMPLETE) {
            assertThat(match.getWinnerSide()).isNotNull();
            long setsWon = allSets.stream().filter(s -> s.getWinnerSide() == match.getWinnerSide()).count();
            assertThat(setsWon).isEqualTo(setsToWin);
            assertThat(allSets.getLast().getWinnerSide()).as("the deciding set is the last one")
                    .isEqualTo(match.getWinnerSide());
            assertThat(allSets.size()).isBetween(setsToWin, match.getMode().maxSets());
        } else if (match.getStatus() != MatchStatus.LEGACY) {
            for (PlayerSide side : PlayerSide.values()) {
                assertThat(allSets.stream().filter(s -> s.getWinnerSide() == side).count())
                        .as("an unfinished match has no match winner yet").isLessThan(setsToWin);
            }
            assertThat(allSets.getLast().getWinnerSide()).as("an unfinished match plays its last set").isNull();
        }
    }
}
