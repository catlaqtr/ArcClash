package com.arcclash.backend.simulation;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.random.RandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.cpu.ladder.CpuCommitment;
import com.arcclash.backend.game.v3.cpu.ladder.CpuDraftView;
import com.arcclash.backend.game.v3.cpu.ladder.CpuDuelView;
import com.arcclash.backend.game.v3.cpu.ladder.CpuEventView;
import com.arcclash.backend.game.v3.cpu.ladder.CpuMagicView;
import com.arcclash.backend.game.v3.cpu.ladder.CpuPlayer;
import com.arcclash.backend.game.v3.cpu.ladder.CpuSetState;
import com.arcclash.backend.game.v3.cpu.ladder.LadderCpu;
import com.arcclash.backend.game.v3.cpu.ladder.LadderStrategyId;
import com.arcclash.backend.game.v3.cpu.ladder.PublicKnowledge;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Lets a production ladder CPU ({@link LadderCpu}) play in simulation harness v2. The adapter builds
 * the ladder's views from a {@link V3Strategy.SeatView}, which holds only the seat's own state and
 * public information, exactly as {@code CpuTurns} builds them from a match: so the CPU measured here
 * is the CPU that plays matches.
 */
final class LadderV3Strategy implements V3Strategy {

    private static final Map<ContentRuleset, PublicKnowledge> KNOWLEDGE = new ConcurrentHashMap<>();

    private final CpuPlayer player;

    LadderV3Strategy(CpuPlayer player) {
        this.player = Objects.requireNonNull(player, "player");
    }

    static LadderV3Strategy of(LadderStrategyId id) {
        return new LadderV3Strategy(new LadderCpu(id));
    }

    @Override
    public String id() {
        return player.id();
    }

    private static PublicKnowledge knowledge(ContentRuleset ruleset, SynergyCatalog catalog) {
        return KNOWLEDGE.computeIfAbsent(ruleset, r -> new PublicKnowledge(r, catalog));
    }

    @Override
    public CharacterCard draftPick(List<CharacterCard> offer, List<CharacterCard> ownRosterSoFar, ContentRuleset ruleset,
                                   SynergyCatalog catalog, RandomSource random) {
        throw new UnsupportedOperationException("the ladder drafts with its own deck: use the DraftInput form");
    }

    @Override
    public CharacterCard draftPick(DraftInput input, RandomSource random) {
        return player.draftPick(new CpuDraftView(knowledge(input.ruleset(), input.catalog()), 1,
                input.ownDeckCharacters(), input.ownDeckMagic(), input.offer(), input.ownRosterSoFar(),
                input.ownOfferedThisSet(), List.of()), random);
    }

    @Override
    public List<SourceDefinition> selectMagic(List<SourceDefinition> deckMagic, List<CharacterCard> ownRoster,
                                              RandomSource random) {
        throw new UnsupportedOperationException("the ladder selects magic with the ruleset: use the MagicInput form");
    }

    @Override
    public List<SourceDefinition> selectMagic(MagicInput input, RandomSource random) {
        return player.selectMagic(new CpuMagicView(knowledge(input.ruleset(), input.catalog()), 1, input.deckMagic(),
                input.ownRoster(), List.of()), random);
    }

    @Override
    public Commitment commit(SeatView view, RandomSource random) {
        CpuCommitment commitment = player.commit(new CpuDuelView(knowledge(view.ruleset(), view.catalog()),
                state(view), view.event()), random);
        return new Commitment(commitment.fighter(), commitment.stance(), commitment.magic());
    }

    @Override
    public SourceDefinition chooseEvent(List<SourceDefinition> offered, SeatView view, RandomSource random) {
        return player.chooseEvent(new CpuEventView(knowledge(view.ruleset(), view.catalog()), state(view), offered),
                random);
    }

    static CpuSetState state(SeatView view) {
        PlayerSide priority = view.holdsPriority() ? view.seat() : view.seat().opponent();
        List<com.arcclash.backend.game.v3.cpu.ladder.RevealedDuel> revealed = view.revealed().stream()
                .map(d -> new com.arcclash.backend.game.v3.cpu.ladder.RevealedDuel(1, d.number(), d.eventId(),
                view.ruleset().character(d.opponentFighterId()).orElseThrow(), d.opponentSubmittedStance(),
                d.opponentFinalStance(), d.opponentMagicId(), !d.won())).toList();
        String previous = view.revealed().isEmpty() ? null : view.revealed().getLast().eventId();
        return new CpuSetState(view.seat(), 1, view.duelNumber(), view.ownWins(), view.opponentWins(), priority,
                view.ownRoster(), view.ownRemaining(), view.ownUnusedMagic(), view.ownHistory(), previous, revealed);
    }
}
