import { screen, within } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import { beforeEach, describe, expect, it } from 'vitest';

import type { DuelResult, MatchView } from '../../api/schemas';
import type { Services } from '../../app/services';
import { DEMO_DUELS } from '../../preview/demoData';
import { contentHandler, renderApp, testServices } from '../../test/renderApp';
import { duelView, MATCH_ID, ScriptedMatch } from '../../test/scripted';
import { server } from '../../test/server';
import { card, view } from '../../test/views';

let services: Services;

beforeEach(() => {
  services = testServices();
  server.use(contentHandler);
});

const stored = DEMO_DUELS[0]!.duel;
const duel = (setNumber: number, duelNumber: number, winner: DuelResult['winner']): DuelResult => ({
  ...stored,
  setNumber,
  duelNumber,
  winner,
});

const SET_ONE: DuelResult[] = [
  duel(1, 1, 'PLAYER_ONE'),
  duel(1, 2, 'PLAYER_TWO'),
  duel(1, 3, 'PLAYER_ONE'),
  duel(1, 4, 'PLAYER_ONE'),
];

/** A Championship whose first set the human won 3–1; the server has started set 2's draft. */
function setTwoDraft(): MatchView {
  return view({
    mode: 'CHAMPIONSHIP',
    setNumber: 2,
    score: { yourDuelWins: 0, opponentDuelWins: 0, yourSetWins: 1, opponentSetWins: 0 },
    draft: {
      pickNumber: 1,
      currentOffer: [card('ninja_a'), card('pirate_b', ['Pirate']), card('mage_c', ['Mage'])],
    },
    duels: SET_ONE,
    sets: [
      { setNumber: 1, yourDuelWins: 3, opponentDuelWins: 1, winner: 'PLAYER_ONE' },
      { setNumber: 2, yourDuelWins: 0, opponentDuelWins: 0, winner: null },
    ],
    version: 40,
  });
}

function open(current: MatchView, path = `/match/${MATCH_ID}`) {
  const match = new ScriptedMatch(current, () => {
    throw new Error('no command expected');
  });
  match.install(services);
  server.use(...match.handlers());
  return renderApp(path, services);
}

describe('Championship between sets (E8)', () => {
  it('shows the decided set and the set score once, then the next set’s draft', async () => {
    // This browser presented set 1's four duels but not yet its result.
    services.presentation.set(MATCH_ID, 4);
    services.presentation.setSetsShown(MATCH_ID, 0);
    open(setTwoDraft());

    expect(await screen.findByRole('heading', { level: 1, name: 'Set won' })).toBeInTheDocument();
    expect(screen.getByText(/You took set 1 3–1 in duels/)).toBeInTheDocument();
    expect(
      screen.getByRole('img', { name: /Championship sets: you 1, CPU 0, first to 2/ }),
    ).toBeInTheDocument();
    const duels = screen.getByRole('region', { name: 'Set 1 duels' });
    expect(within(duels).getAllByRole('listitem')).toHaveLength(4);
    expect(screen.getByText(/Both sides keep their decks/)).toBeInTheDocument();

    await userEvent.click(screen.getByRole('button', { name: 'Draft set 2' }));
    expect(
      await screen.findByRole('heading', { level: 1, name: /Pick 1\s*of 5/ }),
    ).toBeInTheDocument();
    expect(screen.getByText('Set 2 · Draft')).toBeInTheDocument();
    expect(
      screen.getByRole('img', { name: /Championship sets: you 1, CPU 0/ }),
    ).toBeInTheDocument();
    expect(services.presentation.setsShown(MATCH_ID)).toBe(1);
  });

  it('resumes at the draft after a reload once the set result was shown', async () => {
    services.presentation.set(MATCH_ID, 4);
    services.presentation.setSetsShown(MATCH_ID, 1);
    open(setTwoDraft());

    expect(
      await screen.findByRole('heading', { level: 1, name: /Pick 1\s*of 5/ }),
    ).toBeInTheDocument();
    expect(screen.queryByRole('heading', { name: 'Set won' })).not.toBeInTheDocument();
  });

  it('never shows an old set result in a browser that opens the match for the first time', async () => {
    open(setTwoDraft());
    expect(
      await screen.findByRole('heading', { level: 1, name: /Pick 1\s*of 5/ }),
    ).toBeInTheDocument();
  });

  it('shows the set score on the duel board and resets the duel score each set', async () => {
    services.presentation.set(MATCH_ID, 4);
    services.presentation.setSetsShown(MATCH_ID, 1);
    open(
      duelView({
        mode: 'CHAMPIONSHIP',
        setNumber: 2,
        duels: SET_ONE,
        score: { yourDuelWins: 0, opponentDuelWins: 0, yourSetWins: 1, opponentSetWins: 0 },
        sets: [
          { setNumber: 1, yourDuelWins: 3, opponentDuelWins: 1, winner: 'PLAYER_ONE' },
          { setNumber: 2, yourDuelWins: 0, opponentDuelWins: 0, winner: null },
        ],
      }),
    );
    const score = await screen.findByRole('region', { name: 'Score' });
    expect(within(score).getByText('Set 2')).toBeInTheDocument();
    expect(within(score).getByLabelText('0 to 0')).toBeInTheDocument();
    expect(
      within(score).getByRole('img', { name: /Championship sets: you 1, CPU 0/ }),
    ).toBeInTheDocument();
  });
});

