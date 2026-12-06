import { screen, waitFor, within } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import { beforeEach, describe, expect, it } from 'vitest';

import type { DuelResult, MatchView } from '../../api/schemas';
import type { Services } from '../../app/services';
import { DEMO_DUELS } from '../../preview/demoData';
import { contentHandler, renderApp, testServices } from '../../test/renderApp';
import { duelView, MATCH_ID, realEvent, ScriptedMatch } from '../../test/scripted';
import { server } from '../../test/server';

let services: Services;

beforeEach(() => {
  services = testServices();
  server.use(contentHandler);
});

const stored = DEMO_DUELS[0]!.duel;
const resolved = (duelNumber: number, winner: DuelResult['winner']): DuelResult => ({
  ...stored,
  setNumber: 1,
  duelNumber,
  winner,
});

/** The human (player one) lost duel `n` and now chooses the event for duel n + 1. */
function lostDuel(current: MatchView, n: number): MatchView {
  return {
    ...current,
    status: 'EVENT_SELECTION',
    awaiting: 'YOUR_EVENT_CHOICE',
    eventChoice: [realEvent('wind-festival'), realEvent('chaotic-battlefield')],
    score: { ...current.score, opponentDuelWins: current.score.opponentDuelWins + 1 },
    duels: [...current.duels, resolved(n, 'PLAYER_TWO')],
    version: current.version + 1,
  };
}

async function lockIn() {
  const team = await screen.findByRole('region', { name: 'Your team' });
  await userEvent.click(within(team).getByRole('button', { name: /Mist Runner/ }));
  await userEvent.click(screen.getByRole('radio', { name: /^Attack/ }));
  await userEvent.click(screen.getByRole('button', { name: 'Lock in' }));
}

describe('reveal', () => {
  it('presents the resolved duel before the next state, then never again', async () => {
    const match = new ScriptedMatch(duelView(), (_command, current) => lostDuel(current, 1));
    match.install(services);
    server.use(...match.handlers());
    renderApp(`/match/${MATCH_ID}`, services);

    await lockIn();
    // The event choice waits behind the reveal; the outcome is named only at the end.
    expect(await screen.findByRole('heading', { level: 1, name: 'Reveal' })).toBeInTheDocument();
    expect(screen.queryByRole('heading', { name: 'Choose the battlefield' })).toBeNull();
    expect(screen.queryByRole('button', { name: 'Choose the next event' })).toBeNull();

    await userEvent.click(screen.getByRole('button', { name: 'Skip to the result' }));
    const next = await screen.findByRole('button', { name: 'Choose the next event' });
    expect(services.presentation.get(MATCH_ID)).toBe(0);
    await userEvent.click(next);

    expect(
      await screen.findByRole('heading', { level: 1, name: 'Choose the battlefield' }),
    ).toBeInTheDocument();
    expect(services.presentation.get(MATCH_ID)).toBe(1);
    expect(document.activeElement).toBe(document.getElementById('main'));
  });

  it('asks first about a duel left unwatched before a reload', async () => {
    const match = new ScriptedMatch(lostDuel(duelView(), 1), () => {
      throw new Error('no command expected');
    });
    services.presentation.set(MATCH_ID, 0);
    match.install(services);
    server.use(...match.handlers());
    renderApp(`/match/${MATCH_ID}`, services);

    expect(
      await screen.findByRole('heading', { name: 'Duel 1 has been resolved' }),
    ).toBeInTheDocument();
    await userEvent.click(screen.getByRole('button', { name: 'Show the result' }));
    // Straight to the final state: the winner is shown and Continue is available at once.
    expect(screen.getByRole('button', { name: 'Choose the next event' })).toBeInTheDocument();
    expect(screen.getByRole('group', { name: /^CPU:/ })).toBeInTheDocument();
  });

  it('plays several queued duels in order', async () => {
    const twoLost = lostDuel(lostDuel(duelView(), 1), 2);
    const match = new ScriptedMatch(twoLost, () => {
      throw new Error('no command expected');
    });
    services.presentation.set(MATCH_ID, 0);
    match.install(services);
    server.use(...match.handlers());
    renderApp(`/match/${MATCH_ID}`, services);

    await userEvent.click(await screen.findByRole('button', { name: 'Watch the duel' }));
    expect(screen.getByText('Set 1 · Duel 1')).toBeInTheDocument();
    await userEvent.click(screen.getByRole('button', { name: 'Skip to the result' }));
    await userEvent.click(await screen.findByRole('button', { name: 'Next resolved duel' }));

    // The answer given for the first duel applies to the next: no second question.
    expect(await screen.findByText('Set 1 · Duel 2')).toBeInTheDocument();
    await userEvent.click(screen.getByRole('button', { name: 'Skip to the result' }));
    await userEvent.click(await screen.findByRole('button', { name: 'Choose the next event' }));
    await waitFor(() => {
      expect(services.presentation.get(MATCH_ID)).toBe(2);
    });
  });

  it('does not replay the duels of a match opened for the first time in this browser', async () => {
    const match = new ScriptedMatch(lostDuel(duelView(), 1), () => {
      throw new Error('no command expected');
    });
    match.install(services);
    server.use(...match.handlers());
    renderApp(`/match/${MATCH_ID}`, services);

    expect(
      await screen.findByRole('heading', { level: 1, name: 'Choose the battlefield' }),
    ).toBeInTheDocument();
    expect(services.presentation.get(MATCH_ID)).toBe(1);
  });
});
