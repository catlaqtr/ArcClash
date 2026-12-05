import { screen, within } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import { http, HttpResponse } from 'msw';
import { beforeEach, describe, expect, it } from 'vitest';

import type { Services } from '../../app/services';
import { contentHandler, renderApp, testServices } from '../../test/renderApp';
import { server } from '../../test/server';
import { view } from '../../test/views';

let services: Services;

beforeEach(() => {
  services = testServices();
  server.use(contentHandler);
});

const FINISHED = '11111111-2222-4333-8444-555555555555';
const ONGOING = '66666666-7777-4888-9999-aaaaaaaaaaaa';

function seedHistory() {
  services.credentials.confirm(ONGOING, 'token-ongoing-000000000000000000000000');
  services.index.record(view({ matchId: ONGOING, status: 'AWAITING_DUEL_SUBMISSION' }));
  services.credentials.confirm(FINISHED, 'token-finished-00000000000000000000000');
  services.index.record(
    view({
      matchId: FINISHED,
      status: 'MATCH_COMPLETE',
      awaiting: 'NOTHING',
      winner: 'PLAYER_ONE',
      score: { yourDuelWins: 3, opponentDuelWins: 1, yourSetWins: 1, opponentSetWins: 0 },
    }),
  );
}

describe('history', () => {
  it('lists this browser’s matches with continue and result links', async () => {
    seedHistory();
    renderApp('/history', services);
    expect(
      await screen.findByRole('heading', { level: 1, name: 'Match history' }),
    ).toBeInTheDocument();
    expect(screen.getByRole('link', { name: 'Continue' })).toHaveAttribute(
      'href',
      `/match/${ONGOING}`,
    );
    expect(screen.getByRole('link', { name: 'View result' })).toHaveAttribute(
      'href',
      `/match/${FINISHED}`,
    );
    expect(screen.getByText('Victory')).toBeInTheDocument();
    expect(screen.getByText('Duels 3–1')).toBeInTheDocument();
  });

  it('forgets one match only after confirming', async () => {
    seedHistory();
    renderApp('/history', services);
    const rows = await screen.findAllByRole('listitem');
    const finishedRow = rows.find((row) => within(row).queryByText('Victory') !== null)!;

    await userEvent.click(within(finishedRow).getByRole('button', { name: 'Forget this match' }));
    await userEvent.click(within(finishedRow).getByRole('button', { name: 'Keep' }));
    expect(services.credentials.token(FINISHED)).not.toBeNull();

    await userEvent.click(within(finishedRow).getByRole('button', { name: 'Forget this match' }));
    await userEvent.click(within(finishedRow).getByRole('button', { name: 'Forget' }));
    expect(services.credentials.token(FINISHED)).toBeNull();
    expect(services.index.get(FINISHED)).toBeNull();
    expect(screen.queryByText('Victory')).toBeNull();
    expect(services.credentials.token(ONGOING)).not.toBeNull();
  });

  it('says so when there are no matches', async () => {
    renderApp('/history', services);
    expect(await screen.findByText('No matches in this browser yet.')).toBeInTheDocument();
  });
});

describe('settings', () => {
  it('changes the replay speed and motion preference', async () => {
    renderApp('/settings', services);
    await userEvent.click(await screen.findByRole('radio', { name: 'Instant' }));
    expect(screen.getByRole('radio', { name: 'Instant' })).toBeChecked();
    await userEvent.click(screen.getByRole('radio', { name: 'Reduced' }));
    expect(document.documentElement.dataset['motion']).toBe('reduced');
    await userEvent.click(screen.getByRole('radio', { name: 'Follow the system' }));
    expect(document.documentElement.dataset['motion']).toBeUndefined();
  });

  it('forgets every stored match after confirming', async () => {
    seedHistory();
    renderApp('/settings', services);
    expect(await screen.findByText(/keys to 2 matches/)).toBeInTheDocument();
    await userEvent.click(screen.getByRole('button', { name: 'Forget all matches' }));
    await userEvent.click(screen.getByRole('button', { name: 'Forget all' }));
    expect(screen.getByRole('status')).toHaveTextContent(
      'Every stored match and key was forgotten.',
    );
    expect(services.index.list()).toEqual([]);
    expect(services.credentials.token(ONGOING)).toBeNull();
    expect(screen.getByRole('button', { name: 'Forget all matches' })).toBeDisabled();
  });
});

describe('starter deck', () => {
  it('shows the current content: rules, synergies, characters, magic and events', async () => {
    renderApp('/deck', services);
    expect(
      await screen.findByRole('heading', { level: 1, name: 'Starter deck' }),
    ).toBeInTheDocument();
    expect(screen.getByRole('heading', { name: 'Characters · 21' })).toBeInTheDocument();
    expect(screen.getByRole('heading', { name: 'Magic · 8' })).toBeInTheDocument();
    expect(screen.getByText('A successful counter adds 4 Duel Power.')).toBeInTheDocument();
    expect(screen.getByRole('article', { name: /Spell Shield, magic/ })).toBeInTheDocument();
    expect(screen.getAllByText('Roster synergy').length).toBeGreaterThan(0);
  });

  it('offers a retry when the server cannot be reached', async () => {
    server.use(http.get('*/api/content/current', () => HttpResponse.error()));
    renderApp('/deck', services);
    expect(
      await screen.findByRole('heading', { name: 'The starter deck could not be loaded' }),
    ).toBeInTheDocument();
  });
});
