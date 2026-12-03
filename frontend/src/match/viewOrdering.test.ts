import { QueryClient } from '@tanstack/react-query';
import { describe, expect, it } from 'vitest';

import { view } from '../test/views';
import { acceptView, matchQueryKey, newerView } from './viewOrdering';

describe('newerView', () => {
  it('keeps the higher version whatever the arrival order', () => {
    const v3 = view({ version: 3 });
    const v5 = view({ version: 5 });
    expect(newerView(v3, v5)).toBe(v5);
    expect(newerView(v5, v3)).toBe(v5);
    expect(newerView(undefined, v3)).toBe(v3);
  });

  it('keeps the current view on an equal version', () => {
    const current = view({ version: 4 });
    expect(newerView(current, view({ version: 4 }))).toBe(current);
  });
});

describe('acceptView', () => {
  it('never lets a late response move the cached board backwards', () => {
    const client = new QueryClient();
    acceptView(client, view({ version: 7, status: 'MAGIC_SELECTION' }));
    const kept = acceptView(client, view({ version: 6, status: 'DRAFTING' }));

    expect(kept.version).toBe(7);
    expect(client.getQueryData(matchQueryKey(view().matchId))).toMatchObject({ version: 7 });
  });
});
