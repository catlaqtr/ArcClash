import { screen, within } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import { beforeEach, describe, expect, it } from 'vitest';

import type { DuelResult, MatchView } from '../../api/schemas';
import type { Services } from '../../app/services';
import { DEMO_DUELS } from '../../preview/demoData';
import { contentHandler, renderApp, testServices } from '../../test/renderApp';
import { duelView, MATCH_ID, ScriptedMatch } from '../../test/scripted';
import { server } from '../../test/server';

let services: Services;

beforeEach(() => {
  services = testServices();
  server.use(contentHandler);
});

const stored = DEMO_DUELS[0]!.duel;
const duel = (duelNumber: number, winner: DuelResult['winner']): DuelResult => ({
  ...stored,
  setNumber: 1,
  duelNumber,
  winner,
});

function finished(winner: 'PLAYER_ONE' | 'PLAYER_TWO'): MatchView {
  const duels =
    winner === 'PLAYER_ONE'
      ? [duel(1, 'PLAYER_ONE'), duel(2, 'PLAYER_TWO'), duel(3, 'PLAYER_ONE'), duel(4, 'PLAYER_ONE')]
      : [duel(1, 'PLAYER_TWO'), duel(2, 'PLAYER_TWO'), duel(3, 'PLAYER_TWO')];
  const yours = duels.filter((d) => d.winner === 'PLAYER_ONE').length;
  return duelView({
    status: 'MATCH_COMPLETE',
    awaiting: 'NOTHING',
    duelNumber: duels.length,
    duels,
    winner,
    score: {
      yourDuelWins: yours,
      opponentDuelWins: duels.length - yours,
      yourSetWins: winner === 'PLAYER_ONE' ? 1 : 0,
      opponentSetWins: winner === 'PLAYER_ONE' ? 0 : 1,
    },
  });
}

function open(view: MatchView, path = `/match/${MATCH_ID}`) {
  const match = new ScriptedMatch(view, () => {
    throw new Error('no command expected');
  });
  match.install(services);
  server.use(...match.handlers());
  return renderApp(path, services);
}

describe('match result', () => {
  it('names the server’s winner and lists every duel with a replay link', async () => {
    open(finished('PLAYER_ONE'));
    expect(await screen.findByRole('heading', { level: 1, name: 'Victory' })).toBeInTheDocument();
    expect(screen.getByText(/You won the set 3–1 in duels/)).toBeInTheDocument();

    const list = screen.getByRole('region', { name: 'Duels' });
    expect(within(list).getAllByRole('listitem')).toHaveLength(4);
    expect(within(list).getAllByText('Won')).toHaveLength(3);
    expect(within(list).getByRole('link', { name: 'Replay duel 2' })).toHaveAttribute(
      'href',
      `/match/${MATCH_ID}/duels/1/2`,
    );
    expect(screen.getByRole('button', { name: 'New Quick Duel' })).toBeEnabled();
  });

  it('shows a defeat', async () => {
    open(finished('PLAYER_TWO'));
    expect(await screen.findByRole('heading', { level: 1, name: 'Defeat' })).toBeInTheDocument();
    expect(screen.getByText(/The CPU won the set 3–0 in duels/)).toBeInTheDocument();
  });

  it('replays a stored duel and leads back to the result', async () => {
    const { router } = open(finished('PLAYER_TWO'));
    await userEvent.click(await screen.findByRole('link', { name: 'Replay duel 3' }));

    expect(await screen.findByText('Set 1 · Duel 3 · Replay')).toBeInTheDocument();
    expect(screen.getByRole('region', { name: 'Duel 3 resolution' })).toBeInTheDocument();
    await userEvent.click(screen.getByRole('button', { name: 'Skip to the result' }));
    const back = screen.getAllByRole('link', { name: 'Back to the result' });
    await userEvent.click(back[back.length - 1]!);
    expect(router.state.location.pathname).toBe(`/match/${MATCH_ID}`);
    expect(await screen.findByRole('heading', { level: 1, name: 'Defeat' })).toBeInTheDocument();
  });

  it('explains a replay address for a duel that was not fought', async () => {
    open(finished('PLAYER_TWO'), `/match/${MATCH_ID}/duels/1/5`);
    expect(await screen.findByRole('heading', { name: 'No such duel' })).toBeInTheDocument();
  });
});
