package com.arcclash.backend.match.view;

import com.arcclash.backend.game.v3.cpu.ladder.LadderStrategyId;
import com.arcclash.backend.match.entity.MatchParticipantEntity;
import com.arcclash.backend.match.model.ParticipantKind;
import com.arcclash.backend.match.view.MatchView.CpuDeckSummaryView;
import com.arcclash.backend.match.view.MatchView.CpuOpponentView;
import com.arcclash.backend.ruleset.development.DevelopmentContent;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.rules.RuleViolation;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.engine.FighterResultV3;
import com.arcclash.backend.game.v3.match.QuickDuelRulesV3;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SynergyShape;
import com.arcclash.backend.game.v3.synergy.ShapedSynergy;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.game.v3.synergy.SynergyPreview;
import com.arcclash.backend.game.v3.synergy.SynergySelection;
import com.arcclash.backend.match.entity.MatchDuelEntity;
import com.arcclash.backend.match.entity.MatchDuelSubmissionEntity;
import com.arcclash.backend.match.entity.MatchEventOfferEntity;
import com.arcclash.backend.match.entity.MatchSetEntity;
import com.arcclash.backend.match.model.MatchStatus;
import com.arcclash.backend.match.service.ExpansionContent;
import com.arcclash.backend.match.service.ExpansionMatchFlow;
import com.arcclash.backend.match.service.MatchState;
import com.arcclash.backend.match.snapshot.ContractV3Codec;
import com.arcclash.backend.match.view.MatchView.BattleOrderOptionView;
import com.arcclash.backend.match.view.MatchView.CardView;
import com.arcclash.backend.match.view.MatchView.DraftView;
import com.arcclash.backend.match.view.MatchView.DuelResultView;
import com.arcclash.backend.match.view.MatchView.DuelSideView;
import com.arcclash.backend.match.view.MatchView.EventView;
import com.arcclash.backend.match.view.MatchView.FactionTierView;
import com.arcclash.backend.match.view.MatchView.FighterPreviewView;
import com.arcclash.backend.match.view.MatchView.MagicCardView;
import com.arcclash.backend.match.view.MatchView.MagicCheckView;
import com.arcclash.backend.match.view.MatchView.MagicEntryView;
import com.arcclash.backend.match.view.MatchView.MagicView;
import com.arcclash.backend.match.view.MatchView.OpponentView;
import com.arcclash.backend.match.view.MatchView.PartnershipOptionView;
import com.arcclash.backend.match.view.MatchView.RosterEntryView;
import com.arcclash.backend.match.view.MatchView.ScoreView;
import com.arcclash.backend.match.view.MatchView.StatsView;
import com.arcclash.backend.match.view.MatchView.SynergyInfoView;
import com.arcclash.backend.match.view.MatchView.SynergyPreviewView;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.TreeMap;

/**
 * Builds the viewer-specific {@link MatchView} of a contract-v3 match. Like
 * {@link MatchViewAssembler} it reads the viewer's own private rows, public rows, and the
 * opponent's rows only for resolved duels. The synergy preview and the magic checks are computed
 * from the viewer's own data and the public event only.
 */
@Component
public class ExpansionViewAssembler {
    private static final ObjectMapper MAPPER = JsonMapper.builder().build();
    private static final int MAXIMUM_DUELS = 5;

    private final ContractV3Codec codec;
    private final ExpansionMatchFlow flow;
    private final DevelopmentContent development;

    public ExpansionViewAssembler(ContractV3Codec codec, ExpansionMatchFlow flow, DevelopmentContent development) {
        this.codec = codec;
        this.flow = flow;
        this.development = development;
    }

