import { useQuery } from '@tanstack/react-query';

import type { DevelopmentContent } from '../api/practiceSchemas';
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

/**
 * The counter bonus of a match's pinned ruleset. Rulesets never change once published, so the
 * public content's value applies when it describes the same ruleset; otherwise it is unknown here
 * (null) and screens name the bonus without a number.
 */
export function useCounterBonus(rulesetVersion: string): number | null {
  const content = useContent();
  return content.data?.rulesetVersion === rulesetVersion ? content.data.counterBonus : null;
}

export const DEVELOPMENT_CONTENT_QUERY_KEY = ['development-content'] as const;

/**
 * E4: the local development packs, or null when the server has development content switched off
 * (the default, and always in production). Any failure counts as unavailable.
 */
export function useDevelopmentContent() {
  const services = useServices();
  return useQuery<DevelopmentContent | null>({
    queryKey: DEVELOPMENT_CONTENT_QUERY_KEY,
    queryFn: async () => (await services.api.getDevelopmentContent?.()) ?? null,
    staleTime: 60_000,
    retry: false,
  });
}
