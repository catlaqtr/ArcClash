import { screen, waitFor, within } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import { http, HttpResponse } from 'msw';
import { beforeEach, describe, expect, it } from 'vitest';

import type { DevelopmentPack, DuelLabResult } from '../../api/practiceSchemas';
import type { Services } from '../../app/services';
import { contentHandler, renderApp, testServices } from '../../test/renderApp';
import { problem } from '../../test/scripted';
import { server } from '../../test/server';
import { v3DuelResult } from '../../test/v3Steps';

let services: Services;

beforeEach(() => {
  services = testServices();
  server.use(contentHandler);
});

const FACTIONS = [
  'Ninja',
  'Pirate',
  'Knight',
  'Mage',
  'Ninja',
  'Knight',
  'Pirate',
  'Mage',
  'Ninja',
  'Knight',
];

const PACK: DevelopmentPack = {
  id: 'dev-e4-lab',
  label: 'E4 lab fixtures',
  description: 'Synthetic cards for local testing.',
  rulesetVersion: 'dev-e4-lab',
  contentHash: 'b'.repeat(64),
  counterBonus: 4,
  factions: ['Ninja', 'Pirate', 'Knight', 'Mage'],
  characters: FACTIONS.map((faction, i) => ({
    id: `lab-${i.toString()}`,
    name: `Lab Fighter ${i.toString()}`,
    factions: [faction],
    attack: 6,
    defense: 6,
    speed: 6,
    ability: i === 0 ? { name: 'Gamma Hush', rulesText: 'Suppresses opposing magic.' } : null,
  })),
  magic: [
    { id: 'lab-flame-edge', name: 'Lab Flame Edge', description: '+2 Attack.', faction: null },
  ],
  events: [
    { id: 'lab-mirror-day', name: 'Lab Mirror Day', description: 'Reverses the counter cycle.' },
  ],
  synergies: [],
  deck: { characterIds: [], magicIds: [] },
  warnings: 0,
};

const calc = (power: number) => ({
  baseStats: { attack: 7, defense: 5, speed: 8 },
  finalStats: { attack: 12, defense: 2, speed: 12 },
  submittedStance: 'ATTACK' as const,
  finalStance: 'ATTACK' as const,
  baseTotal: 26,
  stanceStatValue: 12,
  countered: true,
  counterBonus: 6,
  counterBonusCancelled: false,
  directPowerModifier: 1,
  power,
});

const RESULT: DuelLabResult = {
  ruleset: 'dev-e4-lab',
  contentHash: 'b'.repeat(64),
  seed: 1234,
  duelNumber: 2,
  playerOneWins: 1,
  playerTwoWins: 0,
  priorityHolder: 'PLAYER_ONE',
  duel: v3DuelResult(),
  playerOneSynergies: {
    characterId: 'lab-0',
    tier: null,
    partnership: null,
    battleOrder: null,
    replacedPair: null,
  },
  playerTwoSynergies: {
    characterId: 'lab-5',
    tier: null,
    partnership: null,
    battleOrder: null,
    replacedPair: null,
  },
  playerOne: calc(45),
  playerTwo: { ...calc(33), counterBonus: 0, countered: false, counterBonusCancelled: true },
};

const developmentHandler = http.get('*/api/development/content', () =>
  HttpResponse.json({ packs: [PACK] }),
);

describe('Duel Lab', () => {
  it('says how to enable it when development content is off', async () => {
    server.use(
      http.get('*/api/development/content', () =>
        problem(404, 'development-content-unavailable', 'Development content is not enabled.'),
      ),
    );
    renderApp('/practice/duel-lab', services);
    expect(
      await screen.findByRole('heading', { name: 'The Duel Lab needs local development content' }),
    ).toBeInTheDocument();
  });

  it('sends the configured duel and shows the server result and calculation', async () => {
    const requests: unknown[] = [];
    server.use(
      developmentHandler,
      http.post('*/api/practice/duel-lab', async ({ request }) => {
        requests.push(await request.json());
        return HttpResponse.json(RESULT);
      }),
    );
    renderApp('/practice/duel-lab', services);

    expect(await screen.findByRole('heading', { level: 1, name: 'Duel Lab' })).toBeInTheDocument();
    expect(screen.getByRole('note')).toHaveTextContent(
      /provisional test cards, not final game content/,
    );
    expect(screen.getByText(/Gamma Hush:/)).toBeInTheDocument();

    await userEvent.click(screen.getByRole('button', { name: 'Add an earlier duel' }));
    await userEvent.clear(screen.getByRole('textbox', { name: 'Random seed' }));
    await userEvent.type(screen.getByRole('textbox', { name: 'Random seed' }), '77');
    await userEvent.click(screen.getByRole('button', { name: 'Resolve duel' }));

    await waitFor(() => {
      expect(requests).toHaveLength(1);
    });
    expect(requests[0]).toEqual({
      ruleset: 'dev-e4-lab',
      seed: 77,
      eventId: 'lab-mirror-day',
      priorityHolder: 'PLAYER_ONE',
      playerOne: {
        roster: ['lab-0', 'lab-1', 'lab-2', 'lab-3', 'lab-4'],
        fighterId: 'lab-0',
        stance: 'ATTACK',
      },
      playerTwo: {
        roster: ['lab-5', 'lab-6', 'lab-7', 'lab-8', 'lab-9'],
        fighterId: 'lab-5',
        stance: 'DEFENSE',
      },
      history: [
        {
          winner: 'PLAYER_ONE',
          playerOne: { fighterId: 'lab-4', finalStance: 'SPEED' },
          playerTwo: { fighterId: 'lab-9', finalStance: 'DEFENSE' },
        },
      ],
    });

    expect(await screen.findByTestId('lab-summary')).toHaveTextContent(
      'Player one wins 45 to 33. Score before the duel 1 – 0.',
    );
    // the server's seed replaces the field, so the same duel can be replayed
    expect(screen.getByRole('textbox', { name: 'Random seed' })).toHaveValue('1234');
    const table = screen.getByRole('table', { name: /Final calculation/ });
    const power = within(table).getByRole('row', { name: /Duel Power/ });
    expect(power).toHaveTextContent('Duel Power4533');
    expect(within(table).getByRole('row', { name: /Counter bonus/ })).toHaveTextContent(
      '6cancelled',
    );
  });

  it('shows the server reason when the setup is invalid', async () => {
    server.use(
      developmentHandler,
      http.post('*/api/practice/duel-lab', () =>
        problem(
          422,
          'invalid-practice-setup',
          'Player one already fought with Lab Fighter 0 this set.',
        ),
      ),
    );
    renderApp('/practice/duel-lab', services);
    await userEvent.click(await screen.findByRole('button', { name: 'Resolve duel' }));
    expect(
      await screen.findByText('Player one already fought with Lab Fighter 0 this set.'),
    ).toBeInTheDocument();
  });
});