    public MatchView assemble(MatchState state, PlayerSide viewer) {
        ExpansionContent content = state.expansion();
        PlayerSide opponent = viewer.opponent();
        MatchStatus status = state.match().getStatus();
        int set = state.currentSetNumber();
        MatchSetEntity currentSet = state.currentSet();
        var latestDuel = state.latestDuel();
        EventView activeEvent = latestDuel.map(d -> ExpansionViews.event(content.event(d.getEventId()))).orElse(null);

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
                activeEvent,
                status == MatchStatus.DRAFTING ? draft(state, viewer, set) : null,
                roster(state, viewer, set),
                magic(state, viewer, set, status),
                null,
                status == MatchStatus.EVENT_SELECTION ? eventChoice(state, viewer, set) : List.of(),
                opponent(state, opponent, set, status),
                duelResults(state),
                MatchViewAssembler.setResults(state, viewer),
                MatchViewAssembler.arenaLink(state),
                state.match().getWinnerSide(),
                state.match().getVersion(),
                "V3",
                state.match().isDevelopment(),
                content.contentHash(),
                status == MatchStatus.MATCH_COMPLETE ? null : synergyPreview(state, viewer, set),
                status == MatchStatus.AWAITING_DUEL_SUBMISSION ? magicChecks(state, viewer) : List.of());
    }

    private static MatchView.AwaitingAction awaiting(MatchStatus status) {
        return switch (status) {
            case DRAFTING -> MatchView.AwaitingAction.YOUR_DRAFT_PICK;
            case MAGIC_SELECTION -> MatchView.AwaitingAction.YOUR_MAGIC_SELECTION;
            case EVENT_SELECTION -> MatchView.AwaitingAction.YOUR_EVENT_CHOICE;
            case AWAITING_DUEL_SUBMISSION -> MatchView.AwaitingAction.YOUR_DUEL_SUBMISSION;
            case MATCH_COMPLETE, LEGACY -> MatchView.AwaitingAction.NOTHING;
        };
    }

    private static DraftView draft(MatchState state, PlayerSide viewer, int set) {
        int pickNumber = state.picks(viewer, set).size() + 1;
        List<CardView> offer = state.offerIds(viewer, set, pickNumber).stream()
                .map(id -> ExpansionViews.card(state.expansion().character(id))).toList();
        return new DraftView(pickNumber, offer);
    }

    private List<RosterEntryView> roster(MatchState state, PlayerSide viewer, int set) {
        List<String> played = ExpansionMatchFlow.ownSet(state, viewer).played();
        return ExpansionMatchFlow.roster(state, viewer, set).stream()
                .map(card -> new RosterEntryView(ExpansionViews.card(card), played.contains(card.id()))).toList();
    }

    private MagicView magic(MatchState state, PlayerSide viewer, int set, MatchStatus status) {
        ExpansionContent content = state.expansion();
        List<MagicCardView> deck = status == MatchStatus.MAGIC_SELECTION
                ? content.deck(viewer).magicIds().stream().map(id -> ExpansionViews.magic(content.magic(id))).toList()
                : List.of();
        List<String> used = ExpansionMatchFlow.ownSet(state, viewer).usedMagic();
        List<MagicEntryView> selected = state.magicSelection(viewer, set).stream()
                .map(id -> new MagicEntryView(ExpansionViews.magic(content.magic(id)), used.contains(id))).toList();
        return new MagicView(deck, selected);
    }

    private static List<EventView> eventChoice(MatchState state, PlayerSide viewer, int set) {
        int nextDuel = state.duels(set).size() + 1;
        List<MatchEventOfferEntity> offer = state.eventOffers(set, nextDuel);
        if (offer.isEmpty() || offer.getFirst().getChooserSide() != viewer) {
            return List.of();
        }
        return offer.stream().map(o -> ExpansionViews.event(state.expansion().event(o.getEventId()))).toList();
    }

    /** Only revealed information: fighters and magic from resolved duels, plus readiness. */
    private OpponentView opponent(MatchState state, PlayerSide opponent, int set, MatchStatus status) {
        ExpansionContent content = state.expansion();
        List<MatchDuelSubmissionEntity> revealed = state.resolvedSubmissions(opponent, set);
        List<CardView> fighters = revealed.stream()
                .map(s -> ExpansionViews.card(content.character(s.getCharacterId()))).toList();
        List<MagicCardView> magic = revealed.stream().map(MatchDuelSubmissionEntity::getMagicId)
                .filter(Objects::nonNull).map(id -> ExpansionViews.magic(content.magic(id))).toList();
        return new OpponentView(opponent, state.participant(opponent).getKind().name(),
                status == MatchStatus.AWAITING_DUEL_SUBMISSION, QuickDuelRulesV3.PICKS_PER_SET - fighters.size(),
                fighters, magic, cpuOpponent(state, opponent, status));
    }

    /** E7: the ladder CPU's configuration; randomized parts only once the match is over (ADR-0010). */
    private CpuOpponentView cpuOpponent(MatchState state, PlayerSide opponent, MatchStatus status) {
        MatchParticipantEntity cpu = state.participant(opponent);
        var id = cpu.getKind() == ParticipantKind.CPU ? LadderStrategyId.parse(cpu.getCpuStrategy())
                : java.util.Optional.<LadderStrategyId>empty();
        if (id.isEmpty()) {
            return null;
        }
        boolean over = status == MatchStatus.MATCH_COMPLETE;
        boolean showPersonality = over || !cpu.isCpuPersonalityRandomized();
        boolean showDeck = over || !cpu.isCpuDeckRandomized();
        CpuDeckSummaryView deck = null;
        if (showDeck && cpu.getCpuDeckId() != null) {
            deck = development.pack(state.match().getRulesetVersion()).flatMap(p -> p.cpuDeck(cpu.getCpuDeckId()))
                    .map(d -> new CpuDeckSummaryView(d.id(), d.name(), d.archetype(), d.primaryFactions()))
                    .orElse(new CpuDeckSummaryView(cpu.getCpuDeckId(), cpu.getCpuDeckId(), null, List.of()));
        }
        return new CpuOpponentView(showPersonality ? id.get().id() : null, id.get().difficulty().id(),
                showPersonality ? id.get().personality().id() : null, cpu.isCpuPersonalityRandomized(), deck,
                cpu.isCpuDeckRandomized());
    }

    private List<DuelResultView> duelResults(MatchState state) {
        ExpansionContent content = state.expansion();
        List<DuelResultView> results = new ArrayList<>();
        for (MatchDuelEntity duel : state.duels()) {
            if (!duel.isResolved()) {
                continue;
            }
            ContractV3Codec.StoredResolution stored = codec.readResolution(duel.getResolution());
            results.add(new DuelResultView(duel.getSetNumber(), duel.getDuelNumber(),
                    ExpansionViews.event(content.event(duel.getEventId())), duel.getWinnerSide(), duel.getTieBreak(),
                    side(state, duel, PlayerSide.PLAYER_ONE, stored.resolution().playerOne()),
                    side(state, duel, PlayerSide.PLAYER_TWO, stored.resolution().playerTwo()),
                    MAPPER.readTree(duel.getResolution()).get("steps"), "V3"));
        }
        return results;
    }

    private static DuelSideView side(MatchState state, MatchDuelEntity duel, PlayerSide side, FighterResultV3 fighter) {
        ExpansionContent content = state.expansion();
        String magicId = state.submission(duel, side).map(MatchDuelSubmissionEntity::getMagicId).orElse(null);
        return sideView(content, fighter, magicId);
    }

    /** A resolved side: the revealed fighter, stances, magic and the server's final numbers. */
    public static DuelSideView sideView(ExpansionContent content, FighterResultV3 fighter, String magicId) {
        return sideView(content.ruleset(), fighter, magicId);
    }

    public static DuelSideView sideView(ContentRuleset ruleset, FighterResultV3 fighter, String magicId) {
        CharacterCard card = ruleset.character(fighter.characterId()).orElseThrow();
        MagicCardView magic = magicId == null ? null : ExpansionViews.magic(ruleset.magicCard(magicId).orElseThrow());
        return new DuelSideView(ExpansionViews.card(card), fighter.submittedStance(), fighter.finalStance(), magic,
                new StatsView(fighter.finalStats().getAttack(), fighter.finalStats().getDefense(),
                        fighter.finalStats().getSpeed()),
                fighter.power(), fighter.counterBonus(), fighter.directPowerModifier());
    }

    // ------------------------------------------------------------------------- own synergy preview

    private SynergyPreviewView synergyPreview(MatchState state, PlayerSide viewer, int set) {
        ExpansionContent content = state.expansion();
        List<CharacterCard> roster = ExpansionMatchFlow.roster(state, viewer, set);
        List<String> played = ExpansionMatchFlow.ownSet(state, viewer).played();
        List<CharacterCard> remaining = roster.stream().filter(card -> !played.contains(card.id())).toList();
        List<HistoryEntry> history = flow.history(state, viewer, set);
        return preview(content.ruleset(), content.synergies(), roster, history, remaining);
    }

    /**
     * The owner's preview from the owner's own roster, history and remaining fighters (also used by
     * the Duel Lab, where every input belongs to the caller).
     */
    public static SynergyPreviewView preview(ContentRuleset ruleset, SynergyCatalog catalog, List<CharacterCard> roster,
                                             List<HistoryEntry> history, List<CharacterCard> remaining) {
        SynergyPreview preview = SynergyPreview.forOwner(catalog, roster, history, remaining);
        Map<String, Integer> counts = new TreeMap<>();
        roster.forEach(card -> counts.merge(card.faction(), 1, Integer::sum));

        List<FactionTierView> factions = new ArrayList<>();
        counts.forEach((faction, count) -> {
            Optional<SynergyShape.Tier> tier = SynergyShape.Tier.forCount(count);
            Integer next = null;
            for (SynergyShape.Tier candidate : SynergyShape.Tier.values()) {
                if (candidate.minimumCount() > count) {
                    next = candidate.minimumCount();
                    break;
                }
            }
            SynergyInfoView active = tier.flatMap(t -> catalog.tier(faction, t)).map(s -> ExpansionViews.synergy(ruleset, s))
                    .orElse(null);
            factions.add(new FactionTierView(faction, count, tier.map(Enum::name).orElse(null), next, active));
        });

        List<PartnershipOptionView> partnerships = new ArrayList<>();
        for (ShapedSynergy synergy : catalog.synergies()) {
            if (synergy.shape() instanceof SynergyShape.Partnership p
                    && (counts.containsKey(p.first()) || counts.containsKey(p.second()))) {
                int first = counts.getOrDefault(p.first(), 0);
                int second = counts.getOrDefault(p.second(), 0);
                partnerships.add(new PartnershipOptionView(ExpansionViews.synergy(ruleset, synergy), List.of(first, second),
                        first >= 2 && second >= 2 && counts.values().stream().filter(c -> c >= 2).count() == 2));
            }
        }

        List<FighterPreviewView> nextDuel = new ArrayList<>();
        preview.nextDuel().forEach((fighterId, selection) -> nextDuel.add(fighterPreview(ruleset, fighterId, selection)));

        List<String> previous = history.stream().map(HistoryEntry::fighterFaction).toList();
        return new SynergyPreviewView(factions,
                preview.rosterSynergies().stream().map(s -> ExpansionViews.synergy(ruleset, s)).toList(),
                partnerships, previous, nextDuel, battleOrder(ruleset, catalog, previous, remaining));
    }

    public static FighterPreviewView fighterPreview(ContentRuleset ruleset, String fighterId, SynergySelection selection) {
        return new FighterPreviewView(fighterId,
                selection.tier().map(s -> ExpansionViews.synergy(ruleset, s)).orElse(null),
                selection.partnership().map(s -> ExpansionViews.synergy(ruleset, s)).orElse(null),
                selection.battleOrder().map(s -> ExpansionViews.synergy(ruleset, s)).orElse(null),
                selection.replacedPair().map(s -> ExpansionViews.synergy(ruleset, s)).orElse(null));
    }

    /**
     * Pairs and chains the owner can still complete this set: the factions already played in order
     * at the end of the own history, and the rest available among the own remaining fighters within
     * the duels left in the set.
     */
    private static List<BattleOrderOptionView> battleOrder(ContentRuleset ruleset, SynergyCatalog catalog,
                                                           List<String> previous, List<CharacterCard> remaining) {
        Map<String, Integer> available = new HashMap<>();
        remaining.forEach(card -> available.merge(card.faction(), 1, Integer::sum));
        int duelsLeft = Math.min(MAXIMUM_DUELS - previous.size(), remaining.size());
        List<BattleOrderOptionView> options = new ArrayList<>();
        for (ShapedSynergy synergy : catalog.synergies()) {
            List<String> order = switch (synergy.shape()) {
                case SynergyShape.Pair p -> List.of(p.from(), p.to());
                case SynergyShape.Chain c -> List.of(c.first(), c.second(), c.third());
                default -> null;
            };
            if (order == null) {
                continue;
            }
            int matched = matched(order, previous);
            List<String> rest = order.subList(matched, order.size());
            Map<String, Integer> needed = new HashMap<>();
            rest.forEach(faction -> needed.merge(faction, 1, Integer::sum));
            boolean reachable = rest.size() <= duelsLeft
                    && needed.entrySet().stream().allMatch(e -> available.getOrDefault(e.getKey(), 0) >= e.getValue());
            if (!reachable) {
                continue;
            }
            SynergyInfoView replaces = synergy.shape() instanceof SynergyShape.Chain c
                    ? catalog.pair(c.second(), c.third()).map(s -> ExpansionViews.synergy(ruleset, s)).orElse(null) : null;
            options.add(new BattleOrderOptionView(ExpansionViews.synergy(ruleset, synergy), matched, replaces));
        }
        options.sort(java.util.Comparator.comparingInt(BattleOrderOptionView::matched).reversed()
                .thenComparing(o -> o.synergy().id()));
        return options;
    }

    /** The longest proper prefix of {@code order} that the end of {@code previous} plays, in order. */
    private static int matched(List<String> order, List<String> previous) {
        for (int length = Math.min(order.size() - 1, previous.size()); length > 0; length--) {
            if (previous.subList(previous.size() - length, previous.size()).equals(order.subList(0, length))) {
                return length;
            }
        }
        return 0;
    }

    // ------------------------------------------------------------------------- own magic checks

    /** For each own unused card, own remaining fighter and stance: the refusal the server would give, if any. */
    private List<MagicCheckView> magicChecks(MatchState state, PlayerSide viewer) {
        ExpansionContent content = state.expansion();
        Optional<MatchDuelEntity> open = state.latestDuel().filter(d -> !d.isResolved());
        if (open.isEmpty()) {
            return List.of();
        }
        SourceDefinition event = content.event(open.get().getEventId());
        QuickDuelRulesV3.OwnSet own = ExpansionMatchFlow.ownSet(state, viewer);
        List<MagicCheckView> checks = new ArrayList<>();
        for (String magicId : own.selectedMagic()) {
            if (own.usedMagic().contains(magicId)) {
                continue;
            }
            SourceDefinition magic = content.magic(magicId);
            for (String fighterId : own.roster()) {
                if (own.played().contains(fighterId)) {
                    continue;
                }
                CharacterCard fighter = content.character(fighterId);
                for (Stance stance : Stance.values()) {
                    checks.add(new MagicCheckView(magicId, fighterId, stance,
                            QuickDuelRulesV3.magicRefusal(event, magic, fighter, stance).map(RuleViolation::code)
                                    .orElse(null)));
                }
            }
        }
        return checks;
    }
}
