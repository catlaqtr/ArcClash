import type { DuelResult, MatchView } from '../api/schemas';
import { PREFIX, type KeyValueStore } from '../session/storage';

const KEY = `${PREFIX}presented.`;
const SETS_KEY = `${PREFIX}sets-shown.`;

/** A match's resolved duels in play order (set, then duel). */
export function orderedDuels(view: MatchView): DuelResult[] {
  return [...view.duels].sort((a, b) => a.setNumber - b.setNumber || a.duelNumber - b.duelNumber);
}

/**
 * How many of a match's resolved duels this browser has presented (watched to the end or
 * skipped). Presentation state only: the outcome is always in the server's view, so losing this
 * never loses anything but the chance to watch an unwatched reveal. Resolved duels are only ever
 * appended, so a count is enough, and it never decreases.
 */
export class PresentationStore {
  private readonly store: KeyValueStore;

  constructor(store: KeyValueStore) {
    this.store = store;
  }

  /** The number presented, or null if this browser never recorded one for the match. */
  get(matchId: string): number | null {
    const raw = this.store.getItem(KEY + matchId);
    if (raw === null || !/^\d{1,4}$/.test(raw)) {
      return null;
    }
    return Number(raw);
  }

  /** Records `count` duels as presented; a lower count than the stored one is ignored. */
  set(matchId: string, count: number): void {
    const current = this.get(matchId);
    if (current !== null && current >= count) {
      return;
    }
    this.store.setItem(KEY + matchId, String(Math.max(0, Math.floor(count))));
  }

  /** E8: how many decided sets of a Championship this browser has shown, or null if never recorded. */
  setsShown(matchId: string): number | null {
    const raw = this.store.getItem(SETS_KEY + matchId);
    if (raw === null || !/^\d$/.test(raw)) {
      return null;
    }
    return Number(raw);
  }

  /** Records `count` decided sets as shown; a lower count than the stored one is ignored. */
  setSetsShown(matchId: string, count: number): void {
    const current = this.setsShown(matchId);
    if (current !== null && current >= count) {
      return;
    }
    this.store.setItem(SETS_KEY + matchId, String(Math.max(0, Math.min(9, Math.floor(count)))));
  }

  forget(matchId: string): void {
    this.store.removeItem(KEY + matchId);
    this.store.removeItem(SETS_KEY + matchId);
  }
}

export interface QueueState {
  /** Duels presented so far (index into {@link orderedDuels}). */
  readonly presented: number;
  /** How many duels the view had when the match screen opened. */
  readonly openedWith: number;
}

/**
 * Where a match screen starts. A match this browser has never presented (opened before the queue
 * existed) counts everything as presented, so old duels never replay by themselves.
 */
export function initialQueue(stored: number | null, view: MatchView): QueueState {
  const total = view.duels.length;
  return { presented: Math.min(stored ?? total, total), openedWith: total };
}

export interface PendingDuel {
  readonly duel: DuelResult;
  /** It was already resolved when the screen opened (a reload, another tab): ask, don't autoplay. */
  readonly resumed: boolean;
  /** Further resolved duels waiting behind this one. */
  readonly behind: number;
}

/** The next resolved duel to present before the view's current state, or null. */
export function nextPending(view: MatchView, state: QueueState): PendingDuel | null {
  const duels = orderedDuels(view);
  const duel = duels[state.presented];
  if (duel === undefined) {
    return null;
  }
  return {
    duel,
    resumed: state.presented < state.openedWith,
    behind: duels.length - state.presented - 1,
  };
}
