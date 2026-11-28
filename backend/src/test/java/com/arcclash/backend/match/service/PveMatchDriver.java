package com.arcclash.backend.match.service;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.match.MatchMode;
import com.arcclash.backend.match.service.MatchCommandService.DraftPick;
import com.arcclash.backend.match.service.MatchCommandService.DuelSubmission;
import com.arcclash.backend.match.service.MatchCommandService.EventChoice;
import com.arcclash.backend.match.service.MatchCommandService.MagicSelectionCommand;
import com.arcclash.backend.match.service.MatchCreationService.CreatedMatch;
import com.arcclash.backend.match.view.MatchView;
import com.arcclash.backend.match.view.MatchView.RosterEntryView;

import java.util.List;
import java.util.Random;
import java.util.UUID;

/** Test helper: plays the human side of a PvE match through the application services only. */
public final class PveMatchDriver {
    private final MatchCreationService creation;
    private final MatchCommandService commands;
    private final MatchViewService views;
    private final Random choices;

    public PveMatchDriver(MatchCreationService creation, MatchCommandService commands, MatchViewService views, long seed) {
        this.creation = creation;
        this.commands = commands;
        this.views = views;
        this.choices = new Random(seed);
    }

    public record Session(UUID matchId, String authorization) {
    }

    public Session create(MatchMode mode) {
        CreatedMatch created = creation.create(mode, null);
        return new Session(created.matchId(), "Bearer " + created.participantToken());
    }

    public MatchView view(Session session) {
        return views.view(session.matchId(), session.authorization());
    }

    /** Performs exactly the action the view awaits, with random legal choices. Returns the new view. */
    public MatchView step(Session session) {
        MatchView view = view(session);
        switch (view.awaiting()) {
            case YOUR_DRAFT_PICK -> commands.draftPick(session.matchId(), session.authorization(),
                    new DraftPick(view.setNumber(), view.draft().pickNumber(),
                            view.draft().currentOffer().get(choices.nextInt(3)).id()));
            case YOUR_MAGIC_SELECTION -> {
                List<String> deck = view.magic().deck().stream().map(MatchView.MagicCardView::id).toList();
                int first = choices.nextInt(deck.size());
                int second = (first + 1 + choices.nextInt(deck.size() - 1)) % deck.size();
                commands.selectMagic(session.matchId(), session.authorization(),
                        new MagicSelectionCommand(view.setNumber(), List.of(deck.get(first), deck.get(second))));
            }
            // While choosing, duelNumber is the duel just resolved; the choice is for the next one.
            case YOUR_EVENT_CHOICE -> commands.chooseEvent(session.matchId(), session.authorization(),
                    new EventChoice(view.setNumber(), view.duelNumber() + 1,
                            view.eventChoice().get(choices.nextInt(view.eventChoice().size())).id()));
            case YOUR_DUEL_SUBMISSION -> commands.submitDuel(session.matchId(), session.authorization(), submission(view));
            case NOTHING -> throw new IllegalStateException("match is complete");
        }
        return view(session);
    }

    /** A random legal duel submission for the current view. */
    public DuelSubmission submission(MatchView view) {
        List<RosterEntryView> available = view.roster().stream().filter(entry -> !entry.played()).toList();
        List<String> magic = view.magic().selected().stream().filter(entry -> !entry.used())
                .map(entry -> entry.card().id()).toList();
        String magicId = magic.isEmpty() || choices.nextBoolean() ? null : magic.get(choices.nextInt(magic.size()));
        return new DuelSubmission(view.setNumber(), view.duelNumber(),
                available.get(choices.nextInt(available.size())).character().id(),
                Stance.values()[choices.nextInt(3)], magicId);
    }

    /** Plays until the match is complete; returns the final view. */
    public MatchView playToCompletion(Session session) {
        MatchView view = view(session);
        int guard = 0;
        while (view.awaiting() != MatchView.AwaitingAction.NOTHING) {
            view = step(session);
            if (++guard > 200) {
                throw new IllegalStateException("match did not finish");
            }
        }
        return view;
    }
}
