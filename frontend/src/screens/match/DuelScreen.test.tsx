import { screen, waitFor, within } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import { beforeEach, describe, expect, it } from 'vitest';

import type { DuelResult, MatchView } from '../../api/schemas';
import type { Services } from '../../app/services';
import { DEMO_DUELS } from '../../preview/demoData';
import { contentHandler, renderApp, testServices } from '../../test/renderApp';
import { duelView, MATCH_ID, realCard, realEvent, ScriptedMatch } from '../../test/scripted';
import { server } from '../../test/server';

let services: Services;

beforeEach(() => {
  services = testServices();
  server.use(contentHandler);
});

const resolved: DuelResult = { ...DEMO_DUELS[0]!.duel, setNumber: 1, duelNumber: 1 };

/** The server's answer to the first duel: the human lost and chooses the next event. */
function afterLoss(current: MatchView): MatchView {
  return {
    ...current,
    status: 'EVENT_SELECTION',
    awaiting: 'YOUR_EVENT_CHOICE',
    activeEvent: current.activeEvent,
    eventChoice: [realEvent('wind-festival'), realEvent('chaotic-battlefield')],
    score: { ...current.score, opponentDuelWins: 1 },
    duels: [{ ...resolved, winner: current.opponent.seat }],
    opponent: {
      ...current.opponent,
      ready: false,
      fightersRemaining: 4,
      revealedFighters: [realCard('knight_iron_guard')],
    },
    version: current.version + 1,
  };
}

describe('duel board', () => {
  it('shows the event, the hidden opponent and sends the secret choice', async () => {
    const match = new ScriptedMatch(duelView(), (_command, current) => afterLoss(current));
    match.install(services);
    server.use(...match.handlers());
    renderApp(`/match/${MATCH_ID}`, services);

    expect(
      await screen.findByRole('heading', { level: 1, name: 'Battlefield: set 1, duel 1' }),
    ).toBeInTheDocument();
    expect(screen.getByText('Drawn at random for the first duel of the set.')).toBeInTheDocument();
    expect(screen.getByRole('article', { name: /Heavy Fog/ })).toBeInTheDocument();

    // The opponent shows only backs: five unplayed fighters, two unrevealed magic, a committed card.
    const opponent = screen.getByRole('region', { name: /CPU opponent/ });
    expect(
      within(opponent).getAllByRole('img', { name: 'Unplayed opponent fighter' }),
    ).toHaveLength(5);
    expect(
      within(opponent).getAllByRole('img', { name: 'Unrevealed opponent magic' }),
    ).toHaveLength(2);
    expect(within(opponent).getByText('Locked in')).toBeInTheDocument();

    const lockIn = screen.getByRole('button', { name: 'Lock in' });
    expect(lockIn).toBeDisabled();
    const team = screen.getByRole('region', { name: 'Your team' });
    await userEvent.click(within(team).getByRole('button', { name: /Mist Runner/ }));
    await userEvent.click(screen.getByRole('radio', { name: /^Speed/ }));
    await userEvent.click(screen.getByRole('button', { name: /Flame Blade/ }));
    expect(screen.getByText('Mist Runner Â· Speed Â· Flame Blade')).toBeInTheDocument();

    await userEvent.click(lockIn);
    await waitFor(() => {
      expect(match.commands).toEqual([
        {
          action: 'duel-submissions',
          body: {
            setNumber: 1,
            duelNumber: 1,
            characterId: 'ninja_mist_runner',
            stance: 'SPEED',
            magicId: 'flame-blade',
          },
        },
      ]);
    });
  });

  it('sends no magic when none is chosen and keeps played fighters out of reach', async () => {
    const initial = duelView({
      duelNumber: 2,
      roster: duelView().roster.map((entry, i) => ({ ...entry, played: i === 0 })),
      duels: [{ ...resolved, winner: 'PLAYER_ONE' }],
      score: { yourDuelWins: 1, opponentDuelWins: 0, yourSetWins: 0, opponentSetWins: 0 },
    });
    const match = new ScriptedMatch(initial, (_command, current) => ({
      ...current,
      version: current.version + 1,
    }));
    match.install(services);
    server.use(...match.handlers());
    renderApp(`/match/${MATCH_ID}`, services);

    await screen.findByRole('heading', { level: 1, name: 'Battlefield: set 1, duel 2' });
    expect(screen.getByText('Chosen by the CPU, who lost duel 1.')).toBeInTheDocument();
    const team = screen.getByRole('region', { name: 'Your team' });
    // A played fighter is not a button.
    expect(within(team).queryByRole('button', { name: /Moon Veil/ })).toBeNull();
    expect(within(team).getByRole('article', { name: /Moon Veil/ })).toBeInTheDocument();

    await userEvent.click(within(team).getByRole('button', { name: /Sun Lancer/ }));
    await userEvent.click(screen.getByRole('radio', { name: /^Defense/ }));
    await userEvent.click(screen.getByRole('button', { name: 'Lock in' }));
    await waitFor(() => {
      expect(match.commands[0]?.body).toEqual({
        setNumber: 1,
        duelNumber: 2,
        characterId: 'knight_sun_lancer',
        stance: 'DEFENSE',
      });
    });
  });
});

describe('event choice', () => {
  it('sends the chosen event for the next duel', async () => {
    const initial = afterLoss(duelView());
    const match = new ScriptedMatch(initial, (_command, current) => ({
      ...current,
      status: 'AWAITING_DUEL_SUBMISSION',
      awaiting: 'YOUR_DUEL_SUBMISSION',
      duelNumber: 2,
      activeEvent: realEvent('wind-festival'),
      eventChoice: [],
      opponent: { ...current.opponent, ready: true },
      version: current.version + 1,
    }));
    match.install(services);
    server.use(...match.handlers());
    renderApp(`/match/${MATCH_ID}`, services);

    expect(
      await screen.findByRole('heading', { level: 1, name: 'Choose the battlefield' }),
    ).toBeInTheDocument();
    const confirm = screen.getByRole('button', { name: 'Choose event' });
    expect(confirm).toBeDisabled();
    // The opponent's fought fighter is public; its unplayed ones are not listed.
    expect(screen.getByRole('article', { name: /Iron Guard/ })).toBeInTheDocument();

    await userEvent.click(screen.getByRole('button', { name: /Wind Festival/ }));
    await userEvent.click(confirm);
    await waitFor(() => {
      expect(match.commands).toEqual([
        {
          action: 'event-choice',
          body: { setNumber: 1, duelNumber: 2, eventId: 'wind-festival' },
        },
      ]);
    });
    expect(
      await screen.findByRole('heading', { level: 1, name: 'Battlefield: set 1, duel 2' }),
    ).toBeInTheDocument();
    expect(screen.getByText('Your choice after losing duel 1.')).toBeInTheDocument();
  });
});
