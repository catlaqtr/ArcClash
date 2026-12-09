import { useCallback, useState } from 'react';
import { useNavigate } from 'react-router';

import { useServices } from '../app/servicesContext';
import { createMatch, CreationError } from '../session/createMatch';

/**
 * Creates a Quick Duel against the CPU (one creation at a time, across tabs) and opens it.
 * `error` holds the client-safe reason when creation failed.
 */
export function useNewQuickDuel() {
  const services = useServices();
  const navigate = useNavigate();
  const [creating, setCreating] = useState(false);
  const [error, setError] = useState<string | null>(null);

  /** @param developmentPack E4: a local development pack; absent for Standard content */
  const start = useCallback(
    async (developmentPack?: string) => {
      setCreating(true);
      setError(null);
      try {
        const result = await createMatch(services.creation, 'QUICK_DUEL', developmentPack);
        services.acceptView(result.view);
        await navigate(`/match/${result.matchId}`);
      } catch (failure) {
        setError(
          failure instanceof CreationError ? failure.message : 'The match could not be created.',
        );
        setCreating(false);
      }
    },
    [services, navigate],
  );

  return { creating, error, start };
}
