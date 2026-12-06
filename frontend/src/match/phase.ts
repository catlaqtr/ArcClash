import type { DuelResult, MatchView } from '../api/schemas';

export type MatchScreenKind =
  'reveal' | 'draft' | 'magic' | 'event-choice' | 'duel' | 'result' | 'waiting' | 'legacy';

/**
 * Which screen a match shows, decided only by the server's view (`awaiting`, `status`) and the
 * presentation queue: a resolved duel that has not been presented yet comes first, so a newer
 * state (the next event, the result) never interrupts its explanation.
 */
export function screenFor(view: MatchView, pendingDuel: DuelResult | null): MatchScreenKind {
  if (view.status === 'LEGACY') {
    return 'legacy';
  }
  if (pendingDuel !== null) {
    return 'reveal';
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
