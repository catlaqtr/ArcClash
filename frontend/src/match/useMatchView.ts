import { useQuery } from '@tanstack/react-query';

import { ApiError } from '../api/errors';
import type { MatchView } from '../api/schemas';
import { useServices } from '../app/servicesContext';
import { matchQueryKey, newerView } from './viewOrdering';

/** Thrown when this browser holds no confirmed token for the match. */
export const NO_ACCESS = new ApiError({
  kind: 'problem',
  status: 401,
  code: 'participant-token-required',
  detail: 'This browser has no access to that match.',
});

/**
 * The authoritative server view of one match. Refetches on focus and reconnect, retries transient
 * failures, and never replaces a cached view with an older one (versions only move forward).
 */
export function useMatchView(matchId: string) {
  const services = useServices();
  return useQuery({
    queryKey: matchQueryKey(matchId),
    queryFn: async (): Promise<MatchView> => {
      const token = services.credentials.token(matchId);
      if (token === null) {
        throw NO_ACCESS;
      }
      const view = await services.api.getView(matchId, token);
      services.index.record(view);
      return view;
    },
    // A GET that started before a command but finished after it must not undo the command.
    structuralSharing: (previous, next) =>
      newerView(previous as MatchView | undefined, next as MatchView),
  });
}
