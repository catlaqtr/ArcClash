import type { Awaiting, MatchStatus, MatchView } from '../api/schemas';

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

type CpuOpponent = NonNullable<MatchView['opponent']['cpu']>;

const capitalized = (text: string) => text.charAt(0).toUpperCase() + text.slice(1);

/** E7: the CPU's difficulty, personality and deck as the server shows them (random ones after the match). */
export function cpuOpponentLabel(cpu: CpuOpponent): string {
  const personality =
    cpu.personality === null
      ? 'random personality (revealed after the match)'
      : `${capitalized(cpu.personality)} personality${cpu.personalityRandomized ? ' (random)' : ''}`;
  const deck =
    cpu.deck === null
      ? cpu.deckRandomized
        ? 'random deck (revealed after the match)'
        : 'its deck'
      : `${cpu.deck.name}${cpu.deck.primaryFactions.length > 0 ? ` (${cpu.deck.primaryFactions.join(' + ')})` : ''}${cpu.deckRandomized ? ', random' : ''}`;
  return `CPU opponent: ${capitalized(cpu.difficulty)} · ${personality} · ${deck}`;
}
