import type { Awaiting, MatchStatus } from '../api/schemas';

/** Plain-language phase of a match, from the status and `awaiting` the server last reported. */
export function phaseLabel(status: MatchStatus, awaiting: Awaiting): string {
  switch (status) {
    case 'DRAFTING':
      return 'Drafting your team';
    case 'MAGIC_SELECTION':
      return 'Choosing magic';
    case 'EVENT_SELECTION':
      return awaiting === 'YOUR_EVENT_CHOICE' ? 'Your event choice' : 'Choosing the next event';
    case 'AWAITING_DUEL_SUBMISSION':
      return awaiting === 'YOUR_DUEL_SUBMISSION' ? 'Your move in a duel' : 'Duel in progress';
    case 'MATCH_COMPLETE':
      return 'Finished';
    case 'LEGACY':
      return 'From an older version (cannot be resumed)';
  }
}

/** True while the match can still be played on: not finished and not from before V6. */
export function isOngoing(status: MatchStatus): boolean {
  return status !== 'MATCH_COMPLETE' && status !== 'LEGACY';
}

const DATE = new Intl.DateTimeFormat(undefined, { dateStyle: 'medium', timeStyle: 'short' });

export function formatWhen(epochMs: number): string {
  return DATE.format(new Date(epochMs));
}
