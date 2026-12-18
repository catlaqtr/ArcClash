package com.arcclash.backend.match.view;

import com.arcclash.backend.content.ContentView.BattleOrderSynergyView;
import com.arcclash.backend.content.ContentView.EffectView;
import com.arcclash.backend.content.ContentViews;
import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.character.CharacterRoster;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.effect.DuelEffect;
import com.arcclash.backend.game.effect.EffectSource;
import com.arcclash.backend.game.synergy.SynergyRules;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.match.entity.MatchDuelEntity;
import com.arcclash.backend.match.entity.MatchDuelSubmissionEntity;
import com.arcclash.backend.match.entity.MatchEventOfferEntity;
import com.arcclash.backend.match.entity.MatchSetEntity;
import com.arcclash.backend.match.model.MatchStatus;
import com.arcclash.backend.match.service.MatchState;
import com.arcclash.backend.match.snapshot.GameSnapshotCodec;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.FighterDocument;
import com.arcclash.backend.match.snapshot.SnapshotDocuments.ResolutionDocument;
import com.arcclash.backend.match.view.MatchView.AppliedSynergyView;
import com.arcclash.backend.match.view.MatchView.AwaitingAction;
import com.arcclash.backend.match.view.MatchView.CardView;
import com.arcclash.backend.match.view.MatchView.DraftView;
import com.arcclash.backend.match.view.MatchView.DuelResultView;
import com.arcclash.backend.match.view.MatchView.DuelSideView;
import com.arcclash.backend.match.view.MatchView.EventView;
import com.arcclash.backend.match.view.MatchView.FighterSynergiesView;
import com.arcclash.backend.match.view.MatchView.MagicCardView;
import com.arcclash.backend.match.view.MatchView.MagicEntryView;
import com.arcclash.backend.match.view.MatchView.MagicView;
import com.arcclash.backend.match.view.MatchView.OpponentView;
import com.arcclash.backend.match.view.MatchView.RosterEntryView;
import com.arcclash.backend.match.view.MatchView.RosterSynergyProgressView;
import com.arcclash.backend.match.view.MatchView.ScoreView;
import com.arcclash.backend.match.view.MatchView.StatsView;
import com.arcclash.backend.match.view.MatchView.YourSynergiesView;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Builds the viewer-specific {@link MatchView}. Reads the viewer's own private rows, public rows,
 * and the opponent's rows <em>only</em> for resolved duels (revealed information).
 */
@Component
public class MatchViewAssembler {
    private final GameSnapshotCodec codec;
    private final ExpansionViewAssembler expansion;

    public MatchViewAssembler(GameSnapshotCodec codec, ExpansionViewAssembler expansion) {
        this.codec = codec;
        this.expansion = expansion;
    }

    public MatchView assemble(MatchState state, PlayerSide viewer) {
        if (state.isExpansion()) {
            return expansion.assemble(state, viewer);
        }
        PlayerSide opponent = viewer.opponent();
        MatchStatus status = state.match().getStatus();
        int set = state.currentSetNumber();
        MatchSetEntity currentSet = state.currentSet();
        Deck ownDeck = state.deck(viewer);
        var latestDuel = state.latestDuel();

        BattlefieldEventDefinition activeEvent = latestDuel
                .map(d -> state.ruleset().eventRules().find(d.getEventId())).orElse(null);
        DraftView draft = status == MatchStatus.DRAFTING ? draftView(state, viewer, set) : null;
        List<EventView> eventChoice = status == MatchStatus.EVENT_SELECTION ? eventChoice(state, viewer, set) : List.of();

        return new MatchView(
                state.matchId(),
                state.match().getMode(),
                status,
                viewer,
                state.match().getRulesetVersion(),
                set,
                latestDuel.map(MatchDuelEntity::getDuelNumber).orElse(null),
                awaiting(status),
                new ScoreView(currentSet.wins(viewer), currentSet.wins(opponent), state.setWins(viewer),
                        state.setWins(opponent)),
                currentSet.toDomain().getPriorityHolder(),
                activeEvent == null ? null : event(activeEvent),
                draft,
                roster(state, viewer, set),
                magic(state, viewer, set, ownDeck, status),
                yourSynergies(state, viewer, set, status),
                eventChoice,
                opponent(state, opponent, set, status),
                duelResults(state),
                MatchViewAssembler.setResults(state, viewer),
                MatchViewAssembler.arenaLink(state),
                state.match().getWinnerSide(),
                state.match().getVersion(),
                "V2",
                false,
                null,
                null,
                List.of());
    }

    /** E9: the arena run and encounter of an arena encounter's match, else {@code null}. */
    static MatchView.ArenaLinkView arenaLink(MatchState state) {
        var match = state.match();
        return match.getArenaRunId() == null ? null
                : new MatchView.ArenaLinkView(match.getArenaRunId(), match.getArenaEncounterNumber());
    }

