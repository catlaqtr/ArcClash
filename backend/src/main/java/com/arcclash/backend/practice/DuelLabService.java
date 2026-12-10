package com.arcclash.backend.practice;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.rules.GameRuleException;
import com.arcclash.backend.game.rules.RuleViolation;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.DuelSetupV3;
import com.arcclash.backend.game.v3.engine.FighterResultV3;
import com.arcclash.backend.game.v3.engine.ResolutionV3;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.match.QuickDuelRulesV3;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.game.v3.synergy.SynergyEngine;
import com.arcclash.backend.match.error.MatchProblem;
import com.arcclash.backend.match.error.MatchProblemException;
import com.arcclash.backend.match.snapshot.ContractV3Codec;
import com.arcclash.backend.match.view.ExpansionViewAssembler;
import com.arcclash.backend.match.view.ExpansionViews;
import com.arcclash.backend.match.view.MatchView.DuelResultView;
import com.arcclash.backend.ruleset.development.DevelopmentContent;
import com.arcclash.backend.ruleset.development.DevelopmentPack;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * The Duel Lab (expansion specification 13.3, Q-17): resolves one configured duel with the real,
 * authoritative contract-v3 engine and synergy rules and returns the normal resolution and
 * explanation. <b>Stateless:</b> it has no repository and writes nothing, so a practice duel never
 * creates a match, touches match history or counts anywhere. Faction and selection rules apply as in
 * real play. In E4 only development rulesets exist under contract v3, so the Lab needs development
 * content to be enabled.
 */
@Service
public class DuelLabService {
    private static final ObjectMapper MAPPER = JsonMapper.builder().build();

    private final DevelopmentContent development;
    private final RandomSource random;
    private final ContractV3Codec codec;
    private final DuelEngineV3 engine = new DuelEngineV3();

    public DuelLabService(DevelopmentContent development, RandomSource random, ContractV3Codec codec) {
        this.development = development;
        this.random = random;
        this.codec = codec;
    }

    public DuelLabResult resolve(DuelLabRequest request) {
        DevelopmentPack pack = development.pack(request.ruleset())
                .orElseThrow(() -> new MatchProblemException(MatchProblem.DEVELOPMENT_CONTENT_UNAVAILABLE));
        ContentRuleset ruleset = pack.ruleset();
        SynergyCatalog catalog = SynergyCatalog.from(ruleset);
        SourceDefinition event = ruleset.event(request.eventId())
                .orElseThrow(() -> new PracticeSetupException("The event is not part of this ruleset."));

        List<CharacterCard> rosterOne = roster(ruleset, request.playerOne(), "Player one");
        List<CharacterCard> rosterTwo = roster(ruleset, request.playerTwo(), "Player two");
        List<DuelLabRequest.HistoryDuel> history = request.historyOrEmpty();
        List<HistoryEntry> historyOne = new ArrayList<>();
        List<HistoryEntry> historyTwo = new ArrayList<>();
        Set<String> playedOne = new HashSet<>();
        Set<String> playedTwo = new HashSet<>();
        int winsOne = 0;
        int winsTwo = 0;
        for (DuelLabRequest.HistoryDuel duel : history) {
            if (winsOne == 3 || winsTwo == 3) {
                throw new PracticeSetupException("The history continues after a side has won the set (three wins).");
            }
            historyOne.add(entry(ruleset, rosterOne, playedOne, duel.playerOne(), duel.winner() == PlayerSide.PLAYER_ONE,
                    "Player one"));
            historyTwo.add(entry(ruleset, rosterTwo, playedTwo, duel.playerTwo(), duel.winner() == PlayerSide.PLAYER_TWO,
                    "Player two"));
            if (duel.winner() == PlayerSide.PLAYER_ONE) {
                winsOne++;
            } else {
                winsTwo++;
            }
        }
        if (winsOne == 3 || winsTwo == 3) {
            throw new PracticeSetupException("A side has already won the set (three wins): no further duel is played.");
        }

        QuickDuelRulesV3.Commitment one = commitment(ruleset, event, rosterOne, playedOne, request.playerOne());
        QuickDuelRulesV3.Commitment two = commitment(ruleset, event, rosterTwo, playedTwo, request.playerTwo());
        SideSetup sideOne = QuickDuelRulesV3.side(catalog, one, rosterOne, historyOne, winsOne);
        SideSetup sideTwo = QuickDuelRulesV3.side(catalog, two, rosterTwo, historyTwo, winsTwo);
        int duelNumber = history.size() + 1;
        long seed = request.seed() != null ? request.seed() : newSeed();
        ResolutionV3 resolution = engine.resolve(new DuelSetupV3(ruleset.counterBonus(), event, sideOne, sideTwo, duelNumber,
                request.priorityHolder()), new SeededRandomSource(seed));

        String stored = codec.writeResolution(event.id(), duelNumber, resolution);
        DuelResultView duel = new DuelResultView(1, duelNumber, ExpansionViews.event(event), resolution.winner(),
                resolution.tieBreak(),
                ExpansionViewAssembler.sideView(ruleset, resolution.playerOne(), request.playerOne().magicId()),
                ExpansionViewAssembler.sideView(ruleset, resolution.playerTwo(), request.playerTwo().magicId()),
                MAPPER.readTree(stored).get("steps"), "V3");
        return new DuelLabResult(pack.id(), pack.contentHash(), seed, duelNumber, winsOne, winsTwo,
                request.priorityHolder(), duel,
                ExpansionViewAssembler.fighterPreview(ruleset, one.fighter().id(), SynergyEngine.select(catalog, sideOne)),
                ExpansionViewAssembler.fighterPreview(ruleset, two.fighter().id(), SynergyEngine.select(catalog, sideTwo)),
                calculation(resolution.playerOne()), calculation(resolution.playerTwo()));
    }

