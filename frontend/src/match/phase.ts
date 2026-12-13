import type { DuelResult, MatchView } from '../api/schemas';
import { completedSets } from './championship';

export type MatchScreenKind =
  | 'reveal'
  | 'set-result'
  | 'draft'
  | 'magic'
  | 'event-choice'
  | 'duel'
  | 'result'
  | 'waiting'
  | 'legacy';

/**
 * Which screen a match shows, decided only by the server's view (`awaiting`, `status`) and the
 * presentation state: a resolved duel that has not been presented yet comes first, so a newer
 * state (the next event, the result) never interrupts its explanation; then, in a Championship,
 * the result of a set this browser has not shown yet, before the next set's draft.
 *
 * @param shownSets how many decided sets this browser has already shown (presentation only)
 */
export function screenFor(
  view: MatchView,
  pendingDuel: DuelResult | null,
  shownSets = Number.POSITIVE_INFINITY,
): MatchScreenKind {
  if (view.status === 'LEGACY') {
    return 'legacy';
  }
  if (pendingDuel !== null) {
    return 'reveal';
  }
  if (view.status !== 'MATCH_COMPLETE' && completedSets(view) > shownSets) {
    return 'set-result';
  }
  switch (view.awaiting) {
    case 'YOUR_DRAFT_PICK':
      return 'draft';
    case 'YOUR_MAGIC_SELECTION':
      return 'magic';
    case 'YOUR_EVENT_CHOICE':
      return 'event-choice';
    case 'YOUR_DUEL_SUBMISSION':
      return 'duel';
    case 'NOTHING':
      return view.status === 'MATCH_COMPLETE' ? 'result' : 'waiting';
  }
}

/** The resolved duels of the view's current set, in order. */
export function duelsOfCurrentSet(view: MatchView): DuelResult[] {
  return view.duels
    .filter((duel) => duel.setNumber === view.setNumber)
    .sort((a, b) => a.duelNumber - b.duelNumber);
}

/** The duel an event choice is for: the one after the latest resolved duel of the set. */
export function nextDuelNumber(view: MatchView): number {
  return duelsOfCurrentSet(view).length + 1;
}