    /** E8: every set started so far, from the viewer's side; a set's score is public once it is played. */
    static List<MatchView.SetResultView> setResults(MatchState state, PlayerSide viewer) {
        return state.sets().stream().map(s -> new MatchView.SetResultView(s.getSetNumber(), s.wins(viewer),
                s.wins(viewer.opponent()), s.getWinnerSide())).toList();
    }

    private static AwaitingAction awaiting(MatchStatus status) {
        return switch (status) {
            case DRAFTING -> AwaitingAction.YOUR_DRAFT_PICK;
            case MAGIC_SELECTION -> AwaitingAction.YOUR_MAGIC_SELECTION;
            case EVENT_SELECTION -> AwaitingAction.YOUR_EVENT_CHOICE;
            case AWAITING_DUEL_SUBMISSION -> AwaitingAction.YOUR_DUEL_SUBMISSION;
            case MATCH_COMPLETE, LEGACY -> AwaitingAction.NOTHING;
        };
    }

    private static DraftView draftView(MatchState state, PlayerSide viewer, int set) {
        int pickNumber = state.picks(viewer, set).size() + 1;
        List<CardView> offer = state.offerIds(viewer, set, pickNumber).stream()
                .map(id -> card(state.deck(viewer).character(id))).toList();
        return new DraftView(pickNumber, offer);
    }

    private static List<RosterEntryView> roster(MatchState state, PlayerSide viewer, int set) {
        List<CharacterDefinition> drafted = state.draftedCharacters(viewer, set);
        if (drafted.size() < CharacterRoster.ROSTER_SIZE) {
            return drafted.stream().map(c -> new RosterEntryView(card(c), false)).toList();
        }
        CharacterRoster roster = state.roster(viewer);
        return roster.getCharacters().stream()
                .map(c -> new RosterEntryView(card(c), roster.getPlayedCharacterIds().contains(c.getId())))
                .toList();
    }

    private static MagicView magic(MatchState state, PlayerSide viewer, int set, Deck ownDeck, MatchStatus status) {
        List<MagicCardView> deck = status == MatchStatus.MAGIC_SELECTION
                ? ownDeck.magic().stream().map(MatchViewAssembler::magicCard).toList() : List.of();
        List<String> used = state.resolvedSubmissions(viewer, set).stream()
                .map(MatchDuelSubmissionEntity::getMagicId).filter(id -> id != null).toList();
        List<MagicEntryView> selected = state.magicSelection(viewer, set).stream()
                .map(id -> new MagicEntryView(magicCard(ownDeck.magicCard(id)), used.contains(id))).toList();
        return new MagicView(deck, selected);
    }

    /**
     * The viewer's own synergies (owner decision B4), from the viewer's own drafted roster and own
     * previous fighter only, with the match's pinned synergy rules. Which synergies apply to a
     * fighter is decided by the same {@link SynergyRules#effectsFor} call the Duel Engine's
     * coordinator uses; the view only describes the result.
     */
    private static YourSynergiesView yourSynergies(MatchState state, PlayerSide viewer, int set, MatchStatus status) {
        SynergyRules rules = state.ruleset().synergies();
        List<CharacterDefinition> drafted = state.draftedCharacters(viewer, set);
        List<RosterSynergyProgressView> progress = rules.rosterSynergies().stream()
                .map(synergy -> new RosterSynergyProgressView(synergy.id(), synergy.faction(), synergy.count(drafted),
                        synergy.highestTier(drafted).map(ContentViews::tier).orElse(null),
                        synergy.nextTier(drafted).map(ContentViews::tier).orElse(null)))
                .toList();
        if (drafted.size() < CharacterRoster.ROSTER_SIZE) {
            return new YourSynergiesView(progress, null, List.of(), List.of());
        }
        CharacterRoster roster = state.roster(viewer);
        CharacterDefinition previous = roster.lastPlayed().orElse(null);
        List<BattleOrderSynergyView> battleOrder = rules.battleOrderSynergies().stream()
                .filter(synergy -> synergy.isTriggeredBy(previous)).map(ContentViews::battleOrder).toList();
        List<FighterSynergiesView> fighters = status == MatchStatus.MATCH_COMPLETE ? List.of()
                : roster.getCharacters().stream()
                .filter(fighter -> !roster.getPlayedCharacterIds().contains(fighter.getId()))
                .map(fighter -> new FighterSynergiesView(fighter.getId(),
                        appliedSynergies(rules, viewer, roster.getCharacters(), fighter, previous)))
                .toList();
        return new YourSynergiesView(progress, previous == null ? null : previous.getId(), battleOrder, fighters);
    }

