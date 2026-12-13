import type { MatchMode, MatchView } from '../api/schemas';

/** Sets a side needs to win the match (LOCKED): Quick Duel one set, Championship best of three. */
export const SETS_TO_WIN: Readonly<Record<MatchMode, number>> = { QUICK_DUEL: 1, CHAMPIONSHIP: 2 };

export const MODE_LABEL: Readonly<Record<MatchMode, string>> = {
  QUICK_DUEL: 'Quick Duel',
  CHAMPIONSHIP: 'Championship',
};

/** What each mode is, for the menu (expansion specification 13.1 and 13.2). */
export const MODE_EXPLANATION: Readonly<Record<MatchMode, string>> = {
  QUICK_DUEL:
    'One set: draft five fighters, choose two magic, and the first to win three duels wins.',
  CHAMPIONSHIP:
    'Best of three sets with the same deck: the first to win two sets wins. Every set starts ' +
    'fresh: a new draft of five, two new magic, a new random first event and priority marker.',
};

/** The match's set score, from the server's view. */
export interface SetScore {
  readonly yours: number;
  readonly theirs: number;
  readonly toWin: number;
}

/** The set score of a Championship; null for a Quick Duel, whose only set is the match. */
export function setScore(view: MatchView): SetScore | null {
  if (view.mode !== 'CHAMPIONSHIP') {
    return null;
  }
  return {
    yours: view.score.yourSetWins,
    theirs: view.score.opponentSetWins,
    toWin: SETS_TO_WIN.CHAMPIONSHIP,
  };
}

/** How many sets of the match are decided (the server records each set's winner). */
export function completedSets(view: MatchView): number {
  return view.sets.filter((set) => set.winner !== null).length;
}

/** "Championship · sets 1–0" for a Championship, null for a Quick Duel. */
export function setScoreLine(view: MatchView): string | null {
  const score = setScore(view);
  return score === null
    ? null
    : `Championship · sets ${score.yours.toString()}–${score.theirs.toString()}`;
}
