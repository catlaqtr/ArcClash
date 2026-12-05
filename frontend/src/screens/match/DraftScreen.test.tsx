import { screen, waitFor, within } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import { beforeEach, describe, expect, it } from 'vitest';

import type { Services } from '../../app/services';
import { contentHandler, renderApp, testServices } from '../../test/renderApp';
import {
  ALL_MAGIC,
  magicSelectionView,
  MATCH_ID,
  problem,
  realCard,
  ScriptedMatch,
} from '../../test/scripted';
import { server } from '../../test/server';
import { view } from '../../test/views';

let services: Services;

/** The card on the table (the phone comparison table repeats the names; jsdom ignores CSS). */
const offered = (name: string) =>
  within(screen.getByRole('region', { name: 'Offered cards' })).getAllByRole('button', {
    name: new RegExp(name),
  })[0]!;

beforeEach(() => {
  services = testServices();
  server.use(contentHandler);
});

const firstOffer = ['knight_sun_lancer', 'ninja_mist_runner', 'mage_star_sage'].map(realCard);
const secondOffer = ['pirate_tide_raider', 'ninja_moon_veil', 'knight_iron_guard'].map(realCard);

function draftView(pickNumber: number, offer = firstOffer, rosterIds: string[] = []) {
  return view({
    draft: { pickNumber, currentOffer: offer },
    roster: rosterIds.map((id) => ({ character: realCard(id), played: false })),
    version: pickNumber,
  });
}

describe('draft', () => {
  it('sends the pick for the current position and shows the next offer', async () => {
    const match = new ScriptedMatch(draftView(1), () =>
      draftView(2, secondOffer, ['ninja_mist_runner']),
    );
    match.install(services);
    server.use(...match.handlers());
    renderApp(`/match/${MATCH_ID}`, services);

    expect(await screen.findByRole('heading', { level: 1, name: /Pick 1/ })).toBeInTheDocument();
    const confirm = screen.getByRole('button', { name: 'Confirm pick' });
    expect(confirm).toBeDisabled();

    await userEvent.click(offered('Mist Runner'));
    expect(screen.getByText('Mist Runner · Ninja')).toBeInTheDocument();
    await userEvent.click(confirm);

    expect(await screen.findByRole('heading', { level: 1, name: /Pick 2/ })).toBeInTheDocument();
    expect(match.commands).toEqual([
      {
        action: 'draft-picks',
        body: { setNumber: 1, pickNumber: 1, characterId: 'ninja_mist_runner' },
      },
    ]);
    // The new offer starts unselected; the pick sits in the private tray.
    expect(screen.getByRole('button', { name: 'Confirm pick' })).toBeDisabled();
    const tray = screen.getByRole('region', { name: /Your team/ });
    expect(within(tray).getByRole('article', { name: /Mist Runner/ })).toBeInTheDocument();
  });

  it('reloads and explains when the match had already moved on', async () => {
    let first = true;
    const match = new ScriptedMatch(draftView(1), () => {
      if (first) {
        first = false;
        return problem(409, 'stale-position');
      }
      throw new Error('no second command expected');
    });
    match.install(services);
    server.use(...match.handlers());
    renderApp(`/match/${MATCH_ID}`, services);

    await screen.findByRole('heading', { level: 1, name: /Pick 1/ });
    await userEvent.click(offered('Sun Lancer'));
    match.current = draftView(2, secondOffer, ['mage_star_sage']);
    await userEvent.click(screen.getByRole('button', { name: 'Confirm pick' }));

    expect(await screen.findByText(/already moved on/)).toBeInTheDocument();
    expect(screen.getByRole('heading', { level: 1, name: /Pick 2/ })).toBeInTheDocument();
  });
});

describe('magic selection', () => {
  it('allows exactly two cards and sends them in the order chosen', async () => {
    const match = new ScriptedMatch(magicSelectionView(), (_command, current) => ({
      ...current,
      status: 'AWAITING_DUEL_SUBMISSION',
      awaiting: 'NOTHING',
      magic: { deck: [], selected: [] },
      version: current.version + 1,
    }));
    match.install(services);
    server.use(...match.handlers());
    renderApp(`/match/${MATCH_ID}`, services);

    expect(
      await screen.findByRole('heading', { level: 1, name: /Choose 2 magic cards/ }),
    ).toBeInTheDocument();
    const confirm = screen.getByRole('button', { name: 'Confirm magic' });
    const card = (name: string) => screen.getByRole('button', { name: new RegExp(name) });

    await userEvent.click(card('Spell Shield'));
    expect(confirm).toBeDisabled();
    await userEvent.click(card('Flame Blade'));
    await userEvent.click(card('Time Snare'));
    expect(card('Time Snare')).toHaveAttribute('aria-pressed', 'false');
    expect(card('Time Snare')).toHaveAttribute('aria-disabled', 'true');
    expect(screen.getByText('Spell Shield · Flame Blade')).toBeInTheDocument();

    await userEvent.click(confirm);
    await waitFor(() => {
      expect(match.commands).toEqual([
        {
          action: 'magic-selection',
          body: { setNumber: 1, magicIds: ['spell-shield', 'flame-blade'] },
        },
      ]);
    });
    expect(ALL_MAGIC).toHaveLength(8);
  });
});