    private static List<AppliedSynergyView> appliedSynergies(SynergyRules rules, PlayerSide viewer,
                                                             List<CharacterDefinition> drafted,
                                                             CharacterDefinition fighter, CharacterDefinition previous) {
        return rules.effectsFor(viewer, drafted, fighter, previous).stream()
                .map(DuelEffect::source).distinct()
                .map(source -> new AppliedSynergyView(source.type(), source.id(), source.name(),
                        printedEffects(rules, source, drafted)))
                .toList();
    }

    /** The printed effects behind a synergy source that {@link SynergyRules#effectsFor} reported. */
    private static List<EffectView> printedEffects(SynergyRules rules, EffectSource source,
                                                   List<CharacterDefinition> drafted) {
        return switch (source.type()) {
            case ROSTER_SYNERGY -> rules.rosterSynergies().stream().filter(s -> s.id().equals(source.id()))
                    .findFirst().flatMap(s -> s.highestTier(drafted)).map(tier -> ContentViews.effects(tier.effects()))
                    .orElseThrow(() -> new IllegalStateException("reported roster synergy has no reached tier"));
            case BATTLE_ORDER_SYNERGY -> rules.battleOrderSynergies().stream()
                    .filter(s -> s.id().equals(source.id())).findFirst()
                    .map(s -> ContentViews.effects(s.effects()))
                    .orElseThrow(() -> new IllegalStateException("reported battle-order synergy is unknown"));
            case BATTLEFIELD_EVENT, CHARACTER_ABILITY, MAGIC ->
                    throw new IllegalStateException("synergy rules reported a non-synergy source");
        };
    }

    private static List<EventView> eventChoice(MatchState state, PlayerSide viewer, int set) {
        int nextDuel = state.duels(set).size() + 1;
        List<MatchEventOfferEntity> offer = state.eventOffers(set, nextDuel);
        if (offer.isEmpty() || offer.getFirst().getChooserSide() != viewer) {
            return List.of();
        }
        return offer.stream().map(o -> event(state.ruleset().eventRules().find(o.getEventId()))).toList();
    }

    /** Only revealed information: fighters and magic from resolved duels, plus readiness. */
    private static OpponentView opponent(MatchState state, PlayerSide opponent, int set, MatchStatus status) {
        List<MatchDuelSubmissionEntity> revealed = state.resolvedSubmissions(opponent, set);
        List<CardView> fighters = revealed.stream()
                .map(s -> card(state.deck(opponent).character(s.getCharacterId()))).toList();
        List<MagicCardView> magic = revealed.stream().map(MatchDuelSubmissionEntity::getMagicId)
                .filter(id -> id != null).map(id -> magicCard(state.deck(opponent).magicCard(id))).toList();
        boolean ready = status == MatchStatus.AWAITING_DUEL_SUBMISSION;
        return new OpponentView(opponent, state.participant(opponent).getKind().name(), ready,
                CharacterRoster.ROSTER_SIZE - fighters.size(), fighters, magic);
    }

    private List<DuelResultView> duelResults(MatchState state) {
        List<DuelResultView> results = new ArrayList<>();
        for (MatchDuelEntity duel : state.duels()) {
            if (!duel.isResolved()) {
                continue;
            }
            ResolutionDocument document = codec.readResolution(duel.getResolution());
            results.add(new DuelResultView(duel.getSetNumber(), duel.getDuelNumber(),
                    event(state.ruleset().eventRules().find(duel.getEventId())), duel.getWinnerSide(),
                    duel.getTieBreak(),
                    side(state, PlayerSide.PLAYER_ONE, document.playerOne()),
                    side(state, PlayerSide.PLAYER_TWO, document.playerTwo()),
                    codec.readTree(duel.getResolution()).get("steps"), null));
        }
        return results;
    }

    private static DuelSideView side(MatchState state, PlayerSide side, FighterDocument fighter) {
        Deck deck = state.deck(side);
        return new DuelSideView(card(deck.character(fighter.characterId())), Stance.valueOf(fighter.submittedStance()),
                Stance.valueOf(fighter.finalStance()), fighter.magicId() == null ? null : magicCard(deck.magicCard(fighter.magicId())),
                new StatsView(fighter.finalStats().attack(), fighter.finalStats().defense(), fighter.finalStats().speed()),
                fighter.finalPower(), fighter.counterBonus(), fighter.directPowerModifier());
    }

    static CardView card(CharacterDefinition character) {
        return new CardView(character.getId(), character.getName(), character.getFactions().stream().sorted().toList(),
                character.getStats().getAttack(), character.getStats().getDefense(), character.getStats().getSpeed());
    }

    static MagicCardView magicCard(MagicCardDefinition card) {
        return new MagicCardView(card.getId(), card.getName(), card.getDescription());
    }

    static EventView event(BattlefieldEventDefinition event) {
        return new EventView(event.getId(), event.getName(), event.getDescription());
    }
}