describe('Championship result (E8)', () => {
  function finished(): MatchView {
    const setTwo = [duel(2, 1, 'PLAYER_TWO'), duel(2, 2, 'PLAYER_TWO'), duel(2, 3, 'PLAYER_TWO')];
    const setThree = [
      duel(3, 1, 'PLAYER_ONE'),
      duel(3, 2, 'PLAYER_TWO'),
      duel(3, 3, 'PLAYER_ONE'),
      duel(3, 4, 'PLAYER_TWO'),
      duel(3, 5, 'PLAYER_ONE'),
    ];
    return duelView({
      mode: 'CHAMPIONSHIP',
      status: 'MATCH_COMPLETE',
      awaiting: 'NOTHING',
      setNumber: 3,
      duelNumber: 5,
      duels: [...SET_ONE, ...setTwo, ...setThree],
      winner: 'PLAYER_ONE',
      score: { yourDuelWins: 3, opponentDuelWins: 2, yourSetWins: 2, opponentSetWins: 1 },
      sets: [
        { setNumber: 1, yourDuelWins: 3, opponentDuelWins: 1, winner: 'PLAYER_ONE' },
        { setNumber: 2, yourDuelWins: 0, opponentDuelWins: 3, winner: 'PLAYER_TWO' },
        { setNumber: 3, yourDuelWins: 3, opponentDuelWins: 2, winner: 'PLAYER_ONE' },
      ],
    });
  }

  it('names the winner and lists every set with its duel score and duels', async () => {
    open(finished());

    expect(await screen.findByRole('heading', { level: 1, name: 'Victory' })).toBeInTheDocument();
    expect(screen.getByText('Championship · complete')).toBeInTheDocument();
    expect(screen.getByText(/You won the Championship 2–1 in sets/)).toBeInTheDocument();
    const sets = screen.getByRole('region', { name: 'Sets' });
    const cards = within(sets).getAllByRole('listitem');
    expect(cards).toHaveLength(3);
    expect(within(cards[1]!).getByLabelText('0 to 3 in duels')).toBeInTheDocument();
    expect(within(cards[1]!).getByText('Won by the CPU')).toBeInTheDocument();
    for (const [set, count] of [
      [1, 4],
      [2, 3],
      [3, 5],
    ] as const) {
      const list = screen.getByRole('region', { name: `Set ${set.toString()} duels` });
      expect(within(list).getAllByRole('listitem')).toHaveLength(count);
    }
    expect(
      within(screen.getByRole('region', { name: 'Set 3 duels' })).getByRole('link', {
        name: 'Replay duel 5',
      }),
    ).toHaveAttribute('href', `/match/${MATCH_ID}/duels/3/5`);
    expect(screen.getByRole('button', { name: 'New Championship' })).toBeEnabled();
  });

  it('shows a Championship defeat', async () => {
    const lost = finished();
    open({
      ...lost,
      winner: 'PLAYER_TWO',
      score: { ...lost.score, yourSetWins: 0, opponentSetWins: 2 },
      sets: [
        { setNumber: 1, yourDuelWins: 1, opponentDuelWins: 3, winner: 'PLAYER_TWO' },
        { setNumber: 2, yourDuelWins: 0, opponentDuelWins: 3, winner: 'PLAYER_TWO' },
      ],
    });
    expect(await screen.findByRole('heading', { level: 1, name: 'Defeat' })).toBeInTheDocument();
    expect(screen.getByText(/The CPU won the Championship 2–0 in sets/)).toBeInTheDocument();
  });
});