    /** A fresh seed below 2^52, so it is exact in every client. */
    private long newSeed() {
        return ((long) random.nextInt(1 << 26) << 26) | random.nextInt(1 << 26);
    }

    private static List<CharacterCard> roster(ContentRuleset ruleset, DuelLabRequest.Side side, String who) {
        if (new HashSet<>(side.roster()).size() != side.roster().size()) {
            throw new PracticeSetupException(who + "'s roster lists a character twice.");
        }
        return side.roster().stream().map(id -> ruleset.character(id)
                .orElseThrow(() -> new PracticeSetupException(who + "'s roster names a character outside this ruleset.")))
                .toList();
    }

    private static HistoryEntry entry(ContentRuleset ruleset, List<CharacterCard> roster, Set<String> played,
                                      DuelLabRequest.Played duel, boolean won, String who) {
        CharacterCard fighter = roster.stream().filter(card -> card.id().equals(duel.fighterId())).findFirst()
                .orElseThrow(() -> new PracticeSetupException(who + "'s earlier fighters must come from " + who.toLowerCase()
                        + "'s roster."));
        if (!played.add(fighter.id())) {
            throw new PracticeSetupException(who + " played the same fighter twice in the history: a fighter fights once per set.");
        }
        return new HistoryEntry(fighter.faction(), duel.finalStance(), won ? DuelResult.WON : DuelResult.LOST);
    }

    /** The real submission rules: own roster, not yet played, and the faction and certain-suppression checks. */
    private static QuickDuelRulesV3.Commitment commitment(ContentRuleset ruleset, SourceDefinition event,
                                                          List<CharacterCard> roster, Set<String> played,
                                                          DuelLabRequest.Side side) {
        CharacterCard fighter = roster.stream().filter(card -> card.id().equals(side.fighterId())).findFirst()
                .orElseThrow(() -> new GameRuleException(RuleViolation.CHARACTER_NOT_IN_ROSTER));
        if (played.contains(fighter.id())) {
            throw new GameRuleException(RuleViolation.CHARACTER_ALREADY_PLAYED);
        }
        if (side.magicId() == null || side.magicId().isBlank()) {
            return new QuickDuelRulesV3.Commitment(fighter, side.stance(), null);
        }
        SourceDefinition magic = ruleset.magicCard(side.magicId())
                .orElseThrow(() -> new PracticeSetupException("A magic card is not part of this ruleset."));
        QuickDuelRulesV3.magicRefusal(event, magic, fighter, side.stance()).ifPresent(violation -> {
            throw new GameRuleException(violation);
        });
        return new QuickDuelRulesV3.Commitment(fighter, side.stance(), magic);
    }

    private static DuelLabResult.Calculation calculation(FighterResultV3 f) {
        return new DuelLabResult.Calculation(DuelLabResult.stats(f.baseStats()), DuelLabResult.stats(f.finalStats()),
                f.submittedStance(), f.finalStance(), f.baseTotal(), f.stanceStatValue(), f.countered(), f.counterBonus(),
                f.counterBonusCancelled(), f.directPowerModifier(), f.power());
    }
}
