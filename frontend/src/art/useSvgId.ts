import { useId } from 'react';

/** A per-instance id safe inside `url(#…)` references (React ids may contain special characters). */
export function useSvgId(prefix: string): string {
  return `${prefix}${useId().replace(/[^a-zA-Z0-9_-]/g, '')}`;
}
