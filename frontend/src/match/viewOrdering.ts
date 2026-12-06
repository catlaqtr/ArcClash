import type { QueryClient } from '@tanstack/react-query';

import type { MatchView } from '../api/schemas';

export const matchQueryKey = (matchId: string) => ['match', matchId] as const;

/**
 * Responses can arrive out of order (late GETs, retried commands, other tabs). Every view carries
 * a strictly increasing `version`; the client keeps the highest one it has seen and ignores older
 * ones, so a stale response can never move the board backwards.
 */
export function newerView(current: MatchView | undefined, incoming: MatchView): MatchView {
  if (current === undefined || current.matchId !== incoming.matchId) {
    return incoming;
  }
  return incoming.version > current.version ? incoming : current;
}

/** Stores a view in the query cache unless a newer one is already there. Returns the kept view. */
export function acceptView(client: QueryClient, view: MatchView): MatchView {
  const kept = newerView(client.getQueryData<MatchView>(matchQueryKey(view.matchId)), view);
  client.setQueryData(matchQueryKey(view.matchId), kept);
  return kept;
}
