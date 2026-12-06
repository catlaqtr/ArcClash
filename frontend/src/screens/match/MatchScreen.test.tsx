import { screen, waitFor } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import { beforeEach, describe, expect, it } from 'vitest';

import type { Services } from '../../app/services';
import { createMatch } from '../../session/createMatch';
import { FakeBackend } from '../../test/fakeBackend';
import { contentHandler, renderApp, testServices } from '../../test/renderApp';
import { server } from '../../test/server';

let backend: FakeBackend;
let services: Services;

beforeEach(() => {
  backend = new FakeBackend();
  server.use(contentHandler, ...backend.handlers());
  services = testServices();
});

describe('match screen states', () => {
  it('rejects an address that is not a match id without asking the server', async () => {
    renderApp('/match/not-a-match', services);

    expect(await screen.findByRole('heading', { name: 'No such match' })).toBeInTheDocument();
    expect(backend.urls).toEqual([]);
  });

  it('explains when this browser holds no key for the match and can remove it', async () => {
    const id = '11111111-1111-4111-8111-111111111111';
    services.index.record({ ...(await createMatch(services.creation)).view, matchId: id });
    const { router } = renderApp(`/match/${id}`, services);

    expect(
      await screen.findByRole('heading', { name: 'This browser cannot open this match' }),
    ).toBeInTheDocument();
    await userEvent.click(screen.getByRole('button', { name: 'Remove from history' }));

    await waitFor(() => {
      expect(router.state.location.pathname).toBe('/');
    });
    expect(services.index.get(id)).toBeNull();
  });

  it('says the server cannot be reached, then recovers on "Try again"', async () => {
    const { matchId } = await createMatch(services.creation);
    backend.faults.view.push('unavailable', 'unavailable');
    renderApp(`/match/${matchId}`, services);

    expect(
      await screen.findByRole('heading', { name: 'The server cannot be reached' }),
    ).toBeInTheDocument();
    await userEvent.click(screen.getByRole('button', { name: 'Try again' }));

    await waitFor(() => {
      expect(
        screen.queryByRole('heading', { name: 'The server cannot be reached' }),
      ).not.toBeInTheDocument();
    });
  });
});
