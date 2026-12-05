import { useQuery } from '@tanstack/react-query';

import type { Content } from '../api/schemas';
import { useServices } from './servicesContext';

export const CONTENT_QUERY_KEY = ['content'] as const;

/**
 * The public reference content new matches pin (GET /api/content/current): the starter deck
 * overview, the menu showcase and the look of magic cards. A running match always shows its own
 * pinned cards from its match view, never from this.
 */
export function useContent() {
  const services = useServices();
  return useQuery<Content>({
    queryKey: CONTENT_QUERY_KEY,
    queryFn: () => services.api.getContent(),
    staleTime: 5 * 60_000,
  });
}
