import { renderHook, waitFor } from '@testing-library/react';
import type { ReactNode } from 'react';
import { beforeEach, describe, expect, it } from 'vitest';

import { createApiClient } from '../api/client';
import { createQueryClient, createServices, type Services } from '../app/services';
import { ServicesProvider } from '../app/ServicesProvider';
import { memoryStore } from '../session/storage';
import { FakeBackend } from '../test/fakeBackend';
import { server } from '../test/server';
import { createMatch } from '../session/createMatch';
import { NO_ACCESS, useMatchView } from './useMatchView';

let backend: FakeBackend;
let services: Services;

function wrapper({ children }: { children: ReactNode }) {
  return <ServicesProvider services={services}>{children}</ServicesProvider>;
}

beforeEach(() => {
  backend = new FakeBackend();
  server.use(...backend.handlers());
  const queryClient = createQueryClient();
  queryClient.setDefaultOptions({
    queries: { ...queryClient.getDefaultOptions().queries, retryDelay: 1 },
  });
  services = createServices({
    api: createApiClient({ baseUrl: 'http://localhost' }),
    store: memoryStore(),
    locks: (_name, task) => task(),
    queryClient,
  });
});

describe('useMatchView', () => {
  it('loads the view with the stored token and records it in the local index', async () => {
    const { matchId } = await createMatch(services.creation);

    const { result } = renderHook(() => useMatchView(matchId), { wrapper });

    await waitFor(() => {
      expect(result.current.data?.matchId).toBe(matchId);
    });
    expect(services.index.get(matchId)?.status).toBe('DRAFTING');
  });

  it('fails without a request when this browser holds no token', async () => {
    const id = '11111111-1111-4111-8111-111111111111';
    const { result } = renderHook(() => useMatchView(id), { wrapper });

    await waitFor(() => {
      expect(result.current.error).toBe(NO_ACCESS);
    });
    expect(backend.urls).toEqual([]);
  });

  it('does not retry a rejected token', async () => {
    const { matchId } = await createMatch(services.creation);
    services.credentials.confirm(matchId, 'stale-token-000000000000000000000000');

    const { result } = renderHook(() => useMatchView(matchId), { wrapper });

    await waitFor(() => {
      expect(result.current.isError).toBe(true);
    });
    expect(backend.urls.filter((u) => u.endsWith(matchId))).toHaveLength(2); // confirm + one load
  });

  it('keeps a newer view from a command when an older GET answers later', async () => {
    const { matchId } = await createMatch(services.creation);
    const { result } = renderHook(() => useMatchView(matchId), { wrapper });
    await waitFor(() => {
      expect(result.current.data?.version).toBe(1);
    });

    // A command answered with version 9 while the server still serves version 1 to a slow GET.
    services.acceptView({ ...backend.match(matchId).view, version: 9 });
    await waitFor(() => {
      expect(result.current.data?.version).toBe(9);
    });
    const requests = backend.urls.length;
    const refetched = await result.current.refetch();

    expect(backend.urls.length).toBe(requests + 1);
    expect(refetched.data?.version).toBe(9);
    expect(
      services.queryClient.getQueryData<{ version: number }>(['match', matchId])?.version,
    ).toBe(9);
  });

  it('forgets one match completely', async () => {
    const { matchId } = await createMatch(services.creation);
    renderHook(() => useMatchView(matchId), { wrapper });

    services.forgetMatch(matchId);

    expect(services.credentials.token(matchId)).toBeNull();
    expect(services.index.get(matchId)).toBeNull();
    expect(services.store.keys()).toEqual([]);
  });
});
